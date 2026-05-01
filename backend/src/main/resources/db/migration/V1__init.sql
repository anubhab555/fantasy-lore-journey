CREATE EXTENSION IF NOT EXISTS vector;
CREATE EXTENSION IF NOT EXISTS hstore;
CREATE EXTENSION IF NOT EXISTS "uuid-ossp";

CREATE TABLE worlds (
    id BIGSERIAL PRIMARY KEY,
    slug VARCHAR(80) NOT NULL UNIQUE,
    name VARCHAR(160) NOT NULL,
    category VARCHAR(80) NOT NULL,
    tagline VARCHAR(255) NOT NULL,
    accent_color VARCHAR(24) NOT NULL,
    display_order INTEGER NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE journey_entries (
    id BIGSERIAL PRIMARY KEY,
    world_id BIGINT NOT NULL REFERENCES worlds(id) ON DELETE CASCADE,
    title VARCHAR(220) NOT NULL,
    subtitle VARCHAR(220),
    media_type VARCHAR(40) NOT NULL,
    status VARCHAR(40) NOT NULL,
    ownership_status VARCHAR(40) NOT NULL,
    sequence_index INTEGER NOT NULL,
    spoiler_order INTEGER NOT NULL,
    current_unit INTEGER,
    total_units INTEGER,
    progress_label VARCHAR(180),
    optional_entry BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE world_maps (
    id BIGSERIAL PRIMARY KEY,
    world_id BIGINT NOT NULL UNIQUE REFERENCES worlds(id) ON DELETE CASCADE,
    slug VARCHAR(80) NOT NULL UNIQUE,
    title VARCHAR(180) NOT NULL,
    subtitle VARCHAR(255) NOT NULL,
    art_style VARCHAR(255) NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE map_locations (
    id BIGSERIAL PRIMARY KEY,
    map_id BIGINT NOT NULL REFERENCES world_maps(id) ON DELETE CASCADE,
    slug VARCHAR(80) NOT NULL,
    name VARCHAR(160) NOT NULL,
    location_kind VARCHAR(40) NOT NULL,
    x_percent NUMERIC(5,2) NOT NULL,
    y_percent NUMERIC(5,2) NOT NULL,
    polygon_points TEXT,
    spoiler_order INTEGER NOT NULL,
    display_order INTEGER NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    CONSTRAINT uk_map_location_slug UNIQUE(map_id, slug)
);

CREATE TABLE lore_cards (
    id BIGSERIAL PRIMARY KEY,
    location_id BIGINT NOT NULL REFERENCES map_locations(id) ON DELETE CASCADE,
    title VARCHAR(180) NOT NULL,
    teaser_summary TEXT NOT NULL,
    unlocked_summary TEXT NOT NULL,
    factions TEXT,
    characters TEXT,
    events TEXT,
    spoiler_order INTEGER NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE notes (
    id BIGSERIAL PRIMARY KEY,
    world_id BIGINT NOT NULL REFERENCES worlds(id) ON DELETE CASCADE,
    entry_id BIGINT REFERENCES journey_entries(id) ON DELETE SET NULL,
    location_id BIGINT REFERENCES map_locations(id) ON DELETE SET NULL,
    title VARCHAR(180) NOT NULL,
    body TEXT NOT NULL,
    spoiler_order INTEGER NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    updated_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE progress_logs (
    id BIGSERIAL PRIMARY KEY,
    entry_id BIGINT NOT NULL REFERENCES journey_entries(id) ON DELETE CASCADE,
    from_status VARCHAR(40),
    to_status VARCHAR(40) NOT NULL,
    progress_label VARCHAR(180),
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE memory_cards (
    id BIGSERIAL PRIMARY KEY,
    world_id BIGINT NOT NULL REFERENCES worlds(id) ON DELETE CASCADE,
    entry_id BIGINT REFERENCES journey_entries(id) ON DELETE SET NULL,
    location_id BIGINT REFERENCES map_locations(id) ON DELETE SET NULL,
    title VARCHAR(180) NOT NULL,
    body TEXT NOT NULL,
    spoiler_order INTEGER NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS vector_store (
    id UUID DEFAULT uuid_generate_v4() PRIMARY KEY,
    content TEXT,
    metadata JSON,
    embedding VECTOR(1536)
);

CREATE INDEX IF NOT EXISTS idx_journey_entries_world ON journey_entries(world_id);
CREATE INDEX IF NOT EXISTS idx_map_locations_map ON map_locations(map_id);
CREATE INDEX IF NOT EXISTS idx_lore_cards_location ON lore_cards(location_id);
CREATE INDEX IF NOT EXISTS idx_notes_world ON notes(world_id);
CREATE INDEX IF NOT EXISTS idx_memory_cards_world ON memory_cards(world_id);

