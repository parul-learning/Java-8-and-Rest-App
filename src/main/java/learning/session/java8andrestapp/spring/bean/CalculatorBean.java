package learning.session.java8andrestapp.spring.bean;

import org.springframework.stereotype.Component;

@Component
public class CalculatorBean
{
    public int add(int a, int b)
    {
        return a+b;
    }
}
