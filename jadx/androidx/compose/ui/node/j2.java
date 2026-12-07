package androidx.compose.ui.node;

import androidx.collection.k3;
import androidx.compose.ui.layout.d3;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: LookaheadDelegate.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ \u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0006H\u0086\u0002¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u000f\u0010\u0010J?\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122 \u0010\u0018\u001a\u001c\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u0015\u0018\u00010\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u000b¢\u0006\u0004\b\u001b\u0010\u0003R\u0016\u0010\u001e\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001dR\u001e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010 R\u0016\u0010$\u001a\u00020\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010#R\u0016\u0010'\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010&R\"\u0010)\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u00160\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010(R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u00040\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(¨\u0006,"}, d2 = {"Landroidx/compose/ui/node/j2;", "", "<init>", "()V", "Landroidx/compose/ui/layout/d3;", "ruler", "", "defaultValue", "c", "(Landroidx/compose/ui/layout/d3;F)F", "value", "", "e", "(Landroidx/compose/ui/layout/d3;F)V", "", "b", "(Landroidx/compose/ui/layout/d3;)Z", "isLookingAhead", "Landroidx/compose/ui/node/u0;", "node", "Landroidx/collection/r2;", "Landroidx/collection/s2;", "Landroidx/compose/ui/node/x2;", "Landroidx/compose/ui/node/l0;", "rulerReaders", "d", "(ZLandroidx/compose/ui/node/u0;Landroidx/collection/r2;)V", "a", "", "I", "size", "", "[Landroidx/compose/ui/layout/d3;", "rulers", "", "[F", "values", "", "[B", "accessFlags", "Landroidx/collection/s2;", "layoutNodes", "f", "newRulers", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLookaheadDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LookaheadDelegate.kt\nandroidx/compose/ui/node/RulerTrackingMap\n+ 2 ScatterSet.kt\nandroidx/collection/ScatterSet\n+ 3 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,686:1\n231#2,3:687\n200#2,7:690\n211#2,3:698\n214#2,9:702\n234#2:711\n231#2,3:712\n200#2,7:715\n211#2,3:723\n214#2,9:727\n234#2:736\n1399#3:697\n1270#3:701\n1399#3:722\n1270#3:726\n*S KotlinDebug\n*F\n+ 1 LookaheadDelegate.kt\nandroidx/compose/ui/node/RulerTrackingMap\n*L\n639#1:687,3\n639#1:690,7\n639#1:698,3\n639#1:702,9\n639#1:711\n646#1:712,3\n646#1:715,7\n646#1:723,3\n646#1:727,9\n646#1:736\n639#1:697\n639#1:701\n646#1:722\n646#1:726\n*E\n"})
final class j2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f34614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private d3[] f34615b = new d3[32];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private float[] f34616c = new float[32];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private byte[] f34617d = new byte[32];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private androidx.collection.s2<x2<l0>> f34618e = k3.b();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.collection.s2<d3> f34619f = k3.b();

    public final void a() {
        int i10 = this.f34614a;
        for (int i11 = 0; i11 < i10; i11++) {
            this.f34615b[i11] = null;
            this.f34616c[i11] = Float.NaN;
            this.f34617d[i11] = 0;
        }
        this.f34614a = 0;
    }

    public final boolean b(@qd.l d3 d3Var) {
        return ArraysKt.B8(this.f34615b, d3Var);
    }

    public final float c(@qd.l d3 d3Var, float f10) {
        int iAg = ArraysKt.ag(this.f34615b, d3Var);
        return iAg < 0 ? f10 : this.f34616c[iAg];
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(boolean z10, @qd.l u0 u0Var, @qd.m androidx.collection.r2<d3, androidx.collection.s2<x2<l0>>> r2Var) {
        char c10;
        char c11;
        long j10;
        long j11;
        l0 l0Var;
        char c12;
        char c13;
        char c14;
        int i10 = this.f34614a;
        for (int i11 = 0; i11 < i10; i11++) {
            byte b10 = this.f34617d[i11];
            if (b10 == 3) {
                androidx.collection.s2<d3> s2Var = this.f34619f;
                d3 d3Var = this.f34615b[i11];
                Intrinsics.m(d3Var);
                s2Var.d0(d3Var);
            } else if (b10 != 0 && r2Var != null) {
                d3 d3Var2 = this.f34615b[i11];
                Intrinsics.m(d3Var2);
                androidx.collection.s2 s2Var2 = (androidx.collection.s2) r2Var.l0(d3Var2);
                if (s2Var2 != null) {
                    this.f34618e.b0(s2Var2);
                }
            }
        }
        int i12 = this.f34614a;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            c10 = 2;
            if (i13 >= i12) {
                break;
            }
            byte[] bArr = this.f34617d;
            if (bArr[i13] == 2) {
                i14++;
            } else if (i14 > 0) {
                d3[] d3VarArr = this.f34615b;
                d3VarArr[i13 - i14] = d3VarArr[i13];
            }
            bArr[i13] = 2;
            i13++;
        }
        int i15 = this.f34614a;
        for (int i16 = i15 - i14; i16 < i15; i16++) {
            this.f34615b[i16] = null;
        }
        this.f34614a -= i14;
        u0 u0VarA2 = u0Var.A2();
        androidx.collection.s2<d3> s2Var3 = this.f34619f;
        Object[] objArr = s2Var3.f6033b;
        long[] jArr = s2Var3.f6032a;
        int length = jArr.length - 2;
        char c15 = 7;
        if (length >= 0) {
            int i17 = 0;
            j10 = 128;
            while (true) {
                long j12 = jArr[i17];
                j11 = 255;
                if ((((~j12) << c15) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i18 = 8 - ((~(i17 - length)) >>> 31);
                    int i19 = 0;
                    while (i19 < i18) {
                        if ((j12 & 255) < 128) {
                            c13 = c10;
                            c14 = c15;
                            (u0VarA2 == null ? u0Var : u0VarA2).k3((d3) objArr[(i17 << 3) + i19]);
                        } else {
                            c13 = c10;
                            c14 = c15;
                        }
                        j12 >>= 8;
                        i19++;
                        c10 = c13;
                        c15 = c14;
                    }
                    c12 = c10;
                    c11 = c15;
                    if (i18 != 8) {
                        break;
                    }
                } else {
                    c12 = c10;
                    c11 = c15;
                }
                if (i17 == length) {
                    break;
                }
                i17++;
                c10 = c12;
                c15 = c11;
            }
        } else {
            c11 = 7;
            j10 = 128;
            j11 = 255;
        }
        this.f34619f.L();
        androidx.collection.s2<x2<l0>> s2Var4 = this.f34618e;
        Object[] objArr2 = s2Var4.f6033b;
        long[] jArr2 = s2Var4.f6032a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i20 = 0;
            while (true) {
                long j13 = jArr2[i20];
                if ((((~j13) << c11) & j13 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i21 = 8 - ((~(i20 - length2)) >>> 31);
                    for (int i22 = 0; i22 < i21; i22++) {
                        if ((j13 & j11) < j10 && (l0Var = (l0) ((x2) objArr2[(i20 << 3) + i22]).get()) != null) {
                            if (z10) {
                                l0Var.S1(false);
                            } else {
                                l0Var.W1(false);
                            }
                        }
                        j13 >>= 8;
                    }
                    if (i21 != 8) {
                        break;
                    } else if (i20 == length2) {
                        break;
                    } else {
                        i20++;
                    }
                }
            }
        }
        this.f34618e.L();
    }

    public final void e(@qd.l d3 d3Var, float f10) {
        int iAg = ArraysKt.ag(this.f34615b, d3Var);
        if (iAg >= 0) {
            float[] fArr = this.f34616c;
            if (fArr[iAg] != f10) {
                fArr[iAg] = f10;
                this.f34617d[iAg] = 1;
                return;
            } else {
                byte[] bArr = this.f34617d;
                if (bArr[iAg] == 2) {
                    bArr[iAg] = 0;
                    return;
                }
                return;
            }
        }
        int i10 = this.f34614a;
        d3[] d3VarArr = this.f34615b;
        if (i10 == d3VarArr.length) {
            int i11 = i10 * 2;
            Object[] objArrCopyOf = Arrays.copyOf(d3VarArr, i11);
            Intrinsics.o(objArrCopyOf, "copyOf(...)");
            this.f34615b = (d3[]) objArrCopyOf;
            float[] fArrCopyOf = Arrays.copyOf(this.f34616c, i11);
            Intrinsics.o(fArrCopyOf, "copyOf(...)");
            this.f34616c = fArrCopyOf;
            byte[] bArrCopyOf = Arrays.copyOf(this.f34617d, i11);
            Intrinsics.o(bArrCopyOf, "copyOf(...)");
            this.f34617d = bArrCopyOf;
        }
        this.f34615b[i10] = d3Var;
        this.f34617d[i10] = 3;
        this.f34616c[i10] = f10;
        this.f34614a++;
    }
}