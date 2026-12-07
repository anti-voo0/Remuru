package hb;

/* JADX INFO: compiled from: AHandlerFactoryParser.java */
/* JADX INFO: loaded from: classes7.dex */
public class a {
    public Class<?> a(Class<?> cls) {
        if (cls == null || !cls.isAnnotationPresent(gb.a.class)) {
            throw new IllegalStateException("parse: NOT AHandlerFactory Annotationed.");
        }
        return ((gb.a) cls.getAnnotation(gb.a.class)).value();
    }
}