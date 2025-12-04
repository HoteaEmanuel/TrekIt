package org.hotea.proiectjava.trekit.Services;

import org.hotea.proiectjava.trekit.Repository.UserRepository;

public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository)
    {
        this.userRepository=userRepository;
    }
}
