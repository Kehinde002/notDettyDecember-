import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class PizzaTest{

@Test

public void testforNumberOfPeople_45_withPizzaType(){
int people = 80;
String pizzaTypeOrder = "Odogwu";

double actual = Pizza.pizzaOrder(people,pizzaTypeOrder);
double expected = 36402;

Assertions.assertEquals(expected,actual);

}
}
