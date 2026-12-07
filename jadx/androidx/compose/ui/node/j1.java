package androidx.compose.ui.node;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MyersDiff.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\u001a'\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\r\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001aO\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001aW\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001aW\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001d\u0010\u001c\u001a\u0014\u0010\u001e\u001a\u00020\u0000*\u00020\u0018H\u0082\b¢\u0006\u0004\b\u001e\u0010\u001f\u001a?\u0010&\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020\u00002\u0006\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\u00182\u0006\u0010%\u001a\u00020\u0016H\u0000¢\u0006\u0004\b&\u0010'\u001a#\u0010(\u001a\u00020\n*\u00020\u00162\u0006\u0010(\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u0000H\u0002¢\u0006\u0004\b(\u0010)¨\u0006*"}, d2 = {"", "oldSize", "newSize", "Landroidx/compose/ui/node/q;", "cb", "Landroidx/compose/ui/node/z;", "d", "(IILandroidx/compose/ui/node/q;)Landroidx/compose/ui/node/z;", "diagonals", "callback", "", "b", "(Landroidx/compose/ui/node/z;Landroidx/compose/ui/node/q;)V", "e", "(IILandroidx/compose/ui/node/q;)V", "oldStart", "oldEnd", "newStart", "newEnd", "Landroidx/compose/ui/node/f;", "forward", "backward", "", "snake", "", "h", "(IIIILandroidx/compose/ui/node/q;[I[I[I)Z", "g", "(IIIILandroidx/compose/ui/node/q;[I[II[I)Z", "c", "j", "(Z)I", "startX", "startY", "endX", "endY", "reverse", "data", "f", "(IIIIZ[I)V", "i", "([III)V", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMyersDiff.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MyersDiff.kt\nandroidx/compose/ui/node/MyersDiffKt\n+ 2 MyersDiff.kt\nandroidx/compose/ui/node/Snake\n*L\n1#1,488:1\n354#1:498\n354#1:499\n308#2:489\n297#2:490\n289#2:491\n301#2:492\n293#2:493\n289#2:494\n293#2:495\n297#2:496\n301#2:497\n*S KotlinDebug\n*F\n+ 1 MyersDiff.kt\nandroidx/compose/ui/node/MyersDiffKt\n*L\n196#1:498\n256#1:499\n71#1:489\n71#1:490\n71#1:491\n71#1:492\n71#1:493\n78#1:494\n80#1:495\n85#1:496\n87#1:497\n*E\n"})
public final class j1 {
    private static final void b(z zVar, q qVar) {
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < zVar.c()) {
            int i13 = i10 + 2;
            int iB = zVar.b(i10) - zVar.b(i13);
            int iB2 = zVar.b(i10 + 1) - zVar.b(i13);
            int iB3 = zVar.b(i13);
            i10 += 3;
            while (i11 < iB) {
                qVar.b(i12, i11);
                i11++;
            }
            while (i12 < iB2) {
                qVar.c(i12);
                i12++;
            }
            while (true) {
                int i14 = iB3 - 1;
                if (iB3 > 0) {
                    qVar.d(i11, i12);
                    i11++;
                    i12++;
                    iB3 = i14;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final boolean c(int i10, int i11, int i12, int i13, q qVar, int[] iArr, int[] iArr2, int i14, int[] iArr3) {
        int iE;
        int i15;
        int i16;
        int i17 = (i11 - i10) - (i13 - i12);
        boolean z10 = (i17 & 1) == 0;
        int i18 = -i14;
        for (int i19 = i18; i19 <= i14; i19 += 2) {
            if (i19 == i18) {
                iE = f.e(iArr2, i19 + 1);
                i15 = iE;
            } else {
                if (i19 != i14) {
                    if (f.e(iArr2, i19 + 1) < iArr2[(iArr2.length / 2) + (i19 - 1)]) {
                    }
                }
                iE = f.e(iArr2, i19 - 1);
                i15 = iE - 1;
            }
            int i20 = i13 - ((i11 - i15) - i19);
            int i21 = ((i14 != 0 ? 1 : 0) & (i15 == iE ? 1 : 0)) + i20;
            while (i15 > i10 && i20 > i12) {
                if (!qVar.a(i15 - 1, i20 - 1)) {
                    break;
                }
                i15--;
                i20--;
            }
            f.h(iArr2, i19, i15);
            if (z10 && (i16 = i17 - i19) >= i18 && i16 <= i14) {
                if (f.e(iArr, i16) >= i15) {
                    f(i15, i20, iE, i21, true, iArr3);
                    return true;
                }
            }
        }
        return false;
    }

    private static final z d(int i10, int i11, q qVar) {
        char c10 = 1;
        int i12 = ((i10 + i11) + 1) / 2;
        z zVar = new z(i12 * 3);
        z zVar2 = new z(i12 * 4);
        zVar2.h(0, i10, 0, i11);
        int i13 = (i12 * 2) + 1;
        int[] iArr = new int[i13];
        int[] iArr2 = new int[i13];
        int[] iArr3 = new int[5];
        while (zVar2.d()) {
            int iF = zVar2.f();
            int iF2 = zVar2.f();
            int iF3 = zVar2.f();
            int iF4 = zVar2.f();
            if (h(iF4, iF3, iF2, iF, qVar, iArr, iArr2, iArr3)) {
                char c11 = c10;
                if (Math.min(iArr3[2] - iArr3[0], iArr3[3] - iArr3[c10]) > 0) {
                    m2.a(iArr3, zVar);
                }
                zVar2.h(iF4, iArr3[0], iF2, iArr3[c11]);
                zVar2.h(iArr3[2], iF3, iArr3[3], iF);
                c10 = c11;
            }
        }
        zVar.k();
        zVar.g(i10, i11, 0);
        return zVar;
    }

    public static final void e(int i10, int i11, @qd.l q qVar) {
        b(d(i10, i11, qVar), qVar);
    }

    public static final void f(int i10, int i11, int i12, int i13, boolean z10, @qd.l int[] iArr) {
        if (iArr.length < 5) {
            return;
        }
        iArr[0] = i10;
        iArr[1] = i11;
        iArr[2] = i12;
        iArr[3] = i13;
        iArr[4] = z10 ? 1 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final boolean g(int i10, int i11, int i12, int i13, q qVar, int[] iArr, int[] iArr2, int i14, int[] iArr3) {
        int iE;
        int i15;
        boolean z10;
        int i16 = (i11 - i10) - (i13 - i12);
        boolean z11 = true;
        boolean z12 = (Math.abs(i16) & 1) == 1;
        int i17 = -i14;
        int i18 = i17;
        while (i18 <= i14) {
            if (i18 == i17) {
                iE = f.e(iArr, i18 + 1);
                i15 = iE;
            } else {
                if (i18 != i14) {
                    if (f.e(iArr, i18 + 1) > iArr[(iArr.length / 2) + (i18 - 1)]) {
                    }
                }
                iE = f.e(iArr, i18 - 1);
                i15 = iE + 1;
            }
            int i19 = ((i15 - i10) + i12) - i18;
            int i20 = i19 - ((i14 != 0 ? z11 : 0) & (i15 == iE ? z11 : 0));
            while (i15 < i11 && i19 < i13) {
                if (!qVar.a(i15, i19)) {
                    break;
                }
                i15++;
                i19++;
            }
            f.h(iArr, i18, i15);
            if (z12) {
                int i21 = i16 - i18;
                z10 = z11;
                if (i21 >= i17 + 1 && i21 <= i14 - 1) {
                    if (f.e(iArr2, i21) <= i15) {
                        f(iE, i20, i15, i19, false, iArr3);
                        return z10;
                    }
                }
                i18 += 2;
                z11 = z10;
            } else {
                z10 = z11;
            }
            i18 += 2;
            z11 = z10;
        }
        return false;
    }

    private static final boolean h(int i10, int i11, int i12, int i13, q qVar, int[] iArr, int[] iArr2, int[] iArr3) {
        int i14 = i11 - i10;
        int i15 = i13 - i12;
        if (i14 >= 1 && i15 >= 1) {
            int i16 = ((i14 + i15) + 1) / 2;
            int[] iArr4 = iArr;
            f.h(iArr4, 1, i10);
            int[] iArr5 = iArr2;
            f.h(iArr5, 1, i11);
            int i17 = 0;
            while (i17 < i16) {
                if (g(i10, i11, i12, i13, qVar, iArr4, iArr5, i17, iArr3) || c(i10, i11, i12, i13, qVar, iArr, iArr2, i17, iArr3)) {
                    return true;
                }
                i17++;
                iArr4 = iArr;
                iArr5 = iArr2;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(int[] iArr, int i10, int i11) {
        int i12 = iArr[i10];
        iArr[i10] = iArr[i11];
        iArr[i11] = i12;
    }

    private static final int j(boolean z10) {
        return z10 ? 1 : 0;
    }
}