package pl.edu.pwr.ZTJLab05.services;

import ex.api.AnalysisService;
import pl.edu.pwr.ZTJLab05.exceptions.NoProviderFoundException;

import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.List;
import java.util.ServiceLoader;

public class ProviderServiceLoader {
    static List<AnalysisService> services = new ArrayList<>();

    public static List<AnalysisService> load(URLClassLoader classLoader) throws NoProviderFoundException {
        ServiceLoader<AnalysisService> loader = ServiceLoader.load(AnalysisService.class, classLoader);

        for (AnalysisService service : loader) {
            services.add(service);
        }

        if (services.isEmpty()) {
            throw new NoProviderFoundException("No implementation found");
        }
        return services;
    }
}
