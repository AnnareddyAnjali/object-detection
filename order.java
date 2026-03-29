interface Food {
    String getType();
}
class Pizza implements Food {
    public String getType() {
        return "Someone ordered Fast Food!";
    }
}
class Cake implements Food {
    public String getType() {
        return "Someone ordered a Dessert!";
    }
}
class FoodFactory {
    public Food getFood(String order) {
        if (order.equalsIgnoreCase("pizza")) {
            return new Pizza();
        } else if (order.equalsIgnoreCase("cake")) {
            return new Cake();
        }
        return null;
    }
}
public class  order{
    public static void main(String args[]) {
        FoodFactory foodFactory = new FoodFactory();
        // Sample Input
        Food food1 = foodFactory.getFood("cake");
        System.out.println("The factory returned " + food1.getClass().getSimpleName());
        System.out.println(food1.getType());
        // Sample Input
        Food food2 = foodFactory.getFood("pizza");
        System.out.println("The factory returned " + food2.getClass().getSimpleName());
        System.out.println(food2.getType());
    }
}