package com.google.android.libraries.places.internal;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbfk extends zzbfo {
    zzbfk() {
        super(null);
    }

    @Override // com.google.android.libraries.places.internal.zzbfo
    public final void zza() {
        if (!zzb()) {
            for (int i10 = 0; i10 < zzc(); i10++) {
                ((zzbdb) ((zzbfl) zzd(i10)).zza()).zzd();
            }
            Iterator it = zze().iterator();
            while (it.hasNext()) {
                ((zzbdb) ((Map.Entry) it.next()).getKey()).zzd();
            }
        }
        super.zza();
    }
}