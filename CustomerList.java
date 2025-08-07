import java.util.*;
import java.io.*;


public class CustomerList {

    private String customerStringPath = "CustomerList.csv";

    private String username;
    private String password;
    private int id;
    private int accountNumber;
    private Double balance;

    public Map<Integer, Customer> readFile(){

        Map<String, Integer> headerMap = headerMapping();
        Map<Integer, Customer> customers = new HashMap<>();

        try(BufferedReader reader = new BufferedReader(new FileReader(customerStringPath))){
            String line;
            reader.readLine(); // Skip header

            while((line = reader.readLine()) != null){
                String[] data = line.split(",");

                if(data.length == headerMap.size()){
                    try{

                        username = data[headerMap.get("username")];
                        password = data[headerMap.get("password")];
                        id = Integer.parseInt(data[headerMap.get("id")]);
                        balance = Double.parseDouble(data[headerMap.get("balance")]);
                        accountNumber = Integer.parseInt(data[headerMap.get("accountNumber")]);
                        

                        Customer customer = new Customer(username, password, id, accountNumber, balance);
                        customers.put(id, customer);

                    }catch(NumberFormatException e){
                        System.out.println("Error parsing line: " + line);
                    }
                }
            }

        }catch(IOException exception){
            System.out.println("Error reading file: " + exception.getMessage());
        }

        return customers;
    }

    private Map<String, Integer> headerMapping(){

        Map<String, Integer> headerMap = new HashMap<>();

        try(BufferedReader reader = new BufferedReader(new FileReader(customerStringPath))){
            String headerLine = reader.readLine(); // Read the header line
            
            if(headerLine != null){
                String[] header = headerLine.split(",");

                for(int i = 0; i < header.length; i++){
                    headerMap.put(header[i].trim(), i); 
                }
            }

        }catch(IOException e){
            System.out.println("Error reading file: " + e.getMessage());
        }

        return headerMap;

    }

    public void modifyBalance(Customer customer, double newBalance){
        List<String[]> lines = new ArrayList<>();
        String line;

        // Read the CSV file into memory
        try (BufferedReader br = new BufferedReader(new FileReader(customerStringPath))){
            br.readLine(); // Skip header line

            while ((line = br.readLine()) != null) {
                lines.add(line.split(",")); // Assuming comma as delimiter
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
            return;
        }        
        // Modify the balance for the specified customer
        boolean customerFound = false;

        for (String[] fields : lines) {
            if (fields.length == 5) {
                try {
                    int csvCustomerId = Integer.parseInt(fields[2]);

                    if (csvCustomerId == customer.getId()) {
                        fields[3] = String.valueOf(newBalance);
                        customerFound = true;
                        break;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Error parsing customer ID from CSV line");
                }
            }
        }
        
        if (!customerFound) {
            System.out.println("Customer ID " + customer.getId() + " not found in CSV file");
        }

        // Write the updated lines back to the CSV file
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(customerStringPath))) {

            bw.write("username,password,id,balance,accountNumber"); // Write header to match CSV
            bw.newLine();
            
            for (String[] fields : lines) {
                bw.write(String.join(",", fields));
                bw.newLine();
            }
            System.out.println("CSV file updated successfully");

        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
            return;
        }

        System.out.println("Balance updated successfully for customer ID: " + customer.getId());

    }


    









    
}
