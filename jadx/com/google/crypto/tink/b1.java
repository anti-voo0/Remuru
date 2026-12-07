package com.google.crypto.tink;

import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.m5;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: KeyTemplate.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class b1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @tb.h
    private final m5 f85568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @tb.h
    private final o1 f85569b;

    /* JADX INFO: compiled from: KeyTemplate.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f85570a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f85571b;

        static {
            int[] iArr = new int[b.values().length];
            f85571b = iArr;
            try {
                iArr[b.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f85571b[b.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f85571b[b.RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f85571b[b.CRUNCHY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[e6.values().length];
            f85570a = iArr2;
            try {
                iArr2[e6.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f85570a[e6.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f85570a[e6.RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f85570a[e6.CRUNCHY.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    /* JADX INFO: compiled from: KeyTemplate.java */
    public enum b {
        TINK,
        LEGACY,
        RAW,
        CRUNCHY
    }

    private b1(m5 kt) {
        this.f85568a = kt;
        this.f85569b = null;
    }

    @Deprecated
    public static b1 a(String typeUrl, byte[] value, b outputPrefixType) {
        m5.b bVarCa = m5.ca();
        bVarCa.v9(typeUrl);
        bVarCa.x9(com.google.crypto.tink.shaded.protobuf.u.w(value));
        bVarCa.t9(j(outputPrefixType));
        return new b1(bVarCa.build());
    }

    public static b1 b(o1 p10) throws GeneralSecurityException {
        return new b1(p10);
    }

    static b c(e6 outputPrefixType) {
        int i10 = a.f85570a[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return b.TINK;
        }
        if (i10 == 2) {
            return b.LEGACY;
        }
        if (i10 == 3) {
            return b.RAW;
        }
        if (i10 == 4) {
            return b.CRUNCHY;
        }
        throw new IllegalArgumentException("Unknown output prefix type");
    }

    static e6 j(b outputPrefixType) {
        int i10 = a.f85571b[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return e6.TINK;
        }
        if (i10 == 2) {
            return e6.LEGACY;
        }
        if (i10 == 3) {
            return e6.RAW;
        }
        if (i10 == 4) {
            return e6.CRUNCHY;
        }
        throw new IllegalArgumentException("Unknown output prefix type");
    }

    @Deprecated
    public b d() {
        return c(e().e0());
    }

    m5 e() {
        try {
            return f();
        } catch (GeneralSecurityException e10) {
            throw new TinkBugException("Parsing parameters failed in getProto(). You probably want to call some Tink register function for " + this.f85569b, e10);
        }
    }

    m5 f() throws GeneralSecurityException {
        m5 m5Var = this.f85568a;
        if (m5Var != null) {
            return m5Var;
        }
        o1 o1Var = this.f85569b;
        return o1Var instanceof com.google.crypto.tink.internal.t ? ((com.google.crypto.tink.internal.t) o1Var).b().e() : ((com.google.crypto.tink.internal.r0) com.google.crypto.tink.internal.f0.c().q(this.f85569b, com.google.crypto.tink.internal.r0.class)).e();
    }

    @Deprecated
    public String g() {
        return e().r();
    }

    @Deprecated
    public byte[] h() {
        return e().getValue().v0();
    }

    public o1 i() throws GeneralSecurityException {
        o1 o1Var = this.f85569b;
        return o1Var != null ? o1Var : a2.a(e().o0());
    }

    private b1(o1 parameters) {
        this.f85568a = null;
        this.f85569b = parameters;
    }
}