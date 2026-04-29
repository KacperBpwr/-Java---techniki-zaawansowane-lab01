package pl.edu.pwr.ZTJLab05.services;

import ex.api.AnalysisService;
import pl.edu.pwr.ZTJLab05.exceptions.NoProviderFoundException;

import java.util.ArrayList;
import java.util.List;
import java.util.ServiceLoader;

public class ProviderServiceLoader {

    public static List<AnalysisService> load(ModuleLayer moduleLayer) throws NoProviderFoundException {
        ServiceLoader<AnalysisService> loader = ServiceLoader.load(moduleLayer, AnalysisService.class);
        List<AnalysisService> services = new ArrayList<>();

        for (AnalysisService service : loader) {
            services.add(service);
        }

        if (services.isEmpty()) {
            throw new NoProviderFoundException("No implementation found");
        }
        return services;
    }
}
