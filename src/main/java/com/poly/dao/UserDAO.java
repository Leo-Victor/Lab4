package com.poly.dao;

import com.poly.entity.Users;

import java.util.List;

public interface UserDAO extends GenericDAO<Users, String>{
    Users findByIdOrEmail(String usernameOrEmail);
}
