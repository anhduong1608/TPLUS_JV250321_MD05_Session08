package ra.edu.config;

import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletRegistration;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;
import jakarta.servlet.MultipartConfigElement;
import static org.springframework.http.HttpHeaders.LOCATION;


public class WebConfig extends AbstractAnnotationConfigDispatcherServletInitializer {
    private static final int FILE_SIZE_THRESHOLD = 3;
    private static final String TMP_PATH = "/";

    @Override
    protected Class<?>[] getRootConfigClasses() {
        return new Class[0];
    }

    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class[]{WebInitial.class};
    }

    @Override
    protected String[] getServletMappings() {
        return new String[]{"/"};
    }
    @Override
    protected void customizeRegistration(ServletRegistration.Dynamic registration) {
        super.customizeRegistration(registration);
        long MAX_FILE_SIZE = 50 * 1024 * 1024;
        registration.setMultipartConfig(new MultipartConfigElement(TMP_PATH,MAX_FILE_SIZE,MAX_FILE_SIZE*4,0));
    }
}
