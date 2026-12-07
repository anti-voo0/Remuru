package com.google.android.libraries.places.api.model.kotlin;

import androidx.annotation.RecentlyNonNull;
import com.google.android.libraries.places.api.model.FuelPrice;
import com.google.android.libraries.places.api.model.Money;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"fuelPrice", "Lcom/google/android/libraries/places/api/model/FuelPrice;", "type", "Lcom/google/android/libraries/places/api/model/FuelPrice$FuelType;", "price", "Lcom/google/android/libraries/places/api/model/Money;", "updateTime", "Ljava/time/Instant;", "java.com.google.android.libraries.places.api.model.kotlin_kotlin_3p"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class FuelPriceKt {
    @l
    public static final FuelPrice fuelPrice(@RecentlyNonNull FuelPrice.FuelType type, @RecentlyNonNull Money price, @RecentlyNonNull Instant updateTime) {
        Intrinsics.p(type, "type");
        Intrinsics.p(price, "price");
        Intrinsics.p(updateTime, "updateTime");
        FuelPrice fuelPriceNewInstance = FuelPrice.newInstance(type, price, updateTime);
        Intrinsics.o(fuelPriceNewInstance, "newInstance(...)");
        return fuelPriceNewInstance;
    }
}