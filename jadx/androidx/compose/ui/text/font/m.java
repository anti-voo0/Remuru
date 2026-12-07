package androidx.compose.ui.text.font;

import android.content.Context;
import android.graphics.Typeface;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ReplaceWith;

/* JADX INFO: compiled from: AndroidTypeface.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a=\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0015\u0010\u0010\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Landroid/content/Context;", "context", "Landroidx/compose/ui/text/font/y;", "fontFamily", "", "Lkotlin/Pair;", "Landroidx/compose/ui/text/font/v0;", "Landroidx/compose/ui/text/font/q0;", "styles", "Landroidx/compose/ui/text/font/o1;", "b", "(Landroid/content/Context;Landroidx/compose/ui/text/font/y;Ljava/util/List;)Landroidx/compose/ui/text/font/o1;", "Landroid/graphics/Typeface;", "typeface", "c", "(Landroid/graphics/Typeface;)Landroidx/compose/ui/text/font/o1;", "a", "(Landroid/graphics/Typeface;)Landroidx/compose/ui/text/font/y;", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class m {
    @qd.l
    public static final y a(@qd.l Typeface typeface) {
        return new a1(new androidx.compose.ui.text.platform.s(typeface));
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "This API is deprecated with the introduction of async fonts which cannot resolve in this context. To preload fonts, use FontFamily.Resolver.", replaceWith = @ReplaceWith(expression = "FontFamily.Resolver.preload(fontFamily, Font.AndroidResourceLoader(context))", imports = {}))
    @qd.l
    public static final o1 b(@qd.l Context context, @qd.l y yVar, @qd.m List<Pair<v0, q0>> list) {
        if (yVar instanceof k0) {
            return new androidx.compose.ui.text.platform.c((k0) yVar, context, list, null, 8, null);
        }
        if (yVar instanceof z0) {
            return new androidx.compose.ui.text.platform.d((z0) yVar);
        }
        if (yVar instanceof p) {
            return new androidx.compose.ui.text.platform.b();
        }
        if (yVar instanceof a1) {
            return ((a1) yVar).n();
        }
        throw new NoWhenBranchMatchedException();
    }

    @qd.l
    public static final o1 c(@qd.l Typeface typeface) {
        return new androidx.compose.ui.text.platform.s(typeface);
    }

    public static /* synthetic */ o1 d(Context context, y yVar, List list, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            list = null;
        }
        return b(context, yVar, list);
    }
}