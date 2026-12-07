package com.google.android.libraries.places.widget.internal.placedetails;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.places.R;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzl extends RecyclerView.h {

    @l
    private final List zza;

    public zzl(@l List items) {
        Intrinsics.p(items, "items");
        this.zza = items;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final int getItemCount() {
        return this.zza.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final int getItemViewType(int i10) {
        zzi zziVar = (zzi) this.zza.get(i10);
        if (zziVar instanceof zzh) {
            return 0;
        }
        if (zziVar instanceof zzg) {
            return 1;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final void onBindViewHolder(@l RecyclerView.e0 viewHolder, int i10) {
        Intrinsics.p(viewHolder, "viewHolder");
        int itemViewType = viewHolder.getItemViewType();
        if (itemViewType == 0) {
            TextView textViewZza = ((zzk) viewHolder).zza();
            Object obj = this.zza.get(i10);
            Intrinsics.n(obj, "null cannot be cast to non-null type com.google.android.libraries.places.widget.internal.placedetails.AboutTabItem.SectionTitle");
            textViewZza.setText(((zzh) obj).zza());
            return;
        }
        if (itemViewType != 1) {
            return;
        }
        TextView textViewZza2 = ((zzj) viewHolder).zza();
        Object obj2 = this.zza.get(i10);
        Intrinsics.n(obj2, "null cannot be cast to non-null type com.google.android.libraries.places.widget.internal.placedetails.AboutTabItem.Feature");
        textViewZza2.setText(((zzg) obj2).zza());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    @l
    public final RecyclerView.e0 onCreateViewHolder(@l ViewGroup viewGroup, int i10) {
        Intrinsics.p(viewGroup, "viewGroup");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i10 == 0) {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.about_tab_section_title, viewGroup, false);
            Intrinsics.m(viewInflate);
            return new zzk(viewInflate);
        }
        if (i10 != 1) {
            throw new IllegalArgumentException("Invalid view type");
        }
        View viewInflate2 = layoutInflaterFrom.inflate(R.layout.about_tab_feature, viewGroup, false);
        Intrinsics.m(viewInflate2);
        return new zzj(viewInflate2);
    }

    public final boolean zza(int i10) {
        if (i10 < 0) {
            return false;
        }
        List list = this.zza;
        if (i10 >= list.size() - 1) {
            return false;
        }
        return list.get(i10 + 1) instanceof zzh;
    }
}