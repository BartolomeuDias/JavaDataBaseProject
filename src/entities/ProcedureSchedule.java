package entities;

import java.util.Date;

import annotations.Column;
import annotations.Entity;
import annotations.GeneratedValue;
import annotations.Id;
import annotations.ManyToOne;

@Entity(tableName = "ProcedureSchedule")
public class ProcedureSchedule {
	@Id
    @GeneratedValue
    @Column(name = "schedule_id", nullable = false)
    private Integer scheduleId;

    @ManyToOne(columnName = "procedure_id")
    @Column(name = "procedure_id", nullable = false)
    private ProcedureEntity procedure;

    @ManyToOne(columnName = "room_id")
    @Column(name = "room_id", nullable = false)
    private RoomProcedure room;

    @ManyToOne(columnName = "staff_id")
    @Column(name = "staff_id", nullable = false)
    private Staff staff;

    @ManyToOne(columnName = "client_id")
    @Column(name = "client_id", nullable = false)
    private Client client;

    @Column(name = "date_time", nullable = false)
    private Date dateTime;

    public Integer getScheduleId() {
        return scheduleId;
    }

    public void setScheduleId(Integer scheduleId) {
        this.scheduleId = scheduleId;
    }

    public ProcedureEntity getProcedure() {
        return procedure;
    }

    public void setProcedure(ProcedureEntity procedure) {
        this.procedure = procedure;
    }

    public RoomProcedure getRoom() {
        return room;
    }

    public void setRoom(RoomProcedure room) {
        this.room = room;
    }

    public Staff getStaff() {
        return staff;
    }

    public void setStaff(Staff staff) {
        this.staff = staff;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public Date getDateTime() {
        return dateTime;
    }

    public void setDateTime(Date dateTime) {
        this.dateTime = dateTime;
    }
}
