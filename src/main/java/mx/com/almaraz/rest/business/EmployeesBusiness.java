package mx.com.almaraz.rest.business;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.core.HttpHeaders;
import lombok.extern.slf4j.Slf4j;
import mx.com.almaraz.rest.factory.EmployeeFactory;
import mx.com.almaraz.rest.model.EmployeeDto;
import mx.com.almaraz.rest.service.EmployeesService;

import java.util.List;

@Slf4j
@ApplicationScoped
public class EmployeesBusiness implements EmployeesService {


    @Inject
    private EmployeeFactory employeeFactory;

    /**
     * {@inheritDoc}
     */
    @Override
    public List<EmployeeDto> getEmployees(HttpHeaders headers) {


        return employeeFactory.get();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void setEmployee(HttpHeaders headers, EmployeeDto request) {

        employeeFactory.set(request);

    }

    /**
     * {@inheritDoc}
     */
    @Override
    public EmployeeDto updateEmployee(HttpHeaders headers, EmployeeDto request) {
        employeeFactory.update(request);
        return employeeFactory.get().stream().filter(employeeDto -> employeeDto.getId() == request.getId()).findFirst().get();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public void deleteEmployee(HttpHeaders headers, int id) {
        employeeFactory.remove(id);
    }

}
