package com.google.android.gms.internal.common;

import org.jspecify.nullness.NullMarked;
import tb.a;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.3.0 */
/* JADX INFO: loaded from: classes4.dex */
@NullMarked
public final class zzq {
    static final CharSequence zza(@a Object obj, String str) {
        obj.getClass();
        return obj instanceof CharSequence ? (CharSequence) obj : obj.toString();
    }
}