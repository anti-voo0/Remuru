package com.google.android.libraries.places.internal;

import androidx.collection.o3;
import com.google.common.base.j0;
import com.google.common.collect.y6;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public class zzrk {
    private static final zzri zza = zzri.zza(Boolean.class);

    @h
    private final zzrk zzb;
    private final o3 zzc;
    private boolean zzd = false;

    /* synthetic */ zzrk(zzrk zzrkVar, o3 o3Var, byte[] bArr) {
        if (zzrkVar != null) {
            j0.d(zzrkVar.zzd);
        }
        this.zzb = zzrkVar;
        this.zzc = o3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static zzrk zza(zzrk zzrkVar, zzrk zzrkVar2) {
        if (zzrkVar.zzc()) {
            return zzrkVar2;
        }
        if (zzrkVar2.zzc()) {
            return zzrkVar;
        }
        y6<zzrk> y6VarO = y6.O(zzrkVar, zzrkVar2);
        if (y6VarO.isEmpty()) {
            return zzrj.zza;
        }
        if (y6VarO.size() == 1) {
            return (zzrk) y6VarO.iterator().next();
        }
        int size = 0;
        for (zzrk zzrkVar3 : y6VarO) {
            do {
                size += zzrkVar3.zzc.size();
                zzrkVar3 = zzrkVar3.zzb;
            } while (zzrkVar3 != null);
        }
        if (size == 0) {
            return zzrj.zza;
        }
        o3 o3Var = new o3(size);
        for (zzrk zzrkVar4 : y6VarO) {
            do {
                int i10 = 0;
                while (true) {
                    o3 o3Var2 = zzrkVar4.zzc;
                    if (i10 >= o3Var2.size()) {
                        break;
                    }
                    j0.u(o3Var.put((zzri) o3Var2.h(i10), o3Var2.l(i10)) == null, "Duplicate bindings: %s", o3Var2.h(i10));
                    i10++;
                }
                zzrkVar4 = zzrkVar4.zzb;
            } while (zzrkVar4 != null);
        }
        return new zzrj(null, o3Var, 0 == true ? 1 : 0).zzb();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SpanExtras<");
        for (zzrk zzrkVar = this; zzrkVar != null; zzrkVar = zzrkVar.zzb) {
            for (int i10 = 0; i10 < zzrkVar.zzc.size(); i10++) {
                sb2.append(this.zzc.l(i10));
                sb2.append("], ");
            }
        }
        sb2.append(">");
        return sb2.toString();
    }

    final zzrk zzb() {
        if (this.zzd) {
            throw new IllegalStateException("Already frozen");
        }
        this.zzd = true;
        zzrk zzrkVar = this.zzb;
        return (zzrkVar == null || !this.zzc.isEmpty()) ? this : zzrkVar;
    }

    public final boolean zzc() {
        return this == zzrj.zza;
    }

    final boolean zzd(zzri zzriVar) {
        if (this.zzc.containsKey(zzriVar)) {
            return true;
        }
        zzrk zzrkVar = this.zzb;
        return zzrkVar != null && zzrkVar.zzd(zzriVar);
    }

    final boolean zze() {
        return this.zzd;
    }

    final /* synthetic */ o3 zzg() {
        return this.zzc;
    }

    final /* synthetic */ boolean zzh() {
        return this.zzd;
    }
}