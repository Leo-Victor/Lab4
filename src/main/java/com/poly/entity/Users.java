package com.poly.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "Users")
public class Users implements Serializable {
    @Id
    @Column(name = "Id")
    private String id;

    @Column(name = "Password")
    private String password;

    @Column(name = "Email")
    private String email;

    @Column(name = "Fullname")
    private String fullname;

    @Column(name = "Admin")
    private Boolean admin;

    // Quan hệ ngược với Favorite (Để Hibernate biết User này đã like video nào)
    @OneToMany(mappedBy = "user")
    private List<Favorite> favorites;

    // Quan hệ ngược với Share
    @OneToMany(mappedBy = "user") // MappedBy phải trùng tên biến trong Share.java
    private List<Share> shares;

}
