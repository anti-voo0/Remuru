package com.google.android.libraries.places.api.model;

import android.net.Uri;
import android.os.Parcelable;
import androidx.annotation.q0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzcb implements Parcelable {
    @q0
    public abstract String getDisclosureText();

    @q0
    public abstract String getDisclosureTextLanguageCode();

    @q0
    public abstract Uri getFlagContentUri();
}