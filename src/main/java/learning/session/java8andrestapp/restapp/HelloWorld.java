package learning.session.java8andrestapp.restapp;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/learning/api")
public class HelloWorld
{
    @GetMapping("/hello")
    public ResponseEntity<String> helloWorld(@Value("${parul.learning.api.version}") String version)
    {
        return ResponseEntity.ok("Hello World "+version);
    }
}
