package com.google.accompanist.drawablepainter;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.f7;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.t8;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.graphics.h0;
import androidx.compose.ui.graphics.i2;
import androidx.compose.ui.graphics.painter.e;
import androidx.compose.ui.graphics.z1;
import androidx.compose.ui.unit.x;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import o0.n;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: DrawablePainter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\u00020\u0007*\u00020\u0019H\u0014¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR+\u0010(\u001a\u00020 2\u0006\u0010!\u001a\u00020 8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R1\u0010.\u001a\u00020)2\u0006\u0010!\u001a\u00020)8B@BX\u0082\u008e\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\b\u0010#\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001b\u00104\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u001a\u00105\u001a\u00020)8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\"\u0010+\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00066"}, d2 = {"Lcom/google/accompanist/drawablepainter/a;", "Landroidx/compose/ui/graphics/painter/e;", "Landroidx/compose/runtime/f7;", "Landroid/graphics/drawable/Drawable;", "drawable", "<init>", "(Landroid/graphics/drawable/Drawable;)V", "", "j", "()V", "q", "w", "", "alpha", "", "a", "(F)Z", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "b", "(Landroidx/compose/ui/graphics/i2;)Z", "Landroidx/compose/ui/unit/x;", "layoutDirection", "c", "(Landroidx/compose/ui/unit/x;)Z", "Landroidx/compose/ui/graphics/drawscope/f;", "l", "(Landroidx/compose/ui/graphics/drawscope/f;)V", "h", "Landroid/graphics/drawable/Drawable;", "s", "()Landroid/graphics/drawable/Drawable;", "", "<set-?>", "i", "Landroidx/compose/runtime/e5;", "r", "()I", "u", "(I)V", "drawInvalidateTick", "Lo0/n;", "t", "()J", "v", "(J)V", "drawableIntrinsicSize", "Landroid/graphics/drawable/Drawable$Callback;", "k", "Lkotlin/Lazy;", "p", "()Landroid/graphics/drawable/Drawable$Callback;", "callback", "intrinsicSize", "drawablepainter_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nDrawablePainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DrawablePainter.kt\ncom/google/accompanist/drawablepainter/DrawablePainter\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 4 Canvas.kt\nandroidx/compose/ui/graphics/CanvasKt\n*L\n1#1,175:1\n81#2:176\n107#2,2:177\n81#2:179\n107#2,2:180\n256#3:182\n47#4,7:183\n*S KotlinDebug\n*F\n+ 1 DrawablePainter.kt\ncom/google/accompanist/drawablepainter/DrawablePainter\n*L\n58#1:176\n58#1:177,2\n59#1:179\n59#1:180,2\n126#1:182\n133#1:183,7\n*E\n"})
public final class a extends e implements f7 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f77202l = 8;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @l
    private final Drawable f77203h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @l
    private final e5 f77204i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @l
    private final e5 f77205j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @l
    private final Lazy f77206k;

    /* JADX INFO: renamed from: com.google.accompanist.drawablepainter.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DrawablePainter.kt */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class C0809a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f77207a;

        static {
            int[] iArr = new int[x.values().length];
            try {
                iArr[x.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[x.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f77207a = iArr;
        }
    }

    /* JADX INFO: compiled from: DrawablePainter.kt */
    @Metadata(d1 = {"\u0000\u0007\n\u0002\b\u0003*\u0001\u0000\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"com/google/accompanist/drawablepainter/a$b$a", "d", "()Lcom/google/accompanist/drawablepainter/a$b$a;"}, k = 3, mv = {1, 9, 0})
    static final class b extends Lambda implements Function0<C0810a> {

        /* JADX INFO: renamed from: com.google.accompanist.drawablepainter.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DrawablePainter.kt */
        @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J'\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"com/google/accompanist/drawablepainter/a$b$a", "Landroid/graphics/drawable/Drawable$Callback;", "Landroid/graphics/drawable/Drawable;", "d", "", "invalidateDrawable", "(Landroid/graphics/drawable/Drawable;)V", "Ljava/lang/Runnable;", "what", "", "time", "scheduleDrawable", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;J)V", "unscheduleDrawable", "(Landroid/graphics/drawable/Drawable;Ljava/lang/Runnable;)V", "drawablepainter_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
        public static final class C0810a implements Drawable.Callback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ a f77209a;

            C0810a(a aVar) {
                this.f77209a = aVar;
            }

            @Override // android.graphics.drawable.Drawable.Callback
            public void invalidateDrawable(@l Drawable d10) {
                Intrinsics.p(d10, "d");
                a aVar = this.f77209a;
                aVar.u(aVar.r() + 1);
                a aVar2 = this.f77209a;
                aVar2.v(com.google.accompanist.drawablepainter.b.c(aVar2.s()));
            }

            @Override // android.graphics.drawable.Drawable.Callback
            public void scheduleDrawable(@l Drawable d10, @l Runnable what, long j10) {
                Intrinsics.p(d10, "d");
                Intrinsics.p(what, "what");
                com.google.accompanist.drawablepainter.b.d().postAtTime(what, j10);
            }

            @Override // android.graphics.drawable.Drawable.Callback
            public void unscheduleDrawable(@l Drawable d10, @l Runnable what) {
                Intrinsics.p(d10, "d");
                Intrinsics.p(what, "what");
                com.google.accompanist.drawablepainter.b.d().removeCallbacks(what);
            }
        }

        b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @l
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final C0810a invoke() {
            return new C0810a(a.this);
        }
    }

    public a(@l Drawable drawable) {
        Intrinsics.p(drawable, "drawable");
        this.f77203h = drawable;
        this.f77204i = t8.l(0, null, 2, null);
        this.f77205j = t8.l(n.c(com.google.accompanist.drawablepainter.b.c(drawable)), null, 2, null);
        this.f77206k = LazyKt.c(new b());
        if (drawable.getIntrinsicWidth() < 0 || drawable.getIntrinsicHeight() < 0) {
            return;
        }
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
    }

    private final Drawable.Callback p() {
        return (Drawable.Callback) this.f77206k.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int r() {
        return ((Number) this.f77204i.getValue()).intValue();
    }

    private final long t() {
        return ((n) this.f77205j.getValue()).y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u(int i10) {
        this.f77204i.setValue(Integer.valueOf(i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void v(long j10) {
        this.f77205j.setValue(n.c(j10));
    }

    @Override // androidx.compose.ui.graphics.painter.e
    protected boolean a(float f10) {
        this.f77203h.setAlpha(RangesKt.I(MathKt.L0(f10 * 255), 0, 255));
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.e
    protected boolean b(@m i2 i2Var) {
        this.f77203h.setColorFilter(i2Var != null ? i2Var.a() : null);
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.e
    protected boolean c(@l x layoutDirection) {
        Intrinsics.p(layoutDirection, "layoutDirection");
        Drawable drawable = this.f77203h;
        int i10 = C0809a.f77207a[layoutDirection.ordinal()];
        int i11 = 1;
        if (i10 == 1) {
            i11 = 0;
        } else if (i10 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        return drawable.setLayoutDirection(i11);
    }

    @Override // androidx.compose.ui.graphics.painter.e
    public long i() {
        return t();
    }

    @Override // androidx.compose.runtime.f7
    public void j() {
        this.f77203h.setCallback(p());
        this.f77203h.setVisible(true, true);
        Object obj = this.f77203h;
        if (obj instanceof Animatable) {
            ((Animatable) obj).start();
        }
    }

    @Override // androidx.compose.ui.graphics.painter.e
    protected void l(@l f fVar) {
        Intrinsics.p(fVar, "<this>");
        z1 z1VarG = fVar.j5().g();
        r();
        this.f77203h.setBounds(0, 0, MathKt.L0(n.t(fVar.e())), MathKt.L0(n.m(fVar.e())));
        try {
            z1VarG.I();
            this.f77203h.draw(h0.e(z1VarG));
        } finally {
            z1VarG.x();
        }
    }

    @Override // androidx.compose.runtime.f7
    public void q() {
        w();
    }

    @l
    public final Drawable s() {
        return this.f77203h;
    }

    @Override // androidx.compose.runtime.f7
    public void w() {
        Object obj = this.f77203h;
        if (obj instanceof Animatable) {
            ((Animatable) obj).stop();
        }
        this.f77203h.setVisible(false, false);
        this.f77203h.setCallback(null);
    }
}