package com.robby.swingjdbc.dao;

import java.sql.SQLException;
import java.util.List;

public interface DaoService<T> {
    List<T> getAll() throws ClassNotFoundException, SQLException;
    int add(T t) throws ClassNotFoundException, SQLException;

}
