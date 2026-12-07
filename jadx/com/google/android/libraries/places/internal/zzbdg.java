package com.google.android.libraries.places.internal;

import com.google.android.libraries.places.internal.zzbdg;
import com.google.android.libraries.places.internal.zzbdm;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public class zzbdg<MessageType extends zzbdm<MessageType, BuilderType>, BuilderType extends zzbdg<MessageType, BuilderType>> extends zzbbt<MessageType, BuilderType> {
    protected zzbdm zza;
    private final zzbdm zzb;

    protected zzbdg(MessageType messagetype) {
        this.zzb = messagetype;
        if (messagetype.zzbn()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.zza = messagetype.zzbq();
    }

    private static void zza(Object obj, Object obj2) {
        zzbfd.zza().zzb(obj.getClass()).zzd(obj, obj2);
    }

    @Override // com.google.android.libraries.places.internal.zzbbt
    /* JADX INFO: renamed from: zzB, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final zzbdg zzt() {
        zzbdg zzbdgVar = (zzbdg) this.zzb.zzb(5, null, null);
        zzbdgVar.zza = zzF();
        return zzbdgVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbes
    /* JADX INFO: renamed from: zzC, reason: merged with bridge method [inline-methods] */
    public MessageType zzF() {
        if (!this.zza.zzbn()) {
            return (MessageType) this.zza;
        }
        this.zza.zzbs();
        return (MessageType) this.zza;
    }

    @Override // com.google.android.libraries.places.internal.zzbes
    /* JADX INFO: renamed from: zzD, reason: merged with bridge method [inline-methods] */
    public final MessageType zzG() {
        MessageType messagetype = (MessageType) zzF();
        if (messagetype.zzbK()) {
            return messagetype;
        }
        throw new zzbft(messagetype);
    }

    public final zzbdg zzE(zzbdm zzbdmVar) {
        if (!this.zzb.equals(zzbdmVar)) {
            if (!this.zza.zzbn()) {
                zzz();
            }
            zza(this.zza, zzbdmVar);
        }
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzbeu
    public final boolean zzbK() {
        return zzbdm.zze(this.zza, false);
    }

    @Override // com.google.android.libraries.places.internal.zzbeu
    public final /* synthetic */ zzbet zzbL() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.internal.zzbbt
    protected final /* synthetic */ zzbbt zzu(zzbbu zzbbuVar) {
        zzE((zzbdm) zzbbuVar);
        return this;
    }

    @Override // com.google.android.libraries.places.internal.zzbbt, com.google.android.libraries.places.internal.zzbes
    public final /* bridge */ /* synthetic */ zzbes zzx(zzbck zzbckVar, zzbcx zzbcxVar) throws IOException {
        if (!this.zza.zzbn()) {
            zzz();
        }
        try {
            zzbfd.zza().zzb(this.zza.getClass()).zzg(this.zza, zzbcl.zza(zzbckVar), zzbcxVar);
            return this;
        } catch (RuntimeException e10) {
            if (e10.getCause() instanceof IOException) {
                throw ((IOException) e10.getCause());
            }
            throw e10;
        }
    }

    protected final void zzy() {
        if (this.zza.zzbn()) {
            return;
        }
        zzz();
    }

    protected void zzz() {
        zzbdm zzbdmVarZzbq = this.zzb.zzbq();
        zza(zzbdmVarZzbq, this.zza);
        this.zza = zzbdmVarZzbq;
    }
}