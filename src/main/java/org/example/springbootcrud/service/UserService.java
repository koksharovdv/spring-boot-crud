package org.example.springbootcrud.service;

import org.example.springbootcrud.model.User;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface UserService {
    List<User> getUsers(int count);

    void save(User user);

    User getUserById(Long id);

    void delete(Long id);
}
