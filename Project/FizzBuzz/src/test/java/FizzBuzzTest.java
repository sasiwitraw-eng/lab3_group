import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class FizzBuzzTest {

    @Test
    public void testNumber3ShouldBeFizz() {
        assertEquals("Fizz", FizzBuzz.convert(3));
    }

    @Test
    public void testNumber9ShouldBeFizz() {
        assertEquals("Fizz", FizzBuzz.convert(9));
    }

    @Test
    public void testNumber99ShouldBeFizz() {
        assertEquals("Fizz", FizzBuzz.convert(99));
    }

    @Test
    public void testNumber1ShouldBe1() {
        assertEquals("1", FizzBuzz.convert(1));
    }

    @Test
    public void testNumber2ShouldBe2() {
        assertEquals("2", FizzBuzz.convert(2));
    }
    @Test
    public void testNumber5ShouldBeBuzz() {
        assertEquals("Buzz", FizzBuzz.convert(5));
    }

    @Test
    public void testNumber100ShouldBeBuzz() {
        assertEquals("Buzz", FizzBuzz.convert(100));
    }

    @Test
    public void testNumber15ShouldBeFizzBuzz() {
        assertEquals("FizzBuzz", FizzBuzz.convert(15));
    }

    @Test
    public void testNumber30ShouldBeFizzBuzz() {
        assertEquals("FizzBuzz", FizzBuzz.convert(30));
    }
}
