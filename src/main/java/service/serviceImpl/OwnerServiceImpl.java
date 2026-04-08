package service.serviceImpl;

import entity.Owner;
import repository.OwnerRepository;
import repository.repositoryImpl.OwnerRepositoryImpl;
import service.CustomerService;
import service.OwnerService;

import java.util.List;

public class OwnerServiceImpl implements OwnerService {
    private final OwnerRepository ownerRepository = new OwnerRepositoryImpl();

    @Override
    public void createOwner(Owner owner) {
        ownerRepository.createOwner(owner);

    }

    @Override
    public Owner getOwnerById(Long id) {
        return ownerRepository.getOwnerById(id);

    }

    @Override
    public List<Owner> getAllOwner() {
        return ownerRepository.getAllOwner();


    }

    @Override
    public void updateOwner(Long id, Owner owner) {
        ownerRepository.updateOwner(id, owner);

    }

    @Override
    public void deleteOwner(Long id) {
        ownerRepository.deleteOwner(id);
    }
}