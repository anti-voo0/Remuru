package com.google.android.libraries.places.widget.internal.photoviewer;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.d0;
import androidx.viewpager2.adapter.a;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzm extends a {

    @l
    private List zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzm(@l FragmentManager fragmentManager, @l d0 lifecycle) {
        super(fragmentManager, lifecycle);
        Intrinsics.p(fragmentManager, "fragmentManager");
        Intrinsics.p(lifecycle, "lifecycle");
        this.zza = EmptyList.f107855a;
    }

    @Override // androidx.viewpager2.adapter.a
    @l
    public final Fragment createFragment(int i10) {
        zzd photoPageData = (zzd) this.zza.get(i10);
        int size = this.zza.size() - 1;
        Intrinsics.p(photoPageData, "photoPageData");
        zzl zzlVar = new zzl();
        Bundle bundle = new Bundle();
        bundle.putParcelable("page_data", photoPageData);
        bundle.putBoolean("has_previous", i10 > 0);
        bundle.putBoolean("has_next", i10 < size);
        zzlVar.setArguments(bundle);
        return zzlVar;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.h
    public final int getItemCount() {
        return this.zza.size();
    }

    public final void zza(@l List list) {
        Intrinsics.p(list, "<set-?>");
        this.zza = list;
    }
}