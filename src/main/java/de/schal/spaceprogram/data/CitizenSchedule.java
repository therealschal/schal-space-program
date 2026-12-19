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
            return nightShift ? "changing_shift" : dutyActivity(profession);
        }
        if (time >= 1_000L && time < 9_000L) {
            return dutyActivity(profession);
        }
        return "socializing";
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

    /** Stable personality assignment: the same citizen keeps the same trait after reload. */
    public static String personality(UUID citizenId) {
        String[] traits = {
                "friendly", "curious", "quiet", "ambitious",
                "cheerful", "serious", "helpful", "adventurous"
        };
        int index = Math.floorMod(citizenId.hashCode(), traits.length);
        return traits[index];
    }
}
