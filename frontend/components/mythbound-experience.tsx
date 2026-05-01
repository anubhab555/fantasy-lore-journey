"use client";

import gsap from "gsap";
import { ScrollTrigger } from "gsap/ScrollTrigger";
import { Archive, Compass, ScrollText, Shield } from "lucide-react";
import { motion } from "motion/react";
import type { ComponentType } from "react";
import { useEffect, useRef } from "react";
import { AmbientRunes } from "@/components/ambient-runes";
import { AtlasMap } from "@/components/atlas-map";
import { LoreMemoryPanel } from "@/components/lore-memory-panel";
import { ProgressTracker } from "@/components/progress-tracker";
import type { World, WorldMap } from "@/types";

export function MythboundExperience({ worlds, pilotMap }: { worlds: World[]; pilotMap: WorldMap }) {
  const rootRef = useRef<HTMLDivElement>(null);
  const activeWorlds = worlds.filter((world) => world.progressPercent > 0).length;
  const ownedCount = worlds.flatMap((world) => world.entries).filter((entry) => entry.ownershipStatus === "OWNED").length;
  const lockedCount = pilotMap.locations.filter((location) => location.preview.locked).length;

  useEffect(() => {
    gsap.registerPlugin(ScrollTrigger);
    const context = gsap.context(() => {
      gsap.utils.toArray<HTMLElement>(".codex-card").forEach((card) => {
        gsap.fromTo(
          card,
          { y: 22, opacity: 0.84 },
          {
            y: 0,
            opacity: 1,
            duration: 0.65,
            ease: "power2.out",
            scrollTrigger: {
              trigger: card,
              start: "top 88%"
            }
          }
        );
      });
    }, rootRef);

    return () => context.revert();
  }, []);

  return (
    <main className="mythbound-root" ref={rootRef}>
      <AmbientRunes />
      <section className="command-surface">
        <motion.header
          className="archive-header"
          initial={{ opacity: 0, y: -18 }}
          animate={{ opacity: 1, y: 0 }}
          transition={{ duration: 0.7 }}
        >
          <div>
            <p className="eyebrow">Personal fantasy codex</p>
            <h1>Mythbound Atlas</h1>
            <p>
              Track the journey, unlock the map, and return to any lore path without walking into spoilers.
            </p>
          </div>
          <div className="header-sigil" aria-hidden="true">
            <Compass size={44} />
          </div>
        </motion.header>

        <section className="stat-row" aria-label="Archive state">
          <Stat icon={Archive} label="Worlds charted" value={worlds.length.toString()} />
          <Stat icon={ScrollText} label="Owned entries" value={ownedCount.toString()} />
          <Stat icon={Shield} label="Active paths" value={activeWorlds.toString()} />
          <Stat icon={Compass} label="Sealed sites" value={lockedCount.toString()} />
        </section>

        <section className="atlas-layout">
          <AtlasMap pilotMap={pilotMap} />
          <LoreMemoryPanel pilotMap={pilotMap} />
        </section>

        <ProgressTracker worlds={worlds} />
      </section>
    </main>
  );
}

function Stat({
  icon: Icon,
  label,
  value
}: {
  icon: ComponentType<{ size?: number }>;
  label: string;
  value: string;
}) {
  return (
    <article className="codex-card stat-card">
      <Icon size={20} />
      <div>
        <strong>{value}</strong>
        <span>{label}</span>
      </div>
    </article>
  );
}
