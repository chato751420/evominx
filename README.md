# EvoMinx — Backend (Sprint 1)

Servidor para el backend del juego evominx en el que se gestiona la logica del juego y las conexiones con la base de datos y la API de Janelia

## Requisitos previos

* **JDK 25** instalado y configurado en `JAVA_HOME`.
* **PostgreSQL** instalado.
* **IntelliJ IDEA** para probar el proyecto.

## Preparar la base de datos

Creamos el usuario y la base de datos en PostgreSQL ejecutando las siguientes sentencias desde pgAdmin
**IMPORTANTE** cambiar la contraseña por defecto en la sentencia SQL de "1234" a una nueva definida por el usuario
```sql
CREATE USER evominx_user WITH PASSWORD '1234';
CREATE DATABASE evominx OWNER evominx_user;
```
En el archivo de config.properties se puede cambiar el puerto de instalacion de Postgresql (por defecto 5432) y la contraseña previamente establecida.

## Ejecutar el archivo "EvoMinxApplication"

Primero en IntelliJ hay que esperar a que maven descargue las dependencias, para hacerlo manualmente nos dirijimos al archivo pom.xml y pulsamos el icono de maven en la esquina superior derecha.

Despues ejecutamos el archivo principal "EvoMinxApplication" y comprobamos que se ejecute correctamente.

Si todo ha salido segun lo planeado el servidor debería permanecer activo en el puerto 8080. Al entrar desde el navegador deberiamos ver el error 404 (Whitelabel).

A su misma vez desde la consola de IntelliJ en las ultimas lineas de ejecucion deberiamos poder ver el mensaje del Tomcat.
