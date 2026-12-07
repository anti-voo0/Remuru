package com.google.android.libraries.places.widget.internal.placedetails;

import kotlin.ranges.OpenEndRange;
import kotlin.ranges.RangesKt;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbr {
    @l
    public static final zzbs zza(double d10) {
        int i10 = (int) d10;
        if (i10 <= 0 || i10 >= 5) {
            return i10 == 5 ? new zzbs(5, false) : new zzbs(0, false);
        }
        OpenEndRange openEndRangeG = RangesKt.g(0.0d, 0.25d);
        Double dValueOf = Double.valueOf(d10 - ((double) i10));
        return openEndRangeG.b(dValueOf) ? new zzbs(i10, false) : RangesKt.g(0.25d, 0.75d).b(dValueOf) ? new zzbs(i10, true) : new zzbs(i10 + 1, false);
    }
}