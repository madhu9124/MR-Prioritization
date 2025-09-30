import org.junit.Test;
import static org.junit.Assert.assertEquals;
public class iniTest {
	@Test
	   public void initial_test1() {
	     int a[] = {1,2,1,2,1};
	     int b[] = {4,2,3,2,5};
	     Testfile tf = new Testfile();
	     int initial_output = tf.dot_product(a,b);
		 assertEquals(7,initial_output);
	   }
	@Test
	   public void initial_test2() {
	     int a[] = {1,2,1,2,1};
	     Testfile tf = new Testfile();
	     int initial_output =  tf.add_values(a);
		 assertEquals(7,initial_output);
	   }
}
