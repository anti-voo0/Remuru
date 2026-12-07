package androidx.compose.ui.text.platform;

import android.graphics.Typeface;
import android.os.Build;
import android.text.SpannableString;
import android.text.style.ScaleXSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.c1;
import androidx.compose.ui.text.c0;
import androidx.compose.ui.text.f;
import androidx.compose.ui.text.font.q0;
import androidx.compose.ui.text.font.r0;
import androidx.compose.ui.text.font.v0;
import androidx.compose.ui.text.font.y;
import androidx.compose.ui.text.font.z0;
import androidx.compose.ui.text.x4;
import androidx.compose.ui.text.y4;
import androidx.compose.ui.text.z3;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: AndroidAccessibilitySpannableString.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001a;\u0010\u0010\u001a\u00020\u000f*\u00020\u00072\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u0012*\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Landroidx/compose/ui/text/f;", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "Landroidx/compose/ui/text/platform/e0;", "urlSpanCache", "Landroid/text/SpannableString;", "b", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/text/platform/e0;)Landroid/text/SpannableString;", "Landroidx/compose/ui/text/z3;", "spanStyle", "", "start", "end", "", "a", "(Landroid/text/SpannableString;Landroidx/compose/ui/text/z3;IILandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;)V", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/c0;", "Landroidx/compose/ui/text/c0$b;", "c", "(Landroidx/compose/ui/text/f$e;)Landroidx/compose/ui/text/f$e;", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAndroidAccessibilitySpannableString.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidAccessibilitySpannableString.android.kt\nandroidx/compose/ui/text/platform/AndroidAccessibilitySpannableString_androidKt\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,198:1\n35#2,5:199\n35#2,5:204\n35#2,5:209\n35#2,5:214\n*S KotlinDebug\n*F\n+ 1 AndroidAccessibilitySpannableString.android.kt\nandroidx/compose/ui/text/platform/AndroidAccessibilitySpannableString_androidKt\n*L\n59#1:199,5\n66#1:204,5\n76#1:209,5\n85#1:214,5\n*E\n"})
public final class a {
    private static final void a(SpannableString spannableString, z3 z3Var, int i10, int i11, androidx.compose.ui.unit.e eVar, y.b bVar) {
        int iJ;
        int iN;
        b1.d.n(spannableString, z3Var.m(), i10, i11);
        b1.d.s(spannableString, z3Var.q(), eVar, i10, i11);
        if (z3Var.t() != null || z3Var.r() != null) {
            v0 v0VarT = z3Var.t();
            if (v0VarT == null) {
                v0.f36556b.getClass();
                v0VarT = v0.f36570p;
            }
            q0 q0VarR = z3Var.r();
            if (q0VarR != null) {
                iJ = q0VarR.j();
            } else {
                q0.f36507b.getClass();
                iJ = q0.f36508c;
            }
            spannableString.setSpan(new StyleSpan(androidx.compose.ui.text.font.j.c(v0VarT, iJ)), i10, i11, 33);
        }
        if (z3Var.o() != null) {
            if (z3Var.o() instanceof z0) {
                spannableString.setSpan(new TypefaceSpan(((z0) z3Var.o()).n()), i10, i11, 33);
            } else if (Build.VERSION.SDK_INT >= 28) {
                androidx.compose.ui.text.font.y yVarO = z3Var.o();
                r0 r0VarS = z3Var.s();
                if (r0VarS != null) {
                    iN = r0VarS.n();
                } else {
                    r0.f36516b.getClass();
                    iN = r0.f36520f;
                }
                Object value = y.b.c(bVar, yVarO, null, 0, iN, 6, null).getValue();
                Intrinsics.n(value, "null cannot be cast to non-null type android.graphics.Typeface");
                spannableString.setSpan(t.f36961a.a((Typeface) value), i10, i11, 33);
            }
        }
        if (z3Var.y() != null) {
            androidx.compose.ui.text.style.n nVarY = z3Var.y();
            androidx.compose.ui.text.style.n.f37056b.getClass();
            if (nVarY.d(androidx.compose.ui.text.style.n.f37059e)) {
                spannableString.setSpan(new UnderlineSpan(), i10, i11, 33);
            }
            if (z3Var.y().d(androidx.compose.ui.text.style.n.f37060f)) {
                spannableString.setSpan(new StrikethroughSpan(), i10, i11, 33);
            }
        }
        if (z3Var.A() != null) {
            spannableString.setSpan(new ScaleXSpan(z3Var.A().d()), i10, i11, 33);
        }
        b1.d.w(spannableString, z3Var.v(), i10, i11);
        b1.d.j(spannableString, z3Var.j(), i10, i11);
    }

    @qd.l
    @c1({c1.a.LIBRARY_GROUP})
    @androidx.compose.ui.text.z
    public static final SpannableString b(@qd.l androidx.compose.ui.text.f fVar, @qd.l androidx.compose.ui.unit.e eVar, @qd.l y.b bVar, @qd.l e0 e0Var) {
        SpannableString spannableString = new SpannableString(fVar.m());
        List<f.e<z3>> listJ = fVar.j();
        if (listJ != null) {
            int size = listJ.size();
            for (int i10 = 0; i10 < size; i10++) {
                f.e<z3> eVar2 = listJ.get(i10);
                a(spannableString, z3.d(eVar2.a(), 0L, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65503, null), eVar2.b(), eVar2.c(), eVar, bVar);
            }
        }
        List<f.e<x4>> listN = fVar.n(0, fVar.length());
        int size2 = listN.size();
        for (int i11 = 0; i11 < size2; i11++) {
            f.e<x4> eVar3 = listN.get(i11);
            spannableString.setSpan(b1.f.a(eVar3.a()), eVar3.b(), eVar3.c(), 33);
        }
        List<f.e<y4>> listO = fVar.o(0, fVar.length());
        int size3 = listO.size();
        for (int i12 = 0; i12 < size3; i12++) {
            f.e<y4> eVar4 = listO.get(i12);
            spannableString.setSpan(e0Var.c(eVar4.a()), eVar4.b(), eVar4.c(), 33);
        }
        List<f.e<androidx.compose.ui.text.c0>> listF = fVar.f(0, fVar.length());
        int size4 = listF.size();
        for (int i13 = 0; i13 < size4; i13++) {
            f.e<androidx.compose.ui.text.c0> eVar5 = listF.get(i13);
            if (eVar5.i() != eVar5.g()) {
                androidx.compose.ui.text.c0 c0VarH = eVar5.h();
                if ((c0VarH instanceof c0.b) && ((c0.b) c0VarH).a() == null) {
                    spannableString.setSpan(e0Var.b(c(eVar5)), eVar5.i(), eVar5.g(), 33);
                } else {
                    spannableString.setSpan(e0Var.a(eVar5), eVar5.i(), eVar5.g(), 33);
                }
            }
        }
        return spannableString;
    }

    private static final f.e<c0.b> c(f.e<androidx.compose.ui.text.c0> eVar) {
        androidx.compose.ui.text.c0 c0VarH = eVar.h();
        Intrinsics.n(c0VarH, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
        return new f.e<>((c0.b) c0VarH, eVar.i(), eVar.g());
    }
}