package androidx.compose.ui.text.style;

import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.j2;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.text.b4;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: TextForegroundStyle.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001b\u0010\t\u001a\u00020\u0007*\u00020\u00072\u0006\u0010\b\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\r\u001a\u00020\u0003*\u00020\u00032\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/text/style/t;", "start", "stop", "", "fraction", "b", "(Landroidx/compose/ui/text/style/t;Landroidx/compose/ui/text/style/t;F)Landroidx/compose/ui/text/style/t;", "Landroidx/compose/ui/graphics/h2;", "alpha", "c", "(JF)J", "Lkotlin/Function0;", "block", "d", "(FLkotlin/jvm/functions/Function0;)F", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName(name = "TextDrawStyleKt")
public final class q {
    @qd.l
    public static final t b(@qd.l t tVar, @qd.l t tVar2, float f10) {
        boolean z10 = tVar instanceof c;
        if (!z10 && !(tVar2 instanceof c)) {
            return t.f37072a.b(j2.q(tVar.l(), tVar2.l(), f10));
        }
        if (!z10 || !(tVar2 instanceof c)) {
            return (t) b4.e(tVar, tVar2, f10);
        }
        c cVar = (c) tVar;
        c cVar2 = (c) tVar2;
        return t.f37072a.a((x1) b4.e(cVar.u0(), cVar2.u0(), f10), androidx.compose.ui.util.f.r(cVar.getAlpha(), cVar2.getAlpha(), f10));
    }

    public static final long c(long j10, float f10) {
        return (Float.isNaN(f10) || f10 >= 1.0f) ? j10 : h2.w(j10, h2.A(j10) * f10, 0.0f, 0.0f, 0.0f, 14, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float d(float f10, Function0<Float> function0) {
        return Float.isNaN(f10) ? function0.invoke().floatValue() : f10;
    }
}