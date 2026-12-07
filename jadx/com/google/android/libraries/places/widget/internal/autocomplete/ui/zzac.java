package com.google.android.libraries.places.widget.internal.autocomplete.ui;

import android.text.Editable;
import android.text.TextWatcher;
import com.google.android.libraries.places.internal.zzmx;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzac implements TextWatcher {
    final /* synthetic */ BaseAutocompleteImplFragment zza;

    /* synthetic */ zzac(BaseAutocompleteImplFragment baseAutocompleteImplFragment, byte[] bArr) {
        Objects.requireNonNull(baseAutocompleteImplFragment);
        this.zza = baseAutocompleteImplFragment;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        try {
            BaseAutocompleteImplFragment baseAutocompleteImplFragment = this.zza;
            baseAutocompleteImplFragment.zzj().zzc(editable.toString(), baseAutocompleteImplFragment.zzk().getSelectionEnd());
        } catch (Error | RuntimeException e10) {
            zzmx.zzb(e10);
            throw e10;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
    }
}