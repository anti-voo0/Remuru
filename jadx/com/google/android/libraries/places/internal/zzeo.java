package com.google.android.libraries.places.internal;

import com.google.common.util.concurrent.a2;
import com.google.common.util.concurrent.x1;
import com.google.common.util.concurrent.y1;
import com.google.common.util.concurrent.y2;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzeo implements zzbia {
    public static zzeo zza() {
        return zzen.zza;
    }

    public static x1 zzc() {
        y2 y2Var = new y2();
        y2Var.f("Maps Platform Background-%d");
        y2Var.g(10);
        y1 y1VarK = a2.k(Executors.newScheduledThreadPool(4, y2Var.b()));
        zzbic.zza(y1VarK);
        return y1VarK;
    }

    @Override // com.google.android.libraries.places.internal.zzceo
    public final /* synthetic */ Object zzb() {
        return zzc();
    }
}