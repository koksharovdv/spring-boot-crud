package org.example.springbootcrud.service;

import org.example.springbootcrud.model.User;
import org.example.springbootcrud.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserServiceImpl implements UserService{
    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    @Override
    public List<User> getUsers(int count) {
        List<User> users = userRepository.findAll();
        if (count >= users.size()) {
            return users;
        }
        return users.subList(0, count);

    }
    @Override
    public void save(User user){
        userRepository.save(user);
    }
    @Transactional(readOnly = true)
    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id).orElse(null);
    }
    @Override
    public void delete(Long id){
        userRepository.deleteById(id);
    }

}
