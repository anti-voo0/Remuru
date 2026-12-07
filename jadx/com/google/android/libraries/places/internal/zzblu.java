package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzblu extends zzblw {
    private final zzblv zzb;

    /* synthetic */ zzblu(String str, boolean z10, zzblv zzblvVar, byte[] bArr) {
        super(str, false, zzblvVar, null);
        j0.y(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
        j0.F(zzblvVar, "marshaller");
        this.zzb = zzblvVar;
    }

    @Override // com.google.android.libraries.places.internal.zzblw
    final byte[] zza(Object obj) {
        String strZzb = this.zzb.zzb(obj);
        j0.F(strZzb, "null marshaller.toAsciiString()");
        return strZzb.getBytes(StandardCharsets.US_ASCII);
    }

    @Override // com.google.android.libraries.places.internal.zzblw
    final Object zzb(byte[] bArr) {
        return this.zzb.zza(new String(bArr, StandardCharsets.US_ASCII));
    }
}