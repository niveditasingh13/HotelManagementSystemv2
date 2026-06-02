package repository.IRepository;

import model.entity.Customer;
import repository.IRepository.GenericRepository;

public interface CustomerRepository
        extends GenericRepository<Customer, Long> {

    Customer findByEmail(String email);
}