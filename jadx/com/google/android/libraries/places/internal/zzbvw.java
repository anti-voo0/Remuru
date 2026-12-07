package com.google.android.libraries.places.internal;

import java.io.InputStream;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbvw implements zzbzt {
    private InputStream zza;

    /* synthetic */ zzbvw(InputStream inputStream, byte[] bArr) {
        this.zza = inputStream;
    }

    @Override // com.google.android.libraries.places.internal.zzbzt
    @h
    public final InputStream zza() {
        InputStream inputStream = this.zza;
        this.zza = null;
        return inputStream;
    }
}