package com.google.android.libraries.places.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.widget.model.AttributionPosition;
import com.google.android.libraries.places.widget.model.Orientation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaw extends RecyclerView.s {
    final /* synthetic */ PlaceSearchFragment zza;

    zzaw(PlaceSearchFragment placeSearchFragment) {
        this.zza = placeSearchFragment;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.s
    public final void onScrolled(RecyclerView recyclerView, int i10, int i11) {
        View viewFindViewById;
        Intrinsics.p(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i10, i11);
        if (!recyclerView.canScrollVertically(1)) {
            View viewFindViewById2 = this.zza.requireView().findViewById(R.id.place_search_border_bottom);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setVisibility(8);
                return;
            }
            return;
        }
        PlaceSearchFragment placeSearchFragment = this.zza;
        Orientation orientationZzc = PlaceSearchFragment.zzc(placeSearchFragment);
        if (orientationZzc == null) {
            Intrinsics.S("orientation");
            throw null;
        }
        if (orientationZzc == Orientation.VERTICAL && placeSearchFragment.zza() == AttributionPosition.BOTTOM && (viewFindViewById = placeSearchFragment.requireView().findViewById(R.id.place_search_border_bottom)) != null) {
            viewFindViewById.setVisibility(0);
        }
    }
}