package com.google.android.gms.internal.measurement;

import android.net.Uri;
import androidx.camera.core.k;
import androidx.collection.o3;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzig implements zzil {
    private final o3<String, o3<String, String>> zza;

    zzig(o3<String, o3<String, String>> o3Var) {
        this.zza = o3Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0018 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x000e  */
    @Override // com.google.android.gms.internal.measurement.zzil
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String zza(Uri uri, String str, String str2, String str3) {
        o3 o3Var;
        if (uri == null) {
            if (str == null) {
                o3Var = null;
            }
            if (o3Var != null) {
                return null;
            }
            if (str2 != null) {
                str3 = k.a(str2, str3);
            }
            return (String) o3Var.get(str3);
        }
        str = uri.toString();
        o3<String, o3<String, String>> o3Var2 = this.zza;
        if (o3Var2 != null) {
            o3Var = (o3) o3Var2.get(str);
        }
        if (o3Var != null) {
        }
    }
}