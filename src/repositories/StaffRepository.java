package repositories;

import java.util.List;

import entities.Staff;

public interface StaffRepository {
    void save(Staff staff);
    Staff findById(Integer id);
    List<Staff> findAll();
    void update(Staff staff);
    void deleteById(Integer id);
}
