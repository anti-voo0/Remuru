package com.google.crypto.tink.internal;

import com.google.crypto.tink.internal.u0;
import com.google.crypto.tink.w1;
import com.google.crypto.tink.x0;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: KeyParser.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class m<SerializationT extends u0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final x5.a f85984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<SerializationT> f85985b;

    /* JADX INFO: compiled from: KeyParser.java */
    class a extends m<SerializationT> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f85986c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(x5.a objectIdentifier, Class serializationClass, final b val$function) {
            super(objectIdentifier, serializationClass, null);
            this.f85986c = val$function;
        }

        @Override // com.google.crypto.tink.internal.m
        public x0 d(SerializationT serialization, @tb.h w1 access) throws GeneralSecurityException {
            return this.f85986c.a(serialization, access);
        }
    }

    /* JADX INFO: compiled from: KeyParser.java */
    public interface b<SerializationT extends u0> {
        x0 a(SerializationT serialization, @tb.h w1 access) throws GeneralSecurityException;
    }

    /* synthetic */ m(x5.a aVar, Class cls, a aVar2) {
        this(aVar, cls);
    }

    public static <SerializationT extends u0> m<SerializationT> a(b<SerializationT> function, x5.a objectIdentifier, Class<SerializationT> serializationClass) {
        return new a(objectIdentifier, serializationClass, function);
    }

    public final x5.a b() {
        return this.f85984a;
    }

    public final Class<SerializationT> c() {
        return this.f85985b;
    }

    public abstract x0 d(SerializationT serialization, @tb.h w1 access) throws GeneralSecurityException;

    private m(x5.a objectIdentifier, Class<SerializationT> serializationClass) {
        this.f85984a = objectIdentifier;
        this.f85985b = serializationClass;
    }
}