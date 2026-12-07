package androidx.compose.foundation.text.input;

import androidx.compose.foundation.text.input.q;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.ui.graphics.h5;
import androidx.compose.ui.text.f;
import androidx.compose.ui.text.font.q0;
import androidx.compose.ui.text.font.r0;
import androidx.compose.ui.text.font.v0;
import androidx.compose.ui.text.t4;
import androidx.compose.ui.text.u4;
import androidx.compose.ui.text.z0;
import androidx.compose.ui.text.z3;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextFieldState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\t\u001a\u00020\b*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0019\u0010\u000b\u001a\u00020\b*\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\n\u001a\u0011\u0010\f\u001a\u00020\b*\u00020\u0004¢\u0006\u0004\b\f\u0010\r\u001aC\u0010\u0015\u001a\u0012\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00110\u0010j\u0002`\u00120\u00142\b\u0010\u000e\u001a\u0004\u0018\u00010\u00022\u0018\u0010\u0013\u001a\u0014\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00110\u0010j\u0002`\u0012\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0011\u0010\u0018\u001a\u00020\u0017*\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"", "initialText", "Landroidx/compose/ui/text/t4;", "initialSelection", "Landroidx/compose/foundation/text/input/q;", "e", "(Ljava/lang/String;JLandroidx/compose/runtime/h0;II)Landroidx/compose/foundation/text/input/q;", "text", "", "g", "(Landroidx/compose/foundation/text/input/q;Ljava/lang/String;)V", "h", "c", "(Landroidx/compose/foundation/text/input/q;)V", "composition", "Landroidx/compose/runtime/collection/d;", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/f$a;", "Landroidx/compose/foundation/text/input/PlacedAnnotation;", "annotationList", "", "d", "(Landroidx/compose/ui/text/t4;Landroidx/compose/runtime/collection/d;)Ljava/util/List;", "Landroidx/compose/foundation/text/input/k;", "i", "(Landroidx/compose/foundation/text/input/q;)Landroidx/compose/foundation/text/input/k;", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldStateKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldState\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,794:1\n1047#2,6:795\n180#3,8:801\n180#3,8:809\n180#3,8:817\n519#4:825\n1#5:826\n*S KotlinDebug\n*F\n+ 1 TextFieldState.kt\nandroidx/compose/foundation/text/input/TextFieldStateKt\n*L\n674#1:795,6\n694#1:801,8\n718#1:809,8\n740#1:817,8\n757#1:825\n*E\n"})
public final class s {
    public static final void c(@qd.l q qVar) {
        k kVarD = qVar.D();
        try {
            l.b(kVarD, 0, kVarD.r());
            kVarD.B(kVarD.r());
            qVar.e(kVarD);
        } finally {
            qVar.l();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<f.e<f.a>> d(t4 t4Var, androidx.compose.runtime.collection.d<f.e<f.a>> dVar) {
        if (dVar != null && dVar.J() != 0) {
            return CollectionsKt.a6(dVar.i());
        }
        if (t4Var == null || t4.h(t4Var.r())) {
            return EmptyList.f107855a;
        }
        androidx.compose.ui.text.style.n.f37056b.getClass();
        return CollectionsKt.l(new f.e(new z3(0L, 0L, (v0) null, (q0) null, (r0) null, (androidx.compose.ui.text.font.y) null, (String) null, 0L, (androidx.compose.ui.text.style.a) null, (androidx.compose.ui.text.style.u) null, (a1.e) null, 0L, androidx.compose.ui.text.style.n.f37059e, (h5) null, (z0) null, (androidx.compose.ui.graphics.drawscope.i) null, 61439, (DefaultConstructorMarker) null), t4.l(t4Var.r()), t4.k(t4Var.r())));
    }

    @k0(endOffset = 30088, key = 1125389485, startOffset = 29845)
    @qd.l
    @androidx.compose.runtime.q
    public static final q e(@qd.m final String str, final long j10, @qd.m h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            str = "";
        }
        if ((i11 & 2) != 0) {
            int length = str.length();
            j10 = u4.b(length, length);
        }
        if (j0.G()) {
            j0.Q(1125389485, i10, -1, "androidx.compose.foundation.text.input.rememberTextFieldState (TextFieldState.kt:673)");
        }
        Object[] objArr = new Object[0];
        q.b bVar = q.b.f14640a;
        boolean z10 = ((((i10 & 14) ^ 6) > 4 && h0Var.M(str)) || (i10 & 6) == 4) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.U(j10)) || (i10 & 48) == 32);
        Object objR0 = h0Var.r0();
        if (z10 || objR0 == h0.f30440a.a()) {
            objR0 = new Function0() { // from class: androidx.compose.foundation.text.input.r
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return s.f(str, j10);
                }
            };
            h0Var.h0(objR0);
        }
        q qVar = (q) androidx.compose.runtime.saveable.j.l(objArr, bVar, (Function0) objR0, h0Var, 48);
        if (j0.G()) {
            j0.P();
        }
        return qVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final q f(String str, long j10) {
        return new q(str, j10, (DefaultConstructorMarker) null);
    }

    public static final void g(@qd.l q qVar, @qd.l String str) {
        k kVarD = qVar.D();
        try {
            kVarD.C(0, kVarD.r(), str);
            kVarD.B(kVarD.r());
            qVar.e(kVarD);
        } finally {
            qVar.l();
        }
    }

    public static final void h(@qd.l q qVar, @qd.l String str) {
        k kVarD = qVar.D();
        try {
            kVarD.C(0, kVarD.r(), str);
            l.h(kVarD);
            qVar.e(kVarD);
        } finally {
            qVar.l();
        }
    }

    @qd.l
    public static final k i(@qd.l q qVar) {
        k kVar = new k(qVar.v(), null, null, null, 14, null);
        kVar.I(true);
        return kVar;
    }
}