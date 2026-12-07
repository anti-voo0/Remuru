package com.google.android.libraries.places.api.net.kotlin;

import androidx.annotation.RecentlyNonNull;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u001a3\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u001b\b\u0002\u0010\u0005\u001a\u0015\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u0006¢\u0006\u0002\b\tH\u0007¨\u0006\n"}, d2 = {"findCurrentPlaceRequest", "Lcom/google/android/libraries/places/api/net/FindCurrentPlaceRequest;", "placeFields", "", "Lcom/google/android/libraries/places/api/model/Place$Field;", "actions", "Lkotlin/Function1;", "Lcom/google/android/libraries/places/api/net/FindCurrentPlaceRequest$Builder;", "", "Lkotlin/ExtensionFunctionType;", "java.com.google.android.libraries.places.api.net.kotlin_kotlin_3p"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class FindCurrentPlaceRequestKt {
    @Deprecated(message = "Replaced with new API.", replaceWith = @ReplaceWith(expression = "searchNearbyRequest", imports = {"com.google.android.libraries.places.api.net.kotlin.searchNearbyRequest", "com.google.android.libraries.places.api.net.kotlin.awaitSearchNearby"}))
    @l
    public static final FindCurrentPlaceRequest findCurrentPlaceRequest(@RecentlyNonNull List<? extends Place.Field> placeFields, @m Function1<? super FindCurrentPlaceRequest.Builder, Unit> function1) {
        Intrinsics.p(placeFields, "placeFields");
        FindCurrentPlaceRequest.Builder builder = FindCurrentPlaceRequest.builder(placeFields);
        if (function1 != null) {
            function1.invoke(builder);
        }
        FindCurrentPlaceRequest findCurrentPlaceRequestBuild = builder.build();
        Intrinsics.o(findCurrentPlaceRequestBuild, "build(...)");
        return findCurrentPlaceRequestBuild;
    }

    @RecentlyNonNull
    public static /* synthetic */ FindCurrentPlaceRequest findCurrentPlaceRequest$default(@RecentlyNonNull List list, @RecentlyNonNull Function1 function1, int i10, @RecentlyNonNull Object obj) {
        if ((i10 & 2) != 0) {
            function1 = null;
        }
        return findCurrentPlaceRequest(list, function1);
    }
}