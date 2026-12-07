package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import r5.c;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@c
public abstract class SubDestination implements Parcelable {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @c.a
    public static abstract class Builder {
        @RecentlyNonNull
        public abstract SubDestination build();

        @RecentlyNonNull
        public abstract Builder setId(@RecentlyNonNull String str);

        @RecentlyNonNull
        public abstract Builder setName(@RecentlyNonNull String str);
    }

    @RecentlyNonNull
    public static SubDestination newInstance(@RecentlyNonNull String str, @RecentlyNonNull String str2) {
        zzbx zzbxVar = new zzbx();
        zzbxVar.setId(str);
        zzbxVar.setName(str2);
        return zzbxVar.build();
    }

    @RecentlyNonNull
    public abstract String getId();

    @RecentlyNonNull
    public abstract String getName();
}