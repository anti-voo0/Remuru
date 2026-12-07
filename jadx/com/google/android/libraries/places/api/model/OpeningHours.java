package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import androidx.annotation.q0;
import com.google.common.base.j0;
import com.google.common.collect.k6;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import r5.c;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@c
public abstract class OpeningHours implements Parcelable {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @c.a
    public static abstract class Builder {
        @RecentlyNonNull
        public OpeningHours build() {
            OpeningHours openingHoursZzd = zzd();
            Iterator<String> it = openingHoursZzd.getWeekdayText().iterator();
            while (it.hasNext()) {
                j0.e(!TextUtils.isEmpty(it.next()), "WeekdayText must not contain null or empty values.");
            }
            setPeriods(k6.z(openingHoursZzd.getPeriods()));
            setWeekdayText(k6.z(openingHoursZzd.getWeekdayText()));
            setSpecialDays(k6.z(openingHoursZzd.getSpecialDays()));
            return zzd();
        }

        @RecentlyNullable
        public abstract HoursType getHoursType();

        @RecentlyNonNull
        public abstract List<Period> getPeriods();

        @RecentlyNonNull
        public abstract List<SpecialDay> getSpecialDays();

        @RecentlyNonNull
        public abstract List<String> getWeekdayText();

        @RecentlyNonNull
        public abstract Builder setHoursType(@q0 HoursType hoursType);

        @RecentlyNonNull
        public abstract Builder setPeriods(@RecentlyNonNull List<Period> list);

        @RecentlyNonNull
        public abstract Builder setSpecialDays(@RecentlyNonNull List<SpecialDay> list);

        @RecentlyNonNull
        public abstract Builder setWeekdayText(@RecentlyNonNull List<String> list);

        @RecentlyNonNull
        public abstract Builder zza(@q0 Boolean bool);

        @RecentlyNonNull
        public abstract Builder zzb(@q0 Instant instant);

        @RecentlyNonNull
        public abstract Builder zzc(@q0 Instant instant);

        abstract OpeningHours zzd();
    }

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    public enum HoursType implements Parcelable {
        ACCESS,
        BREAKFAST,
        BRUNCH,
        DELIVERY,
        DINNER,
        DRIVE_THROUGH,
        HAPPY_HOUR,
        KITCHEN,
        LUNCH,
        ONLINE_SERVICE_HOURS,
        PICKUP,
        SENIOR_HOURS,
        TAKEOUT;


        @RecentlyNonNull
        public static final Parcelable.Creator<HoursType> CREATOR = new zzft();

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
    public static Builder builder() {
        zzas zzasVar = new zzas();
        zzasVar.setPeriods(new ArrayList());
        zzasVar.setSpecialDays(new ArrayList());
        zzasVar.setWeekdayText(new ArrayList());
        return zzasVar;
    }

    @RecentlyNullable
    public abstract HoursType getHoursType();

    @RecentlyNonNull
    public abstract List<Period> getPeriods();

    @RecentlyNonNull
    public abstract List<SpecialDay> getSpecialDays();

    @RecentlyNonNull
    public abstract List<String> getWeekdayText();

    @RecentlyNullable
    public abstract Boolean zza();

    @RecentlyNullable
    public abstract Instant zzb();

    @RecentlyNullable
    public abstract Instant zzc();
}