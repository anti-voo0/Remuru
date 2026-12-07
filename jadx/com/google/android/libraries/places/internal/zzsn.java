package com.google.android.libraries.places.internal;

import androidx.media3.common.util.q1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.k;
import kotlinx.coroutines.flow.p;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzsn {
    @l
    public static final i zza(@l i iVar, int i10, @l Function2 f10) {
        Intrinsics.p(iVar, "<this>");
        Intrinsics.p(f10, "f");
        if (i10 > 0) {
            return i10 == 1 ? new zzsg(iVar, f10) : new zzsj(p.d(k.v(new zzsm(iVar, f10, null)), i10 - 2, null, 2, null));
        }
        throw new IllegalArgumentException(q1.a(new StringBuilder(String.valueOf(i10).length() + 39), "concurrency must be at least 1 but was ", i10));
    }
}