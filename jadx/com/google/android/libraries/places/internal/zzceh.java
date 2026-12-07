package com.google.android.libraries.places.internal;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzceh extends zzced {
    private final AtomicInteger zzi;
    private zzblj zzj;

    public zzceh(zzblc zzblcVar) {
        super(zzblcVar);
        this.zzi = new AtomicInteger(new Random().nextInt());
        this.zzj = new zzblb(zzble.zzd());
    }

    private final void zzl(zzbjj zzbjjVar, zzblj zzbljVar) {
        if (zzbjjVar == this.zzh && zzbljVar.equals(this.zzj)) {
            return;
        }
        zzg().zzb(zzbjjVar, zzbljVar);
        this.zzh = zzbjjVar;
        this.zzj = zzbljVar;
    }

    private final zzblj zzm(Collection collection) {
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(((zzceb) it.next()).zze());
        }
        return new zzceg(arrayList, this.zzi);
    }

    @Override // com.google.android.libraries.places.internal.zzced
    protected final void zze() {
        List listZzi = zzi();
        if (!listZzi.isEmpty()) {
            zzl(zzbjj.READY, zzm(listZzi));
            return;
        }
        Iterator it = zzh().iterator();
        while (it.hasNext()) {
            zzbjj zzbjjVarZzf = ((zzceb) it.next()).zzf();
            zzbjj zzbjjVar = zzbjj.CONNECTING;
            if (zzbjjVarZzf == zzbjjVar || zzbjjVarZzf == zzbjj.IDLE) {
                zzl(zzbjjVar, new zzblb(zzble.zzd()));
                return;
            }
        }
        zzl(zzbjj.TRANSIENT_FAILURE, zzm(zzh()));
    }

    @Override // com.google.android.libraries.places.internal.zzced
    protected final zzceb zzf(Object obj) {
        return new zzcef(this, obj, this.zzg);
    }
}