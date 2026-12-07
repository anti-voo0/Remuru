package com.google.android.libraries.places.internal;

import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zztb extends zztr {
    zztb(String str, Class cls, boolean z10) {
        super("group_by", cls, true);
    }

    @Override // com.google.android.libraries.places.internal.zztr
    public final void zza(Iterator it, zztq zztqVar) {
        if (it.hasNext()) {
            Object next = it.next();
            if (!it.hasNext()) {
                zztqVar.zza(zzd(), next);
                return;
            }
            StringBuilder sb2 = new StringBuilder("[");
            sb2.append(next);
            do {
                sb2.append(StringUtil.COMMA);
                sb2.append(it.next());
            } while (it.hasNext());
            String strZzd = zzd();
            sb2.append(']');
            zztqVar.zza(strZzd, sb2.toString());
        }
    }
}