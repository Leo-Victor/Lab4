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

@Table(name = "Video")
public class Video implements Serializable {
    @Id
    @Column(name = "Id")
    private String id;

    @Column(name = "Title") // Tên cột chuẩn trong SQL
    private String title;

    @Column(name = "Poster")
    private String poster;

    @Column(name = "Views")
    private Integer views;

    @Column(name = "Description")
    private String description;

    @Column(name = "Active")
    private Boolean active;

    // --- ĐÂY LÀ ĐOẠN BẠN ĐANG THIẾU HOẶC SAI ---
    // Mối quan hệ 1-Nhiều: Một video có nhiều lượt thích
    @OneToMany(mappedBy = "video", fetch = FetchType.EAGER)
    private List<Favorite> favorites;
}
