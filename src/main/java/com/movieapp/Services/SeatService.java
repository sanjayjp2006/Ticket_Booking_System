package com.movieapp.services;

import com.movieapp.model.Seat;
import com.movieapp.model.Show;
import com.movieapp.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class SeatService {
    public void saveSeat(Seat seat) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.persist(seat);
        tx.commit();
        session.close();
    }

    public void updateSeat(Seat seat) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.merge(seat);
        tx.commit();
        session.close();
    }

    public List<Seat> getSeatsByShow(Show show) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Seat> query = session.createQuery("FROM Seat WHERE show = :show", Seat.class);
        query.setParameter("show", show);
        List<Seat> seats = query.list();
        session.close();
        return seats;
    }
}