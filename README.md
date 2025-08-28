# README.md: Proyecto de Gestión de Música 🎵

### Descripción general del proyecto

Este proyecto es una aplicación web full-stack para la gestión de música. El **backend**, desarrollado con **Java** y **Spring Boot**, expone una API REST para manejar los datos. El **frontend**, construido con **Angular**, ofrece una interfaz de usuario dinámica y moderna. La arquitectura del frontend se basa en **componentes standalone**, lo que permite una mayor modularidad y facilidad de mantenimiento.

---

### Características destacadas

* **Backend con Spring Boot**: Creado con el framework **Spring Boot** para una API REST robusta y eficiente.
* **Base de datos H2**: Utiliza **H2 Database** en memoria, ideal para el desarrollo y pruebas, ya que no requiere configuración externa.
* **Frontend con Angular**: La interfaz de usuario fue desarrollada con **Angular**, aprovechando los **componentes standalone** para una estructura de código más limpia y organizada.
* **Gestión de dependencias**: Se usa **Node.js 20** como entorno de ejecución y **npm** para gestionar las dependencias del frontend.
* **Autorización de servicios**: La API está protegida y requiere autenticación. Las credenciales de prueba para el login son:
  * **Usuario**: `admin`
  * **Contraseña**: `admin`
* **Colección de Postman**: Se incluye un archivo **`postman_collection.json`** que contiene todos los endpoints de la API documentados y listos para ser probados.

---

### Tecnologías utilizadas

* **Backend**: Java ☕️, Spring Boot, H2 Database.
* **Frontend**: Angular, TypeScript, Node.js 20.
* **Herramientas**: Maven, npm, Postman.

---

### Cómo iniciar el proyecto

Sigue estos pasos para poner en marcha el proyecto en tu máquina local.

#### 1. Requisitos previos

* **Java JDK 17 o superior**
* **Node.js 20** y **npm**
* **Maven**

#### 2. Clonar el repositorio

```bash
git clone [https://github.com/jonathanmaldonadoa/musicApp.git](https://github.com/jonathanmaldonadoa/musicApp.git)
cd musicApp