package com.google.android.libraries.places.widget.internal.placedetails;

import com.google.android.libraries.places.api.model.FuelPrice;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.time.temporal.TemporalUnit;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzz {
    public static final boolean zza(@l FuelPrice.FuelType fuelType) {
        Intrinsics.p(fuelType, "<this>");
        return fuelType == FuelPrice.FuelType.REGULAR_UNLEADED || fuelType == FuelPrice.FuelType.MIDGRADE || fuelType == FuelPrice.FuelType.PREMIUM || fuelType == FuelPrice.FuelType.DIESEL;
    }

    public static final boolean zzb(@l FuelPrice fuelPrice, @m Instant instant) {
        Intrinsics.p(fuelPrice, "<this>");
        if (instant == null) {
            return false;
        }
        Instant instantMinus = instant.minus(24L, (TemporalUnit) ChronoUnit.HOURS);
        Intrinsics.o(instantMinus, "minus(...)");
        return fuelPrice.getUpdateTime().isBefore(instantMinus);
    }
}