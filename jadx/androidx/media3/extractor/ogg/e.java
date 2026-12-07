package androidx.media3.extractor.ogg;

import androidx.media3.common.util.s0;
import androidx.media3.extractor.t;
import androidx.media3.extractor.v;
import com.google.common.base.j0;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: OggPacket.java */
/* JADX INFO: loaded from: classes3.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f56392a = new f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s0 f56393b = new s0(new byte[f.f56399n], 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f56394c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f56395d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f56396e;

    e() {
    }

    private int a(int i10) {
        int i11;
        int i12 = 0;
        this.f56395d = 0;
        do {
            int i13 = this.f56395d;
            int i14 = i10 + i13;
            f fVar = this.f56392a;
            if (i14 >= fVar.f56409g) {
                break;
            }
            int[] iArr = fVar.f56412j;
            this.f56395d = i13 + 1;
            i11 = iArr[i13 + i10];
            i12 += i11;
        } while (i11 == 255);
        return i12;
    }

    public f b() {
        return this.f56392a;
    }

    public s0 c() {
        return this.f56393b;
    }

    public boolean d(t tVar) throws IOException {
        int i10;
        j0.g0(tVar != null);
        if (this.f56396e) {
            this.f56396e = false;
            this.f56393b.f0(0);
        }
        while (!this.f56396e) {
            if (this.f56394c < 0) {
                if (!this.f56392a.d(tVar, -1L) || !this.f56392a.a(tVar, true)) {
                    return false;
                }
                f fVar = this.f56392a;
                int iA = fVar.f56410h;
                if ((fVar.f56404b & 1) == 1 && this.f56393b.j() == 0) {
                    iA += a(0);
                    i10 = this.f56395d;
                } else {
                    i10 = 0;
                }
                if (!v.f(tVar, iA)) {
                    return false;
                }
                this.f56394c = i10;
            }
            int iA2 = a(this.f56394c);
            int i11 = this.f56394c + this.f56395d;
            if (iA2 > 0) {
                s0 s0Var = this.f56393b;
                s0Var.d(s0Var.j() + iA2);
                if (!v.e(tVar, this.f56393b.f(), this.f56393b.j(), iA2)) {
                    return false;
                }
                s0 s0Var2 = this.f56393b;
                s0Var2.i0(s0Var2.j() + iA2);
                this.f56396e = this.f56392a.f56412j[i11 + (-1)] != 255;
            }
            if (i11 == this.f56392a.f56409g) {
                i11 = -1;
            }
            this.f56394c = i11;
        }
        return true;
    }

    public void e() {
        this.f56392a.b();
        this.f56393b.f0(0);
        this.f56394c = -1;
        this.f56396e = false;
    }

    public void f() {
        if (this.f56393b.f().length == 65025) {
            return;
        }
        s0 s0Var = this.f56393b;
        s0Var.h0(Arrays.copyOf(s0Var.f(), Math.max(f.f56399n, this.f56393b.j())), this.f56393b.j());
    }
}