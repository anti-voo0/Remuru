package com.google.android.libraries.places.internal;

import android.content.Context;
import androidx.annotation.m1;
import androidx.annotation.q0;
import com.google.common.base.t;
import com.google.common.util.concurrent.a2;
import com.google.common.util.concurrent.h1;
import com.google.common.util.concurrent.t1;
import java.time.Instant;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzjl {

    @m1
    final zzblq zza;

    @m1
    final ScheduledExecutorService zzb = Executors.newSingleThreadScheduledExecutor();

    @m1
    int zzc = 0;

    @q0
    @m1
    Long zzd;

    @q0
    @m1
    zzbfs zze;

    @q0
    @m1
    String zzf;
    private final Context zzg;
    private final zzbgr zzh;

    zzjl(Context context, zzblq zzblqVar) {
        this.zzg = context;
        this.zza = zzblqVar;
        this.zzh = zzbgs.zzc(zzblqVar);
    }

    public final t1 zza() {
        zzbfs zzbfsVar = this.zze;
        if (zzbfsVar == null || zzbfsVar.zzc() < Instant.now().getEpochSecond()) {
            return h1.z(zzb(), new t() { // from class: com.google.android.libraries.places.internal.zzjk
                @Override // com.google.common.base.t
                public final /* synthetic */ Object apply(Object obj) {
                    String str = this.zza.zzf;
                    if (str != null) {
                        return str;
                    }
                    throw new IllegalStateException("Signature not generated.");
                }
            }, a2.c());
        }
        String str = this.zzf;
        if (str != null) {
            return h1.o(str);
        }
        throw new IllegalStateException("Signature not generated.");
    }

    public final t1 zzb() {
        this.zzc++;
        Context context = this.zzg;
        zzbgt zzbgtVarZzc = zzbgu.zzc();
        zzbgtVarZzc.zza(context.getPackageName());
        zzbgu zzbguVar = (zzbgu) zzbgtVarZzc.zzG();
        zzbgr zzbgrVar = this.zzh;
        t1 t1VarZzb = zzcdu.zzb(zzbgrVar.zzc().zza(zzbgs.zza(), zzbgrVar.zzd()), zzbguVar);
        h1.c(t1VarZzb, new zzji(this), a2.c());
        return t1VarZzb;
    }

    @m1
    final String zzc(long j10) {
        String packageName = this.zzg.getPackageName();
        int length = packageName.length() + 1;
        long[] jArr = new long[length];
        jArr[0] = j10;
        int i10 = 0;
        while (i10 < packageName.length()) {
            int i11 = i10 + 1;
            jArr[i11] = ((long) packageName.codePointAt(i10)) & 4294967295L;
            i10 = i11;
        }
        long j11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            j11 = ((j11 * 1729) + jArr[i12]) % 131071;
        }
        String strValueOf = String.valueOf(j11);
        this.zzf = strValueOf;
        return strValueOf;
    }
}