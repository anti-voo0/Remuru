package androidx.compose.ui.unit;

import androidx.annotation.c1;
import androidx.compose.runtime.a9;
import androidx.compose.runtime.z2;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FontScaling.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0017¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u0002*\u00020\u0003H\u0017¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\r\u001a\u00020\b8&X§\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/unit/p;", "", "Landroidx/compose/ui/unit/i;", "Landroidx/compose/ui/unit/a0;", "i0", "(F)J", "H", "(J)F", "", "s0", "()F", "getFontScale$annotations", "()V", "fontScale", "ui-unit"}, k = 1, mv = {2, 1, 0}, xi = 48)
@c1({c1.a.LIBRARY_GROUP})
@SourceDebugExtension({"SMAP\nFontScaling.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontScaling.kt\nandroidx/compose/ui/unit/FontScalingLinear\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,73:1\n1#2:74\n*E\n"})
public interface p {

    /* JADX INFO: compiled from: FontScaling.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @a9
        public static /* synthetic */ void a() {
        }

        @a9
        @Deprecated
        public static float b(@qd.l p pVar, long j10) {
            return p.super.H(j10);
        }

        @a9
        @Deprecated
        public static long c(@qd.l p pVar, float f10) {
            return p.super.i0(f10);
        }
    }

    @a9
    default float H(long j10) {
        if (!androidx.compose.foundation.internal.d.a(c0.f37207b, a0.m(j10))) {
            throw new IllegalStateException("Only Sp can convert to Px");
        }
        return s0() * a0.n(j10);
    }

    @a9
    default long i0(float f10) {
        return b0.v(4294967296L, f10 / s0());
    }

    float s0();
}