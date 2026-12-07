package com.google.android.libraries.places.widget.internal.autocomplete.ui;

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
public final class zzj extends y {
    private final int zza;
    private final PlacesClient zzb;
    private final zznm zzc;
    private final zzpq zzd;
    private final zzed zze;

    public zzj(@j0 int i10, zzpp zzppVar, zznm zznmVar) {
        this.zza = i10;
        this.zzb = zzppVar.zzc();
        this.zzc = zznmVar;
        this.zzd = zzppVar.zzd();
        this.zze = zzppVar.zzb();
    }

    @Override // androidx.fragment.app.y
    public final Fragment instantiate(ClassLoader classLoader, String str) {
        return y.loadFragmentClass(classLoader, str) == AutocompleteImplFragment.class ? new AutocompleteImplFragment(this.zza, this.zzb, this.zzc, this.zzd, this.zze, null) : super.instantiate(classLoader, str);
    }
}