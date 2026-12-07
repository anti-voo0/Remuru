package com.google.android.libraries.places.internal;

import androidx.compose.animation.core.a2;
import com.google.common.base.j0;
import java.util.concurrent.atomic.AtomicReference;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzatl extends zzbjy {
    private final AtomicReference zza;

    public zzatl(zzbit zzbitVar) {
        super(zzbitVar);
        this.zza = new AtomicReference(zzatk.zzb(1));
    }

    @Override // com.google.android.libraries.places.internal.zzbjz, com.google.android.libraries.places.internal.zzbit
    public final void zza(zzbis zzbisVar, zzbma zzbmaVar) {
        AtomicReference atomicReference;
        zzatk zzatkVar;
        do {
            atomicReference = this.zza;
            zzatkVar = (zzatk) atomicReference.get();
        } while (!a2.a(atomicReference, zzatkVar, zzatkVar.zzd() == 1 ? zzatk.zzb(2) : zzatkVar));
        if (zzatkVar.zzd() == 1) {
            zzf().zza(zzbisVar, zzbmaVar);
        } else if (zzatkVar.zzd() == 4) {
            zzbisVar.zzc(zzatkVar.zza(), new zzbma());
        } else {
            IllegalStateException illegalStateException = new IllegalStateException("Already started");
            zzf().zze("start() called more than once", illegalStateException);
            throw illegalStateException;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbjz, com.google.android.libraries.places.internal.zzbit
    public final void zzb(Object obj) {
        j0.F(obj, "Message must be non-null");
        int iZzd = ((zzatk) this.zza.get()).zzd();
        if (iZzd == 2) {
            zzf().zzb(obj);
        } else if (iZzd != 5) {
            throw new IllegalStateException("Call was either not started or already half-closed.");
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbmv, com.google.android.libraries.places.internal.zzbit
    public final void zzc(int i10) {
        zzatk zzatkVar = (zzatk) this.zza.get();
        if (zzatkVar.zzd() == 1 || zzatkVar.zzd() == 4) {
            throw new IllegalStateException("Not started");
        }
        zzf().zzc(i10);
    }

    @Override // com.google.android.libraries.places.internal.zzbmv, com.google.android.libraries.places.internal.zzbit
    public final void zzd() {
        AtomicReference atomicReference;
        zzatk zzatkVar;
        do {
            atomicReference = this.zza;
            zzatkVar = (zzatk) atomicReference.get();
            if (zzatkVar.zzd() != 2) {
                throw new IllegalStateException("Call was either not started or already half-closed.");
            }
        } while (!a2.a(atomicReference, zzatkVar, zzatk.zzb(3)));
        zzf().zzd();
    }

    @Override // com.google.android.libraries.places.internal.zzbmv, com.google.android.libraries.places.internal.zzbit
    public final void zze(@h String str, @h Throwable th) {
        AtomicReference atomicReference;
        zzatk zzatkVar;
        zzbng zzbngVarZzd = zzbng.zzb;
        if (str != null) {
            zzbngVarZzd = zzbngVarZzd.zze(str);
        }
        if (th != null) {
            zzbngVarZzd = zzbngVarZzd.zzd(th);
        }
        do {
            atomicReference = this.zza;
            zzatkVar = (zzatk) atomicReference.get();
        } while (!a2.a(atomicReference, zzatkVar, zzatkVar.zzd() == 4 ? zzatkVar : zzatkVar.zzd() == 1 ? zzatk.zzc(4, zzbngVarZzd) : zzatk.zzc(5, zzbngVarZzd)));
        zzf().zze(str, th);
    }
}