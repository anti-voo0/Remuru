package com.google.android.gms.internal.measurement;

import tb.h;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zziu extends zzir<Boolean> {
    zziu(zziz zzizVar, String str, Boolean bool, boolean z10) {
        super(zzizVar, str, bool, true, null);
    }

    @Override // com.google.android.gms.internal.measurement.zzir
    @h
    final /* synthetic */ Boolean zza(Object obj) {
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (zzhq.zzc.matcher(str).matches()) {
                return Boolean.TRUE;
            }
            if (zzhq.zzd.matcher(str).matches()) {
                return Boolean.FALSE;
            }
        }
        zzb();
        String.valueOf(obj);
        return null;
    }
}