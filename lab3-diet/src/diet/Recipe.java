package diet;

import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.function.Function;
import java.util.function.ToDoubleFunction;

/**
 * Represents a recipe of the diet.
 * 
 * A recipe consists of a a set of ingredients that are given amounts of raw materials.
 * The overall nutritional values of a recipe can be computed
 * on the basis of the ingredients' values and are expressed per 100g
 * 
 *
 */
public class Recipe implements NutritionalElement {
	private final String name;
	private final Food food;
	private final List<Ingredient> ingredients = new LinkedList<>();

	public Recipe(String name, Food food){
		this.name=name;
		this.food=food;
	}
	private static class Ingredient {
		final NutritionalElement material;
		final double qty;
		Ingredient(NutritionalElement e, double q){
			this.material=e;
			this.qty= q;
		}
	}
	/**
	 * Adds the given quantity of an ingredient to the recipe.
	 * The ingredient is a raw material.
	 * 
	 * @param material the name of the raw material to be used as ingredient
	 * @param quantity the amount in grams of the raw material to be used
	 * @return the same Recipe object, it allows method chaining.
	 */
	public Recipe addIngredient(String material, double quantity) {
		NutritionalElement rawMaterial = food.getRawMaterial(material);
		Ingredient ingredient = new Ingredient(rawMaterial, quantity);
		ingredients.add(ingredient);

		return this;
	}

	@Override
	public String getName() {
		return name;
	}


	private double computeValues(ToDoubleFunction<NutritionalElement> getter){
		double valueSum = ingredients.stream()
						.mapToDouble(i->(getter.applyAsDouble(i.material)*i.qty))
						.sum();	
		double quantitiesSum = ingredients.stream()
							.mapToDouble(i->i.qty)
							.sum();
		return valueSum / quantitiesSum;

	}	

	
	@Override
	public double getCalories() {
		return computeValues(ne->ne.getCalories());
	}
	

	@Override
	public double getProteins() {
		return computeValues(ne->ne.getProteins());
	}

	@Override
	public double getCarbs() {
		return computeValues(NutritionalElement::getCarbs);
	}

	@Override
	public double getFat() {
		return computeValues(NutritionalElement::getFat);
	}

	/**
	 * Indicates whether the nutritional values returned by the other methods
	 * refer to a conventional 100g quantity of nutritional element,
	 * or to a unit of element.
	 * 
	 * For the {@link Recipe} class it must always return {@code true}:
	 * a recipe expresses nutritional values per 100g
	 * 
	 * @return boolean indicator
	 */
	@Override
	public boolean per100g() {
		return true;
	}
	
}
