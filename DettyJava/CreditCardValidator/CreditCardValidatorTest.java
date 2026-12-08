import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class CreditCardValidatorTest{

@Test
public void testSplitFunction(){
	long number = 4388576018410707L;
	int [] actual = CreditCardValidator.split(number);
	int[] expected = {4,3,8,8,5,7,6,0,1,8,4,1,0,7,0,7};
	
	assertArrayEquals(expected,actual);
	
}

@Test
public void testifUserEnterACardNumberThatisValid(){
  long number = 4388576018410707L;
	boolean actual = CreditCardValidator.isValid(number);
	
	
	assertTrue(actual);
	
}

@Test
public void testifitsaCardNumber(){
  long number = 4388576018410707L;
	String actual = CreditCardValidator.isCreditNumber(number);
	String expected = "valid";
	
	
	assertEquals(expected,actual);
	
}
}
