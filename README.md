# Mythbound Atlas

An animated fantasy lore atlas and progress tracker for long-form reading, listening, and watching journeys.

The first milestone focuses on an original ASOIAF-inspired northern map: hover or click The Wall, Castle Black, Winterfell-style holds, and nearby wildlands to see spoiler-safe lore cards based on current progress.

## What It Does

- Tracks fantasy journeys across books, audiobooks, episodes, films, series, wishlists, and owned media.
- Renders interactive parchment maps with region hotspots, animated pins, and lore drawers.
- Keeps lore memory spoiler-safe by only revealing map and recap details unlocked by progress.
- Seeds current journeys for The Witcher, Harry Potter, Critical Role, Cosmere, Malazan, Game of Thrones / ASOIAF, Warhammer, and Tolkien.
- Provides a Spring Boot API designed for PostgreSQL + pgvector and future Spring AI retrieval.

## Stack

- Frontend: Next.js App Router, TypeScript, Tailwind CSS, Motion, GSAP, React Three Fiber, Lucide.
- Backend: Java 21, Spring Boot, Gradle, JPA, Flyway, Actuator, OpenAPI, Spring AI-ready dependencies.
- Data: PostgreSQL with pgvector via Docker Compose.

## Structure

```text
.
|-- backend/             # Spring Boot API
|-- frontend/            # Next.js UI
|-- infra/               # Docker Compose and local infra
`-- docs/                # System design notes
```

## Local Development

```powershell
cd D:\SystemDesign\fantasy-lore-journey
docker compose -f infra/docker-compose.yml up -d

cd backend
gradle bootRun

cd ..\frontend
npm install
npm run dev
```

The frontend defaults to `http://localhost:3000` and the backend to `http://localhost:8080`.

## Spoiler Rule

Every map location and lore card carries a `spoilerOrder`. The API compares that value against the journey's current unlocked progress. Locked cards return teaser text only; unlocked cards can return deeper summaries, factions, characters, notes, and events.

