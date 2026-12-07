package com.google.android.libraries.places.api.model;

import android.net.Uri;
import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import androidx.annotation.q0;
import com.google.android.libraries.places.internal.zzxe;
import com.google.android.libraries.places.internal.zzxf;
import com.google.android.libraries.places.internal.zzxh;
import com.google.android.libraries.places.internal.zzxi;
import com.google.common.base.j0;
import r5.c;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@c
public abstract class Review implements Parcelable {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @c.a
    public static abstract class Builder {
        @RecentlyNonNull
        public Review build() {
            Double rating = zzd().getRating();
            boolean z10 = false;
            if (rating.doubleValue() >= 1.0d && rating.doubleValue() <= 5.0d) {
                z10 = true;
            }
            j0.u(z10, "Rating must between 1.0 and 5.0 (inclusive), but was: %s.", rating);
            return zzd();
        }

        @RecentlyNullable
        public abstract String getOriginalText();

        @RecentlyNullable
        public abstract String getOriginalTextLanguageCode();

        @RecentlyNullable
        public abstract String getPublishTime();

        @RecentlyNullable
        public abstract String getRelativePublishTimeDescription();

        @RecentlyNullable
        public abstract String getText();

        @RecentlyNullable
        public abstract String getTextLanguageCode();

        @RecentlyNonNull
        public abstract Builder setFlagContentUri(@q0 Uri uri);

        @RecentlyNonNull
        public abstract Builder setOriginalText(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setOriginalTextLanguageCode(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setPublishTime(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setRelativePublishTimeDescription(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setText(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setTextLanguageCode(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setVisitDate(@q0 LocalDate localDate);

        abstract Builder zzb(AuthorAttribution authorAttribution);

        abstract Builder zzc(String str);

        abstract Review zzd();
    }

    @RecentlyNonNull
    public static Builder builder(@RecentlyNonNull Double d10, @RecentlyNonNull AuthorAttribution authorAttribution) {
        String uri = authorAttribution.getUri();
        if (uri == null) {
            uri = "";
        }
        if (uri.startsWith("//")) {
            uri = "https:".concat(uri);
        }
        zzxf zzxfVar = new zzxf("a");
        int i10 = zzxi.zza;
        zzxfVar.zza(zzxi.zza(uri, zzxh.zza));
        zzxfVar.zzb(authorAttribution.getName());
        zzxe zzxeVarZzc = zzxfVar.zzc();
        zzbl zzblVar = new zzbl();
        zzblVar.zza(d10);
        zzblVar.zzb(authorAttribution);
        zzblVar.zzc(zzxeVarZzc.zza());
        return zzblVar;
    }

    @RecentlyNonNull
    public abstract String getAttribution();

    @RecentlyNonNull
    public abstract AuthorAttribution getAuthorAttribution();

    @RecentlyNullable
    public abstract Uri getFlagContentUri();

    @RecentlyNullable
    public abstract String getOriginalText();

    @RecentlyNullable
    public abstract String getOriginalTextLanguageCode();

    @RecentlyNullable
    public abstract String getPublishTime();

    @RecentlyNonNull
    public abstract Double getRating();

    @RecentlyNullable
    public abstract String getRelativePublishTimeDescription();

    @RecentlyNullable
    public abstract String getText();

    @RecentlyNullable
    public abstract String getTextLanguageCode();

    @RecentlyNullable
    public abstract LocalDate getVisitDate();
}