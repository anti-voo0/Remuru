package com.google.android.libraries.places.api.model;

import android.net.Uri;
import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import androidx.annotation.q0;
import r5.c;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@c
public abstract class EvChargeAmenitySummary extends zzcb implements Parcelable {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @c.a
    public static abstract class Builder {
        @RecentlyNonNull
        public abstract EvChargeAmenitySummary build();

        @RecentlyNonNull
        public abstract Builder setCoffee(@q0 ContentBlock contentBlock);

        @RecentlyNonNull
        public abstract Builder setDisclosureText(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setDisclosureTextLanguageCode(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setFlagContentUri(@q0 Uri uri);

        @RecentlyNonNull
        public abstract Builder setRestaurant(@q0 ContentBlock contentBlock);

        @RecentlyNonNull
        public abstract Builder setStore(@q0 ContentBlock contentBlock);
    }

    @RecentlyNonNull
    public static Builder builder(@RecentlyNonNull ContentBlock contentBlock) {
        zzab zzabVar = new zzab();
        zzabVar.zza(contentBlock);
        return zzabVar;
    }

    @RecentlyNullable
    public abstract ContentBlock getCoffee();

    @Override // com.google.android.libraries.places.api.model.zzcb
    @RecentlyNullable
    public abstract String getDisclosureText();

    @Override // com.google.android.libraries.places.api.model.zzcb
    @RecentlyNullable
    public abstract String getDisclosureTextLanguageCode();

    @Override // com.google.android.libraries.places.api.model.zzcb
    @RecentlyNullable
    public abstract Uri getFlagContentUri();

    @RecentlyNonNull
    public abstract ContentBlock getOverview();

    @RecentlyNullable
    public abstract ContentBlock getRestaurant();

    @RecentlyNullable
    public abstract ContentBlock getStore();
}