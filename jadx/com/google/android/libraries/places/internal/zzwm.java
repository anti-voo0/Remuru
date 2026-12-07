package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzwm extends zzwn {
    private final zzwl zza;

    private zzwm(zzug zzugVar, int i10, zzwl zzwlVar) {
        super(zzugVar, i10);
        this.zza = zzwlVar;
        StringBuilder sb2 = new StringBuilder("%");
        zzugVar.zzl(sb2);
        sb2.append(true != zzugVar.zzk() ? 't' : 'T');
        sb2.append(zzwlVar.zzb());
    }

    public static zzwn zza(zzwl zzwlVar, zzug zzugVar, int i10) {
        return new zzwm(zzugVar, i10, zzwlVar);
    }

    @Override // com.google.android.libraries.places.internal.zzwn
    protected final void zzb(zzwo zzwoVar, Object obj) {
        zzwoVar.zzd(obj, this.zza, zzd());
    }
}