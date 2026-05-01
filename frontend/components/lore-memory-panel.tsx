"use client";

import { Loader2, LockKeyhole, Sparkles } from "lucide-react";
import { useState, useTransition } from "react";
import { requestLoreRecap } from "@/lib/api";
import type { LoreRecap, WorldMap } from "@/types";

export function LoreMemoryPanel({ pilotMap }: { pilotMap: WorldMap }) {
  const [prompt, setPrompt] = useState("Remind me what I know about the Night's Watch without spoilers.");
  const [recap, setRecap] = useState<LoreRecap | null>(null);
  const [pending, startTransition] = useTransition();

  function askArchivist() {
    startTransition(async () => {
      setRecap(await requestLoreRecap(pilotMap.worldSlug, prompt));
    });
  }

  return (
    <section className="codex-card memory-panel" aria-label="Lore Memory">
      <div className="section-title">
        <Sparkles size={20} />
        <div>
          <p className="eyebrow">AI Lore Memory</p>
          <h2>Spoiler-safe archivist</h2>
        </div>
      </div>
      <textarea value={prompt} onChange={(event) => setPrompt(event.target.value)} rows={3} />
      <button className="primary-action" onClick={askArchivist} disabled={pending}>
        {pending ? <Loader2 className="spin" size={18} /> : <Sparkles size={18} />}
        Ask the archive
      </button>
      <div className="recap-scroll">
        {recap ? (
          <>
            <strong>{recap.title}</strong>
            <p>{recap.summary}</p>
            <span>
              {recap.sourceCount} unlocked sources, {recap.lockedSourceCount} sealed for later
            </span>
          </>
        ) : (
          <>
            <LockKeyhole size={22} />
            <p>
              GoT is marked bought but not started, so the archivist will use teaser lore and personal notes only.
            </p>
          </>
        )}
      </div>
    </section>
  );
}

