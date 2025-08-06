# ISR Application

A full-stack application with ReactJS frontend and Spring Boot backend for managing functional requirements with LeanIX integration.

## Project Structure

```
ISR_Application/
├── frontend/          # ReactJS application
├── backend/           # Spring Boot application
└── README.md
```

## Features

### Frontend (ReactJS)
- **Submit Functional Requirements**: Form to submit new functional requirements with LeanIX information
- **Search Functionality**: Search existing functional requirements by LeanIX field
- **Real-time Results**: Display search results with detailed information
- **Responsive Design**: Modern, user-friendly interface
- **Error Handling**: Comprehensive error messages and validation

### Backend (Spring Boot)
- **RESTful API**: Complete CRUD operations for functional requirements
- **Search API**: Search functionality with case-insensitive matching
- **SQLite Database**: In-memory database for data persistence
- **CORS Support**: Configured for frontend integration
- **JPA/Hibernate**: Object-relational mapping

## Prerequisites

- Node.js (v14 or higher)
- Java 17 or higher
- Maven (optional - Maven wrapper is included)

## Quick Start

### 1. Start the Backend (Spring Boot)

Navigate to the backend directory and start the Spring Boot application:

```bash
cd backend
./mvnw spring-boot:run
```

For Windows:
```bash
cd backend
mvnw.cmd spring-boot:run
```

The backend will start on `http://localhost:8080`

### 2. Start the Frontend (ReactJS)

In a new terminal, navigate to the frontend directory and start the React application:

```bash
cd frontend
npm install
npm start
```

The frontend will start on `http://localhost:3000`

## API Endpoints

### Backend API (http://localhost:8080/api)

- `POST /functional-requirements` - Create a new functional requirement
- `GET /functional-requirements` - Get all functional requirements
- `GET /functional-requirements/search?leanIX={searchTerm}` - Search by LeanIX field

### Example API Usage

```bash
# Submit a new functional requirement
curl -X POST http://localhost:8080/api/functional-requirements \
  -H "Content-Type: application/json" \
  -d '{"functionalRequirement":"System must support user authentication","leanIX":"AUTH-001"}'

# Search by LeanIX
curl "http://localhost:8080/api/functional-requirements/search?leanIX=AUTH"
```

## Database Schema

The application uses SQLite in-memory database with the following table:

```sql
CREATE TABLE functional_requirement (
    id INTEGER PRIMARY KEY,
    functional_requirement TEXT,
    lean_ix VARCHAR(255),
    created_at TIMESTAMP
);
```

## Usage

1. **Submit Functional Requirements**:
   - Fill in the "Functional Requirement" text area
   - Enter the "LeanIX" identifier
   - Click "Submit" to save to the database

2. **Search Functional Requirements**:
   - Enter a search term in the "Search by LeanIX" field
   - Click "Search" to find matching records
   - View results with full details including creation timestamp

## Development

### Running Tests

Backend tests:
```bash
cd backend
./mvnw test
```

Frontend tests:
```bash
cd frontend
npm test
```

### Building for Production

Backend:
```bash
cd backend
./mvnw package
```

Frontend:
```bash
cd frontend
npm run build
```

## Technologies Used

- **Frontend**: ReactJS, Axios, CSS3
- **Backend**: Spring Boot, Spring Data JPA, Hibernate
- **Database**: SQLite (in-memory)
- **Build Tools**: Maven (backend), npm (frontend)
- **Testing**: JUnit 5, Mockito

## Troubleshooting

- Ensure both backend (port 8080) and frontend (port 3000) are running
- Check browser console for any CORS errors
- Verify database connection in backend logs
- Clear browser cache if UI doesn't update

## License

This project is for educational and demonstration purposes. 