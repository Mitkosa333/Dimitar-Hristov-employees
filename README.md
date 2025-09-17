## Technologies

- Backend: Java 21, Spring Boot, Spring Data JPA, PostgreSQL, OpenCSV
- Frontend: React 18 + TypeScript, Create React App
- Build: Gradle (BE), npm (FE)

## How to Run

1) Backend (port 8080)
```bash
cd BE
# Configure DB in src/main/resources/application.properties if needed:
# spring.datasource.url=jdbc:postgresql://localhost:5432/employees_db
# spring.datasource.username=postgres
# spring.datasource.password=your_password
./gradlew bootRun
```

2) Frontend (port 3000)
```bash
cd FE
npm install
# Set API base URL (Backend exposes /api prefix)
export REACT_APP_API_BASE_URL=http://localhost:8080/api
npm install
npm start
```

## HTTP Endpoints (BE)

- POST /api/employees/upload-csv
  - Upload and process a CSV file (multipart/form-data)
  - Form fields:
    - file: CSV file (required)
    - dateFormat: optional date pattern (e.g. `yyyy-MM-dd`)
- GET /api/employees/longest-working-colleagues
  - Returns two employee IDs with the longest total overlap
- GET /api/colleagues/collaborations
  - List calculated colleague collaborations

Notes:
- Default BE URL: http://localhost:8080
- Default FE URL: http://localhost:3000

## CSV Format

Required fields (in order):

- Employee ID
- Project ID
- Date From (YYYY-MM-DD)
- Date To (YYYY-MM-DD or empty for current)

Notes:
- Dates must be in YYYY-MM-DD format
- "Date To" can be empty or the literal `NULL` to indicate employment continues to current date

Sample:
```csv
Employee ID,Project ID,Date From,Date To
1,100,2020-01-15,2021-06-30
1,200,2021-03-01,NULL
2,100,2020-02-01,2021-05-15
2,300,2021-04-01,2022-01-31
```