package com.drakeharvey.cleanarchitecturedemo.interfaces.api;

import com.drakeharvey.cleanarchitecturedemo.domain.entity.User;
import com.drakeharvey.cleanarchitecturedemo.domain.type.UserStatus;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

@Controller
public class UserController {

    @QueryMapping
    public User getUserDetailById(@Argument String id) {
        return new User("5bc2d1ad-c6c8-4b85-9c91-e33ffa0842aa", "test", "test", UserStatus.ACTIVE);
    }
}
