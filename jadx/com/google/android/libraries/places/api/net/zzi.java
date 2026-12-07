package com.google.android.libraries.places.api.net;

import android.net.Uri;
import androidx.annotation.q0;
import androidx.fragment.app.v0;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzi extends FetchResolvedPhotoUriResponse {

    @q0
    private final Uri zza;

    zzi(@q0 Uri uri) {
        this.zza = uri;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FetchResolvedPhotoUriResponse)) {
            return false;
        }
        FetchResolvedPhotoUriResponse fetchResolvedPhotoUriResponse = (FetchResolvedPhotoUriResponse) obj;
        Uri uri = this.zza;
        return uri == null ? fetchResolvedPhotoUriResponse.getUri() == null : uri.equals(fetchResolvedPhotoUriResponse.getUri());
    }

    @Override // com.google.android.libraries.places.api.net.FetchResolvedPhotoUriResponse
    @q0
    public final Uri getUri() {
        return this.zza;
    }

    public final int hashCode() {
        Uri uri = this.zza;
        return (uri == null ? 0 : uri.hashCode()) ^ 1000003;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zza);
        return v0.a(new StringBuilder(strValueOf.length() + 35), "FetchResolvedPhotoUriResponse{uri=", strValueOf, "}");
    }
}