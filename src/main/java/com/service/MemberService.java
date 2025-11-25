package com.service;

import java.sql.SQLException;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import com.dao.MemberDAO;
import com.dao.MemberDAOInterface;
import com.model.Member;

public class MemberService {
	private static final Logger logger = LoggerFactory.getLogger(MemberService.class);
    private static MemberService instance;
    private final MemberDAOInterface memberDAO;

    public  MemberService( MemberDAOInterface memberDAO) {
        this.memberDAO =memberDAO;
    }
    public static MemberService getInstance() {
        if (instance == null) {
            instance = new MemberService(MemberDAO.getInstance()); 
        }
        return instance;
    }
    
    
    public Member getMemberByName(String name) {
        logger.info("Fetching member with name: {}", name);

        if (name == null || name.isBlank()) {
            logger.warn("Provided member name is null or empty.");
            return null;
        }

        try {
            Member member = memberDAO.getMemberByName(name.trim().toLowerCase());
            
            if (member != null) {
                logger.info("Member found: ID={}, Name={}, Email={}, Phone={}",
                        member.getMemberId(),
                        member.getName(),
                        member.getEmail(),
                        member.getPhone());
                System.out.println("heyy i am here");
            } else {
                logger.warn("No member found with name: {}", name);
            }

            return member;
        } catch (SQLException e) {
            logger.error("Database error while fetching member with name: {}", name, e);
        } catch (Exception e) {
            logger.error("Unexpected error while fetching member with name: {}", name, e);
        }

        return null;
    }
    
    public Member getMemberById(int id) {
        logger.info("Fetching member with id: {}",id);

        if (id<=0 ) {
            logger.warn("Provided member id is not Available.");
            return null;
        }

        try {
            Member member = memberDAO.getMemberById(id);
            
            if (member != null) {
                logger.info("Member found: ID={}, Name={}, Email={}, Phone={}",
                        member.getMemberId(),
                        member.getName(),
                        member.getEmail(),
                        member.getPhone());
                System.out.println("heyy i am here");
            } else {
                logger.warn("No member found with id: {}", id);
            }

            return member;
        } catch (SQLException e) {
            logger.error("Database error while fetching member with id: {}", id, e);
        } catch (Exception e) {
            logger.error("Unexpected error while fetching member with id: {}", id, e);
        }

        return null;
    }
    
    public boolean addMember(Member member) {
        logger.info("Attempting to add new member: {}", member);

        if (member == null) {
            logger.warn("Cannot add null member.");
            return false;
        }

     
        if (member.getName() == null || member.getName().isBlank()) {
            logger.warn("Member name is missing.");
            return false;
        }

        if (member.getEmail() == null || !isValidEmail(member.getEmail())) {
            logger.warn("Invalid email address: {}", member.getEmail());
            return false;
        }

        
        if (member.getPhone() == null || !isValidPhone(member.getPhone())) {
            logger.warn("Invalid phone number: {}", member.getPhone());
            return false;
        }

        try {
            boolean inserted = memberDAO.insertMember(member);
            if (inserted) {
                logger.info("Member added successfully: {}", member);
                return true;
            } else {
                logger.error("Failed to add member to the database: {}", member);
            }
        } catch (SQLException e) {
            logger.error("SQL Exception while adding member: {}", member.getName(), e);
        } catch (Exception e) {
            logger.error("Unexpected error while adding member: {}", member.getName(), e);
        }

        return false;
    }


    private boolean isValidEmail(String email) {
        
        String emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";
        return  email.matches(emailRegex);
    }

    private boolean isValidPhone(String phone) {
        
        String phoneRegex = "^[6-9]\\d{9}$";
        return phone.matches(phoneRegex);
    }
    
    
  

    public void getAllMembers() {
        try {
            List<Member> members = memberDAO.getAllMembers(); 

            if (members == null || members.isEmpty()) {
                logger.info("No members found in the database.");
            } else {
                logger.info("--- Member List ---");
                for (Member member : members) {
                    logger.info("ID: {}, Name: {}, Email: {}, Phone: {}",
                            member.getMemberId(),
                            member.getName(),
                            member.getEmail(),
                            member.getPhone());
                }
            }
        } catch (SQLException e) {
            logger.error("Failed to retrieve members from the database.", e);
        }
    }
    
    public boolean updateMember(Member existmember,Member updateMember ) {
        if (updateMember== null) {
            logger.warn("Invalid member object ");
            return false;
        }
        
        if (updateMember.getEmail() == null || !isValidEmail(updateMember.getEmail())) {
            logger.warn("Invalid email address: {}", updateMember.getEmail());
            return false;
        }

        
        if (updateMember.getPhone() == null || !isValidPhone(updateMember.getPhone())) {
            logger.warn("Invalid phone number: {}", updateMember.getPhone());
            return false;
        }

        System.out.println("hello3");
        try {
            boolean updated = memberDAO.updateMember(existmember.getName() , updateMember);
            System.out.println("hello7");
            if (updated) {
                logger.info("Member updated successfully: {}");
                return true;
            } else {
                logger.warn("No Member found to update with name: {}");
                return false;
            }
        } catch (SQLException e) {
        	 System.out.println("hello5p");
            logger.error("Database error while updating member with name: {}", e);
        } catch (Exception e) {
            logger.error("Unexpected error while updating member with name: {}", e);
        }
        return false;
    }
    
    public boolean deleteMember(String name) {
    	if(name==null || name.isBlank() ) {
    		logger.warn("Invalid name");
    		return false;
    	}
    	try {
            boolean deleted = memberDAO.deleteMember(name);
            if (deleted) {
                logger.info("member deleted successfully: {}");
                return true;
            } else {
                logger.warn("No member found");
                return false;
            }
        } catch (SQLException e) {
            logger.error("Database error while deleting member: {}", e);
        } catch (Exception e) {
            logger.error("Unexpected error while deleting member: {}", e);
        }
        return false;
    	
    }
    
    


    

}
