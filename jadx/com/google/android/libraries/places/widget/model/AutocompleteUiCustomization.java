package com.google.android.libraries.places.widget.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import androidx.annotation.RecentlyNullable;
import androidx.annotation.h1;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u001a2\u00020\u0001:\u0002\u001a\u001bB;\b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\b\u0010\u0012\u001a\u00020\nH\u0016J\n\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0007J\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005J\n\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0007J\b\u0010\b\u001a\u0004\u0018\u00010\u0005J\u000f\u0010\t\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0002\u0010\u0013J\u0006\u0010\u0014\u001a\u00020\nJ\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\nR\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\r¨\u0006\u001c"}, d2 = {"Lcom/google/android/libraries/places/widget/model/AutocompleteUiCustomization;", "Landroid/os/Parcelable;", "listDensity", "Lcom/google/android/libraries/places/widget/model/AutocompleteListDensity;", "noMatchingResultsMessage", "", "listItemIcon", "Lcom/google/android/libraries/places/widget/model/AutocompleteUiIcon;", "searchBarHint", "theme", "", "<init>", "(Lcom/google/android/libraries/places/widget/model/AutocompleteListDensity;Ljava/lang/String;Lcom/google/android/libraries/places/widget/model/AutocompleteUiIcon;Ljava/lang/String;Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "equals", "", "other", "", "hashCode", "()Ljava/lang/Integer;", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Companion", "Builder", "java.com.google.android.libraries.places.widget.model_model_3p"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AutocompleteUiCustomization implements Parcelable {

    @m
    private final AutocompleteListDensity zza;

    @m
    private final String zzb;

    @m
    private final AutocompleteUiIcon zzc;

    @m
    private final String zzd;

    @m
    private final Integer zze;

    @l
    public static final Companion Companion = new Companion(null);

    @l
    public static final Parcelable.Creator<AutocompleteUiCustomization> CREATOR = new zzd();

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u0007J\u0010\u0010\n\u001a\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u0012\u0010\u0010\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0007J\u0010\u0010\u0016\u001a\u00020\u00002\b\u0010\u0016\u001a\u0004\u0018\u00010\u000bJ\u0019\u0010\u0019\u001a\u00020\u00002\n\b\u0001\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0002\u0010 J\b\u0010!\u001a\u00020\"H\u0007R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR\"\u0010\u0019\u001a\u0004\u0018\u00010\u001a8\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u001f\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006#"}, d2 = {"Lcom/google/android/libraries/places/widget/model/AutocompleteUiCustomization$Builder;", "", "<init>", "()V", "listDensity", "Lcom/google/android/libraries/places/widget/model/AutocompleteListDensity;", "getListDensity", "()Lcom/google/android/libraries/places/widget/model/AutocompleteListDensity;", "setListDensity", "(Lcom/google/android/libraries/places/widget/model/AutocompleteListDensity;)V", "noMatchingResultsMessage", "", "getNoMatchingResultsMessage", "()Ljava/lang/String;", "setNoMatchingResultsMessage", "(Ljava/lang/String;)V", "listItemIcon", "Lcom/google/android/libraries/places/widget/model/AutocompleteUiIcon;", "getListItemIcon", "()Lcom/google/android/libraries/places/widget/model/AutocompleteUiIcon;", "setListItemIcon", "(Lcom/google/android/libraries/places/widget/model/AutocompleteUiIcon;)V", "searchBarHint", "getSearchBarHint", "setSearchBarHint", "theme", "", "getTheme", "()Ljava/lang/Integer;", "setTheme", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "(Ljava/lang/Integer;)Lcom/google/android/libraries/places/widget/model/AutocompleteUiCustomization$Builder;", "build", "Lcom/google/android/libraries/places/widget/model/AutocompleteUiCustomization;", "java.com.google.android.libraries.places.widget.model_model_3p"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Builder {

        @m
        private AutocompleteListDensity zza;

        @m
        private AutocompleteUiIcon zzb;

        @m
        @h1
        private Integer zzc;

        @l
        public final AutocompleteUiCustomization build() {
            return new AutocompleteUiCustomization(this.zza, null, this.zzb, null, this.zzc, null);
        }

        @l
        public final Builder listDensity(@m AutocompleteListDensity autocompleteListDensity) {
            this.zza = autocompleteListDensity;
            return this;
        }

        @l
        public final Builder listItemIcon(@m AutocompleteUiIcon autocompleteUiIcon) {
            this.zzb = autocompleteUiIcon;
            return this;
        }

        @l
        public final Builder theme(@m @h1 Integer num) {
            this.zzc = num;
            return this;
        }
    }

    /* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007J1\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0002\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/google/android/libraries/places/widget/model/AutocompleteUiCustomization$Companion;", "", "<init>", "()V", "builder", "Lcom/google/android/libraries/places/widget/model/AutocompleteUiCustomization$Builder;", "create", "Lcom/google/android/libraries/places/widget/model/AutocompleteUiCustomization;", "listDensity", "Lcom/google/android/libraries/places/widget/model/AutocompleteListDensity;", "listItemIcon", "Lcom/google/android/libraries/places/widget/model/AutocompleteUiIcon;", "theme", "", "(Lcom/google/android/libraries/places/widget/model/AutocompleteListDensity;Lcom/google/android/libraries/places/widget/model/AutocompleteUiIcon;Ljava/lang/Integer;)Lcom/google/android/libraries/places/widget/model/AutocompleteUiCustomization;", "java.com.google.android.libraries.places.widget.model_model_3p"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
            throw null;
        }

        @RecentlyNonNull
        public static /* synthetic */ AutocompleteUiCustomization zza(@RecentlyNonNull Companion companion, @RecentlyNonNull AutocompleteListDensity autocompleteListDensity, @RecentlyNonNull AutocompleteUiIcon autocompleteUiIcon, @RecentlyNonNull Integer num, int i10, @RecentlyNonNull Object obj) {
            if (1 == (i10 & 1)) {
                autocompleteListDensity = null;
            }
            if ((i10 & 2) != 0) {
                autocompleteUiIcon = null;
            }
            return companion.create(autocompleteListDensity, autocompleteUiIcon, null);
        }

        @JvmStatic
        @l
        public final Builder builder() {
            return new Builder();
        }

        @JvmStatic
        @JvmOverloads
        @l
        public final AutocompleteUiCustomization create() {
            return zza(this, null, null, null, 7, null);
        }

        public /* synthetic */ Companion(@RecentlyNonNull DefaultConstructorMarker defaultConstructorMarker) {
        }

        @JvmStatic
        @JvmOverloads
        @l
        public final AutocompleteUiCustomization create(@m AutocompleteListDensity autocompleteListDensity) {
            return zza(this, autocompleteListDensity, null, null, 6, null);
        }

        @JvmStatic
        @JvmOverloads
        @l
        public final AutocompleteUiCustomization create(@m AutocompleteListDensity autocompleteListDensity, @m AutocompleteUiIcon autocompleteUiIcon) {
            return zza(this, autocompleteListDensity, autocompleteUiIcon, null, 4, null);
        }

        @JvmStatic
        @JvmOverloads
        @l
        public final AutocompleteUiCustomization create(@m AutocompleteListDensity autocompleteListDensity, @m AutocompleteUiIcon autocompleteUiIcon, @m @h1 Integer num) {
            return new Builder().listDensity(autocompleteListDensity).listItemIcon(autocompleteUiIcon).theme(num).build();
        }
    }

    public /* synthetic */ AutocompleteUiCustomization(@RecentlyNonNull AutocompleteListDensity autocompleteListDensity, @RecentlyNonNull String str, @RecentlyNonNull AutocompleteUiIcon autocompleteUiIcon, @RecentlyNonNull String str2, @RecentlyNonNull Integer num, @RecentlyNonNull DefaultConstructorMarker defaultConstructorMarker) {
        this.zza = autocompleteListDensity;
        this.zzb = str;
        this.zzc = autocompleteUiIcon;
        this.zzd = str2;
        this.zze = num;
    }

    @JvmStatic
    @l
    public static final Builder builder() {
        return Companion.builder();
    }

    @JvmStatic
    @JvmOverloads
    @l
    public static final AutocompleteUiCustomization create() {
        return Companion.create();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(@m Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AutocompleteUiCustomization)) {
            return false;
        }
        AutocompleteListDensity autocompleteListDensityListDensity = listDensity();
        String strName = autocompleteListDensityListDensity != null ? autocompleteListDensityListDensity.name() : null;
        AutocompleteUiCustomization autocompleteUiCustomization = (AutocompleteUiCustomization) obj;
        AutocompleteListDensity autocompleteListDensityListDensity2 = autocompleteUiCustomization.listDensity();
        if (Intrinsics.g(strName, autocompleteListDensityListDensity2 != null ? autocompleteListDensityListDensity2.name() : null) && Intrinsics.g(this.zzb, autocompleteUiCustomization.zzb)) {
            AutocompleteUiIcon autocompleteUiIconListItemIcon = listItemIcon();
            Integer numValueOf = autocompleteUiIconListItemIcon != null ? Integer.valueOf(autocompleteUiIconListItemIcon.resourceId()) : null;
            AutocompleteUiIcon autocompleteUiIconListItemIcon2 = autocompleteUiCustomization.listItemIcon();
            if (Intrinsics.g(numValueOf, autocompleteUiIconListItemIcon2 != null ? Integer.valueOf(autocompleteUiIconListItemIcon2.resourceId()) : null) && Intrinsics.g(this.zzd, autocompleteUiCustomization.zzd) && Intrinsics.g(theme(), autocompleteUiCustomization.theme())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String strName;
        AutocompleteListDensity autocompleteListDensityListDensity = listDensity();
        int iHashCode = (autocompleteListDensityListDensity == null || (strName = autocompleteListDensityListDensity.name()) == null) ? 0 : strName.hashCode();
        String str = this.zzb;
        int iHashCode2 = str != null ? str.hashCode() : 0;
        int i10 = iHashCode * 31;
        AutocompleteUiIcon autocompleteUiIconListItemIcon = listItemIcon();
        int iHashCode3 = (((i10 + iHashCode2) * 31) + (autocompleteUiIconListItemIcon != null ? Integer.valueOf(autocompleteUiIconListItemIcon.resourceId()).hashCode() : 0)) * 31;
        String str2 = this.zzd;
        int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
        Integer numTheme = theme();
        return iHashCode4 + (numTheme != null ? numTheme.hashCode() : 0);
    }

    @RecentlyNullable
    public final AutocompleteListDensity listDensity() {
        return this.zza;
    }

    @RecentlyNullable
    public final AutocompleteUiIcon listItemIcon() {
        return this.zzc;
    }

    @RecentlyNullable
    @h1
    public final Integer theme() {
        return this.zze;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@RecentlyNonNull Parcel dest, int i10) {
        Intrinsics.p(dest, "dest");
        AutocompleteListDensity autocompleteListDensity = this.zza;
        if (autocompleteListDensity == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            autocompleteListDensity.writeToParcel(dest, i10);
        }
        dest.writeString(this.zzb);
        AutocompleteUiIcon autocompleteUiIcon = this.zzc;
        if (autocompleteUiIcon == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            autocompleteUiIcon.writeToParcel(dest, i10);
        }
        dest.writeString(this.zzd);
        Integer num = this.zze;
        if (num == null) {
            dest.writeInt(0);
        } else {
            a.a(dest, 1, num);
        }
    }

    @RecentlyNullable
    public final String zza() {
        return this.zzb;
    }

    @RecentlyNullable
    public final String zzb() {
        return this.zzd;
    }

    @JvmStatic
    @JvmOverloads
    @l
    public static final AutocompleteUiCustomization create(@m AutocompleteListDensity autocompleteListDensity) {
        return Companion.create(autocompleteListDensity);
    }

    @JvmStatic
    @JvmOverloads
    @l
    public static final AutocompleteUiCustomization create(@m AutocompleteListDensity autocompleteListDensity, @m AutocompleteUiIcon autocompleteUiIcon) {
        return Companion.create(autocompleteListDensity, autocompleteUiIcon);
    }

    @JvmStatic
    @JvmOverloads
    @l
    public static final AutocompleteUiCustomization create(@m AutocompleteListDensity autocompleteListDensity, @m AutocompleteUiIcon autocompleteUiIcon, @m @h1 Integer num) {
        return Companion.create(autocompleteListDensity, autocompleteUiIcon, num);
    }
}