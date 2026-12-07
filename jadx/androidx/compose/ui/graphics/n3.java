package androidx.compose.ui.graphics;

import kotlin.Metadata;

/* JADX INFO: compiled from: ImageBitmap.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\u001aW\u0010\u000b\u001a\u00020\n*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a;\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00012\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0011\u0010\u0016\u001a\u00020\u0000*\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/graphics/l3;", "", "startX", "startY", "width", "height", "", "buffer", "bufferOffset", "stride", "Landroidx/compose/ui/graphics/r4;", "d", "(Landroidx/compose/ui/graphics/l3;IIII[III)Landroidx/compose/ui/graphics/r4;", "Landroidx/compose/ui/graphics/m3;", "config", "", "hasAlpha", "Landroidx/compose/ui/graphics/colorspace/c;", "colorSpace", "a", "(IIIZLandroidx/compose/ui/graphics/colorspace/c;)Landroidx/compose/ui/graphics/l3;", "", "c", "([B)Landroidx/compose/ui/graphics/l3;", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class n3 {
    @qd.l
    public static final l3 a(int i10, int i11, int i12, boolean z10, @qd.l androidx.compose.ui.graphics.colorspace.c cVar) {
        return r0.a(i10, i11, i12, z10, cVar);
    }

    public static l3 b(int i10, int i11, int i12, boolean z10, androidx.compose.ui.graphics.colorspace.c cVar, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            m3.f32751b.getClass();
            i12 = m3.f32752c;
        }
        if ((i13 & 8) != 0) {
            z10 = true;
        }
        if ((i13 & 16) != 0) {
            cVar = androidx.compose.ui.graphics.colorspace.k.f32281a.K();
        }
        return r0.a(i10, i11, i12, z10, cVar);
    }

    @qd.l
    public static final l3 c(@qd.l byte[] bArr) {
        return r0.d(bArr);
    }

    @qd.l
    public static final r4 d(@qd.l l3 l3Var, int i10, int i11, int i12, int i13, @qd.l int[] iArr, int i14, int i15) {
        l3Var.a(iArr, i10, i11, i12, i13, i14, i15);
        return new r4(iArr, i12, i13, i14, i15);
    }

    public static /* synthetic */ r4 e(l3 l3Var, int i10, int i11, int i12, int i13, int[] iArr, int i14, int i15, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i10 = 0;
        }
        if ((i16 & 2) != 0) {
            i11 = 0;
        }
        if ((i16 & 4) != 0) {
            i12 = l3Var.getWidth();
        }
        if ((i16 & 8) != 0) {
            i13 = l3Var.getHeight();
        }
        if ((i16 & 16) != 0) {
            iArr = new int[i12 * i13];
        }
        if ((i16 & 32) != 0) {
            i14 = 0;
        }
        if ((i16 & 64) != 0) {
            i15 = i12;
        }
        return d(l3Var, i10, i11, i12, i13, iArr, i14, i15);
    }
}