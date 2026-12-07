package com.google.android.libraries.places.internal;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbjc implements zzbje {
    @Override // com.google.android.libraries.places.internal.zzbjf, com.google.android.libraries.places.internal.zzbjs
    public final String zza() {
        return "gzip";
    }

    @Override // com.google.android.libraries.places.internal.zzbjf
    public final OutputStream zzb(OutputStream outputStream) throws IOException {
        return new GZIPOutputStream(outputStream);
    }

    @Override // com.google.android.libraries.places.internal.zzbjs
    public final InputStream zzc(InputStream inputStream) throws IOException {
        return new GZIPInputStream(inputStream);
    }
}