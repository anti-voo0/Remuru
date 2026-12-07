package com.google.android.libraries.places.internal;

import com.google.common.base.j0;
import com.google.common.base.r0;
import com.google.common.util.concurrent.t1;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzcdu {
    static final zzbin zza;
    private static final Logger zzb = Logger.getLogger(zzcdu.class.getName());

    static {
        if (!r0.d(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE"))) {
            Boolean.parseBoolean(System.getenv("GRPC_CLIENT_CALL_REJECT_RUNNABLE"));
        }
        zza = zzbin.zza("internal-stub-type");
    }

    private zzcdu() {
    }

    public static void zza(zzbit zzbitVar, Object obj, zzcdy zzcdyVar) {
        j0.F(zzcdyVar, "responseObserver");
        zzd(zzbitVar, obj, new zzcdr(zzcdyVar, new zzcdo(zzbitVar, false)));
    }

    public static t1 zzb(zzbit zzbitVar, Object obj) {
        zzcdp zzcdpVar = new zzcdp(zzbitVar);
        zzd(zzbitVar, obj, new zzcdt(zzcdpVar));
        return zzcdpVar;
    }

    private static RuntimeException zzc(zzbit zzbitVar, Throwable th) {
        try {
            zzbitVar.zze(null, th);
        } catch (Error | RuntimeException e10) {
            zzb.logp(Level.SEVERE, "io.grpc.stub.ClientCalls", "cancelThrow", "RuntimeException encountered while closing call", e10);
        }
        if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        }
        if (th instanceof Error) {
            throw ((Error) th);
        }
        throw new AssertionError(th);
    }

    private static void zzd(zzbit zzbitVar, Object obj, zzcdq zzcdqVar) {
        zzbitVar.zza(zzcdqVar, new zzbma());
        zzcdqVar.zze();
        try {
            zzbitVar.zzb(obj);
            zzbitVar.zzd();
        } catch (Error | RuntimeException e10) {
            throw zzc(zzbitVar, e10);
        }
    }
}