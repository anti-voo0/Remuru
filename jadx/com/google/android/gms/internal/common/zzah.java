package com.google.android.gms.internal.common;

import org.jspecify.nullness.NullMarked;
import y5.a;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes4.dex */
@NullMarked
public final class zzah {
    @a
    static Object[] zza(Object[] objArr, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (objArr[i11] == null) {
                throw new NullPointerException(android.support.v4.media.a.a("at index ", i11));
            }
        }
        return objArr;
    }
}