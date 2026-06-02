package service.IService;

import model.dto.LoginDTO;
import model.entity.Customer;

public interface IAuthService {

    Customer register(Customer customer);

    Customer login(LoginDTO loginDTO);

    void logout();
}
