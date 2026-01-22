package diet;

import java.util.LinkedList;
import java.util.List;

/**
 * Represents a complete menu.
 * 
 * It can be made up of both packaged products and servings of given recipes.
 *
 */
public class Menu implements NutritionalElement {
	private double calories;
	private double carbs;
	private double proteins;
	private double fats;

	private Food food;
	private String name;
	private List<NutritionalElement> portions = new LinkedList<>();

	public Menu(String name, Food food){
		this.name = name;
		this.food = food;
	}

	private class Portion implements NutritionalElement{
		NutritionalElement recipe;
		double quantity;
		public Portion(NutritionalElement recipe, double quantity){
			this.recipe=recipe;
			this.quantity=quantity;
		}
		@Override
		public String getName() {
			return name;
		}

		@Override
		public double getCalories() {
			return recipe.getCalories()*quantity/100;
		}

		@Override
		public double getProteins() {
			return recipe.getProteins()*quantity/100;
		}

		@Override
		public double getCarbs() {
			return recipe.getCarbs()*quantity/100;
			}

		@Override
		public double getFat() {
			return recipe.getFat()*quantity/100;
		}

		@Override
		public boolean per100g() {
			return false;
		}
 
	}

	private void updateValues(NutritionalElement p){
		this.calories+=p.getCalories();
		this.proteins+=p.getProteins();
		this.fats += p.getFat();
		this.carbs += p.getCarbs(); 
	}

	/**
	 * Adds a given serving size of a recipe.
	 * The recipe is a name of a recipe defined in the {@code food}
	 * argument of the constructor.
	 * 
	 * @param recipe the name of the recipe to be used as ingredient
	 * @param quantity the amount in grams of the recipe to be used
	 * @return the same Menu to allow method chaining
	 */
    public Menu addRecipe(String recipe, double quantity) {
		NutritionalElement newRecipe = food.getRecipe(recipe);
		NutritionalElement portion = new Portion(newRecipe, quantity);
		portions.add(portion);
		updateValues(portion);

		return this;  
	}

	/**
	 * Adds a unit of a packaged product.
	 * The product is a name of a product defined in the {@code food}
	 * argument of the constructor.
	 * 
	 * @param product the name of the product to be used as ingredient
	 * @return the same Menu to allow method chaining
	 */
    public Menu addProduct(String product) {
		NutritionalElement newProduct = food.getProduct(product);
		updateValues(newProduct);
		return this;
	}

	@Override
	public String getName() {
		return name;
	}
 
	/**
	 * Total KCal in the menu
	 */
	@Override
	public double getCalories() {
		return calories;
	}

	/**
	 * Total proteins in the menu
	 */
	@Override
	public double getProteins() {
		return proteins;
	}

	/**
	 * Total carbs in the menu
	 */
	@Override
	public double getCarbs() {
		return carbs;
	}

	/**
	 * Total fats in the menu
	 */
	@Override
	public double getFat() {
		return fats;
	}

	/**
	 * Indicates whether the nutritional values returned by the other methods
	 * refer to a conventional 100g quantity of nutritional element,
	 * or to a unit of element.
	 * 
	 * For the {@link Menu} class it must always return {@code false}:
	 * nutritional values are provided for the whole menu.
	 * 
	 * @return boolean indicator
	 */
	@Override
	public boolean per100g() {
		return false;
	}
}