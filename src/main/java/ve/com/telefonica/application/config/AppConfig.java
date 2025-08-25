package ve.com.telefonica.application.config;


import io.smallrye.config.ConfigMapping;
import io.smallrye.config.WithName;

@ConfigMapping(prefix = "ve.com.telefonica")
public interface AppConfig {
    String version();

    String title();

    @WithName("description")
    String desc();
}
 