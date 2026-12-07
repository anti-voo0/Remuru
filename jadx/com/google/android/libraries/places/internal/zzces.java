package com.google.android.libraries.places.internal;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzces implements zzcfk {
    final /* synthetic */ zzcfk zza;

    zzces(zzcet zzcetVar, zzcfk zzcfkVar) {
        this.zza = zzcfkVar;
    }

    @Override // com.google.android.libraries.places.internal.zzcfk, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            this.zza.close();
            Unit unit = Unit.f107790a;
        } catch (IOException e10) {
            throw e10;
        } finally {
            zzcet.zza();
        }
    }

    public final String toString() {
        zzcfk zzcfkVar = this.zza;
        StringBuilder sb2 = new StringBuilder(zzcfkVar.toString().length() + 21);
        sb2.append("AsyncTimeout.source(");
        sb2.append(zzcfkVar);
        sb2.append(")");
        return sb2.toString();
    }

    @Override // com.google.android.libraries.places.internal.zzcfk
    public final long zza(zzceu sink, long j10) {
        Intrinsics.p(sink, "sink");
        try {
            return this.zza.zza(sink, j10);
        } catch (IOException e10) {
            throw e10;
        } finally {
            zzcet.zza();
        }
    }
}