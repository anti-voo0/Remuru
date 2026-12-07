package com.google.android.libraries.places.internal;

import com.google.common.annotations.e;
import com.google.common.base.j0;
import com.google.common.collect.a8;
import com.google.common.collect.n7;
import com.google.common.collect.r4;
import com.google.common.primitives.w;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzced extends zzbll {
    private static final Logger zzi = Logger.getLogger(zzced.class.getName());
    private static final int zzj = new Random().nextInt();
    protected boolean zzf;
    protected zzbjj zzh;
    private final zzblc zzl;
    private List zzk = new ArrayList(0);
    protected final zzbln zzg = new zzbxa();

    protected zzced(zzblc zzblcVar) {
        j0.F(zzblcVar, "helper");
        this.zzl = zzblcVar;
        zzi.logp(Level.FINE, "io.grpc.util.MultiChildLoadBalancer", "<init>", "Created");
    }

    @Override // com.google.android.libraries.places.internal.zzbll
    public final zzbng zza(zzblh zzblhVar) {
        zzbng zzbngVarZze;
        zzi.logp(Level.FINE, "io.grpc.util.MultiChildLoadBalancer", "acceptResolvedAddresses", "Received resolution result: {0}", zzblhVar);
        try {
            this.zzf = true;
            LinkedHashMap linkedHashMapE0 = a8.e0(zzblhVar.zzc().size());
            for (zzbjw zzbjwVar : zzblhVar.zzc()) {
                zzblg zzblgVarZzb = zzblhVar.zzb();
                zzblgVarZzb.zza(Collections.singletonList(zzbjwVar));
                zzbii zzbiiVarZzb = zzbik.zzb();
                zzbiiVarZzb.zza(zzbll.zze, Boolean.TRUE);
                zzblgVarZzb.zzb(zzbiiVarZzb.zzc());
                zzblgVarZzb.zzc(null);
                linkedHashMapE0.put(new zzcec(zzbjwVar), zzblgVarZzb.zzd());
            }
            if (linkedHashMapE0.isEmpty()) {
                zzbng zzbngVar = zzbng.zzi;
                String string = zzblhVar.toString();
                StringBuilder sb2 = new StringBuilder(string.length() + 41);
                sb2.append("NameResolver returned no usable address. ");
                sb2.append(string);
                zzbngVarZze = zzbngVar.zze(sb2.toString());
                zzb(zzbngVarZze);
            } else {
                LinkedHashMap linkedHashMapE02 = a8.e0(this.zzk.size());
                for (zzceb zzcebVar : this.zzk) {
                    linkedHashMapE02.put(zzcebVar.zzc(), zzcebVar);
                }
                zzbng zzbngVar2 = zzbng.zza;
                ArrayList arrayList = new ArrayList(linkedHashMapE0.size());
                for (Map.Entry entry : linkedHashMapE0.entrySet()) {
                    zzceb zzcebVarZzf = (zzceb) linkedHashMapE02.remove(entry.getKey());
                    if (zzcebVarZzf == null) {
                        zzcebVarZzf = zzf(entry.getKey());
                    }
                    arrayList.add(zzcebVarZzf);
                }
                int iL = arrayList.isEmpty() ? 0 : w.l(zzj, arrayList.size());
                for (zzceb zzcebVar2 : r4.j(n7.N(arrayList, iL), n7.D(arrayList, iL))) {
                    zzblh zzblhVar2 = (zzblh) linkedHashMapE0.get(zzcebVar2.zzc());
                    if (zzblhVar2 != null) {
                        zzbng zzbngVarZza = zzcebVar2.zzg().zza(zzblhVar2);
                        if (!zzbngVarZza.zzj()) {
                            zzbngVar2 = zzbngVarZza;
                        }
                    }
                }
                this.zzk = arrayList;
                zze();
                Iterator it = linkedHashMapE02.values().iterator();
                while (it.hasNext()) {
                    ((zzceb) it.next()).zzb();
                }
                zzbngVarZze = zzbngVar2;
            }
            this.zzf = false;
            return zzbngVarZze;
        } catch (Throwable th) {
            this.zzf = false;
            throw th;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbll
    public final void zzb(zzbng zzbngVar) {
        if (this.zzh != zzbjj.READY) {
            this.zzl.zzb(zzbjj.TRANSIENT_FAILURE, new zzblb(zzble.zzb(zzbngVar)));
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbll
    public final void zzc() {
        zzi.logp(Level.FINE, "io.grpc.util.MultiChildLoadBalancer", "shutdown", "Shutdown");
        Iterator it = this.zzk.iterator();
        while (it.hasNext()) {
            ((zzceb) it.next()).zzb();
        }
        this.zzk.clear();
    }

    protected abstract void zze();

    protected zzceb zzf(Object obj) {
        throw null;
    }

    protected final zzblc zzg() {
        return this.zzl;
    }

    @e
    public final Collection zzh() {
        return this.zzk;
    }

    protected final List zzi() {
        ArrayList arrayList = new ArrayList();
        for (zzceb zzcebVar : this.zzk) {
            if (zzcebVar.zzf() == zzbjj.READY) {
                arrayList.add(zzcebVar);
            }
        }
        return arrayList;
    }

    final /* synthetic */ zzblc zzk() {
        return this.zzl;
    }
}