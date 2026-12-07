package androidx.compose.foundation;

import android.view.View;
import android.widget.Magnifier;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: PlatformMagnifier.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\u00020\u00068\u0016X\u0096D¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Landroidx/compose/foundation/n5;", "Landroidx/compose/foundation/m5;", "<init>", "()V", "Landroid/view/View;", "view", "", "useTextDefault", "Landroidx/compose/ui/unit/m;", "size", "Landroidx/compose/ui/unit/i;", "cornerRadius", "elevation", "clippingEnabled", "Landroidx/compose/ui/unit/e;", "density", "", "initialZoom", "Landroidx/compose/foundation/n5$a;", "c", "(Landroid/view/View;ZJFFZLandroidx/compose/ui/unit/e;F)Landroidx/compose/foundation/n5$a;", "Z", "b", "()Z", "canUpdateZoom", "a", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.annotation.x0(28)
@androidx.compose.runtime.internal.y0(parameters = 1)
public final class n5 implements m5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final n5 f12266b = new n5();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f12267c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f12268d = 0;

    /* JADX INFO: compiled from: PlatformMagnifier.android.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Landroidx/compose/foundation/n5$a;", "Landroidx/compose/foundation/l5;", "Landroid/widget/Magnifier;", "magnifier", "<init>", "(Landroid/widget/Magnifier;)V", "", "d", "()V", "Lo0/g;", "sourceCenter", "magnifierCenter", "", "zoom", "c", "(JJF)V", "dismiss", "a", "Landroid/widget/Magnifier;", "()Landroid/widget/Magnifier;", "Landroidx/compose/ui/unit/v;", "b", "()J", "size", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    @androidx.annotation.x0(28)
    @SourceDebugExtension({"SMAP\nPlatformMagnifier.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformMagnifier.android.kt\nandroidx/compose/foundation/PlatformMagnifierFactoryApi28Impl$PlatformMagnifierImpl\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,190:1\n30#2:191\n80#3:192\n60#3:194\n70#3:197\n65#4:193\n69#4:196\n23#5:195\n*S KotlinDebug\n*F\n+ 1 PlatformMagnifier.android.kt\nandroidx/compose/foundation/PlatformMagnifierFactoryApi28Impl$PlatformMagnifierImpl\n*L\n107#1:191\n107#1:192\n114#1:194\n114#1:197\n114#1:193\n114#1:196\n114#1:195\n*E\n"})
    public static class a implements l5 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final int f12269b = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final Magnifier f12270a;

        public a(@qd.l Magnifier magnifier) {
            this.f12270a = magnifier;
        }

        @qd.l
        public final Magnifier a() {
            return this.f12270a;
        }

        @Override // androidx.compose.foundation.l5
        public long b() {
            return (((long) this.f12270a.getHeight()) & 4294967295L) | (((long) this.f12270a.getWidth()) << 32);
        }

        @Override // androidx.compose.foundation.l5
        public void c(long j10, long j11, float f10) {
            this.f12270a.show(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)));
        }

        @Override // androidx.compose.foundation.l5
        public void d() {
            this.f12270a.update();
        }

        @Override // androidx.compose.foundation.l5
        public void dismiss() {
            this.f12270a.dismiss();
        }
    }

    private n5() {
    }

    @Override // androidx.compose.foundation.m5
    public boolean b() {
        return f12267c;
    }

    @Override // androidx.compose.foundation.m5
    @qd.l
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public a a(@qd.l View view, boolean z10, long j10, float f10, float f11, boolean z11, @qd.l androidx.compose.ui.unit.e eVar, float f12) {
        return new a(new Magnifier(view));
    }
}