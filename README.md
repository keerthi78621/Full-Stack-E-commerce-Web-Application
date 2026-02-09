# 🛒 Full Stack E-Commerce Web Application
A Full Stack E-Commerce Web Application developed using Spring Boot (Java) for the backend and ReactJS with Vite for the frontend.

This project demonstrates end-to-end integration of RESTful APIs, database persistence, image handling, cart management, and stock control, designed mainly for learning, practice, and demonstration purposes.

# 📌 Project Objective
The main goal of this project is to:
Understand full stack development
Implement REST APIs using Spring Boot
Build a modern frontend using React + Vite
Handle real-world features like cart, stock, images, and persistence

# 🧰 Tech Stack
# 🔹 Frontend
ReactJS,
Vite,
JavaScript (ES6+),
HTML5 & CSS3,
Bootstrap,
Axios.

# 🔹 Backend
Java 17+,
Spring Boot,
Spring Data JPA,
RESTful APIs,
Maven.

# 🔹 Database
MySQL (for permanent storage),
H2 (used earlier for testing)

# 📁 Project Structure
* SpringBoot-Reactjs-Ecommerce
* Ecommerce-Backend (controller, service, repository, model)
* Ecommerce-Frontend (components, Context, assets)

# ✨ Features Implemented
🛍️ Product Management
Add new products with image upload
Update product details
Delete products
View all products
View product by ID

# 🖼️ Image Handling
Product images uploaded from frontend
Images stored in backend as BLOB
Images fetched via REST API

# 📦 Stock Management
Each product has stock quantity
Add to Cart limited by available stock
Out of Stock shown when quantity is zero
Button disabled for unavailable products

# 🛒 Cart Functionality
Add products to cart
Increase/decrease quantity
Remove product from cart
Cart stored using Local Storage

# 📡 REST API Endpoints
GET /api/products (Fetch all products)
GET /api/product/{id} (Get product by ID)
POST /api/product (Add new product)
PUT /api/product/{id} (Update product)
DELETE /api/product/{id} (Delete product)

# ⚙️ Backend Setup
🔹 Database Configuration
Update your application.properties with your MySQL URL, username, and password.

# 🔹 Run Backend
Step one: cd Ecommerce-Backend
Step two: mvn spring-boot:run

# ⚙️ Frontend Setup
🔹 Install Dependencies
Step one: cd Ecommerce-Frontend
Step two: npm install

🔹 Run Frontend
Step one: npm run dev

# 💾 Data Persistence
Product data is stored in MySQL
Data remains available after server restart
Cart data stored in browser Local Storage

# 🧪 Learning Outcomes
REST API development
React Context API
File upload handling
Database persistence
