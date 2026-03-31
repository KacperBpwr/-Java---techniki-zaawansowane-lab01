package pl.edu.pwr.ZTJLab02;


import javafx.application.Platform;

import pl.edu.pwr.ZTJLab02.utils.PluginManager;

public class StatusListenerApp implements StatusListener {

    private final MainViewController controller;
    private final String className;
    private final PluginManager pluginManager;

    public StatusListenerApp(MainViewController controller,
                             String className,
                             PluginManager pluginManager) {
        this.controller = controller;
        this.className = className;
        this.pluginManager = pluginManager;
    }

    @Override
    public void statusChanged(Status s) {
        Platform.runLater(() -> {
            controller.statusLabel.setText(
                    "Task " + s.getTaskId() + " progress: " + s.getProgress() + "%"
            );

            if (s.getProgress() == 100) {
                String result = pluginManager.getResult(className);
                controller.resultField.setText(result);
            }
        });
    }
}