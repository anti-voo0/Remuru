package com.google.android.libraries.places.widget.internal.placedetails;

import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.compose.f;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.k2;
import androidx.lifecycle.p0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.internal.zzpe;
import com.google.android.libraries.places.internal.zzpf;
import com.google.android.libraries.places.internal.zzpp;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.Delegates;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzby extends Fragment {
    static final /* synthetic */ KProperty[] zza = {f.a(zzby.class, "themeResId", "getThemeResId()I", 0)};
    private zzbj zzb;
    private zzr zzc;
    private RecyclerView zzd;

    @l
    private final ReadWriteProperty zze = Delegates.f108397a.a();

    public static final /* synthetic */ void zza(final zzby zzbyVar, Place place) {
        zzr zzrVar = zzbyVar.zzc;
        if (zzrVar == null) {
            Intrinsics.S("consumerAlertViewController");
            throw null;
        }
        zzrVar.zza(place);
        List reviews = place.getReviews();
        if (reviews != null) {
            RecyclerView recyclerView = zzbyVar.zzd;
            if (recyclerView == null) {
                Intrinsics.S("recyclerView");
                throw null;
            }
            zzbj zzbjVar = zzbyVar.zzb;
            if (zzbjVar == null) {
                Intrinsics.S("viewModel");
                throw null;
            }
            zzpp zzppVarZze = zzbjVar.zze();
            recyclerView.f2(new zzci(reviews, zzppVarZze != null ? zzppVarZze.zze() : null, p0.a(zzbyVar), zzbyVar.zze(), new Function0() { // from class: com.google.android.libraries.places.widget.internal.placedetails.zzbt
                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Object invoke() {
                    return zzby.zzc(this.zza);
                }
            }));
            zzbyVar.zzf();
        }
    }

    static /* synthetic */ Unit zzc(zzby zzbyVar) {
        zzbyVar.zzf();
        return Unit.f107790a;
    }

    static /* synthetic */ void zzd(zzby zzbyVar) {
        zzbj zzbjVar = zzbyVar.zzb;
        if (zzbjVar != null) {
            zzbjVar.zzh();
        } else {
            Intrinsics.S("viewModel");
            throw null;
        }
    }

    private final int zze() {
        return ((Number) this.zze.a(this, zza[0])).intValue();
    }

    private final void zzf() {
        RecyclerView recyclerView = this.zzd;
        if (recyclerView != null) {
            recyclerView.post(new Runnable() { // from class: com.google.android.libraries.places.widget.internal.placedetails.zzbu
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzby.zzd(this.zza);
                }
            });
        } else {
            Intrinsics.S("recyclerView");
            throw null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzg(zzby zzbyVar, View view) {
        Context contextRequireContext = zzbyVar.requireContext();
        Intrinsics.o(contextRequireContext, "requireContext(...)");
        new zzpf(contextRequireContext, zzbyVar.zze(), CollectionsKt.Q(zzpe.zza, zzpe.zzc)).show();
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
        this.zze.b(this, zza[0], Integer.valueOf(i10));
        View viewInflate = inflater.cloneInContext(new ContextThemeWrapper(getContext(), zze())).inflate(R.layout.place_details_reviews_fragment, viewGroup, false);
        Intrinsics.o(viewInflate, "inflate(...)");
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(@l View view, @m Bundle bundle) {
        Intrinsics.p(view, "view");
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.reviews_list);
        this.zzd = recyclerView;
        if (recyclerView == null) {
            Intrinsics.S("recyclerView");
            throw null;
        }
        recyclerView.p2(new LinearLayoutManager(requireContext()));
        ((ImageView) view.findViewById(R.id.about_reviews_icon)).setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.internal.placedetails.zzbv
            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view2) {
                zzby.zzg(this.zza, view2);
            }
        });
        Context contextRequireContext = requireContext();
        Intrinsics.o(contextRequireContext, "requireContext(...)");
        this.zzc = new zzr(contextRequireContext, zze(), view);
        zzbj zzbjVar = this.zzb;
        if (zzbjVar != null) {
            zzbjVar.zza().k(getViewLifecycleOwner(), new zzbx(new zzbw(this)));
        } else {
            Intrinsics.S("viewModel");
            throw null;
        }
    }
}