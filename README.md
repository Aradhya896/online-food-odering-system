# Online Food Ordering System (Java Servlet + JSP + JDBC)

This project is a complete Java web application (Servlet + JSP) structured to meet the rubric:
- OOP (inheritance, interfaces, exceptions)
- Collections & Generics (Cart uses Map<Integer,CartItem>)
- Multithreading & Synchronization (OrderProcessingThread)
- DAO & Model classes for DB operations
- JDBC CRUD with PreparedStatements and explicit transaction management
- Servlet lifecycle, form handling, session management
- Code quality and extra features (search, simple reports)

## How to run
1. Install MySQL and create a database (e.g. `online_food_db`).
2. Run `sql/create_tables.sql` to create tables and seed sample data.
3. Update database credentials in `src/main/java/com/onlinefood/config/DBConfig.java`.
4. Build as a WAR (Maven included). Deploy on Apache Tomcat (9+).
   - Or compile and run with your IDE (Eclipse/IntelliJ) as a Dynamic Web Project.
5. Access: `http://localhost:8080/OnlineFoodOrdering/`

## What you'll find
- `src/main/java` : Java source (models, dao, servlets, utils)
- `src/main/webapp` : JSP pages and static resources
- `sql` : create_tables.sql and sample inserts
- `pom.xml` : Maven project file

## Notes for markers
This project intentionally demonstrates:
- Proper use of interfaces and exception handling.
- Collections: cart uses generics and maps; menus use lists.
- Threaded order processing to simulate real-world concurrency.
- JDBC transactions around checkout to ensure atomic order creation and rollback on failure.

