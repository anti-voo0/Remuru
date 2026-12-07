package com.google.android.libraries.places.widget.internal.photoviewer;

import androidx.viewpager2.widget.ViewPager2;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzy extends ViewPager2.j {
    final /* synthetic */ PlacesLightboxActivity zza;

    zzy(PlacesLightboxActivity placesLightboxActivity) {
        this.zza = placesLightboxActivity;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.j
    public final void onPageSelected(int i10) {
        PlacesLightboxActivity placesLightboxActivity = this.zza;
        PlacesLightboxActivity.access$updateUI(placesLightboxActivity, i10);
        if (i10 != PlacesLightboxActivity.access$getPreviousPhotoIndex$p(placesLightboxActivity)) {
            PlacesLightboxActivity.access$setNumberOfPhotosShownInGallery$p(placesLightboxActivity, PlacesLightboxActivity.access$getNumberOfPhotosShownInGallery$p(placesLightboxActivity) + 1);
            PlacesLightboxActivity.access$setPreviousPhotoIndex$p(placesLightboxActivity, i10);
        }
    }
}