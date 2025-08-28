package Dao.Impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import Dao.UserDao;
import model.User;

public class UserDaoImpl implements UserDao{
public Connection conn = null;
public PreparedStatement ps = null;
public ResultSet rs = null;
@Override
public User get(String username) {
	// TODO Auto-generated method stub
	return null;
}
}
