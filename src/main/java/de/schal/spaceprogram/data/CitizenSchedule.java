package de.schal.spaceprogram.data;

import java.util.UUID;

/**
 * Lightweight, deterministic daily routine rules for simulated citizens.
 * This class only chooses a logical activity; it never performs pathfinding
 * or scans the world, so it is safe to run for citizens outside loaded chunks.
 */
public final class CitizenSchedule {
    private CitizenSchedule() {}

    public static String activity(String profession, long worldTime) {
        return activity(profession, worldTime, 50, 50, 50, 50);
    }

    public static String activity(
            String profession,
            long worldTime,
            int sociability,
            int curiosity,
            int ambition,
            int helpfulness
    ) {
        long time = Math.floorMod(worldTime, 24_000L);

        // A small number of essential services operate through the night.
        boolean nightShift = profession.equals("pilot")
                || profession.equals("medic")
                || profession.equals("security")
                || profession.equals("atc")
                || profession.equals("rescue_worker");

        if (time >= 13_000L || time < 1_000L) {
            return nightShift ? dutyActivity(profession) : "resting";
        }
        if (time >= 9_000L && time < 11_000L) {
            return "taking_break";
        }
        if (time >= 11_000L && time < 13_000L) {
            if (nightShift) return "changing_shift";
            return sociability >= 55 ? "socializing" : "spending_quiet_time";
        }
        if (time >= 1_000L && time < 9_000L) {
            if (profession.equals("explorer") && curiosity >= 65) return "surveying";
            if (ambition >= 80 && !nightShift) return "working_overtime";
            return dutyActivity(profession);
        }
        return sociability >= 40 ? "socializing" : "relaxing_alone";
    }

    private static String dutyActivity(String profession) {
        return switch (profession) {
            case "cargo", "quartermaster", "trader" -> "handling_cargo";
            case "mechanic", "engineer", "systems_operator", "refueler" -> "maintaining_equipment";
            case "medic", "rescue_worker", "search_operator" -> "providing_assistance";
            case "security", "tactical", "turret_operator" -> "on_security_duty";
            case "explorer" -> "surveying";
            case "atc", "communications" -> "coordinating_traffic";
            case "commander", "first_officer", "navigator" -> "coordinating_crew";
            case "passenger_attendant", "station_operator", "dock_worker" -> "serving_station";
            case "pilot" -> "operating_flight_schedule";
            default -> "working";
        };
    }

    /** Stable, deterministic personality values in the range 0-100. */
    public static String personality(UUID citizenId) {
        String[] traits = {
                "friendly", "curious", "quiet", "ambitious",
                "cheerful", "serious", "helpful", "adventurous"
        };
        int index = Math.floorMod(citizenId.hashCode(), traits.length);
        return traits[index];
    }

    public static int sociability(UUID id) { return trait(id, 0x13579BDF); }
    public static int curiosity(UUID id) { return trait(id, 0x2468ACE0); }
    public static int ambition(UUID id) { return trait(id, 0x5A5A5A5A); }
    public static int helpfulness(UUID id) { return trait(id, 0x31415926); }

    private static int trait(UUID id, int salt) {
        long mixed = id.getMostSignificantBits()
                ^ Long.rotateLeft(id.getLeastSignificantBits(), 17)
                ^ salt;
        mixed ^= mixed >>> 33;
        mixed *= 0xff51afd7ed558ccdL;
        mixed ^= mixed >>> 33;
        return (int) Math.floorMod(mixed, 101L);
    }
}
