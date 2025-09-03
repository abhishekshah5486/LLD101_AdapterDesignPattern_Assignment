package exercise;

import java.util.*;

public class Client {
  public static void main(String[] args) {
    // Sample legacy data from three sources
    List<EmployeeCSV> csvRows = List.of(
      new EmployeeCSV("101,John,Doe,john.doe@acme.com"),
      new EmployeeCSV("102,Sarah,Lee,sarah.lee@acme.com")
    );
    List<EmployeeCSVAdapter> csvRowsAdapter = new ArrayList<>();
    csvRowsAdapter.add(new EmployeeCSVAdapter(csvRows.get(0)));
    csvRowsAdapter.add(new EmployeeCSVAdapter(csvRows.get(1)));

    List<EmployeeDB> dbRows = List.of(
      new EmployeeDB(201, "Ravi", "Kumar", "ravi.kumar@contoso.com"),
      new EmployeeDB(202, "Anita", "Sharma", "anita.sharma@contoso.com")
    );
    List<EmployeeDBAdapter> dbRowsAdapter = new ArrayList<>();
    dbRowsAdapter.add(new EmployeeDBAdapter(dbRows.get(0)));
    dbRowsAdapter.add(new EmployeeDBAdapter(dbRows.get(1)));
    
    List<EmployeeLDAP> ldapRows = List.of(
      new EmployeeLDAP(Map.of("uid","301","givenName","Wei","sn","Zhang","mail","wei.zhang@example.org")),
      new EmployeeLDAP(Map.of("uid","302","givenName","Elena","sn","Ga  rcia","mail","elena.garcia@example.org"))
    );
    List<EmployeeLDAPAdapter> ldapRowsAdapter = new ArrayList<>();
    ldapRowsAdapter.add(new EmployeeLDAPAdapter(ldapRows.get(0)));
    ldapRowsAdapter.add(new EmployeeLDAPAdapter(ldapRows.get(1)));

    // TODO: Wrap each legacy object with the right adapter and collect into one list
    List<Employee> all = new ArrayList<>();
    all.addAll(csvRowsAdapter);
    all.addAll(dbRowsAdapter);
    all.addAll(ldapRowsAdapter);

    EmployeePrinter.print(all);
  }
}
