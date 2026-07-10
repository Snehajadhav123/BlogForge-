# BlogForge

A full-stack blogging application with both a server-rendered web UI and a REST API, built to practice a properly layered Spring Boot architecture — controller, service, repository, and DTOs — with centralized error handling.

## Features

- Create, view, edit, and delete blog posts
- Server-rendered web UI (Thymeleaf + Bootstrap) for browser use
- REST API (`/api/posts`) returning JSON, for programmatic/API access
- Layered architecture: controllers → service layer → repository → database
- DTOs used at the boundary instead of exposing JPA entities directly
- Centralized exception handling via `@ControllerAdvice`, returning proper HTTP status codes (404, 500) for API calls and a friendly error page for the web UI
- Data persisted in MySQL via Spring Data JPA

## Tech Stack

- **Backend:** Java 21, Spring Boot 3.5, Spring Data JPA / Hibernate
- **Frontend:** Thymeleaf, Bootstrap
- **Database:** MySQL
- **Build Tool:** Maven

## Project Structure

```
src/main/java/com/blog/BloggingProject/
├── BloggingProjectApplication.java     # App entry point
├── controller/
│   ├── PostController.java             # Web routes - returns Thymeleaf views
│   └── PostRestController.java         # REST API - returns JSON
├── service/
│   ├── PostService.java                # Service interface
│   └── PostServiceImpl.java            # Business logic, entity <-> DTO mapping
├── repository/
│   └── PostRepo.java                   # Spring Data JPA repository
├── model/
│   └── Post.java                       # Post entity (id, title, author, content)
├── dto/
│   ├── PostDTO.java                    # Post data transfer object
│   └── ErrorResponseDTO.java           # Structured error response for API clients
└── exception/
    ├── PostNotFoundException.java      # Thrown when a post id doesn't exist
    └── GlobalExceptionHandler.java     # Centralized handler for both web & API errors

src/main/resources/
├── application.properties              # DB config
└── templates/
    ├── index.html                      # Home page - lists all posts
    ├── newPost.html                    # Create new post form
    ├── editPost.html                   # Edit existing post form
    └── error.html                      # Friendly error page for web UI
```

## Architecture

Both the web controller and the REST controller delegate to the same `PostService`, which is the single source of business logic and handles converting between the `Post` entity and `PostDTO`. This means the web UI and the API stay consistent — a bug fix or validation rule in the service layer applies to both automatically.

Errors are handled in one place: `GlobalExceptionHandler` checks whether the incoming request was to `/api/**` or a regular web page, and responds accordingly — JSON with a status code for API clients, an `error.html` page for browser users.

## API Reference

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/posts` | Get all posts |
| GET | `/api/posts/{id}` | Get a single post by id |
| POST | `/api/posts` | Create a new post |
| PUT | `/api/posts/{id}` | Update an existing post |
| DELETE | `/api/posts/{id}` | Delete a post |

Example request body for `POST /api/posts`:
```json
{
  "title": "My First Post",
  "author": "Sneha",
  "content": "This is the content of the post."
}
```

## Web Routes

| Route | Method | Description |
|---|---|---|
| `/` | GET | Home page, lists all blog posts |
| `/new` | GET | Form to create a new post |
| `/save` | POST | Saves a new post |
| `/edit/{id}` | GET | Form to edit an existing post |
| `/update` | POST | Updates the edited post |
| `/delete/{id}` | GET | Deletes a post by id |

## Getting Started

### Prerequisites
- Java 21
- Maven
- MySQL running locally

### Setup

1. Clone the repo
   ```bash
   git clone https://github.com/YOUR_USERNAME/BlogForge.git
   cd BlogForge
   ```

2. Create a MySQL database named `blogpost`
   ```sql
   CREATE DATABASE blogpost;
   ```

3. Update `src/main/resources/application.properties` with your own MySQL username and password:
   ```properties
   spring.datasource.url=jdbc:mysql://127.0.0.1:3306/blogpost
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

4. Run the app
   ```bash
   ./mvnw spring-boot:run
   ```

5. Open your browser at `http://localhost:8081` for the web UI, or call `http://localhost:8081/api/posts` for the REST API.

## Future Improvements

- Add user authentication so posts are tied to individual accounts
- Add pagination for the post list
- Add request validation (e.g. required fields, max length) with proper 400 responses
- Add unit/integration tests for the service and REST layers

## Author

**Sneha Vijay Jadhav**
[LinkedIn](#) | sneha1405jadhav@gmail.com
