package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import java.util.List;
import r5.c;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@c
public abstract class EVChargeOptions implements Parcelable {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @c.a
    public static abstract class Builder {
        @RecentlyNonNull
        public abstract EVChargeOptions build();

        @RecentlyNonNull
        public abstract Builder setConnectorAggregations(@RecentlyNonNull List<ConnectorAggregation> list);

        @RecentlyNonNull
        public abstract Builder setConnectorCount(@RecentlyNonNull Integer num);
    }

    @RecentlyNonNull
    public static EVChargeOptions newInstance(@RecentlyNonNull Integer num, @RecentlyNonNull List<ConnectorAggregation> list) {
        zzw zzwVar = new zzw();
        zzwVar.setConnectorCount(num);
        zzwVar.setConnectorAggregations(list);
        return zzwVar.build();
    }

    @RecentlyNonNull
    public abstract List<ConnectorAggregation> getConnectorAggregations();

    @RecentlyNonNull
    public abstract Integer getConnectorCount();
}