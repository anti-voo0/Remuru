package com.google.crypto.tink.internal;

import com.google.crypto.tink.proto.l5;
import com.google.crypto.tink.tinkkey.b;

/* JADX INFO: compiled from: KeyStatusTypeProtoConverter.java */
/* JADX INFO: loaded from: classes5.dex */
public final class o {

    /* JADX INFO: compiled from: KeyStatusTypeProtoConverter.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86014a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f86015b;

        static {
            int[] iArr = new int[b.a.values().length];
            f86015b = iArr;
            try {
                iArr[b.a.ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86015b[b.a.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86015b[b.a.DESTROYED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[l5.values().length];
            f86014a = iArr2;
            try {
                iArr2[l5.ENABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f86014a[l5.DISABLED.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f86014a[l5.DESTROYED.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    private o() {
    }

    public static b.a a(l5 keyStatusTypeProto) {
        int i10 = a.f86014a[keyStatusTypeProto.ordinal()];
        if (i10 == 1) {
            return b.a.ENABLED;
        }
        if (i10 == 2) {
            return b.a.DISABLED;
        }
        if (i10 == 3) {
            return b.a.DESTROYED;
        }
        throw new IllegalArgumentException("Unknown key status type.");
    }

    public static l5 b(b.a status) {
        int i10 = a.f86015b[status.ordinal()];
        if (i10 == 1) {
            return l5.ENABLED;
        }
        if (i10 == 2) {
            return l5.DISABLED;
        }
        if (i10 == 3) {
            return l5.DESTROYED;
        }
        throw new IllegalArgumentException("Unknown key status type.");
    }
}