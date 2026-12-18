import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class b1Test {
    public b1 b1;
    @BeforeEach
    public void setB1(){
        b1 = new b1();
    }

    @Test
    public void Test_01(){
        assertEquals(5,b1.tinhtong(new int[]{1,2,2}));
    }
    @Test
    public void Test_02(){
        assertEquals(1,b1.tinhtong(new int[]{1}));
    }
    @Test
    public void Test_03(){
        assertEquals(1000,b1.tinhtong(new int[]{1000}));
    }
    @Test
    public void Test_04(){
        assertEquals(999,b1.tinhtong(new int[]{999}));
    }

    @Test
    public void Test_05(){
        assertThrows(IllegalArgumentException.class ,()->b1.tinhtong(new int[]{-1}));
    }
    @Test
    public void Test_06(){
        assertThrows(IllegalArgumentException.class ,()->b1.tinhtong(new int[]{1001}));
    }

}