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
}
