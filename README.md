🛒 Full Stack E-Commerce Web Application

A Full Stack E-Commerce Web Application developed using Spring Boot (Java) for the backend and ReactJS with Vite for the frontend.
This project demonstrates end-to-end integration of RESTful APIs, database persistence, image handling, cart management, and stock control, designed mainly for learning, practice, and demonstration purposes.

📌 Project Objective

The main goal of this project is to:

Understand full stack development

Implement REST APIs using Spring Boot

Build a modern frontend using React + Vite

Handle real-world features like cart, stock, images, and persistence

🧰 Tech Stack
🔹 Frontend

ReactJS

Vite

JavaScript (ES6+)

HTML5 & CSS3

Bootstrap

Axios

🔹 Backend

Java 17+

Spring Boot

Spring Data JPA

RESTful APIs

Maven

🔹 Database

MySQL (for permanent storage)

H2 (used earlier for testing)

📁 Project Structure
SpringBoot-Reactjs-Ecommerce
│
├── Ecommerce-Backend
│   ├── controller        # REST Controllers
│   ├── service           # Business Logic
│   ├── repository        # JPA Repositories
│   ├── model             # Entity Classes
│   ├── resources
│   │   ├── application.properties
│   │   └── data.sql
│   └── pom.xml
│
├── Ecommerce-Frontend
│   ├── public
│   ├── src
│   │   ├── components    # Reusable UI Components
│   │   ├── Context       # Global State Management
│   │   ├── assets        # Images & Icons
│   │   ├── App.jsx
│   │   └── main.jsx
│   ├── package.json
│   └── vite.config.js
│
└── README.md
✨ Features Implemented
🛍️ Product Management

Add new products with image upload

Update product details

Delete products

View all products

View product by ID

🖼️ Image Handling

Product images uploaded from frontend

Images stored in backend as BLOB

Images fetched via REST API

Displayed dynamically in UI

📦 Stock Management

Each product has stock quantity

Add to Cart limited by available stock

“Out of Stock” shown when quantity is zero

Button disabled for unavailable products

Popup message when user exceeds stock limit

🛒 Cart Functionality

Add products to cart

Increase/decrease quantity

Remove product from cart

Cart stored using Local Storage

Cart persists even after page refresh

🗂️ Category Filtering

Laptop

Mobile

Headphones

Electronics

Fashion

Personal Care

Home Appliances

Toys

📱 UI Features

Responsive design

Bootstrap-based UI

Clean product cards

Error handling UI

📡 REST API Endpoints
Method	Endpoint	Description
GET	/api/products	Fetch all products
GET	/api/product/{id}	Get product by ID
GET	/api/product/{id}/image	Fetch product image
POST	/api/product	Add new product
PUT	/api/product/{id}	Update product
DELETE	/api/product/{id}	Delete product
GET	/api/products/search?keyword=	Search products
⚙️ Backend Setup
🔹 Database Configuration (MySQL)
spring.datasource.url=jdbc:mysql://localhost:3306/ecomdb
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
🔹 Run Backend
cd Ecommerce-Backend
mvn spring-boot:run

Backend runs at:

http://localhost:8080
⚙️ Frontend Setup
🔹 Install Dependencies
cd Ecommerce-Frontend
npm install
🔹 Run Frontend
npm run dev

Frontend runs at:

http://localhost:5173
🔗 Backend–Frontend Connection

Axios base URL configured to connect backend:

axios.get("http://localhost:8080/api/products");
💾 Data Persistence

Product data is stored in MySQL

Data remains available after server restart

Cart data stored in browser Local Storage

🚀 Future Enhancements

User Authentication (Login / Signup)

Role-based access (Admin / User)

Order history

Payment gateway integration

Wishlist functionality

Admin dashboard

🧪 Learning Outcomes

REST API development

React Context API

File upload handling

Database persistence

Full stack integration

Real-world e-commerce logic

⭐ Conclusion

This project helped me gain hands-on experience in full stack development, covering frontend, backend, database, and real-time user interactions.
