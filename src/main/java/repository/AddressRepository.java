package repository;

import entity.Address;

import java.util.List;

public interface AddressRepository {
    Address getAddressById(Long id);
    List<Address> getAllAddress();
    void updateAddress(Long id,Address address);

    void deleteAddress(Long id);
    void getAddressByAgency(Long agencyId);
    List<Address>getAllWithAgency();
    void assignAddressToAgency(Long agencyId,Long addressId);
    Long countAddressByCity(String city);

}
