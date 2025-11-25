package com.library;



import java.util.Scanner;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
 
import com.model.Member;
import com.service.MemberService;
 
public class MemberHandler {
    private static final Logger logger = LoggerFactory.getLogger(MemberHandler.class);
 
    private final Scanner scanner;
    private final MemberService memberService;
 
    public MemberHandler(Scanner scanner, MemberService memberService) {
        this.scanner = scanner;
        this.memberService = memberService;
    }
 
    public void addMember() {
        try {
            String name = InputUtils.readString(scanner, "Enter Name: ", false).toLowerCase();
            String email = InputUtils.readString(scanner, "Enter Email: ", false).toLowerCase();
            String phone = InputUtils.readString(scanner, "Enter Phone: ", false);
 
            Member existing = memberService.getMemberByName(name);
            if (existing != null) {
                logger.warn("Member with name '{}' already exists.", name);
                return;
            }
 
            Member newMember = new Member(name, email, phone);
            boolean success = memberService.addMember(newMember);
            if (success) logger.info("New member added successfully: {}", newMember);
            else logger.error("Failed to add new member: {}", newMember);
 
        } catch (Exception e) {
            logger.error("Error adding member", e);
        }
    }
 
    public void viewAllMembers() {
        memberService.getAllMembers();
    }
 
    public void getMemberByName() {
        try {
            String name = InputUtils.readString(scanner, "Enter Name: ", false).toLowerCase();
            Member member = memberService.getMemberByName(name);
            if (member != null) {
                System.out.printf("ID: %d, Name: %s, Email: %s, Phone: %s%n",
                        member.getMemberId(), member.getName(), member.getEmail(), member.getPhone());
            } else {
                logger.info("No member found with name: {}", name);
            }
        } catch (Exception e) {
            logger.error("Error fetching member by name", e);
        }
    }
 
    public void updateMember() {
        try {
            String name = InputUtils.readString(scanner, "Enter Member Name to update: ", false).toLowerCase();
            Member existing = memberService.getMemberByName(name);
            if (existing == null) {
                logger.warn("No member found with name: {}", name);
                return;
            }
 
            String updatedName = InputUtils.readString(scanner, "Enter Updated Name (leave blank to keep current): ", true);
            String updatedEmail = InputUtils.readString(scanner, "Enter Updated Email (leave blank to keep current): ", true);
            String updatedPhone = InputUtils.readString(scanner, "Enter Updated Phone (leave blank to keep current): ", true);
            System.out.println("hello1");
            Member updatedMember = new Member(
            		existing.getMemberId(),
                    updatedName.isBlank() ? existing.getName() : updatedName,
                    updatedEmail.isBlank() ? existing.getEmail() : updatedEmail,
                    updatedPhone.isBlank() ? existing.getPhone() : updatedPhone);
            System.out.println("hello2");
            boolean success = memberService.updateMember(existing, updatedMember);
            System.out.println("hello8");
            if (success) logger.info("Member updated successfully: {}", updatedMember);
            
            else logger.error("Failed to update member: {}", updatedMember);
            System.out.println("hello9");
        } catch (Exception e) {
            logger.error("Error updating member", e);
        }
    }
 
    public void deleteMember() {
        try {
            String name = InputUtils.readString(scanner, "Enter Member Name: ", false).toLowerCase();
            Member member = memberService.getMemberByName(name);
            if (member != null) {
                memberService.deleteMember(name);
                logger.info("Member deleted successfully: {}", name);
            } else {
                logger.warn("No member found with name: {}", name);
            }
        } catch (Exception e) {
            logger.error("Error deleting member", e);
        }
    }
}