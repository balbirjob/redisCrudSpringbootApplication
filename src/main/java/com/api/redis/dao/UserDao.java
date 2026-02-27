package com.api.redis.dao;


import com.api.redis.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Repository;

import java.util.Map;


@Repository
public class UserDao {

    @Autowired
    private RedisTemplate <String ,Object> redisTemplate;

    private static final String KEY="USER";

//    save user

    public User save(User user)
    {

        redisTemplate.opsForHash().put(KEY, user.getUserId(), user);
        return user;
    }

//    geting user by userId
    public User get(String userId)
    {
//        get return object so (User)
        return (User)redisTemplate.opsForHash().get(KEY,userId);
    }

//    find all

    public Map<Object,Object> findAll()
    {
        return redisTemplate.opsForHash().entries(KEY);
    }


//    delete
    public void delete(String userId)
    {
        redisTemplate.opsForHash().delete(KEY,userId);
    }


    //    update user
//    public User update(String userId, User updatedUser)
//    {
//        // First check if user exists
//        User existingUser = get(userId);
//        if (existingUser == null) {
//            return null; // User not found
//        }
//
//        // Update the user with new data (keeping the same userId)
//        updatedUser.setUserId(userId);
//        redisTemplate.opsForHash().put(KEY, userId, updatedUser);
//        return updatedUser;
//    }




}
