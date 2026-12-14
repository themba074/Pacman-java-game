import java.util.prefs.Preferences;

interface GhostAppearanceStore {
    GhostAppearance load();

    void save(GhostAppearance appearance);
}

final class PreferencesGhostAppearanceStore implements GhostAppearanceStore {
    private static final String APPEARANCE_KEY = "ghostAppearance";
    private final Preferences preferences;

    PreferencesGhostAppearanceStore() {
        Preferences availablePreferences;
        try {
            availablePreferences = Preferences.userNodeForPackage(PacMan.class);
        }
        catch (SecurityException exception) {
            availablePreferences = null;
        }
        preferences = availablePreferences;
    }

    @Override
    public GhostAppearance load() {
        if (preferences == null) {
            return GhostAppearance.CLASSIC;
        }
        try {
            String savedAppearance = preferences.get(
                    APPEARANCE_KEY, GhostAppearance.CLASSIC.name());
            return GhostAppearance.valueOf(savedAppearance);
        }
        catch (IllegalArgumentException | IllegalStateException | SecurityException exception) {
            return GhostAppearance.CLASSIC;
        }
    }

    @Override
    public void save(GhostAppearance appearance) {
        if (preferences == null) {
            return;
        }
        try {
            preferences.put(APPEARANCE_KEY, appearance.name());
        }
        catch (IllegalStateException | SecurityException exception) {
            // Appearance persistence is optional; gameplay should continue.
        }
    }
}
