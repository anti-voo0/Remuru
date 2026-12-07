package com.google.crypto.tink.internal;

import com.google.crypto.tink.internal.u0;
import com.google.crypto.tink.o1;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: ParametersSerializer.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class i0<ParametersT extends o1, SerializationT extends u0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class<ParametersT> f85960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class<SerializationT> f85961b;

    /* JADX INFO: compiled from: ParametersSerializer.java */
    class a extends i0<ParametersT, SerializationT> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ b f85962c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Class parametersClass, Class serializationClass, final b val$function) {
            super(parametersClass, serializationClass, null);
            this.f85962c = val$function;
        }

        @Override // com.google.crypto.tink.internal.i0
        public SerializationT d(ParametersT parameterst) throws GeneralSecurityException {
            return (SerializationT) this.f85962c.a(parameterst);
        }
    }

    /* JADX INFO: compiled from: ParametersSerializer.java */
    public interface b<ParametersT extends o1, SerializationT extends u0> {
        SerializationT a(ParametersT key) throws GeneralSecurityException;
    }

    /* synthetic */ i0(Class cls, Class cls2, a aVar) {
        this(cls, cls2);
    }

    public static <ParametersT extends o1, SerializationT extends u0> i0<ParametersT, SerializationT> a(b<ParametersT, SerializationT> function, Class<ParametersT> parametersClass, Class<SerializationT> serializationClass) {
        return new a(parametersClass, serializationClass, function);
    }

    public Class<ParametersT> b() {
        return this.f85960a;
    }

    public Class<SerializationT> c() {
        return this.f85961b;
    }

    public abstract SerializationT d(ParametersT parameters) throws GeneralSecurityException;

    private i0(Class<ParametersT> parametersClass, Class<SerializationT> serializationClass) {
        this.f85960a = parametersClass;
        this.f85961b = serializationClass;
    }
}