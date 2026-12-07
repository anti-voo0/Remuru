package androidx.viewpager2.adapter;

import android.os.Parcelable;
import androidx.annotation.o0;

/* JADX INFO: compiled from: StatefulAdapter.java */
/* JADX INFO: loaded from: classes3.dex */
public interface c {
    void restoreState(@o0 Parcelable parcelable);

    @o0
    Parcelable saveState();
}