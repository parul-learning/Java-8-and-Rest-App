package learning.session.java8andrestapp.spring.bean;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class LifeCycleBean
{
    public LifeCycleBean()
    {
      System.out.println("LifeCycleBean Constructor....I born");
    }

    @PostConstruct
    public void init()
    {
      System.out.println("LifeCycleBean init....I am ready");
    }

    public void someMethod()
    {
       System.out.println("LifeCycleBean someMethod....I am doing something");
    }

    @PreDestroy
    public void destroy()
    {
      System.out.println("LifeCycleBean destroy....I am going");
    }
}
