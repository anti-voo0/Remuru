package com.google.android.libraries.places.internal;

import java.util.function.Function;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class zzjd implements Function {
    static final /* synthetic */ zzjd zza = new zzjd();

    private /* synthetic */ zzjd() {
    }

    @Override // java.util.function.Function
    public final /* synthetic */ Object apply(Object obj) {
        String str = (String) obj;
        return str.substring(str.lastIndexOf("places/") + 7);
    }
}