package ui;

import model.Lead;
import service.LeadService;
import java.util.*;
import java.io.IOException;;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name (Owner) : ");
        String owner = sc.nextLine();

        while(true){
            System.out.println("\n1. Add Lead 2. View Leads 3. Delete Lead 4. Exit");
            System.out.println("Choose an option  : ");
            int ch = sc.nextInt();
            sc.nextLine();

            try{
                if(ch == 1){
                    System.out.println("Name : ");
                    String name = sc.nextLine();

                    System.out.println("Email : ");
                    String email = sc.nextLine();

                    System.out.println("Phone : ");
                    String phone = sc.nextLine();

                    System.out.println("City : ");
                    String city = sc.nextLine();

                    Lead lead = new Lead(name, email, phone, city, owner);
                    LeadService.addLead(lead);
                    System.out.println("Lead Added Successfully! ");

                }else if(ch == 2){
                    List<Lead> leads = LeadService.getLeadByOwner(owner);
                    for (Lead l : leads){
                        System.out.println(l.getName() + "|" + l.getEmail() + "|" + l.getPhone() +"|" + l.getCity() + "|");

                    }
                    
                }else if(ch == 3){
                    System.out.println("Enter lead Email to delete : ");
                    String email = sc.nextLine();LeadService.deleteLead(email, owner);
                    System.out.println("Lead Deleted Successfully! ");

                }else if(ch == 4){
                    break;
                }           
             } catch(IOException e){
                System.out.println(e.getMessage());
             }

}
                sc.close();

    }
}
