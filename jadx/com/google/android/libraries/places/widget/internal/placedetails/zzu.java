package com.google.android.libraries.places.widget.internal.placedetails;

import android.content.Context;
import com.google.android.libraries.places.R;
import com.google.android.libraries.places.api.model.ConnectorAggregation;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzu {
    @m
    public static final String zza(@l List list, @l Context context, @m Instant instant) {
        Intrinsics.p(list, "<this>");
        Intrinsics.p(context, "context");
        if (instant == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Instant availabilityLastUpdateTime = ((ConnectorAggregation) it.next()).getAvailabilityLastUpdateTime();
            if (availabilityLastUpdateTime != null) {
                arrayList.add(availabilityLastUpdateTime);
            }
        }
        Instant instant2 = (Instant) CollectionsKt.U3(arrayList);
        if (instant2 == null) {
            return null;
        }
        Duration durationBetween = Duration.between(instant2, instant);
        Intrinsics.o(durationBetween, "between(...)");
        if (durationBetween.toDays() > 0) {
            return context.getString(R.string.places_ev_charging_last_updated_days, Long.valueOf(durationBetween.toDays()));
        }
        if (durationBetween.toHours() > 0) {
            return context.getString(R.string.places_ev_charging_last_updated_hours, Long.valueOf(durationBetween.toHours()));
        }
        if (durationBetween.toMinutes() > 0) {
            return context.getString(R.string.places_ev_charging_last_updated_minutes, Long.valueOf(durationBetween.toMinutes()));
        }
        if (durationBetween.toMillis() / 1000 < 0) {
            return null;
        }
        return context.getString(R.string.places_ev_charging_last_updated_now);
    }
}