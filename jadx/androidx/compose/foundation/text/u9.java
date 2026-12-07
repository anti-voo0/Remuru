package androidx.compose.foundation.text;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ValidatingOffsetMapping.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a%\u0010\n\u001a\u00020\t*\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0012\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u000f\"\u001a\u0010\u0018\u001a\u00020\u00138\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Landroidx/compose/ui/text/input/j1;", "Landroidx/compose/ui/text/f;", "text", "Landroidx/compose/ui/text/input/h1;", "c", "(Landroidx/compose/ui/text/input/j1;Landroidx/compose/ui/text/f;)Landroidx/compose/ui/text/input/h1;", "", "originalLength", "limit", "", "e", "(Landroidx/compose/ui/text/input/h1;II)V", "originalOffset", "offset", "h", "(III)V", "transformedOffset", "transformedLength", "g", "Landroidx/compose/ui/text/input/m0;", "a", "Landroidx/compose/ui/text/input/m0;", "d", "()Landroidx/compose/ui/text/input/m0;", "ValidatingEmptyOffsetMappingIdentity", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nValidatingOffsetMapping.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ValidatingOffsetMapping.kt\nandroidx/compose/foundation/text/ValidatingOffsetMappingKt\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n*L\n1#1,135:1\n51#2,4:136\n51#2,4:140\n*S KotlinDebug\n*F\n+ 1 ValidatingOffsetMapping.kt\nandroidx/compose/foundation/text/ValidatingOffsetMappingKt\n*L\n117#1:136,4\n129#1:140,4\n*E\n"})
public final class u9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.ui.text.input.m0 f15893a = new t9(androidx.compose.ui.text.input.m0.f36717a.a(), 0, 0);

    @qd.l
    public static final androidx.compose.ui.text.input.h1 c(@qd.l androidx.compose.ui.text.input.j1 j1Var, @qd.l androidx.compose.ui.text.f fVar) {
        androidx.compose.ui.text.input.h1 h1VarA = j1Var.a(fVar);
        f(h1VarA, fVar.length(), 0, 2, null);
        return new androidx.compose.ui.text.input.h1(h1VarA.b(), new t9(h1VarA.a(), fVar.length(), h1VarA.b().length()));
    }

    @qd.l
    public static final androidx.compose.ui.text.input.m0 d() {
        return f15893a;
    }

    @androidx.annotation.m1
    public static final void e(@qd.l androidx.compose.ui.text.input.h1 h1Var, int i10, int i11) {
        int length = h1Var.b().length();
        int iMin = Math.min(i10, i11);
        for (int i12 = 0; i12 < iMin; i12++) {
            g(h1Var.a().b(i12), length, i12);
        }
        g(h1Var.a().b(i10), length, i10);
        int iMin2 = Math.min(length, i11);
        for (int i13 = 0; i13 < iMin2; i13++) {
            h(h1Var.a().a(i13), i10, i13);
        }
        h(h1Var.a().a(length), i10, length);
    }

    public static /* synthetic */ void f(androidx.compose.ui.text.input.h1 h1Var, int i10, int i11, int i12, Object obj) {
        if ((i12 & 2) != 0) {
            i11 = 100;
        }
        e(h1Var, i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(int i10, int i11, int i12) {
        boolean z10 = false;
        if (i10 >= 0 && i10 <= i11) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        StringBuilder sbA = androidx.camera.camera2.internal.i1.a("OffsetMapping.originalToTransformed returned invalid mapping: ", i12, " -> ", i10, " is not in range of transformed text [0, ");
        sbA.append(i11);
        sbA.append(']');
        androidx.compose.foundation.internal.g.i(sbA.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(int i10, int i11, int i12) {
        boolean z10 = false;
        if (i10 >= 0 && i10 <= i11) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        StringBuilder sbA = androidx.camera.camera2.internal.i1.a("OffsetMapping.transformedToOriginal returned invalid mapping: ", i12, " -> ", i10, " is not in range of original text [0, ");
        sbA.append(i11);
        sbA.append(']');
        androidx.compose.foundation.internal.g.i(sbA.toString());
    }
}