public class Main {
    public static void main(String[] args) throws CloneNotSupportedException {
        CharacterFactory characterFactory = new CharacterFactory();
        Character character1 = characterFactory.createCharacterWithNewName("John");
        character1.showCharacterInfo();
        Character character2 = characterFactory.createCharacterWithNewHealth(150);
        character2.showCharacterInfo();
        Character character3 = characterFactory.createCharacterWithNewAttackPower(20);
        character3.showCharacterInfo();
        Character character4 = characterFactory.createCharacterWithNewLevel(3);
        character4.showCharacterInfo();
    }
}