import { fallbackLocationDetail, fallbackMap, fallbackWorlds } from "@/lib/fallback-data";
import type { LocationDetail, LoreRecap, World, WorldMap } from "@/types";

const API_BASE_URL = process.env.NEXT_PUBLIC_API_BASE_URL ?? "http://localhost:8080";

async function readJson<T>(path: string, fallback: T, init?: RequestInit): Promise<T> {
  try {
    const response = await fetch(`${API_BASE_URL}${path}`, {
      ...init,
      cache: init?.method === "POST" ? "no-store" : "force-cache",
      headers: {
        "Content-Type": "application/json",
        ...(init?.headers ?? {})
      }
    });

    if (!response.ok) {
      return fallback;
    }

    return (await response.json()) as T;
  } catch {
    return fallback;
  }
}

export function getJourneys(): Promise<World[]> {
  return readJson<World[]>("/api/journeys", fallbackWorlds);
}

export function getWorldMap(worldSlug: string): Promise<WorldMap> {
  return readJson<WorldMap>(`/api/maps/${worldSlug}`, fallbackMap);
}

export function getLocationDetail(worldSlug: string, locationSlug: string): Promise<LocationDetail> {
  return readJson<LocationDetail>(
    `/api/maps/${worldSlug}/locations/${locationSlug}`,
    fallbackLocationDetail(locationSlug)
  );
}

export async function requestLoreRecap(worldSlug: string, prompt: string): Promise<LoreRecap> {
  return readJson<LoreRecap>(
    "/api/lore-memory/recap",
    {
      worldSlug,
      title: "Spoiler-safe recap",
      summary:
        "You have not started this path yet, so Mythbound Atlas is keeping the deeper archive sealed. Use the map teasers to orient yourself without spoiling future reveals.",
      sourceCount: 0,
      lockedSourceCount: 5
    },
    {
      method: "POST",
      body: JSON.stringify({ worldSlug, prompt })
    }
  );
}
