package com.google.crypto.tink.internal;

import com.google.crypto.tink.o1;
import com.google.crypto.tink.w1;
import com.google.crypto.tink.x0;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: SerializationRegistry.java */
/* JADX INFO: loaded from: classes5.dex */
public final class v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<d, n<?, ?>> f86042a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<c, m<?>> f86043b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Map<d, i0<?, ?>> f86044c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Map<c, h0<?>> f86045d;

    /* JADX INFO: compiled from: SerializationRegistry.java */
    private static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<? extends u0> f86050a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final x5.a f86051b;

        public boolean equals(Object o10) {
            if (!(o10 instanceof c)) {
                return false;
            }
            c cVar = (c) o10;
            return cVar.f86050a.equals(this.f86050a) && cVar.f86051b.equals(this.f86051b);
        }

        public int hashCode() {
            return Objects.hash(this.f86050a, this.f86051b);
        }

        public String toString() {
            return this.f86050a.getSimpleName() + ", object identifier: " + this.f86051b;
        }

        private c(Class<? extends u0> keySerializationClass, x5.a serializationIdentifier) {
            this.f86050a = keySerializationClass;
            this.f86051b = serializationIdentifier;
        }
    }

    /* JADX INFO: compiled from: SerializationRegistry.java */
    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<?> f86052a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<? extends u0> f86053b;

        public boolean equals(Object o10) {
            if (!(o10 instanceof d)) {
                return false;
            }
            d dVar = (d) o10;
            return dVar.f86052a.equals(this.f86052a) && dVar.f86053b.equals(this.f86053b);
        }

        public int hashCode() {
            return Objects.hash(this.f86052a, this.f86053b);
        }

        public String toString() {
            return this.f86052a.getSimpleName() + " with serialization type: " + this.f86053b.getSimpleName();
        }

        private d(Class<?> keyClass, Class<? extends u0> keySerializationClass) {
            this.f86052a = keyClass;
            this.f86053b = keySerializationClass;
        }
    }

    public <SerializationT extends u0> boolean e(SerializationT serializedKey) {
        return this.f86043b.containsKey(new c(serializedKey.getClass(), serializedKey.a()));
    }

    public <SerializationT extends u0> boolean f(SerializationT serializedParameters) {
        return this.f86045d.containsKey(new c(serializedParameters.getClass(), serializedParameters.a()));
    }

    public <KeyT extends x0, SerializationT extends u0> boolean g(KeyT key, Class<SerializationT> serializationClass) {
        return this.f86042a.containsKey(new d(key.getClass(), serializationClass));
    }

    public <ParametersT extends o1, SerializationT extends u0> boolean h(ParametersT parameters, Class<SerializationT> serializationClass) {
        return this.f86044c.containsKey(new d(parameters.getClass(), serializationClass));
    }

    public <SerializationT extends u0> x0 i(SerializationT serializedKey, @tb.h w1 access) throws GeneralSecurityException {
        c cVar = new c(serializedKey.getClass(), serializedKey.a());
        if (this.f86043b.containsKey(cVar)) {
            return this.f86043b.get(cVar).d(serializedKey, access);
        }
        throw new GeneralSecurityException("No Key Parser for requested key type " + cVar + " available");
    }

    public <SerializationT extends u0> o1 j(SerializationT serializedParameters) throws GeneralSecurityException {
        c cVar = new c(serializedParameters.getClass(), serializedParameters.a());
        if (this.f86045d.containsKey(cVar)) {
            return this.f86045d.get(cVar).d(serializedParameters);
        }
        throw new GeneralSecurityException("No Parameters Parser for requested key type " + cVar + " available");
    }

    public <KeyT extends x0, SerializationT extends u0> SerializationT k(KeyT keyt, Class<SerializationT> cls, @tb.h w1 w1Var) throws GeneralSecurityException {
        d dVar = new d(keyt.getClass(), cls);
        if (this.f86042a.containsKey(dVar)) {
            return (SerializationT) this.f86042a.get(dVar).d(keyt, w1Var);
        }
        throw new GeneralSecurityException("No Key serializer for " + dVar + " available");
    }

    public <ParametersT extends o1, SerializationT extends u0> SerializationT l(ParametersT parameterst, Class<SerializationT> cls) throws GeneralSecurityException {
        d dVar = new d(parameterst.getClass(), cls);
        if (this.f86044c.containsKey(dVar)) {
            return (SerializationT) this.f86044c.get(dVar).d(parameterst);
        }
        throw new GeneralSecurityException("No Key Format serializer for " + dVar + " available");
    }

    private v0(b builder) {
        this.f86042a = new HashMap(builder.f86046a);
        this.f86043b = new HashMap(builder.f86047b);
        this.f86044c = new HashMap(builder.f86048c);
        this.f86045d = new HashMap(builder.f86049d);
    }

    /* JADX INFO: compiled from: SerializationRegistry.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<d, n<?, ?>> f86046a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<c, m<?>> f86047b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Map<d, i0<?, ?>> f86048c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Map<c, h0<?>> f86049d;

        public b() {
            this.f86046a = new HashMap();
            this.f86047b = new HashMap();
            this.f86048c = new HashMap();
            this.f86049d = new HashMap();
        }

        public v0 e() {
            return new v0(this);
        }

        @y5.a
        public <SerializationT extends u0> b f(m<SerializationT> parser) throws GeneralSecurityException {
            c cVar = new c(parser.c(), parser.b());
            if (!this.f86047b.containsKey(cVar)) {
                this.f86047b.put(cVar, parser);
                return this;
            }
            m<?> mVar = this.f86047b.get(cVar);
            if (mVar.equals(parser) && parser.equals(mVar)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + cVar);
        }

        @y5.a
        public <KeyT extends x0, SerializationT extends u0> b g(n<KeyT, SerializationT> serializer) throws GeneralSecurityException {
            d dVar = new d(serializer.b(), serializer.c());
            if (!this.f86046a.containsKey(dVar)) {
                this.f86046a.put(dVar, serializer);
                return this;
            }
            n<?, ?> nVar = this.f86046a.get(dVar);
            if (nVar.equals(serializer) && serializer.equals(nVar)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + dVar);
        }

        @y5.a
        public <SerializationT extends u0> b h(h0<SerializationT> parser) throws GeneralSecurityException {
            c cVar = new c(parser.c(), parser.b());
            if (!this.f86049d.containsKey(cVar)) {
                this.f86049d.put(cVar, parser);
                return this;
            }
            h0<?> h0Var = this.f86049d.get(cVar);
            if (h0Var.equals(parser) && parser.equals(h0Var)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: " + cVar);
        }

        @y5.a
        public <ParametersT extends o1, SerializationT extends u0> b i(i0<ParametersT, SerializationT> serializer) throws GeneralSecurityException {
            d dVar = new d(serializer.b(), serializer.c());
            if (!this.f86048c.containsKey(dVar)) {
                this.f86048c.put(dVar, serializer);
                return this;
            }
            i0<?, ?> i0Var = this.f86048c.get(dVar);
            if (i0Var.equals(serializer) && serializer.equals(i0Var)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: " + dVar);
        }

        public b(v0 registry) {
            this.f86046a = new HashMap(registry.f86042a);
            this.f86047b = new HashMap(registry.f86043b);
            this.f86048c = new HashMap(registry.f86044c);
            this.f86049d = new HashMap(registry.f86045d);
        }
    }
}