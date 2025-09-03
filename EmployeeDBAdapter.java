package exercise;

public class EmployeeDBAdapter implements Employee {
    private EmployeeDB employeeDB;
    public EmployeeDBAdapter(EmployeeDB employeeDB) {
        this.employeeDB = employeeDB;
    }

    @Override
    public String getId() {
        int employeeId = employeeDB.getId();
        return Integer.toString(employeeId);
    }

    @Override
    public String getFirstName() {
        return employeeDB.getFirstName();
    }

    @Override
    public String getLastName() {
        return employeeDB.getSurname();
    }

    @Override
    public String getEmail() {
       return employeeDB.getEmailAddress();
    }
    
}
