package kitchen.model;

public final class Menu {
    private Menu() {
    }

    public static int price(String item) throws ItemUnavailableException {
        if (item == null) {
            throw new ItemUnavailableException("null");
        }
        switch (item) {
            case "Pizza":
                return 300;
            case "Pasta":
                return 250;
            case "Soup":
                return 150;
            default:
                throw new ItemUnavailableException(item);
        }
    }
}
