package com.club.service;

import com.club.dao.UserDao;
import com.club.entity.User;

import java.sql.SQLException;
import java.util.List;

/** 用户业务层 */
public class UserService {

    private final UserDao dao = new UserDao();

    public User login(String username, String password) throws SQLException {
        return dao.login(username, password);
    }

    /** 自助注册：校验账号是否已存在 */
    public String register(String username, String password, String realName, String studentNo, String phone) {
        if (username == null || username.trim().isEmpty()) return "账号不能为空";
        if (password == null || password.length() < 6) return "密码长度不能少于6位";
        if (realName == null || realName.trim().isEmpty()) return "姓名不能为空";
        try {
            if (dao.findByUsername(username.trim()) != null) return "账号已存在，请更换";
            dao.insertStudent(username.trim(), password, realName.trim(), studentNo, phone);
            return null;
        } catch (SQLException e) {
            e.printStackTrace();
            return "注册失败，请稍后重试";
        }
    }

    public List<User> listAll() throws SQLException {
        return dao.listAll();
    }

    public User findById(int id) throws SQLException {
        return dao.findById(id);
    }

    public boolean toggleStatus(int id) throws SQLException {
        User u = dao.findById(id);
        if (u == null) return false;
        return dao.updateStatus(id, u.getStatus() == 1 ? 0 : 1) > 0;
    }

    public boolean update(User u) throws SQLException {
        return dao.updateUser(u) > 0;
    }

    public boolean delete(int id) throws SQLException {
        return dao.delete(id) > 0;
    }

    public long countAll() throws SQLException { return dao.countAll(); }
    public long countStudents() throws SQLException { return dao.countByRole("STUDENT"); }
}
