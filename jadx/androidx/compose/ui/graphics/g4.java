package androidx.compose.ui.graphics;

import androidx.compose.ui.graphics.d4;
import androidx.compose.ui.graphics.o4;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PathGeometry.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a'\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004*\u00020\u00002\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001b\u0010\t\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/graphics/d4;", "Landroidx/compose/ui/graphics/d4$c;", "a", "(Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4$c;", "", "contours", "b", "(Landroidx/compose/ui/graphics/d4;Ljava/util/List;)Ljava/util/List;", "destination", "e", "(Landroidx/compose/ui/graphics/d4;Landroidx/compose/ui/graphics/d4;)Landroidx/compose/ui/graphics/d4;", "Landroidx/compose/ui/graphics/o4$a;", "type", "", "d", "(Landroidx/compose/ui/graphics/o4$a;)I", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPathGeometry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathGeometry.kt\nandroidx/compose/ui/graphics/PathGeometryKt\n+ 2 Bezier.kt\nandroidx/compose/ui/graphics/BezierKt\n*L\n1#1,316:1\n453#2:317\n*S KotlinDebug\n*F\n+ 1 PathGeometry.kt\nandroidx/compose/ui/graphics/PathGeometryKt\n*L\n127#1:317\n*E\n"})
public final class g4 {

    /* JADX INFO: compiled from: PathGeometry.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f32492a;

        static {
            int[] iArr = new int[o4.a.values().length];
            try {
                iArr[o4.a.Move.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[o4.a.Line.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[o4.a.Quadratic.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[o4.a.Conic.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[o4.a.Cubic.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[o4.a.Close.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[o4.a.Done.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f32492a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0100  */
    @qd.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final d4.c a(@qd.l d4 d4Var) {
        float f10;
        char c10;
        j4 it = d4Var.iterator();
        float[] fArr = new float[8];
        o4.a aVarV0 = j4.V0(it, fArr, 0, 2, null);
        char c11 = 1;
        boolean z10 = true;
        float fK = 0.0f;
        float f11 = 0.0f;
        float f12 = 0.0f;
        float f13 = 0.0f;
        float f14 = 0.0f;
        while (aVarV0 != o4.a.Done) {
            switch (a.f32492a[aVarV0.ordinal()]) {
                case 1:
                    c10 = c11;
                    f10 = 0.0f;
                    if (!z10) {
                        return fK >= f10 ? d4.c.Clockwise : d4.c.CounterClockwise;
                    }
                    z10 = false;
                    f13 = fArr[0];
                    f14 = fArr[c10];
                    aVarV0 = j4.V0(it, fArr, 0, 2, null);
                    c11 = c10;
                    break;
                    break;
                case 2:
                    c10 = c11;
                    float f15 = fArr[0];
                    float f16 = fArr[c10];
                    float f17 = fArr[2];
                    float f18 = fArr[3];
                    fK += m1.k(f15, f16, f15, f16, f17, f18, f17, f18);
                    f11 = f17;
                    f12 = f18;
                    aVarV0 = j4.V0(it, fArr, 0, 2, null);
                    c11 = c10;
                    break;
                case 3:
                    float f19 = fArr[0];
                    float f20 = fArr[c11];
                    float f21 = fArr[2];
                    float f22 = fArr[3];
                    c10 = c11;
                    float f23 = fArr[4];
                    float f24 = fArr[5];
                    fK += m1.k(f19, f20, androidx.appcompat.graphics.drawable.d.a(f21, f19, 0.6666667f, f19), androidx.appcompat.graphics.drawable.d.a(f22, f20, 0.6666667f, f20), androidx.appcompat.graphics.drawable.d.a(f21, f23, 0.6666667f, f23), androidx.appcompat.graphics.drawable.d.a(f22, f24, 0.6666667f, f24), f23, f24);
                    f11 = f23;
                    f12 = f24;
                    aVarV0 = j4.V0(it, fArr, 0, 2, null);
                    c11 = c10;
                    break;
                case 4:
                    break;
                case 5:
                    fK += m1.k(fArr[0], fArr[c11], fArr[2], fArr[3], fArr[4], fArr[5], fArr[6], fArr[7]);
                    float f25 = fArr[6];
                    c10 = c11;
                    f12 = fArr[7];
                    f11 = f25;
                    aVarV0 = j4.V0(it, fArr, 0, 2, null);
                    c11 = c10;
                    break;
                case 6:
                    if (Math.abs(f11 - f13) >= 1.05E-6f || Math.abs(f12 - f14) >= 1.05E-6f) {
                        fK += m1.k(f11, f12, f11, f12, f13, f14, f13, f14);
                        c10 = c11;
                        f11 = f13;
                        f12 = f14;
                    } else {
                        c10 = c11;
                    }
                    aVarV0 = j4.V0(it, fArr, 0, 2, null);
                    c11 = c10;
                    break;
                case 7:
                    f10 = 0.0f;
                    if (fK >= f10) {
                    }
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        f10 = 0.0f;
        if (fK >= f10) {
        }
    }

    @qd.l
    public static final List<d4> b(@qd.l d4 d4Var, @qd.l List<d4> list) {
        d4 d4VarA = c1.a();
        j4 it = d4Var.iterator();
        float[] fArr = new float[8];
        o4.a aVarV0 = j4.V0(it, fArr, 0, 2, null);
        boolean z10 = true;
        boolean z11 = true;
        while (aVarV0 != o4.a.Done) {
            switch (a.f32492a[aVarV0.ordinal()]) {
                case 1:
                    if (!z10 && !z11) {
                        list.add(d4VarA);
                        d4VarA = c1.a();
                    }
                    d4VarA.E(fArr[0], fArr[1]);
                    z10 = false;
                    z11 = true;
                    aVarV0 = j4.V0(it, fArr, 0, 2, null);
                    break;
                case 2:
                    d4VarA.I(fArr[2], fArr[3]);
                    z11 = false;
                    aVarV0 = j4.V0(it, fArr, 0, 2, null);
                    break;
                case 3:
                    d4VarA.O(fArr[2], fArr[3], fArr[4], fArr[5]);
                    z11 = false;
                    aVarV0 = j4.V0(it, fArr, 0, 2, null);
                    break;
                case 4:
                case 7:
                    break;
                case 5:
                    v0 v0Var = (v0) d4VarA;
                    v0Var.T(fArr[2], fArr[3], fArr[4], fArr[5], fArr[6], fArr[7]);
                    z11 = false;
                    d4VarA = v0Var;
                    aVarV0 = j4.V0(it, fArr, 0, 2, null);
                    break;
                case 6:
                    d4VarA = (v0) d4VarA;
                    d4VarA.close();
                    aVarV0 = j4.V0(it, fArr, 0, 2, null);
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        if (!z10 && !z11) {
            list.add(d4VarA);
        }
        return list;
    }

    public static /* synthetic */ List c(d4 d4Var, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = new ArrayList();
        }
        b(d4Var, list);
        return list;
    }

    private static final int d(o4.a aVar) {
        switch (a.f32492a[aVar.ordinal()]) {
            case 1:
                return 2;
            case 2:
                return 4;
            case 3:
                return 6;
            case 4:
            case 5:
                return 8;
            case 6:
            case 7:
                return 0;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @qd.l
    public static final d4 e(@qd.l d4 d4Var, @qd.l d4 d4Var2) {
        boolean z10;
        float[] fArr;
        j4 it = d4Var.iterator();
        int iK2 = ((y0) it).k2(false);
        ArrayList arrayList = new ArrayList(iK2);
        ArrayList arrayList2 = new ArrayList(iK2);
        float[] fArr2 = new float[8];
        for (o4.a aVarV0 = j4.V0(it, fArr2, 0, 2, null); aVarV0 != o4.a.Done; aVarV0 = j4.V0(it, fArr2, 0, 2, null)) {
            arrayList.add(aVarV0);
            if (aVarV0 != o4.a.Close) {
                float[] fArrCopyOf = Arrays.copyOf(fArr2, d(aVarV0));
                Intrinsics.o(fArrCopyOf, "copyOf(...)");
                arrayList2.add(fArrCopyOf);
            }
        }
        int size = arrayList2.size();
        boolean z11 = false;
        boolean z12 = true;
        for (int size2 = arrayList.size() - 1; -1 < size2; size2--) {
            if (z12) {
                size--;
                fArr = (float[]) arrayList2.get(size);
                int iLe = ArraysKt.Le(fArr);
                d4Var2.E(fArr[iLe - 1], fArr[iLe]);
                z10 = false;
            } else {
                z10 = z12;
                fArr = (float[]) arrayList2.get(size);
            }
            int i10 = size;
            switch (a.f32492a[((o4.a) arrayList.get(size2)).ordinal()]) {
                case 1:
                    if (z11) {
                        d4Var2.close();
                        z11 = false;
                    }
                    z12 = true;
                    size = i10;
                    break;
                case 2:
                    float[] fArr3 = fArr;
                    d4Var2.I(fArr3[0], fArr3[1]);
                    i10--;
                    size = i10;
                    z12 = z10;
                    break;
                case 3:
                    float[] fArr4 = fArr;
                    d4Var2.O(fArr4[2], fArr4[3], fArr4[0], fArr4[1]);
                    i10--;
                    size = i10;
                    z12 = z10;
                    break;
                case 4:
                case 7:
                    size = i10;
                    z12 = z10;
                    break;
                case 5:
                    float[] fArr5 = fArr;
                    d4Var2.T(fArr[4], fArr[5], fArr[2], fArr5[3], fArr5[0], fArr5[1]);
                    i10--;
                    size = i10;
                    z12 = z10;
                    break;
                case 6:
                    z11 = true;
                    size = i10;
                    z12 = z10;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
        }
        if (z11) {
            d4Var2.close();
        }
        return d4Var2;
    }

    public static /* synthetic */ d4 f(d4 d4Var, d4 d4Var2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d4Var2 = c1.a();
        }
        e(d4Var, d4Var2);
        return d4Var2;
    }
}