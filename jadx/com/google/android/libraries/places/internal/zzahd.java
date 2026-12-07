package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzahd extends zzbdm implements zzbeu {
    private static final zzahd zzs;
    private static volatile zzbfb zzt;
    private int zzb;
    private long zze;
    private zzags zzf;
    private zzags zzg;
    private zzahm zzh;
    private zzagy zzi;
    private zzagi zzj;
    private zzahp zzk;
    private zzahr zzl;
    private zzahf zzm;
    private zzage zzn;
    private zzagk zzo;
    private zzahb zzp;
    private zzahh zzq;
    private zzahj zzr;

    static {
        zzahd zzahdVar = new zzahd();
        zzs = zzahdVar;
        zzbdm.zzbx(zzahd.class, zzahdVar);
    }

    private zzahd() {
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzs, "\u0001\u000e\u0000\u0001\u0001\u000e\u000e\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004\u0006ဉ\u0005\u0007ဉ\u0006\bဉ\u0007\tဉ\b\nဉ\t\u000bဉ\n\fဉ\u000b\rဉ\f\u000eဉ\r", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", "zzp", "zzq", "zzr"});
        }
        if (i11 == 3) {
            return new zzahd();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzahc(bArr);
        }
        if (i11 == 5) {
            return zzs;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzt;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzahd.class) {
            try {
                zzbdhVar = zzt;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzs);
                    zzt = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }
}