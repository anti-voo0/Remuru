package com.google.android.libraries.places.internal;

import android.os.Build;
import dalvik.system.VMStack;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzvp extends zzvj {
    private static final boolean zza = zza.zza();
    private static final boolean zzb;
    private static final zzvi zzc;

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    final class zza {
        zza() {
        }

        static boolean zza() {
            return zzvp.zzp();
        }
    }

    static {
        String str = Build.FINGERPRINT;
        boolean z10 = true;
        if (str != null && !"robolectric".equals(str)) {
            z10 = false;
        }
        zzb = z10;
        zzc = new zzvi() { // from class: com.google.android.libraries.places.internal.zzvp.1
            @Override // com.google.android.libraries.places.internal.zzvi
            public String zza(Class<? extends zzso<?>> cls) {
                StackTraceElement stackTraceElementZza;
                if (zzvp.zza) {
                    try {
                        if (cls.equals(zzvp.zzr())) {
                            return VMStack.getStackClass2().getName();
                        }
                    } catch (Throwable unused) {
                    }
                }
                if (!zzvp.zzb || (stackTraceElementZza = zzww.zza(cls, 1)) == null) {
                    return null;
                }
                return stackTraceElementZza.getClassName();
            }

            @Override // com.google.android.libraries.places.internal.zzvi
            public zzti zzb(Class<?> cls, int i10) {
                return zzti.zza;
            }
        };
    }

    static boolean zzp() {
        try {
            Class.forName("dalvik.system.VMStack").getMethod("getStackClass2", null);
            return zza.class.getName().equals(zzq());
        } catch (Throwable unused) {
            return false;
        }
    }

    static String zzq() {
        try {
            return VMStack.getStackClass2().getName();
        } catch (Throwable unused) {
            return null;
        }
    }

    static Class<?> zzr() {
        return VMStack.getStackClass2();
    }

    @Override // com.google.android.libraries.places.internal.zzvj
    protected zzvi zzc() {
        return zzc;
    }

    @Override // com.google.android.libraries.places.internal.zzvj
    protected zzul zze(String str) {
        return zzvu.zze(str);
    }

    @Override // com.google.android.libraries.places.internal.zzvj
    protected zzvz zzg() {
        return zzvv.zza();
    }

    @Override // com.google.android.libraries.places.internal.zzvj
    protected String zzn() {
        return "platform: Android";
    }
}