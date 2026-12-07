package com.google.android.libraries.places.internal;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public enum zzcch {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2");

    private final String zze;

    zzcch(String str) {
        this.zze = str;
    }

    public static zzcch zza(String str) throws IOException {
        zzcch zzcchVar = HTTP_1_0;
        if (str.equals(zzcchVar.zze)) {
            return zzcchVar;
        }
        zzcch zzcchVar2 = HTTP_1_1;
        if (str.equals(zzcchVar2.zze)) {
            return zzcchVar2;
        }
        zzcch zzcchVar3 = HTTP_2;
        if (str.equals(zzcchVar3.zze)) {
            return zzcchVar3;
        }
        zzcch zzcchVar4 = SPDY_3;
        if (str.equals(zzcchVar4.zze)) {
            return zzcchVar4;
        }
        throw new IOException("Unexpected protocol: ".concat(str));
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.zze;
    }
}