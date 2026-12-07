package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import r5.c;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@c
public abstract class SearchAlongRouteParameters implements Parcelable {
    @RecentlyNonNull
    public static SearchAlongRouteParameters newInstance(@RecentlyNonNull Polyline polyline) {
        return new zzff(polyline);
    }

    @RecentlyNonNull
    public abstract Polyline getPolyline();
}