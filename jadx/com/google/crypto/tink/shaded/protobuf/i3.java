package com.google.crypto.tink.shaded.protobuf;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: Protobuf.java */
/* JADX INFO: loaded from: classes5.dex */
@y
final class i3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final i3 f86853c = new i3();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static boolean f86854d = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap<Class<?>, o3<?>> f86856b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p3 f86855a = new g2();

    private i3() {
    }

    public static i3 a() {
        return f86853c;
    }

    int b() {
        int iW = 0;
        for (o3<?> o3Var : this.f86856b.values()) {
            if (o3Var instanceof r2) {
                iW += ((r2) o3Var).w();
            }
        }
        return iW;
    }

    <T> boolean c(T message) {
        return j(message).b(message);
    }

    public <T> void d(T message) {
        j(message).c(message);
    }

    public <T> void e(T message, m3 reader) throws IOException {
        f(message, reader, u0.d());
    }

    public <T> void f(T message, m3 reader, u0 extensionRegistry) throws IOException {
        j(message).g(message, reader, extensionRegistry);
    }

    public o3<?> g(Class<?> messageType, o3<?> schema) {
        r1.e(messageType, "messageType");
        r1.e(schema, "schema");
        return this.f86856b.putIfAbsent(messageType, schema);
    }

    @x
    public o3<?> h(Class<?> messageType, o3<?> schema) {
        r1.e(messageType, "messageType");
        r1.e(schema, "schema");
        return this.f86856b.put(messageType, schema);
    }

    public <T> o3<T> i(Class<T> cls) {
        r1.e(cls, "messageType");
        o3<T> o3VarA = (o3) this.f86856b.get(cls);
        if (o3VarA == null) {
            o3VarA = this.f86855a.a(cls);
            o3<T> o3Var = (o3<T>) g(cls, o3VarA);
            if (o3Var != null) {
                return o3Var;
            }
        }
        return o3VarA;
    }

    public <T> o3<T> j(T message) {
        return i(message.getClass());
    }

    public <T> void k(T message, y4 writer) throws IOException {
        j(message).h(message, writer);
    }
}