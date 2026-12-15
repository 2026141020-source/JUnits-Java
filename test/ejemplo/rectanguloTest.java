package ejemplo;



import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class rectanguloTest {

    @Test
    void test() {

        rectangulo r = new rectangulo(3, 4);

        assertEquals(12, r.area());
        assertEquals(14, r.perimetro());
    }
}
