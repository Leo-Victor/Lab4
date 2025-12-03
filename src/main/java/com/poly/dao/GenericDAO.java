package com.poly.dao;

import com.poly.entity.Users;

import java.util.List;

public interface GenericDAO <T, IdType>{
    List<T> findAll();
    T findById(IdType id);
    void create(T entity);
    void update(T entity);
    void deleteById(IdType id);
    // Chỉ khai báo tên hàm thôi
    //Users findByIdOrEmail(String usernameOrEmail);
}
