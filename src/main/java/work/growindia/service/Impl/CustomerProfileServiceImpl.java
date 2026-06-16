package work.growindia.service.Impl;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import work.growindia.dto.*;
import work.growindia.entity.CustomerProfile;
import work.growindia.entity.UserAccount;
import work.growindia.internal.AddressInternal;
import work.growindia.repository.CustomerProfileRepository;
import work.growindia.repository.UserAccountRepository;
import work.growindia.service.CustomerProfileService;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@RequiredArgsConstructor
public class CustomerProfileServiceImpl implements CustomerProfileService {

    private final CustomerProfileRepository profileRepo;
    private final UserAccountRepository userRepo;
    private final ObjectMapper objectMapper;

    // ---------------- CREATE PROFILE ----------------

    @Override
    public CustomerProfileResponse createProfile(UUID userId, CreateCustomerProfileRequest req) {

        if (profileRepo.findByUserAccountId(userId).isPresent()) {
            throw new RuntimeException("Customer profile already exists");
        }

        UserAccount user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        CustomerProfile profile = new CustomerProfile();
        profile.setUserAccount(user);
        profile.setFullName(req.getFullName());
        profile.setCity(req.getCity());
        profile.setArea(req.getArea());
        profile.setPreferredLanguage(req.getPreferredLanguage());

        // 🔥 HANDLE MULTIPLE ADDRESSES
        List<AddressInternal> addresses = buildAddresses(req.getAddresses());
        profile.setAddressesJson(writeJson(addresses));

        profileRepo.save(profile);

        return map(profile, addresses);
    }

    // ---------------- ADD ADDRESS LATER ----------------

    @Override
    public CustomerProfileResponse addAddress(UUID userId, AddAddressRequest req) {

        CustomerProfile profile = profileRepo.findByUserAccountId(userId)
                .orElseThrow(() -> new RuntimeException("Customer profile not found"));

        List<AddressInternal> addresses = readJson(profile.getAddressesJson());

        if (req.isMakeDefault()) {
            addresses.forEach(a -> a.setDefault(false));
        }

        AddressInternal address = new AddressInternal();
        address.setId(UUID.randomUUID().toString());
        address.setLabel(req.getLabel());
        address.setAddressLine(req.getAddressLine());
        address.setLatitude(req.getLatitude());
        address.setLongitude(req.getLongitude());
        address.setDefault(req.isMakeDefault());

        addresses.add(address);

        profile.setAddressesJson(writeJson(addresses));
        profileRepo.save(profile);

        return map(profile, addresses);
    }

    // ---------------- GET PROFILE ----------------

    @Override
    public CustomerProfileResponse getByUser(UUID userId) {

        CustomerProfile profile = profileRepo.findByUserAccountId(userId)
                .orElseThrow(() -> new RuntimeException("Customer profile not found"));

        List<AddressInternal> addresses = readJson(profile.getAddressesJson());

        return map(profile, addresses);
    }

    // ---------------- HELPERS ----------------

    private List<AddressInternal> buildAddresses(List<AddAddressRequest> requests) {
        if (requests == null || requests.isEmpty()) return new ArrayList<>();

        boolean defaultSet = false;
        List<AddressInternal> list = new ArrayList<>();

        for (AddAddressRequest r : requests) {
            AddressInternal a = new AddressInternal();
            a.setId(UUID.randomUUID().toString());
            a.setLabel(r.getLabel());
            a.setAddressLine(r.getAddressLine());
            a.setLatitude(r.getLatitude());
            a.setLongitude(r.getLongitude());

            if (r.isMakeDefault() && !defaultSet) {
                a.setDefault(true);
                defaultSet = true;
            } else {
                a.setDefault(false);
            }

            list.add(a);
        }

        // if no default provided → make first default
        if (!defaultSet && !list.isEmpty()) {
            list.get(0).setDefault(true);
        }

        return list;
    }

    private List<AddressInternal> readJson(String json) {
        try {
            if (json == null || json.isBlank()) return new ArrayList<>();
            return objectMapper.readValue(json, new TypeReference<>() {});
        } catch (Exception e) {
            throw new RuntimeException("Invalid address data");
        }
    }

    private String writeJson(List<AddressInternal> list) {
        try {
            return objectMapper.writeValueAsString(list);
        } catch (Exception e) {
            throw new RuntimeException("Could not save addresses");
        }
    }

    private CustomerProfileResponse map(CustomerProfile p, List<AddressInternal> addresses) {
        return CustomerProfileResponse.builder()
                .id(p.getId())
                .userAccountId(p.getUserAccount().getId())
                .fullName(p.getFullName())
                .city(p.getCity())
                .area(p.getArea())
                .addresses(addresses)
                .isVerified(p.isVerified())
                .build();
    }

}
