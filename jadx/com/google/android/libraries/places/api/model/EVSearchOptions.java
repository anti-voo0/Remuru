package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import androidx.annotation.q0;
import java.util.List;
import r5.c;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@c
public abstract class EVSearchOptions implements Parcelable {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @c.a
    public static abstract class Builder {
        @RecentlyNonNull
        public abstract EVSearchOptions build();

        @RecentlyNullable
        public abstract List<EVConnectorType> getConnectorTypes();

        @RecentlyNullable
        public abstract Double getMinimumChargingRateKw();

        @RecentlyNonNull
        public abstract Builder setConnectorTypes(@q0 List<EVConnectorType> list);

        @RecentlyNonNull
        public abstract Builder setMinimumChargingRateKw(@q0 Double d10);
    }

    @RecentlyNonNull
    public static Builder builder() {
        return new zzy();
    }

    @RecentlyNullable
    public abstract List<EVConnectorType> getConnectorTypes();

    @RecentlyNullable
    public abstract Double getMinimumChargingRateKw();
}