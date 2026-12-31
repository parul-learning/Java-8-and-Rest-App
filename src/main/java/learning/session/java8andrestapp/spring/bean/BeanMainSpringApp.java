package learning.session.java8andrestapp.spring.bean;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BeanMainSpringApp implements CommandLineRunner
{
    @Autowired
    private BeanTester  beanTester;

    @Autowired
    NonBeanCalculator nonBeanCalculator;

    @Autowired
    LifeCycleBean lifeCycleBean;

    static void main(String[] args) {
        SpringApplication.run(BeanMainSpringApp.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
       beanTester.testCalculator();
       System.out.println("The Squared Root =" + nonBeanCalculator.sqrt(35));
       lifeCycleBean.someMethod();
    }
}
