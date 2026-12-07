package com.google.android.libraries.places.widget.internal.autocomplete.ui;

import android.view.View;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzs implements View.OnClickListener {
    final /* synthetic */ BaseAutocompleteImplFragment zza;

    zzs(BaseAutocompleteImplFragment baseAutocompleteImplFragment) {
        Objects.requireNonNull(baseAutocompleteImplFragment);
        this.zza = baseAutocompleteImplFragment;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.zza.zzi();
    }
}