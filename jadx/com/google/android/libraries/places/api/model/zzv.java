package com.google.android.libraries.places.api.model;

import androidx.annotation.q0;
import androidx.constraintlayout.core.dsl.p;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
abstract class zzv extends ContentBlock {

    @q0
    private final String zza;

    @q0
    private final String zzb;

    @q0
    private final List zzc;

    @q0
    private final List zzd;

    zzv(@q0 String str, @q0 String str2, @q0 List list, @q0 List list2) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = list;
        this.zzd = list2;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ContentBlock) {
            ContentBlock contentBlock = (ContentBlock) obj;
            String str = this.zza;
            if (str != null ? str.equals(contentBlock.getContent()) : contentBlock.getContent() == null) {
                String str2 = this.zzb;
                if (str2 != null ? str2.equals(contentBlock.getContentLanguageCode()) : contentBlock.getContentLanguageCode() == null) {
                    List list = this.zzc;
                    if (list != null ? list.equals(contentBlock.getReferencedPlaceResourceNames()) : contentBlock.getReferencedPlaceResourceNames() == null) {
                        List list2 = this.zzd;
                        if (list2 != null ? list2.equals(contentBlock.getReferencedPlaceIds()) : contentBlock.getReferencedPlaceIds() == null) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.libraries.places.api.model.ContentBlock
    @q0
    public final String getContent() {
        return this.zza;
    }

    @Override // com.google.android.libraries.places.api.model.ContentBlock
    @q0
    public final String getContentLanguageCode() {
        return this.zzb;
    }

    @Override // com.google.android.libraries.places.api.model.ContentBlock
    @q0
    public final List<String> getReferencedPlaceIds() {
        return this.zzd;
    }

    @Override // com.google.android.libraries.places.api.model.ContentBlock
    @q0
    public final List<String> getReferencedPlaceResourceNames() {
        return this.zzc;
    }

    public final int hashCode() {
        String str = this.zza;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.zzb;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        int i10 = iHashCode ^ 1000003;
        List list = this.zzc;
        int iHashCode3 = ((((i10 * 1000003) ^ iHashCode2) * 1000003) ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.zzd;
        return iHashCode3 ^ (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        List list = this.zzd;
        String strValueOf = String.valueOf(this.zzc);
        String strValueOf2 = String.valueOf(list);
        String str = this.zza;
        int length = String.valueOf(str).length();
        String str2 = this.zzb;
        int length2 = String.valueOf(str2).length();
        StringBuilder sb2 = new StringBuilder(length + 43 + length2 + 31 + strValueOf.length() + 21 + strValueOf2.length() + 1);
        p.a(sb2, "ContentBlock{content=", str, ", contentLanguageCode=", str2);
        p.a(sb2, ", referencedPlaceResourceNames=", strValueOf, ", referencedPlaceIds=", strValueOf2);
        sb2.append("}");
        return sb2.toString();
    }
}