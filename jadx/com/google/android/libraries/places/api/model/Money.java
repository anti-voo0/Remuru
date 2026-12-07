package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import com.google.common.base.j0;
import r5.c;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@c
public abstract class Money implements Parcelable {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @c.a
    public static abstract class Builder {
        @RecentlyNonNull
        public Money build() {
            long jLongValue = getUnits().longValue();
            Integer nanos = getNanos();
            if (jLongValue > 0) {
                j0.u(nanos.intValue() >= 0, "Unit is positive and nano must be positive or zero, but was: %s.", nanos);
            } else if (jLongValue < 0) {
                j0.u(nanos.intValue() <= 0, "Unit is negative and nano must be negative or zero, but was: %s.", nanos);
            }
            return zza();
        }

        @RecentlyNonNull
        public abstract Integer getNanos();

        @RecentlyNonNull
        public abstract Long getUnits();

        @RecentlyNonNull
        public abstract Builder setCurrencyCode(@RecentlyNonNull String str);

        @RecentlyNonNull
        public abstract Builder setNanos(@RecentlyNonNull Integer num);

        @RecentlyNonNull
        public abstract Builder setUnits(@RecentlyNonNull Long l10);

        abstract Money zza();
    }

    @RecentlyNonNull
    public static Money newInstance(@RecentlyNonNull String str, @RecentlyNonNull Long l10, @RecentlyNonNull Integer num) {
        zzao zzaoVar = new zzao();
        zzaoVar.setCurrencyCode(str);
        zzaoVar.setUnits(l10);
        zzaoVar.setNanos(num);
        return zzaoVar.build();
    }

    @RecentlyNonNull
    public abstract String getCurrencyCode();

    @RecentlyNonNull
    public abstract Integer getNanos();

    @RecentlyNonNull
    public abstract Long getUnits();
}