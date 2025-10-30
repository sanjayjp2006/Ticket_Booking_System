package com.movieapp.services;

import com.movieapp.model.Movie;
import com.movieapp.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class MovieService {
    public void saveMovie(Movie movie) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.persist(movie);
        tx.commit();
        session.close();
    }

    public List<Movie> getAllMovies() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        List<Movie> movies = session.createQuery("FROM Movie", Movie.class).list();
        session.close();
        return movies;
    }
}