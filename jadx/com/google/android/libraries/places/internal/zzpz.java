package com.google.android.libraries.places.internal;

import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.h1;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.widget.model.Orientation;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.r0;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzpz extends RecyclerView.h {

    @l
    private final r0 zza;

    @l
    private final Orientation zzb;
    private final int zzc;
    private final int zzd;
    private final boolean zze;
    private final boolean zzf;

    @l
    private final List zzg;

    @m
    private final zzpp zzh;

    @l
    private final List zzi;

    @l
    private final Function1 zzj;

    @l
    private List zzk;

    public zzpz(@l r0 lifecycleScope, @l Orientation placeDetailsFragmentOrientation, @h1 int i10, int i11, boolean z10, boolean z11, @l List places, @m zzpp zzppVar, @l List requestedContent, @l Function1 onItemClick) {
        Intrinsics.p(lifecycleScope, "lifecycleScope");
        Intrinsics.p(placeDetailsFragmentOrientation, "placeDetailsFragmentOrientation");
        Intrinsics.p(places, "places");
        Intrinsics.p(requestedContent, "requestedContent");
        Intrinsics.p(onItemClick, "onItemClick");
        this.zza = lifecycleScope;
        this.zzb = placeDetailsFragmentOrientation;
        this.zzc = i10;
        this.zzd = i11;
        this.zze = z10;
        this.zzf = z11;
        this.zzg = places;
        this.zzh = zzppVar;
        this.zzi = requestedContent;
        this.zzj = onItemClick;
        this.zzk = EmptyList.f107855a;
    }

    static void zzh(zzpz zzpzVar, zzpy zzpyVar, String str, int i10, com.google.android.libraries.places.widget.internal.placedetails.zzas zzasVar) {
        boolean z10 = zzpzVar.zzb == Orientation.VERTICAL || ((int) (((float) zzpyVar.itemView.getWidth()) / zzpyVar.itemView.getContext().getResources().getDisplayMetrics().density)) > 350;
        if (str != null) {
            if (str.equals("place-image")) {
                zzasVar.zzc((com.google.android.libraries.places.widget.internal.placedetails.zzbq) zzpzVar.zzk.get(i10), z10, zzpzVar.zzk.size() > 0);
            }
        } else {
            if (zzpzVar.zzk.size() > i10) {
                com.google.android.libraries.places.widget.internal.placedetails.zzbq zzbqVar = (com.google.android.libraries.places.widget.internal.placedetails.zzbq) zzpzVar.zzk.get(i10);
                if (zzpzVar.zzk.size() > 0 && zzpzVar.zzi.contains(zzpt.zza)) {
                    z = true;
                }
                zzasVar.zzc(zzbqVar, z10, z);
                return;
            }
            if (z10 && zzpzVar.zzi.contains(zzpt.zza)) {
                ((ImageView) zzpyVar.itemView.findViewById(R.id.place_image)).setVisibility(0);
                zzpyVar.itemView.findViewById(R.id.place_image_container).setVisibility(0);
                zzasVar.zzc(com.google.android.libraries.places.widget.internal.placedetails.zzbn.zza, true, true);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final int getItemCount() {
        return this.zzg.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final /* bridge */ /* synthetic */ RecyclerView.e0 onCreateViewHolder(ViewGroup parent, int i10) {
        Intrinsics.p(parent, "parent");
        View viewInflate = this.zzb == Orientation.HORIZONTAL ? LayoutInflater.from(parent.getContext()).inflate(R.layout.place_details_compact_horizontal_fragment, parent, false) : LayoutInflater.from(parent.getContext()).inflate(R.layout.place_details_compact_vertical_fragment, parent, false);
        Intrinsics.m(viewInflate);
        return new zzpy(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(@l zzpy holder, int i10) {
        Intrinsics.p(holder, "holder");
        onBindViewHolder(holder, i10, EmptyList.f107855a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    /* JADX INFO: renamed from: zzb, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(@l final zzpy holder, final int i10, @l List payloads) {
        Intrinsics.p(holder, "holder");
        Intrinsics.p(payloads, "payloads");
        View itemView = holder.itemView;
        Intrinsics.o(itemView, "itemView");
        zzpp zzppVar = this.zzh;
        r0 r0Var = this.zza;
        int i11 = this.zzc;
        Orientation orientation = this.zzb;
        final com.google.android.libraries.places.widget.internal.placedetails.zzas zzasVar = new com.google.android.libraries.places.widget.internal.placedetails.zzas(itemView, zzppVar, r0Var, i11, orientation);
        View itemView2 = holder.itemView;
        Intrinsics.o(itemView2, "itemView");
        Context context = holder.itemView.getContext();
        Intrinsics.o(context, "getContext(...)");
        com.google.android.libraries.places.widget.internal.placedetails.zzad zzadVar = new com.google.android.libraries.places.widget.internal.placedetails.zzad(itemView2, context, i11, zzppVar != null ? zzppVar.zzb() : null, com.google.android.libraries.places.widget.internal.placedetails.zzab.zzc);
        Object objL2 = CollectionsKt.L2(payloads);
        final String str = objL2 instanceof String ? (String) objL2 : null;
        if (str == null) {
            if (orientation == Orientation.HORIZONTAL) {
                holder.zza();
            } else {
                holder.zzb();
            }
            holder.itemView.findViewById(R.id.loading_indicator).setVisibility(8);
            holder.itemView.findViewById(R.id.loading_failed_message).setVisibility(8);
            zzasVar.zza();
            TypedValue typedValue = new TypedValue();
            if (holder.itemView.getContext().getTheme().resolveAttribute(R.attr.placesTextAppearanceTitleMedium, typedValue, true)) {
                ((TextView) holder.itemView.findViewById(R.id.place_name)).setTextAppearance(typedValue.resourceId);
            }
            List list = this.zzg;
            Place place = (Place) list.get(i10);
            boolean z10 = this.zzf;
            List list2 = this.zzi;
            zzasVar.zzb(place, z10, list2.contains(zzpt.zzb));
            zzadVar.zza((Place) list.get(i10), list2.contains(zzpt.zzc), list2.contains(zzpt.zze), list2.contains(zzpt.zzd), list2.contains(zzpt.zzf), list2.contains(zzpt.zzg), null);
            zzadVar.zzb((Place) list.get(i10), null);
        }
        holder.itemView.post(new Runnable() { // from class: com.google.android.libraries.places.internal.zzpu
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzpz.zzh(this.zza, holder, str, i10, zzasVar);
            }
        });
    }

    public final void zzc(@l List placeImages) {
        Intrinsics.p(placeImages, "placeImages");
        this.zzk = placeImages;
        int itemCount = getItemCount();
        for (int i10 = 0; i10 < itemCount; i10++) {
            notifyItemChanged(i10, "place-image");
        }
    }
}