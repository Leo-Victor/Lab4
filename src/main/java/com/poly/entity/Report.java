package com.poly.entity;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

// Class này dùng để hứng kết quả thống kê
@Getter
@Setter
public class Report {
    // Bạn tự generate Getter và Setter nhé (Alt+Insert)
    private String group;   // Tiêu đề Video
    private Long likes;     // Số lượt thích/share (count trả về Long)
    private Date newest;    // Ngày mới nhất
    private Date oldest;    // Ngày cũ nhất

    public Report() {}

    public Report(String group, Long likes, Date newest, Date oldest) {
        this.group = group;
        this.likes = likes;
        this.newest = newest;
        this.oldest = oldest;
    }

}