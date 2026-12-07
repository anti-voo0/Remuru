package com.google.android.libraries.places.internal;

import java.util.logging.Logger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import qd.l;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class zzcfb {
    public static final /* synthetic */ int zza = 0;

    static {
        Logger.getLogger("okio.Okio");
    }

    public static final boolean zza(@l AssertionError assertionError) {
        String message;
        Intrinsics.p(assertionError, "<this>");
        return (assertionError.getCause() == null || (message = assertionError.getMessage()) == null || !StringsKt.n3(message, "getsockname failed", false, 2, null)) ? false : true;
    }
}