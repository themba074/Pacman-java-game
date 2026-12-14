import java.util.prefs.Preferences;

interface PacManAppearanceStore {
    PacManAppearance load();

    void save(PacManAppearance appearance);
}

final class PreferencesPacManAppearanceStore implements PacManAppearanceStore {
    private static final String APPEARANCE_KEY = "pacManAppearance";
    private final Preferences preferences;

    PreferencesPacManAppearanceStore() {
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
    public PacManAppearance load() {
        if (preferences == null) {
            return PacManAppearance.CLASSIC_YELLOW;
        }
        try {
            String savedAppearance = preferences.get(
                    APPEARANCE_KEY, PacManAppearance.CLASSIC_YELLOW.name());
            return PacManAppearance.valueOf(savedAppearance);
        }
        catch (IllegalArgumentException | IllegalStateException | SecurityException exception) {
            return PacManAppearance.CLASSIC_YELLOW;
        }
    }

    @Override
    public void save(PacManAppearance appearance) {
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
