package com.poly.dao;

import com.poly.entity.Report;
import com.poly.entity.Share;

import java.util.List;

public interface ShareDAO extends GenericDAO<Share, Long>{
    List<Report> reportShare();
}
