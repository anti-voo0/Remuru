package com.google.android.libraries.places.widget.internal.autocomplete.ui;

import androidx.activity.f1;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zza extends f1 {
    final /* synthetic */ AutocompleteImplFragment zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zza(AutocompleteImplFragment autocompleteImplFragment, boolean z10) {
        super(true);
        Objects.requireNonNull(autocompleteImplFragment);
        this.zza = autocompleteImplFragment;
    }

    @Override // androidx.activity.f1
    public final void handleOnBackPressed() {
        this.zza.zzg().zzj();
    }
}