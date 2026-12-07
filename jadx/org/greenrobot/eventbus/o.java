package org.greenrobot.eventbus;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: SubscriberMethodFinder.java */
/* JADX INFO: loaded from: classes7.dex */
class o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f116498d = 64;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f116499e = 4096;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f116500f = 5192;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f116502h = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<org.greenrobot.eventbus.meta.d> f116504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f116505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f116506c;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Map<Class<?>, List<n>> f116501g = new ConcurrentHashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final a[] f116503i = new a[4];

    /* JADX INFO: compiled from: SubscriberMethodFinder.java */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final List<n> f116507a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Map<Class, Object> f116508b = new HashMap();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Map<String, Class> f116509c = new HashMap();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final StringBuilder f116510d = new StringBuilder(128);

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Class<?> f116511e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        Class<?> f116512f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        boolean f116513g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        org.greenrobot.eventbus.meta.c f116514h;

        a() {
        }

        private boolean b(Method method, Class<?> cls) {
            this.f116510d.setLength(0);
            this.f116510d.append(method.getName());
            StringBuilder sb2 = this.f116510d;
            sb2.append('>');
            sb2.append(cls.getName());
            String string = this.f116510d.toString();
            Class<?> declaringClass = method.getDeclaringClass();
            Class clsPut = this.f116509c.put(string, declaringClass);
            if (clsPut == null || clsPut.isAssignableFrom(declaringClass)) {
                return true;
            }
            this.f116509c.put(string, clsPut);
            return false;
        }

        boolean a(Method method, Class<?> cls) {
            Object objPut = this.f116508b.put(cls, method);
            if (objPut == null) {
                return true;
            }
            if (objPut instanceof Method) {
                if (!b((Method) objPut, cls)) {
                    throw new IllegalStateException();
                }
                this.f116508b.put(cls, this);
            }
            return b(method, cls);
        }

        void c(Class<?> cls) {
            this.f116512f = cls;
            this.f116511e = cls;
            this.f116513g = false;
            this.f116514h = null;
        }

        void d() {
            if (this.f116513g) {
                this.f116512f = null;
                return;
            }
            Class<? super Object> superclass = this.f116512f.getSuperclass();
            this.f116512f = superclass;
            String name = superclass.getName();
            if (name.startsWith("java.") || name.startsWith("javax.") || name.startsWith("android.") || name.startsWith("androidx.")) {
                this.f116512f = null;
            }
        }

        void e() {
            this.f116507a.clear();
            this.f116508b.clear();
            this.f116509c.clear();
            this.f116510d.setLength(0);
            this.f116511e = null;
            this.f116512f = null;
            this.f116513g = false;
            this.f116514h = null;
        }
    }

    o(List<org.greenrobot.eventbus.meta.d> list, boolean z10, boolean z11) {
        this.f116504a = list;
        this.f116505b = z10;
        this.f116506c = z11;
    }

    static void a() {
        f116501g.clear();
    }

    private List<n> c(Class<?> cls) {
        a aVarH = h();
        aVarH.c(cls);
        while (aVarH.f116512f != null) {
            org.greenrobot.eventbus.meta.c cVarG = g(aVarH);
            aVarH.f116514h = cVarG;
            if (cVarG != null) {
                for (n nVar : cVarG.a()) {
                    if (aVarH.a(nVar.f116492a, nVar.f116494c)) {
                        aVarH.f116507a.add(nVar);
                    }
                }
            } else {
                e(aVarH);
            }
            aVarH.d();
        }
        return f(aVarH);
    }

    private List<n> d(Class<?> cls) {
        a aVarH = h();
        aVarH.c(cls);
        while (aVarH.f116512f != null) {
            e(aVarH);
            aVarH.d();
        }
        return f(aVarH);
    }

    private void e(a aVar) {
        Method[] methods;
        try {
            try {
                methods = aVar.f116512f.getDeclaredMethods();
            } catch (LinkageError e10) {
                String strConcat = "Could not inspect methods of ".concat(aVar.f116512f.getName());
                throw new EventBusException(this.f116506c ? androidx.camera.core.k.a(strConcat, ". Please consider using EventBus annotation processor to avoid reflection.") : androidx.camera.core.k.a(strConcat, ". Please make this class visible to EventBus annotation processor to avoid reflection."), e10);
            }
        } catch (Throwable unused) {
            methods = aVar.f116512f.getMethods();
            aVar.f116513g = true;
        }
        for (Method method : methods) {
            int modifiers = method.getModifiers();
            if ((modifiers & 1) != 0 && (modifiers & f116500f) == 0) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1) {
                    l lVar = (l) method.getAnnotation(l.class);
                    if (lVar != null) {
                        Class<?> cls = parameterTypes[0];
                        if (aVar.a(method, cls)) {
                            aVar.f116507a.add(new n(method, cls, lVar.threadMode(), lVar.priority(), lVar.sticky()));
                        }
                    }
                } else if (this.f116505b && method.isAnnotationPresent(l.class)) {
                    StringBuilder sbA = androidx.appcompat.view.g.a("@Subscribe method ", method.getDeclaringClass().getName() + "." + method.getName(), "must have exactly 1 parameter but has ");
                    sbA.append(parameterTypes.length);
                    throw new EventBusException(sbA.toString());
                }
            } else if (this.f116505b && method.isAnnotationPresent(l.class)) {
                throw new EventBusException(androidx.camera.core.k.a(method.getDeclaringClass().getName() + "." + method.getName(), " is a illegal @Subscribe method: must be public, non-static, and non-abstract"));
            }
        }
    }

    private List<n> f(a aVar) {
        ArrayList arrayList = new ArrayList(aVar.f116507a);
        aVar.e();
        synchronized (f116503i) {
            int i10 = 0;
            while (true) {
                if (i10 >= 4) {
                    break;
                }
                try {
                    a[] aVarArr = f116503i;
                    if (aVarArr[i10] == null) {
                        aVarArr[i10] = aVar;
                        break;
                    }
                    i10++;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return arrayList;
    }

    private org.greenrobot.eventbus.meta.c g(a aVar) {
        org.greenrobot.eventbus.meta.c cVar = aVar.f116514h;
        if (cVar != null && cVar.d() != null) {
            org.greenrobot.eventbus.meta.c cVarD = aVar.f116514h.d();
            if (aVar.f116512f == cVarD.b()) {
                return cVarD;
            }
        }
        List<org.greenrobot.eventbus.meta.d> list = this.f116504a;
        if (list == null) {
            return null;
        }
        Iterator<org.greenrobot.eventbus.meta.d> it = list.iterator();
        while (it.hasNext()) {
            org.greenrobot.eventbus.meta.c cVarA = it.next().a(aVar.f116512f);
            if (cVarA != null) {
                return cVarA;
            }
        }
        return null;
    }

    private a h() {
        synchronized (f116503i) {
            for (int i10 = 0; i10 < 4; i10++) {
                try {
                    a[] aVarArr = f116503i;
                    a aVar = aVarArr[i10];
                    if (aVar != null) {
                        aVarArr[i10] = null;
                        return aVar;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return new a();
        }
    }

    List<n> b(Class<?> cls) {
        Map<Class<?>, List<n>> map = f116501g;
        List<n> list = map.get(cls);
        if (list != null) {
            return list;
        }
        List<n> listD = this.f116506c ? d(cls) : c(cls);
        if (!listD.isEmpty()) {
            map.put(cls, listD);
            return listD;
        }
        throw new EventBusException("Subscriber " + cls + " and its super classes have no public methods with the @Subscribe annotation");
    }
}