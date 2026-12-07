package androidx.compose.foundation.gestures;

import androidx.compose.runtime.a9;
import kotlin.Deprecated;
import kotlin.Metadata;

/* JADX INFO: compiled from: BringIntoViewSpec.kt */
/* JADX INFO: loaded from: classes.dex */
@a9
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u0000 \t2\u00020\u0001:\u0001\tJ'\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007R \u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\b8WX\u0097\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, d2 = {"Landroidx/compose/foundation/gestures/k0;", "", "", "offset", "size", "containerSize", "b", "(FFF)F", "Landroidx/compose/animation/core/n;", "a", "()Landroidx/compose/animation/core/n;", "c", "()V", "scrollAnimationSpec", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface k0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final a f8805a = a.f8806a;

    /* JADX INFO: compiled from: BringIntoViewSpec.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\b\u0010\tR \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0013\u001a\u00020\u00108\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\r\u0010\u0011\u001a\u0004\b\u000b\u0010\u0012¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/gestures/k0$a;", "", "<init>", "()V", "", "offset", "size", "containerSize", "a", "(FFF)F", "Landroidx/compose/animation/core/n;", "b", "Landroidx/compose/animation/core/n;", "c", "()Landroidx/compose/animation/core/n;", "DefaultScrollAnimationSpec", "Landroidx/compose/foundation/gestures/k0;", "Landroidx/compose/foundation/gestures/k0;", "()Landroidx/compose/foundation/gestures/k0;", "DefaultBringIntoViewSpec", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ a f8806a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private static final androidx.compose.animation.core.n<Float> f8807b = androidx.compose.animation.core.o.r(0.0f, 0.0f, null, 7, null);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private static final k0 f8808c = new C0063a();

        /* JADX INFO: renamed from: androidx.compose.foundation.gestures.k0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: BringIntoViewSpec.kt */
        @Metadata(d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"androidx/compose/foundation/gestures/k0$a$a", "Landroidx/compose/foundation/gestures/k0;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class C0063a implements k0 {
            C0063a() {
            }
        }

        private a() {
        }

        public final float a(float f10, float f11, float f12) {
            float f13 = f11 + f10;
            if (f10 >= 0.0f && f13 <= f12) {
                return 0.0f;
            }
            if (f10 < 0.0f && f13 > f12) {
                return 0.0f;
            }
            float f14 = f13 - f12;
            return Math.abs(f10) < Math.abs(f14) ? f10 : f14;
        }

        @qd.l
        public final k0 b() {
            return f8808c;
        }

        @qd.l
        public final androidx.compose.animation.core.n<Float> c() {
            return f8807b;
        }
    }

    @Deprecated(message = "Animation spec customization is no longer supported.")
    static /* synthetic */ void c() {
    }

    @Deprecated(message = "Animation spec customization is no longer supported.")
    @qd.l
    default androidx.compose.animation.core.n<Float> a() {
        return f8805a.c();
    }

    default float b(float f10, float f11, float f12) {
        return f8805a.a(f10, f11, f12);
    }
}