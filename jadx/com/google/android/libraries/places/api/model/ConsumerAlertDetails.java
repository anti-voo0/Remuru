package com.google.android.libraries.places.api.model;

import android.net.Uri;
import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import androidx.annotation.q0;
import r5.c;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@c
public abstract class ConsumerAlertDetails implements Parcelable {

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @c.a
    public static abstract class Builder {
        @RecentlyNonNull
        public abstract ConsumerAlertDetails build();

        @RecentlyNonNull
        public abstract Builder setAboutLinkTitle(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setAboutLinkUri(@q0 Uri uri);

        @RecentlyNonNull
        public abstract Builder setDescription(@q0 String str);

        @RecentlyNonNull
        public abstract Builder setTitle(@q0 String str);
    }

    @RecentlyNonNull
    public static Builder builder() {
        return new zzs();
    }

    @RecentlyNullable
    public abstract String getAboutLinkTitle();

    @RecentlyNullable
    public abstract Uri getAboutLinkUri();

    @RecentlyNullable
    public abstract String getDescription();

    @RecentlyNullable
    public abstract String getTitle();
}