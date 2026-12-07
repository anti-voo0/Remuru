package com.google.android.libraries.places.internal;

import androidx.constraintlayout.core.dsl.p;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public class zztr {
    private final String zza;
    private final Class zzb;
    private final boolean zzc;
    private final boolean zzd;
    private final long zze;

    protected zztr(String str, Class cls, boolean z10) {
        this(str, cls, z10, true);
    }

    public static zztr zzc(String str, Class cls) {
        return new zztr(str, cls, false, false);
    }

    public final String toString() {
        Class cls = this.zzb;
        String name = getClass().getName();
        String name2 = cls.getName();
        int length = name.length();
        int length2 = name2.length();
        String str = this.zza;
        StringBuilder sb2 = new StringBuilder(str.length() + length + 1 + 1 + length2 + 1);
        p.a(sb2, name, "/", str, "[");
        return android.support.v4.media.c.a(sb2, name2, "]");
    }

    protected void zza(Iterator it, zztq zztqVar) {
        while (it.hasNext()) {
            zzb(it.next(), zztqVar);
        }
    }

    protected void zzb(Object obj, zztq zztqVar) {
        zztqVar.zza(this.zza, obj);
    }

    public final String zzd() {
        return this.zza;
    }

    public final Object zze(Object obj) {
        return this.zzb.cast(obj);
    }

    public final boolean zzf() {
        return this.zzc;
    }

    public final void zzg(Object obj, zztq zztqVar) {
        if (!this.zzd || zzvj.zza() <= 20) {
            zzb(obj, zztqVar);
        } else {
            zztqVar.zza(this.zza, obj);
        }
    }

    public final void zzh(Iterator it, zztq zztqVar) {
        zzwx.zzc(this.zzc, "non repeating key");
        if (!this.zzd || zzvj.zza() <= 20) {
            zza(it, zztqVar);
        } else {
            while (it.hasNext()) {
                zztqVar.zza(this.zza, it.next());
            }
        }
    }

    public final long zzi() {
        return this.zze;
    }

    private zztr(String str, Class cls, boolean z10, boolean z11) {
        zzwx.zzd(str);
        this.zza = str;
        this.zzb = cls;
        this.zzc = z10;
        this.zzd = z11;
        int iIdentityHashCode = System.identityHashCode(this);
        long j10 = 0;
        for (int i10 = 0; i10 < 5; i10++) {
            j10 |= 1 << (iIdentityHashCode & 63);
            iIdentityHashCode >>>= 6;
        }
        this.zze = j10;
    }
}