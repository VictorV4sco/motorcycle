# Motorcycle Comparison App

A full-stack web application designed to help motorcycle enthusiasts discover and compare motorcycles in a simple and intuitive way.

The main goal of this project is to provide detailed motorcycle information and allow users to compare specifications such as engine performance, dimensions, weight, fuel capacity, and other relevant features side by side.

## Project Status

This project is currently in its initial development stage. The backend and frontend applications have been created, and new features will be added progressively.

## Technologies

### Backend

- Java 17
- Spring Boot 4
- Spring Web MVC
- Spring Data JPA
- Bean Validation
- MySQL
- Maven
- JUnit 5

### Frontend

- Next.js 16
- React 19
- TypeScript
- Tailwind CSS 4
- ESLint

## Project Structure

```text
motorcycle/
|-- backend/
|   `-- Motorcycle/    # Spring Boot REST API
`-- frontend/
    `-- motorcycle/    # Next.js web application
```

## Planned Features

- Browse a catalog of motorcycles
- Search and filter motorcycles
- View detailed motorcycle specifications
- Compare multiple motorcycles side by side
- Organize motorcycle data by brand and category
- Provide a responsive experience for desktop and mobile devices

## Getting Started

### Prerequisites

Make sure the following tools are installed:

- Java 17 or newer
- Node.js
- npm
- MySQL

### Running the Backend

From the project root:

```bash
cd backend/Motorcycle
./mvnw spring-boot:run
```

On Windows PowerShell:

```powershell
cd backend/Motorcycle
./mvnw.cmd spring-boot:run
```

### Running the Frontend

From the project root:

```bash
cd frontend/motorcycle
npm install
npm run dev
```

The frontend will be available at [http://localhost:3000](http://localhost:3000).

## Roadmap

The architecture, data model, API endpoints, and user interface are still under development. This README will evolve as the project grows.

## License

This project is licensed under the MIT License. See the [LICENSE](LICENSE) file for details.
