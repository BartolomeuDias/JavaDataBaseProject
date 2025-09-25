package entities;

import java.util.Date;

import annotations.Column;
import annotations.Entity;
import annotations.GeneratedValue;
import annotations.Id;
import annotations.ManyToOne;

@Entity(tableName = "Booking")
public class Booking {
	@Id
    @GeneratedValue
    @Column(name = "booking_id", nullable = false)
    private Integer bookingId;

    @ManyToOne(columnName = "client_id")
    @Column(name = "client_id", nullable = false)
    private Client client;

    @ManyToOne(columnName = "hotelroom_id")
    @Column(name = "hotelroom_id", nullable = false)
    private HotelRoom hotelRoom;

    @Column(name = "check_in", nullable = false)
    private Date checkIn;

    @Column(name = "check_out", nullable = false)
    private Date checkOut;

    public Integer getBookingId() {
        return bookingId;
    }

    public void setBookingId(Integer bookingId) {
        this.bookingId = bookingId;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public HotelRoom getHotelRoom() {
        return hotelRoom;
    }

    public void setHotelRoom(HotelRoom hotelRoom) {
        this.hotelRoom = hotelRoom;
    }

    public Date getCheckIn() {
        return checkIn;
    }

    public void setCheckIn(Date checkIn) {
        this.checkIn = checkIn;
    }

    public Date getCheckOut() {
        return checkOut;
    }

    public void setCheckOut(Date checkOut) {
        this.checkOut = checkOut;
    }
}
