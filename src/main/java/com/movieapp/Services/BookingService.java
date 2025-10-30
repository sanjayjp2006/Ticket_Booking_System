package com.movieapp.services;

import com.movieapp.model.Booking;
import com.movieapp.model.Customer;
import com.movieapp.utils.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class BookingService {
    public void saveBooking(Booking booking) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.persist(booking);
        tx.commit();
        session.close();
    }

    public List<Booking> getBookingsByCustomer(Customer customer) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Booking> query = session.createQuery("FROM Booking WHERE customer = :customer", Booking.class);
        query.setParameter("customer", customer);
        List<Booking> bookings = query.list();
        session.close();
        return bookings;
    }
}