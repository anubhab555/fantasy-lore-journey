# Mythbound Atlas HLD

## Overview

Mythbound Atlas is a personal fantasy lore operating system. The user tracks reading/listening/watching progress, explores original interactive world maps, and receives spoiler-safe recaps from their own notes and unlocked lore cards.

## Major Components

- **Next.js frontend:** Animated atlas, tracker dashboard, lore drawers, and recap panel.
- **Spring Boot backend:** Source of truth for worlds, entries, maps, spoiler rules, notes, and memory responses.
- **PostgreSQL + pgvector:** Relational records plus vector-ready memory storage for future semantic retrieval.
- **Spring AI integration path:** Chat and embedding features can be enabled once model credentials are configured.

## Data Flow

1. Frontend loads worlds and current journey progress from `/api/journeys`.
2. User opens a world map; frontend requests `/api/maps/{worldSlug}`.
3. Backend computes the world's unlocked spoiler order from progress markers.
4. Map locations return teaser lore when locked and richer detail when unlocked.
5. User updates progress or creates notes.
6. Lore memory recap uses only unlocked lore cards and personal notes.

## First Atlas

The first map is an original northern realm inspired by epic fantasy tropes: a Wall-like border, a black fortress, northern keeps, haunted forests, and wildlands. It demonstrates location hover, lore drawers, spoiler gating, and progress-aware memory.

