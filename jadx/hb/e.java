package hb;

/* JADX INFO: compiled from: ModuleParser.java */
/* JADX INFO: loaded from: classes7.dex */
public class e {
    public Class<? extends com.sand.server.http.handlers.annotation.a>[] a(Class<?> cls) {
        if (cls == null || !cls.isAnnotationPresent(d.class)) {
            throw new IllegalStateException("parse: NOT Module Annotationed.");
        }
        return ((d) cls.getAnnotation(d.class)).handlers();
    }
}