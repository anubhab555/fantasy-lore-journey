# Mythbound Atlas LLD

## Backend Modules

- `domain`: JPA entities and enums.
- `repository`: Spring Data JPA access.
- `service`: spoiler policy, atlas queries, progress updates, and lore memory.
- `web`: REST controllers and DTO records.
- `config`: seed data for the portfolio demo.

## Spoiler Policy

`SpoilerPolicy` returns unlocked content when `loreCard.spoilerOrder <= unlockedOrder`. Otherwise the API returns the teaser summary, sets `locked=true`, and omits deep lore lists.

For a world that has not started, unlocked order is `0`.

## Map Interaction

`map_location` records store percent-based coordinates and SVG polygon points. The frontend renders original map art and overlays accessible buttons at those coordinates. Hover shows compact lore. Click opens the drawer.

## AI Memory

`LoreMemoryService` currently assembles deterministic spoiler-safe recaps from unlocked lore and notes. The service boundary is intentionally shaped so the deterministic recap can be replaced by Spring AI `ChatClient` plus `VectorStore` retrieval without changing frontend contracts.

