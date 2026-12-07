package com.google.android.libraries.places.widget.internal.placedetails;

import android.content.Context;
import android.os.Bundle;
import androidx.annotation.h1;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.d0;
import androidx.viewpager2.adapter.a;
import com.google.android.libraries.places.api.model.Place;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.builders.ListBuilder;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzck extends a {
    private final boolean zza;

    @l
    private final Place zzb;
    private final int zzc;

    @l
    private final List zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzck(@l FragmentManager fragmentManager, @l d0 lifecycle, @l Context context, boolean z10, boolean z11, @l Place place, @h1 int i10) {
        super(fragmentManager, lifecycle);
        Intrinsics.p(fragmentManager, "fragmentManager");
        Intrinsics.p(lifecycle, "lifecycle");
        Intrinsics.p(context, "context");
        Intrinsics.p(place, "place");
        this.zza = z11;
        this.zzb = place;
        this.zzc = i10;
        List listJ = CollectionsKt.j();
        if (zzcj.zzk(place, context, z11)) {
            ((ListBuilder) listJ).add(1);
        }
        List reviews = place.getReviews();
        if (reviews != null && !reviews.isEmpty()) {
            ((ListBuilder) listJ).add(2);
        }
        if (z10 && (zzcj.zza(place) || zzcj.zzb(place) || zzcj.zzc(place) || zzcj.zzd(place) || zzcj.zze(place) || zzcj.zzf(place) || zzcj.zzg(place) || zzcj.zzh(place) || zzcj.zzi(place) || zzcj.zzj(place))) {
            ((ListBuilder) listJ).add(3);
        }
        this.zzd = CollectionsKt.b(listJ);
    }

    @Override // androidx.viewpager2.adapter.a
    @l
    public final Fragment createFragment(int i10) {
        int itemViewType = getItemViewType(i10);
        if (itemViewType == 1) {
            int i11 = this.zzc;
            boolean z10 = this.zza;
            zzao zzaoVar = new zzao();
            Bundle bundle = new Bundle();
            bundle.putInt("arg-theme-res-id", i11);
            bundle.putBoolean("arg-opening-hours-requested", z10);
            zzaoVar.setArguments(bundle);
            return zzaoVar;
        }
        if (itemViewType == 2) {
            int i12 = this.zzc;
            zzby zzbyVar = new zzby();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("arg-theme-res-id", i12);
            zzbyVar.setArguments(bundle2);
            return zzbyVar;
        }
        if (itemViewType != 3) {
            throw new IllegalStateException("Invalid tab type.");
        }
        int i13 = this.zzc;
        zzf zzfVar = new zzf();
        Bundle bundle3 = new Bundle();
        bundle3.putInt("arg-theme-res-id", i13);
        zzfVar.setArguments(bundle3);
        return zzfVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final int getItemCount() {
        return this.zzd.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final int getItemViewType(int i10) {
        return ((Number) this.zzd.get(i10)).intValue();
    }
}