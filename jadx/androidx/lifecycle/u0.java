package androidx.lifecycle;

import androidx.annotation.c1;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Lifecycling.jvm.kt */
/* JADX INFO: loaded from: classes2.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP_PREFIX})
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\u000b\u001a\u00020\t2\u000e\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\t0\b2\u0006\u0010\u0004\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000f\u001a\f\u0012\u0006\b\u0001\u0012\u00020\t\u0018\u00010\b2\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\u00112\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0014\u001a\u00020\u00112\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0013J\u001d\u0010\u0016\u001a\u00020\u00152\f\u0010\u000e\u001a\b\u0012\u0002\b\u0003\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u00118\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001a\u0010\u001cR$\u0010!\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u0004\u0012\u00020\u00110\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010 R2\u0010#\u001a \u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u0012\u0012\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\t0\b0\"0\u001f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010 ¨\u0006$"}, d2 = {"Landroidx/lifecycle/u0;", "", "<init>", "()V", "object", "Landroidx/lifecycle/j0;", "f", "(Ljava/lang/Object;)Landroidx/lifecycle/j0;", "Ljava/lang/reflect/Constructor;", "Landroidx/lifecycle/y;", "constructor", "a", "(Ljava/lang/reflect/Constructor;Ljava/lang/Object;)Landroidx/lifecycle/y;", "Ljava/lang/Class;", "klass", "b", "(Ljava/lang/Class;)Ljava/lang/reflect/Constructor;", "", "d", "(Ljava/lang/Class;)I", "g", "", "e", "(Ljava/lang/Class;)Z", "", "className", "c", "(Ljava/lang/String;)Ljava/lang/String;", "I", "REFLECTIVE_CALLBACK", "GENERATED_CALLBACK", "", "Ljava/util/Map;", "callbackCache", "", "classToAdapters", "lifecycle-common"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class u0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f46951b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f46952c = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final u0 f46950a = new u0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private static final Map<Class<?>, Integer> f46953d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final Map<Class<?>, List<Constructor<? extends y>>> f46954e = new HashMap();

    private u0() {
    }

    private final y a(Constructor<? extends y> constructor, Object obj) {
        try {
            y yVarNewInstance = constructor.newInstance(obj);
            Intrinsics.m(yVarNewInstance);
            return yVarNewInstance;
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException(e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException(e12);
        }
    }

    private final Constructor<? extends y> b(Class<?> cls) {
        try {
            Package r02 = cls.getPackage();
            String canonicalName = cls.getCanonicalName();
            String name = r02 != null ? r02.getName() : "";
            Intrinsics.m(name);
            if (name.length() != 0) {
                Intrinsics.m(canonicalName);
                canonicalName = canonicalName.substring(name.length() + 1);
                Intrinsics.o(canonicalName, "substring(...)");
            }
            Intrinsics.m(canonicalName);
            String strC = c(canonicalName);
            if (name.length() != 0) {
                strC = name + org.apache.commons.io.j.f116242a + strC;
            }
            Constructor declaredConstructor = Class.forName(strC).getDeclaredConstructor(cls);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException(e10);
        }
    }

    @JvmStatic
    @qd.l
    public static final String c(@qd.l String className) {
        Intrinsics.p(className, "className");
        return StringsKt.z2(className, ".", "_", false, 4, null).concat("_LifecycleAdapter");
    }

    private final int d(Class<?> cls) {
        Map<Class<?>, Integer> map = f46953d;
        Integer num = map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int iG = g(cls);
        map.put(cls, Integer.valueOf(iG));
        return iG;
    }

    private final boolean e(Class<?> cls) {
        return cls != null && n0.class.isAssignableFrom(cls);
    }

    @JvmStatic
    @qd.l
    public static final j0 f(@qd.l Object object) {
        Intrinsics.p(object, "object");
        boolean z10 = object instanceof j0;
        boolean z11 = object instanceof p;
        if (z10 && z11) {
            return new q((p) object, (j0) object);
        }
        if (z11) {
            return new q((p) object, null);
        }
        if (z10) {
            return (j0) object;
        }
        Class<?> cls = object.getClass();
        u0 u0Var = f46950a;
        if (u0Var.d(cls) != 2) {
            return new i1(object);
        }
        List<Constructor<? extends y>> list = f46954e.get(cls);
        Intrinsics.m(list);
        List<Constructor<? extends y>> list2 = list;
        if (list2.size() == 1) {
            return new x1(u0Var.a(list2.get(0), object));
        }
        int size = list2.size();
        y[] yVarArr = new y[size];
        for (int i10 = 0; i10 < size; i10++) {
            yVarArr[i10] = f46950a.a(list2.get(i10), object);
        }
        return new h(yVarArr);
    }

    private final int g(Class<?> cls) {
        ArrayList arrayList;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor<? extends y> constructorB = b(cls);
        if (constructorB != null) {
            f46954e.put(cls, CollectionsKt.l(constructorB));
            return 2;
        }
        if (g.f46755c.d(cls)) {
            return 1;
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (e(superclass)) {
            Intrinsics.m(superclass);
            if (d(superclass) == 1) {
                return 1;
            }
            List<Constructor<? extends y>> list = f46954e.get(superclass);
            Intrinsics.m(list);
            arrayList = new ArrayList(list);
        } else {
            arrayList = null;
        }
        Iterator itA = ArrayIteratorKt.a(cls.getInterfaces());
        while (itA.hasNext()) {
            Class<?> cls2 = (Class) itA.next();
            if (e(cls2)) {
                Intrinsics.m(cls2);
                if (d(cls2) == 1) {
                    return 1;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                List<Constructor<? extends y>> list2 = f46954e.get(cls2);
                Intrinsics.m(list2);
                arrayList.addAll(list2);
            }
        }
        if (arrayList == null) {
            return 1;
        }
        f46954e.put(cls, arrayList);
        return 2;
    }
}