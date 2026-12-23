# FinTrack — Budget manager
A local personal finance dashboard built with Java 21, Spring Boot, React, Chart.js and relational databases. AI-assisted implementation for learning and interview preparation.

## Features
Track income and expenses, filter transactions by month and type, edit/delete transactions, analyse spending by category and set a per-month budget. Amounts are stored as integer euro cents instead of floating-point numbers. Budget limits are stored in the browser's localStorage; transactions are stored in the database.

## Quick start (Java 21, Maven 3.9+, Node 22+)
```bash
cd frontend
npm ci
npm test
npm run build
cd ..
mkdir -p src/main/resources/static
cp -r frontend/dist/. src/main/resources/static/
mvn test
mvn spring-boot:run
```
Open http://localhost:8080. The default H2 database is saved locally in data/. For PostgreSQL, create a local .env file with DB_PASSWORD set to a strong password then run `docker compose up --build`.

## Architecture
React → REST controller → Spring Data JPA repository → H2 or PostgreSQL. `Transaction` has an integer id, description, type, amountCents, category and date. The REST API supports GET and POST /api/transactions, PUT and DELETE /api/transactions/{id}. Bean Validation rejects invalid input.

## Interview notes
Explain JPA, dependency injection, input validation, HTTP status codes, the difference between H2 and PostgreSQL, and using integer cents to represent money. Tests cover CRUD, invalid input and JavaScript money calculations. This is a local single-user demo; there is no authentication or production deployment. Do not expose it publicly or enter real confidential financial data.

## Français
FinTrack est une application de gestion budgétaire personnelle. Elle permet de saisir des transactions, visualiser le solde et les dépenses par catégorie, filtrer par mois et définir un budget mensuel. Le backend Spring Boot expose une API REST et utilise JPA ; le stockage local H2 peut être remplacé par PostgreSQL via Docker Compose. Les montants sont enregistrés en centimes. Les budgets sont conservés dans le navigateur. Voir les commandes ci-dessus pour lancer les tests et l'application. Démonstration monoposte, sans authentification.
