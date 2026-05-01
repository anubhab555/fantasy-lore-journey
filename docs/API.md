# Mythbound Atlas API

## Journeys

- `GET /api/journeys` returns all worlds with progress summaries and ordered entries.
- `GET /api/journeys/{worldSlug}` returns one world.
- `PATCH /api/entries/{entryId}/progress` updates status, unit progress, and progress label.

## Maps

- `GET /api/maps/{worldSlug}` returns the world map, locations, and spoiler-safe lore previews.
- `GET /api/maps/{worldSlug}/locations/{locationSlug}` returns detail for one location.

## Notes

- `POST /api/notes` creates a note linked to a world, entry, and optionally a map location.

## Lore Memory

- `POST /api/lore-memory/recap`

Request:

```json
{
  "worldSlug": "asoiaf",
  "prompt": "Remind me what I know about the Night's Watch"
}
```

Response:

```json
{
  "worldSlug": "asoiaf",
  "title": "Spoiler-safe recap",
  "summary": "...",
  "sourceCount": 3,
  "lockedSourceCount": 4
}
```

