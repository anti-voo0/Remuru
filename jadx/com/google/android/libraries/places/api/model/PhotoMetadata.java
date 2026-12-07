package com.google.android.libraries.places.api.model;

import android.net.Uri;
import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import androidx.annotation.g0;
import androidx.annotation.q0;
import com.google.common.base.j0;
import r5.c;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@c
public abstract class PhotoMetadata implements Parcelable {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @c.a
    public static abstract class Builder {
        @RecentlyNonNull
        public PhotoMetadata build() {
            PhotoMetadata photoMetadataZzd = zzd();
            int width = photoMetadataZzd.getWidth();
            j0.k(width >= 0, "Width must not be < 0, but was: %s.", width);
            int height = photoMetadataZzd.getHeight();
            j0.k(height >= 0, "Height must not be < 0, but was: %s.", height);
            j0.e(!photoMetadataZzd.zza().isEmpty(), "PhotoReference must not be empty.");
            return photoMetadataZzd;
        }

        @RecentlyNonNull
        public abstract String getAttributions();

        @RecentlyNullable
        public abstract AuthorAttributions getAuthorAttributions();

        @g0(from = 0)
        public abstract int getHeight();

        @g0(from = 0)
        public abstract int getWidth();

        @RecentlyNonNull
        public abstract Builder setAttributions(@RecentlyNonNull String str);

        @RecentlyNonNull
        public abstract Builder setAuthorAttributions(@q0 AuthorAttributions authorAttributions);

        @RecentlyNonNull
        public abstract Builder setHeight(@g0(from = 0) int i10);

        @RecentlyNonNull
        public abstract Builder setWidth(@g0(from = 0) int i10);

        @RecentlyNonNull
        public abstract Builder zzb(@q0 String str);

        @RecentlyNonNull
        public abstract Builder zzc(@q0 Uri uri);

        abstract PhotoMetadata zzd();
    }

    @RecentlyNonNull
    public static Builder builder(@RecentlyNonNull String str) {
        zzba zzbaVar = new zzba();
        zzbaVar.zza(str);
        zzbaVar.setWidth(0);
        zzbaVar.setHeight(0);
        zzbaVar.setAttributions("");
        return zzbaVar;
    }

    @RecentlyNonNull
    public abstract String getAttributions();

    @RecentlyNullable
    public abstract AuthorAttributions getAuthorAttributions();

    @g0(from = 0)
    public abstract int getHeight();

    @g0(from = 0)
    public abstract int getWidth();

    @RecentlyNonNull
    public abstract String zza();

    @RecentlyNullable
    public abstract String zzb();

    @RecentlyNullable
    public abstract Uri zzc();
}