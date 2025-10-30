package com.movieapp.services;

import com.movieapp.model.Movie;
import com.movieapp.model.Show;
import com.movieapp.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class ShowService {
    public void saveShow(Show show) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.persist(show);
        tx.commit();
        session.close();
    }

    public List<Show> getShowsByMovie(Movie movie) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Show> query = session.createQuery("FROM Show WHERE movie = :movie", Show.class);
        query.setParameter("movie", movie);
        List<Show> shows = query.list();
        session.close();
        return shows;
    }
}