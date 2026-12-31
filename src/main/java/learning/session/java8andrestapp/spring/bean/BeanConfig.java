package learning.session.java8andrestapp.spring.bean;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig
{
    @Bean
    public NonBeanCalculator nonBeanCalculator()
    {
        return new NonBeanCalculator();
    }
}
