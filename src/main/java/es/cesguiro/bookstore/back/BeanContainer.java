package es.cesguiro.bookstore.back;

import java.util.HashMap;
import java.util.Map;

public class BeanContainer {

    private final Map<Class<?>, Object> beans = new HashMap<>();

    public <T> void register(Class<T> type, T bean) {
        beans.put(type, bean);
    }

    public <T> T get(Class<T> type) {
        Object bean = beans.get(type);
        if (bean == null) {
            throw new IllegalStateException("No bean registered for " + type.getName());
        }
        return type.cast(bean);
    }
}
