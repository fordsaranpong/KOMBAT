package GameState;


public enum GameMode {
    DUEL("Duel"),        // คน vs คน
    SOLITAIRE("Solitaire"), // คน vs บอท
    AUTO("Auto");        // บอท vs บอท

    private final String modeName;

    GameMode(String modeName) {
        this.modeName = modeName;
    }

    public String getModeName() {
        return modeName;
    }

    // กำหนดค่าเริ่มต้นของโหมดเกม
    public void configureMode(GameState gameState) {
        switch (this) {
            case DUEL:
                gameState.player1.isHuman = true;
                gameState.player2.isHuman = true;
                break;
            case SOLITAIRE:
                gameState.player1.isHuman = true;
                gameState.player2.isHuman = false;
                break;
            case AUTO:
                gameState.player1.isHuman = false;
                gameState.player2.isHuman = false;
                break;
        }
    }
}