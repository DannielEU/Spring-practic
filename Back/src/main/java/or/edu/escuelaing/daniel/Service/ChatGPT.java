package or.edu.escuelaing.daniel.Service;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class ChatGPT {

    public static String question(String question) throws Exception {
        if (question.startsWith("Class")) {
            String inside = question.split("\\(")[1].split("\\)")[0];
            return returnclases(inside);
        } else if (question.startsWith("unaryInvoke")) {
            String inside = question.split("\\(")[1].split("\\)")[0];
            return returnunaryInvoke(inside);
        } else if (question.startsWith("binaryInvoke")) {
            String inside = question.split("\\(")[1].split("\\)")[0];
            return returnBinaryInvoke(inside);
        } else if (question.startsWith("invoke")) {
            String inside = question.split("\\(")[1].split("\\)")[0];
            return returninvoke(inside);
        } else {
            throw new IllegalArgumentException("Comando no reconocido: " + question);
        }
    }

    private static String returnclases(String inside) throws ClassNotFoundException {
        Class<?> clazz = Class.forName(inside);
        Method[] methods = clazz.getDeclaredMethods();
        Field[] fields = clazz.getDeclaredFields();

        StringBuilder json = new StringBuilder();
        json.append("{");
        json.append("\"className\": \"").append(clazz.getName()).append("\",");

        json.append("\"methods\": [");
        for (int i = 0; i < methods.length; i++) {
            json.append("\"").append(methods[i].getName()).append("\"");
            if (i < methods.length - 1) json.append(",");
        }
        json.append("],");

        json.append("\"fields\": [");
        for (int i = 0; i < fields.length; i++) {
            json.append("\"").append(fields[i].getName()).append("\"");
            if (i < fields.length - 1) json.append(",");
        }
        json.append("]");

        json.append("}");
        return json.toString();
    }

    private static String returninvoke(String inside) throws Exception {
        String[] index = inside.split(",");
        String className = index[0].trim();
        String methodName = index[1].trim();

        Class<?> clazz = Class.forName(className);
        Method m = clazz.getMethod(methodName);
        Object result = m.invoke(null);

        return "{\"result\": \"" + (result != null ? result.toString() : "void") + "\"}";
    }

    private static String returnunaryInvoke(String inside) throws Exception {
        String[] index = inside.split(",");
        String className = index[0].trim();
        String methodName = index[1].trim();
        String paratype = index[2].trim();
        String value = index[3].trim();

        Class<?> clazz = Class.forName(className);

        Object param;
        Class<?> paramClass;

        switch (paratype) {
            case "int":
                param = Integer.parseInt(value);
                paramClass = int.class;
                break;
            case "double":
                param = Double.parseDouble(value);
                paramClass = double.class;
                break;
            case "String":
                param = value;
                paramClass = String.class;
                break;
            default:
                return "{\"error\": \"Tipo no soportado: " + paratype + "\"}";
        }

        Method method = clazz.getMethod(methodName, paramClass);
        Object result = method.invoke(null, param);
        return "{\"result\": \"" + result + "\"}";
    }

    private static String returnBinaryInvoke(String inside) throws Exception {
        String[] index = inside.split(",");
        String className = index[0].trim();
        String methodName = index[1].trim();

        Class<?> clazz = Class.forName(className);
        int paramCount = (index.length - 2) / 2;
        Class<?>[] paramTypes = new Class[paramCount];
        Object[] params = new Object[paramCount];
        int j = 0;
        for (int i = 2; i < index.length; i += 2) {
            String type = index[i].trim();
            String value = index[i + 1].trim();

            switch (type) {
                case "int":
                    paramTypes[j] = int.class;
                    params[j] = Integer.parseInt(value);
                    break;
                case "double":
                    paramTypes[j] = double.class;
                    params[j] = Double.parseDouble(value);
                    break;
                case "String":
                    paramTypes[j] = String.class;
                    params[j] = value;
                    break;
                default:
                    return "{\"error\": \"Tipo no soportado: " + type + "\"}";
            }
            j++;
        }
        Method method = clazz.getMethod(methodName, paramTypes);
        Object result;
        if (java.lang.reflect.Modifier.isStatic(method.getModifiers())) {
            result = method.invoke(null, params);
        } else {
            Object obj = clazz.getDeclaredConstructor().newInstance();
            result = method.invoke(obj, params);
        }
        return "{\"result\": \"" + result + "\"}";
    }
}
