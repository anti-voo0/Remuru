package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import java.time.Duration;
import r5.c;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@c
public abstract class Leg implements Parcelable {
    @RecentlyNonNull
    public static Leg newInstance(@RecentlyNonNull Duration duration, int i10) {
        return new zzdr(duration, i10);
    }

    public abstract int getDistanceMeters();

    @RecentlyNonNull
    public abstract Duration getDuration();
}