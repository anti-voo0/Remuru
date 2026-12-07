package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzamk extends zzbdm implements zzbeu {
    private static final zzamk zzl;
    private static volatile zzbfb zzm;
    private int zzb;
    private int zze;
    private boolean zzi;
    private int zzk;
    private zzbdw zzf = zzbdm.zzbE();
    private String zzg = "";
    private String zzh = "";
    private zzbdw zzj = zzbdm.zzbE();

    static {
        zzamk zzamkVar = new zzamk();
        zzl = zzamkVar;
        zzbdm.zzbx(zzamk.class, zzamkVar);
    }

    private zzamk() {
    }

    public static zzamj zza() {
        return (zzamj) zzl.zzbt();
    }

    @Override // com.google.android.libraries.places.internal.zzbdm
    protected final Object zzb(int i10, Object obj, Object obj2) {
        zzbfb zzbdhVar;
        int i11 = i10 - 1;
        if (i11 == 0) {
            return (byte) 1;
        }
        if (i11 == 2) {
            return zzbdm.zzby(zzl, "\u0001\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0002\u0000\u0001င\u0000\u0002\u001a\u0003ဈ\u0001\u0004ဈ\u0002\u0005ဇ\u0003\u0006\u001a\u0007င\u0004", new Object[]{"zzb", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
        }
        if (i11 == 3) {
            return new zzamk();
        }
        byte[] bArr = null;
        if (i11 == 4) {
            return new zzamj(bArr);
        }
        if (i11 == 5) {
            return zzl;
        }
        if (i11 != 6) {
            throw null;
        }
        zzbfb zzbfbVar = zzm;
        if (zzbfbVar != null) {
            return zzbfbVar;
        }
        synchronized (zzamk.class) {
            try {
                zzbdhVar = zzm;
                if (zzbdhVar == null) {
                    zzbdhVar = new zzbdh(zzl);
                    zzm = zzbdhVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzbdhVar;
    }

    final /* synthetic */ void zzc(String str) {
        str.getClass();
        zzbdw zzbdwVar = this.zzf;
        if (!zzbdwVar.zza()) {
            this.zzf = zzbdm.zzbF(zzbdwVar);
        }
        this.zzf.add(str);
    }

    final /* synthetic */ void zzd(int i10) {
        this.zzb |= 16;
        this.zzk = i10;
    }
}