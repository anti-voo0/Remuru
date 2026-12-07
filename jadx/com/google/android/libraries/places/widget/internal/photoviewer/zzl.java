package com.google.android.libraries.places.widget.internal.photoviewer;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.p0;
import com.bumptech.glide.b;
import com.bumptech.glide.j;
import com.bumptech.glide.k;
import com.bumptech.glide.request.h;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.internal.zzmu;
import com.google.android.libraries.places.internal.zzoq;
import com.google.android.libraries.places.internal.zzpn;
import com.google.android.libraries.places.internal.zzpo;
import com.google.android.libraries.places.internal.zzpp;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzl extends Fragment {
    public static final /* synthetic */ int zzb = 0;
    public zze zza;
    private ImageView zzc;
    private ImageView zzd;
    private zzd zze;
    private FrameLayout zzf;

    @m
    private zzpp zzg;
    private View zzh;
    private View zzi;

    public static final /* synthetic */ void zzd(zzl zzlVar) {
        ImageView imageView = zzlVar.zzc;
        if (imageView == null) {
            Intrinsics.S("image");
            throw null;
        }
        imageView.setVisibility(8);
        FrameLayout frameLayout = zzlVar.zzf;
        if (frameLayout != null) {
            frameLayout.setVisibility(0);
        } else {
            Intrinsics.S("loadingFailedUi");
            throw null;
        }
    }

    static /* synthetic */ void zzf(zzl zzlVar, View view) {
        zzlVar.zzi(false);
        zzlVar.zzb().onGoToPreviousImage();
        zzlVar.zzj();
    }

    static /* synthetic */ void zzg(zzl zzlVar, View view) {
        zzlVar.zzi(false);
        zzlVar.zzb().onGoToNextImage();
        zzlVar.zzj();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzi(boolean z10) {
        View view = this.zzh;
        if (view == null) {
            Intrinsics.S("previousImageButton");
            throw null;
        }
        view.setEnabled(z10);
        View view2 = this.zzi;
        if (view2 != null) {
            view2.setEnabled(z10);
        } else {
            Intrinsics.S("nextImageButton");
            throw null;
        }
    }

    private final void zzj() {
        View view = getView();
        if (view != null) {
            view.postDelayed(new Runnable() { // from class: com.google.android.libraries.places.widget.internal.photoviewer.zzh
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzi(true);
                }
            }, 300L);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final void onAttach(@l Context context) {
        Intrinsics.p(context, "context");
        super.onAttach(context);
        if (context instanceof zze) {
            this.zza = (zze) context;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(@m Bundle bundle) {
        super.onCreate(bundle);
        Bundle bundleRequireArguments = requireArguments();
        Intrinsics.o(bundleRequireArguments, "requireArguments(...)");
        this.zze = (zzd) zzoq.zza(bundleRequireArguments, "page_data", zzd.class);
        if (this.zzg == null) {
            zzpo zzpoVarZza = zzpn.zza();
            zzpoVarZza.zzc(requireContext());
            zzpoVarZza.zzb(zzmu.PLACES_UI_KIT);
            this.zzg = zzpoVarZza.zza();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @l
    public final View onCreateView(@l LayoutInflater inflater, @m ViewGroup viewGroup, @m Bundle bundle) {
        Intrinsics.p(inflater, "inflater");
        View viewInflate = inflater.inflate(R.layout.photo_viewer_fragment, viewGroup, false);
        this.zzd = (ImageView) viewInflate.findViewById(R.id.blurred_background_image);
        this.zzc = (ImageView) viewInflate.findViewById(R.id.photo_viewer_image);
        this.zzf = (FrameLayout) viewInflate.findViewById(R.id.loading_failed_ui);
        this.zzh = viewInflate.findViewById(R.id.previous_image_button);
        this.zzi = viewInflate.findViewById(R.id.next_image_button);
        View view = this.zzh;
        if (view == null) {
            Intrinsics.S("previousImageButton");
            throw null;
        }
        view.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.internal.photoviewer.zzi
            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view2) {
                zzl.zzf(this.zza, view2);
            }
        });
        View view2 = this.zzi;
        if (view2 != null) {
            view2.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.libraries.places.widget.internal.photoviewer.zzf
                @Override // android.view.View.OnClickListener
                public final /* synthetic */ void onClick(View view3) {
                    zzl.zzg(this.zza, view3);
                }
            });
            return viewInflate;
        }
        Intrinsics.S("nextImageButton");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(@l View view, @m Bundle bundle) {
        Intrinsics.p(view, "view");
        super.onViewCreated(view, bundle);
        View view2 = this.zzh;
        if (view2 == null) {
            Intrinsics.S("previousImageButton");
            throw null;
        }
        view2.setVisibility(true != requireArguments().getBoolean("has_previous") ? 8 : 0);
        View view3 = this.zzi;
        if (view3 == null) {
            Intrinsics.S("nextImageButton");
            throw null;
        }
        view3.setVisibility(true != requireArguments().getBoolean("has_next") ? 8 : 0);
        k kVarD = b.D(requireContext());
        zzd zzdVar = this.zze;
        if (zzdVar == null) {
            Intrinsics.S("pageData");
            throw null;
        }
        j jVarLoad = kVarD.load(zzdVar.zzb());
        Context contextRequireContext = requireContext();
        Intrinsics.o(contextRequireContext, "requireContext(...)");
        j jVarI = jVarLoad.i(h.V0(new zza(contextRequireContext, 25.0f, 0.125f)));
        ImageView imageView = this.zzd;
        if (imageView == null) {
            Intrinsics.S("blurredBackground");
            throw null;
        }
        jVarI.n1(imageView);
        requireView().post(new Runnable() { // from class: com.google.android.libraries.places.widget.internal.photoviewer.zzg
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                zzl zzlVar = this.zza;
                kotlinx.coroutines.k.f(p0.a(zzlVar), null, null, new zzk(zzlVar, null), 3, null);
            }
        });
    }

    @m
    public final zzpp zza() {
        return this.zzg;
    }

    @l
    public final zze zzb() {
        zze zzeVar = this.zza;
        if (zzeVar != null) {
            return zzeVar;
        }
        Intrinsics.S("photoNavigationListener");
        throw null;
    }
}