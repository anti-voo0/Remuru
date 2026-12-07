package com.google.android.libraries.places.widget;

import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzah extends ViewPager2.j {
    final /* synthetic */ PlaceDetailsFragment zza;

    zzah(PlaceDetailsFragment placeDetailsFragment) {
        this.zza = placeDetailsFragment;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.j
    public final void onPageSelected(int i10) {
        super.onPageSelected(i10);
        PlaceDetailsFragment.zzc(this.zza);
    }
}