package androidx.fragment.app;

import androidx.collection.o3;
import androidx.fragment.app.Fragment;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: FragmentFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class y {
    private static final o3<ClassLoader, o3<String, Class<?>>> sClassCacheMap = new o3<>();

    static boolean isFragmentClass(@androidx.annotation.o0 ClassLoader classLoader, @androidx.annotation.o0 String str) {
        try {
            return Fragment.class.isAssignableFrom(loadClass(classLoader, str));
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    @androidx.annotation.o0
    private static Class<?> loadClass(@androidx.annotation.o0 ClassLoader classLoader, @androidx.annotation.o0 String str) throws ClassNotFoundException {
        o3<ClassLoader, o3<String, Class<?>>> o3Var = sClassCacheMap;
        o3 o3Var2 = (o3) o3Var.get(classLoader);
        if (o3Var2 == null) {
            o3Var2 = new o3();
            o3Var.put(classLoader, o3Var2);
        }
        Class<?> cls = (Class) o3Var2.get(str);
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str, false, classLoader);
        o3Var2.put(str, cls2);
        return cls2;
    }

    @androidx.annotation.o0
    public static Class<? extends Fragment> loadFragmentClass(@androidx.annotation.o0 ClassLoader classLoader, @androidx.annotation.o0 String str) {
        try {
            return loadClass(classLoader, str);
        } catch (ClassCastException e10) {
            throw new Fragment.InstantiationException(android.support.v4.media.d.a("Unable to instantiate fragment ", str, ": make sure class is a valid subclass of Fragment"), (Throwable) e10);
        } catch (ClassNotFoundException e11) {
            throw new Fragment.InstantiationException(android.support.v4.media.d.a("Unable to instantiate fragment ", str, ": make sure class name exists"), (Throwable) e11);
        }
    }

    @androidx.annotation.o0
    public Fragment instantiate(@androidx.annotation.o0 ClassLoader classLoader, @androidx.annotation.o0 String str) {
        try {
            return loadFragmentClass(classLoader, str).getConstructor(null).newInstance(null);
        } catch (IllegalAccessException e10) {
            throw new Fragment.InstantiationException(android.support.v4.media.d.a("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), (Throwable) e10);
        } catch (InstantiationException e11) {
            throw new Fragment.InstantiationException(android.support.v4.media.d.a("Unable to instantiate fragment ", str, ": make sure class name exists, is public, and has an empty constructor that is public"), (Throwable) e11);
        } catch (NoSuchMethodException e12) {
            throw new Fragment.InstantiationException(android.support.v4.media.d.a("Unable to instantiate fragment ", str, ": could not find Fragment constructor"), (Throwable) e12);
        } catch (InvocationTargetException e13) {
            throw new Fragment.InstantiationException(android.support.v4.media.d.a("Unable to instantiate fragment ", str, ": calling Fragment constructor caused an exception"), (Throwable) e13);
        }
    }
}