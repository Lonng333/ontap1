import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class b1Test {
public b1 b1;
@BeforeEach
    public void setUP(){
        b1 = new b1();
    }

    @Test
    public void Testhople_1(){
        assertEquals(6,b1.tinthtong(new int[]{1,2,3}));
    }
    @Test
    public void Testhople_2(){
        assertEquals(1,b1.tinthtong(new int[]{1}));
    }
    @Test
    public void Testhople_3(){
        assertEquals(999,b1.tinthtong(new int[]{999}));
    }
    @Test
    public void Test0hople_1(){
        assertThrows(IllegalArgumentException.class,()->b1.tinthtong(new int[]{0}));
    }
    @Test
    public void Test0hople_2(){
        assertThrows(IllegalArgumentException.class,()->b1.tinthtong(new int[]{}));
    }
}