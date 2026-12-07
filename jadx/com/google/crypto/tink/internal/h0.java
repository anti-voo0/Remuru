package com.google.crypto.tink.internal;

import com.google.crypto.tink.internal.u0;
import com.google.crypto.tink.o1;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: ParametersParser.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class h0<SerializationT extends u0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x5.a f85949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<SerializationT> f85950b;

    /* JADX INFO: compiled from: ParametersParser.java */
    class a extends h0<SerializationT> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f85951c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(x5.a objectIdentifier, Class serializationClass, final b val$function) {
            super(objectIdentifier, serializationClass, null);
            this.f85951c = val$function;
        }

        @Override // com.google.crypto.tink.internal.h0
        public o1 d(SerializationT serialization) throws GeneralSecurityException {
            return this.f85951c.a(serialization);
        }
    }

    /* JADX INFO: compiled from: ParametersParser.java */
    public interface b<SerializationT extends u0> {
        o1 a(SerializationT serialization) throws GeneralSecurityException;
    }

    /* synthetic */ h0(x5.a aVar, Class cls, a aVar2) {
        this(aVar, cls);
    }

    public static <SerializationT extends u0> h0<SerializationT> a(b<SerializationT> function, x5.a objectIdentifier, Class<SerializationT> serializationClass) {
        return new a(objectIdentifier, serializationClass, function);
    }

    public final x5.a b() {
        return this.f85949a;
    }

    public final Class<SerializationT> c() {
        return this.f85950b;
    }

    public abstract o1 d(SerializationT serialization) throws GeneralSecurityException;

    private h0(x5.a objectIdentifier, Class<SerializationT> serializationClass) {
        this.f85949a = objectIdentifier;
        this.f85950b = serializationClass;
    }
}