public class RiceGameDemo {
    public static void main(String[] args) {
        RicePlant r1 = new RicePlant(1, "Gee", GrowthStage.SEED);
        r1.grow();
        r1.displayInfo();

        RicePlant r2 = new RicePlant(2, "Dee", GrowthStage.SPROUT);
        r2.grow();
        r2.displayInfo();

        RicePlant r3 = new RicePlant(3, "Fee", GrowthStage.VEGETATIVE);
        r3.grow();
        r3.displayInfo();

        System.out.println("Total Rice Plants: " + RicePlant.getTotalPlants());
    }
}
