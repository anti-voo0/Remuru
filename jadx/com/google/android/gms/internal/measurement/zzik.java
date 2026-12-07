package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.database.ContentObserver;
import androidx.annotation.b0;
import androidx.core.content.h0;
import tb.h;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzik implements zzif {

    @b0("GservicesLoader.class")
    private static zzik zza;

    @h
    private final Context zzb;

    @h
    private final ContentObserver zzc;

    private zzik() {
        this.zzb = null;
        this.zzc = null;
    }

    static zzik zza(Context context) {
        zzik zzikVar;
        synchronized (zzik.class) {
            try {
                if (zza == null) {
                    zza = h0.d(context, "com.google.android.providers.gsf.permission.READ_GSERVICES") == 0 ? new zzik(context) : new zzik();
                }
                zzikVar = zza;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzikVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.google.android.gms.internal.measurement.zzif
    @h
    /* JADX INFO: renamed from: zzc, reason: merged with bridge method [inline-methods] */
    public final String zza(final String str) {
        Context context = this.zzb;
        if (context != null && !zzia.zza(context)) {
            try {
                return (String) zzii.zza(new zzih() { // from class: com.google.android.gms.internal.measurement.zzij
                    @Override // com.google.android.gms.internal.measurement.zzih
                    public final Object zza() {
                        return this.zza.zzb(str);
                    }
                });
            } catch (IllegalStateException | NullPointerException | SecurityException unused) {
            }
        }
        return null;
    }

    final /* synthetic */ String zzb(String str) {
        return zzhn.zza(this.zzb.getContentResolver(), str, null);
    }

    private zzik(Context context) {
        this.zzb = context;
        zzim zzimVar = new zzim(this, null);
        this.zzc = zzimVar;
        context.getContentResolver().registerContentObserver(zzhq.zza, true, zzimVar);
    }

    static synchronized void zza() {
        Context context;
        try {
            zzik zzikVar = zza;
            if (zzikVar != null && (context = zzikVar.zzb) != null && zzikVar.zzc != null) {
                context.getContentResolver().unregisterContentObserver(zza.zzc);
            }
            zza = null;
        } catch (Throwable th) {
            throw th;
        }
    }
}