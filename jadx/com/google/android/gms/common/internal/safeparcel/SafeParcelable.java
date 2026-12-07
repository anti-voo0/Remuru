package com.google.android.gms.common.internal.safeparcel;

import android.os.Parcelable;
import androidx.annotation.o0;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes4.dex */
public interface SafeParcelable extends Parcelable {

    @o0
    public static final String NULL = "SAFE_PARCELABLE_NULL_STRING";

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public @interface Class {
        @o0
        String creator();

        boolean creatorIsFinal() default true;

        boolean doNotParcelTypeDefaultValues() default false;

        boolean validate() default false;
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public @interface Constructor {
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public @interface Field {
        @o0
        String defaultValue() default "SAFE_PARCELABLE_NULL_STRING";

        @o0
        String defaultValueUnchecked() default "SAFE_PARCELABLE_NULL_STRING";

        @o0
        String getter() default "SAFE_PARCELABLE_NULL_STRING";

        int id();

        @o0
        String type() default "SAFE_PARCELABLE_NULL_STRING";
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public @interface Indicator {
        @o0
        String getter() default "SAFE_PARCELABLE_NULL_STRING";
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public @interface Param {
        int id();
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public @interface RemovedParam {
        @o0
        String defaultValue() default "SAFE_PARCELABLE_NULL_STRING";

        @o0
        String defaultValueUnchecked() default "SAFE_PARCELABLE_NULL_STRING";

        int id();
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public @interface Reserved {
        @o0
        int[] value();
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
    public @interface VersionField {
        @o0
        String getter() default "SAFE_PARCELABLE_NULL_STRING";

        int id();

        @o0
        String type() default "SAFE_PARCELABLE_NULL_STRING";
    }
}