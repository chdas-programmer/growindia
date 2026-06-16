package work.growindia.service;

import work.growindia.dto.CustomerVerificationResponse;
import work.growindia.dto.SubmitCustomerVerificationRequest;

import java.util.UUID;

public interface CustomerVerificationService {

    CustomerVerificationResponse submitVerification(
            UUID customerProfileId,
            SubmitCustomerVerificationRequest request
    );



    CustomerVerificationResponse getCurrentVerification(UUID customerProfileId);
}
