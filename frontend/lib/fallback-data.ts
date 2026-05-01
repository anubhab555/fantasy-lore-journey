import type { LocationDetail, World, WorldMap } from "@/types";

export const fallbackWorlds: World[] = [
  {
    id: 1,
    slug: "witcher",
    name: "The Witcher",
    category: "Books + audiobooks",
    tagline: "Monsters, contracts, destiny, and uneasy kingdoms.",
    accentColor: "#9b4d2f",
    displayOrder: 1,
    progressPercent: 38,
    unlockedSpoilerOrder: 3,
    entries: [
      {
        id: 1,
        title: "The Last Wish",
        subtitle: null,
        mediaType: "AUDIOBOOK",
        status: "COMPLETED",
        ownershipStatus: "OWNED",
        sequenceIndex: 1,
        spoilerOrder: 1,
        currentUnit: null,
        totalUnits: null,
        progressLabel: "Finished",
        optionalEntry: false
      },
      {
        id: 2,
        title: "Blood of Elves",
        subtitle: null,
        mediaType: "AUDIOBOOK",
        status: "IN_PROGRESS",
        ownershipStatus: "OWNED",
        sequenceIndex: 3,
        spoilerOrder: 3,
        currentUnit: null,
        totalUnits: null,
        progressLabel: "Listening now",
        optionalEntry: false
      }
    ]
  },
  {
    id: 2,
    slug: "harry-potter",
    name: "Harry Potter",
    category: "Books",
    tagline: "Wizarding school years, mysteries, and gathering darkness.",
    accentColor: "#b08a32",
    displayOrder: 2,
    progressPercent: 50,
    unlockedSpoilerOrder: 4,
    entries: [
      {
        id: 3,
        title: "Philosopher's Stone",
        subtitle: null,
        mediaType: "BOOK",
        status: "COMPLETED",
        ownershipStatus: "OWNED",
        sequenceIndex: 1,
        spoilerOrder: 1,
        currentUnit: null,
        totalUnits: null,
        progressLabel: "Completed",
        optionalEntry: false
      },
      {
        id: 4,
        title: "Goblet of Fire",
        subtitle: null,
        mediaType: "BOOK",
        status: "IN_PROGRESS",
        ownershipStatus: "OWNED",
        sequenceIndex: 4,
        spoilerOrder: 4,
        currentUnit: null,
        totalUnits: null,
        progressLabel: "Reading now",
        optionalEntry: false
      }
    ]
  },
  {
    id: 3,
    slug: "critical-role",
    name: "Critical Role",
    category: "Episodes + audiobooks",
    tagline: "Exandria campaigns, party legends, and table-born myth.",
    accentColor: "#7c4fd6",
    displayOrder: 3,
    progressPercent: 10,
    unlockedSpoilerOrder: 2,
    entries: [
      {
        id: 5,
        title: "Campaign 1",
        subtitle: "Episodes",
        mediaType: "EPISODE",
        status: "IN_PROGRESS",
        ownershipStatus: "STREAMING",
        sequenceIndex: 2,
        spoilerOrder: 2,
        currentUnit: 10,
        totalUnits: 115,
        progressLabel: "Watched 10 episodes",
        optionalEntry: false
      }
    ]
  },
  {
    id: 4,
    slug: "asoiaf",
    name: "A Song of Ice and Fire",
    category: "Books",
    tagline: "Great houses, old borders, winter rumors, and political fire.",
    accentColor: "#8aa0b8",
    displayOrder: 4,
    progressPercent: 0,
    unlockedSpoilerOrder: 0,
    entries: [
      {
        id: 6,
        title: "A Game of Thrones",
        subtitle: null,
        mediaType: "BOOK",
        status: "NOT_STARTED",
        ownershipStatus: "OWNED",
        sequenceIndex: 1,
        spoilerOrder: 1,
        currentUnit: null,
        totalUnits: null,
        progressLabel: "Bought, not started",
        optionalEntry: false
      }
    ]
  },
  {
    id: 5,
    slug: "cosmere",
    name: "Brandon Sanderson: Cosmere",
    category: "Future plan",
    tagline: "Shards, Investiture, and interlocking worlds waiting on the shelf.",
    accentColor: "#47a6a0",
    displayOrder: 5,
    progressPercent: 0,
    unlockedSpoilerOrder: 0,
    entries: []
  },
  {
    id: 6,
    slug: "malazan",
    name: "Malazan Book of the Fallen",
    category: "Wishlist",
    tagline: "A ten-volume imperial storm of gods, soldiers, and ancient grief.",
    accentColor: "#9c6b44",
    displayOrder: 6,
    progressPercent: 0,
    unlockedSpoilerOrder: 0,
    entries: []
  },
  {
    id: 7,
    slug: "warhammer",
    name: "Warhammer Lore",
    category: "Lore dive",
    tagline: "Grimdark empires, xenos threats, and endless archives.",
    accentColor: "#b64b3a",
    displayOrder: 7,
    progressPercent: 0,
    unlockedSpoilerOrder: 0,
    entries: []
  },
  {
    id: 8,
    slug: "tolkien",
    name: "Tolkien Legendarium",
    category: "Future plan",
    tagline: "Hobbits, rings, old songs, and the road into Middle-earth.",
    accentColor: "#5f8f54",
    displayOrder: 8,
    progressPercent: 0,
    unlockedSpoilerOrder: 0,
    entries: []
  }
];

export const fallbackMap: WorldMap = {
  id: 1,
  slug: "northern-realms",
  worldSlug: "asoiaf",
  worldName: "A Song of Ice and Fire",
  title: "The Northern Realms and the Wall",
  subtitle: "An original parchment atlas inspired by border forts, old roads, and winter legends.",
  artStyle: "Parchment ink, carved border, animated frost sigils",
  unlockedSpoilerOrder: 0,
  locations: [
    {
      id: 1,
      slug: "the-wall",
      name: "The Wall",
      kind: "BORDER",
      xPercent: 50,
      yPercent: 13.5,
      polygonPoints: "14,14 86,14 86,20 14,20",
      spoilerOrder: 1,
      displayOrder: 1,
      preview: {
        id: 1,
        title: "The ancient border",
        summary: "A colossal northern barrier watched by a sworn order. Deeper threats stay hidden until you begin the books.",
        locked: true,
        spoilerOrder: 1,
        factions: [],
        characters: [],
        events: []
      }
    },
    {
      id: 2,
      slug: "castle-black",
      name: "Black Gatehold",
      kind: "CASTLE",
      xPercent: 50,
      yPercent: 21,
      polygonPoints: "46,18 54,18 58,26 42,26",
      spoilerOrder: 1,
      displayOrder: 2,
      preview: {
        id: 2,
        title: "Black Gatehold",
        summary: "The central fortress of the sworn border order. Its full role unlocks after starting the first book.",
        locked: true,
        spoilerOrder: 1,
        factions: [],
        characters: [],
        events: []
      }
    },
    {
      id: 3,
      slug: "winter-hold",
      name: "Winter Hold",
      kind: "CASTLE",
      xPercent: 45,
      yPercent: 54,
      polygonPoints: "35,45 55,48 57,65 39,68 31,56",
      spoilerOrder: 1,
      displayOrder: 3,
      preview: {
        id: 3,
        title: "Winter Hold",
        summary: "A northern seat tied to duty, old roads, and the emotional pull of home.",
        locked: true,
        spoilerOrder: 1,
        factions: [],
        characters: [],
        events: []
      }
    },
    {
      id: 4,
      slug: "haunted-forest",
      name: "The Haunted Forest",
      kind: "WILDLANDS",
      xPercent: 29,
      yPercent: 26,
      polygonPoints: "12,21 38,15 45,36 22,42",
      spoilerOrder: 1,
      displayOrder: 4,
      preview: {
        id: 4,
        title: "The tree line beyond safety",
        summary: "A cold forest beyond the guarded border, full of rumors that should stay vague for now.",
        locked: true,
        spoilerOrder: 1,
        factions: [],
        characters: [],
        events: []
      }
    },
    {
      id: 5,
      slug: "wildling-marches",
      name: "Free Folk Marches",
      kind: "REGION",
      xPercent: 67,
      yPercent: 29,
      polygonPoints: "58,18 86,24 78,43 57,38",
      spoilerOrder: 1,
      displayOrder: 5,
      preview: {
        id: 5,
        title: "The Free Folk marches",
        summary: "Independent peoples live beyond the border. Their politics stay locked until you begin the path.",
        locked: true,
        spoilerOrder: 1,
        factions: [],
        characters: [],
        events: []
      }
    }
  ]
};

export function fallbackLocationDetail(slug: string): LocationDetail {
  const location = fallbackMap.locations.find((item) => item.slug === slug) ?? fallbackMap.locations[0];

  return {
    location,
    loreCards: [
      location.preview,
      {
        ...location.preview,
        id: 100 + location.id,
        title: "Spoiler locked",
        summary: "The archive has deeper lore here, but it is sealed until your tracker reaches A Game of Thrones.",
        locked: true
      }
    ],
    notes: []
  };
}

