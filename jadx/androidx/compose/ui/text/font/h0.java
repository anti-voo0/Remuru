package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.Typeface;
import androidx.annotation.c1;
import androidx.compose.runtime.d9;
import androidx.compose.ui.text.font.y;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FontFamilyResolver.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b\u001a\u0017\u0010\t\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\t\u0010\u0004\u001aA\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012*\u00020\u00022\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Landroid/content/Context;", "context", "Landroidx/compose/ui/text/font/y$b;", "a", "(Landroid/content/Context;)Landroidx/compose/ui/text/font/y$b;", "Lkotlin/coroutines/CoroutineContext;", "coroutineContext", "b", "(Landroid/content/Context;Lkotlin/coroutines/CoroutineContext;)Landroidx/compose/ui/text/font/y$b;", "c", "Landroidx/compose/ui/text/font/y;", "fontFamily", "Landroidx/compose/ui/text/font/v0;", "fontWeight", "Landroidx/compose/ui/text/font/q0;", "fontStyle", "Landroidx/compose/ui/text/font/r0;", "fontSynthesis", "Landroidx/compose/runtime/d9;", "Landroid/graphics/Typeface;", "d", "(Landroidx/compose/ui/text/font/y$b;Landroidx/compose/ui/text/font/y;Landroidx/compose/ui/text/font/v0;II)Landroidx/compose/runtime/d9;", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class h0 {
    @qd.l
    public static final y.b a(@qd.l Context context) {
        return new f0(new f(context), i.a(context), null, null, null, 28, null);
    }

    @qd.l
    public static final y.b b(@qd.l Context context, @qd.l CoroutineContext coroutineContext) {
        return new f0(new f(context), i.a(context), g0.b(), new m0(g0.a(), coroutineContext), null, 16, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @qd.l
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    @androidx.compose.ui.text.z
    public static final y.b c(@qd.l Context context) {
        c1 c1Var = null;
        return new f0(new f(context), 0 == true ? 1 : 0, new u1(), new m0(new o(), null, 2, 0 == true ? 1 : 0), c1Var, 18, null);
    }

    @qd.l
    public static final d9<Typeface> d(@qd.l y.b bVar, @qd.m y yVar, @qd.l v0 v0Var, int i10, int i11) {
        d9 d9VarB = bVar.b(yVar, v0Var, i10, i11);
        Intrinsics.n(d9VarB, "null cannot be cast to non-null type androidx.compose.runtime.State<android.graphics.Typeface>");
        return d9VarB;
    }

    public static d9 e(y.b bVar, y yVar, v0 v0Var, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            yVar = null;
        }
        if ((i12 & 2) != 0) {
            v0.f36556b.getClass();
            v0Var = v0.f36570p;
        }
        if ((i12 & 4) != 0) {
            q0.f36507b.getClass();
            i10 = q0.f36508c;
        }
        if ((i12 & 8) != 0) {
            r0.f36516b.getClass();
            i11 = r0.f36520f;
        }
        return d(bVar, yVar, v0Var, i10, i11);
    }
}