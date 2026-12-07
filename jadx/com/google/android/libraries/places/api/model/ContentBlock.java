package com.google.android.libraries.places.api.model;

import android.annotation.SuppressLint;
import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import androidx.annotation.q0;
import com.google.common.collect.k6;
import java.util.List;
import r5.c;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@c
public abstract class ContentBlock implements Parcelable {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @c.a
    public static abstract class Builder {
        @RecentlyNonNull
        @SuppressLint({"AmbiguousGranuleClass"})
        public ContentBlock build() {
            List listZza = zza();
            if (listZza != null) {
                setReferencedPlaceResourceNames(k6.z(listZza));
            }
            List listZzb = zzb();
            if (listZzb != null) {
                setReferencedPlaceIds(k6.z(listZzb));
            }
            return zzc();
        }

        @RecentlyNonNull
        public abstract Builder setContent(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setContentLanguageCode(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setReferencedPlaceIds(@q0 List<String> list);

        @RecentlyNonNull
        public abstract Builder setReferencedPlaceResourceNames(@q0 List<String> list);

        @q0
        abstract List zza();

        @q0
        abstract List zzb();

        abstract ContentBlock zzc();
    }

    @RecentlyNonNull
    public static Builder builder() {
        return new zzu();
    }

    @RecentlyNullable
    public abstract String getContent();

    @RecentlyNullable
    public abstract String getContentLanguageCode();

    @RecentlyNullable
    public abstract List<String> getReferencedPlaceIds();

    @RecentlyNullable
    public abstract List<String> getReferencedPlaceResourceNames();
}