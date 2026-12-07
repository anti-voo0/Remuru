package androidx.compose.ui.text.platform;

import androidx.compose.ui.text.f;
import androidx.compose.ui.text.font.x;
import androidx.compose.ui.text.font.y;
import androidx.compose.ui.text.o0;
import androidx.compose.ui.text.r0;
import androidx.compose.ui.text.t0;
import androidx.compose.ui.text.v4;
import androidx.compose.ui.text.w0;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ActualParagraph.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aq\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001aq\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u001bH\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a/\u0010!\u001a\u00020\u00142\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b!\u0010\"¨\u0006#"}, d2 = {"", "text", "Landroidx/compose/ui/text/v4;", "style", "", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/f$a;", "annotations", "Landroidx/compose/ui/text/w0;", "placeholders", "", "maxLines", "", "ellipsis", "", "width", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/text/font/x$b;", "resourceLoader", "Landroidx/compose/ui/text/o0;", "a", "(Ljava/lang/String;Landroidx/compose/ui/text/v4;Ljava/util/List;Ljava/util/List;IZFLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/x$b;)Landroidx/compose/ui/text/o0;", "Landroidx/compose/ui/text/style/z;", "overflow", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "c", "(Ljava/lang/String;Landroidx/compose/ui/text/v4;Ljava/util/List;Ljava/util/List;IIJLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;)Landroidx/compose/ui/text/o0;", "Landroidx/compose/ui/text/r0;", "paragraphIntrinsics", "b", "(Landroidx/compose/ui/text/r0;IIJ)Landroidx/compose/ui/text/o0;", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
@JvmName(name = "AndroidParagraph_androidKt")
public final class j {
    @Deprecated(message = "Font.ResourceLoader is deprecated, instead pass FontFamily.Resolver", replaceWith = @ReplaceWith(expression = "ActualParagraph(text, style, spanStyles, placeholders, maxLines, ellipsis, width, density, fontFamilyResolver)", imports = {}))
    @qd.l
    public static final o0 a(@qd.l String str, @qd.l v4 v4Var, @qd.l List<? extends f.e<? extends f.a>> list, @qd.l List<f.e<w0>> list2, int i10, boolean z10, float f10, @qd.l androidx.compose.ui.unit.e eVar, @qd.l x.b bVar) {
        h hVar = new h(str, v4Var, list, list2, androidx.compose.ui.text.font.s.a(bVar), eVar);
        androidx.compose.ui.text.style.z.f37097b.getClass();
        return new androidx.compose.ui.text.c(hVar, i10, z10 ? androidx.compose.ui.text.style.z.f37099d : androidx.compose.ui.text.style.z.f37098c, androidx.compose.ui.unit.d.b(0, t0.o(f10), 0, 0, 13, null), null);
    }

    @qd.l
    public static final o0 b(@qd.l r0 r0Var, int i10, int i11, long j10) {
        Intrinsics.n(r0Var, "null cannot be cast to non-null type androidx.compose.ui.text.platform.AndroidParagraphIntrinsics");
        return new androidx.compose.ui.text.c((h) r0Var, i10, i11, j10, null);
    }

    @qd.l
    public static final o0 c(@qd.l String str, @qd.l v4 v4Var, @qd.l List<? extends f.e<? extends f.a>> list, @qd.l List<f.e<w0>> list2, int i10, int i11, long j10, @qd.l androidx.compose.ui.unit.e eVar, @qd.l y.b bVar) {
        return new androidx.compose.ui.text.c(new h(str, v4Var, list, list2, bVar, eVar), i10, i11, j10, null);
    }
}