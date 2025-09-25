package repositories;

import java.util.List;

import entities.HotelRoom;

public interface HotelRoomRepository {
    void save(HotelRoom hotelRoom);
    HotelRoom findById(Integer id);
    List<HotelRoom> findAll();
    void update(HotelRoom hotelRoom);
    void deleteById(Integer id);
}