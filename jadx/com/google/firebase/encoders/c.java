package com.google.firebase.encoders;

import androidx.annotation.o0;
import androidx.annotation.q0;
import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: FieldDescriptor.java */
/* JADX INFO: loaded from: classes5.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f89334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, Object> f89335b;

    /* JADX INFO: compiled from: FieldDescriptor.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f89336a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<Class<?>, Object> f89337b = null;

        b(String str) {
            this.f89336a = str;
        }

        @o0
        public c a() {
            return new c(this.f89336a, this.f89337b == null ? Collections.EMPTY_MAP : Collections.unmodifiableMap(new HashMap(this.f89337b)));
        }

        @o0
        public <T extends Annotation> b b(@o0 T t10) {
            if (this.f89337b == null) {
                this.f89337b = new HashMap();
            }
            this.f89337b.put(t10.annotationType(), t10);
            return this;
        }
    }

    @o0
    public static b a(@o0 String str) {
        return new b(str);
    }

    @o0
    public static c d(@o0 String str) {
        return new c(str, Collections.EMPTY_MAP);
    }

    @o0
    public String b() {
        return this.f89334a;
    }

    @q0
    public <T extends Annotation> T c(@o0 Class<T> cls) {
        return (T) this.f89335b.get(cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f89334a.equals(cVar.f89334a) && this.f89335b.equals(cVar.f89335b);
    }

    public int hashCode() {
        return this.f89335b.hashCode() + (this.f89334a.hashCode() * 31);
    }

    @o0
    public String toString() {
        return "FieldDescriptor{name=" + this.f89334a + ", properties=" + this.f89335b.values() + "}";
    }

    private c(String str, Map<Class<?>, Object> map) {
        this.f89334a = str;
        this.f89335b = map;
    }
}