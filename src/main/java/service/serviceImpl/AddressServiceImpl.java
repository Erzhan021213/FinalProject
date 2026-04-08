package service.serviceImpl;

import entity.Address;
import repository.AddressRepository;
import repository.repositoryImpl.AddressRepositoryImpl;
import service.AddressService;

import java.util.List;

public class AddressServiceImpl implements AddressService {
        private final AddressRepository addressRepository = new AddressRepositoryImpl();

        @Override
        public Address getAddressById(Long id) {
            return addressRepository.getAddressById(id);
        }

        @Override
        public List<Address> getAllAddress() {

            return addressRepository.getAllAddress();
        }

        @Override
        public void updateAddress(Long id, Address address) {
            addressRepository.updateAddress(id, address);

        }

        @Override
        public void deleteAddress(Long id) {
            addressRepository.deleteAddress(id);

        }

        @Override
        public void getAddressByAgency(Long id) {
            addressRepository.getAddressByAgency(id);

        }

        @Override
        public List<Address> getAllWithAgency() {
            return addressRepository.getAllWithAgency();
        }

        @Override
        public void assignAddressToAgency(Long agencyId, Long addressId) {
            addressRepository.assignAddressToAgency(agencyId, addressId);

        }

        @Override
        public Long countAddressByCity(String city) {
            return addressRepository.countAddressByCity(city);

        }

}
