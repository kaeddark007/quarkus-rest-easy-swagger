package mx.com.almaraz.rest.api;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.HttpHeaders;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import mx.com.almaraz.rest.constants.ApiConstant;
import mx.com.almaraz.rest.constants.ApiDocumentationConstants;
import mx.com.almaraz.rest.domain.exception.ErrorResponse;
import mx.com.almaraz.rest.model.EmployeeDto;
import mx.com.almaraz.rest.service.EmployeesService;
import org.eclipse.microprofile.openapi.annotations.Operation;
import org.eclipse.microprofile.openapi.annotations.enums.ParameterIn;
import org.eclipse.microprofile.openapi.annotations.enums.ParameterStyle;
import org.eclipse.microprofile.openapi.annotations.enums.SchemaType;
import org.eclipse.microprofile.openapi.annotations.headers.Header;
import org.eclipse.microprofile.openapi.annotations.media.Content;
import org.eclipse.microprofile.openapi.annotations.media.Schema;
import org.eclipse.microprofile.openapi.annotations.parameters.Parameter;
import org.eclipse.microprofile.openapi.annotations.parameters.RequestBody;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponse;
import org.eclipse.microprofile.openapi.annotations.responses.APIResponses;
import org.eclipse.microprofile.openapi.annotations.tags.Tag;

import java.util.List;

@Path(ApiConstant.API_BASE)
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EmployeesController {

    /**
     * Inyecta servicio
     */
    @Inject
    private EmployeesService employeesService;

    @Tag(name = ApiDocumentationConstants.PATH_TAG_GET_EMPLOYEE)
    @Operation(operationId = ApiDocumentationConstants.GET_EMPLOYEE_OPERATION_ID,
            summary = ApiDocumentationConstants.GET_EMPLOYEE_SUMMARY,
            description = ApiDocumentationConstants.GET_EMPLOYEE_DESCRIPTION)
    @Parameter(in = ParameterIn.HEADER, name = ApiConstant.HEADER_AUTHORIZATION, description = ApiDocumentationConstants.HEADER_AUTHORIZATION_DESCRIPTION, required = true,
        schema = @Schema(type = SchemaType.STRING), example = ApiDocumentationConstants.HEADER_AUTHORIZATION_EXAMPLE, style = ParameterStyle.MATRIX)
    @Parameter(in = ParameterIn.HEADER, name = ApiConstant.HEADER_USER_AGENT, description = ApiDocumentationConstants.HEADER_USER_AGENT_DESCRIPTION, required = true,
        schema = @Schema(type = SchemaType.STRING), example = ApiDocumentationConstants.HEADER_USER_AGENT_EXAMPLE, style = ParameterStyle.MATRIX)
    @Parameter(in = ParameterIn.HEADER, name = ApiConstant.HEADER_CONTENT_TYPE, description = ApiDocumentationConstants.HEADER_CONTENT_TYPE_DESCRIPTION,
            schema = @Schema(type = SchemaType.STRING), example = ApiDocumentationConstants.HEADER_CONTENT_TYPE_EXAMPLE, style = ParameterStyle.MATRIX)
    @Parameter(in = ParameterIn.HEADER, name = ApiConstant.HEADER_X_CUSTOM, description = ApiDocumentationConstants.HEADER_X_CUSTOM_DESCRIPTION, required = true,
        schema = @Schema(type = SchemaType.STRING), example = ApiDocumentationConstants.HEADER_X_CUSTOM_EXAMPLE, style = ParameterStyle.MATRIX)
    @APIResponses(value = {
            @APIResponse(responseCode = ApiDocumentationConstants.HTTP_STATUS_200, description = ApiDocumentationConstants.HTTP_STATUS_200_DESCRIPTION, content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(type = SchemaType.ARRAY, implementation = EmployeeDto.class)),
                    headers = {
                            @Header(name = ApiConstant.HEADER_USER_AGENT, description = ApiDocumentationConstants.HEADER_USER_AGENT_DESCRIPTION, schema = @Schema(type = SchemaType.STRING, examples = ApiDocumentationConstants.HEADER_USER_AGENT_EXAMPLE)),
                            @Header(name = ApiConstant.HEADER_CONTENT_TYPE, description = ApiDocumentationConstants.HEADER_CONTENT_TYPE_DESCRIPTION, schema = @Schema(type = SchemaType.STRING, examples = ApiDocumentationConstants.HEADER_CONTENT_TYPE_EXAMPLE))
                    }),
            @APIResponse(responseCode = ApiDocumentationConstants.HTTP_STATUS_400, description = ApiDocumentationConstants.HTTP_STATUS_400_DESCRIPTION, content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(type = SchemaType.OBJECT, implementation = ErrorResponse.class)),
                    headers = {
                            @Header(name = ApiConstant.HEADER_USER_AGENT, description = ApiDocumentationConstants.HEADER_USER_AGENT_DESCRIPTION, schema = @Schema(type = SchemaType.STRING, examples = ApiDocumentationConstants.HEADER_USER_AGENT_EXAMPLE)),
                            @Header(name = ApiConstant.HEADER_CONTENT_TYPE, description = ApiDocumentationConstants.HEADER_CONTENT_TYPE_DESCRIPTION, schema = @Schema(type = SchemaType.STRING, examples = ApiDocumentationConstants.HEADER_CONTENT_TYPE_EXAMPLE))
                    }),
            @APIResponse(responseCode = ApiDocumentationConstants.HTTP_STATUS_500, description = ApiDocumentationConstants.HTTP_STATUS_500_DESCRIPTION, content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(type = SchemaType.OBJECT, implementation = ErrorResponse.class)),
                    headers = {
                            @Header(name = ApiConstant.HEADER_USER_AGENT, description = ApiDocumentationConstants.HEADER_USER_AGENT_DESCRIPTION, schema = @Schema(type = SchemaType.STRING, examples = ApiDocumentationConstants.HEADER_USER_AGENT_EXAMPLE)),
                            @Header(name = ApiConstant.HEADER_CONTENT_TYPE, description = ApiDocumentationConstants.HEADER_CONTENT_TYPE_DESCRIPTION, schema = @Schema(type = SchemaType.STRING, examples = ApiDocumentationConstants.HEADER_CONTENT_TYPE_EXAMPLE))
                    }),


    })
    @GET
    @Path(ApiConstant.PATH_EMPLOYEES)
    public List<EmployeeDto> getEmployees(@Context HttpHeaders headers){
        return employeesService.getEmployees(headers);

    }



    @Operation(summary = ApiDocumentationConstants.POST_EMPLOYEE_SUMMARY,
            description = ApiDocumentationConstants.POST_EMPLOYEE_DESCRIPTION)
    @Tag(name = ApiDocumentationConstants.PATH_TAG_POST_EMPLOYEE)
    @Parameter(in = ParameterIn.HEADER, name = ApiConstant.HEADER_AUTHORIZATION, description = ApiDocumentationConstants.HEADER_AUTHORIZATION_DESCRIPTION, required = true,
            schema = @Schema(type = SchemaType.STRING), example = ApiDocumentationConstants.HEADER_AUTHORIZATION_EXAMPLE)
    @Parameter(in = ParameterIn.HEADER, name = ApiConstant.HEADER_USER_AGENT, description = ApiDocumentationConstants.HEADER_USER_AGENT_DESCRIPTION, required = true,
            schema = @Schema(type = SchemaType.STRING), example = ApiDocumentationConstants.HEADER_USER_AGENT_EXAMPLE)
    @Parameter(in = ParameterIn.HEADER, name = ApiConstant.HEADER_CONTENT_TYPE, description = ApiDocumentationConstants.HEADER_CONTENT_TYPE_DESCRIPTION, required = true,
            schema = @Schema(type = SchemaType.STRING), example = ApiDocumentationConstants.HEADER_CONTENT_TYPE_EXAMPLE)
    @Parameter(in = ParameterIn.HEADER, name = ApiConstant.HEADER_X_CUSTOM, description = ApiDocumentationConstants.HEADER_X_CUSTOM_DESCRIPTION, required = true,
            schema = @Schema(type = SchemaType.STRING), example = ApiDocumentationConstants.HEADER_X_CUSTOM_EXAMPLE)
    @APIResponses(value = {
            @APIResponse(responseCode = ApiDocumentationConstants.HTTP_STATUS_204, description = ApiDocumentationConstants.HTTP_STATUS_204_DESCRIPTION,
                    headers = {
                            @Header(name = ApiConstant.HEADER_USER_AGENT, description = ApiDocumentationConstants.HEADER_USER_AGENT_DESCRIPTION, schema = @Schema(type = SchemaType.STRING, examples = ApiDocumentationConstants.HEADER_USER_AGENT_EXAMPLE)),
                            @Header(name = ApiConstant.HEADER_CONTENT_TYPE, description = ApiDocumentationConstants.HEADER_CONTENT_TYPE_DESCRIPTION, schema = @Schema(type = SchemaType.STRING, examples = ApiDocumentationConstants.HEADER_CONTENT_TYPE_EXAMPLE))
                    }),
            @APIResponse(responseCode = ApiDocumentationConstants.HTTP_STATUS_400, description = ApiDocumentationConstants.HTTP_STATUS_400_DESCRIPTION, content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(type = SchemaType.OBJECT, implementation = ErrorResponse.class)),
                    headers = {
                            @Header(name = ApiConstant.HEADER_USER_AGENT, description = ApiDocumentationConstants.HEADER_USER_AGENT_DESCRIPTION, schema = @Schema(type = SchemaType.STRING, examples = ApiDocumentationConstants.HEADER_USER_AGENT_EXAMPLE)),
                            @Header(name = ApiConstant.HEADER_CONTENT_TYPE, description = ApiDocumentationConstants.HEADER_CONTENT_TYPE_DESCRIPTION, schema = @Schema(type = SchemaType.STRING, examples = ApiDocumentationConstants.HEADER_CONTENT_TYPE_EXAMPLE))
                    }),
            @APIResponse(responseCode = ApiDocumentationConstants.HTTP_STATUS_500, description = ApiDocumentationConstants.HTTP_STATUS_500_DESCRIPTION, content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(type = SchemaType.OBJECT, implementation = ErrorResponse.class)),
                    headers = {
                            @Header(name = ApiConstant.HEADER_USER_AGENT, description = ApiDocumentationConstants.HEADER_USER_AGENT_DESCRIPTION, schema = @Schema(type = SchemaType.STRING, examples = ApiDocumentationConstants.HEADER_USER_AGENT_EXAMPLE)),
                            @Header(name = ApiConstant.HEADER_CONTENT_TYPE, description = ApiDocumentationConstants.HEADER_CONTENT_TYPE_DESCRIPTION, schema = @Schema(type = SchemaType.STRING, examples = ApiDocumentationConstants.HEADER_CONTENT_TYPE_EXAMPLE))
                    })

    })
    @POST
    @Path(ApiConstant.PATH_EMPLOYEES)
    public Response setEmployees(@Context HttpHeaders headers, @RequestBody EmployeeDto request) {
        employeesService.setEmployee(headers, request);
        return Response.noContent().build();
    }


    @Operation(summary = ApiDocumentationConstants.PUT_EMPLOYEE_SUMMARY,
            description = ApiDocumentationConstants.PUT_EMPLOYEE_DESCRIPTION)
    @Tag(name = ApiDocumentationConstants.PATH_TAG_PUT_EMPLOYEE)
    @Parameter(in = ParameterIn.HEADER, name = ApiConstant.HEADER_AUTHORIZATION, description = ApiDocumentationConstants.HEADER_AUTHORIZATION_DESCRIPTION, required = false,
            schema = @Schema(type = SchemaType.STRING), example = ApiDocumentationConstants.HEADER_AUTHORIZATION_EXAMPLE)
    @Parameter(in = ParameterIn.HEADER, name = ApiConstant.HEADER_USER_AGENT, description = ApiDocumentationConstants.HEADER_USER_AGENT_DESCRIPTION, required = false,
            schema = @Schema(type = SchemaType.STRING), example = ApiDocumentationConstants.HEADER_USER_AGENT_EXAMPLE)
    @Parameter(in = ParameterIn.HEADER, name = ApiConstant.HEADER_CONTENT_TYPE, description = ApiDocumentationConstants.HEADER_CONTENT_TYPE_DESCRIPTION, required = false,
            schema = @Schema(type = SchemaType.STRING), example = ApiDocumentationConstants.HEADER_CONTENT_TYPE_EXAMPLE)
    @Parameter(in = ParameterIn.HEADER, name = ApiConstant.HEADER_X_CUSTOM, description = ApiDocumentationConstants.HEADER_X_CUSTOM_DESCRIPTION, required = false,
            schema = @Schema(type = SchemaType.STRING), example = ApiDocumentationConstants.HEADER_X_CUSTOM_EXAMPLE)
    @APIResponses(value = {
            @APIResponse(responseCode = ApiDocumentationConstants.HTTP_STATUS_200, description = ApiDocumentationConstants.HTTP_STATUS_200_DESCRIPTION, content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(type = SchemaType.OBJECT, implementation = EmployeeDto.class)),
                    headers = {
                            @Header(name = ApiConstant.HEADER_USER_AGENT, description = ApiDocumentationConstants.HEADER_USER_AGENT_DESCRIPTION, schema = @Schema(type = SchemaType.STRING, examples = ApiDocumentationConstants.HEADER_USER_AGENT_EXAMPLE)),
                            @Header(name = ApiConstant.HEADER_CONTENT_TYPE, description = ApiDocumentationConstants.HEADER_CONTENT_TYPE_DESCRIPTION, schema = @Schema(type = SchemaType.STRING, examples = ApiDocumentationConstants.HEADER_CONTENT_TYPE_EXAMPLE))
                    }),
            @APIResponse(responseCode = ApiDocumentationConstants.HTTP_STATUS_400, description = ApiDocumentationConstants.HTTP_STATUS_400_DESCRIPTION, content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(type = SchemaType.OBJECT, implementation = ErrorResponse.class)),
                    headers = {
                            @Header(name = ApiConstant.HEADER_USER_AGENT, description = ApiDocumentationConstants.HEADER_USER_AGENT_DESCRIPTION, schema = @Schema(type = SchemaType.STRING, examples = ApiDocumentationConstants.HEADER_USER_AGENT_EXAMPLE)),
                            @Header(name = ApiConstant.HEADER_CONTENT_TYPE, description = ApiDocumentationConstants.HEADER_CONTENT_TYPE_DESCRIPTION, schema = @Schema(type = SchemaType.STRING, examples = ApiDocumentationConstants.HEADER_CONTENT_TYPE_EXAMPLE))
                    }),
            @APIResponse(responseCode = ApiDocumentationConstants.HTTP_STATUS_500, description = ApiDocumentationConstants.HTTP_STATUS_500_DESCRIPTION, content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(type = SchemaType.OBJECT, implementation = ErrorResponse.class)),
                    headers = {
                            @Header(name = ApiConstant.HEADER_USER_AGENT, description = ApiDocumentationConstants.HEADER_USER_AGENT_DESCRIPTION, schema = @Schema(type = SchemaType.STRING, examples = ApiDocumentationConstants.HEADER_USER_AGENT_EXAMPLE)),
                            @Header(name = ApiConstant.HEADER_CONTENT_TYPE, description = ApiDocumentationConstants.HEADER_CONTENT_TYPE_DESCRIPTION, schema = @Schema(type = SchemaType.STRING, examples = ApiDocumentationConstants.HEADER_CONTENT_TYPE_EXAMPLE))
                    })
    })
    @PUT
    @Path(ApiConstant.PATH_EMPLOYEES)
    public EmployeeDto updateEmployee(@Context HttpHeaders headers, @RequestBody EmployeeDto request){
        return employeesService.updateEmployee(headers, request);
    }

    @Operation(summary = ApiDocumentationConstants.DELETE_EMPLOYEE_SUMMARY,
            description = ApiDocumentationConstants.DELETE_EMPLOYEE_DESCRIPTION)
    @Tag(name = ApiDocumentationConstants.PATH_TAG_DELETE_EMPLOYEE)
    @Parameter(in = ParameterIn.HEADER, name = ApiConstant.HEADER_AUTHORIZATION, description = ApiDocumentationConstants.HEADER_AUTHORIZATION_DESCRIPTION, required = true,
            schema = @Schema(type = SchemaType.STRING), example = ApiDocumentationConstants.HEADER_AUTHORIZATION_EXAMPLE)
    @Parameter(in = ParameterIn.HEADER, name = ApiConstant.HEADER_USER_AGENT, description = ApiDocumentationConstants.HEADER_USER_AGENT_DESCRIPTION, required = true,
            schema = @Schema(type = SchemaType.STRING), example = ApiDocumentationConstants.HEADER_USER_AGENT_EXAMPLE)
    @Parameter(in = ParameterIn.HEADER, name = ApiConstant.HEADER_CONTENT_TYPE, description = ApiDocumentationConstants.HEADER_CONTENT_TYPE_DESCRIPTION, required = true,
            schema = @Schema(type = SchemaType.STRING), example = ApiDocumentationConstants.HEADER_CONTENT_TYPE_EXAMPLE)
    @Parameter(in = ParameterIn.HEADER, name = ApiConstant.HEADER_X_CUSTOM, description = ApiDocumentationConstants.HEADER_X_CUSTOM_DESCRIPTION, required = true,
            schema = @Schema(type = SchemaType.STRING), example = ApiDocumentationConstants.HEADER_X_CUSTOM_EXAMPLE)
    @APIResponses(value = {
            @APIResponse(responseCode = ApiDocumentationConstants.HTTP_STATUS_204, description = ApiDocumentationConstants.HTTP_STATUS_204_DESCRIPTION,
                    headers = {
                            @Header(name = ApiConstant.HEADER_USER_AGENT, description = ApiDocumentationConstants.HEADER_USER_AGENT_DESCRIPTION, schema = @Schema(type = SchemaType.STRING, examples = ApiDocumentationConstants.HEADER_USER_AGENT_EXAMPLE)),
                            @Header(name = ApiConstant.HEADER_CONTENT_TYPE, description = ApiDocumentationConstants.HEADER_CONTENT_TYPE_DESCRIPTION, schema = @Schema(type = SchemaType.STRING, examples = ApiDocumentationConstants.HEADER_CONTENT_TYPE_EXAMPLE))
                    }),
            @APIResponse(responseCode = ApiDocumentationConstants.HTTP_STATUS_400, description = ApiDocumentationConstants.HTTP_STATUS_400_DESCRIPTION, content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(type = SchemaType.OBJECT, implementation = ErrorResponse.class)),
                    headers = {
                            @Header(name = ApiConstant.HEADER_USER_AGENT, description = ApiDocumentationConstants.HEADER_USER_AGENT_DESCRIPTION, schema = @Schema(type = SchemaType.STRING, examples = ApiDocumentationConstants.HEADER_USER_AGENT_EXAMPLE)),
                            @Header(name = ApiConstant.HEADER_CONTENT_TYPE, description = ApiDocumentationConstants.HEADER_CONTENT_TYPE_DESCRIPTION, schema = @Schema(type = SchemaType.STRING, examples = ApiDocumentationConstants.HEADER_CONTENT_TYPE_EXAMPLE))
                    }),
            @APIResponse(responseCode = ApiDocumentationConstants.HTTP_STATUS_500, description = ApiDocumentationConstants.HTTP_STATUS_500_DESCRIPTION, content = @Content(mediaType = MediaType.APPLICATION_JSON, schema = @Schema(type = SchemaType.OBJECT, implementation = ErrorResponse.class)),
                    headers = {
                            @Header(name = ApiConstant.HEADER_USER_AGENT, description = ApiDocumentationConstants.HEADER_USER_AGENT_DESCRIPTION, schema = @Schema(type = SchemaType.STRING, examples = ApiDocumentationConstants.HEADER_USER_AGENT_EXAMPLE)),
                            @Header(name = ApiConstant.HEADER_CONTENT_TYPE, description = ApiDocumentationConstants.HEADER_CONTENT_TYPE_DESCRIPTION, schema = @Schema(type = SchemaType.STRING, examples = ApiDocumentationConstants.HEADER_CONTENT_TYPE_EXAMPLE))
                    })
    })
    @DELETE
    @Path(ApiConstant.PATH_EMPLOYEES)
    public Response deleteEmployee(@Context HttpHeaders headers, @QueryParam(ApiConstant.QUERY_PARAM_ID) int id){
        employeesService.deleteEmployee(headers, id);
        return Response.noContent().build();
    }


}
