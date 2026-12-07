package com.google.android.libraries.places.internal;

import com.google.common.base.b0;
import com.google.common.base.j0;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.Executor;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@ub.b
public final class zzbio {
    public static final zzbio zza;

    @h
    private final zzbjr zzb;

    @h
    private final Executor zzc;
    private final Object[][] zzd;
    private final List zze;

    @h
    private final Boolean zzf;

    @h
    private final Integer zzg;

    @h
    private final Integer zzh;

    static {
        zzbim zzbimVar = new zzbim();
        zzbimVar.zzc = (Object[][]) Array.newInstance((Class<?>) Object.class, 0, 2);
        zzbimVar.zzd = Collections.EMPTY_LIST;
        zza = new zzbio(zzbimVar, null);
    }

    /* synthetic */ zzbio(zzbim zzbimVar, byte[] bArr) {
        this.zzb = zzbimVar.zza;
        this.zzc = zzbimVar.zzb;
        this.zzd = zzbimVar.zzc;
        this.zze = zzbimVar.zzd;
        this.zzf = zzbimVar.zze;
        this.zzg = zzbimVar.zzf;
        this.zzh = zzbimVar.zzg;
    }

    private static zzbim zzp(zzbio zzbioVar) {
        zzbim zzbimVar = new zzbim();
        zzbimVar.zza = zzbioVar.zzb;
        zzbimVar.zzb = zzbioVar.zzc;
        zzbimVar.zzc = zzbioVar.zzd;
        zzbimVar.zzd = zzbioVar.zze;
        zzbimVar.zze = zzbioVar.zzf;
        zzbimVar.zzf = zzbioVar.zzg;
        zzbimVar.zzg = zzbioVar.zzh;
        return zzbimVar;
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.f("deadline", this.zzb);
        bVarC.f("authority", null);
        bVarC.f("callCredentials", null);
        Executor executor = this.zzc;
        bVarC.f("executor", executor != null ? executor.getClass() : null);
        bVarC.f("compressorName", null);
        bVarC.f("customOptions", Arrays.deepToString(this.zzd));
        bVarC.g("waitForReady", zzk());
        bVarC.f("maxInboundMessageSize", this.zzg);
        bVarC.f("maxOutboundMessageSize", this.zzh);
        bVarC.f("onReadyThreshold", null);
        bVarC.f("streamTracerFactories", this.zze);
        return bVarC.toString();
    }

    public final zzbio zza(@h zzbjr zzbjrVar) {
        zzbim zzbimVarZzp = zzp(this);
        zzbimVarZzp.zza = zzbjrVar;
        return new zzbio(zzbimVarZzp, null);
    }

    @h
    public final zzbjr zzb() {
        return this.zzb;
    }

    public final zzbio zzc() {
        zzbim zzbimVarZzp = zzp(this);
        zzbimVarZzp.zze = Boolean.TRUE;
        return new zzbio(zzbimVarZzp, null);
    }

    public final zzbio zzd() {
        zzbim zzbimVarZzp = zzp(this);
        zzbimVarZzp.zze = Boolean.FALSE;
        return new zzbio(zzbimVarZzp, null);
    }

    public final zzbio zze(@h Executor executor) {
        zzbim zzbimVarZzp = zzp(this);
        zzbimVarZzp.zzb = executor;
        return new zzbio(zzbimVarZzp, null);
    }

    public final zzbio zzf(zzbix zzbixVar) {
        List list = this.zze;
        ArrayList arrayList = new ArrayList(list.size() + 1);
        arrayList.addAll(list);
        arrayList.add(zzbixVar);
        zzbim zzbimVarZzp = zzp(this);
        zzbimVarZzp.zzd = Collections.unmodifiableList(arrayList);
        return new zzbio(zzbimVarZzp, null);
    }

    public final List zzg() {
        return this.zze;
    }

    public final zzbio zzh(zzbin zzbinVar, Object obj) {
        Object[][] objArr;
        int length;
        j0.F(zzbinVar, "key");
        j0.F(obj, "value");
        zzbim zzbimVarZzp = zzp(this);
        int i10 = 0;
        while (true) {
            objArr = this.zzd;
            length = objArr.length;
            if (i10 >= length) {
                i10 = -1;
                break;
            }
            if (zzbinVar.equals(objArr[i10][0])) {
                break;
            }
            i10++;
        }
        Object[][] objArr2 = (Object[][]) Array.newInstance((Class<?>) Object.class, (i10 == -1 ? 1 : 0) + length, 2);
        zzbimVarZzp.zzc = objArr2;
        System.arraycopy(objArr, 0, objArr2, 0, length);
        if (i10 == -1) {
            zzbimVarZzp.zzc[length] = new Object[]{zzbinVar, obj};
        } else {
            zzbimVarZzp.zzc[i10] = new Object[]{zzbinVar, obj};
        }
        return new zzbio(zzbimVarZzp, null);
    }

    public final Object zzi(zzbin zzbinVar) {
        j0.F(zzbinVar, "key");
        int i10 = 0;
        while (true) {
            Object[][] objArr = this.zzd;
            if (i10 >= objArr.length) {
                return null;
            }
            if (zzbinVar.equals(objArr[i10][0])) {
                return objArr[i10][1];
            }
            i10++;
        }
    }

    @h
    public final Executor zzj() {
        return this.zzc;
    }

    public final boolean zzk() {
        return Boolean.TRUE.equals(this.zzf);
    }

    public final zzbio zzl(int i10) {
        j0.k(i10 >= 0, "invalid maxsize %s", i10);
        zzbim zzbimVarZzp = zzp(this);
        zzbimVarZzp.zzf = Integer.valueOf(i10);
        return new zzbio(zzbimVarZzp, null);
    }

    public final zzbio zzm(int i10) {
        j0.k(i10 >= 0, "invalid maxsize %s", i10);
        zzbim zzbimVarZzp = zzp(this);
        zzbimVarZzp.zzg = Integer.valueOf(i10);
        return new zzbio(zzbimVarZzp, null);
    }

    @h
    public final Integer zzn() {
        return this.zzg;
    }

    @h
    public final Integer zzo() {
        return this.zzh;
    }
}