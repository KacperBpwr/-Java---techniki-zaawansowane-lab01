module provider.two {
    requires serviceloader.example;

    provides ex.api.AnalysisService with pl.edu.pwr.ZTJLab05.ProviderSec;
}
