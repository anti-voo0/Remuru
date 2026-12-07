package androidx.compose.ui.text;

import androidx.compose.ui.text.f;
import androidx.compose.ui.text.font.x;
import androidx.compose.ui.text.font.y;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: ParagraphIntrinsics.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a[\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a[\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aY\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0016\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00150\u00050\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0014\b\u0002\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u0004¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"", "text", "Landroidx/compose/ui/text/v4;", "style", "", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/z3;", "spanStyles", "Landroidx/compose/ui/text/w0;", "placeholders", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/text/font/x$b;", "resourceLoader", "Landroidx/compose/ui/text/r0;", "b", "(Ljava/lang/String;Landroidx/compose/ui/text/v4;Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/x$b;)Landroidx/compose/ui/text/r0;", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "c", "(Ljava/lang/String;Landroidx/compose/ui/text/v4;Ljava/util/List;Ljava/util/List;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;)Landroidx/compose/ui/text/r0;", "Landroidx/compose/ui/text/f$a;", "annotations", "a", "(Ljava/lang/String;Landroidx/compose/ui/text/v4;Ljava/util/List;Landroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;)Landroidx/compose/ui/text/r0;", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class s0 {
    @qd.l
    public static final r0 a(@qd.l String str, @qd.l v4 v4Var, @qd.l List<? extends f.e<? extends f.a>> list, @qd.l androidx.compose.ui.unit.e eVar, @qd.l y.b bVar, @qd.l List<f.e<w0>> list2) {
        return new androidx.compose.ui.text.platform.h(str, v4Var, list, list2, bVar, eVar);
    }

    @Deprecated(message = "Font.ResourceLoader is deprecated, instead use FontFamily.Resolver", replaceWith = @ReplaceWith(expression = "ParagraphIntrinsics(text, style, spanStyles, placeholders, density, fontFamilyResolver", imports = {}))
    @qd.l
    public static final r0 b(@qd.l String str, @qd.l v4 v4Var, @qd.l List<f.e<z3>> list, @qd.l List<f.e<w0>> list2, @qd.l androidx.compose.ui.unit.e eVar, @qd.l x.b bVar) {
        return new androidx.compose.ui.text.platform.h(str, v4Var, list, list2, androidx.compose.ui.text.font.s.a(bVar), eVar);
    }

    @Deprecated(message = "Use an overload that takes `annotations` instead", replaceWith = @ReplaceWith(expression = "ParagraphIntrinsics(text, style, spanStyles, density, fontFamilyResolver, placeholders)", imports = {}))
    @qd.l
    public static final r0 c(@qd.l String str, @qd.l v4 v4Var, @qd.l List<f.e<z3>> list, @qd.l List<f.e<w0>> list2, @qd.l androidx.compose.ui.unit.e eVar, @qd.l y.b bVar) {
        return new androidx.compose.ui.text.platform.h(str, v4Var, list, list2, bVar, eVar);
    }

    public static r0 d(String str, v4 v4Var, List list, androidx.compose.ui.unit.e eVar, y.b bVar, List list2, int i10, Object obj) {
        if ((i10 & 32) != 0) {
            list2 = EmptyList.f107855a;
        }
        return new androidx.compose.ui.text.platform.h(str, v4Var, list, list2, bVar, eVar);
    }

    public static r0 e(String str, v4 v4Var, List list, List list2, androidx.compose.ui.unit.e eVar, x.b bVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            list = EmptyList.f107855a;
        }
        List list3 = list;
        if ((i10 & 8) != 0) {
            list2 = EmptyList.f107855a;
        }
        return b(str, v4Var, list3, list2, eVar, bVar);
    }

    public static r0 f(String str, v4 v4Var, List list, List list2, androidx.compose.ui.unit.e eVar, y.b bVar, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            list = EmptyList.f107855a;
        }
        List list3 = list;
        if ((i10 & 8) != 0) {
            list2 = EmptyList.f107855a;
        }
        return new androidx.compose.ui.text.platform.h(str, v4Var, list3, list2, bVar, eVar);
    }
}