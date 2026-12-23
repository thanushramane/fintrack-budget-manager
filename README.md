# FinTrack — Personal budget manager (JavaScript edition)

AI-assisted learning portfolio for CDA internships. React, HTML, CSS, JavaScript, Node.js, Express and JSON file persistence.

## Features
Track income and expenses, filter by month and type, edit/delete transactions, analyse spending with CSS charts and manage monthly budgets. Both transactions and budgets persist in the local server's JSON file. Amounts are represented in integer euro cents.

## Run locally (Node.js 22+)
```bash
npm ci
npm test
npm run build
npm start
```
Open http://localhost:3001. Use npm run server and npm run dev in separate terminals for hot reload. Docker: docker compose up --build; a named volume preserves the data.

## API and architecture
React → Express → data/store.json. GET/POST /api/transactions, PUT/DELETE /api/transactions/:id, GET/PUT /api/budgets/:month. The server validates cents, category and calendar dates; the JSON repository atomically replaces the data file. This is a local single-user demo, not financial advice or a production service. No authentication or database concurrency; use fictional data. GitHub Pages cannot host the Node backend.

## Français
FinTrack est une application de gestion budgétaire en React et Node.js. Elle permet de saisir des revenus et dépenses, afficher le solde, filtrer par mois et type, analyser les dépenses par catégorie et définir un budget mensuel. Les montants sont enregistrés en centimes et les données conservées dans un fichier JSON. Exécuter npm ci, npm test, npm run build puis npm start ; ouvrir http://localhost:3001. L'ancienne version Java/PostgreSQL reste accessible dans l'historique Git. Démonstration monoposte sans authentification : utiliser uniquement des données fictives.
