package com.google.android.libraries.places.widget.internal.placedetails;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbm extends zzbq {

    @l
    private final Uri zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbm(@l Uri uri) {
        super(null);
        Intrinsics.p(uri, "uri");
        this.zza = uri;
    }

    @l
    public final Uri zza() {
        return this.zza;
    }
}