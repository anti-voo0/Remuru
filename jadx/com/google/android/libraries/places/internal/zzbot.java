package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import java.text.MessageFormat;
import java.util.logging.Level;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbot extends zzbir {
    private final zzbou zza;

    zzbot(zzbou zzbouVar, zzbzv zzbzvVar) {
        j0.F(zzbouVar, "tracer");
        this.zza = zzbouVar;
        j0.F(zzbzvVar, "time");
    }

    static void zzc(zzbkq zzbkqVar, int i10, String str) {
        Level levelZzf = zzf(i10);
        if (zzbou.zza.isLoggable(levelZzf)) {
            zzbou.zzc(zzbkqVar, levelZzf, str);
        }
    }

    static void zzd(zzbkq zzbkqVar, int i10, String str, Object... objArr) {
        Level levelZzf = zzf(2);
        if (zzbou.zza.isLoggable(levelZzf)) {
            zzbou.zzc(zzbkqVar, levelZzf, MessageFormat.format(str, objArr));
        }
    }

    private final boolean zze(int i10) {
        if (i10 == 1) {
            return false;
        }
        this.zza.zzb();
        return false;
    }

    private static Level zzf(int i10) {
        int i11 = i10 - 1;
        return i11 != 1 ? (i11 == 2 || i11 == 3) ? Level.FINE : Level.FINEST : Level.FINER;
    }

    @Override // com.google.android.libraries.places.internal.zzbir
    public final void zza(int i10, String str) {
        zzc(this.zza.zzd(), i10, str);
        zze(i10);
    }

    @Override // com.google.android.libraries.places.internal.zzbir
    public final void zzb(int i10, String str, Object... objArr) {
        Level levelZzf = zzf(i10);
        zze(i10);
        zza(i10, zzbou.zza.isLoggable(levelZzf) ? MessageFormat.format(str, objArr) : null);
    }
}