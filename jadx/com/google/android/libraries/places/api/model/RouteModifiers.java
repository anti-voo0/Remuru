package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import r5.c;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@c
public abstract class RouteModifiers implements Parcelable {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @c.a
    public static abstract class Builder {
        @RecentlyNonNull
        public abstract RouteModifiers build();

        public abstract boolean isFerryAvoided();

        public abstract boolean isHighwayAvoided();

        public abstract boolean isIndoorAvoided();

        public abstract boolean isTollAvoided();

        @RecentlyNonNull
        public abstract Builder setFerryAvoided(boolean z10);

        @RecentlyNonNull
        public abstract Builder setHighwayAvoided(boolean z10);

        @RecentlyNonNull
        public abstract Builder setIndoorAvoided(boolean z10);

        @RecentlyNonNull
        public abstract Builder setTollAvoided(boolean z10);
    }

    @RecentlyNonNull
    public static Builder builder() {
        zzbp zzbpVar = new zzbp();
        zzbpVar.setTollAvoided(false);
        zzbpVar.setHighwayAvoided(false);
        zzbpVar.setFerryAvoided(false);
        zzbpVar.setIndoorAvoided(false);
        return zzbpVar;
    }

    public abstract boolean isFerryAvoided();

    public abstract boolean isHighwayAvoided();

    public abstract boolean isIndoorAvoided();

    public abstract boolean isTollAvoided();
}