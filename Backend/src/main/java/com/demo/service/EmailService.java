package com.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.demo.entity.Complaint;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendEmail(String to, String subject, String message) {
    	System.out.println("------ EMAIL SENDING START -------");
        System.out.println("To      : " + to);
        System.out.println("Subject : " + subject);
        System.out.println("Message : " + message);
        
        try {
        SimpleMailMessage mail = new SimpleMailMessage();
        mail.setFrom("smartsevaforpeople@gmail.com"); 
        mail.setTo(to);
        mail.setSubject(subject);
        mail.setText(message);
        mailSender.send(mail);
        System.out.println("------ EMAIL SENT SUCCESSFULLY ------");
        }catch(Exception e) {
        	System.out.println("------ EMAIL FAILED ------");
            e.printStackTrace();
        }
    }
    
public void sendComplaintResolvedEmail(String email, String userName, String tokenId) {
    String subject = "Your Complaint Has Been Resolved";
    String message =
            "Hello " + userName + ",\n\n" +
            "Your complaint with token ID: " + tokenId + " has been RESOLVED.\n\n" +
            "Thank you for using SmartSeva.\n\n" +
            "Regards,\nSmartSeva Team";

    sendEmail(email, subject, message);
}

public void sendNewComplaintAlertToAdmin(String adminEmail, Complaint c) {
    String subject = "New Complaint Submitted - SmartSeva";

    String message =
            "Hello Admin,\n\n" +
            "A new complaint has been submitted by: " + c.getUserName() + "\n\n" +
            "Category: " + c.getCategory() + "\n" +
            "Severity: " + c.getSeverity() + "\n" +
            "Location: " + c.getLocation() + "\n" +
            "Token ID: " + c.getId() + "\n\n" +
            "Please review it in the Admin Dashboard.\n\n" +
            "Regards,\nSmartSeva System";

    sendEmail(adminEmail, subject, message);
}

public void sendQueryToAdmin(String name, String email, String phone, String description) {

    String adminEmail = "smartsevaforpeople@gmail.com"; // your admin mail
    String subject = "New Query Received - SmartSeva";

    String message =
            "Hello Admin,\n\n" +
            "A new query about the website has been submitted.\n\n" +
            "Name: " + name + "\n" +
            "Email: " + email + "\n" +
            "Phone: " + phone + "\n\n" +
            "Description:\n" + description + "\n\n" +
            "Regards,\nSmartSeva System";

    sendEmail(adminEmail, subject, message);
}

//✅ USER MAIL WHEN GRIEVANCE IS SUBMITTED
public void sendGrievanceSubmittedEmailToUser(String userEmail, String userName, String tokenId) {

 String subject = "Your Grievance Has Been Submitted - SmartSeva";

 String message =
         "Hello " + userName + ",\n\n" +
         "Your grievance has been successfully submitted.\n\n" +
         "Token ID: " + tokenId + "\n\n" +
         "Our team will review it and keep you updated.\n\n" +
         "Regards,\nSmartSeva Team";

 sendEmail(userEmail, subject, message);
}

// ✅ USER MAIL WHEN STATUS = SEND TO DEPT (WITH CONTACT DETAILS)
public void sendSentToDepartmentEmailToUser(
        String userEmail,
        String userName,
        String tokenId,
        String category
) {

    System.out.println("✅ EMAIL SERVICE RECEIVED CATEGORY = " + category);

    String department = "Concerned Department";
    String contactPerson = "";
    String helpline = "";

    if (category != null) {
        String cat = category.toUpperCase();

        if (cat.contains("GARBAGE")) {
            department = "Municipal Department";
            contactPerson = "Mr.Ram (Sanitation Officer)";
            helpline = "1800-111-100";
        }
        else if (cat.contains("ROAD") || cat.contains("POTHOLE")) {
            department = "Roads & Transport Department";
            contactPerson = "Mr.Lohith (Road Inspector)";
            helpline = "1800-222-200";
        }
        else if (cat.contains("CHILD")) {
            department = "Child Welfare Department";
            contactPerson = "Ms. Anjali (Child Protection Officer)";
            helpline = "1098";
        }
    }

    String subject = "Your Grievance Has Been Sent to " + department + " - SmartSeva";

    String message =
            "Hello " + userName + ",\n\n" +
            "Your grievance with Token ID: " + tokenId + " has been forwarded to the:\n\n" +
            department + "\n\n" +

            (!contactPerson.isEmpty()
                    ? "Contact Person: " + contactPerson + "\nHelpline: " + helpline + "\n\n"
                    : "") +

            "The department team will now take further action.\n\n" +
            "Regards,\nSmartSeva Team";

    sendEmail(userEmail, subject, message);
}


}