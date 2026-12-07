package com.google.android.libraries.places.widget.internal.placedetails;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.compose.f;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.k2;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.api.model.Place;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzf extends Fragment {
    static final /* synthetic */ KProperty[] zza = {f.a(zzf.class, "themeResId", "getThemeResId()I", 0)};
    private zzbj zzb;
    private RecyclerView zzc;

    @l
    private final ReadWriteProperty zzd = Delegates.f108397a.a();

    public static final /* synthetic */ void zza(final zzf zzfVar, Place place) {
        Context contextRequireContext = zzfVar.requireContext();
        Intrinsics.o(contextRequireContext, "requireContext(...)");
        zzl zzlVar = new zzl(zzm.zza(place, contextRequireContext));
        GridLayoutManager gridLayoutManager = new GridLayoutManager(zzfVar.requireContext(), 2);
        gridLayoutManager.R3(new zze(zzlVar));
        RecyclerView recyclerView = zzfVar.zzc;
        if (recyclerView == null) {
            Intrinsics.S("recyclerView");
            throw null;
        }
        recyclerView.p2(gridLayoutManager);
        RecyclerView recyclerView2 = zzfVar.zzc;
        if (recyclerView2 == null) {
            Intrinsics.S("recyclerView");
            throw null;
        }
        recyclerView2.f2(zzlVar);
        RecyclerView recyclerView3 = zzfVar.zzc;
        if (recyclerView3 == null) {
            Intrinsics.S("recyclerView");
            throw null;
        }
        Context contextRequireContext2 = zzfVar.requireContext();
        Intrinsics.o(contextRequireContext2, "requireContext(...)");
        recyclerView3.q(new zzb(contextRequireContext2, zzfVar.zzc()));
        RecyclerView recyclerView4 = zzfVar.zzc;
        if (recyclerView4 != null) {
            recyclerView4.post(new Runnable() { // from class: com.google.android.libraries.places.widget.internal.placedetails.zza
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzf.zzb(this.zza);
                }
            });
        } else {
            Intrinsics.S("recyclerView");
            throw null;
        }
    }

    static /* synthetic */ void zzb(zzf zzfVar) {
        zzbj zzbjVar = zzfVar.zzb;
        if (zzbjVar != null) {
            zzbjVar.zzh();
        } else {
            Intrinsics.S("viewModel");
            throw null;
        }
    }

    private final int zzc() {
        return ((Number) this.zzd.a(this, zza[0])).intValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(@m Bundle bundle) {
        super.onCreate(bundle);
        Fragment fragmentRequireParentFragment = requireParentFragment();
        Intrinsics.o(fragmentRequireParentFragment, "requireParentFragment(...)");
        Application application = requireActivity().getApplication();
        Intrinsics.o(application, "getApplication(...)");
        this.zzb = (zzbj) new k2(fragmentRequireParentFragment, zzau.zza(application)).c(zzbj.class);
    }

    @Override // androidx.fragment.app.Fragment
    @l
    public final View onCreateView(@l LayoutInflater inflater, @m ViewGroup viewGroup, @m Bundle bundle) {
        Intrinsics.p(inflater, "inflater");
        int i10 = requireArguments().getInt("arg-theme-res-id");
        this.zzd.b(this, zza[0], Integer.valueOf(i10));
        View viewInflate = inflater.cloneInContext(new ContextThemeWrapper(getContext(), zzc())).inflate(R.layout.place_details_about_fragment, viewGroup, false);
        Intrinsics.o(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(@l View view, @m Bundle bundle) {
        Intrinsics.p(view, "view");
        super.onViewCreated(view, bundle);
        this.zzc = (RecyclerView) view.findViewById(R.id.features_list);
        zzbj zzbjVar = this.zzb;
        if (zzbjVar != null) {
            zzbjVar.zza().k(getViewLifecycleOwner(), new zzd(new zzc(this)));
        } else {
            Intrinsics.S("viewModel");
            throw null;
        }
    }
}