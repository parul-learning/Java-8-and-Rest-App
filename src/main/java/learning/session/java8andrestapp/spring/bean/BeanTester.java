package learning.session.java8andrestapp.spring.bean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class BeanTester
{

    @Autowired
    CalculatorBean calculatorBean;

    public void testCalculator()
    {
        int result = calculatorBean.add(1,2);
        System.out.println("The result from autowired bean is="+result);
    }
}
