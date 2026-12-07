package com.google.android.libraries.places.internal;

import java.io.OutputStream;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbwa extends OutputStream {
    final /* synthetic */ zzbwc zza;

    /* synthetic */ zzbwa(zzbwc zzbwcVar, byte[] bArr) {
        Objects.requireNonNull(zzbwcVar);
        this.zza = zzbwcVar;
    }

    @Override // java.io.OutputStream
    public final void write(int i10) {
        this.zza.zzg(new byte[]{(byte) i10}, 0, 1);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) {
        this.zza.zzg(bArr, i10, i11);
    }
}