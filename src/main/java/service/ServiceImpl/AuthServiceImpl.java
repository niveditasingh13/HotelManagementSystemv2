package service.ServiceImpl;

import model.dto.LoginDTO;
import model.entity.Customer;
import org.springframework.stereotype.Service;
import repository.IRepository.CustomerRepository;
import repository.RepositoryImpl.CustomerRepositoryImpl;
import service.IService.IAuthService;

@Service
public class AuthServiceImpl implements IAuthService {

    private final CustomerRepository customerRepository =
            new CustomerRepositoryImpl();

    @Override
    public Customer register(Customer customer) {

        return customerRepository.save(customer);
    }

    @Override
    public Customer login(LoginDTO loginDTO) {

        Customer customer =
                customerRepository.findByEmail(
                        loginDTO.email());

        if(customer == null) {

            throw new RuntimeException(
                    "Customer not found");
        }

        if(!customer.getPassword()
                .equals(loginDTO.password())) {

            throw new RuntimeException(
                    "Invalid Password");
        }

        return customer;
    }
    @Override
    public void logout() {

        System.out.println("Logout Successful");
    }
}
