package com.google.android.libraries.places.widget.internal.placedetails;

import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class zzcd implements Function0 {
    static final /* synthetic */ zzcd zza = new zzcd();

    private /* synthetic */ zzcd() {
    }

    @Override // kotlin.jvm.functions.Function0
    public final /* synthetic */ Object invoke() {
        int i10 = zzci.zza;
        return new SimpleDateFormat("MMMM yyyy", Locale.getDefault());
    }
}