package com.google.android.libraries.places.internal;

import androidx.annotation.q0;
import com.google.common.collect.k6;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzkg {

    @q0
    private String description;

    @q0
    private Integer distanceMeters;

    @q0
    private zzb[] matchedSubstrings;

    @q0
    private String placeId;

    @q0
    private zza structuredFormatting;

    @q0
    private String[] types;

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    class zza {

        @q0
        private String mainText;

        @q0
        private zzb[] mainTextMatchedSubstrings;

        @q0
        private String secondaryText;

        @q0
        private zzb[] secondaryTextMatchedSubstrings;

        zza() {
        }

        @q0
        final String zza() {
            return this.mainText;
        }

        @q0
        final String zzb() {
            return this.secondaryText;
        }

        final k6 zzc() {
            zzb[] zzbVarArr = this.mainTextMatchedSubstrings;
            return zzbVarArr != null ? k6.E(zzbVarArr) : k6.I();
        }

        final k6 zzd() {
            zzb[] zzbVarArr = this.secondaryTextMatchedSubstrings;
            return zzbVarArr != null ? k6.E(zzbVarArr) : k6.I();
        }
    }

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    class zzb {

        @q0
        Integer length;

        @q0
        Integer offset;

        zzb() {
        }
    }

    zzkg() {
    }

    @q0
    final String zza() {
        return this.description;
    }

    @q0
    final Integer zzb() {
        return this.distanceMeters;
    }

    @q0
    final String zzc() {
        return this.placeId;
    }

    @q0
    final zza zzd() {
        return this.structuredFormatting;
    }

    final k6 zze() {
        String[] strArr = this.types;
        return strArr != null ? k6.E(strArr) : k6.I();
    }

    final k6 zzf() {
        zzb[] zzbVarArr = this.matchedSubstrings;
        return zzbVarArr != null ? k6.E(zzbVarArr) : k6.I();
    }
}