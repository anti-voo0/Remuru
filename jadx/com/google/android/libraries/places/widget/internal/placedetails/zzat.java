package com.google.android.libraries.places.widget.internal.placedetails;

import android.app.Application;
import androidx.lifecycle.g2;
import androidx.lifecycle.k2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzat implements k2.c {
    final /* synthetic */ Application zza;

    zzat(Application application) {
        this.zza = application;
    }

    @Override // androidx.lifecycle.k2.c
    public final g2 create(Class modelClass) {
        Intrinsics.p(modelClass, "modelClass");
        return new zzbj(this.zza);
    }
}