import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class JUnitCycleTest {
    @BeforeEach
    public void prepareEachTest(){
        System.out.println("각 테스트 전 준비 실행");
    }

    @AfterEach // 각 테스트 케이스를 실행한 후에 실행
    public void cleanEachTest(){
        System.out.println("각 테스트 후 처리 진행");
    }
    @Test
    public void test1(){
        System.out.println("test1");
    }
    @Test
    public void test2(){
        System.out.println("test2");
    }
    @Test
    public void test3(){
        System.out.println("test3");
    }
}
