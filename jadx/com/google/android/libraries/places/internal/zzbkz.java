package com.google.android.libraries.places.internal;

import com.google.common.base.b0;
import com.google.common.base.j0;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbkz {
    private final List zza;
    private final zzbik zzb;
    private final Object[][] zzc;

    /* synthetic */ zzbkz(List list, zzbik zzbikVar, Object[][] objArr, byte[] bArr) {
        j0.F(list, "addresses are not set");
        this.zza = list;
        j0.F(zzbikVar, "attrs");
        this.zzb = zzbikVar;
        j0.F(objArr, "customOptions");
        this.zzc = objArr;
    }

    public static zzbkx zzd() {
        return new zzbkx();
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.f("addrs", this.zza);
        bVarC.f("attrs", this.zzb);
        bVarC.f("customOptions", Arrays.deepToString(this.zzc));
        return bVarC.toString();
    }

    public final List zza() {
        return this.zza;
    }

    public final zzbik zzb() {
        return this.zzb;
    }

    public final Object zzc(zzbky zzbkyVar) {
        j0.F(zzbkyVar, "key");
        int i10 = 0;
        while (true) {
            Object[][] objArr = this.zzc;
            if (i10 >= objArr.length) {
                return zzbkyVar.zzc();
            }
            if (zzbkyVar.equals(objArr[i10][0])) {
                return objArr[i10][1];
            }
            i10++;
        }
    }
}