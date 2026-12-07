package androidx.media3.extractor.text;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.media3.common.util.h1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: CueEncoder.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class c {
    public byte[] a(List<androidx.media3.common.text.a> list, long j10) {
        ArrayList<? extends Parcelable> arrayListI = androidx.media3.common.util.i.i(list, new b());
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayListI);
        bundle.putLong("d", j10);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return bArrMarshall;
    }
}