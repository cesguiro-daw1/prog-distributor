# prog-distributor

Distribuidora simulada del [tema 11 - Comunicación entre aplicaciones](https://cesguiro.es/doku.php?id=clase:daw:prog:comunicacion)
de Programación (1.º DAW). Es la aplicación a la que pregunta
[prog-bookstore](https://github.com/cesguiro-daw1/prog-bookstore) por la disponibilidad de un libro.

## Soluciones

| Ejercicio | Tag |
|---|---|
| 11.1 La distribuidora | `t11-ej1` |

## Uso

Necesitas JDK 25. Escucha en el puerto 8081 (configurable en `.env`, ver `.env.example`):

```bash
./mvnw spring-boot:run
curl -i http://localhost:8081/stock/9780134685991   # 200
curl -i http://localhost:8081/stock/9788445000663   # 404
```
