package repositories;

import java.util.List;

import entities.Booking;

public interface BookingRepository {
    void save(Booking booking);
    Booking findById(Integer id);
    List<Booking> findAll();
    void update(Booking booking);
    void deleteById(Integer id);
}
