package work.growindia.service;



import work.growindia.dto.AddAddressRequest;
import work.growindia.dto.CreateCustomerProfileRequest;
import work.growindia.dto.CustomerProfileResponse;

import java.util.UUID;

public interface CustomerProfileService {

    CustomerProfileResponse createProfile(UUID userId, CreateCustomerProfileRequest request);

    CustomerProfileResponse getByUser(UUID userId);
    CustomerProfileResponse addAddress(UUID userId, AddAddressRequest req) ;
}

