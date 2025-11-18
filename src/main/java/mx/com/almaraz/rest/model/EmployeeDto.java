package mx.com.almaraz.rest.model;

import lombok.Data;
import mx.com.almaraz.rest.constants.ModelConstants;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

@Data
@Schema(name = ModelConstants.SCHEMA_NAME_EMPLOYEE_DTO, description = ModelConstants.SCHEMA_NAME_EMPLOYEE_DTO_DESCRIPTION)
public class EmployeeDto {

    @Schema(description = ModelConstants.EMPLOYEE_DTO_ID, examples = {ModelConstants.EMPLOYEE_DTO_ID_EXAMPLE})
    private int id;

    @Schema(description = ModelConstants.EMPLOYEE_DTO_NAMES, examples = {ModelConstants.EMPLOYEE_DTO_NAMES_EXAMPLE_1, ModelConstants.EMPLOYEE_DTO_NAMES_EXAMPLE_2})
    private String names;

    @Schema(description = ModelConstants.EMPLOYEE_DTO_LAST_NAME, examples = {ModelConstants.EMPLOYEE_DTO_LAST_NAME_EXAMPLE_1, ModelConstants.EMPLOYEE_DTO_LAST_NAME_EXAMPLE_2})
    private String lastName;
}
