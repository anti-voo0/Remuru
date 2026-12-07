package com.bumptech.glide.load;

import androidx.annotation.o0;
import androidx.annotation.q0;
import java.security.MessageDigest;

/* JADX INFO: compiled from: Option.java */
/* JADX INFO: loaded from: classes3.dex */
public final class h<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final b<Object> f75493e = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f75494a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<T> f75495b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f75496c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private volatile byte[] f75497d;

    /* JADX INFO: compiled from: Option.java */
    class a implements b<Object> {
        a() {
        }

        @Override // com.bumptech.glide.load.h.b
        public void a(@o0 byte[] bArr, @o0 Object obj, @o0 MessageDigest messageDigest) {
        }
    }

    /* JADX INFO: compiled from: Option.java */
    public interface b<T> {
        void a(@o0 byte[] bArr, @o0 T t10, @o0 MessageDigest messageDigest);
    }

    private h(@o0 String str, @q0 T t10, @o0 b<T> bVar) {
        com.bumptech.glide.util.k.b(str);
        this.f75496c = str;
        this.f75494a = t10;
        com.bumptech.glide.util.k.e(bVar, "Argument must not be null");
        this.f75495b = bVar;
    }

    @o0
    public static <T> h<T> a(@o0 String str, @o0 b<T> bVar) {
        return new h<>(str, null, bVar);
    }

    @o0
    public static <T> h<T> b(@o0 String str, @q0 T t10, @o0 b<T> bVar) {
        return new h<>(str, t10, bVar);
    }

    @o0
    private static <T> b<T> c() {
        return (b<T>) f75493e;
    }

    @o0
    private byte[] e() {
        if (this.f75497d == null) {
            this.f75497d = this.f75496c.getBytes(f.f75491b);
        }
        return this.f75497d;
    }

    @o0
    public static <T> h<T> f(@o0 String str) {
        return new h<>(str, null, f75493e);
    }

    @o0
    public static <T> h<T> g(@o0 String str, @o0 T t10) {
        return new h<>(str, t10, f75493e);
    }

    @q0
    public T d() {
        return this.f75494a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof h) {
            return this.f75496c.equals(((h) obj).f75496c);
        }
        return false;
    }

    public void h(@o0 T t10, @o0 MessageDigest messageDigest) {
        this.f75495b.a(e(), t10, messageDigest);
    }

    public int hashCode() {
        return this.f75496c.hashCode();
    }

    public String toString() {
        return android.support.v4.media.c.a(new StringBuilder("Option{key='"), this.f75496c, "'}");
    }
}