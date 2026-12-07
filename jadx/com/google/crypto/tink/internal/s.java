package com.google.crypto.tink.internal;

import com.google.crypto.tink.o1;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.j5;
import com.google.crypto.tink.w1;
import com.google.crypto.tink.x0;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.util.Objects;

/* JADX INFO: compiled from: LegacyProtoKey.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class s extends x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final q0 f86029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x5.a f86030b;

    /* JADX INFO: compiled from: LegacyProtoKey.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86031a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f86032b;

        static {
            int[] iArr = new int[j5.c.values().length];
            f86032b = iArr;
            try {
                iArr[j5.c.SYMMETRIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86032b[j5.c.ASYMMETRIC_PRIVATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[e6.values().length];
            f86031a = iArr2;
            try {
                iArr2[e6.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86031a[e6.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86031a[e6.RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86031a[e6.CRUNCHY.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: compiled from: LegacyProtoKey.java */
    @y5.j
    private static class b extends o1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f86033a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final e6 f86034b;

        /* synthetic */ b(String str, e6 e6Var, a aVar) {
            this(str, e6Var);
        }

        private static String b(e6 outputPrefixType) {
            int i10 = a.f86031a[outputPrefixType.ordinal()];
            return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? "UNKNOWN" : "CRUNCHY" : "RAW" : "LEGACY" : "TINK";
        }

        @Override // com.google.crypto.tink.o1
        public boolean a() {
            return this.f86034b != e6.RAW;
        }

        public String toString() {
            return String.format("(typeUrl=%s, outputPrefixType=%s)", this.f86033a, b(this.f86034b));
        }

        private b(String typeUrl, e6 outputPrefixType) {
            this.f86033a = typeUrl;
            this.f86034b = outputPrefixType;
        }
    }

    public s(q0 serialization, @tb.h w1 access) throws GeneralSecurityException {
        g(serialization, access);
        this.f86029a = serialization;
        this.f86030b = d(serialization);
    }

    private static x5.a d(q0 serialization) throws GeneralSecurityException {
        if (serialization.e().equals(e6.RAW)) {
            return x5.a.a(new byte[0]);
        }
        if (serialization.e().equals(e6.TINK)) {
            return g0.b(serialization.c().intValue());
        }
        if (serialization.e().equals(e6.LEGACY) || serialization.e().equals(e6.CRUNCHY)) {
            return g0.a(serialization.c().intValue());
        }
        throw new GeneralSecurityException("Unknown output prefix type");
    }

    private static void g(q0 protoKeySerialization, @tb.h w1 access) throws GeneralSecurityException {
        int i10 = a.f86032b[protoKeySerialization.d().ordinal()];
        if (i10 == 1 || i10 == 2) {
            w1.b(access);
        }
    }

    @Override // com.google.crypto.tink.x0
    public boolean a(x0 key) {
        if (!(key instanceof s)) {
            return false;
        }
        q0 q0Var = ((s) key).f86029a;
        if (q0Var.e().equals(this.f86029a.e()) && q0Var.d().equals(this.f86029a.d()) && q0Var.f().equals(this.f86029a.f()) && Objects.equals(q0Var.c(), this.f86029a.c())) {
            return MessageDigest.isEqual(this.f86029a.g().v0(), q0Var.g().v0());
        }
        return false;
    }

    @Override // com.google.crypto.tink.x0
    @tb.h
    public Integer b() {
        return this.f86029a.c();
    }

    @Override // com.google.crypto.tink.x0
    public o1 c() {
        return new b(this.f86029a.f(), this.f86029a.e(), null);
    }

    public x5.a e() {
        return this.f86030b;
    }

    public q0 f(@tb.h w1 access) throws GeneralSecurityException {
        g(this.f86029a, access);
        return this.f86029a;
    }
}