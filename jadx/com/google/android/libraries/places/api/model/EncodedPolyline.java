package com.google.android.libraries.places.api.model;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import androidx.annotation.RecentlyNonNull;
import com.google.common.base.j0;
import r5.c;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@c
public abstract class EncodedPolyline implements Polyline {
    @RecentlyNonNull
    @SuppressLint({"AmbiguousGranuleClass"})
    public static EncodedPolyline newInstance(@RecentlyNonNull String str) {
        j0.e(!TextUtils.isEmpty(str), "Encoded polyline must not contain empty values.");
        return new zzdh(str);
    }

    @RecentlyNonNull
    public abstract String getEncodedPolyline();
}