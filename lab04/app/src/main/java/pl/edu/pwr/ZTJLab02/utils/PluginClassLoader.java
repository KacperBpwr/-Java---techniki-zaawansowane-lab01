package pl.edu.pwr.ZTJLab02.utils;

import java.io.IOException;

import java.nio.file.Files;
import java.nio.file.Path;

public class PluginClassLoader extends ClassLoader{
    private final Path baseDir;

    public PluginClassLoader(Path baseDir) {
        super(PluginClassLoader.class.getClassLoader()); // parent
        this.baseDir = baseDir;
    }

    @Override
    protected Class<?> findClass(String name) throws ClassNotFoundException {
        try {
            String path = name.replace('.', '/') + ".class";
            Path classFile = baseDir.resolve(path);

            byte[] bytes = Files.readAllBytes(classFile);

            return defineClass(name, bytes, 0, bytes.length);
        } catch (IOException e) {
            throw new ClassNotFoundException(name, e);
        }
    }
}



//    private static URL url;
//    private static URLClassLoader loader;
//    private static Class<?> clazz;
//    private static Object instance;
//
//
//    public static void loadClass(Path path) throws IOException, ClassNotFoundException,
//            NoSuchMethodException, InvocationTargetException,
//            InstantiationException, IllegalAccessException {

////      Class name
//        String className;
//        try (InputStream is = Files.newInputStream(path)) {
//            ClassReader reader = new ClassReader(is);
//            className = reader.getClassName();
//        }
//        className = className.replaceAll("/", ".");
////
//
////        Url formatting
//        // full path with file .class at the end
//        Path dir = path;
//        // path ends on classes/.class
//        dir = Path.of(dir.toString().replace(className.replace(".", "\\"), ""));
//        // path ends on classes/
//        dir = Path.of(dir.toString().replace(".class", ""));
//        url = dir.toUri().toURL();
//
////
//
//        loader = new URLClassLoader(new URL[]{url});
//        clazz = loader.loadClass(className);
//
//        if (!Processor.class.isAssignableFrom(clazz)) {
//            throw new RuntimeException("Wybrany plik nie jest pluginem");
//        }
//
//        instance = clazz.getDeclaredConstructor().newInstance();
//
//        System.out.println("log: successful loading");
//    }
//
//    public static void unloadClass() {
//        url = null;
//        loader = null;
//        clazz = null;
//        instance = null;
//        System.out.println("log: successful unloading");
//    }
//
//    public static boolean submitTask(String task, StatusListener statusListener) throws NoSuchMethodException,
//            InvocationTargetException,
//            IllegalAccessException {
//
//        Method method = clazz.getDeclaredMethod("submitTask", String.class, StatusListener.class);
//        System.out.println("log: successful task submitting");
//
//        return (boolean) method.invoke(instance, "test1", statusListener);
//    }
//
//    public static String getInfo() throws NoSuchMethodException,
//            InvocationTargetException,
//            IllegalAccessException {
//
//        Method method = clazz.getDeclaredMethod("getInfo");
//        System.out.println("log: successful getInfo");
//        return (String) method.invoke(instance);
//    }
//
//    public static String getResult() throws NoSuchMethodException,
//            InvocationTargetException,
//            IllegalAccessException {
//
//        Method method = clazz.getDeclaredMethod("getResult");
//        System.out.println("log: successful getResult");
//
//        return (String) method.invoke(instance);
//    }
//
//}
