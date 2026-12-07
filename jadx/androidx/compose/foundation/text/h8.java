package androidx.compose.foundation.text;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: TextFieldScroll.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.a9
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b&\b\u0001\u0018\u0000 #2\u00020\u0001:\u0001\u001bB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bJ-\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019R+\u0010!\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R+\u0010%\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u00048F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u001c\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010 R+\u0010,\u001a\u00020\f2\u0006\u0010\u001a\u001a\u00020\f8F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\"\u00106\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b0\u00101\u001a\u0004\b2\u00103\"\u0004\b4\u00105R+\u0010\t\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u00028F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;¨\u0006<"}, d2 = {"Landroidx/compose/foundation/text/h8;", "", "Landroidx/compose/foundation/gestures/u3;", "initialOrientation", "", "initial", "<init>", "(Landroidx/compose/foundation/gestures/u3;F)V", "()V", "orientation", "Lo0/j;", "cursorRect", "", "containerSize", "textFieldSize", "", "r", "(Landroidx/compose/foundation/gestures/u3;Lo0/j;II)V", "cursorStart", "cursorEnd", "f", "(FFI)V", "Landroidx/compose/ui/text/t4;", "selection", "i", "(J)I", "<set-?>", "a", "Landroidx/compose/runtime/b5;", "h", "()F", "n", "(F)V", "offset", "b", "g", "m", "maximum", "c", "Landroidx/compose/runtime/c5;", "l", "()I", "q", "(I)V", "viewportSize", "d", "Lo0/j;", "previousCursorRect", "e", "J", "k", "()J", "p", "(J)V", "previousSelection", "Landroidx/compose/runtime/e5;", "j", "()Landroidx/compose/foundation/gestures/u3;", "o", "(Landroidx/compose/foundation/gestures/u3;)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldScroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollerPosition\n+ 2 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 3 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,399:1\n80#2:400\n113#2,2:401\n80#2:403\n113#2,2:404\n78#3:406\n111#3,2:407\n85#4:409\n117#4,2:410\n*S KotlinDebug\n*F\n+ 1 TextFieldScroll.kt\nandroidx/compose/foundation/text/TextFieldScrollerPosition\n*L\n280#1:400\n280#1:401,2\n286#1:403\n286#1:404,2\n290#1:406\n290#1:407,2\n305#1:409\n305#1:410,2\n*E\n"})
public final class h8 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f13656h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.b5 f13658a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.b5 f13659b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.c5 f13660c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private o0.j f13661d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f13662e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.e5 f13663f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    public static final a f13655g = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.saveable.d0<h8, Object> f13657i = androidx.compose.runtime.saveable.b.b(new f8(), new g8());

    /* JADX INFO: compiled from: TextFieldScroll.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/foundation/text/h8$a;", "", "<init>", "()V", "Landroidx/compose/runtime/saveable/d0;", "Landroidx/compose/foundation/text/h8;", "Saver", "Landroidx/compose/runtime/saveable/d0;", "a", "()Landroidx/compose/runtime/saveable/d0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final androidx.compose.runtime.saveable.d0<h8, Object> a() {
            return h8.f13657i;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public h8(@qd.l androidx.compose.foundation.gestures.u3 u3Var, float f10) {
        this.f13658a = androidx.compose.runtime.a6.b(f10);
        this.f13659b = androidx.compose.runtime.a6.b(0.0f);
        this.f13660c = androidx.compose.runtime.b8.b(0);
        o0.j.f114495e.getClass();
        this.f13661d = o0.j.f114497g;
        androidx.compose.ui.text.t4.f37106b.getClass();
        this.f13662e = androidx.compose.ui.text.t4.f37107c;
        this.f13663f = androidx.compose.runtime.t8.k(u3Var, androidx.compose.runtime.t8.A());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List c(androidx.compose.runtime.saveable.h0 h0Var, h8 h8Var) {
        return CollectionsKt.Q(Float.valueOf(h8Var.f13658a.d()), Boolean.valueOf(h8Var.j() == androidx.compose.foundation.gestures.u3.Vertical));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final h8 d(List list) {
        Object obj = list.get(1);
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlin.Boolean");
        androidx.compose.foundation.gestures.u3 u3Var = ((Boolean) obj).booleanValue() ? androidx.compose.foundation.gestures.u3.Vertical : androidx.compose.foundation.gestures.u3.Horizontal;
        Object obj2 = list.get(0);
        Intrinsics.n(obj2, "null cannot be cast to non-null type kotlin.Float");
        return new h8(u3Var, ((Float) obj2).floatValue());
    }

    private final void m(float f10) {
        this.f13659b.A(f10);
    }

    private final void q(int i10) {
        this.f13660c.o(i10);
    }

    public final void f(float f10, float f11, int i10) {
        float fD = this.f13658a.d();
        float f12 = i10;
        float f13 = fD + f12;
        n(this.f13658a.d() + ((f11 <= f13 && (f10 >= fD || f11 - f10 <= f12)) ? (f10 >= fD || f11 - f10 > f12) ? 0.0f : f10 - fD : f11 - f13));
    }

    public final float g() {
        return this.f13659b.d();
    }

    public final float h() {
        return this.f13658a.d();
    }

    public final int i(long j10) {
        int iN = androidx.compose.ui.text.t4.n(j10);
        long j11 = this.f13662e;
        if (iN != ((int) (j11 >> 32))) {
            return (int) (j10 >> 32);
        }
        int i10 = (int) (j10 & 4294967295L);
        return i10 != ((int) (j11 & 4294967295L)) ? i10 : androidx.compose.ui.text.t4.l(j10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    public final androidx.compose.foundation.gestures.u3 j() {
        return (androidx.compose.foundation.gestures.u3) this.f13663f.getValue();
    }

    public final long k() {
        return this.f13662e;
    }

    public final int l() {
        return this.f13660c.h();
    }

    public final void n(float f10) {
        this.f13658a.A(f10);
    }

    public final void o(@qd.l androidx.compose.foundation.gestures.u3 u3Var) {
        this.f13663f.setValue(u3Var);
    }

    public final void p(long j10) {
        this.f13662e = j10;
    }

    public final void r(@qd.l androidx.compose.foundation.gestures.u3 u3Var, @qd.l o0.j jVar, int i10, int i11) {
        float f10 = i11 - i10;
        m(f10);
        if (jVar.t() != this.f13661d.t() || jVar.B() != this.f13661d.B()) {
            boolean z10 = u3Var == androidx.compose.foundation.gestures.u3.Vertical;
            f(z10 ? jVar.B() : jVar.t(), z10 ? jVar.j() : jVar.x(), i10);
            this.f13661d = jVar;
        }
        n(RangesKt.H(this.f13658a.d(), 0.0f, f10));
        q(i10);
    }

    public /* synthetic */ h8(androidx.compose.foundation.gestures.u3 u3Var, float f10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(u3Var, (i10 & 2) != 0 ? 0.0f : f10);
    }

    public h8() {
        this(androidx.compose.foundation.gestures.u3.Vertical, 0.0f, 2, null);
    }
}