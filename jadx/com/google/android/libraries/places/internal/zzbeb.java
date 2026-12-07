package com.google.android.libraries.places.internal;

import java.util.Map;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzbeb implements Map.Entry {
    private final Map.Entry zza;

    /* synthetic */ zzbeb(Map.Entry entry, byte[] bArr) {
        this.zza = entry;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.zza.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (((zzbed) this.zza.getValue()) == null) {
            return null;
        }
        throw null;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (obj instanceof zzbet) {
            return ((zzbed) this.zza.getValue()).zza((zzbet) obj);
        }
        throw new IllegalArgumentException("LazyField now only used for MessageSet, and the value of MessageSet must be an instance of MessageLite");
    }

    public final zzbed zza() {
        return (zzbed) this.zza.getValue();
    }
}