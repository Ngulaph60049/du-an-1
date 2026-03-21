package dao.impl;

import java.util.List;

public interface ICommonDAO<Entity, ID> {
    int insert(Entity entity);
    int update(Entity entity);
    int delete(ID id);
    Entity findByID(ID id);
    List<Entity> findAll();
    List<Entity> findBySQL(String sql, Object... values);
}