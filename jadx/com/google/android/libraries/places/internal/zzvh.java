package com.google.android.libraries.places.internal;

import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzvh {
    private static final zzvj zza = zzb(zzvj.zzd);

    private static zzvj zzb(String[] strArr) {
        zzvp zzvpVar;
        try {
            zzvpVar = zzvq.zza;
        } catch (NoClassDefFoundError unused) {
            zzvpVar = null;
        }
        if (zzvpVar != null) {
            return zzvpVar;
        }
        StringBuilder sb2 = new StringBuilder();
        for (String str : strArr) {
            try {
                return (zzvj) Class.forName(str).getConstructor(null).newInstance(null);
            } catch (Throwable th) {
                th = th;
                sb2.append('\n');
                sb2.append(str);
                sb2.append(": ");
                if (th instanceof InvocationTargetException) {
                    th = th.getCause();
                }
                sb2.append(th);
            }
        }
        throw new IllegalStateException(sb2.insert(0, "No logging platforms found:").toString());
    }
}