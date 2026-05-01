export type EntryStatus =
  | "WISHLIST"
  | "OWNED"
  | "NOT_STARTED"
  | "IN_PROGRESS"
  | "PAUSED"
  | "COMPLETED";

export type MediaType =
  | "BOOK"
  | "AUDIOBOOK"
  | "EPISODE"
  | "TV_SERIES"
  | "MOVIE"
  | "COMIC"
  | "LORE_GUIDE"
  | "GAME";

export type OwnershipStatus =
  | "OWNED"
  | "WISHLIST"
  | "BORROWED"
  | "STREAMING"
  | "NOT_OWNED";

export type LocationKind =
  | "BORDER"
  | "CASTLE"
  | "CITY"
  | "REGION"
  | "WILDLANDS"
  | "ROUTE"
  | "LANDMARK";

export interface JourneyEntry {
  id: number;
  title: string;
  subtitle: string | null;
  mediaType: MediaType;
  status: EntryStatus;
  ownershipStatus: OwnershipStatus;
  sequenceIndex: number;
  spoilerOrder: number;
  currentUnit: number | null;
  totalUnits: number | null;
  progressLabel: string | null;
  optionalEntry: boolean;
}

export interface World {
  id: number;
  slug: string;
  name: string;
  category: string;
  tagline: string;
  accentColor: string;
  displayOrder: number;
  progressPercent: number;
  unlockedSpoilerOrder: number;
  entries: JourneyEntry[];
}

export interface LoreCard {
  id: number | null;
  title: string;
  summary: string;
  locked: boolean;
  spoilerOrder: number;
  factions: string[];
  characters: string[];
  events: string[];
}

export interface MapLocation {
  id: number;
  slug: string;
  name: string;
  kind: LocationKind;
  xPercent: number;
  yPercent: number;
  polygonPoints: string | null;
  spoilerOrder: number;
  displayOrder: number;
  preview: LoreCard;
}

export interface WorldMap {
  id: number;
  slug: string;
  worldSlug: string;
  worldName: string;
  title: string;
  subtitle: string;
  artStyle: string;
  unlockedSpoilerOrder: number;
  locations: MapLocation[];
}

export interface Note {
  id: number;
  title: string;
  body: string;
  spoilerOrder: number;
  createdAt: string;
}

export interface LocationDetail {
  location: MapLocation;
  loreCards: LoreCard[];
  notes: Note[];
}

export interface LoreRecap {
  worldSlug: string;
  title: string;
  summary: string;
  sourceCount: number;
  lockedSourceCount: number;
}

