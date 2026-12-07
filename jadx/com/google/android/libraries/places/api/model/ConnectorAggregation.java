package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import androidx.annotation.q0;
import java.time.Instant;
import r5.c;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@c
public abstract class ConnectorAggregation implements Parcelable {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @c.a
    public static abstract class Builder {
        @RecentlyNonNull
        public abstract ConnectorAggregation build();

        @RecentlyNullable
        public abstract Instant getAvailabilityLastUpdateTime();

        @RecentlyNullable
        public abstract Integer getAvailableCount();

        @RecentlyNullable
        public abstract Integer getOutOfServiceCount();

        @RecentlyNonNull
        public abstract Builder setAvailabilityLastUpdateTime(@q0 Instant instant);

        @RecentlyNonNull
        public abstract Builder setAvailableCount(@q0 Integer num);

        @RecentlyNonNull
        public abstract Builder setCount(@RecentlyNonNull Integer num);

        @RecentlyNonNull
        public abstract Builder setMaxChargeRateKw(@RecentlyNonNull Double d10);

        @RecentlyNonNull
        public abstract Builder setOutOfServiceCount(@q0 Integer num);

        @RecentlyNonNull
        public abstract Builder setType(@RecentlyNonNull EVConnectorType eVConnectorType);
    }

    @RecentlyNonNull
    public static Builder builder(@RecentlyNonNull EVConnectorType eVConnectorType, @RecentlyNonNull Double d10, @RecentlyNonNull Integer num) {
        zzo zzoVar = new zzo();
        zzoVar.setType(eVConnectorType);
        zzoVar.setMaxChargeRateKw(d10);
        zzoVar.setCount(num);
        return zzoVar;
    }

    @RecentlyNullable
    public abstract Instant getAvailabilityLastUpdateTime();

    @RecentlyNullable
    public abstract Integer getAvailableCount();

    @RecentlyNonNull
    public abstract Integer getCount();

    @RecentlyNonNull
    public abstract Double getMaxChargeRateKw();

    @RecentlyNullable
    public abstract Integer getOutOfServiceCount();

    @RecentlyNonNull
    public abstract EVConnectorType getType();
}