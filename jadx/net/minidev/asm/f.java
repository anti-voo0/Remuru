package net.minidev.asm;

import java.util.HashMap;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: BeansAccessConfig.java */
/* JADX INFO: loaded from: classes7.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static HashMap<Class<?>, LinkedHashSet<Class<?>>> f112335a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static HashMap<Class<?>, HashMap<String, String>> f112336b = new HashMap<>();

    static {
        a(Object.class, h.class);
        a(Object.class, g.class);
    }

    public static void a(Class<?> cls, Class<?> cls2) {
        synchronized (f112335a) {
            try {
                LinkedHashSet<Class<?>> linkedHashSet = f112335a.get(cls);
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet<>();
                    f112335a.put(cls, linkedHashSet);
                }
                linkedHashSet.add(cls2);
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}