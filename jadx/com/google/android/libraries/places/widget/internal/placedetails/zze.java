package com.google.android.libraries.places.widget.internal.placedetails;

import androidx.recyclerview.widget.GridLayoutManager;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zze extends GridLayoutManager.b {
    final /* synthetic */ zzl zza;

    zze(zzl zzlVar) {
        this.zza = zzlVar;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager.b
    public final int getSpanSize(int i10) {
        return this.zza.getItemViewType(i10) != 0 ? 1 : 2;
    }
}