# Flujo de Trabajo

**Versión:** v2.0 <br>
**Autor:** Equipo 6

En este documento se describe la forma en la que se va a trabajar las contribuciones dentro del repositorio, es decir el flujo de trabajo.

> Un buen flujo de trabajo garantiza:
> - Organización
> - Estandarización
> - Colaboración
> - Trazabilidad
> - Calidad

## Tabla de Contenidos

- [Flujo de Trabajo](#flujo-de-trabajo)
  - [Tabla de Contenidos](#tabla-de-contenidos)
  - [Asignación de Tareas](#asignación-de-tareas)
  - [Calendario](#calendario)
    - [08-11-2026 (Requisitos)](#08-11-2026-requisitos)
    - [13-11-2026 (Diseño)](#13-11-2026-diseño)
    - [18-11-2026 (Implementación)](#18-11-2026-implementación)
    - [23-11-2026 (Pruebas y Despliegue)](#23-11-2026-pruebas-y-despliegue)
    - [31-12-2026 (Análisis de Solicitudes de Cambio)](#31-12-2026-análisis-de-solicitudes-de-cambio)
    - [14-01-2027 (Implementación de Solicitudes de Cambio)](#14-01-2027-implementación-de-solicitudes-de-cambio)
    - [21-07-2027 (Implementación de Plan de Pruebas)](#21-07-2027-implementación-de-plan-de-pruebas)
  - [Gitflow](#gitflow)
    - [Estrategia de Ramificación](#estrategia-de-ramificación)
    - [Diagrama de Gitflow](#diagrama-de-gitflow)
  - [Manejo de Solicitudes de Cambio](#manejo-de-solicitudes-de-cambio)
    - [Fase de Análisis](#fase-de-análisis)
    - [Fase de Implementación](#fase-de-implementación)
    - [Fase de Pruebas](#fase-de-pruebas)
  - [Pull Requests](#pull-requests)
  - [Reglas de Trazabilidad y Consistencia](#reglas-de-trazabilidad-y-consistencia)
  - [Resolución de Conflictos](#resolución-de-conflictos)

## Asignación de Tareas

El desarrollo del proyecto será mediante el [**modelo incremental**](https://blog.comparasoftware.com/que-es-el-modelo-incremental/), el sistema queda dividido en 3 módulos que se trabajarán mediante incrementos en paralelo. Para cada incremento se seguirán las fases de: requisitos, diseño, implementación y pruebas. La responsabilidad de cada integrante es la siguiente:

* Jorge Revelo - Módulo de Usuarios (Clientes + Personal)
* Juan Chugá - Módulo de Productos (RU-01, RU-06)
* Bryan Ayala - Módulo de Pedidos (RU-02, RU-03, RU-04, RU-05, RU-07)
* Ricardo Garzón - Integrador

> Cada integrante debe definir contratos de integración (interfaces) con los demás módulos

## Calendario

Para la ejecución de cada fase se consideró adecuado un periodo de 5 días como máximo, de lo que se obtiene el siguiente calendario de hitos:

### 08-11-2026 (Requisitos)

* Jorge Revelo - Historias de usuario del Módulo de Usuarios (Clientes + Personal)
* Juan Chugá - Historias de usuario del Módulo de Productos (RU-01, RU-06)
* Bryan Ayala - Historias de usuario del Módulo de Pedidos (RU-02, RU-03, RU-04, RU-05, RU-07)
* Ricardo Garzón - Requisitos no funcionales + Flujo de Trabajo

> El integrador revisará y unificará las historias de usuario

### 13-11-2026 (Diseño)

* Jorge Revelo - Diagrama de clases del Módulo de Usuarios
* Juan Chugá - Diagrama de clases del Módulo de Productos
* Bryan Ayala - Diagrama de clases del Módulo de Pedidos
* Ricardo Garzón - Diagrama de Navegación + Prototipo de Interfaz + Documentación de Ambiente

> El integrador revisará y unificará el diagrama de clases

### 18-11-2026 (Implementación)

* Jorge Revelo - Implementación del Módulo del Usuarios
* Juan Chugá - Implementación del Módulo de Productos
* Bryan Ayala - Implementación del Módulo de Pedidos
* Ricardo Garzón - Implementación del Menú Principal/Landing Page

> El integrador revisará e integrará los módulos del sistema

### 23-11-2026 (Pruebas y Despliegue)

* Jorge Revelo - Casos de prueba ejecutados + Manual de usuario del Módulo del Usuarios 
* Juan Chugá - Casos de prueba ejecutados + Manual de usuario del Módulo de Productos
* Bryan Ayala - Casos de prueba ejecutados + Manual de usuario del Módulo de Pedidos
* Ricardo Garzón - Análisis estático del código + Dockerización + Manual de Instalación

> El integrador unificará los casos de pruebas y el manual de usuario

### 31-12-2026 (Análisis de Solicitudes de Cambio)

* Jorge Revelo - Realizar el análisis de las solicitudes de cambio CR-03 Y CR-04 incluyendo el plan de pruebas
* Juan Chugá - Realizar el análisis de las solicitudes de cambio CR-01, CR-06 Y CR-08 incluyendo el plan de pruebas
* Bryan Ayala - Realizar el análisis de las solicitudes de cambio CR-02 Y CR-05 incluyendo el plan de pruebas
* Ricardo Garzón - Realizar el análisis de las solicitudes de cambio CR-07 y CR-09 incluyendo el plan de pruebas

> A partir del análisis el integrador definirá fases y orden de implementación de los cambios

### 14-01-2027 (Implementación de Solicitudes de Cambio)

* Jorge Revelo - Implementar las solicitudes de cambio CR-03 Y CR-04 de acuerdo con su análisis
* Juan Chugá - Implementar las solicitudes de cambio CR-01, CR-06 Y CR-08 de acuerdo con su análisis
* Bryan Ayala - Implementar las solicitudes de cambio CR-02 Y CR-05 de acuerdo con su análisis
* Ricardo Garzón - Implementar las solicitudes de cambio CR-07 y CR-09 de acuerdo con su análisis

> El integrador unificará historias de usuario, diagramas de clase y módulos según corresponda

### 21-07-2027 (Implementación de Plan de Pruebas)

* Jorge Revelo - Implementar y ejecutar las pruebas para las solicitudes de cambio CR-03 Y CR-04 de acuerdo con su análisis
* Juan Chugá - Implementar y ejecutar las pruebas para las solicitudes de cambio CR-01, CR-06 Y CR-08 de acuerdo con su análisis
* Bryan Ayala - Implementar y ejecutar las pruebas para las solicitudes de cambio CR-02 Y CR-05 de acuerdo con su análisis
* Ricardo Garzón - Implementar y ejecutar las pruebas para las solicitudes de cambio CR-07 y CR-09 de acuerdo con su análisis

> El integrador realizará las pruebas de regresión

## Gitflow

Para completar cada hito se seguirá la siguiente secuencia por cada integrante:

1. El integrador abre un *issue* de tipo *feature* con la tarea del hito
2. El integrador asigna el *issue* al integrante correspondiente
3. El integrante actualiza la rama correspondiente combinando los cambios de la rama `develop`
4. El integrante trabaja en la rama correspondiente hasta cumplir la tarea
5. El integrante realiza un *pull request* a la rama `develop`
6. El integrador revisa el *pull request* y lo combina a la rama `develop`

Una vez completados los hitos en la rama `develop` se crea una rama para el *release* y se combina a la rama *main*.

### Estrategia de Ramificación

* main - Para versiones funcionales
* documentacion - Para documentos
* develop - Para cada hito
* doc/usuarios - Para requisitos, diseño y pruebas del Módulo de Usuarios
* doc/productos - Para requisitos, diseño y pruebas del Módulo de Productos
* doc/pedidos - Para requisitos, diseño y pruebas del Módulo de Pedidos
* doc/soporte - Para requisitos, diseño y pruebas del integrador
* feature/usuarios - Para código del Módulo de Usuarios
* feature/productos - Para código del Módulo de Productos
* feature/pedidos - Para código del Módulo de Pedidos
* feature/soporte - Para código del integrador
* release/* - Para preparar una versión funcional
* hotfix/* - Para arreglos urgentes

### Diagrama de Gitflow

```mermaid
gitGraph
    commit id: "Innitial Commit"
    branch develop
    checkout develop
    commit id: "Development Setup"

    branch doc/usuarios
    checkout doc/usuarios
    commit id: "Requisitos Usuarios"

    checkout develop

    branch doc/productos
    checkout doc/productos
    commit id: "Requisitos Productos"

    checkout develop

    branch doc/pedidos
    checkout doc/pedidos
    commit id: "Requisitos Pedidos"

    checkout develop

    branch doc/soporte
    checkout doc/soporte
    commit id: "Requisitos Integrador"

    checkout develop
    merge doc/usuarios
    merge doc/productos
    merge doc/pedidos
    merge doc/soporte

    checkout doc/usuarios
    commit id: "Diseño Usuarios"

    checkout develop

    checkout doc/productos
    commit id: "Diseño Productos"

    checkout develop

    checkout doc/pedidos
    commit id: "Diseño Pedidos"

    checkout develop

    checkout doc/soporte
    commit id: "Diseño Integrador"

    checkout develop
    merge doc/usuarios
    merge doc/productos
    merge doc/pedidos
    merge doc/soporte

    branch feature/usuarios
    checkout feature/usuarios
    commit id: "Implementación Usuarios"

    checkout develop

    branch feature/productos
    checkout feature/productos
    commit id: "Implementación Productos"

    checkout develop

    branch feature/pedidos
    checkout feature/pedidos
    commit id: "Implementación Pedidos"

    checkout develop

    branch feature/soporte
    checkout feature/soporte
    commit id: "Implementación Integrador"

    checkout develop
    merge feature/usuarios
    merge feature/productos
    merge feature/pedidos
    merge feature/soporte

    checkout doc/usuarios
    commit id: "Pruebas Usuarios"

    checkout develop

    checkout doc/productos
    commit id: "Pruebas Productos"

    checkout develop

    checkout doc/pedidos
    commit id: "Pruebas Pedidos"

    checkout develop

    checkout doc/soporte
    commit id: "Pruebas Integrador"

    checkout develop
    merge doc/usuarios
    merge doc/productos
    merge doc/pedidos
    merge doc/soporte

    branch documentacion
    checkout documentacion
    commit id: "Documentos"

    checkout develop

    branch release/1.0.0
    checkout release/1.0.0
    commit id: "Codigo estable"

    checkout main
    merge release/1.0.0 tag: "v1.0.0"

    checkout develop
    merge release/1.0.0
```

## Manejo de Solicitudes de Cambio

Para cada solicitud de cambio se seguirá la siguiente secuencia:

### Fase de Análisis

1. El integrador abre un *issue* de tipo *feature* con la solicitud de cambio
2. El integrador asigna el *issue* al integrante correspondiente
3. El integrante crea la rama `feature/CR-##` desde `develop` según la solicitud de cambio `CR-##` asignada
4. El integrante crea el documento de análisis de la solicitud de cambio
5. El integrante realiza un *pull request* a la rama `develop`
6. El integrador revisa, retroalimenta y aprueba el análisis

### Fase de Implementación

1. El integrante espera a que todos los análisis se encuentren aprobados
2. El integrador autoriza la implementación de la solicitud de cambio `CR-##` asignada
3. El integrante actualiza la rama correspondiente `feature/CR-##` combinando los cambios de la rama `develop`
4. El integrante trabaja en la rama correspondiente `feature/CR-##` hasta cumplir la implementación
5. El integrante realiza un *pull request* a la rama `develop`
6. El integrador revisa el *pull request* y lo combina a la rama `develop`
7. El integrador revisa, retroalimenta y aprueba la implementación

### Fase de Pruebas

1. El integrante espera a que todas las solicitudes de cambio se encuentren implementadas
2. El integrador autoriza la implementación
3. El integrante actualiza la rama correspondiente `feature/CR-##` combinando los cambios de la rama `develop`
4. El integrante trabaja en la rama correspondiente `feature/CR-##` hasta cumplir las pruebas
5. El integrante realiza un *pull request* a la rama `develop`
6. El integrador revisa el *pull request* y lo combina a la rama `develop`

## Pull Requests

Para realizar pull requests se utilizará la plantilla descrita en [PULL_REQUEST_TEMPLATE.md](./PULL_REQUEST_TEMPLATE.md)

## Reglas de Trazabilidad y Consistencia

* Todo requisito debe tener un identificador único y versión.
* Todo *issue* debe referenciar los requisitos relacionados.
* Los commits deben seguir [Conventional Commits](https://www.conventionalcommits.org/en/v1.0.0/).
* Todo *pull request* debe referenciar su *issue* correspondiente.
* Los *issues* deben cerrarse cuando el trabajo esté efectivamente completado.
* Cada *release* debe tener un *milestone*
* Los cambios de requisitos deben quedar registrados.
* La documentación técnica debe incluir también los requisitos de negocio, requisitos de usuario, reglas de negocio y procesos de negocio que se cumplen.

## Resolución de Conflictos

* Los conflictos deben resolverse en la rama de trabajo.
* No se debe sobrescribir el trabajo de otros integrantes sin coordinación.
* Después de resolver conflictos debe probarse nuevamente.
* El integrador debe verificar que la integración no afecte otros módulos.