package com.google.android.libraries.places.internal;

import com.google.common.escape.h;
import com.google.common.escape.i;
import kotlin.text.Typography;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzxc {
    public static final /* synthetic */ int zza = 0;
    private static final h zzb;

    static {
        i.b bVarA = i.a();
        bVarA.b('\"', "&quot;");
        bVarA.b('\'', "&#39;");
        bVarA.b(Typography.f108789d, "&amp;");
        bVarA.b(Typography.f108790e, "&lt;");
        bVarA.b(Typography.f108791f, "&gt;");
        zzb = bVarA.c();
    }

    static String zza(String str) {
        return zzb.b(str);
    }
}