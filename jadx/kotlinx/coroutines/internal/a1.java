package kotlinx.coroutines.internal;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"kotlinx/coroutines/internal/b1", "kotlinx/coroutines/internal/c1"}, d2 = {}, k = 4, mv = {2, 0, 0}, xi = 48)
public final class a1 {
    public static final int a() {
        return b1.a();
    }

    public static final int b(@qd.l String str, int i10, int i11, int i12) {
        return c1.a(str, i10, i11, i12);
    }

    public static final long c(@qd.l String str, long j10, long j11, long j12) {
        return c1.b(str, j10, j11, j12);
    }

    @qd.m
    public static final String d(@qd.l String str) {
        return b1.b(str);
    }

    @qd.l
    public static final String e(@qd.l String str, @qd.l String str2) {
        String strB = b1.b(str);
        return strB == null ? str2 : strB;
    }

    public static final boolean f(@qd.l String str, boolean z10) {
        return c1.d(str, z10);
    }
}