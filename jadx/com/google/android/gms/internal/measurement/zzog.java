package com.google.android.gms.internal.measurement;

import androidx.compose.foundation.text.input.j;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzog extends IllegalArgumentException {
    zzog(int i10, int i11) {
        super(j.a("Unpaired surrogate at index ", i10, " of ", i11));
    }
}