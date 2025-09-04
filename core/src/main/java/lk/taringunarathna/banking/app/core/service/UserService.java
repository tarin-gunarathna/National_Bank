package lk.taringunarathna.banking.app.core.service;

import jakarta.ejb.Remote;
import lk.taringunarathna.banking.app.core.model.User;

import java.util.List;

@Remote
public interface UserService {
    User getUserById(Long id);
    User getUserByUsername(String username);
    User getUserByEmail(String email);
    User getUserByContact(String contact);
    List<User> getAllUsers();
    void addUser(User user);
    void updateUser(User user);
    void deleteUser(User user);
    boolean validate(String username, String password);
}
