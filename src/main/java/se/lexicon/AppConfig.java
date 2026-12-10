
package se.lexicon;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.PropertySource;

@Configuration
@ComponentScan("se.lexicon")
@PropertySource("classpath:application.properties")
public class AppConfig {
}
