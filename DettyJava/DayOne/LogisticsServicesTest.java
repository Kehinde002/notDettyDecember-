import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

public class LogisticsServicesTest{

@ Test

public void testforRiderPaymentWhenSuccessfulDeliveryIs_80(){
int successful = 80;

int actual = LogisticsServices.riderPayment(successful);
int expected = 42000;

Assertions.assertEquals(expected,actual);

}
}
