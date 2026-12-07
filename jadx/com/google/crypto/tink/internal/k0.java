package com.google.crypto.tink.internal;

import com.google.crypto.tink.x0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: PrimitiveConstructor.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class k0<KeyT extends x0, PrimitiveT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<KeyT> f85976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<PrimitiveT> f85977b;

    /* JADX INFO: compiled from: PrimitiveConstructor.java */
    class a extends k0<KeyT, PrimitiveT> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f85978c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Class keyClass, Class primitiveClass, final b val$function) {
            super(keyClass, primitiveClass, null);
            this.f85978c = val$function;
        }

        @Override // com.google.crypto.tink.internal.k0
        public PrimitiveT a(KeyT keyt) throws GeneralSecurityException {
            return (PrimitiveT) this.f85978c.a(keyt);
        }
    }

    /* JADX INFO: compiled from: PrimitiveConstructor.java */
    public interface b<KeyT extends x0, PrimitiveT> {
        PrimitiveT a(KeyT key) throws GeneralSecurityException;
    }

    /* synthetic */ k0(Class cls, Class cls2, a aVar) {
        this(cls, cls2);
    }

    public static <KeyT extends x0, PrimitiveT> k0<KeyT, PrimitiveT> b(b<KeyT, PrimitiveT> function, Class<KeyT> keyClass, Class<PrimitiveT> primitiveClass) {
        return new a(keyClass, primitiveClass, function);
    }

    public abstract PrimitiveT a(KeyT key) throws GeneralSecurityException;

    public Class<KeyT> c() {
        return this.f85976a;
    }

    public Class<PrimitiveT> d() {
        return this.f85977b;
    }

    private k0(Class<KeyT> keyClass, Class<PrimitiveT> primitiveClass) {
        this.f85976a = keyClass;
        this.f85977b = primitiveClass;
    }
}