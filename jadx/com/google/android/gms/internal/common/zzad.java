package com.google.android.gms.internal.common;

import java.util.Iterator;
import y5.a;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzad extends zzaa {
    public zzad() {
        super(4);
    }

    @a
    public final zzad zzb(Object obj) {
        zza(obj);
        return this;
    }

    @a
    public final zzad zzc(Iterator it) {
        while (it.hasNext()) {
            zza(it.next());
        }
        return this;
    }

    zzad(int i10) {
        super(4);
    }
}