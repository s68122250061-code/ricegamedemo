public class RicePlant {
    public int id;
    public String riceVariety;
    public  GrowthStage stage;

    public static int totalPlants = 0;

    public RicePlant(int id, String riceVariety, GrowthStage stage) {
        this.id = id;
        this.riceVariety = riceVariety;
        this.stage = stage;
        totalPlants++;
    }

    public static int getTotalPlants() {
        return totalPlants;
    }

    public void displayInfo() {
        System.out.println("Rice Plant ID: " + this.id);
        System.out.println("Rice Variety: " + this.riceVariety);
        System.out.println("Growth Stage: " + this.stage);
        System.out.println("---------------------------");
    }

    public GrowthStage getStage() {
        return stage;
    }

    public void grow() {
        switch (stage) {
            case SEED:
                stage = GrowthStage.SPROUT;
                break;
            case SPROUT:
                stage = GrowthStage.VEGETATIVE;
                break;
            case VEGETATIVE:
                stage = GrowthStage.HEADING;
                break;
            case HEADING:
                stage = GrowthStage.HARVEST;
                break;
            case HARVEST:
                System.out.println("The plant is already at the HARVEST stage.");
                break;
        }
    }
}
