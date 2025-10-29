public class Main {
    public static void main(String[] args) {
        Past past = new Past();

        past.visitPage("Anasayfa");
        past.visitPage("Hakkımızda");
        past.visitPage("Ürünler");
        past.visitPage("İletişim");
        past.printToList();
        past.goBack();
        past.cleaningPast("Anasayfa");
        past.printToList();

    }
}