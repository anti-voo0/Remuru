package com.google.crypto.tink.internal;

import com.google.crypto.tink.internal.u0;
import com.google.crypto.tink.w1;
import com.google.crypto.tink.x0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: KeySerializer.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class n<KeyT extends x0, SerializationT extends u0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<KeyT> f85993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<SerializationT> f85994b;

    /* JADX INFO: compiled from: KeySerializer.java */
    class a extends n<KeyT, SerializationT> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f85995c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Class keyClass, Class serializationClass, final b val$function) {
            super(keyClass, serializationClass, null);
            this.f85995c = val$function;
        }

        @Override // com.google.crypto.tink.internal.n
        public SerializationT d(KeyT keyt, @tb.h w1 w1Var) throws GeneralSecurityException {
            return (SerializationT) this.f85995c.a(keyt, w1Var);
        }
    }

    /* JADX INFO: compiled from: KeySerializer.java */
    public interface b<KeyT extends x0, SerializationT extends u0> {
        SerializationT a(KeyT key, @tb.h w1 access) throws GeneralSecurityException;
    }

    /* synthetic */ n(Class cls, Class cls2, a aVar) {
        this(cls, cls2);
    }

    public static <KeyT extends x0, SerializationT extends u0> n<KeyT, SerializationT> a(b<KeyT, SerializationT> function, Class<KeyT> keyClass, Class<SerializationT> serializationClass) {
        return new a(keyClass, serializationClass, function);
    }

    public Class<KeyT> b() {
        return this.f85993a;
    }

    public Class<SerializationT> c() {
        return this.f85994b;
    }

    public abstract SerializationT d(KeyT key, @tb.h w1 access) throws GeneralSecurityException;

    private n(Class<KeyT> keyClass, Class<SerializationT> serializationClass) {
        this.f85993a = keyClass;
        this.f85994b = serializationClass;
    }
}