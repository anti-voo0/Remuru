package com.google.crypto.tink.internal;

import androidx.datastore.preferences.protobuf.o1;
import com.google.crypto.tink.x0;
import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: PrimitiveRegistry.java */
/* JADX INFO: loaded from: classes5.dex */
public class m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<c, k0<?, ?>> f85987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, p0<?, ?>> f85988b;

    /* JADX INFO: compiled from: PrimitiveRegistry.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Class<?> f85991a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Class<?> f85992b;

        public boolean equals(Object o10) {
            if (!(o10 instanceof c)) {
                return false;
            }
            c cVar = (c) o10;
            return cVar.f85991a.equals(this.f85991a) && cVar.f85992b.equals(this.f85992b);
        }

        public int hashCode() {
            return Objects.hash(this.f85991a, this.f85992b);
        }

        public String toString() {
            return this.f85991a.getSimpleName() + " with primitive type: " + this.f85992b.getSimpleName();
        }

        private c(Class<?> keyClass, Class<?> primitiveClass) {
            this.f85991a = keyClass;
            this.f85992b = primitiveClass;
        }
    }

    public static b c() {
        return new b();
    }

    public static b d(m0 registry) {
        return new b();
    }

    public Class<?> e(Class<?> wrapperClassObject) throws GeneralSecurityException {
        if (this.f85988b.containsKey(wrapperClassObject)) {
            return this.f85988b.get(wrapperClassObject).a();
        }
        throw new GeneralSecurityException("No input primitive class for " + wrapperClassObject + " available");
    }

    public <KeyT extends x0, PrimitiveT> PrimitiveT f(KeyT keyt, Class<PrimitiveT> cls) throws GeneralSecurityException {
        c cVar = new c(keyt.getClass(), cls);
        if (this.f85987a.containsKey(cVar)) {
            return (PrimitiveT) this.f85987a.get(cVar).a(keyt);
        }
        throw new GeneralSecurityException("No PrimitiveConstructor for " + cVar + " available, see https://developers.google.com/tink/faq/registration_errors");
    }

    public <InputPrimitiveT, WrapperPrimitiveT> WrapperPrimitiveT g(n0<InputPrimitiveT> n0Var, Class<WrapperPrimitiveT> cls) throws GeneralSecurityException {
        if (!this.f85988b.containsKey(cls)) {
            throw new GeneralSecurityException(o1.a("No wrapper found for ", cls));
        }
        p0<?, ?> p0Var = this.f85988b.get(cls);
        if (n0Var.i().equals(p0Var.a()) && p0Var.a().equals(n0Var.i())) {
            return (WrapperPrimitiveT) p0Var.c(n0Var);
        }
        throw new GeneralSecurityException("Input primitive type of the wrapper doesn't match the type of primitives in the provided PrimitiveSet");
    }

    /* JADX INFO: compiled from: PrimitiveRegistry.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Map<c, k0<?, ?>> f85989a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Map<Class<?>, p0<?, ?>> f85990b;

        public m0 c() {
            return new m0(this);
        }

        @y5.a
        public <KeyT extends x0, PrimitiveT> b d(k0<KeyT, PrimitiveT> primitiveConstructor) throws GeneralSecurityException {
            if (primitiveConstructor == null) {
                throw new NullPointerException("primitive constructor must be non-null");
            }
            c cVar = new c(primitiveConstructor.c(), primitiveConstructor.d());
            if (!this.f85989a.containsKey(cVar)) {
                this.f85989a.put(cVar, primitiveConstructor);
                return this;
            }
            k0<?, ?> k0Var = this.f85989a.get(cVar);
            if (k0Var.equals(primitiveConstructor) && primitiveConstructor.equals(k0Var)) {
                return this;
            }
            throw new GeneralSecurityException("Attempt to register non-equal PrimitiveConstructor object for already existing object of type: " + cVar);
        }

        @y5.a
        public <InputPrimitiveT, WrapperPrimitiveT> b e(p0<InputPrimitiveT, WrapperPrimitiveT> wrapper) throws GeneralSecurityException {
            if (wrapper == null) {
                throw new NullPointerException("wrapper must be non-null");
            }
            Class<WrapperPrimitiveT> clsB = wrapper.b();
            if (!this.f85990b.containsKey(clsB)) {
                this.f85990b.put(clsB, wrapper);
                return this;
            }
            p0<?, ?> p0Var = this.f85990b.get(clsB);
            if (p0Var.equals(wrapper) && wrapper.equals(p0Var)) {
                return this;
            }
            throw new GeneralSecurityException(o1.a("Attempt to register non-equal PrimitiveWrapper object or input class object for already existing object of type", clsB));
        }

        private b() {
            this.f85989a = new HashMap();
            this.f85990b = new HashMap();
        }

        private b(m0 registry) {
            this.f85989a = new HashMap(registry.f85987a);
            this.f85990b = new HashMap(registry.f85988b);
        }
    }

    private m0(b builder) {
        this.f85987a = new HashMap(builder.f85989a);
        this.f85988b = new HashMap(builder.f85990b);
    }
}