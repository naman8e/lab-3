package diet;

public class RawMaterial implements NutritionalElement{

    private final String name;
    private final  double calories;
    private final double proteins;
    private final double fat;
    private final double carbs;

    public RawMaterial(String name, double calories, double proteins, double carbs, double fat){
        this.name = name;
        this.calories = calories;
        this.proteins=proteins;
        this.fat=fat;
        this.carbs=carbs;
    }
    
    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getCalories() {
        return calories;
    }

    @Override
    public double getProteins() {
        return proteins;
    }

    @Override
    public double getCarbs() {
       return carbs;
    }

    @Override
    public double getFat() {
        // TODO Auto-generated method stub
       return fat;
    }

    @Override
    public boolean per100g() {
        return true;
    }

} 
