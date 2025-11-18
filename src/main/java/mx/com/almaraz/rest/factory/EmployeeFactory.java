package mx.com.almaraz.rest.factory;

import jakarta.enterprise.context.ApplicationScoped;
import lombok.Data;
import mx.com.almaraz.rest.model.EmployeeDto;

import java.util.ArrayList;
import java.util.List;

@Data
@ApplicationScoped
public class EmployeeFactory {

    private List<EmployeeDto> employees;

    public EmployeeFactory(){
        employees = new ArrayList<>();
        EmployeeDto emp1 = new EmployeeDto();
        emp1.setId(1);
        emp1.setNames("Gari");
        emp1.setLastName("Almaraz");
        employees.add(emp1);
    }

    public List<EmployeeDto> get(){
        return this.employees;
    }

    public List<EmployeeDto> set(EmployeeDto employeeDto){
        this.employees.add(employeeDto);
        return this.employees;
    }

    public void update(EmployeeDto employeeDto){
        this.employees.stream().filter(employee -> employee.getId() == employeeDto.getId()).forEach(employees -> {
            employees.setNames(employeeDto.getNames());
            employees.setLastName(employeeDto.getLastName());
        });
    }
    
    public void remove(int id){
        this.employees.removeIf( employeeDto -> employeeDto.getId() == id);
    }
}
