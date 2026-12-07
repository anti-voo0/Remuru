package androidx.media3.extractor.text;

import android.os.Bundle;
import android.os.Parcel;
import androidx.media3.common.util.h1;
import java.util.ArrayList;

/* JADX INFO: compiled from: CueDecoder.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f56493a = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final String f56494b = "d";

    public d a(long j10, byte[] bArr, int i10, int i11) {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArr, i10, i11);
        parcelObtain.setDataPosition(0);
        Bundle bundle = parcelObtain.readBundle(Bundle.class.getClassLoader());
        parcelObtain.recycle();
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("c");
        parcelableArrayList.getClass();
        return new d(androidx.media3.common.util.i.d(new androidx.media3.common.text.c(), parcelableArrayList), j10, bundle.getLong("d"));
    }
}