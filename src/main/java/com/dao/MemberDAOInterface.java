package com.dao;

import java.sql.SQLException;
import java.util.List;


import com.model.Member;

public interface MemberDAOInterface {

	boolean insertMember(Member Member) throws SQLException;
	List<Member> getAllMembers() throws SQLException;
	Member getMemberByName(String name) throws SQLException;
	Member getMemberById(int id)  throws SQLException;
	boolean updateMember(String name, Member updatedMember)  throws SQLException;
	boolean deleteMember(String name) throws SQLException;
	
}
