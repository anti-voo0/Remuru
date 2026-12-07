package com.google.crypto.tink.internal;

import java.lang.Enum;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: EnumTypeProtoConverter.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class h<E extends Enum<E>, O> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<E, O> f85945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<O, E> f85946b;

    /* JADX INFO: compiled from: EnumTypeProtoConverter.java */
    public static final class b<E extends Enum<E>, O> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Map<E, O> f85947a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Map<O, E> f85948b;

        @y5.a
        public b<E, O> a(E protoEnum, O objectEnum) {
            this.f85947a.put(protoEnum, objectEnum);
            this.f85948b.put(objectEnum, protoEnum);
            return this;
        }

        public h<E, O> b() {
            return new h<>(Collections.unmodifiableMap(this.f85947a), Collections.unmodifiableMap(this.f85948b));
        }

        private b() {
            this.f85947a = new HashMap();
            this.f85948b = new HashMap();
        }
    }

    public static <E extends Enum<E>, O> b<E, O> a() {
        return new b<>();
    }

    public O b(E protoEnum) throws GeneralSecurityException {
        O o10 = this.f85945a.get(protoEnum);
        if (o10 != null) {
            return o10;
        }
        throw new GeneralSecurityException("Unable to convert proto enum: " + protoEnum);
    }

    public E c(O objectEnum) throws GeneralSecurityException {
        E e10 = this.f85946b.get(objectEnum);
        if (e10 != null) {
            return e10;
        }
        throw new GeneralSecurityException(androidx.compose.runtime.d0.a("Unable to convert object enum: ", objectEnum));
    }

    private h(Map<E, O> fromProtoEnumMap, Map<O, E> toProtoEnumMap) {
        this.f85945a = fromProtoEnumMap;
        this.f85946b = toProtoEnumMap;
    }
}