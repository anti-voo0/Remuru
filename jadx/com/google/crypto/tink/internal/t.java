package com.google.crypto.tink.internal;

import com.google.crypto.tink.o1;
import com.google.crypto.tink.proto.e6;
import java.util.Objects;

/* JADX INFO: compiled from: LegacyProtoParameters.java */
/* JADX INFO: loaded from: classes5.dex */
@y5.j
public final class t extends o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r0 f86036a;

    /* JADX INFO: compiled from: LegacyProtoParameters.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f86037a;

        static {
            int[] iArr = new int[e6.values().length];
            f86037a = iArr;
            try {
                iArr[e6.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f86037a[e6.LEGACY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f86037a[e6.RAW.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f86037a[e6.CRUNCHY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public t(r0 serialization) {
        this.f86036a = serialization;
    }

    private static String c(e6 outputPrefixType) {
        int i10 = a.f86037a[outputPrefixType.ordinal()];
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? "UNKNOWN" : "CRUNCHY" : "RAW" : "LEGACY" : "TINK";
    }

    @Override // com.google.crypto.tink.o1
    public boolean a() {
        return this.f86036a.e().e0() != e6.RAW;
    }

    public r0 b() {
        return this.f86036a;
    }

    public boolean equals(Object o10) {
        if (!(o10 instanceof t)) {
            return false;
        }
        r0 r0Var = ((t) o10).f86036a;
        return this.f86036a.e().e0().equals(r0Var.e().e0()) && this.f86036a.e().r().equals(r0Var.e().r()) && this.f86036a.e().getValue().equals(r0Var.e().getValue());
    }

    public int hashCode() {
        return Objects.hash(this.f86036a.e(), this.f86036a.a());
    }

    public String toString() {
        return String.format("(typeUrl=%s, outputPrefixType=%s)", this.f86036a.e().r(), c(this.f86036a.e().e0()));
    }
}