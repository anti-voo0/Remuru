package net.minidev.json.writer;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.minidev.json.writer.a;
import net.minidev.json.writer.b;
import net.minidev.json.writer.c;

/* JADX INFO: compiled from: JsonReader.java */
/* JADX INFO: loaded from: classes7.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ConcurrentHashMap<Type, j<?>> f112526a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j<net.minidev.json.c> f112527b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j<net.minidev.json.c> f112528c;

    public i() {
        ConcurrentHashMap<Type, j<?>> concurrentHashMap = new ConcurrentHashMap<>(100);
        this.f112526a = concurrentHashMap;
        concurrentHashMap.put(Date.class, b.f112487c);
        concurrentHashMap.put(int[].class, a.f112469c);
        concurrentHashMap.put(Integer[].class, a.f112470d);
        concurrentHashMap.put(short[].class, a.f112469c);
        concurrentHashMap.put(Short[].class, a.f112470d);
        concurrentHashMap.put(long[].class, a.f112477k);
        concurrentHashMap.put(Long[].class, a.f112478l);
        concurrentHashMap.put(byte[].class, a.f112473g);
        concurrentHashMap.put(Byte[].class, a.f112474h);
        concurrentHashMap.put(char[].class, a.f112475i);
        concurrentHashMap.put(Character[].class, a.f112476j);
        concurrentHashMap.put(float[].class, a.f112479m);
        concurrentHashMap.put(Float[].class, a.f112480n);
        concurrentHashMap.put(double[].class, a.f112481o);
        concurrentHashMap.put(Double[].class, a.f112482p);
        concurrentHashMap.put(boolean[].class, a.f112483q);
        concurrentHashMap.put(Boolean[].class, a.f112484r);
        e eVar = new e(this);
        this.f112527b = eVar;
        this.f112528c = new g(this);
        concurrentHashMap.put(net.minidev.json.c.class, eVar);
        concurrentHashMap.put(net.minidev.json.b.class, this.f112527b);
        concurrentHashMap.put(net.minidev.json.a.class, this.f112527b);
        concurrentHashMap.put(net.minidev.json.e.class, this.f112527b);
    }

    public <T> j<T> a(Class<T> cls) {
        j<T> fVar = (j) this.f112526a.get(cls);
        if (fVar != null) {
            return fVar;
        }
        if (cls != null) {
            if (Map.class.isAssignableFrom(cls) || List.class.isAssignableFrom(cls)) {
                fVar = new f<>(this, cls);
            }
            if (fVar != null) {
                this.f112526a.put(cls, fVar);
                return fVar;
            }
        }
        j<T> qVar = cls.isArray() ? new a.q<>(this, cls) : List.class.isAssignableFrom(cls) ? new c.a<>(this, cls) : Map.class.isAssignableFrom(cls) ? new c.C1219c<>(this, cls) : new b.C1218b<>(this, cls);
        this.f112526a.putIfAbsent(cls, qVar);
        return qVar;
    }

    public <T> j<T> b(ParameterizedType parameterizedType) {
        j<T> dVar = (j) this.f112526a.get(parameterizedType);
        if (dVar != null) {
            return dVar;
        }
        Class cls = (Class) parameterizedType.getRawType();
        if (List.class.isAssignableFrom(cls)) {
            dVar = new c.b<>(this, parameterizedType);
        } else if (Map.class.isAssignableFrom(cls)) {
            dVar = new c.d<>(this, parameterizedType);
        }
        this.f112526a.putIfAbsent(parameterizedType, dVar);
        return dVar;
    }

    public <T> j<T> c(Type type) {
        return type instanceof ParameterizedType ? b((ParameterizedType) type) : a((Class) type);
    }

    public <T> void d(Class<T> cls, j<T> jVar) {
        this.f112526a.put(cls, jVar);
    }

    public <T> void e(Class<T> cls, String str, String str2) {
        j<T> jVarA = a(cls);
        if (!(jVarA instanceof k)) {
            k kVar = new k(jVarA);
            d(cls, kVar);
            jVarA = kVar;
        }
        ((k) jVarA).k(str, str2);
    }
}