package work.growindia.service.Impl;

import work.growindia.dto.CustomerVerificationResponse;
import work.growindia.dto.SubmitCustomerVerificationRequest;
import work.growindia.entity.CustomerProfile;
import work.growindia.entity.CustomerVerification;
import work.growindia.entity.DocumentType;
import work.growindia.entity.VerificationStatus;
//import work.growindia.exception.InvalidDocumentException;
//import work.growindia.exception.ResourceNotFoundException;
//import work.growindia.exception.VerificationAlreadyExistsException;
import work.growindia.repository.CustomerProfileRepository;
import work.growindia.repository.CustomerVerificationRepository;
import work.growindia.service.CustomerVerificationService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CustomerVerificationServiceImpl implements CustomerVerificationService {

    private final CustomerVerificationRepository verificationRepo;
    private final CustomerProfileRepository profileRepo;

    // ------------------------------------------------
    // SUBMIT VERIFICATION
    // ------------------------------------------------
    @Override
    public CustomerVerificationResponse submitVerification(
            UUID customerProfileId,
            SubmitCustomerVerificationRequest request
    ) {

        // 1️⃣ Check existing pending verification
        verificationRepo.findByCustomerProfileIdAndStatus(
                customerProfileId,
                VerificationStatus.PENDING
        ).ifPresent(v -> {
            throw new RuntimeException(
                    "Verification already submitted and under review"
            );
        });

        // 2️⃣ Load customer profile
        CustomerProfile profile = profileRepo.findById(customerProfileId)
                .orElseThrow(() ->
                        new RuntimeException("Customer profile not found")
                );

        // 3️⃣ Validate document type
        DocumentType documentType;
        try {
            documentType = DocumentType.valueOf(request.getDocumentType());
        } catch (Exception e) {
            throw new RuntimeException("Invalid document type provided");
        }

        // 4️⃣ Mask document number (never store raw)
        String maskedNumber = maskDocument(request.getDocumentNumber());

        // 5️⃣ Create verification record
        CustomerVerification verification = new CustomerVerification();
        verification.setCustomerProfile(profile);
        verification.setDocumentType(documentType);
        verification.setDocumentNumberMasked(maskedNumber);
        verification.setDocumentFrontUrl(request.getDocumentFrontUrl());
        verification.setDocumentBackUrl(request.getDocumentBackUrl());
        verification.setStatus(VerificationStatus.PENDING);

        verificationRepo.save(verification);

        return mapToResponse(verification);
    }

    // ------------------------------------------------
    // GET CURRENT VERIFICATION STATUS
    // ------------------------------------------------
    @Override
    public CustomerVerificationResponse getCurrentVerification(UUID customerProfileId) {

        CustomerVerification verification = verificationRepo
                .findByCustomerProfileIdAndStatus(
                        customerProfileId,
                        VerificationStatus.PENDING
                )
                .orElseThrow(() ->
                        new RuntimeException("No active verification found")
                );

        return mapToResponse(verification);
    }

    // ------------------------------------------------
    // HELPERS
    // ------------------------------------------------

    private String maskDocument(String documentNumber) {
        if (documentNumber.length() < 4) {
            throw new RuntimeException("Invalid document number");
        }
        return "XXXX-XXXX-" + documentNumber.substring(documentNumber.length() - 4);
    }

    private CustomerVerificationResponse mapToResponse(CustomerVerification v) {
        return CustomerVerificationResponse.builder()
                .id(v.getId())
                .documentType(v.getDocumentType().name())
                .status(v.getStatus().name())
                .rejectionReason(v.getRejectionReason())
                .verifiedAt(v.getVerifiedAt())
                .build();
    }
}
