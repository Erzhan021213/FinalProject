package service.serviceImpl;

import entity.Customer;
import repository.CustomerRepository;
import repository.repositoryImpl.CustomerRepositoryImpl;
import service.CustomerService;

import java.util.List;

public class CustomerServiceImpl implements CustomerService {
    private final CustomerRepository customerRepository= new CustomerRepositoryImpl();
    @Override
    public void createCustomer(Customer customer) {
        customerRepository.createCustomer(customer);


    }

    @Override
    public Customer getCustomerById(Long id) {
        return null;
    }

    @Override
    public List<Customer> getAllCustomer() {
        return null;
    }

    @Override
    public void updateCustomer(Long id, Customer customer) {

    }

    @Override
    public void deleteCustomer(Long id) {

    }
}
