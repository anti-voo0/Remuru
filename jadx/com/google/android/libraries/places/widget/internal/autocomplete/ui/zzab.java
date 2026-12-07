package com.google.android.libraries.places.widget.internal.autocomplete.ui;

import androidx.annotation.h1;
import androidx.annotation.j0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.y;
import com.google.android.libraries.places.api.net.PlacesClient;
import com.google.android.libraries.places.internal.zzed;
import com.google.android.libraries.places.internal.zznm;
import com.google.android.libraries.places.internal.zzpp;
import com.google.android.libraries.places.internal.zzpq;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzab extends y {
    private final int zza;
    private final PlacesClient zzb;
    private final zznm zzc;
    private final zzpq zzd;
    private final zzed zze;

    @h1
    private final int zzf;

    public zzab(@j0 int i10, zzpp zzppVar, zznm zznmVar, @h1 int i11) {
        this.zza = i10;
        this.zzb = zzppVar.zzc();
        this.zzc = zznmVar;
        this.zzd = zzppVar.zzd();
        this.zze = zzppVar.zzb();
        this.zzf = i11;
    }

    @Override // androidx.fragment.app.y
    public final Fragment instantiate(ClassLoader classLoader, String str) {
        return y.loadFragmentClass(classLoader, str) == BaseAutocompleteImplFragment.class ? new BaseAutocompleteImplFragment(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, null) : super.instantiate(classLoader, str);
    }
}