package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import java.time.Instant;
import r5.c;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@c
public abstract class FuelPrice implements Parcelable {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @c.a
    public static abstract class Builder {
        @RecentlyNonNull
        public abstract FuelPrice build();

        @RecentlyNonNull
        public abstract Builder setPrice(@RecentlyNonNull Money money);

        @RecentlyNonNull
        public abstract Builder setType(@RecentlyNonNull FuelType fuelType);

        @RecentlyNonNull
        public abstract Builder setUpdateTime(@RecentlyNonNull Instant instant);
    }

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    public enum FuelType implements Parcelable {
        FUEL_TYPE_UNSPECIFIED,
        DIESEL,
        REGULAR_UNLEADED,
        MIDGRADE,
        PREMIUM,
        SP91,
        SP91_E10,
        SP92,
        SP95,
        SP95_E10,
        SP98,
        SP99,
        SP100,
        LPG,
        E80,
        E85,
        METHANE,
        BIO_DIESEL,
        TRUCK_DIESEL;


        @RecentlyNonNull
        public static final Parcelable.Creator<FuelType> CREATOR = new zzfq();

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@RecentlyNonNull Parcel parcel, int i10) {
            parcel.writeString(name());
        }
    }

    @RecentlyNonNull
    public static FuelPrice newInstance(@RecentlyNonNull FuelType fuelType, @RecentlyNonNull Money money, @RecentlyNonNull Instant instant) {
        zzaf zzafVar = new zzaf();
        zzafVar.setType(fuelType);
        zzafVar.setPrice(money);
        zzafVar.setUpdateTime(instant);
        return zzafVar.build();
    }

    @RecentlyNonNull
    public abstract Money getPrice();

    @RecentlyNonNull
    public abstract FuelType getType();

    @RecentlyNonNull
    public abstract Instant getUpdateTime();
}