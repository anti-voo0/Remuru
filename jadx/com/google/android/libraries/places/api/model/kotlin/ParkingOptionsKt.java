package com.google.android.libraries.places.api.model.kotlin;

import androidx.annotation.RecentlyNonNull;
import com.google.android.libraries.places.api.model.ParkingOptions;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a#\u0010\u0000\u001a\u00020\u00012\u001b\b\u0002\u0010\u0002\u001a\u0015\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0003¢\u0006\u0002\b\u0006¨\u0006\u0007"}, d2 = {"parkingOptions", "Lcom/google/android/libraries/places/api/model/ParkingOptions;", "actions", "Lkotlin/Function1;", "Lcom/google/android/libraries/places/api/model/ParkingOptions$Builder;", "", "Lkotlin/ExtensionFunctionType;", "java.com.google.android.libraries.places.api.model.kotlin_kotlin_3p"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ParkingOptionsKt {
    @l
    public static final ParkingOptions parkingOptions(@m Function1<? super ParkingOptions.Builder, Unit> function1) {
        ParkingOptions.Builder builder = ParkingOptions.builder();
        if (function1 != null) {
            function1.invoke(builder);
        }
        ParkingOptions parkingOptionsBuild = builder.build();
        Intrinsics.o(parkingOptionsBuild, "build(...)");
        return parkingOptionsBuild;
    }

    @RecentlyNonNull
    public static /* synthetic */ ParkingOptions parkingOptions$default(@RecentlyNonNull Function1 function1, int i10, @RecentlyNonNull Object obj) {
        if (1 == (i10 & 1)) {
            function1 = null;
        }
        return parkingOptions(function1);
    }
}