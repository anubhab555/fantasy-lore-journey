"use client";

import { BookOpen, Clapperboard, Headphones, Library, MapPinned, ScrollText } from "lucide-react";
import { motion } from "motion/react";
import type { ComponentType } from "react";
import { StatusBadge } from "@/components/status-badge";
import type { JourneyEntry, MediaType, World } from "@/types";

const mediaIcons: Record<MediaType, ComponentType<{ size?: number }>> = {
  BOOK: BookOpen,
  AUDIOBOOK: Headphones,
  EPISODE: Clapperboard,
  TV_SERIES: Clapperboard,
  MOVIE: Clapperboard,
  COMIC: ScrollText,
  LORE_GUIDE: Library,
  GAME: MapPinned
};

export function ProgressTracker({ worlds }: { worlds: World[] }) {
  return (
    <section className="tracker-grid" aria-label="Journey tracker">
      {worlds.map((world, index) => (
        <motion.article
          className="codex-card tracker-card"
          key={world.slug}
          initial={{ opacity: 0, y: 18 }}
          animate={{ opacity: 1, y: 0 }}
          transition={{ delay: index * 0.04 }}
          style={{ "--accent": world.accentColor } as React.CSSProperties}
        >
          <div className="tracker-card__top">
            <div>
              <p className="eyebrow">{world.category}</p>
              <h3>{world.name}</h3>
            </div>
            <div className="progress-orb" aria-label={`${world.progressPercent}% complete`}>
              {world.progressPercent}
            </div>
          </div>
          <p className="tracker-tagline">{world.tagline}</p>
          <div className="progress-rail">
            <span style={{ width: `${world.progressPercent}%` }} />
          </div>
          <div className="entry-list">
            {(world.entries.length ? world.entries : emptyEntries(world.name)).slice(0, 4).map((entry) => (
              <EntryRow entry={entry} key={entry.id} />
            ))}
          </div>
        </motion.article>
      ))}
    </section>
  );
}

function EntryRow({ entry }: { entry: JourneyEntry }) {
  const Icon = mediaIcons[entry.mediaType];

  return (
    <div className="entry-row">
      <Icon size={17} />
      <div>
        <strong>{entry.title}</strong>
        <span>{entry.progressLabel ?? entry.subtitle ?? entry.mediaType.replace("_", " ").toLowerCase()}</span>
      </div>
      <StatusBadge status={entry.status} />
    </div>
  );
}

function emptyEntries(worldName: string): JourneyEntry[] {
  return [
    {
      id: Number.MAX_SAFE_INTEGER - worldName.length,
      title: "Path not charted yet",
      subtitle: "Seed coming next",
      mediaType: "LORE_GUIDE",
      status: "WISHLIST",
      ownershipStatus: "WISHLIST",
      sequenceIndex: 1,
      spoilerOrder: 0,
      currentUnit: null,
      totalUnits: null,
      progressLabel: "Future map",
      optionalEntry: false
    }
  ];
}
