package com.google.android.libraries.places.widget.internal.placedetails;

import android.content.Context;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbc {
    @l
    public static final zzbd zza(boolean z10, @l List fieldsToLoad, @l Context context) {
        Intrinsics.p(fieldsToLoad, "fieldsToLoad");
        Intrinsics.p(context, "context");
        float f10 = context.getResources().getDisplayMetrics().density;
        int i10 = (int) (context.getResources().getConfiguration().screenWidthDp * f10);
        int i11 = (int) (context.getResources().getConfiguration().screenHeightDp * f10);
        return new zzbd(z10, fieldsToLoad, Math.min(i10, i11), Math.max(i10, i11));
    }
}