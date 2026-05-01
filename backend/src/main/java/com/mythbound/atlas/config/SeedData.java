package com.mythbound.atlas.config;

import com.mythbound.atlas.domain.EntryStatus;
import com.mythbound.atlas.domain.JourneyEntry;
import com.mythbound.atlas.domain.LocationKind;
import com.mythbound.atlas.domain.LoreCard;
import com.mythbound.atlas.domain.MapLocation;
import com.mythbound.atlas.domain.MediaType;
import com.mythbound.atlas.domain.MemoryCard;
import com.mythbound.atlas.domain.Note;
import com.mythbound.atlas.domain.OwnershipStatus;
import com.mythbound.atlas.domain.World;
import com.mythbound.atlas.domain.WorldMap;
import com.mythbound.atlas.repository.JourneyEntryRepository;
import com.mythbound.atlas.repository.LoreCardRepository;
import com.mythbound.atlas.repository.MapLocationRepository;
import com.mythbound.atlas.repository.MemoryCardRepository;
import com.mythbound.atlas.repository.NoteRepository;
import com.mythbound.atlas.repository.WorldMapRepository;
import com.mythbound.atlas.repository.WorldRepository;
import java.util.List;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SeedData {

    @Bean
    CommandLineRunner seed(WorldRepository worlds, JourneyEntryRepository entries, WorldMapRepository maps,
            MapLocationRepository locations, LoreCardRepository loreCards, NoteRepository notes,
            MemoryCardRepository memoryCards) {
        return args -> {
            if (worlds.count() > 0) {
                return;
            }

            World witcher = worlds.save(new World("witcher", "The Witcher", "Books + audiobooks",
                    "Monsters, contracts, destiny, and uneasy kingdoms.", "#9b4d2f", 1));
            World harryPotter = worlds.save(new World("harry-potter", "Harry Potter", "Books",
                    "Wizarding school years, mysteries, and gathering darkness.", "#b08a32", 2));
            World criticalRole = worlds.save(new World("critical-role", "Critical Role", "Episodes + audiobooks",
                    "Exandria campaigns, party legends, and table-born myth.", "#7c4fd6", 3));
            World asoiaf = worlds.save(new World("asoiaf", "A Song of Ice and Fire", "Books",
                    "Great houses, old borders, winter rumors, and political fire.", "#8aa0b8", 4));
            World cosmere = worlds.save(new World("cosmere", "Brandon Sanderson: Cosmere", "Future plan",
                    "Shards, Investiture, and interlocking worlds waiting on the shelf.", "#47a6a0", 5));
            World malazan = worlds.save(new World("malazan", "Malazan Book of the Fallen", "Wishlist",
                    "A ten-volume imperial storm of gods, soldiers, and ancient grief.", "#9c6b44", 6));
            World warhammer = worlds.save(new World("warhammer", "Warhammer Lore", "Lore dive",
                    "Grimdark empires, xenos threats, and endless archives.", "#b64b3a", 7));
            World tolkien = worlds.save(new World("tolkien", "Tolkien Legendarium", "Future plan",
                    "Hobbits, rings, old songs, and the road into Middle-earth.", "#5f8f54", 8));

            seedWitcher(entries, witcher);
            seedHarryPotter(entries, harryPotter);
            seedCriticalRole(entries, criticalRole);
            seedAsoiaf(entries, asoiaf);
            seedCosmere(entries, cosmere);
            seedMalazan(entries, malazan);
            seedWarhammer(entries, warhammer);
            seedTolkien(entries, tolkien);
            seedAsoiafMap(maps, locations, loreCards, notes, memoryCards, asoiaf);
        };
    }

    private void seedWitcher(JourneyEntryRepository entries, World world) {
        entries.saveAll(List.of(
                entry(world, "The Last Wish", null, MediaType.AUDIOBOOK, EntryStatus.COMPLETED,
                        OwnershipStatus.OWNED, 1, 1, null, null, "Finished", false),
                entry(world, "Sword of Destiny", "Optional in your current order", MediaType.AUDIOBOOK,
                        EntryStatus.NOT_STARTED, OwnershipStatus.NOT_OWNED, 2, 2, null, null, "Optional", true),
                entry(world, "Blood of Elves", null, MediaType.AUDIOBOOK, EntryStatus.IN_PROGRESS,
                        OwnershipStatus.OWNED, 3, 3, null, null, "Listening now", false),
                entry(world, "Time of Contempt", null, MediaType.AUDIOBOOK, EntryStatus.NOT_STARTED,
                        OwnershipStatus.NOT_OWNED, 4, 4, null, null, null, false)));
    }

    private void seedHarryPotter(JourneyEntryRepository entries, World world) {
        entries.saveAll(List.of(
                entry(world, "Harry Potter and the Philosopher's Stone", null, MediaType.BOOK, EntryStatus.COMPLETED,
                        OwnershipStatus.OWNED, 1, 1, null, null, "Completed", false),
                entry(world, "Harry Potter and the Chamber of Secrets", null, MediaType.BOOK, EntryStatus.COMPLETED,
                        OwnershipStatus.OWNED, 2, 2, null, null, "Completed", false),
                entry(world, "Harry Potter and the Prisoner of Azkaban", null, MediaType.BOOK, EntryStatus.COMPLETED,
                        OwnershipStatus.OWNED, 3, 3, null, null, "Completed", false),
                entry(world, "Harry Potter and the Goblet of Fire", null, MediaType.BOOK, EntryStatus.IN_PROGRESS,
                        OwnershipStatus.OWNED, 4, 4, null, null, "Reading now", false),
                entry(world, "Harry Potter and the Order of the Phoenix", null, MediaType.BOOK,
                        EntryStatus.NOT_STARTED, OwnershipStatus.OWNED, 5, 5, null, null, null, false),
                entry(world, "Harry Potter and the Half-Blood Prince", null, MediaType.BOOK,
                        EntryStatus.NOT_STARTED, OwnershipStatus.OWNED, 6, 6, null, null, null, false),
                entry(world, "Harry Potter and the Deathly Hallows", null, MediaType.BOOK,
                        EntryStatus.NOT_STARTED, OwnershipStatus.OWNED, 7, 7, null, null, null, false)));
    }

    private void seedCriticalRole(JourneyEntryRepository entries, World world) {
        entries.saveAll(List.of(
                entry(world, "Vox Machina Origins", "Audiobook", MediaType.AUDIOBOOK, EntryStatus.NOT_STARTED,
                        OwnershipStatus.OWNED, 1, 1, null, null, "Bought", false),
                entry(world, "Campaign 1", "Episodes", MediaType.EPISODE, EntryStatus.IN_PROGRESS,
                        OwnershipStatus.STREAMING, 2, 2, 10, 115, "Watched 10 episodes", false),
                entry(world, "Vox Machina: Kith & Kin", "Comic / novel path", MediaType.COMIC,
                        EntryStatus.NOT_STARTED, OwnershipStatus.OWNED, 3, 3, null, null, "Bought", true),
                entry(world, "Campaign 2", "Episodes", MediaType.EPISODE, EntryStatus.NOT_STARTED,
                        OwnershipStatus.STREAMING, 4, 4, null, null, null, false),
                entry(world, "Campaign 3", "Episodes", MediaType.EPISODE, EntryStatus.NOT_STARTED,
                        OwnershipStatus.STREAMING, 5, 5, null, null, null, false)));
    }

    private void seedAsoiaf(JourneyEntryRepository entries, World world) {
        entries.saveAll(List.of(
                entry(world, "A Game of Thrones", null, MediaType.BOOK, EntryStatus.NOT_STARTED,
                        OwnershipStatus.OWNED, 1, 1, null, null, "Bought, not started", false),
                entry(world, "A Clash of Kings", null, MediaType.BOOK, EntryStatus.NOT_STARTED,
                        OwnershipStatus.OWNED, 2, 2, null, null, "Bought", false),
                entry(world, "A Storm of Swords", null, MediaType.BOOK, EntryStatus.NOT_STARTED,
                        OwnershipStatus.OWNED, 3, 3, null, null, "Bought", false),
                entry(world, "A Feast for Crows", null, MediaType.BOOK, EntryStatus.NOT_STARTED,
                        OwnershipStatus.OWNED, 4, 4, null, null, "Bought", false),
                entry(world, "A Dance with Dragons", null, MediaType.BOOK, EntryStatus.NOT_STARTED,
                        OwnershipStatus.OWNED, 5, 5, null, null, "Bought", false)));
    }

    private void seedCosmere(JourneyEntryRepository entries, World world) {
        entries.saveAll(List.of(
                entry(world, "Mistborn Era 1", "Suggested launch path", MediaType.BOOK, EntryStatus.WISHLIST,
                        OwnershipStatus.WISHLIST, 1, 1, null, null, "Future plan", false),
                entry(world, "The Stormlight Archive", "Epic path", MediaType.BOOK, EntryStatus.WISHLIST,
                        OwnershipStatus.WISHLIST, 2, 2, null, null, "Future plan", false),
                entry(world, "Arcanum Unbounded", "Cross-world lore", MediaType.LORE_GUIDE, EntryStatus.WISHLIST,
                        OwnershipStatus.WISHLIST, 3, 3, null, null, "Future plan", true)));
    }

    private void seedMalazan(JourneyEntryRepository entries, World world) {
        List<String> titles = List.of("Gardens of the Moon", "Deadhouse Gates", "Memories of Ice", "House of Chains",
                "Midnight Tides", "The Bonehunters", "Reaper's Gale", "Toll the Hounds", "Dust of Dreams",
                "The Crippled God");
        for (int i = 0; i < titles.size(); i++) {
            entries.save(entry(world, titles.get(i), null, MediaType.BOOK, EntryStatus.WISHLIST,
                    OwnershipStatus.WISHLIST, i + 1, i + 1, null, null, "Wishlist", false));
        }
    }

    private void seedWarhammer(JourneyEntryRepository entries, World world) {
        entries.saveAll(List.of(
                entry(world, "Warhammer 40,000 Primer", "Factions and timeline", MediaType.LORE_GUIDE,
                        EntryStatus.WISHLIST, OwnershipStatus.WISHLIST, 1, 1, null, null, "Want to get into lore",
                        false),
                entry(world, "Horus Heresy opening arc", "Future deep dive", MediaType.BOOK, EntryStatus.WISHLIST,
                        OwnershipStatus.WISHLIST, 2, 2, null, null, "Future plan", false)));
    }

    private void seedTolkien(JourneyEntryRepository entries, World world) {
        entries.saveAll(List.of(
                entry(world, "The Hobbit", null, MediaType.BOOK, EntryStatus.WISHLIST, OwnershipStatus.WISHLIST,
                        1, 1, null, null, "Want to read", false),
                entry(world, "The Fellowship of the Ring", null, MediaType.BOOK, EntryStatus.WISHLIST,
                        OwnershipStatus.WISHLIST, 2, 2, null, null, "Want to read", false),
                entry(world, "The Two Towers", null, MediaType.BOOK, EntryStatus.WISHLIST,
                        OwnershipStatus.WISHLIST, 3, 3, null, null, "Want to read", false),
                entry(world, "The Return of the King", null, MediaType.BOOK, EntryStatus.WISHLIST,
                        OwnershipStatus.WISHLIST, 4, 4, null, null, "Want to read", false)));
    }

    private void seedAsoiafMap(WorldMapRepository maps, MapLocationRepository locations, LoreCardRepository loreCards,
            NoteRepository notes, MemoryCardRepository memoryCards, World world) {
        WorldMap north = maps.save(new WorldMap(world, "northern-realms",
                "The Northern Realms and the Wall",
                "An original parchment atlas inspired by border forts, old roads, and winter legends.",
                "Parchment ink, carved border, animated frost sigils"));

        MapLocation wall = locations.save(new MapLocation(north, "the-wall", "The Wall", LocationKind.BORDER,
                50.0, 13.5, "14,14 86,14 86,20 14,20", 1, 1));
        MapLocation castleBlack = locations.save(new MapLocation(north, "castle-black", "Black Gatehold",
                LocationKind.CASTLE, 50.0, 21.0, "46,18 54,18 58,26 42,26", 1, 2));
        MapLocation winterHold = locations.save(new MapLocation(north, "winter-hold", "Winter Hold",
                LocationKind.CASTLE, 45.0, 54.0, "35,45 55,48 57,65 39,68 31,56", 1, 3));
        MapLocation hauntedForest = locations.save(new MapLocation(north, "haunted-forest", "The Haunted Forest",
                LocationKind.WILDLANDS, 29.0, 26.0, "12,21 38,15 45,36 22,42", 1, 4));
        MapLocation wildlingMarches = locations.save(new MapLocation(north, "wildling-marches", "Free Folk Marches",
                LocationKind.REGION, 67.0, 29.0, "58,18 86,24 78,43 57,38", 1, 5));

        loreCards.saveAll(List.of(
                new LoreCard(wall, "The ancient border",
                        "A colossal northern barrier watched by a sworn order. Deeper threats stay hidden until you begin the books.",
                        "The Wall is guarded by the Night's Watch, an order sworn to hold the realm's northern border against wildlands, raiders, and older terrors named in different ways by different peoples.",
                        "Night's Watch|Northern houses", "Sworn brothers|Rangers|Builders|Stewards",
                        "Oaths at the Wall|Ranging beyond the border", 1),
                new LoreCard(castleBlack, "Black Gatehold",
                        "The central fortress of the sworn border order. Its full role unlocks after starting the first book.",
                        "Black Gatehold is the atlas' original stand-in for a main Wall fortress: a hard, underfunded outpost where old duty meets political exile and real danger.",
                        "Night's Watch", "Lord Commander|Rangers|Recruits", "Training yard|Ranging orders", 1),
                new LoreCard(winterHold, "Winter Hold",
                        "A northern seat tied to duty, old roads, and the emotional pull of home.",
                        "Winter Hold represents the great northern castle archetype: ancestral rule, old faith, family obligation, and the pressure of events moving south and north at once.",
                        "Northern houses", "Wardens|Household guards|Children of the keep",
                        "Raven messages|Mustering calls", 1),
                new LoreCard(hauntedForest, "The tree line beyond safety",
                        "A cold forest beyond the guarded border, full of rumors that should stay vague for now.",
                        "The haunted forest is the threshold where maps become warnings. It connects ranger patrols, free folk movement, and supernatural dread without revealing later arcs.",
                        "Free folk|Night's Watch", "Rangers|Scouts|Old storytellers", "Rangings|Lost patrols", 1),
                new LoreCard(wildlingMarches, "The Free Folk marches",
                        "Independent peoples live beyond the border. Their politics stay locked until you begin the path.",
                        "The Free Folk marches frame the people beyond the Wall as more than a faceless threat: scattered clans, survival cultures, and a different relationship to kingship and borders.",
                        "Free folk clans", "Raiders|Spearwives|Clan leaders", "Border raids|Seasonal movement", 1)));

        notes.save(new Note(world, null, wall, "Personal reminder",
                "Keep GoT map cards teaser-only until A Game of Thrones is actually started.", 0));
        memoryCards.save(new MemoryCard(world, null, wall, "Map intent",
                "This pilot atlas should teach the Wall and Night's Watch through location-first exploration, not encyclopedia dumping.",
                0));
    }

    private JourneyEntry entry(World world, String title, String subtitle, MediaType mediaType, EntryStatus status,
            OwnershipStatus ownershipStatus, int sequenceIndex, int spoilerOrder, Integer currentUnit,
            Integer totalUnits, String progressLabel, boolean optionalEntry) {
        return new JourneyEntry(world, title, subtitle, mediaType, status, ownershipStatus, sequenceIndex, spoilerOrder,
                currentUnit, totalUnits, progressLabel, optionalEntry);
    }
}

