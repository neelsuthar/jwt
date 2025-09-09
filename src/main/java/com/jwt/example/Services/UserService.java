package com.jwt.example.Services;

import com.jwt.example.Model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class UserService {
    private List<User> stores= new ArrayList<User>();

    public UserService()
    {
        stores.add(new User(UUID.randomUUID().toString(),"neel suthar","neelsuthar48@gmail.com"));
        stores.add(new User(UUID.randomUUID().toString(),"rohit","rohitsuthar48@gmail.com"));
        stores.add(new User(UUID.randomUUID().toString(),"mital","mitalsuthar48@gmail.com"));
    }

    public List<User> getStores() {
        return this.stores;
    }

}
