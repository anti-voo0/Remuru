package com.google.crypto.tink.internal;

import com.google.crypto.tink.b1;
import com.google.crypto.tink.o1;
import com.google.crypto.tink.proto.e6;
import com.google.crypto.tink.proto.m5;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: KeyTemplateProtoConverter.java */
/* JADX INFO: loaded from: classes5.dex */
public final class p {

    /* JADX INFO: compiled from: KeyTemplateProtoConverter.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86016a;

        static {
            int[] iArr = new int[e6.values().length];
            f86016a = iArr;
            try {
                iArr[e6.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86016a[e6.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86016a[e6.RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86016a[e6.CRUNCHY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private p() {
    }

    public static b1.b a(b1 t10) throws GeneralSecurityException {
        return b(d(t10).e0());
    }

    public static b1.b b(e6 outputPrefixType) throws GeneralSecurityException {
        int i10 = a.f86016a[outputPrefixType.ordinal()];
        if (i10 == 1) {
            return b1.b.TINK;
        }
        if (i10 == 2) {
            return b1.b.LEGACY;
        }
        if (i10 == 3) {
            return b1.b.RAW;
        }
        if (i10 == 4) {
            return b1.b.CRUNCHY;
        }
        throw new GeneralSecurityException("Unknown output prefix type");
    }

    public static byte[] c(b1 keyTemplate) throws GeneralSecurityException {
        return d(keyTemplate).o0();
    }

    public static m5 d(b1 keyTemplate) throws GeneralSecurityException {
        o1 o1VarI = keyTemplate.i();
        return o1VarI instanceof t ? ((t) o1VarI).b().e() : ((r0) f0.c().q(o1VarI, r0.class)).e();
    }
}