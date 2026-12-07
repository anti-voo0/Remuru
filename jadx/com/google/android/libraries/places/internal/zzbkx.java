package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbkx {
    private List zza;
    private final zzbik zzb = zzbik.zza;
    private Object[][] zzc = (Object[][]) Array.newInstance((Class<?>) Object.class, 0, 2);

    zzbkx() {
    }

    public final zzbkx zza(zzbky zzbkyVar, Object obj) {
        j0.F(zzbkyVar, "key");
        j0.F(obj, "value");
        int length = 0;
        while (true) {
            Object[][] objArr = this.zzc;
            if (length >= objArr.length) {
                length = -1;
                break;
            }
            if (zzbkyVar.equals(objArr[length][0])) {
                break;
            }
            length++;
        }
        if (length == -1) {
            Object[][] objArr2 = this.zzc;
            int length2 = objArr2.length;
            Object[][] objArr3 = (Object[][]) Array.newInstance((Class<?>) Object.class, length2 + 1, 2);
            System.arraycopy(objArr2, 0, objArr3, 0, length2);
            this.zzc = objArr3;
            length = objArr3.length - 1;
        }
        this.zzc[length] = new Object[]{zzbkyVar, obj};
        return this;
    }

    public final zzbkx zzb(List list) {
        j0.e(!list.isEmpty(), "addrs is empty");
        this.zza = Collections.unmodifiableList(new ArrayList(list));
        return this;
    }

    public final zzbkz zzc() {
        return new zzbkz(this.zza, this.zzb, this.zzc, null);
    }
}