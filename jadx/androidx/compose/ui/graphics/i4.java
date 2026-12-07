package androidx.compose.ui.graphics;

import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PathHitTester.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0003\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\"\u0014\u0010\b\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0007¨\u0006\t"}, d2 = {"Landroidx/compose/ui/graphics/d4;", "path", "", "tolerance", "Landroidx/compose/ui/graphics/h4;", "a", "(Landroidx/compose/ui/graphics/d4;F)Landroidx/compose/ui/graphics/h4;", "Landroidx/compose/ui/graphics/d4;", "EmptyPath", "ui-graphics"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPathHitTester.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PathHitTester.kt\nandroidx/compose/ui/graphics/PathHitTesterKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,163:1\n1#2:164\n*E\n"})
public final class i4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final d4 f32546a = c1.a();

    @qd.l
    public static final h4 a(@qd.l d4 d4Var, @androidx.annotation.x(from = 0.0d) float f10) {
        h4 h4Var = new h4();
        h4Var.b(d4Var, f10);
        return h4Var;
    }

    public static /* synthetic */ h4 b(d4 d4Var, float f10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            f10 = 0.5f;
        }
        return a(d4Var, f10);
    }
}