# Sistema de Gestión de Créditos API REST

API REST desarrollada con Spring Boot para la gestión de créditos y notificaciones por correo electrónico.

## 🛠 Tecnologías Utilizadas

- Java 17
- Spring Boot 3.x
- Spring Data JPA
- Spring Security  
- MySQL 8
- Maven
- Brevo SMTP
- Lombok
- JWT

## 📋 Prerequisitos

- Java JDK 17+
- Maven 3.6+
- MySQL 8.0+
- IDE (IntelliJ IDEA, Eclipse, VS Code)
- Cliente REST (Postman, Insomnia)

## 🚀 Instalación

1. Clonar repositorio:
```bash
git clone [URL_REPOSITORIO]
cd credito-backend
```

2. Configurar base de datos:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/registrocreditos
spring.datasource.username=tu_usuario
spring.datasource.password=tu_password
```

3. Configurar email:

```properties  
spring.mail.host=smtp-relay.brevo.com
spring.mail.port=587
spring.mail.username=tu_usuario
spring.mail.password=tu_apikey
app.email.from=origen@email.com
app.email.to=destino@email.com
```

4. Ejecutar:

```bash
mvn spring-boot:run
```

## 📍 Endpoints API

### Créditos

#### Crear Crédito
```http
POST /api/creditos

{
  "nombreCliente": "Juan Pérez",
  "idCliente": "12345678", 
  "valorCredito": 1000000,
  "tasaInteres": 1.5,
  "plazoMeses": 12,
  "commercial": "Carlos Gómez"
}
```

#### Listar Créditos
```http
GET /api/creditos?page=0&size=10&sort=createdAt,desc
```

Filtros disponibles:
- nombreCliente
- idCliente  
- commercial
- page
- size
- sort

## 💾 Base de Datos

```sql
CREATE TABLE creditos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre_cliente VARCHAR(255) NOT NULL,
    id_cliente VARCHAR(255) NOT NULL, 
    valor_credito DECIMAL(19,2) NOT NULL,
    tasa_interes DECIMAL(5,2) NOT NULL,
    plazo_meses INT NOT NULL,
    commercial VARCHAR(255) NOT NULL,
    created_at DATETIME NOT NULL
);
```

## 📧 Notificaciones

El sistema envía emails automáticos al registrar créditos con:

- Datos del cliente
- Monto
- Comercial
- Fecha/hora

## 🔒 Seguridad

- CORS configurado
- Spring Security
- JWT implementado

## 🔧 Variables de Entorno

```properties
MYSQL_URL=jdbc:mysql://localhost:3306/db
MYSQL_USER=usuario
MYSQL_PASS=password

SMTP_HOST=smtp.host.com
SMTP_USER=user
SMTP_PASS=pass
```

## 📦 Build & Deploy

Build:
```bash
mvn clean package
```

Run:
```bash  
java -jar target/credito-backend.jar
```

## 👨‍💻 Desarrollo

Estructura del proyecto:

```
src/
├── main/
│   ├── java/
│   │   └── com/fya/creditos/
│   │       ├── config/
│   │       ├── controller/
│   │       ├── dto/
│   │       ├── entities/
│   │       ├── repositories/
│   │       └── services/
│   └── resources/
        └── application.properties
```

## ✅ Testing

```bash
mvn test
```

## 📄 Licencia

MIT License

## 👤 Autor

Juan Camilo Gómez Macias

