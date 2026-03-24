package or.edu.escuelaing.daniel.Server;

import or.edu.escuelaing.daniel.annotations.Controller;
import or.edu.escuelaing.daniel.annotations.GetMapping;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Resolver {
    Map<String, Method> paths;
    Object classController;
    public Resolver(){
        try {
            paths = new HashMap<>();
            Class<?> clazz = Class.forName("or.edu.escuelaing.daniel.Controller.MyController");
            if(clazz.isAnnotationPresent(Controller.class)){
                classController = clazz.getDeclaredConstructor().newInstance();
                Method[] methods = clazz.getMethods();
                for(Method m: methods){
                    if(m.isAnnotationPresent(GetMapping.class)){
                        GetMapping get = m.getAnnotation(GetMapping.class);
                        paths.put(get.value(),m);
                    }
                }
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
    private Map<String, String> parseQueryParams(String path) {
        Map<String, String> params = new LinkedHashMap<>();
        if (!path.contains("?")) return params;

        String query = path.split("\\?")[1];
        String[] pairs = query.split("&");

        for (String pair : pairs) {
            String[] keyValue = pair.split("=");
            params.put(keyValue[0], keyValue[1]);
        }

        return params;
    }
    public String invoker(String path) throws Exception {
        Map<String, String> params = parseQueryParams(path);
        String cleanPath = path.split("\\?")[0];

        Method m = paths.get(cleanPath);

        if (m == null) {
            throw new IllegalArgumentException("Ruta no encontrada: " + cleanPath);
        }

        Class<?>[] paramTypes = m.getParameterTypes();
        Object[] args = new Object[paramTypes.length];

        int i = 0;
        for (String key : params.keySet()) {
            String value = params.get(key);

            if (paramTypes[i] == int.class) {
                args[i] = Integer.parseInt(value);
            } else if (paramTypes[i] == double.class) {
                args[i] = Double.parseDouble(value);
            } else {
                args[i] = value;
            }
            i++;
        }

        try {
            return (String) m.invoke(classController, args);
        } catch (java.lang.reflect.InvocationTargetException e) {
            Throwable cause = e.getCause();
            if (cause instanceof Exception) throw (Exception) cause;
            throw e;
        }
    }
}
