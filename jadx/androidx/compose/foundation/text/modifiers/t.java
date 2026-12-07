package androidx.compose.foundation.text.modifiers;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.graphics.d4;
import androidx.compose.ui.text.m4;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: SelectionController.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0011\u0018\u0000 \u001b2\u00020\u0001:\u0001\u0010B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, d2 = {"Landroidx/compose/foundation/text/modifiers/t;", "", "Landroidx/compose/ui/layout/j0;", "layoutCoordinates", "Landroidx/compose/ui/text/m4;", "textLayoutResult", "<init>", "(Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/text/m4;)V", "", "start", "end", "Landroidx/compose/ui/graphics/d4;", "e", "(II)Landroidx/compose/ui/graphics/d4;", "b", "(Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/text/m4;)Landroidx/compose/foundation/text/modifiers/t;", "a", "Landroidx/compose/ui/layout/j0;", "d", "()Landroidx/compose/ui/layout/j0;", "Landroidx/compose/ui/text/m4;", "g", "()Landroidx/compose/ui/text/m4;", "", "f", "()Z", "shouldClip", "c", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
public class t {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f14967d = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final androidx.compose.ui.layout.j0 f14969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private final m4 f14970b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final a f14966c = new a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final t f14968e = new t(null, null);

    /* JADX INFO: compiled from: SelectionController.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/text/modifiers/t$a;", "", "<init>", "()V", "Landroidx/compose/foundation/text/modifiers/t;", "Empty", "Landroidx/compose/foundation/text/modifiers/t;", "a", "()Landroidx/compose/foundation/text/modifiers/t;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final t a() {
            return t.f14968e;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public t(@qd.m androidx.compose.ui.layout.j0 j0Var, @qd.m m4 m4Var) {
        this.f14969a = j0Var;
        this.f14970b = m4Var;
    }

    public static t c(t tVar, androidx.compose.ui.layout.j0 j0Var, m4 m4Var, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i10 & 1) != 0) {
            j0Var = tVar.f14969a;
        }
        if ((i10 & 2) != 0) {
            m4Var = tVar.f14970b;
        }
        tVar.getClass();
        return new t(j0Var, m4Var);
    }

    @qd.l
    public final t b(@qd.m androidx.compose.ui.layout.j0 j0Var, @qd.m m4 m4Var) {
        return new t(j0Var, m4Var);
    }

    @qd.m
    public final androidx.compose.ui.layout.j0 d() {
        return this.f14969a;
    }

    @qd.m
    public d4 e(int i10, int i11) {
        m4 m4Var = this.f14970b;
        if (m4Var != null) {
            return m4Var.A(i10, i11);
        }
        return null;
    }

    public boolean f() {
        m4 m4Var = this.f14970b;
        if (m4Var != null) {
            int iH = m4Var.l().h();
            androidx.compose.ui.text.style.z.f37097b.getClass();
            if (iH != androidx.compose.ui.text.style.z.f37100e && m4Var.i()) {
                return true;
            }
        }
        return false;
    }

    @qd.m
    public final m4 g() {
        return this.f14970b;
    }
}