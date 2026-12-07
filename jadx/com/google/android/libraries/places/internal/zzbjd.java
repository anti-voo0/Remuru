package com.google.android.libraries.places.internal;

import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbjd implements zzbje {
    public static final zzbje zza = new zzbjd();

    private zzbjd() {
    }

    @Override // com.google.android.libraries.places.internal.zzbjf, com.google.android.libraries.places.internal.zzbjs
    public final String zza() {
        return "identity";
    }

    @Override // com.google.android.libraries.places.internal.zzbjf
    public final OutputStream zzb(OutputStream outputStream) {
        return outputStream;
    }

    @Override // com.google.android.libraries.places.internal.zzbjs
    public final InputStream zzc(InputStream inputStream) {
        return inputStream;
    }
}