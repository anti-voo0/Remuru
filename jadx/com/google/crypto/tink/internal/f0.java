package com.google.crypto.tink.internal;

import com.google.crypto.tink.internal.n;
import com.google.crypto.tink.internal.v0;
import com.google.crypto.tink.o1;
import com.google.crypto.tink.w1;
import com.google.crypto.tink.x0;
import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MutableSerializationRegistry.java */
/* JADX INFO: loaded from: classes5.dex */
public final class f0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final f0 f85928b = (f0) TinkBugException.a(new d0());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference<v0> f85929a = new AtomicReference<>(new v0.b().e());

    /* JADX INFO: Access modifiers changed from: private */
    public static f0 b() throws GeneralSecurityException {
        f0 f0Var = new f0();
        f0Var.m(new n.a(s.class, q0.class, new e0()));
        return f0Var;
    }

    public static f0 c() {
        return f85928b;
    }

    public <SerializationT extends u0> boolean d(SerializationT serializedKey) {
        return this.f85929a.get().e(serializedKey);
    }

    public <SerializationT extends u0> boolean e(SerializationT serializedParameters) {
        return this.f85929a.get().f(serializedParameters);
    }

    public <KeyT extends x0, SerializationT extends u0> boolean f(KeyT key, Class<SerializationT> serializationClass) {
        return this.f85929a.get().g(key, serializationClass);
    }

    public <ParametersT extends o1, SerializationT extends u0> boolean g(ParametersT parameters, Class<SerializationT> serializationClass) {
        return this.f85929a.get().h(parameters, serializationClass);
    }

    public <SerializationT extends u0> x0 h(SerializationT serializedKey, @tb.h w1 access) throws GeneralSecurityException {
        return this.f85929a.get().i(serializedKey, access);
    }

    public x0 i(q0 protoKeySerialization, @tb.h w1 access) throws GeneralSecurityException {
        return !d(protoKeySerialization) ? new s(protoKeySerialization, access) : h(protoKeySerialization, access);
    }

    public <SerializationT extends u0> o1 j(SerializationT serializedParameters) throws GeneralSecurityException {
        return this.f85929a.get().j(serializedParameters);
    }

    public o1 k(r0 protoParametersSerialization) throws GeneralSecurityException {
        return !e(protoParametersSerialization) ? new t(protoParametersSerialization) : j(protoParametersSerialization);
    }

    public synchronized <SerializationT extends u0> void l(m<SerializationT> parser) throws GeneralSecurityException {
        v0.b bVar = new v0.b(this.f85929a.get());
        bVar.f(parser);
        this.f85929a.set(bVar.e());
    }

    public synchronized <KeyT extends x0, SerializationT extends u0> void m(n<KeyT, SerializationT> serializer) throws GeneralSecurityException {
        v0.b bVar = new v0.b(this.f85929a.get());
        bVar.g(serializer);
        this.f85929a.set(bVar.e());
    }

    public synchronized <SerializationT extends u0> void n(h0<SerializationT> parser) throws GeneralSecurityException {
        v0.b bVar = new v0.b(this.f85929a.get());
        bVar.h(parser);
        this.f85929a.set(bVar.e());
    }

    public synchronized <ParametersT extends o1, SerializationT extends u0> void o(i0<ParametersT, SerializationT> serializer) throws GeneralSecurityException {
        v0.b bVar = new v0.b(this.f85929a.get());
        bVar.i(serializer);
        this.f85929a.set(bVar.e());
    }

    public <KeyT extends x0, SerializationT extends u0> SerializationT p(KeyT keyt, Class<SerializationT> cls, @tb.h w1 w1Var) throws GeneralSecurityException {
        return (SerializationT) this.f85929a.get().k(keyt, cls, w1Var);
    }

    public <ParametersT extends o1, SerializationT extends u0> SerializationT q(ParametersT parameterst, Class<SerializationT> cls) throws GeneralSecurityException {
        return (SerializationT) this.f85929a.get().l(parameterst, cls);
    }
}