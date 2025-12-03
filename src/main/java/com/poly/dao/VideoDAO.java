package com.poly.dao;

import com.poly.entity.Users;
import com.poly.entity.Video;

import java.util.List;

public interface VideoDAO extends GenericDAO<Video, String>{
    List<Video> findByKeyword(String keyword);
    List<Video> findTop10BestVideos();
    List<Video> findVideoNotLiked();
}
