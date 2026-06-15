ShopSphere – Full-Stack E-Commerce Platform
Full-stack e-commerce application built with Spring Boot backend and React frontend. Features product catalog, user authentication, shopping cart, and real-time inventory management.
Tech Stack
Backend: Java, Spring Boot, Spring Security, MySQL, Hibernate/JPA, JWT
Frontend: React.js, CSS3 (Grid & Flexbox), LocalStorage
Features
RESTful APIs with Spring Boot
JWT-based user authentication
Product catalog with real-time inventory tracking
Shopping cart with persistent state management
Role-based access control (Admin/User)
Responsive UI design
Secure credential management using environment variables
Project Structure
ShopSphere/
├── Backend/
│   ├── src/main/java
│   ├── pom.xml
│   └── application.properties
└── Frontend/
    ├── src/
    ├── package.json
    └── public/
Setup
Backend
git clone [backend-repo-url]
cd ShopSphere-Backend
mvn clean install
mvn spring-boot:run
Frontend
git clone [frontend-repo-url]
cd ShopSphere-Frontend
npm install
npm start
Key Implementation Details
Normalized MySQL database schema for products and categories
Stateless authentication using JWT tokens
Environment variables for secure credential storage
React hooks and LocalStorage for client-side state management
Responsive design with CSS Grid and Flexbox
Contact
[LinkedIn] | [Portfolio]
