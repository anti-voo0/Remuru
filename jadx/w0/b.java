package w0;

import android.content.Context;
import androidx.annotation.b0;
import androidx.collection.i3;
import androidx.collection.r2;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.internal.k0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.j6;
import androidx.compose.runtime.q;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.font.a1;
import androidx.compose.ui.text.font.n1;
import androidx.compose.ui.text.font.o1;
import androidx.compose.ui.text.font.y;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.SourceDebugExtension;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: FontResources.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0003\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0007\u0010\b\"\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\n\" \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\f8\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\r¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/text/font/y;", "fontFamily", "Landroidx/compose/ui/text/font/o1;", "a", "(Landroidx/compose/ui/text/font/y;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/text/font/o1;", "Landroid/content/Context;", "context", "b", "(Landroid/content/Context;Landroidx/compose/ui/text/font/y;)Landroidx/compose/ui/text/font/o1;", "", "Ljava/lang/Object;", "cacheLock", "Landroidx/collection/r2;", "Landroidx/collection/r2;", "syncLoadedTypefaces", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFontResources.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontResources.android.kt\nandroidx/compose/ui/res/FontResources_androidKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n75#2:75\n683#3:76\n1#4:77\n*S KotlinDebug\n*F\n+ 1 FontResources.android.kt\nandroidx/compose/ui/res/FontResources_androidKt\n*L\n55#1:75\n68#1:76\n68#1:77\n*E\n"})
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private static final Object f119288a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    @b0("cacheLock")
    private static final r2<y, o1> f119289b = i3.u();

    @k0(endOffset = 1969, key = -190831095, startOffset = 1846)
    @l
    @Deprecated(level = DeprecationLevel.WARNING, message = "Prefer to preload fonts using FontFamily.Resolver.", replaceWith = @ReplaceWith(expression = "FontFamily.Resolver.preload(fontFamily, Font.AndroidResourceLoader(context))", imports = {}))
    @j6
    @q
    public static final o1 a(@l y yVar, @m h0 h0Var, int i10) {
        if (j0.G()) {
            j0.Q(-190831095, i10, -1, "androidx.compose.ui.res.fontResource (FontResources.android.kt:53)");
        }
        o1 o1VarB = b((Context) h0Var.f0(AndroidCompositionLocals_androidKt.c()), yVar);
        if (j0.G()) {
            j0.P();
        }
        return o1VarB;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Prefer to preload fonts using FontFamily.Resolver.", replaceWith = @ReplaceWith(expression = "FontFamily.Resolver.preload(fontFamily, Font.AndroidResourceLoader(context))", imports = {}))
    private static final o1 b(Context context, y yVar) {
        o1 o1Var;
        if (!(yVar instanceof n1) && !(yVar instanceof a1)) {
            return androidx.compose.ui.text.font.m.d(context, yVar, null, 4, null);
        }
        synchronized (f119288a) {
            try {
                r2<y, o1> r2Var = f119289b;
                o1 o1VarP = r2Var.p(yVar);
                if (o1VarP == null) {
                    o1VarP = androidx.compose.ui.text.font.m.d(context, yVar, null, 4, null);
                    r2Var.q0(yVar, o1VarP);
                }
                o1Var = o1VarP;
            } catch (Throwable th) {
                throw th;
            }
        }
        return o1Var;
    }
}