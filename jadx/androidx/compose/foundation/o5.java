package androidx.compose.foundation;

import android.view.View;
import android.widget.Magnifier;
import androidx.compose.foundation.n5;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: PlatformMagnifier.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JO\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0018\u001a\u00020\u00068\u0016X\u0096D¢\u0006\f\n\u0004\b\u0013\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, d2 = {"Landroidx/compose/foundation/o5;", "Landroidx/compose/foundation/m5;", "<init>", "()V", "Landroid/view/View;", "view", "", "useTextDefault", "Landroidx/compose/ui/unit/m;", "size", "Landroidx/compose/ui/unit/i;", "cornerRadius", "elevation", "clippingEnabled", "Landroidx/compose/ui/unit/e;", "density", "", "initialZoom", "Landroidx/compose/foundation/o5$a;", "c", "(Landroid/view/View;ZJFFZLandroidx/compose/ui/unit/e;F)Landroidx/compose/foundation/o5$a;", "Z", "b", "()Z", "canUpdateZoom", "a", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 1)
@androidx.annotation.x0(29)
@SourceDebugExtension({"SMAP\nPlatformMagnifier.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformMagnifier.android.kt\nandroidx/compose/foundation/PlatformMagnifierFactoryApi29Impl\n+ 2 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 3 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,190:1\n136#2:191\n57#3:192\n61#3:195\n60#4:193\n70#4:196\n23#5:194\n*S KotlinDebug\n*F\n+ 1 PlatformMagnifier.android.kt\nandroidx/compose/foundation/PlatformMagnifierFactoryApi29Impl\n*L\n154#1:191\n155#1:192\n155#1:195\n155#1:193\n155#1:196\n155#1:194\n*E\n"})
public final class o5 implements m5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final o5 f12291b = new o5();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f12292c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f12293d = 0;

    /* JADX INFO: compiled from: PlatformMagnifier.android.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Landroidx/compose/foundation/o5$a;", "Landroidx/compose/foundation/n5$a;", "Landroid/widget/Magnifier;", "magnifier", "<init>", "(Landroid/widget/Magnifier;)V", "Lo0/g;", "sourceCenter", "magnifierCenter", "", "zoom", "", "c", "(JJF)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @androidx.compose.runtime.internal.y0(parameters = 0)
    @androidx.annotation.x0(29)
    @SourceDebugExtension({"SMAP\nPlatformMagnifier.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatformMagnifier.android.kt\nandroidx/compose/foundation/PlatformMagnifierFactoryApi29Impl$PlatformMagnifierImpl\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 5 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,190:1\n273#2:191\n65#3:192\n69#3:195\n65#3:197\n69#3:200\n60#4:193\n70#4:196\n60#4:198\n70#4:201\n23#5:194\n23#5:199\n*S KotlinDebug\n*F\n+ 1 PlatformMagnifier.android.kt\nandroidx/compose/foundation/PlatformMagnifierFactoryApi29Impl$PlatformMagnifierImpl\n*L\n181#1:191\n182#1:192\n182#1:195\n185#1:197\n185#1:200\n182#1:193\n182#1:196\n185#1:198\n185#1:201\n182#1:194\n185#1:199\n*E\n"})
    public static final class a extends n5.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f12294c = 8;

        public a(@qd.l Magnifier magnifier) {
            super(magnifier);
        }

        @Override // androidx.compose.foundation.n5.a, androidx.compose.foundation.l5
        public void c(long j10, long j11, float f10) {
            if (!Float.isNaN(f10)) {
                a().setZoom(f10);
            }
            if ((9223372034707292159L & j11) != o0.d.f114479d) {
                a().show(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)), Float.intBitsToFloat((int) (j11 >> 32)), Float.intBitsToFloat((int) (j11 & 4294967295L)));
            } else {
                a().show(Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j10 & 4294967295L)));
            }
        }
    }

    private o5() {
    }

    @Override // androidx.compose.foundation.m5
    public boolean b() {
        return f12292c;
    }

    @Override // androidx.compose.foundation.m5
    @qd.l
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public a a(@qd.l View view, boolean z10, long j10, float f10, float f11, boolean z11, @qd.l androidx.compose.ui.unit.e eVar, float f12) {
        if (z10) {
            return new a(new Magnifier(view));
        }
        long jE5 = eVar.E5(j10);
        float fVa = eVar.va(f10);
        float fVa2 = eVar.va(f11);
        Magnifier.Builder builder = new Magnifier.Builder(view);
        if (jE5 != o0.d.f114479d) {
            builder.setSize(MathKt.L0(Float.intBitsToFloat((int) (jE5 >> 32))), MathKt.L0(Float.intBitsToFloat((int) (jE5 & 4294967295L))));
        }
        if (!Float.isNaN(fVa)) {
            builder.setCornerRadius(fVa);
        }
        if (!Float.isNaN(fVa2)) {
            builder.setElevation(fVa2);
        }
        if (!Float.isNaN(f12)) {
            builder.setInitialZoom(f12);
        }
        builder.setClippingEnabled(z11);
        return new a(builder.build());
    }
}