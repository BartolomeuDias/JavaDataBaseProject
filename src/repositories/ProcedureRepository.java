package repositories;

import java.util.List;

import entities.ProcedureEntity;

public interface ProcedureRepository {
    void save(ProcedureEntity procedure);
    ProcedureEntity findById(Integer id);
    List<ProcedureEntity> findAll();
    void update(ProcedureEntity procedure);
    void deleteById(Integer id);
}
