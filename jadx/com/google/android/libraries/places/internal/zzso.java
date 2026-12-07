package com.google.android.libraries.places.internal;

import androidx.fragment.app.v0;
import com.google.android.libraries.places.internal.zzto;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzso<API extends zzto<API>> {
    private final zzul zza;

    protected zzso(zzul zzulVar) {
        this.zza = zzulVar;
    }

    private static void zzf(String str, zzuj zzujVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSSZ").format(new Date(TimeUnit.NANOSECONDS.toMillis(zzujVar.zzf()))));
        sb2.append(": logging error [");
        zzuk.zza(1, zzujVar.zzg(), sb2);
        sb2.append("]: ");
        sb2.append(str);
        System.err.println(sb2);
        System.err.flush();
    }

    public abstract zzto zza(Level level);

    public final zzto zzb() {
        return zza(Level.WARNING);
    }

    protected final String zzc() {
        return this.zza.zza();
    }

    protected final boolean zzd(Level level) {
        return this.zza.zzb(level);
    }

    final void zze(zzuj zzujVar) {
        try {
            zzwz zzwzVarZzc = zzwz.zzc();
            try {
                if (zzwzVarZzc.zzb() <= 100) {
                    this.zza.zzc(zzujVar);
                } else {
                    zzf("unbounded recursion in log statement", zzujVar);
                }
                zzwzVarZzc.close();
            } finally {
            }
        } catch (RuntimeException e10) {
            try {
                this.zza.zzd(e10, zzujVar);
            } catch (zzum e11) {
                throw e11;
            } catch (RuntimeException e12) {
                String name = e12.getClass().getName();
                String message = e12.getMessage();
                zzf(v0.a(new StringBuilder(name.length() + 2 + String.valueOf(message).length()), name, ": ", message), zzujVar);
                try {
                    e12.printStackTrace(System.err);
                } catch (RuntimeException unused) {
                }
            }
        }
    }
}