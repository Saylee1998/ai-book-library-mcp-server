# AI Book Library MCP Server

An AI-powered book management system built using **Spring Boot, JPA, and Model Context Protocol (MCP)**, integrated with **Claude Desktop** to enable natural language interaction with backend tools.

---

## Features

-  Add, update, delete books
-  Search by name, author, genre, year
-  Filter books by price and price range
-  AI integration using MCP (Claude Desktop)
-  Natural language → backend tool execution
-  H2 in-memory database (JPA + Hibernate)

---

## How it works

```text
Claude (AI)
   ↓
MCP Protocol
   ↓
Spring Boot Application
   ↓
JPA Repository → H2 Database
   ↓
Response back to Claude UI
```

---

## Tech Stack

-  Java 21
-  Spring Boot 3.x
-  Spring Data JPA
-  H2 Database
-  Spring AI MCP Server
-  Claude Desktop

---

## ️ MCP Tools Exposed

###  CRUD

- `add_book`
- `update_book`
- `delete_book`

### Search & Filters

- `get_all_books`
- `get_book_by_id`
- `search_books_by_name`
- `search_books_by_author`
- `get_books_by_genre`
- `get_books_by_year`

### Price-based

- `get_books_by_max_price`
- `get_books_by_price_range`

---

## Example Prompts

```
Show all books under $20
```

```
Add a book named Deep Work by Cal Newport published in 2016, genre Productivity, price 25.99
```

```
Find books by author Robert Martin
```
```
Update book with id 1 to price 29.99
```
---

## Sample Output

AI retrieves and summarizes:

- 7 books found under $20
- Pride and Prejudice - $10.99
- 1984 - $13.99
- ...


---

##  Screenshots

### 1. MCP Server Running in Claude

![MCP Running](screenshots/mcp-running.png)

### 2. Fetch All Books

![All Books](screenshots/all-books.png)

### 3. Price Filtering

![Price Filter](screenshots/price-filter.png)

### 4. Add Book via AI

![Add Book](screenshots/add-book.png)

### 5. Tool Execution View

![Tool Execution](screenshots/tool-execution.png)

---


### Project Structure
```
book-library-mcp-server
├── src
│   ├── main
│   │   ├── java/com/project/book_library_mcp_server
│   │   │   ├── config
│   │   │   │   └── DataInitializer.java
│   │   │   ├── entity
│   │   │   │   └── Book.java
│   │   │   ├── repository
│   │   │   │   └── BookRepository.java
│   │   │   ├── service
│   │   │   │   └── BookService.java
│   │   │   ├── tools
│   │   │   │   └── BookTool.java
│   │   │   └── Application.java
│   │   └── resources
│   │       └── application.properties
├── screenshots
├── target
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

---

##  Running the Project

### 1. Build the project

```bash
./mvnw clean package
```

### 2. Configure in Claude Desktop

Edit `claude_desktop_config.json`:

```json
{
  "mcpServers": {
    "book-library": {
      "command": "java",
      "args": [
        "-jar",
        "target/book-library-mcp-server-0.0.1-SNAPSHOT.jar"
      ]
    }
  }
}
```

### 3. Restart Claude and start chatting 

---

##  Key Highlights

-  Built a real-world AI tool integration system
-  Demonstrated MCP protocol usage
-  Designed layered architecture (Controller-less MCP tools)
-  Implemented natural language → backend execution

---

##  Future Improvements

-  Pagination support
-  PostgreSQL integration
-  REST API alongside MCP
-  Authentication & authorization
-  Deployment (Docker + cloud)

---

##  Author

**Saylee**

---