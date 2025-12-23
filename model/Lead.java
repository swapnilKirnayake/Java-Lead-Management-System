package model;

public class Lead {
    
    private String name;
    private String email;
    private String phone;
    private String city;
    private String owner;
    
    public Lead(String name, String email, String  phone, String city, String owner){
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.city = city;
        this.owner = owner;

    }

    public String getName(){ return name; }
    public String getEmail(){ return email;}
    public String getPhone(){ return phone;}
    public String getCity(){ return city;}
    public String getOwner(){ return owner;}

    public String toFileString(){
        return name + "," + email + "," + phone + "," + city + "," +owner;
    }

    public static Lead fromFileString(String line){
        String[] p = line.split(",");
        return new Lead(p[0], p[1], p[2], p[3], p[4]);
    }


}


