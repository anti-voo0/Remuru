package com.google.android.libraries.places.api.model.kotlin;

import androidx.annotation.RecentlyNonNull;
import com.google.android.libraries.places.api.model.Leg;
import java.time.Duration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\u001a\u0016\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"leg", "Lcom/google/android/libraries/places/api/model/Leg;", "duration", "Ljava/time/Duration;", "distanceMeters", "", "java.com.google.android.libraries.places.api.model.kotlin_kotlin_3p"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class LegKt {
    @l
    public static final Leg leg(@RecentlyNonNull Duration duration, int i10) {
        Intrinsics.p(duration, "duration");
        Leg legNewInstance = Leg.newInstance(duration, i10);
        Intrinsics.o(legNewInstance, "newInstance(...)");
        return legNewInstance;
    }
}