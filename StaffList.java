import java.util.*;
import java.io.*;

public class StaffList {

    private String staffStringPath = "BankStaff.csv";

    private String username;
    private String password;
    private int id;
    private String role;


    public Map<Integer, Staff> readFile(){

        Map<String, Integer> headerMap = headerMapping();
        Map<Integer, Staff> staff = new HashMap<>();

        try(BufferedReader reader = new BufferedReader(new FileReader(staffStringPath))){
            String line;
            reader.readLine();

            while((line = reader.readLine()) != null){
                String[] data = line.split(",");
                if(data.length == headerMap.size()){
                    try{

                        username = data[headerMap.get("username")];
                        password = data[headerMap.get("password")];
                        id = Integer.parseInt(data[headerMap.get("id")]);
                        role = data[headerMap.get("role")];
                    
                        switch(role.toLowerCase()){
                            case "teller":
                                Staff teller = new Teller(username, password, id, role);
                                staff.put(id, teller);
                                break;

                            case "personal_banker":
                                Staff personalBanker = new PersonalBanker(username, password, id, role);
                                staff.put(id, personalBanker);
                                break;

                            case "supervisor":
                                Staff supervisor = new Supervisor(username, password, id, role);
                                staff.put(id, supervisor);
                                break;

                            default:
                                System.out.println("Unknown role: " + role);
                        }

                    }catch(NumberFormatException e){
                        System.out.println("Error parsing line: " + line);
                    }
                }

            }


        }catch(IOException exception){
            System.out.println("Error reading file: " + exception.getMessage());
        }

        return staff;

    }

    private Map<String, Integer> headerMapping(){

        Map<String, Integer> headerMap = new HashMap<>();

        try(BufferedReader reader = new BufferedReader(new FileReader(staffStringPath))){
            String headerline;

            while((headerline = reader.readLine()) != null){
                String[] header = headerline.split(",");

                for(int i = 0; i < header.length; i++){
                    headerMap.put(header[i].trim(), i);
                }

                break;
            }

        }catch(IOException e){
            System.out.println("Error reading file: " + e.getMessage());
        }

        return headerMap;

    }

    public void removeStaff(int terminatedstaffId){
        Map<String, Integer> headerMap = headerMapping();
        List<String[]> lines = new ArrayList<>();

        try(BufferedReader reader = new BufferedReader(new FileReader(staffStringPath))){
            reader.readLine(); // Skip header
            String line;

            while((line = reader.readLine()) != null){
                
                String[] fields = line.split(",");
                // Only add lines that do not match the terminated staff ID
                if(fields.length > 0 && Integer.parseInt(fields[headerMap.get("id")]) != terminatedstaffId){
                    lines.add(fields);
                }
            }

        }catch(IOException e){
            System.out.println("Error reading file: " + e.getMessage());
        }

        try(BufferedWriter writer = new BufferedWriter(new FileWriter(staffStringPath))){
            // Write header
            writer.write(String.join(",", headerMap.keySet()));
            writer.newLine();

            // Write remaining lines
            for(String[] fields : lines){
                writer.write(String.join(",", fields));
                writer.newLine();
            }

            System.out.println("Staff member with ID " + terminatedstaffId + " has been removed.");
            
        }catch(IOException e){
            System.out.println("Error reading file: " + e.getMessage());
        }

    }

    public void addStaff(int staffId, String username, String password, String role) {
        Map<String, Integer> headerMap = headerMapping();
        List<String[]> lines = new ArrayList<>();

        try(BufferedReader reader = new BufferedReader(new FileReader(staffStringPath))){
            String line;
            reader.readLine(); // Skip header

            while((line = reader.readLine()) != null){
                lines.add(line.split(","));
            }
        }catch(IOException e){
            System.out.println("Error reading file: " + e.getMessage());
        }

        try(BufferedWriter writer = new BufferedWriter(new FileWriter(staffStringPath))){
            // Write header
            writer.write(String.join(",", headerMap.keySet()));
            writer.newLine();

            // Write existing lines
            for(String[] fields : lines){
                writer.write(String.join(",", fields));
                writer.newLine();
            }

            // Add new staff member
            String[] newStaff = new String[headerMap.size()];

            newStaff[headerMap.get("username")] = username;
            newStaff[headerMap.get("password")] = password;
            newStaff[headerMap.get("id")] = String.valueOf(staffId);
            newStaff[headerMap.get("role")] = role;

            writer.write(String.join(",", newStaff));
            writer.newLine();

            System.out.println("New staff member added: " + username);

    } catch(IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }

    }

}
