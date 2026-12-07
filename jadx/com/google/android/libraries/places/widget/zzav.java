package com.google.android.libraries.places.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.places.R;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzav extends RecyclerView.o {
    final /* synthetic */ PlaceSearchFragment zza;

    zzav(PlaceSearchFragment placeSearchFragment) {
        this.zza = placeSearchFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.a0 state) {
        Intrinsics.p(outRect, "outRect");
        Intrinsics.p(view, "view");
        Intrinsics.p(parent, "parent");
        Intrinsics.p(state, "state");
        int layoutDirection = parent.getLayoutDirection();
        int iW0 = parent.w0(view);
        int iD = state.d() - 1;
        boolean z10 = true;
        boolean z11 = layoutDirection == 1;
        if (iW0 == iD) {
            if (z11) {
            }
            outRect.set(0, 0, 0, 0);
        }
        z10 = z11;
        if (iW0 != 0 || !z10) {
            PlaceSearchFragment placeSearchFragment = this.zza;
            Context contextRequireContext = placeSearchFragment.requireContext();
            Intrinsics.o(contextRequireContext, "requireContext(...)");
            int iZzb = PlaceSearchFragment.zzb(placeSearchFragment);
            int[] PlacesMaterialThemeAttrs = R.styleable.PlacesMaterialThemeAttrs;
            Intrinsics.o(PlacesMaterialThemeAttrs, "PlacesMaterialThemeAttrs");
            TypedArray typedArrayObtainStyledAttributes = contextRequireContext.obtainStyledAttributes(iZzb, PlacesMaterialThemeAttrs);
            outRect.set(0, 0, (int) typedArrayObtainStyledAttributes.getDimension(R.styleable.PlacesMaterialThemeAttrs_placesSpacingMedium, placeSearchFragment.requireContext().getResources().getDimensionPixelSize(R.dimen.gmp_sys_measurement_spacing_medium)), 0);
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        outRect.set(0, 0, 0, 0);
    }
}