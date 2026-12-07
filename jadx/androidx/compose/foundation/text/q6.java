package androidx.compose.foundation.text;

import androidx.compose.ui.text.f;
import androidx.compose.ui.text.font.y;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextDelegate.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0010\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001as\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00160\u00150\u0014H\u0000¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"", "", "a", "(F)I", "Landroidx/compose/foundation/text/p6;", "current", "Landroidx/compose/ui/text/f;", "text", "Landroidx/compose/ui/text/v4;", "style", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "", "softWrap", "Landroidx/compose/ui/text/style/z;", "overflow", "maxLines", "minLines", "", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/w0;", "placeholders", "b", "(Landroidx/compose/foundation/text/p6;Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;ZIIILjava/util/List;)Landroidx/compose/foundation/text/p6;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextDelegate.kt\nandroidx/compose/foundation/text/TextDelegateKt\n+ 2 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,356:1\n27#2:357\n*S KotlinDebug\n*F\n+ 1 TextDelegate.kt\nandroidx/compose/foundation/text/TextDelegateKt\n*L\n310#1:357\n*E\n"})
public final class q6 {
    public static final int a(float f10) {
        return Math.round((float) Math.ceil(f10));
    }

    @qd.l
    public static final p6 b(@qd.l p6 p6Var, @qd.l androidx.compose.ui.text.f fVar, @qd.l androidx.compose.ui.text.v4 v4Var, @qd.l androidx.compose.ui.unit.e eVar, @qd.l y.b bVar, boolean z10, int i10, int i11, int i12, @qd.l List<f.e<androidx.compose.ui.text.w0>> list) {
        y.b bVar2;
        boolean z11;
        int i13;
        int i14;
        int i15;
        List<f.e<androidx.compose.ui.text.w0>> list2;
        if (Intrinsics.g(p6Var.n(), fVar) && Intrinsics.g(p6Var.m(), v4Var)) {
            z11 = z10;
            if (p6Var.l() == z11) {
                i13 = i10;
                if (p6Var.i() != i13) {
                    bVar2 = bVar;
                    i14 = i11;
                    i15 = i12;
                    list2 = list;
                    return new p6(fVar, v4Var, i14, i15, z11, i13, eVar, bVar2, list2, null);
                }
                i14 = i11;
                if (p6Var.e() != i14) {
                    bVar2 = bVar;
                    i15 = i12;
                    list2 = list;
                    return new p6(fVar, v4Var, i14, i15, z11, i13, eVar, bVar2, list2, null);
                }
                i15 = i12;
                if (p6Var.g() != i15 || !Intrinsics.g(p6Var.a(), eVar)) {
                    bVar2 = bVar;
                    list2 = list;
                    return new p6(fVar, v4Var, i14, i15, z11, i13, eVar, bVar2, list2, null);
                }
                list2 = list;
                if (Intrinsics.g(p6Var.k(), list2)) {
                    bVar2 = bVar;
                    if (p6Var.b() == bVar2) {
                        return p6Var;
                    }
                } else {
                    bVar2 = bVar;
                }
                return new p6(fVar, v4Var, i14, i15, z11, i13, eVar, bVar2, list2, null);
            }
            bVar2 = bVar;
        } else {
            bVar2 = bVar;
            z11 = z10;
        }
        i13 = i10;
        i14 = i11;
        i15 = i12;
        list2 = list;
        return new p6(fVar, v4Var, i14, i15, z11, i13, eVar, bVar2, list2, null);
    }

    public static p6 c(p6 p6Var, androidx.compose.ui.text.f fVar, androidx.compose.ui.text.v4 v4Var, androidx.compose.ui.unit.e eVar, y.b bVar, boolean z10, int i10, int i11, int i12, List list, int i13, Object obj) {
        if ((i13 & 32) != 0) {
            z10 = true;
        }
        if ((i13 & 64) != 0) {
            androidx.compose.ui.text.style.z.f37097b.getClass();
            i10 = androidx.compose.ui.text.style.z.f37098c;
        }
        if ((i13 & 128) != 0) {
            i11 = Integer.MAX_VALUE;
        }
        if ((i13 & 256) != 0) {
            i12 = 1;
        }
        return b(p6Var, fVar, v4Var, eVar, bVar, z10, i10, i11, i12, list);
    }
}