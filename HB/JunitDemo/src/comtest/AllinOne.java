package comtest;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;
 
@Suite
@SelectClasses({
    AddSub.class,
    MulDiv.class
})

public class AllinOne{
	
}

