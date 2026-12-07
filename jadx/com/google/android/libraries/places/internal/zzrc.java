package com.google.android.libraries.places.internal;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzrc extends ThreadLocal {
    zzrc() {
    }

    @Override // java.lang.ThreadLocal
    protected final /* bridge */ /* synthetic */ Object initialValue() {
        zzrp zzrpVar = new zzrp(zzqs.zza(Thread.currentThread()));
        Thread threadCurrentThread = Thread.currentThread();
        synchronized (zzrd.zzd) {
            zzrd.zzd.put(threadCurrentThread, zzrpVar);
        }
        return zzrpVar;
    }
}