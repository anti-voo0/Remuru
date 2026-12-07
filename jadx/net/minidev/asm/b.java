package net.minidev.asm;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: Accessor.java */
/* JADX INFO: loaded from: classes7.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected Field f112312a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Method f112313b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Method f112314c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f112315d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected Class<?> f112316e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected Type f112317f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected String f112318g;

    public b(Class<?> cls, Field field, j jVar) {
        this.f112318g = field.getName();
        int modifiers = field.getModifiers();
        if ((modifiers & 136) > 0) {
            return;
        }
        if ((modifiers & 1) > 0) {
            this.f112312a = field;
        }
        try {
            this.f112313b = cls.getDeclaredMethod(a.h(field.getName()), field.getType());
        } catch (Exception unused) {
        }
        boolean zEquals = field.getType().equals(Boolean.TYPE);
        try {
            this.f112314c = cls.getDeclaredMethod(zEquals ? a.g(field.getName()) : a.f(field.getName()), null);
        } catch (Exception unused2) {
        }
        if (this.f112314c == null && zEquals) {
            try {
                this.f112314c = cls.getDeclaredMethod(a.f(field.getName()), null);
            } catch (Exception unused3) {
            }
        }
        if (this.f112312a == null && this.f112314c == null && this.f112313b == null) {
            return;
        }
        Method method = this.f112314c;
        if (method != null && !jVar.a(field, method)) {
            this.f112314c = null;
        }
        Method method2 = this.f112313b;
        if (method2 != null && !jVar.a(field, method2)) {
            this.f112313b = null;
        }
        if (this.f112314c == null && this.f112313b == null && this.f112312a == null) {
            return;
        }
        this.f112316e = field.getType();
        this.f112317f = field.getGenericType();
    }

    public Type a() {
        return this.f112317f;
    }

    public int b() {
        return this.f112315d;
    }

    public String c() {
        return this.f112318g;
    }

    public Class<?> d() {
        return this.f112316e;
    }

    public boolean e() {
        return this.f112316e.isEnum();
    }

    public boolean f() {
        return this.f112313b == null && this.f112314c == null;
    }

    public boolean g() {
        return (this.f112312a == null && this.f112314c == null) ? false : true;
    }

    public boolean h() {
        return (this.f112312a == null && this.f112314c == null && this.f112313b == null) ? false : true;
    }

    public boolean i() {
        return (this.f112312a == null && this.f112313b == null) ? false : true;
    }
}