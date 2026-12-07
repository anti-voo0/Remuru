package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.os.Parcelable;
import androidx.annotation.c1;
import androidx.versionedparcelable.VersionedParcel;

/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY})
public class IconCompatParcelizer {
    public static IconCompat read(VersionedParcel versionedParcel) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.f42933a = versionedParcel.M(iconCompat.f42933a, 1);
        iconCompat.f42935c = versionedParcel.t(iconCompat.f42935c, 2);
        iconCompat.f42936d = versionedParcel.W(iconCompat.f42936d, 3);
        iconCompat.f42937e = versionedParcel.M(iconCompat.f42937e, 4);
        iconCompat.f42938f = versionedParcel.M(iconCompat.f42938f, 5);
        iconCompat.f42939g = (ColorStateList) versionedParcel.W(iconCompat.f42939g, 6);
        iconCompat.f42941i = versionedParcel.d0(iconCompat.f42941i, 7);
        iconCompat.f42942j = versionedParcel.d0(iconCompat.f42942j, 8);
        iconCompat.a();
        return iconCompat;
    }

    public static void write(IconCompat iconCompat, VersionedParcel versionedParcel) {
        versionedParcel.j0(true, true);
        iconCompat.b(versionedParcel.i());
        int i10 = iconCompat.f42933a;
        if (-1 != i10) {
            versionedParcel.M0(i10, 1);
        }
        byte[] bArr = iconCompat.f42935c;
        if (bArr != null) {
            versionedParcel.u0(bArr, 2);
        }
        Parcelable parcelable = iconCompat.f42936d;
        if (parcelable != null) {
            versionedParcel.X0(parcelable, 3);
        }
        int i11 = iconCompat.f42937e;
        if (i11 != 0) {
            versionedParcel.M0(i11, 4);
        }
        int i12 = iconCompat.f42938f;
        if (i12 != 0) {
            versionedParcel.M0(i12, 5);
        }
        ColorStateList colorStateList = iconCompat.f42939g;
        if (colorStateList != null) {
            versionedParcel.X0(colorStateList, 6);
        }
        String str = iconCompat.f42941i;
        if (str != null) {
            versionedParcel.f1(str, 7);
        }
        String str2 = iconCompat.f42942j;
        if (str2 != null) {
            versionedParcel.f1(str2, 8);
        }
    }
}