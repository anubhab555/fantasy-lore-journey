"use client";

import { LockKeyhole, MapPinned, Shield, Swords, X } from "lucide-react";
import { motion } from "motion/react";
import { useState, useTransition } from "react";
import { getLocationDetail } from "@/lib/api";
import type { LocationDetail, MapLocation, WorldMap } from "@/types";

export function AtlasMap({ pilotMap }: { pilotMap: WorldMap }) {
  const [hovered, setHovered] = useState<MapLocation | null>(pilotMap.locations[0] ?? null);
  const [detail, setDetail] = useState<LocationDetail | null>(null);
  const [pending, startTransition] = useTransition();

  function openLocation(location: MapLocation) {
    setHovered(location);
    startTransition(async () => {
      setDetail(await getLocationDetail(pilotMap.worldSlug, location.slug));
    });
  }

  return (
    <section className="atlas-shell" aria-label={pilotMap.title}>
      <div className="atlas-heading">
        <div>
          <p className="eyebrow">Pilot atlas</p>
          <h2>{pilotMap.title}</h2>
        </div>
        <span className="unlock-meter">
          <LockKeyhole size={16} />
          Spoiler order {pilotMap.unlockedSpoilerOrder}
        </span>
      </div>

      <div className="map-stage">
        <svg className="parchment-map" viewBox="0 0 100 100" role="img" aria-label="Original northern fantasy map">
          <defs>
            <filter id="ink-wobble">
              <feTurbulence baseFrequency="0.012" numOctaves="3" seed="8" />
              <feDisplacementMap in="SourceGraphic" scale="0.35" />
            </filter>
            <radialGradient id="coldWash" cx="50%" cy="16%" r="70%">
              <stop offset="0%" stopColor="#dfe8e8" stopOpacity="0.38" />
              <stop offset="42%" stopColor="#d2b879" stopOpacity="0.28" />
              <stop offset="100%" stopColor="#5c3423" stopOpacity="0.16" />
            </radialGradient>
          </defs>
          <rect width="100" height="100" rx="2.5" fill="#d7bd85" />
          <rect x="3" y="3" width="94" height="94" rx="2" fill="url(#coldWash)" stroke="#2b1c11" strokeWidth="0.5" />
          <path className="map-coast" d="M22 10 C14 22 15 32 20 44 C24 55 18 70 28 86 C41 82 44 70 50 62 C58 52 72 51 80 39 C72 33 74 22 65 15 C52 19 42 8 22 10Z" />
          <path className="map-region" d="M18 21 C30 14 40 19 45 34 C35 36 27 40 21 45 C14 38 13 29 18 21Z" />
          <path className="map-region map-region--south" d="M33 48 C45 43 60 45 72 55 C67 69 53 77 36 75 C29 66 27 57 33 48Z" />
          <path className="map-road" d="M50 21 C49 31 47 39 45 54 C44 63 39 69 35 76" />
          <path className="map-road map-road--branch" d="M45 53 C54 50 60 43 67 30" />
          <path className="map-wall" d="M12 16 L88 16" />
          <path className="map-wall-shadow" d="M12 18 L88 18" />
          <g filter="url(#ink-wobble)">
            <path className="map-mountains" d="M58 20 l4 -7 l4 7 M66 21 l3 -5 l4 6 M74 23 l4 -7 l5 8" />
            <path className="map-trees" d="M17 28 l3 -7 l3 7 M24 31 l3 -8 l3 8 M31 28 l3 -8 l3 8" />
          </g>
          {pilotMap.locations.map((location) =>
            location.polygonPoints ? (
              <polygon
                className="map-hotspot-shape"
                key={location.slug}
                points={location.polygonPoints}
                onMouseEnter={() => setHovered(location)}
                onFocus={() => setHovered(location)}
                onClick={() => openLocation(location)}
              />
            ) : null
          )}
        </svg>

        {pilotMap.locations.map((location) => (
          <button
            aria-label={location.name}
            className={`map-pin ${hovered?.slug === location.slug ? "is-active" : ""}`}
            key={location.slug}
            onClick={() => openLocation(location)}
            onFocus={() => setHovered(location)}
            onMouseEnter={() => setHovered(location)}
            style={{ left: `${location.xPercent}%`, top: `${location.yPercent}%` }}
            type="button"
          >
            <span />
          </button>
        ))}

        {hovered ? (
          <motion.aside
            className="hover-lore"
            initial={{ opacity: 0, y: 10 }}
            animate={{ opacity: 1, y: 0 }}
            key={hovered.slug}
          >
            <div>
              <MapPinned size={17} />
              <strong>{hovered.name}</strong>
            </div>
            <p>{hovered.preview.summary}</p>
            {hovered.preview.locked ? (
              <span>
                <LockKeyhole size={14} />
                Spoiler locked
              </span>
            ) : null}
          </motion.aside>
        ) : null}
      </div>

      <div className="location-strip">
        {pilotMap.locations.map((location) => (
          <button key={location.slug} onClick={() => openLocation(location)} type="button">
            {location.kind === "BORDER" ? <Shield size={16} /> : <Swords size={16} />}
            {location.name}
          </button>
        ))}
      </div>

      {detail ? (
        <motion.aside
          aria-label={detail.location.name}
          className="lore-drawer"
          initial={{ opacity: 0, x: 32 }}
          animate={{ opacity: 1, x: 0 }}
          role="dialog"
        >
          <button className="drawer-close" onClick={() => setDetail(null)} type="button" aria-label="Close lore drawer">
            <X size={18} />
          </button>
          <p className="eyebrow">{detail.location.kind.toLowerCase()}</p>
          <h3>{detail.location.name}</h3>
          {pending ? <p>Consulting archive...</p> : null}
          <div className="drawer-cards">
            {detail.loreCards.map((card) => (
              <article className="drawer-card" key={`${card.title}-${card.spoilerOrder}`}>
                <div className="drawer-card__title">
                  <strong>{card.title}</strong>
                  {card.locked ? (
                    <span>
                      <LockKeyhole size={14} />
                      Spoiler locked
                    </span>
                  ) : null}
                </div>
                <p>{card.summary}</p>
                {card.factions.length ? <MetaList title="Factions" values={card.factions} /> : null}
                {card.characters.length ? <MetaList title="People" values={card.characters} /> : null}
                {card.events.length ? <MetaList title="Events" values={card.events} /> : null}
              </article>
            ))}
          </div>
        </motion.aside>
      ) : null}
    </section>
  );
}

function MetaList({ title, values }: { title: string; values: string[] }) {
  return (
    <div className="meta-list">
      <span>{title}</span>
      <div>
        {values.map((value) => (
          <em key={value}>{value}</em>
        ))}
      </div>
    </div>
  );
}

