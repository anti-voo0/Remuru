package com.google.android.libraries.places.internal;

import android.graphics.Bitmap;
import com.google.common.base.j0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzki {
    private Bitmap zza;

    public final zzkj zza() {
        j0.h0(this.zza != null, "Photo must be set to non-null value.");
        return new zzkj(this.zza, null);
    }

    public final zzki zzb(Bitmap bitmap) {
        this.zza = bitmap;
        return this;
    }
}