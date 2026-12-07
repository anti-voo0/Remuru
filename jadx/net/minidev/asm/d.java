package net.minidev.asm;

import androidx.camera.camera2.internal.q2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minidev.asm.ex.NoSuchFieldException;

/* JADX INFO: compiled from: BeansAccess.java */
/* JADX INFO: loaded from: classes7.dex */
public abstract class d<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static ConcurrentHashMap<Class<?>, d<?>> f112320c = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap<String, b> f112321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b[] f112322b;

    private static void a(d<?> dVar, HashMap<String, String> map) {
        if (map == null) {
            return;
        }
        HashMap map2 = new HashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            b bVar = ((d) dVar).f112321a.get(entry.getValue());
            if (bVar != null) {
                map2.put(entry.getValue(), bVar);
            }
        }
        ((d) dVar).f112321a.putAll(map2);
    }

    public static <P> d<P> d(Class<P> cls) {
        return e(cls, null);
    }

    public static <P> d<P> e(Class<P> cls, j jVar) {
        Class<?> clsC;
        d<P> dVar = (d) f112320c.get(cls);
        if (dVar != null) {
            return dVar;
        }
        b[] bVarArrE = a.e(cls, jVar);
        String name = cls.getName();
        String strA = name.startsWith("java.util.") ? android.support.v4.media.d.a("net.minidev.asm.", name, "AccAccess") : name.concat("AccAccess");
        i iVar = new i(cls.getClassLoader());
        try {
            clsC = iVar.loadClass(strA);
        } catch (ClassNotFoundException unused) {
            clsC = null;
        }
        LinkedList<Class<?>> linkedListI = i(cls);
        if (clsC == null) {
            e eVar = new e(cls, bVarArrE, iVar);
            Iterator<Class<?>> it = linkedListI.iterator();
            while (it.hasNext()) {
                eVar.b(f.f112335a.get(it.next()));
            }
            clsC = eVar.c();
        }
        try {
            d<P> dVar2 = (d) clsC.newInstance();
            dVar2.m(bVarArrE);
            f112320c.putIfAbsent(cls, dVar2);
            Iterator<Class<?>> it2 = linkedListI.iterator();
            while (it2.hasNext()) {
                a(dVar2, f.f112336b.get(it2.next()));
            }
            return dVar2;
        } catch (Exception e10) {
            throw new RuntimeException(q2.a("Error constructing accessor class: ", strA), e10);
        }
    }

    private static LinkedList<Class<?>> i(Class<?> cls) {
        LinkedList<Class<?>> linkedList = new LinkedList<>();
        while (cls != null && !cls.equals(Object.class)) {
            linkedList.addLast(cls);
            for (Class<?> cls2 : cls.getInterfaces()) {
                linkedList.addLast(cls2);
            }
            cls = cls.getSuperclass();
        }
        linkedList.addLast(Object.class);
        return linkedList;
    }

    public abstract Object b(T t10, int i10);

    public Object c(T t10, String str) {
        return b(t10, g(str));
    }

    public b[] f() {
        return this.f112322b;
    }

    public int g(String str) {
        b bVar = this.f112321a.get(str);
        if (bVar == null) {
            return -1;
        }
        return bVar.f112315d;
    }

    public HashMap<String, b> h() {
        return this.f112321a;
    }

    public abstract T j();

    public abstract void k(T t10, int i10, Object obj);

    public void l(T t10, String str, Object obj) {
        int iG = g(str);
        if (iG != -1) {
            k(t10, iG, obj);
            return;
        }
        StringBuilder sbA = androidx.camera.core.processing.util.e.a(str, " in ");
        sbA.append(t10.getClass());
        sbA.append(" to put value : ");
        sbA.append(obj);
        throw new NoSuchFieldException(sbA.toString());
    }

    protected void m(b[] bVarArr) {
        this.f112322b = bVarArr;
        this.f112321a = new HashMap<>();
        int length = bVarArr.length;
        int i10 = 0;
        int i11 = 0;
        while (i10 < length) {
            b bVar = bVarArr[i10];
            bVar.f112315d = i11;
            this.f112321a.put(bVar.c(), bVar);
            i10++;
            i11++;
        }
    }
}