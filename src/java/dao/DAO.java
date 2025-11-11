package dao;

import util.DBUtil;
import java.sql.Connection;
import java.sql.SQLException;

public class DAO {
    public DAO() {
    }
    protected Connection getConnection() throws SQLException {
        return DBUtil.getConnection();
    }
}
