package com.google.android.libraries.places.internal;

import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@JvmName(name = "-SegmentedByteString")
public final class zzcfq {
    public static final int zza(@l zzcfh zzcfhVar, int i10) {
        int i11;
        Intrinsics.p(zzcfhVar, "<this>");
        int[] iArrZzr = zzcfhVar.zzr();
        int length = zzcfhVar.zzq().length;
        Intrinsics.p(iArrZzr, "<this>");
        int i12 = length - 1;
        int i13 = 0;
        while (true) {
            if (i13 <= i12) {
                int i14 = i10 + 1;
                i11 = (i13 + i12) >>> 1;
                int i15 = iArrZzr[i11];
                if (i15 >= i14) {
                    if (i15 <= i14) {
                        break;
                    }
                    i12 = i11 - 1;
                } else {
                    i13 = i11 + 1;
                }
            } else {
                i11 = (-i13) - 1;
                break;
            }
        }
        return i11 >= 0 ? i11 : ~i11;
    }
}