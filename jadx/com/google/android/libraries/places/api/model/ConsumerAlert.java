package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import androidx.annotation.q0;
import r5.c;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@c
public abstract class ConsumerAlert implements Parcelable {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @c.a
    public static abstract class Builder {
        @RecentlyNonNull
        public abstract ConsumerAlert build();

        @RecentlyNonNull
        public abstract Builder setDetails(@q0 ConsumerAlertDetails consumerAlertDetails);

        @RecentlyNonNull
        public abstract Builder setLanguageCode(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setOverview(@q0 String str);
    }

    @RecentlyNonNull
    public static Builder builder() {
        return new zzq();
    }

    @RecentlyNullable
    public abstract ConsumerAlertDetails getDetails();

    @RecentlyNullable
    public abstract String getLanguageCode();

    @RecentlyNullable
    public abstract String getOverview();
}