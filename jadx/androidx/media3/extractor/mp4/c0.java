package androidx.media3.extractor.mp4;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.extractor.w0;
import java.util.ArrayList;

/* JADX INFO: compiled from: UnsupportedBrandsSniffFailure.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class c0 implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f56119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.google.common.primitives.j f56120b;

    public c0(int i10, @q0 int[] iArr) {
        this.f56119a = i10;
        this.f56120b = iArr != null ? com.google.common.primitives.j.j(iArr) : com.google.common.primitives.j.q();
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(this.f56120b.p());
        for (int i10 = 0; i10 < this.f56120b.p(); i10++) {
            arrayList.add(r1.K2(this.f56120b.k(i10)));
        }
        return "UnsupportedBrands{major=" + r1.K2(this.f56119a) + ", compatible=" + arrayList + "}";
    }
}