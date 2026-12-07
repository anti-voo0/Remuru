package androidx.compose.ui.text;

import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MultiParagraph.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\n\u001a%\u0010\u0005\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a%\u0010\t\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\t\u0010\n\u001a9\u0010\u0010\u001a\u00020\u000e2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000e0\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a%\u0010\u0013\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0012\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0013\u0010\u0006\u001a4\u0010\u0016\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0014*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\rH\u0082\b¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"", "Landroidx/compose/ui/text/p0;", "paragraphInfoList", "", "index", "c", "(Ljava/util/List;I)I", "", "y", "f", "(Ljava/util/List;F)I", "Landroidx/compose/ui/text/t4;", "range", "Lkotlin/Function1;", "", "action", "g", "(Ljava/util/List;JLkotlin/jvm/functions/Function1;)V", "lineIndex", "e", "T", "comparison", "b", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;)I", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nMultiParagraph.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiParagraph.kt\nandroidx/compose/ui/text/MultiParagraphKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n*L\n1#1,1227:1\n1092#1,11:1232\n1092#1,11:1247\n1092#1,11:1258\n118#2,4:1228\n118#2,4:1243\n*S KotlinDebug\n*F\n+ 1 MultiParagraph.kt\nandroidx/compose/ui/text/MultiParagraphKt\n*L\n1022#1:1232,11\n1048#1:1247,11\n1082#1:1258,11\n1018#1:1228,4\n1029#1:1243,4\n*E\n"})
public final class m0 {
    private static final <T> int b(List<? extends T> list, Function1<? super T, Integer> function1) {
        int size = list.size() - 1;
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) >>> 1;
            int iIntValue = function1.invoke(list.get(i11)).intValue();
            if (iIntValue < 0) {
                i10 = i11 + 1;
            } else {
                if (iIntValue <= 0) {
                    return i11;
                }
                size = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static final int c(@qd.l List<p0> list, int i10) {
        int i11;
        int iK = ((p0) CollectionsKt.u3(list)).k();
        boolean z10 = false;
        if (!(i10 <= ((p0) CollectionsKt.u3(list)).k())) {
            z0.a.e("Index " + i10 + " should be less or equal than last line's end " + iK);
        }
        int size = list.size() - 1;
        int i12 = 0;
        while (true) {
            if (i12 > size) {
                i11 = -(i12 + 1);
                break;
            }
            i11 = (i12 + size) >>> 1;
            p0 p0Var = list.get(i11);
            byte b10 = p0Var.o() > i10 ? (byte) 1 : p0Var.k() <= i10 ? (byte) -1 : (byte) 0;
            if (b10 >= 0) {
                if (b10 <= 0) {
                    break;
                }
                size = i11 - 1;
            } else {
                i12 = i11 + 1;
            }
        }
        if (i11 >= 0 && i11 < list.size()) {
            z10 = true;
        }
        if (!z10) {
            StringBuilder sbA = androidx.camera.camera2.internal.o3.a("Found paragraph index ", i11, " should be in range [0, ");
            sbA.append(list.size());
            sbA.append(").\nDebug info: index=");
            sbA.append(i10);
            sbA.append(", paragraphs=[");
            sbA.append(androidx.compose.ui.util.e.r(list, null, null, null, 0, null, new l0(), 31, null));
            sbA.append(']');
            z0.a.e(sbA.toString());
        }
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence d(p0 p0Var) {
        return "[" + p0Var.o() + ", " + p0Var.k() + ')';
    }

    public static final int e(@qd.l List<p0> list, int i10) {
        int size = list.size() - 1;
        int i11 = 0;
        while (i11 <= size) {
            int i12 = (i11 + size) >>> 1;
            p0 p0Var = list.get(i12);
            byte b10 = p0Var.p() > i10 ? (byte) 1 : p0Var.l() <= i10 ? (byte) -1 : (byte) 0;
            if (b10 < 0) {
                i11 = i12 + 1;
            } else {
                if (b10 <= 0) {
                    return i12;
                }
                size = i12 - 1;
            }
        }
        return -(i11 + 1);
    }

    public static final int f(@qd.l List<p0> list, float f10) {
        if (f10 <= 0.0f) {
            return 0;
        }
        if (f10 >= ((p0) CollectionsKt.u3(list)).j()) {
            return CollectionsKt.L(list);
        }
        int size = list.size() - 1;
        int i10 = 0;
        while (i10 <= size) {
            int i11 = (i10 + size) >>> 1;
            p0 p0Var = list.get(i11);
            byte b10 = p0Var.q() > f10 ? (byte) 1 : p0Var.j() <= f10 ? (byte) -1 : (byte) 0;
            if (b10 < 0) {
                i10 = i11 + 1;
            } else {
                if (b10 <= 0) {
                    return i11;
                }
                size = i11 - 1;
            }
        }
        return -(i10 + 1);
    }

    public static final void g(@qd.l List<p0> list, long j10, @qd.l Function1<? super p0, Unit> function1) {
        int size = list.size();
        for (int iC = c(list, t4.l(j10)); iC < size; iC++) {
            p0 p0Var = list.get(iC);
            if (p0Var.o() >= t4.k(j10)) {
                return;
            }
            if (p0Var.o() != p0Var.k()) {
                function1.invoke(p0Var);
            }
        }
    }
}