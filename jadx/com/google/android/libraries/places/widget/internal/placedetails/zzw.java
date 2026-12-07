package com.google.android.libraries.places.widget.internal.placedetails;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.places.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzw extends RecyclerView.h {

    @l
    private final List zza;

    public zzw(@l List items) {
        Intrinsics.p(items, "items");
        this.zza = items;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final int getItemCount() {
        return this.zza.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.e0 e0Var, int i10) {
        zzv viewHolder = (zzv) e0Var;
        Intrinsics.p(viewHolder, "viewHolder");
        viewHolder.zza().setText((CharSequence) this.zza.get(i10));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final /* bridge */ /* synthetic */ RecyclerView.e0 onCreateViewHolder(ViewGroup viewGroup, int i10) {
        Intrinsics.p(viewGroup, "viewGroup");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.expanded_open_hours_item, viewGroup, false);
        Intrinsics.m(viewInflate);
        return new zzv(viewInflate);
    }
}