package com.dao;

import com.library.DBConnection;

import com.model.Member;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MemberDAO implements MemberDAOInterface {

    private static final Logger logger = LoggerFactory.getLogger(MemberDAO.class);
    private static MemberDAO instance;
    
    private MemberDAO() {
    	
    }
    
    public static MemberDAO  getInstance() {
    	if(instance == null) {
    		instance = new MemberDAO();
    	}
    	return instance;
    }
    
    
    private Member mapResultSetToMember(ResultSet rs) throws SQLException {
        return new Member(
        		   rs.getInt(DBConstants.MEMBER_ID),
                   rs.getString(DBConstants.NAME),
                   rs.getString(DBConstants.EMAIL),
                   rs.getString(DBConstants.PHONE)
        );
    }
    

    public boolean insertMember(Member member) throws SQLException {
        if (checkDuplicateEmailOrPhone(member.getEmail(), member.getPhone(), null)) {
            logger.warn("Duplicate email or phone found during insert: {}, {}", member.getEmail(), member.getPhone());
            return false;
        }



        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQLQueries.INSERT_MEMBER)) {

            stmt.setString(1, member.getName());
            stmt.setString(2, member.getEmail());
            stmt.setString(3, member.getPhone());

            int result = stmt.executeUpdate();
            logger.info("Insert member result: {}", result > 0 ? "Success" : "Failed");
            return result > 0;

        } catch (SQLException e) {
            logger.error("SQL error while inserting member: {}", member, e);
            throw e;
        }
    }

    public List<Member> getAllMembers() throws SQLException {
        List<Member> members = new ArrayList<>();
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQLQueries.SELECT_ALL_MEMBERS);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                
                members.add(mapResultSetToMember(rs));
            }

            logger.info("Fetched {} members from database.", members.size());

        } catch (SQLException e) {
            logger.error("Error while fetching all members", e);
            throw e;
        }

        return members;
    }

    public Member getMemberByName(String name) throws SQLException {
        if (name == null) {
            logger.warn("Null name provided for getMemberByName");
            return null;
        }

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQLQueries.GET_MEMBER_BY_NAME)) {

            stmt.setString(1, name.toLowerCase());

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    logger.info("Member found with name: {}", name);
                    return mapResultSetToMember(rs);
                } else {
                    logger.info("No member found with name: {}", name);
                }
            }
        } catch (SQLException e) {
            logger.error("SQL error in getMemberByName for name: {}", name, e);
            throw e;
        }

        return null;
    }

    public boolean updateMember(String name, Member updatedMember) throws SQLException {
    		

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement findStmt = conn.prepareStatement(SQLQueries.GET_MEMBER_BY_NAME)) {
    

            findStmt.setString(1, name.toLowerCase());
            ResultSet rs = findStmt.executeQuery();
        	
            if (!rs.next()) {
                logger.warn("No member found with name to update: {}", name);
                return false;
            }

            int memberId = rs.getInt(DBConstants.MEMBER_ID);
          
            if (checkDuplicateEmailOrPhone(updatedMember.getEmail(), updatedMember.getPhone(), memberId)) {
                logger.warn("Duplicate email or phone for member update: email={}, phone={}, id={}",
                        updatedMember.getEmail(), updatedMember.getPhone(), memberId);
                return false;
            }
   
            try (PreparedStatement updateStmt = conn.prepareStatement(SQLQueries.UPDATE_MEMBER)) {
                updateStmt.setString(1, updatedMember.getEmail());
                updateStmt.setString(2, updatedMember.getPhone());
                updateStmt.setString(3, updatedMember.getName());
                updateStmt.setString(4, name.toLowerCase());
              
                int rowsUpdated = updateStmt.executeUpdate();
                logger.info("Update result for member '{}': {}", name, rowsUpdated > 0 ? "Success" : "Failed");
                return rowsUpdated > 0;
            }
            

        } catch (SQLException e) {
      
            logger.error("Error while updating member: {}", updatedMember, e);
            throw e;
        }
    }

    public boolean checkDuplicateEmailOrPhone(String email, String phone, Integer excludeMemberId) throws SQLException {
        String query;
        boolean isDuplicate = false;

        if (excludeMemberId == null) {
            query = SQLQueries.CHECK_DUPLICATE_EMAIL_OR_PHONE; 
        } else {
            query = SQLQueries.CHECK_DUPLICATE_WITH_EXCLUSION;
        }

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, email);
            stmt.setString(2, phone);
            if (excludeMemberId != null) {
                stmt.setInt(3, excludeMemberId);
            }

            ResultSet rs = stmt.executeQuery();
            isDuplicate = rs.next();

            logger.debug("Duplicate check ",
                    email, phone, excludeMemberId, isDuplicate);
            return isDuplicate;

        } catch (SQLException e) {
            logger.error("Error checking duplicate email/phone: email={}, phone={}", email, phone, e);
            throw e;
        }
    }


    public boolean deleteMember(String name) throws SQLException {
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQLQueries.DELETE_MEMBER)) {

            stmt.setString(1, name.toLowerCase());
            int rowsDeleted = stmt.executeUpdate();
            logger.info("Delete result for member '{}': {}", name, rowsDeleted > 0 ? "Success" : "Failed");
            return rowsDeleted > 0;

        } catch (SQLException e) {
            logger.error("Error while deleting member with name: {}", name, e);
            throw e;
        }
    }

    public Member getMemberById(int id) throws SQLException {
        if (id <= 0) {
            logger.warn("Invalid member ID: {}", id);
            return null;
        }

       
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(SQLQueries.GET_MEMBER_BY_ID)) {

            stmt.setInt(1, id);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    logger.info("Member found with ID: {}", id);
                    return mapResultSetToMember(rs);
                } else {
                    logger.info("No member found with ID: {}", id);
                }
            }
        } catch (SQLException e) {
            logger.error("SQL error while fetching member by ID: {}", id, e);
            throw e;
        }

        return null;
    }



}
