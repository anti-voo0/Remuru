package com.google.android.libraries.places.widget.internal.autocomplete.ui;

import androidx.activity.f1;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzr extends f1 {
    final /* synthetic */ BaseAutocompleteImplFragment zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzr(BaseAutocompleteImplFragment baseAutocompleteImplFragment, boolean z10) {
        super(true);
        Objects.requireNonNull(baseAutocompleteImplFragment);
        this.zza = baseAutocompleteImplFragment;
    }

    @Override // androidx.activity.f1
    public final void handleOnBackPressed() {
        this.zza.zzj().zzj();
    }
}