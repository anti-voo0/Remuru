package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import com.google.common.base.t;
import tb.h;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zziz {
    final String zza;
    final Uri zzb;
    final String zzc;
    final String zzd;
    final boolean zze;
    final boolean zzf;
    final boolean zzg;

    @h
    final t<Context, Boolean> zzh;
    private final boolean zzi;

    public zziz(Uri uri) {
        this(null, uri, "", "", false, false, false, false, null);
    }

    public final zziz zza() {
        return new zziz(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, true, this.zzg, this.zzh);
    }

    public final zziz zzb() {
        if (!this.zzc.isEmpty()) {
            throw new IllegalStateException("Cannot set GServices prefix and skip GServices");
        }
        t<Context, Boolean> tVar = this.zzh;
        if (tVar == null) {
            return new zziz(this.zza, this.zzb, this.zzc, this.zzd, true, this.zzf, this.zzi, this.zzg, tVar);
        }
        throw new IllegalStateException("Cannot skip gservices both always and conditionally");
    }

    private zziz(String str, Uri uri, String str2, String str3, boolean z10, boolean z11, boolean z12, boolean z13, @h t<Context, Boolean> tVar) {
        this.zza = str;
        this.zzb = uri;
        this.zzc = str2;
        this.zzd = str3;
        this.zze = z10;
        this.zzf = z11;
        this.zzi = z12;
        this.zzg = z13;
        this.zzh = tVar;
    }

    public final zzir<Double> zza(String str, double d10) {
        return zzir.zza(this, str, Double.valueOf(-3.0d), true);
    }

    public final zzir<Long> zza(String str, long j10) {
        return zzir.zza(this, str, Long.valueOf(j10), true);
    }

    public final zzir<String> zza(String str, String str2) {
        return zzir.zza(this, str, str2, true);
    }

    public final zzir<Boolean> zza(String str, boolean z10) {
        return zzir.zza(this, str, Boolean.valueOf(z10), true);
    }
}