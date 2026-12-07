package androidx.compose.ui.unit;

import androidx.compose.runtime.a9;
import androidx.compose.runtime.z2;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: FontScaling.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@z2
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00020\u0003*\u00020\u0002H\u0017¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u0002*\u00020\u0003H\u0017¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\r\u001a\u00020\b8&X§\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0003"}, d2 = {"Landroidx/compose/ui/unit/o;", "", "Landroidx/compose/ui/unit/i;", "Landroidx/compose/ui/unit/a0;", "i0", "(F)J", "H", "(J)F", "", "s0", "()F", "getFontScale$annotations", "()V", "fontScale", "ui-unit"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFontScaling.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontScaling.android.kt\nandroidx/compose/ui/unit/FontScaling\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/unit/InlineClassHelperKt\n*L\n1#1,64:1\n53#2,4:65\n*S KotlinDebug\n*F\n+ 1 FontScaling.android.kt\nandroidx/compose/ui/unit/FontScaling\n*L\n55#1:65,4\n*E\n"})
public interface o {

    /* JADX INFO: compiled from: FontScaling.android.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        @a9
        public static /* synthetic */ void a() {
        }

        @a9
        @Deprecated
        public static float b(@qd.l o oVar, long j10) {
            return o.super.H(j10);
        }

        @a9
        @Deprecated
        public static long c(@qd.l o oVar, float f10) {
            return o.super.i0(f10);
        }
    }

    @a9
    default float H(long j10) {
        float fN;
        float fS0;
        if (!androidx.compose.foundation.internal.d.a(c0.f37207b, a0.m(j10))) {
            q.d("Only Sp can convert to Px");
        }
        g1.b bVar = g1.b.f96785a;
        if (bVar.h(s0())) {
            g1.a aVarB = bVar.b(s0());
            fN = a0.n(j10);
            if (aVarB != null) {
                return aVarB.b(fN);
            }
            fS0 = s0();
        } else {
            fN = a0.n(j10);
            fS0 = s0();
        }
        return fS0 * fN;
    }

    @a9
    default long i0(float f10) {
        g1.b bVar = g1.b.f96785a;
        if (!bVar.h(s0())) {
            return b0.v(4294967296L, f10 / s0());
        }
        g1.a aVarB = bVar.b(s0());
        return b0.v(4294967296L, aVarB != null ? aVarB.a(f10) : f10 / s0());
    }

    float s0();
}