# Quarkus ejemplo API REST y SWAGGER

El objetivo de este ejemplo, es mostrar una implementación básica de REST Easy y documentar con OpenAPI
> **Recuerda, no contiene las best practices de una implementación de un API REST**

Puedes ejecutar el proyecto con uno de los siguientes comandos:

> Requiere quarkus cli
```sh
quarkus dev
```

> Requiere maven 3.9.x

```sh
mvn quarkus:dev
```

## El proyecto cuenta con la sigueinte estructura

```
└── src
    └── main
        ├── docker
        ├── java
        │   └── mx
        │       └── com
        │           └── almaraz
        │               └── rest
        │                   ├── api
        │                   ├── business
        │                   ├── constants
        │                   ├── domain
        │                   │   └── exception
        │                   ├── factory
        │                   ├── model
        │                   └── service
        └── resources
```

### Properties de configuración de SWAGGER
```
quarkus.swagger-ui.enabled=true
quarkus.swagger-ui.always-include=true
#URL de swagger en tu servicio.
quarkus.swagger-ui.path=/swagger-ui
#Hailita configuración de swagger
quarkus.smallrye-openapi.management.enabled=true
```


### Properties de personalización de SWAGGER
```
#TITULO de la página
quarkus.swagger-ui.title=Ejemplo RESTEasy Classic Quarkus
#Asignar TEMA para swagger
quarkus.swagger-ui.theme=flattop
#Mensaje para pie de pagina
quarkus.swagger-ui.footer=Copyright (c) Gari Almaraz - 2025
#Muestra las operaciones ...
quarkus.swagger-ui.display-operation-id=true
#Habilita los filstro para SWAGGER
quarkus.swagger-ui.filter=true
```

### Properties de contacto de SWAGGER
```
#Título para swagger
quarkus.smallrye-openapi.info-title=Ejemplo RESTEasy Classic Quarkus
#correo de contacto
quarkus.smallrye-openapi.info-contact-email=contacto.gari.almaraz@gmail.com
#Nombre del desarrollador
quarkus.smallrye-openapi.info-contact-name=Gari Almaraz
#URL para sitio web del desarrollador o empresa.
quarkus.smallrye-openapi.info-contact-url=https://www.youtube.com/@gari.almaraz
#Versión de tu documento/servcio
quarkus.smallrye-openapi.info-version=1.0.0
#URL para Términos y Condiciones
quarkus.smallrye-openapi.info-terms-of-service=https://www.youtube.com/@gari.almaraz
#Descripción o título para licencia
quarkus.smallrye-openapi.info-license-name=Apache 2.0
#URL para licencia
quarkus.smallrye-openapi.info-license-url=https//www.apache.org/licenses/LICENSE-2.0.html
```