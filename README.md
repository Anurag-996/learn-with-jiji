# Learn with Jiji – Backend Service

Backend service for **Learn with Jiji**, an AI-powered learning companion.
The API accepts user questions, stores them, and returns a mocked AI-generated answer along with curated learning resources (PPTs and videos) hosted on Supabase.

---

## Tech Stack

- Java 21
- Spring Boot 4.0.x
- Spring Data JPA
- PostgreSQL (Supabase)
- Supabase Storage
- Hibernate (schema validation mode)

---

## Supabase Schema / SQL

### profiles

```sql
create table profiles (
  id uuid primary key default gen_random_uuid(),
  name text not null,
  email text unique,
  created_at timestamptz default now()
);

alter table profiles enable row level security;

create policy "Public read profiles"
on profiles for select using (true);

create policy "Insert profiles"
on profiles for insert with check (true);
```

### queries

```sql
create table queries (
  id uuid primary key default gen_random_uuid(),
  user_id uuid not null,
  query_text text not null,
  created_at timestamptz default now(),
  constraint fk_queries_profiles
    foreign key (user_id) references profiles(id)
);

alter table queries enable row level security;

create policy "Insert queries"
on queries for insert with check (true);

create policy "Read queries"
on queries for select using (true);
```

### resources

```sql
create table resources (
  id uuid primary key default gen_random_uuid(),
  title text not null,
  type text,
  storage_path text not null,
  description text,
  created_at timestamptz default now()
);

alter table resources enable row level security;

create policy "Public read resources"
on resources for select using (true);
```

## Authentication & RLS

### Authentication

Authentication is mocked for this assignment. A predefined user (demo@learnwithjiji.com) exists in the `profiles` table and all incoming requests are associated with this mocked user.

### Row Level Security (RLS)

RLS is enabled on all tables (`profiles`, `queries`, `resources`). Policies explicitly allow reading `profiles` and `resources`, and inserting/reading `queries`. Security is enforced at the database level, independent of the API.

## How to Run

### Prerequisites

- Java 21
- Maven
- Supabase project

### Configuration

Below is an example `application.yml` for local development:

```yaml
spring:
  application:
    name: learn-with-jiji-backend

  datasource:
    url: jdbc:postgresql://aws-1-ap-south-1.pooler.supabase.com:6543/postgres
    username: postgres.<project-ref>
    password: <DB_PASSWORD>

  jpa:
    hibernate:
      ddl-auto: validate
    open-in-view: false
```

### Database Credentials

For ease of review, database credentials are provided in two text files:

- `supabase_user.txt`
- `supabase_pass.txt`

These values should be copied into the application configuration before running the service.

### Run the Application

```bash
mvn clean install
mvn spring-boot:run
```

The application starts at: http://localhost:8080

## API Endpoints

### Ask Jiji

POST /ask-jiji

Request example:

```json
{
  "query": "Explain AI"
}
```

Response example:

```json
{
  "answer": "Artificial Intelligence (AI) refers to systems that can perform tasks requiring human-like intelligence...",
  "resources": [
    {
      "title": "Introduction to Retrieval-Augmented Generation",
      "type": "ppt",
      "storagePath": "https://...",
      "description": "...",
      "createdAt": "..."
    }
  ]
}
```

## Error Handling

- Input validation using `@Valid`
- Centralized exception handling using `@RestControllerAdvice`
- Proper HTTP status codes (400, 500)
- Clean, structured error responses

## One Improvement with More Time

With more time, I would integrate Supabase Auth (JWT-based) and enforce user-specific Row Level Security policies so each user can access only their own query history.

Additional enhancements could include:

- Relevance-based resource filtering
- Pagination for resources
- Real LLM integration for answer generation

## Summary

- Clean layered Spring Boot architecture
- Supabase used for database, storage, and security
- RLS enforced at the database layer
- Mocked AI logic designed to be easily replaceable
- Minimal, clear, and assignment-focused implementation
- AI responses are mocked using keyword-based logic to simulate real LLM behavior.

## Deliverables

- Backend code (Spring Boot repository)
- Supabase database schema and RLS policies
- README with setup instructions, API documentation, authentication and RLS explanation

