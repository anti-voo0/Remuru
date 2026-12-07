package androidx.media3.exoplayer.video;

import androidx.media3.common.util.h1;
import androidx.media3.container.i;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Av1SampleDependencyParser.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f54638c = 8;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f54639d = 500;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f54640a = ByteBuffer.allocateDirect(500);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    private i.e f54641b;

    private boolean a(i.d dVar, boolean z10) {
        i.e eVar;
        i.b bVarB;
        int i10 = dVar.f49719a;
        if (i10 == 2 || i10 == 15) {
            return true;
        }
        if (i10 != 3 || z10) {
            return ((i10 != 6 && i10 != 3) || (eVar = this.f54641b) == null || (bVarB = i.b.b(eVar, dVar)) == null || bVarB.a()) ? false : true;
        }
        return false;
    }

    private void b() {
        ByteBuffer byteBuffer = this.f54640a;
        byteBuffer.position(byteBuffer.limit());
    }

    private void f(List<i.d> list) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            if (list.get(i10).f49719a == 1) {
                this.f54641b = i.e.a(list.get(i10));
            }
        }
    }

    public void c(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        byteBuffer.limit(Math.min(iLimit, iPosition + 500));
        this.f54640a.clear();
        this.f54640a.put(byteBuffer);
        this.f54640a.flip();
        byteBuffer.position(iPosition);
        byteBuffer.limit(iLimit);
    }

    public void d() {
        this.f54641b = null;
        b();
    }

    public int e(ByteBuffer byteBuffer, boolean z10) {
        if (this.f54640a.hasRemaining()) {
            f(androidx.media3.container.i.e(this.f54640a));
            b();
        }
        List<i.d> listE = androidx.media3.container.i.e(byteBuffer);
        f(listE);
        ArrayList arrayList = (ArrayList) listE;
        int size = arrayList.size() - 1;
        int i10 = 0;
        while (size >= 0 && a((i.d) arrayList.get(size), z10)) {
            if (((i.d) arrayList.get(size)).f49719a == 6 || ((i.d) arrayList.get(size)).f49719a == 3) {
                i10++;
            }
            size--;
        }
        return (i10 > 1 || size + 1 >= 8) ? byteBuffer.limit() : size >= 0 ? ((i.d) arrayList.get(size)).f49720b.limit() : byteBuffer.position();
    }
}