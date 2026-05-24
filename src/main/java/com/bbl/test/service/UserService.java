package com.bbl.test.service;

import com.bbl.test.exception.UserNotFoundException;
import com.bbl.test.model.UserModel;
import jakarta.annotation.PostConstruct;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
@Slf4j
public class UserService {

    private final Map<Long, UserModel> users = new HashMap<>();

    @PostConstruct
    public void init() {

        users.put(1L, new UserModel(
                1L,
                "Leanne Graham",
                "Bret",
                "Sincere@april.biz",
                "1-770-736-8031 x56442",
                "hildegard.org"
        ));

        users.put(2L, new UserModel(
                2L,
                "Ervin Howell",
                "Antonette",
                "Shanna@melissa.tv",
                "010-692-6593 x09125",
                "anastasia.net"
        ));

        users.put(3L, new UserModel(
                3L,
                "Clementine Bauch",
                "Samantha",
                "Nathan@yesenia.net",
                "1-463-123-4447",
                "ramiro.info"
        ));

        users.put(4L, new UserModel(
                4L,
                "Patricia Lebsack",
                "Karianne",
                "Julianne.OConner@kory.org",
                "493-170-9623 x156",
                "kale.biz"
        ));

        users.put(5L, new UserModel(
                5L,
                "Chelsey Dietrich",
                "Kamren",
                "Lucio_Hettinger@annie.ca",
                "(254)954-1289",
                "demarco.info"
        ));
    }

    public List<UserModel> getAllUsers() {
        return new ArrayList<>(users.values());
    }

    public UserModel getUserById(Long id) {
        if (!users.containsKey(id)) {
            throw new UserNotFoundException("User not found");
        }
        return users.get(id);
    }

    public UserModel addUser(UserModel user) {
        long newId = Collections.max(users.keySet()) + 1;
        user.setId(newId);
        users.put(newId, user);
        return user;
    }

    public void updateUser(Long id, UserModel user) {

        if (!users.containsKey(id)) {
            throw new UserNotFoundException("User not found");
        }
        user.setId(id);
        users.put(id, user);
    }

    public void deleteUser(Long id) {
        if (!users.containsKey(id)) {
            throw new UserNotFoundException("User not found");
        }
        users.remove(id);
    }
}
