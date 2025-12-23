package service;

import model.Lead;
import java.io.*;
import java.util.*;

public class LeadService {
    
    private static final String FILE = "leads.txt";

    //create 
    public static void addLead(Lead lead) throws IOException {
        if (leadExists(lead.getEmail(), lead.getOwner())) {
            throw new IOException("Lead Already Exists");
        }

        try (FileWriter fw = new FileWriter(FILE, true)) {
            fw.write(lead.toFileString() + "\n");
        }
    }

    //Read (Only owners Leads)
    public static List<Lead> getLeadByOwner(String owner) throws IOException {
        List<Lead> result = new ArrayList<>();
        for (Lead l : getAllLeads()) {
            if(l.getOwner().equalsIgnoreCase(owner)){
                result.add(l);
            }           
        }
        return result;
    }

    //Delete
    public static void deleteLead(String email, String owner) throws IOException {
        List<Lead> all = getAllLeads();
        boolean found = false;

        try(FileWriter fw = new FileWriter(FILE)){
            for(Lead l : all){
                if (l.getEmail().equalsIgnoreCase(email) && l.getOwner().equalsIgnoreCase(owner)){
                    found = true;
                    continue;
                }
                fw.write(l.toFileString() + "\n");
            }
        }

    if(!found){
        throw new IOException("Lead not found");
    }
    }

    //HELPERS 
    private static boolean leadExists(String email, String owner) throws IOException {
        for (Lead l : getAllLeads()){
            if(l.getEmail().equalsIgnoreCase(email) && l.getOwner().equalsIgnoreCase(owner)){
                return true;
            }
        }
        return false;
    }

    private static List<Lead> getAllLeads() throws IOException {
        List<Lead> leads = new ArrayList<>();
        File file = new File(FILE);
        if(!file.exists()) return leads;

        try (BufferedReader br = new BufferedReader(new FileReader(file))){
            String line;
            while((line = br.readLine()) != null){
                leads.add(Lead.fromFileString(line));
            }
        }
        return leads;
    }

}
