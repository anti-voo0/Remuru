package com.google.android.libraries.places.internal;

import android.net.wifi.ScanResult;
import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class zzfn implements Comparator {
    static final /* synthetic */ zzfn zza = new zzfn();

    private /* synthetic */ zzfn() {
    }

    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        int i10 = zzfo.zza;
        return ((ScanResult) obj2).level - ((ScanResult) obj).level;
    }
}