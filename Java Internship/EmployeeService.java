import java.io.*;
import java.util.ArrayList;

public class EmployeeService {
    private ArrayList<Employee> employees = new ArrayList<>();
    private final String FILE_NAME = "employees.csv";

    public EmployeeService() {
        loadData();
    }

    // CREATE
    public void addEmployee(Employee e) {
        employees.add(e);
        saveData();
    }

    // READ
    public ArrayList<Employee> getAllEmployees() {
        return employees;
    }

    // UPDATE
    public boolean updateEmployee(int id, String name, String dept, double salary) {
        for (Employee e : employees) {
            if (e.getId() == id) {
                e.setName(name);
                e.setDepartment(dept);
                e.setSalary(salary);
                saveData();
                return true;
            }
        }
        return false;
    }

    // DELETE
    public boolean deleteEmployee(int id) {
        boolean removed = employees.removeIf(e -> e.getId() == id);
        if (removed) saveData();
        return removed;
    }

    // SAVE TO FILE
    private void saveData() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            out.writeObject(employees);
        } catch (IOException ex) {
            System.out.println("Error saving data.");
        }
    }

    // LOAD FROM FILE
    private void loadData() {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            employees = (ArrayList<Employee>) in.readObject();
        } catch (Exception ex) {
            employees = new ArrayList<>(); // New list if no file exists
        }
    }
}
 
  
