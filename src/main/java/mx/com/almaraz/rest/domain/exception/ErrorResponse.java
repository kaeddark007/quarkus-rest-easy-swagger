package mx.com.almaraz.rest.domain.exception;

import io.vertx.codegen.Model;
import lombok.Getter;
import mx.com.almaraz.rest.constants.ModelConstants;
import org.eclipse.microprofile.openapi.annotations.media.Schema;

/**
 * Clase que respresenta los errores del servicio.
 */
@Getter
@Schema(name = ModelConstants.SCHEMA_NAME_ERROR_RESPONSE, description = ModelConstants.SCHEMA_NAME_ERROR_RESPONSE_DESCRIPTION)
public class ErrorResponse {

    @Schema(description = ModelConstants.ERROR_RESPONSE_MESSAGE, examples = {ModelConstants.ERROR_RESPONSE_MESSAGE_EXAMPLE})
    private String message;

    @Schema(description = ModelConstants.ERROR_RESPONSE_STATUS_CODE, examples = {ModelConstants.ERROR_RESPONSE_STATUS_CODE_EXAMPLE})
    private Integer statusCode;

    @Schema(description = ModelConstants.ERROR_RESPONSE_TIMESTAMP, examples = {ModelConstants.ERROR_RESPONSE_TIMESTAMP_EXAMPLE})
    private Integer timestamp;

}
