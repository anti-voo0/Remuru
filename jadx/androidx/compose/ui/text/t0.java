package androidx.compose.ui.text;

import androidx.compose.ui.text.f;
import androidx.compose.ui.text.font.x;
import androidx.compose.ui.text.font.y;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: Paragraph.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000f\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\u001aw\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001aw\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001aw\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001au\u0010!\u001a\u00020\u00142\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u00172\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050\u00042\u0014\b\u0002\u0010\t\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00050\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010 \u001a\u00020\u001f¢\u0006\u0004\b!\u0010\"\u001a3\u0010%\u001a\u00020\u00142\u0006\u0010$\u001a\u00020#2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b%\u0010&\u001a3\u0010'\u001a\u00020\u00142\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b'\u0010(\u001a1\u0010)\u001a\u00020\u00142\u0006\u0010$\u001a\u00020#2\u0006\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010 \u001a\u00020\u001f¢\u0006\u0004\b)\u0010*\u001a\u0013\u0010+\u001a\u00020\n*\u00020\u000eH\u0000¢\u0006\u0004\b+\u0010,\"\u0014\u0010.\u001a\u00020\n8\u0000X\u0080T¢\u0006\u0006\n\u0004\b%\u0010-¨\u0006/"}, d2 = {"", "text", "Landroidx/compose/ui/text/v4;", "style", "", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/z3;", "spanStyles", "Landroidx/compose/ui/text/w0;", "placeholders", "", "maxLines", "", "ellipsis", "", "width", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/text/font/x$b;", "resourceLoader", "Landroidx/compose/ui/text/o0;", "c", "(Ljava/lang/String;Landroidx/compose/ui/text/v4;Ljava/util/List;Ljava/util/List;IZFLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/x$b;)Landroidx/compose/ui/text/o0;", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "b", "(Ljava/lang/String;Landroidx/compose/ui/text/v4;FLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;Ljava/util/List;IZ)Landroidx/compose/ui/text/o0;", "Landroidx/compose/ui/unit/c;", "constraints", "g", "(Ljava/lang/String;Landroidx/compose/ui/text/v4;JLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;Ljava/util/List;IZ)Landroidx/compose/ui/text/o0;", "Landroidx/compose/ui/text/style/z;", "overflow", "i", "(Ljava/lang/String;Landroidx/compose/ui/text/v4;JLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;Ljava/util/List;II)Landroidx/compose/ui/text/o0;", "Landroidx/compose/ui/text/r0;", "paragraphIntrinsics", "a", "(Landroidx/compose/ui/text/r0;IZF)Landroidx/compose/ui/text/o0;", "k", "(Landroidx/compose/ui/text/r0;JIZ)Landroidx/compose/ui/text/o0;", "m", "(Landroidx/compose/ui/text/r0;JII)Landroidx/compose/ui/text/o0;", "o", "(F)I", "I", "DefaultMaxLines", "ui-text"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f37105a = Integer.MAX_VALUE;

    @Deprecated(message = "Paragraph that takes maximum allowed width is deprecated, pass constraints instead.", replaceWith = @ReplaceWith(expression = "Paragraph(paragraphIntrinsics, Constraints(maxWidth = ceil(width).toInt()), maxLines, ellipsis)", imports = {"kotlin.math.ceil", "androidx.compose.ui.unit.Constraints"}))
    @qd.l
    public static final o0 a(@qd.l r0 r0Var, int i10, boolean z10, float f10) {
        int i11;
        if (z10) {
            androidx.compose.ui.text.style.z.f37097b.getClass();
            i11 = androidx.compose.ui.text.style.z.f37099d;
        } else {
            androidx.compose.ui.text.style.z.f37097b.getClass();
            i11 = androidx.compose.ui.text.style.z.f37098c;
        }
        return androidx.compose.ui.text.platform.j.b(r0Var, i10, i11, androidx.compose.ui.unit.d.b(0, o(f10), 0, 0, 13, null));
    }

    @Deprecated(message = "Paragraph that takes maximum allowed width is deprecated, pass constraints instead.", replaceWith = @ReplaceWith(expression = "Paragraph(text, style, Constraints(maxWidth = ceil(width).toInt()), density, fontFamilyResolver, spanStyles, placeholders, maxLines, ellipsis)", imports = {"kotlin.math.ceil", "androidx.compose.ui.unit.Constraints"}))
    @qd.l
    public static final o0 b(@qd.l String str, @qd.l v4 v4Var, float f10, @qd.l androidx.compose.ui.unit.e eVar, @qd.l y.b bVar, @qd.l List<f.e<z3>> list, @qd.l List<f.e<w0>> list2, int i10, boolean z10) {
        androidx.compose.ui.text.style.z.f37097b.getClass();
        return androidx.compose.ui.text.platform.j.c(str, v4Var, list, list2, i10, z10 ? androidx.compose.ui.text.style.z.f37099d : androidx.compose.ui.text.style.z.f37098c, androidx.compose.ui.unit.d.b(0, o(f10), 0, 0, 13, null), eVar, bVar);
    }

    @Deprecated(message = "Font.ResourceLoader is deprecated, instead pass FontFamily.Resolver", replaceWith = @ReplaceWith(expression = "Paragraph(text, style, spanStyles, placeholders, maxLines, ellipsis, width, density, fontFamilyResolver)", imports = {}))
    @qd.l
    public static final o0 c(@qd.l String str, @qd.l v4 v4Var, @qd.l List<f.e<z3>> list, @qd.l List<f.e<w0>> list2, int i10, boolean z10, float f10, @qd.l androidx.compose.ui.unit.e eVar, @qd.l x.b bVar) {
        return androidx.compose.ui.text.platform.j.a(str, v4Var, list, list2, i10, z10, f10, eVar, bVar);
    }

    public static /* synthetic */ o0 d(r0 r0Var, int i10, boolean z10, float f10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            i10 = Integer.MAX_VALUE;
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        return a(r0Var, i10, z10, f10);
    }

    public static o0 e(String str, v4 v4Var, float f10, androidx.compose.ui.unit.e eVar, y.b bVar, List list, List list2, int i10, boolean z10, int i11, Object obj) {
        return b(str, v4Var, f10, eVar, bVar, (i11 & 32) != 0 ? EmptyList.f107855a : list, (i11 & 64) != 0 ? EmptyList.f107855a : list2, (i11 & 128) != 0 ? Integer.MAX_VALUE : i10, (i11 & 256) != 0 ? false : z10);
    }

    public static o0 f(String str, v4 v4Var, List list, List list2, int i10, boolean z10, float f10, androidx.compose.ui.unit.e eVar, x.b bVar, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            list = EmptyList.f107855a;
        }
        List list3 = list;
        if ((i11 & 8) != 0) {
            list2 = EmptyList.f107855a;
        }
        List list4 = list2;
        if ((i11 & 16) != 0) {
            i10 = Integer.MAX_VALUE;
        }
        int i12 = i10;
        if ((i11 & 32) != 0) {
            z10 = false;
        }
        return androidx.compose.ui.text.platform.j.a(str, v4Var, list3, list4, i12, z10, f10, eVar, bVar);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Paragraph that takes `ellipsis: Boolean` is deprecated, pass TextOverflow instead.")
    public static final o0 g(String str, v4 v4Var, long j10, androidx.compose.ui.unit.e eVar, y.b bVar, List list, List list2, int i10, boolean z10) {
        androidx.compose.ui.text.style.z.f37097b.getClass();
        return androidx.compose.ui.text.platform.j.c(str, v4Var, list, list2, i10, z10 ? androidx.compose.ui.text.style.z.f37099d : androidx.compose.ui.text.style.z.f37098c, j10, eVar, bVar);
    }

    public static o0 h(String str, v4 v4Var, long j10, androidx.compose.ui.unit.e eVar, y.b bVar, List list, List list2, int i10, boolean z10, int i11, Object obj) {
        return g(str, v4Var, j10, eVar, bVar, (i11 & 32) != 0 ? EmptyList.f107855a : list, (i11 & 64) != 0 ? EmptyList.f107855a : list2, (i11 & 128) != 0 ? Integer.MAX_VALUE : i10, (i11 & 256) != 0 ? false : z10);
    }

    @qd.l
    public static final o0 i(@qd.l String str, @qd.l v4 v4Var, long j10, @qd.l androidx.compose.ui.unit.e eVar, @qd.l y.b bVar, @qd.l List<f.e<z3>> list, @qd.l List<f.e<w0>> list2, int i10, int i11) {
        return androidx.compose.ui.text.platform.j.c(str, v4Var, list, list2, i10, i11, j10, eVar, bVar);
    }

    public static o0 j(String str, v4 v4Var, long j10, androidx.compose.ui.unit.e eVar, y.b bVar, List list, List list2, int i10, int i11, int i12, Object obj) {
        int i13;
        List list3 = (i12 & 32) != 0 ? EmptyList.f107855a : list;
        List list4 = (i12 & 64) != 0 ? EmptyList.f107855a : list2;
        int i14 = (i12 & 128) != 0 ? Integer.MAX_VALUE : i10;
        if ((i12 & 256) != 0) {
            androidx.compose.ui.text.style.z.f37097b.getClass();
            i13 = androidx.compose.ui.text.style.z.f37098c;
        } else {
            i13 = i11;
        }
        return androidx.compose.ui.text.platform.j.c(str, v4Var, list3, list4, i14, i13, j10, eVar, bVar);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Paragraph that takes ellipsis: Boolean is deprecated, pass TextOverflow instead.", replaceWith = @ReplaceWith(expression = "Paragraph(paragraphIntrinsics, constraints, maxLines, if (ellipsis) TextOverflow.Ellipsis else TextOverflow.Clip", imports = {}))
    public static final o0 k(r0 r0Var, long j10, int i10, boolean z10) {
        int i11;
        if (z10) {
            androidx.compose.ui.text.style.z.f37097b.getClass();
            i11 = androidx.compose.ui.text.style.z.f37099d;
        } else {
            androidx.compose.ui.text.style.z.f37097b.getClass();
            i11 = androidx.compose.ui.text.style.z.f37098c;
        }
        return androidx.compose.ui.text.platform.j.b(r0Var, i10, i11, j10);
    }

    public static /* synthetic */ o0 l(r0 r0Var, long j10, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            i10 = Integer.MAX_VALUE;
        }
        if ((i11 & 8) != 0) {
            z10 = false;
        }
        return k(r0Var, j10, i10, z10);
    }

    @qd.l
    public static final o0 m(@qd.l r0 r0Var, long j10, int i10, int i11) {
        return androidx.compose.ui.text.platform.j.b(r0Var, i10, i11, j10);
    }

    public static o0 n(r0 r0Var, long j10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i10 = Integer.MAX_VALUE;
        }
        if ((i12 & 8) != 0) {
            androidx.compose.ui.text.style.z.f37097b.getClass();
            i11 = androidx.compose.ui.text.style.z.f37098c;
        }
        return androidx.compose.ui.text.platform.j.b(r0Var, i10, i11, j10);
    }

    public static final int o(float f10) {
        return (int) Math.ceil(f10);
    }
}