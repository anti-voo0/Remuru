package androidx.media3.exoplayer.trackselection;

import androidx.annotation.q0;
import androidx.media3.common.util.h1;
import java.util.Arrays;

/* JADX INFO: compiled from: TrackSelectionArray.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f53923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b0[] f53924b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f53925c;

    public c0(b0... b0VarArr) {
        this.f53924b = b0VarArr;
        this.f53923a = b0VarArr.length;
    }

    @q0
    public b0 a(int i10) {
        return this.f53924b[i10];
    }

    public b0[] b() {
        return (b0[]) this.f53924b.clone();
    }

    public boolean equals(@q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c0.class != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f53924b, ((c0) obj).f53924b);
    }

    public int hashCode() {
        if (this.f53925c == 0) {
            this.f53925c = 527 + Arrays.hashCode(this.f53924b);
        }
        return this.f53925c;
    }
}