package androidx.compose.ui.layout;

import androidx.compose.runtime.a6;
import androidx.compose.runtime.b5;
import androidx.compose.runtime.d5;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.e8;
import androidx.compose.runtime.t8;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: WindowInsetsRulers.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R+\u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR+\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00068V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR+\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00118V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R+\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u0007\u001a\u00020\u00198V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u001a\u001a\u0004\b\b\u0010\u001b\"\u0004\b\u001c\u0010\u001dR+\u0010\"\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u00118V@VX\u0096\u008e\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010\u0013\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R\u001a\u0010(\u001a\u00020#8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010*\u001a\u00020#8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010%\u001a\u0004\b\u0012\u0010'R\"\u0010/\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b.\u0010\u001dR\"\u00101\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010-\u001a\u0004\b$\u0010\u001b\"\u0004\b0\u0010\u001dR\"\u00103\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010-\u001a\u0004\b)\u0010\u001b\"\u0004\b2\u0010\u001dR\"\u00105\u001a\u00020+8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010-\u001a\u0004\b,\u0010\u001b\"\u0004\b4\u0010\u001d¨\u00066"}, d2 = {"Landroidx/compose/ui/layout/b4;", "Landroidx/compose/ui/layout/w2;", "", "name", "<init>", "(Ljava/lang/String;)V", "", "<set-?>", "a", "Landroidx/compose/runtime/e5;", "isVisible", "()Z", "q", "(Z)V", "b", "j", "isAnimating", "", "c", "Landroidx/compose/runtime/b5;", "d", "()F", "m", "(F)V", "fraction", "", "Landroidx/compose/runtime/d5;", "()J", "l", "(J)V", "durationMillis", "e", "getAlpha", "i", "alpha", "Landroidx/compose/ui/layout/x2;", "f", "Landroidx/compose/ui/layout/x2;", "getSource", "()Landroidx/compose/ui/layout/x2;", "source", "g", "target", "Landroidx/compose/ui/layout/r3;", "h", "J", "k", "current", "n", "maximum", "o", "sourceValueInsets", "p", "targetValueInsets", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nWindowInsetsRulers.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsRulers.android.kt\nandroidx/compose/ui/layout/WindowWindowInsetsAnimationValues\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 SnapshotLongState.kt\nandroidx/compose/runtime/SnapshotLongStateKt__SnapshotLongStateKt\n*L\n1#1,477:1\n85#2:478\n117#2,2:479\n85#2:481\n117#2,2:482\n80#3:484\n113#3,2:485\n80#3:490\n113#3,2:491\n79#4:487\n112#4,2:488\n*S KotlinDebug\n*F\n+ 1 WindowInsetsRulers.android.kt\nandroidx/compose/ui/layout/WindowWindowInsetsAnimationValues\n*L\n60#1:478\n60#1:479,2\n61#1:481\n61#1:482,2\n62#1:484\n62#1:485,2\n64#1:490\n64#1:491,2\n63#1:487\n63#1:488,2\n*E\n"})
public final class b4 implements w2 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f34054l = 8;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private final x2 f34060f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final x2 f34061g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final e5 f34055a = t8.l(Boolean.TRUE, null, 2, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final e5 f34056b = t8.l(Boolean.FALSE, null, 2, null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final b5 f34057c = a6.b(0.0f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final d5 f34058d = e8.b(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final b5 f34059e = a6.b(1.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f34062h = s3.c();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f34063i = s3.c();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f34064j = s3.c();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f34065k = s3.c();

    public b4(@qd.l String str) {
        this.f34060f = new y2(androidx.camera.core.k.a(str, " source"));
        this.f34061g = new y2(androidx.camera.core.k.a(str, " target"));
    }

    @Override // androidx.compose.ui.layout.v3
    public long a() {
        return this.f34058d.j();
    }

    @Override // androidx.compose.ui.layout.v3
    public boolean b() {
        return ((Boolean) this.f34056b.getValue()).booleanValue();
    }

    @Override // androidx.compose.ui.layout.v3
    @qd.l
    public x2 c() {
        return this.f34061g;
    }

    @Override // androidx.compose.ui.layout.v3
    public float d() {
        return this.f34057c.d();
    }

    public final long e() {
        return this.f34062h;
    }

    public final long f() {
        return this.f34063i;
    }

    public final long g() {
        return this.f34064j;
    }

    @Override // androidx.compose.ui.layout.v3
    public float getAlpha() {
        return this.f34059e.d();
    }

    @Override // androidx.compose.ui.layout.v3
    @qd.l
    public x2 getSource() {
        return this.f34060f;
    }

    public final long h() {
        return this.f34065k;
    }

    public void i(float f10) {
        this.f34059e.A(f10);
    }

    @Override // androidx.compose.ui.layout.v3
    public boolean isVisible() {
        return ((Boolean) this.f34055a.getValue()).booleanValue();
    }

    public void j(boolean z10) {
        this.f34056b.setValue(Boolean.valueOf(z10));
    }

    public final void k(long j10) {
        this.f34062h = j10;
    }

    public void l(long j10) {
        this.f34058d.U(j10);
    }

    public void m(float f10) {
        this.f34057c.A(f10);
    }

    public final void n(long j10) {
        this.f34063i = j10;
    }

    public final void o(long j10) {
        this.f34064j = j10;
    }

    public final void p(long j10) {
        this.f34065k = j10;
    }

    public void q(boolean z10) {
        this.f34055a.setValue(Boolean.valueOf(z10));
    }
}