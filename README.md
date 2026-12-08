# prog-distributor

Distribuidora simulada del [tema 11 - Comunicación entre aplicaciones](https://cesguiro.es/doku.php?id=clase:daw:prog:comunicacion)
de Programación (1.º DAW). Es la aplicación a la que pregunta
[prog-bookstore](https://github.com/cesguiro-daw1/prog-bookstore) por la disponibilidad de un libro.

## Soluciones

| Ejercicio | Tag |
|---|---|
| 11.1 La distribuidora | `t11-ej1` |
| [12.7 Convivir con la API Key](https://cesguiro.es/doku.php?id=clase:daw:prog:login) | `t12-ej7` |

## Uso

Necesitas JDK 25. Desde el tema 12 exige una API Key: copia `.env.example` como `.env` y escribe en
`DISTRIBUTOR_API_KEY` la salida de `openssl rand -base64 32`. Escucha en el puerto 8081 (configurable con `PORT`):

```bash
./mvnw spring-boot:run
curl -i -H 'X-API-Key: TU_CLAVE' http://localhost:8081/stock/9780134685991   # 200
curl -i -H 'X-API-Key: TU_CLAVE' http://localhost:8081/stock/9788445000663   # 404
curl -i http://localhost:8081/stock/9780134685991                             # 401
```
