package com.google.android.libraries.places.internal;

import com.google.common.base.j0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzash {
    private zzash(Object obj) {
        j0.F(obj, "Request message cannot be null");
    }

    public static zzash zza(Object obj) {
        return new zzash(obj);
    }
}