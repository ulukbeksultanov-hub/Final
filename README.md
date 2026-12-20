# JTEKT Stings Aichi Team Manager

A Spring Boot web application for managing a professional volleyball team:
players, venues, matches and trainings. The project has a public Customer UI
and a password-protected Admin Panel.

## Domain description

The domain is the men's volleyball club **JTEKT Stings Aichi** (SV.LEAGUE, Japan).

| Entity | Description | Relationships |
|---|---|---|
| `VolleyballTeam` | The team (name, city, coach, number of players, status) | 1 team : N players |
| `Player` | A player (name, shirt number, position) | N players : 1 team |
| `Venue` | A hall, type `TRAINING` or `MATCH` | 1 venue : N matches, 1 venue : N trainings |
| `MatchGame` | A match (date, opponent, venue) | N matches : 1 venue |
| `Training` | A training session (date, venue) | N trainings : M players |

The many-to-many relation between players and trainings is stored in the
`player_training` table.

Business rules (in `@Service` classes):
- a player must have a name, a shirt number from 1 to 99 and a team;
- matches can only be held in a `MATCH` venue, trainings only in a `TRAINING` venue;
- the number of players of a team is recalculated automatically when a player
  is added, changed or deleted;
- invalid data and missing records are reported with `ResponseStatusException`.

## Technologies

- Java 21+, Spring Boot 4.2.0, Maven
- Spring Web MVC, Thymeleaf
- Spring JDBC (`JdbcTemplate`), H2 in-memory database
- Spring Security (form login for the Admin Panel)

## Architecture

```
com.example.demo
├── config       SecurityConfig
├── controller   REST controller, web (Thymeleaf) controllers, CustomerController
├── service      business logic (constructor injection, JdbcTemplate)
└── team         domain classes
```

Layers: controller -> service -> database. Dependencies are injected through
constructors (IoC / DI).

## How to run

Requirements: JDK 21 or newer, Maven.

```bash
mvn spring-boot:run
```

The application starts at http://localhost:8080

The database is created from `src/main/resources/schema.sql` and filled with
sample data from `src/main/resources/data.sql` on every start.
H2 is an in-memory database, so data added through the site is lost after a restart.

## Admin access

| Login  | Password |
|--------|----------|
| `Lord` | `1256`   |

## Pages and endpoints

### Customer UI (public)

| URL | Description |
|---|---|
| `GET /` | Team info, roster, matches, training schedule (read only) |

### Admin Panel (login required)

| URL | Description |
|---|---|
| `GET /ui/teams` | Team list |
| `GET /ui/players` | Player list |
| `GET /ui/players/new`, `POST /ui/players/save` | Add a player |
| `GET /ui/players/edit/{id}`, `POST /ui/players/update/{id}` | Edit a player |
| `GET /ui/players/delete/{id}` | Delete a player |
| `GET /ui/venues` (+ `/new`, `/save`, `/edit/{id}`, `/update/{id}`, `/delete/{id}`) | Venues CRUD |
| `GET /ui/matches` (+ `/new`, `/save`, `/edit/{id}`, `/update/{id}`, `/delete/{id}`) | Matches CRUD |
| `GET /ui/trainings` (+ `/new`, `/save`, `/edit/{id}`, `/update/{id}`, `/delete/{id}`) | Trainings CRUD (players are chosen with checkboxes) |

### REST API for teams (login required, HTTP Basic)

| Method | URL | Description |
|---|---|---|
| GET | `/api/teams` | All teams |
| GET | `/api/teams/{id}` | Team by id |
| POST | `/api/teams` | Create a team |
| PUT | `/api/teams/{id}` | Update a team |
| DELETE | `/api/teams/{id}` | Delete a team |
| GET | `/api/teams/search?name=...` | Search by name |
| GET | `/api/teams/search/coach?coach=...` | Search by coach |

## Database

Tables: `volleyball_team`, `player`, `venue`, `training`, `player_training`, `match_game`
(see `schema.sql`).

## Repository

(https://github.com/ulukbeksultanov-hub/Final)

## Author

Ulukbek Sultanov, Ala-Too International University
