# 📚 BookStorePro – Advanced Book Management API  

**BookStorePro** is a fully functional backend **REST API** built using **Java Spring Boot**, designed to manage books with advanced search, pagination, sorting, and price update features.  
It’s perfect for learning **Spring Boot**, **Spring Data JPA**, **MySQL**, and **REST API best practices**.  

---

## 🚀 Features

- ✅ **Add Books** – Store book details including title, author, price, and published date.  
- ✅ **Search Books by Title** – Case-insensitive partial match search.  
- ✅ **Find Books Cheaper Than a Price** – Quickly filter books under a specific price.  
- ✅ **Pagination + Sorting** – Efficient retrieval of books with pageable & sortable results.  
- ✅ **Update Book Price by ID** – Update only the book price without overwriting other fields.  
- ✅ **Top 3 Expensive Books** – Retrieve the three most expensive books in the collection.  
- ✅ **MySQL Integration** – Persistent database storage for all books.  

---

## 🧰 Tech Stack

| Layer          | Technology |
|----------------|------------|
| **Backend**    | Java 24, Spring Boot 3.5.4 |
| **Database**   | MySQL 8+ |
| **ORM**        | Spring Data JPA (Hibernate) |
| **Build Tool** | Maven |
| **Validation** | Jakarta Bean Validation |
| **Testing**    | Postman / Swagger |
| **IDE**        | IntelliJ IDEA / VSCode |

---

## 📂 Project Structure

```
BookStorePro/
├── controller/              # All REST API endpoints
├── entity/                  # JPA Entity classes
├── repository/              # Data Access layer (Spring Data JPA)
├── service/                  # Business logic layer
├── resources/
│   ├── application.properties # DB configuration
└── BookStoreProApplication.java # Main Spring Boot application
```

---

## ⚙️ Setup & Installation

### 1️⃣ Clone the Repository
```bash
git clone https://github.com/yourusername/BookStorePro.git
cd BookStorePro
```

### 2️⃣ Configure MySQL Database
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/bookstorepro
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 3️⃣ Build & Run the Application
```bash
mvn clean install
mvn spring-boot:run
```

### 4️⃣ Access API
Server will start at:  
```
http://localhost:8080
```

---

## 📑 API Endpoints

### 📘 Book APIs

| Method  | URL | Description | Example Body / Params |
|---------|-----|-------------|-----------------------|
| **POST** | `/api/books` | Add a new book | ```json { "title": "Spring Boot in Action", "author": "Craig Walls", "price": 499.99, "publishedDate": "2025-08-09" } ``` |
| **GET** | `/api/books/search?title=Spring` | Search books by title | Query param: `title` |
| **GET** | `/api/books/under/{price}` | Find books cheaper than given price | Path param: `price` |
| **GET** | `/api/books/paged?page=0&size=5&sort=price,asc` | Get books with pagination & sorting | Query params: `page`, `size`, `sort` |
| **PUT** | `/api/books/{id}/price` | Update book price by ID | ```json { "price": 550.0 } ``` |
| **GET** | `/api/books/top3` | Get top 3 expensive books | — |

---

## 📤 Sample JSON Payload

```json
{
  "title": "Spring Boot in Action",
  "author": "Craig Walls",
  "price": 499.99,
  "publishedDate": "2025-08-09"
}
```

---

## 📌 Example Postman Test Flow

1️⃣ **Add Book** – POST `/api/books` with JSON body.  
2️⃣ **Search by Title** – GET `/api/books/search?title=Spring`.  
3️⃣ **Find Cheaper Books** – GET `/api/books/under/500`.  
4️⃣ **Paginated View** – GET `/api/books/paged?page=0&size=5&sort=price,asc`.  
5️⃣ **Update Price** – PUT `/api/books/{id}/price` with JSON body.  
6️⃣ **Top 3 Expensive Books** – GET `/api/books/top3`.  

---

## ⚠️ Error Response Format

If a request fails, the API responds with:

```json
{
  "timestamp": "2025-08-09T22:15:28.592Z",
  "message": "Book not found",
  "path": "/api/books/5/price"
}
```

---

## 🛠️ Future Improvements

- 📌 Add Author & Category entities for relational mapping.  
- 📌 Implement Swagger UI for interactive API documentation.  
- 📌 Add request validation with `@Valid` and `@NotBlank`.  
- 📌 Implement authentication & authorization using Spring Security.  
- 📌 Deploy the project on AWS / Railway.  

---

## 👨‍💻 Author

**Naitik Verma**  
💼 Full Stack Developer | Java • Spring Boot • React • Flutter  
📧 naitikverma036@gmail.com  
🔗 [LinkedIn](https://www.linkedin.com/in/naitik-verma-b9686b190/)
