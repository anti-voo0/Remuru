package com.google.android.libraries.places.internal;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zztc extends zztr {
    zztc(String str, Class cls, boolean z10) {
        super("tags", cls, false);
    }

    @Override // com.google.android.libraries.places.internal.zztr
    public final /* bridge */ /* synthetic */ void zzb(Object obj, zztq zztqVar) {
        zzwk zzwkVar = (zzwk) obj;
        if (zzwkVar == null) {
            return;
        }
        for (Map.Entry entry : zzwkVar.zzb().entrySet()) {
            if (((Set) entry.getValue()).isEmpty()) {
                zztqVar.zza((String) entry.getKey(), null);
            } else {
                Iterator it = ((Set) entry.getValue()).iterator();
                while (it.hasNext()) {
                    zztqVar.zza((String) entry.getKey(), it.next());
                }
            }
        }
    }
}