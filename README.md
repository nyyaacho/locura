# Productos Service -  SIMPLE

**Autor:** Prof. Sting Parra Silva

## Para que sirve esta version

Esta es la VERSION SIMPLE para COMENZAR A APRENDER Spring Boot.
- Codigo minimo y facil de entender
- Solo 5 archivos Java
- Sin conceptos avanzados

## Archivos incluidos

```
GUIA_01_PRODUCTOS_SIMPLE/
├── ProductosApplication.java    (Main - inicia la app)
├── model/
│   └── Producto.java            (Entidad - tabla en BD)
├── repository/
│   └── ProductoRepository.java  (Acceso a BD)
├── service/
│   └── ProductoService.java     (Logica de negocio)
└── controller/
    └── ProductoController.java  (API REST)
```

## Como ejecutar

```bash
cd GUIA_01_PRODUCTOS_SIMPLE
mvn spring-boot:run
```

## Probar en el navegador

- http://localhost:8081/api/productos
- http://localhost:8081/h2-console

## Conceptos que enseña

1. @Entity - Como crear una tabla
2. @Repository - Como acceder a la BD
3. @Service - Como organizar la logica
4. @RestController - Como crear una API
5. CRUD basico

## Siguiente paso

Cuando dominen esta version, pasar a la VERSION COMPLETA que incluye:
- DTOs (Request/Response)
- Exception handlers
- Validaciones
- Service con interfaz
- Buenas practicas profesionales

**Autor:** Prof. Sting Parra Silva
