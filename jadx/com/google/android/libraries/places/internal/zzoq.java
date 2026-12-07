package com.google.android.libraries.places.internal;

import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzoq {
    @l
    public static final Parcelable zza(@l Bundle bundle, @l String key, @l Class clazz) {
        Intrinsics.p(bundle, "<this>");
        Intrinsics.p(key, "key");
        Intrinsics.p(clazz, "clazz");
        Parcelable parcelable = Build.VERSION.SDK_INT >= 33 ? (Parcelable) b.a(bundle, key, clazz) : bundle.getParcelable(key);
        if (parcelable != null) {
            return parcelable;
        }
        throw new IllegalStateException("Required value was null.");
    }
}