package com.google.android.libraries.places.internal;

import com.google.common.base.j0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbly extends zzblw {
    private final zzblz zzb;

    /* synthetic */ zzbly(String str, boolean z10, zzblz zzblzVar, byte[] bArr) {
        super(str, z10, zzblzVar, null);
        j0.y(!str.endsWith("-bin"), "ASCII header is named %s.  Only binary headers may end with %s", str, "-bin");
        j0.F(zzblzVar, "marshaller");
        this.zzb = zzblzVar;
    }

    @Override // com.google.android.libraries.places.internal.zzblw
    final byte[] zza(Object obj) {
        byte[] bArrZza = this.zzb.zza(obj);
        j0.F(bArrZza, "null marshaller.toAsciiString()");
        return bArrZza;
    }

    @Override // com.google.android.libraries.places.internal.zzblw
    final Object zzb(byte[] bArr) {
        return this.zzb.zzb(bArr);
    }
}