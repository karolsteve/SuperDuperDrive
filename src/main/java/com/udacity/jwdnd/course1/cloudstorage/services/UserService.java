package com.udacity.jwdnd.course1.cloudstorage.services;

import com.udacity.jwdnd.course1.cloudstorage.exception.SignUpException;
import com.udacity.jwdnd.course1.cloudstorage.model.User;
import com.udacity.jwdnd.course1.cloudstorage.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Base64;
import java.util.Optional;
import java.util.Random;

/**
 * @author Steve Tchatchouang
 */
@Service
@RequiredArgsConstructor
public class UserService {
    private final UserMapper userMapper;
    private final HashService hashService;
    private final Random random;

    public void createUser(User user) throws SignUpException {
        if (getUser(user.getUsername()).isPresent()) {
            throw new SignUpException("User already exists");
        }

        String salt = generateSalt();
        String hashedPassword = hashService.getHashedValue(user.getPassword(), salt);

        User userToInsert = user.toBuilder().salt(salt).password(hashedPassword).build();

        if (userMapper.insert(userToInsert) == 0) {
            throw new SignUpException("Failed to insert user");
        }
    }

    public Optional<User> getUser(String username) {
        return Optional.ofNullable(userMapper.getUser(username));
    }

    public Integer getUserId(String username) {
        return getUser(username)
                .map(User::getUserId)
                .orElse(null);
    }

    private String generateSalt() {
        byte[] salt = new byte[16];
        random.nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt);
    }
}
