package com.poly.DAOImpl;

import com.poly.dao.FavoriteDAO;
import com.poly.entity.Favorite;
import jakarta.persistence.EntityManager;

public class FavoriteDAOImpl extends GenericDAOImpl<Favorite, Long> implements FavoriteDAO {
    public FavoriteDAOImpl(EntityManager em) {
        super(em, Favorite.class);
    }
}
