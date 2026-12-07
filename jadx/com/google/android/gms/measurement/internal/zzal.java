package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@22.1.0 */
/* JADX INFO: loaded from: classes4.dex */
enum zzal {
    UNSET('0'),
    REMOTE_DEFAULT('1'),
    REMOTE_DELEGATION('2'),
    MANIFEST('3'),
    INITIALIZATION('4'),
    API('5'),
    CHILD_ACCOUNT('6'),
    TCF('7'),
    REMOTE_ENFORCED_DEFAULT('8'),
    FAILSAFE('9');

    private final char zzl;

    zzal(char c10) {
        this.zzl = c10;
    }

    public static zzal zza(char c10) {
        for (zzal zzalVar : values()) {
            if (zzalVar.zzl == c10) {
                return zzalVar;
            }
        }
        return UNSET;
    }
}