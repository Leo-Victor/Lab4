package com.poly.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "Favorite", uniqueConstraints = {
        // Cặp column (Userld và Videold) của bảng Favorite là duy nhất
        @UniqueConstraint(columnNames = {"Userld", "Videold"})
})
public class Favorite implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "UserId") // Khóa ngoại trỏ về User
    private Users user;

    @ManyToOne
    @JoinColumn(name = "VideoId") // Khóa ngoại trỏ về Video
    private Video video; // Biến này tên là 'video' -> mapping bên kia phải là mappedBy="video"

    @Column(name = "LikeDate")
    private Date likeDate;
}
