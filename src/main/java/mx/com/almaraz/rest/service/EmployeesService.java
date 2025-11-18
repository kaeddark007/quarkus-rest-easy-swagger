package mx.com.almaraz.rest.service;

import jakarta.ws.rs.core.HttpHeaders;
import mx.com.almaraz.rest.model.EmployeeDto;

import java.util.List;

/**
 * Define las operaciones para Empleados.
 */
public interface EmployeesService {

    /**
     * Recupera la lista de empleados disponibles.
     *
     * @return List<EmployeeDto>
     */
    public List<EmployeeDto> getEmployees(HttpHeaders headers);


    /**
     * Guarda un nuevo empleado.
     */
    public void setEmployee(HttpHeaders headers, EmployeeDto request);

    /**
     * Actualiza datos de empleado
     *
     * @return EmployeeDto
     */
    public EmployeeDto updateEmployee(HttpHeaders headers, EmployeeDto request);


    /**
     * Borra un elemento
     *
     * @param id
     */
    public void deleteEmployee(HttpHeaders headers, int id);
}
