package androidx.appcompat.app;

import android.content.res.Resources;
import android.os.Build;
import android.util.LongSparseArray;
import androidx.annotation.o0;
import androidx.annotation.x0;
import java.lang.reflect.Field;
import java.util.Map;

/* JADX INFO: compiled from: ResourcesFlusher.java */
/* JADX INFO: loaded from: classes.dex */
class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f1798a = "ResourcesFlusher";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Field f1799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f1800c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Class<?> f1801d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static boolean f1802e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static Field f1803f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static boolean f1804g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Field f1805h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static boolean f1806i;

    private v() {
    }

    static void a(@o0 Resources resources) {
        if (Build.VERSION.SDK_INT >= 28) {
            return;
        }
        d(resources);
    }

    @x0(21)
    private static void b(@o0 Resources resources) {
        Map map;
        if (!f1800c) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mDrawableCache");
                f1799b = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f1800c = true;
        }
        Field field = f1799b;
        if (field != null) {
            try {
                map = (Map) field.get(resources);
            } catch (IllegalAccessException unused2) {
                map = null;
            }
            if (map != null) {
                map.clear();
            }
        }
    }

    @x0(23)
    private static void c(@o0 Resources resources) {
        Object obj;
        if (!f1800c) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mDrawableCache");
                f1799b = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f1800c = true;
        }
        Field field = f1799b;
        if (field != null) {
            try {
                obj = field.get(resources);
            } catch (IllegalAccessException unused2) {
                obj = null;
            }
        } else {
            obj = null;
        }
        if (obj == null) {
            return;
        }
        e(obj);
    }

    @x0(24)
    private static void d(@o0 Resources resources) {
        Object obj;
        if (!f1806i) {
            try {
                Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                f1805h = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
            }
            f1806i = true;
        }
        Field field = f1805h;
        if (field == null) {
            return;
        }
        Object obj2 = null;
        try {
            obj = field.get(resources);
        } catch (IllegalAccessException unused2) {
            obj = null;
        }
        if (obj == null) {
            return;
        }
        if (!f1800c) {
            try {
                Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                f1799b = declaredField2;
                declaredField2.setAccessible(true);
            } catch (NoSuchFieldException unused3) {
            }
            f1800c = true;
        }
        Field field2 = f1799b;
        if (field2 != null) {
            try {
                obj2 = field2.get(obj);
            } catch (IllegalAccessException unused4) {
            }
        }
        if (obj2 != null) {
            e(obj2);
        }
    }

    private static void e(@o0 Object obj) {
        LongSparseArray longSparseArray;
        if (!f1802e) {
            try {
                f1801d = Class.forName("android.content.res.ThemedResourceCache");
            } catch (ClassNotFoundException unused) {
            }
            f1802e = true;
        }
        Class<?> cls = f1801d;
        if (cls == null) {
            return;
        }
        if (!f1804g) {
            try {
                Field declaredField = cls.getDeclaredField("mUnthemedEntries");
                f1803f = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused2) {
            }
            f1804g = true;
        }
        Field field = f1803f;
        if (field == null) {
            return;
        }
        try {
            longSparseArray = (LongSparseArray) field.get(obj);
        } catch (IllegalAccessException unused3) {
            longSparseArray = null;
        }
        if (longSparseArray != null) {
            longSparseArray.clear();
        }
    }
}