package hb;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: AnnotationHandlerParser.java */
/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: compiled from: AnnotationHandlerParser.java */
    public interface a {
        void a(String str, Method method);
    }

    public void a(Class<?> cls, a aVar) {
        for (Method method : cls.getMethods()) {
            if (method.isAnnotationPresent(com.sand.server.http.handlers.annotation.b.class)) {
                aVar.a(method.getAnnotation(com.sand.server.http.handlers.annotation.b.class).value(), method);
            }
        }
    }
}