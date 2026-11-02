# SpendWise AI — AI-Powered Personal Expense Tracker (Frontend)

SpendWise AI is a modern, responsive personal financial management dashboard built with **React**, **Vite**, **Tailwind CSS**, and **Recharts**, engineered to connect seamlessly with an enterprise **Spring Boot 4.0.1** backend leveraging **Spring Security (JWT)**, **PostgreSQL**, and **Spring AI with Ollama (llama3.2)**.

All financial amounts are tailored for Indian Rupees (**₹**).

---

## 🚀 Features

- **JWT Authentication & Security**:
  - Secure Registration (`/register`) and Login (`/login`)
  - Auto-injection of JWT Bearer tokens via Axios request interceptors
  - Automatic 401 handling, session expiration detection, and redirect loop avoidance
  - Protected route guard (`ProtectedRoute`)
- **Financial Dashboard (`/dashboard`)**:
  - 4 Key Performance Indicators (Total Income, Total Expenses, Total Savings, Budget Remaining)
  - Month and Year selector with real-time refresh
  - Side-by-side Monthly Income vs Expenses bar chart
  - Expense Category Donut / Pie chart
  - 5 Most Recent transactions with quick navigations
- **Transaction Management (`/transactions`)**:
  - Full CRUD: Create, View, Edit, and Delete transactions
  - Filter by type (`INCOME`, `EXPENSE`), category, and date
  - Local multi-field search (by note, category, or amount)
  - Date and Amount sorting
  - Confirmation modal for destructive actions
- **Category Budgeting (`/budgets`)**:
  - Monthly category spending caps with utilization progress bars
  - Color-coded health indicators: Green (<70%), Amber (70–99%), Red (≥100%)
  - Overspending alerts and remaining balance calculation
- **Reports & Analytics (`/reports`)**:
  - Detailed monthly breakdowns and category share distribution
  - Client-side CSV report export based on currently loaded monthly data
- **AI Financial Insights (`/ai-insights`)**:
  - Direct integration with Spring Boot's Spring AI Ollama (`llama3.2`) endpoint
  - 90-second extended timeout for local LLM inference
  - Readable paragraph formatting with one-click clipboard copying
- **Visual & Design Excellence**:
  - Dark fintech sidebar with emerald green accents (`#10b981`)
  - Full dark / light mode toggle
  - Inter Google typography & Framer Motion micro-interactions
  - Fully responsive on mobile, tablet, and desktop

---

## 🛠️ Technology Stack

- **Framework**: React 19 (JavaScript JSX) + Vite
- **Routing**: React Router DOM v7
- **Styling**: Tailwind CSS v3, PostCSS, Autoprefixer
- **Icons**: Lucide React
- **Visualizations**: Recharts
- **Animations**: Framer Motion
- **Notifications**: React Hot Toast
- **HTTP Client**: Axios with JWT Interceptors

---

## 📁 Project Structure

```text
expense-tracker-frontend/
├── package.json
├── .env
├── .env.example
├── .gitignore
├── index.html
├── vite.config.js
├── README.md
└── src/
    ├── main.jsx
    ├── App.jsx
    ├── api/
    │   ├── axiosClient.js
    │   ├── authApi.js
    │   ├── transactionApi.js
    │   ├── budgetApi.js
    │   ├── reportApi.js
    │   └── aiApi.js
    ├── context/
    │   └── AuthContext.jsx
    ├── routes/
    │   └── ProtectedRoute.jsx
    ├── pages/
    │   ├── Login.jsx
    │   ├── Register.jsx
    │   ├── Dashboard.jsx
    │   ├── Transactions.jsx
    │   ├── Budget.jsx
    │   ├── Reports.jsx
    │   ├── AiInsights.jsx
    │   └── NotFound.jsx
    ├── components/
    │   ├── Navbar.jsx
    │   ├── Sidebar.jsx
    │   ├── AppLayout.jsx
    │   ├── TransactionForm.jsx
    │   ├── TransactionTable.jsx
    │   ├── CategoryPieChart.jsx
    │   ├── MonthlyBarChart.jsx
    │   ├── BudgetProgress.jsx
    │   ├── DashboardCard.jsx
    │   ├── ConfirmationModal.jsx
    │   ├── LoadingSpinner.jsx
    │   ├── EmptyState.jsx
    │   └── ErrorMessage.jsx
    ├── utils/
    │   └── format.js
    └── styles/
        └── index.css
```

---

## ⚙️ Installation & Setup

### 1. Prerequisites
- Node.js (v18 or newer)
- npm or yarn
- Running Spring Boot backend at `http://localhost:8080`

### 2. Environment Configuration
Ensure `.env` contains your backend API URL:
```env
VITE_API_URL=http://localhost:8080/api
```

### 3. Install Dependencies
```bash
npm install
```

### 4. Start Development Server
```bash
npm run dev
```
The application will run at `http://localhost:5173`.

### 5. Production Build
```bash
npm run build
```

---

## 🔗 Backend API Contracts

| Method | Endpoint | Description |
|---|---|---|
| `POST` | `/api/auth/register` | Register user (`name`, `email`, `password`) |
| `POST` | `/api/auth/login` | Login user (`email`, `password`) |
| `GET` | `/api/transactions` | Fetch all user transactions |
| `POST` | `/api/transactions` | Create transaction (`type`, `category`, `amount`, `date`, `note`) |
| `GET` | `/api/transactions/{id}` | Get transaction by ID |
| `PUT` | `/api/transactions/{id}` | Update transaction by ID |
| `DELETE` | `/api/transactions/{id}` | Delete transaction by ID |
| `GET` | `/api/budgets/monthly?year={y}&month={m}` | Fetch budgets for specific month |
| `POST` | `/api/budgets` | Create category budget (`category`, `amount`, `year`, `month`) |
| `PUT` | `/api/budgets/{id}` | Update category budget |
| `DELETE` | `/api/budgets/{id}` | Delete budget by ID |
| `GET` | `/api/reports/monthly?year={y}&month={m}` | Fetch monthly financial report & category totals |
| `GET` | `/api/ai/insights?year={y}&month={m}` | Generate Ollama AI insights (90s timeout) |

---

## 🛡️ Security Best Practices
- JWT secrets remain strictly on the Spring Boot backend.
- Database passwords and backend keys are never exposed in the client.
- Authentication tokens are stored safely in `localStorage` and sent over HTTPS/HTTP via standard `Authorization: Bearer <token>` headers.
