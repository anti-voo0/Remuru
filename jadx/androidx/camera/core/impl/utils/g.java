package androidx.camera.core.impl.utils;

import android.util.Size;
import androidx.annotation.o0;
import java.util.Comparator;

/* JADX INFO: compiled from: CompareSizesByArea.java */
/* JADX INFO: loaded from: classes.dex */
public final class g implements Comparator<Size> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f4815a;

    public g() {
        this(false);
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(@o0 Size size, @o0 Size size2) {
        int iSignum = Long.signum((((long) size.getWidth()) * ((long) size.getHeight())) - (((long) size2.getWidth()) * ((long) size2.getHeight())));
        return this.f4815a ? iSignum * (-1) : iSignum;
    }

    public g(boolean z10) {
        this.f4815a = z10;
    }
}