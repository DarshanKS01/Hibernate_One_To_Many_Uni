# Hibernate One-To-Many Unidirectional Mapping

This project demonstrates a **One-To-Many Unidirectional** relationship using Hibernate and Java. In this mapping, one entity is associated with a collection of another entity, but the child entity has no knowledge of the parent.

## 🚀 Project Overview
* **Framework:** Hibernate 6.x / 5.x
* **Language:** Java
* **Database:** MySQL 
* **Tool:** Eclipse IDE

## 🛠️ Technologies Used
* **Hibernate Core:** For ORM (Object-Relational Mapping).
* **JDBC Driver:** To connect with the database.
* **Maven/User Libraries:** For dependency management.

## 📂 Project Structure
* `src/com/gt/entity`: Contains the Persistent classes (Entities).
* `src/com/gt/driver`: Contains the Main class to run the CRUD operations.
* `hibernate.cfg.xml`: Configuration for Database URL, Username, and Password.

## 📝 Configuration
Ensure your `hibernate.cfg.xml` is updated with your local database credentials:
```xml
<property name="connection.url">jdbc:mysql://localhost:3306/your_db_name</property>
<property name="connection.username">root</property>
<property name="connection.password">your_password</property>
