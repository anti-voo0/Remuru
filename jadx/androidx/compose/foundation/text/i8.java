package androidx.compose.foundation.text;

import androidx.compose.ui.text.font.y;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextFieldSize.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ?\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u0011\u0010\fJ\u0015\u0010\u0012\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010\n\u001a\u00020\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010\u0013R+\u00105\u001a\u00020/2\u0006\u00100\u001a\u00020/8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0017\u00101\u001a\u0004\b%\u00102\"\u0004\b3\u00104R\u0016\u00107\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u00106¨\u00068"}, d2 = {"Landroidx/compose/foundation/text/i8;", "", "Landroidx/compose/ui/unit/x;", "layoutDirection", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "Landroidx/compose/ui/text/v4;", "resolvedStyle", "typeface", "<init>", "(Landroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/text/v4;Ljava/lang/Object;)V", "Landroidx/compose/ui/unit/v;", "a", "(Ljava/lang/Object;)J", "", "o", "q", "(Ljava/lang/Object;)V", "b", "(Landroidx/compose/ui/text/font/y$b;)J", "Landroidx/compose/ui/unit/x;", "f", "()Landroidx/compose/ui/unit/x;", "l", "(Landroidx/compose/ui/unit/x;)V", "Landroidx/compose/ui/unit/e;", "c", "()Landroidx/compose/ui/unit/e;", "i", "(Landroidx/compose/ui/unit/e;)V", "Landroidx/compose/ui/text/font/y$b;", "e", "()Landroidx/compose/ui/text/font/y$b;", "k", "(Landroidx/compose/ui/text/font/y$b;)V", "d", "Landroidx/compose/ui/text/v4;", "g", "()Landroidx/compose/ui/text/v4;", "m", "(Landroidx/compose/ui/text/v4;)V", "Ljava/lang/Object;", "h", "()Ljava/lang/Object;", "n", "", "<set-?>", "Landroidx/compose/runtime/e5;", "()Z", "j", "(Z)V", "dirty", "J", "minSize", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldSize.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSize.kt\nandroidx/compose/foundation/text/TextFieldSize\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,298:1\n85#2:299\n117#2,2:300\n*S KotlinDebug\n*F\n+ 1 TextFieldSize.kt\nandroidx/compose/foundation/text/TextFieldSize\n*L\n206#1:299\n206#1:300,2\n*E\n"})
final class i8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.unit.x f13723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.unit.e f13724b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private y.b f13725c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.text.v4 f13726d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private Object f13727e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f13728f = androidx.compose.runtime.y8.g(Boolean.TRUE, null, 2, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f13729g;

    public i8(@qd.l androidx.compose.ui.unit.x xVar, @qd.l androidx.compose.ui.unit.e eVar, @qd.l y.b bVar, @qd.l androidx.compose.ui.text.v4 v4Var, @qd.l Object obj) {
        this.f13723a = xVar;
        this.f13724b = eVar;
        this.f13725c = bVar;
        this.f13726d = v4Var;
        this.f13727e = obj;
        this.f13729g = b(this.f13725c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final boolean d() {
        return ((Boolean) this.f13728f.getValue()).booleanValue();
    }

    private final void j(boolean z10) {
        this.f13728f.setValue(Boolean.valueOf(z10));
    }

    public static /* synthetic */ void p(i8 i8Var, androidx.compose.ui.unit.x xVar, androidx.compose.ui.unit.e eVar, y.b bVar, androidx.compose.ui.text.v4 v4Var, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            xVar = i8Var.f13723a;
        }
        if ((i10 & 2) != 0) {
            eVar = i8Var.f13724b;
        }
        if ((i10 & 4) != 0) {
            bVar = i8Var.f13725c;
        }
        if ((i10 & 8) != 0) {
            v4Var = i8Var.f13726d;
        }
        if ((i10 & 16) != 0) {
            obj = i8Var.f13727e;
        }
        Object obj3 = obj;
        y.b bVar2 = bVar;
        androidx.compose.ui.unit.x xVar2 = xVar;
        i8Var.o(xVar2, eVar, bVar2, v4Var, obj3);
    }

    public final long a(@qd.l Object obj) {
        q(obj);
        if (d()) {
            this.f13729g = b(this.f13725c);
            j(false);
        }
        return this.f13729g;
    }

    public final long b(@qd.l y.b bVar) {
        return z6.b(this.f13726d, this.f13724b, bVar, null, 0, 24, null);
    }

    @qd.l
    public final androidx.compose.ui.unit.e c() {
        return this.f13724b;
    }

    @qd.l
    public final y.b e() {
        return this.f13725c;
    }

    @qd.l
    public final androidx.compose.ui.unit.x f() {
        return this.f13723a;
    }

    @qd.l
    public final androidx.compose.ui.text.v4 g() {
        return this.f13726d;
    }

    @qd.l
    public final Object h() {
        return this.f13727e;
    }

    public final void i(@qd.l androidx.compose.ui.unit.e eVar) {
        this.f13724b = eVar;
    }

    public final void k(@qd.l y.b bVar) {
        this.f13725c = bVar;
    }

    public final void l(@qd.l androidx.compose.ui.unit.x xVar) {
        this.f13723a = xVar;
    }

    public final void m(@qd.l androidx.compose.ui.text.v4 v4Var) {
        this.f13726d = v4Var;
    }

    public final void n(@qd.l Object obj) {
        this.f13727e = obj;
    }

    public final void o(@qd.l androidx.compose.ui.unit.x xVar, @qd.l androidx.compose.ui.unit.e eVar, @qd.l y.b bVar, @qd.l androidx.compose.ui.text.v4 v4Var, @qd.l Object obj) {
        if (xVar == this.f13723a && Intrinsics.g(eVar, this.f13724b) && Intrinsics.g(bVar, this.f13725c) && Intrinsics.g(v4Var, this.f13726d)) {
            q(obj);
            return;
        }
        this.f13723a = xVar;
        this.f13724b = eVar;
        this.f13725c = bVar;
        this.f13726d = v4Var;
        j(true);
    }

    public final void q(@qd.l Object obj) {
        if (Intrinsics.g(obj, this.f13727e)) {
            return;
        }
        this.f13727e = obj;
        j(true);
    }
}