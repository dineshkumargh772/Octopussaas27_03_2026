package OctoRouteAssignmentFlowTc;

import java.beans.Transient;
import java.time.LocalDate;

import org.testng.annotations.Test;

public class practice {

	@Test
	public void xyz(){
	     LocalDate today = LocalDate.now();
	        int day = today.getDayOfMonth();

	        System.out.println(day);
	}
}
