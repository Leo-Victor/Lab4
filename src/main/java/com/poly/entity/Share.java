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
@Table(name = "Share")
public class Share implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private Long id; // PK Id (Long)

    @Column(name = "Emails", nullable = false)
    private String emails; // Emails (String)

    @Temporal(TemporalType.DATE) // Chú thích cho trường thời gian
    @Column(name = "ShareDate")
    private Date shareDate; // ShareDate (Date)

    // Quan hệ N-1 với User
//    @ManyToOne
//    @JoinColumn(name = "Userld", nullable = false) // FK Userld (String)
//    private Users user;
    @ManyToOne
    @JoinColumn(name = "UserId")
    private Users user;

    // Quan hệ N-1 với Video
    @ManyToOne
    @JoinColumn(name = "VideoId", nullable = false) // FK Videold (String)
    private Video video;
}
