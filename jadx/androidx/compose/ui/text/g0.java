package androidx.compose.ui.text;

import androidx.compose.ui.graphics.h5;
import androidx.compose.ui.text.f;
import androidx.compose.ui.text.font.x;
import androidx.compose.ui.text.font.y;
import androidx.compose.ui.text.t4;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: MultiParagraph.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B-\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bB[\b\u0017\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\n\u0010\u0018B[\b\u0017\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u001bB+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\n\u0010 B-\b\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010!B[\b\u0017\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\"B[\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0014\b\u0002\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0010\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001e¢\u0006\u0004\b\n\u0010#J\u0017\u0010&\u001a\u00020%2\u0006\u0010$\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010(\u001a\u00020%2\u0006\u0010$\u001a\u00020\u0004H\u0002¢\u0006\u0004\b(\u0010'J\u0017\u0010*\u001a\u00020%2\u0006\u0010)\u001a\u00020\u0004H\u0002¢\u0006\u0004\b*\u0010'J9\u00103\u001a\u00020%2\u0006\u0010,\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020-2\n\b\u0002\u00100\u001a\u0004\u0018\u00010/2\n\b\u0002\u00102\u001a\u0004\u0018\u000101H\u0007¢\u0006\u0004\b3\u00104JM\u00109\u001a\u00020%2\u0006\u0010,\u001a\u00020+2\b\b\u0002\u0010.\u001a\u00020-2\n\b\u0002\u00100\u001a\u0004\u0018\u00010/2\n\b\u0002\u00102\u001a\u0004\u0018\u0001012\n\b\u0002\u00106\u001a\u0004\u0018\u0001052\b\b\u0002\u00108\u001a\u000207¢\u0006\u0004\b9\u0010:JU\u0010>\u001a\u00020%2\u0006\u0010,\u001a\u00020+2\u0006\u0010<\u001a\u00020;2\b\b\u0002\u0010=\u001a\u00020\b2\n\b\u0002\u00100\u001a\u0004\u0018\u00010/2\n\b\u0002\u00102\u001a\u0004\u0018\u0001012\n\b\u0002\u00106\u001a\u0004\u0018\u0001052\b\b\u0002\u00108\u001a\u000207¢\u0006\u0004\b>\u0010?J\u001d\u0010C\u001a\u00020B2\u0006\u0010@\u001a\u00020\u00042\u0006\u0010A\u001a\u00020\u0004¢\u0006\u0004\bC\u0010DJ\u0015\u0010F\u001a\u00020\u00042\u0006\u0010E\u001a\u00020\b¢\u0006\u0004\bF\u0010GJ\u0015\u0010J\u001a\u00020\u00042\u0006\u0010I\u001a\u00020H¢\u0006\u0004\bJ\u0010KJ%\u0010S\u001a\u00020R2\u0006\u0010M\u001a\u00020L2\u0006\u0010O\u001a\u00020N2\u0006\u0010Q\u001a\u00020P¢\u0006\u0004\bS\u0010TJ\u0015\u0010U\u001a\u00020L2\u0006\u0010$\u001a\u00020\u0004¢\u0006\u0004\bU\u0010VJ'\u0010[\u001a\u00020X2\u0006\u0010W\u001a\u00020R2\u0006\u0010Y\u001a\u00020X2\b\b\u0001\u0010Z\u001a\u00020\u0004¢\u0006\u0004\b[\u0010\\J\u001d\u0010^\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u00042\u0006\u0010]\u001a\u00020\u0006¢\u0006\u0004\b^\u0010_J\u0015\u0010a\u001a\u00020`2\u0006\u0010$\u001a\u00020\u0004¢\u0006\u0004\ba\u0010bJ\u0015\u0010c\u001a\u00020`2\u0006\u0010$\u001a\u00020\u0004¢\u0006\u0004\bc\u0010bJ\u0015\u0010d\u001a\u00020R2\u0006\u0010$\u001a\u00020\u0004¢\u0006\u0004\bd\u0010eJ\u0015\u0010f\u001a\u00020L2\u0006\u0010$\u001a\u00020\u0004¢\u0006\u0004\bf\u0010VJ\u0015\u0010g\u001a\u00020\u00042\u0006\u0010$\u001a\u00020\u0004¢\u0006\u0004\bg\u0010hJ\u0015\u0010i\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u0004¢\u0006\u0004\bi\u0010jJ\u0015\u0010k\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u0004¢\u0006\u0004\bk\u0010jJ\u0015\u0010l\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u0004¢\u0006\u0004\bl\u0010jJ\u0015\u0010m\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u0004¢\u0006\u0004\bm\u0010jJ\u0015\u0010n\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u0004¢\u0006\u0004\bn\u0010jJ\u0015\u0010o\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u0004¢\u0006\u0004\bo\u0010jJ\u0015\u0010p\u001a\u00020\b2\u0006\u0010)\u001a\u00020\u0004¢\u0006\u0004\bp\u0010jJ\u0015\u0010q\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u0004¢\u0006\u0004\bq\u0010hJ\u001f\u0010s\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u00042\b\b\u0002\u0010r\u001a\u00020\u0006¢\u0006\u0004\bs\u0010tJ\u0015\u0010u\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u0004¢\u0006\u0004\bu\u0010vR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010zR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~R\u001a\u0010\u0082\u0001\u001a\u00020\u00068\u0006¢\u0006\u000e\n\u0004\b[\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001a\u0010\t\u001a\u00020\b8\u0006¢\u0006\u000f\n\u0005\b\u0083\u0001\u0010a\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001b\u0010\u0088\u0001\u001a\u00020\b8\u0006¢\u0006\u000f\n\u0005\b\u0086\u0001\u0010a\u001a\u0006\b\u0087\u0001\u0010\u0085\u0001R\u0019\u0010\u008a\u0001\u001a\u00020\u00048\u0006¢\u0006\r\n\u0004\bc\u0010|\u001a\u0005\b\u0089\u0001\u0010~R#\u0010\u008e\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010L0\u00108\u0006¢\u0006\u000f\n\u0005\bU\u0010\u008b\u0001\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R%\u0010\u0091\u0001\u001a\t\u0012\u0005\u0012\u00030\u008f\u00010\u00108\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bf\u0010\u008b\u0001\u001a\u0006\b\u0090\u0001\u0010\u008d\u0001R\u0016\u0010\r\u001a\u00020\f8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0086\u0001\u0010\u0092\u0001R\u0014\u0010\u0094\u0001\u001a\u00020\b8F¢\u0006\b\u001a\u0006\b\u0093\u0001\u0010\u0085\u0001R\u0014\u0010\u0096\u0001\u001a\u00020\b8F¢\u0006\b\u001a\u0006\b\u0095\u0001\u0010\u0085\u0001R\u0014\u0010\u0098\u0001\u001a\u00020\b8F¢\u0006\b\u001a\u0006\b\u0097\u0001\u0010\u0085\u0001R\u0014\u0010\u009a\u0001\u001a\u00020\b8F¢\u0006\b\u001a\u0006\b\u0099\u0001\u0010\u0085\u0001¨\u0006\u009b\u0001"}, d2 = {"Landroidx/compose/ui/text/g0;", "", "Landroidx/compose/ui/text/j0;", "intrinsics", "", "maxLines", "", "ellipsis", "", "width", "<init>", "(Landroidx/compose/ui/text/j0;IZF)V", "Landroidx/compose/ui/text/f;", "annotatedString", "Landroidx/compose/ui/text/v4;", "style", "", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/w0;", "placeholders", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/ui/text/font/x$b;", "resourceLoader", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Ljava/util/List;IZFLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/x$b;)V", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;FLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;IZ)V", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/text/style/z;", "overflow", "(Landroidx/compose/ui/text/j0;JIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "(Landroidx/compose/ui/text/j0;JIZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;JLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;IZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;JLandroidx/compose/ui/unit/e;Landroidx/compose/ui/text/font/y$b;Ljava/util/List;IILkotlin/jvm/internal/DefaultConstructorMarker;)V", "offset", "", "U", "(I)V", "V", "lineIndex", "W", "Landroidx/compose/ui/graphics/z1;", "canvas", "Landroidx/compose/ui/graphics/h2;", "color", "Landroidx/compose/ui/graphics/h5;", "shadow", "Landroidx/compose/ui/text/style/n;", "decoration", "Q", "(Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;)V", "Landroidx/compose/ui/graphics/drawscope/i;", "drawStyle", "Landroidx/compose/ui/graphics/n1;", "blendMode", "O", "(Landroidx/compose/ui/graphics/z1;JLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V", "Landroidx/compose/ui/graphics/x1;", "brush", "alpha", "S", "(Landroidx/compose/ui/graphics/z1;Landroidx/compose/ui/graphics/x1;FLandroidx/compose/ui/graphics/h5;Landroidx/compose/ui/text/style/n;Landroidx/compose/ui/graphics/drawscope/i;I)V", "start", "end", "Landroidx/compose/ui/graphics/d4;", "H", "(II)Landroidx/compose/ui/graphics/d4;", "vertical", "u", "(F)I", "Lo0/g;", "position", "E", "(J)I", "Lo0/j;", "rect", "Landroidx/compose/ui/text/f4;", "granularity", "Landroidx/compose/ui/text/j4;", "inclusionStrategy", "Landroidx/compose/ui/text/t4;", "K", "(Lo0/j;ILandroidx/compose/ui/text/j4;)J", "g", "(I)Lo0/j;", "range", "", "array", "arrayStart", "c", "(J[FI)[F", "usePrimaryDirection", "l", "(IZ)F", "Landroidx/compose/ui/text/style/k;", "F", "(I)Landroidx/compose/ui/text/style/k;", "f", "M", "(I)J", "h", "t", "(I)I", "w", "(I)F", "x", "z", "o", "p", "v", "A", "y", "visibleEnd", "r", "(IZ)I", "N", "(I)Z", "a", "Landroidx/compose/ui/text/j0;", "m", "()Landroidx/compose/ui/text/j0;", "b", "I", "C", "()I", "Z", "i", "()Z", "didExceedMaxLines", "d", "L", "()F", "e", "k", "height", "q", "lineCount", "Ljava/util/List;", "J", "()Ljava/util/List;", "placeholderRects", "Landroidx/compose/ui/text/p0;", "G", "paragraphInfoList", "()Landroidx/compose/ui/text/f;", "D", "minIntrinsicWidth", "B", "maxIntrinsicWidth", "j", "firstBaseline", "n", "lastBaseline", "ui-text"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nMultiParagraph.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiParagraph.kt\nandroidx/compose/ui/text/MultiParagraph\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/text/internal/InlineClassHelperKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,1227:1\n118#2,4:1228\n118#2,4:1261\n118#2,4:1268\n118#2,4:1272\n118#2,4:1276\n530#3,2:1232\n35#3,3:1234\n532#3:1237\n151#3,2:1239\n35#3,5:1241\n153#3:1246\n533#3,2:1247\n39#3:1249\n535#3:1250\n35#3,5:1251\n35#3,5:1256\n1#4:1238\n69#5:1265\n70#6:1266\n23#7:1267\n*S KotlinDebug\n*F\n+ 1 MultiParagraph.kt\nandroidx/compose/ui/text/MultiParagraph\n*L\n389#1:1228,4\n522#1:1261,4\n988#1:1268,4\n994#1:1272,4\n1000#1:1276,4\n455#1:1232,2\n455#1:1234,3\n455#1:1237\n456#1:1239,2\n456#1:1241,5\n456#1:1246\n455#1:1247,2\n455#1:1249\n455#1:1250\n483#1:1251,5\n500#1:1256,5\n564#1:1265\n564#1:1266\n564#1:1267\n*E\n"})
public final class g0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f36604i = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final j0 f36605a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f36606b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f36607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final float f36608d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final float f36609e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f36610f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private final List<o0.j> f36611g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final List<p0> f36612h;

    public /* synthetic */ g0(f fVar, v4 v4Var, long j10, androidx.compose.ui.unit.e eVar, y.b bVar, List list, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, v4Var, j10, eVar, bVar, (List<f.e<w0>>) list, i10, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit I(androidx.compose.ui.graphics.d4 d4Var, int i10, int i11, p0 p0Var) {
        androidx.compose.ui.graphics.d4 d4VarA = p0Var.n().A(p0Var.E(i10), p0Var.E(i11));
        p0Var.v(d4VarA);
        androidx.compose.ui.graphics.d4.z(d4Var, d4VarA, 0L, 2, null);
        return Unit.f107790a;
    }

    public static void P(g0 g0Var, androidx.compose.ui.graphics.z1 z1Var, long j10, h5 h5Var, androidx.compose.ui.text.style.n nVar, androidx.compose.ui.graphics.drawscope.i iVar, int i10, int i11, Object obj) {
        long j11;
        if ((i11 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j11 = androidx.compose.ui.graphics.h2.f32507o;
        } else {
            j11 = j10;
        }
        g0Var.O(z1Var, j11, (i11 & 4) != 0 ? null : h5Var, (i11 & 8) != 0 ? null : nVar, (i11 & 16) == 0 ? iVar : null, (i11 & 32) != 0 ? androidx.compose.ui.graphics.drawscope.f.R.a() : i10);
    }

    public static void R(g0 g0Var, androidx.compose.ui.graphics.z1 z1Var, long j10, h5 h5Var, androidx.compose.ui.text.style.n nVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            androidx.compose.ui.graphics.h2.f32494b.getClass();
            j10 = androidx.compose.ui.graphics.h2.f32507o;
        }
        g0Var.Q(z1Var, j10, (i10 & 4) != 0 ? null : h5Var, (i10 & 8) != 0 ? null : nVar);
    }

    public static void T(g0 g0Var, androidx.compose.ui.graphics.z1 z1Var, androidx.compose.ui.graphics.x1 x1Var, float f10, h5 h5Var, androidx.compose.ui.text.style.n nVar, androidx.compose.ui.graphics.drawscope.i iVar, int i10, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            f10 = Float.NaN;
        }
        float f11 = f10;
        h5 h5Var2 = (i11 & 8) != 0 ? null : h5Var;
        androidx.compose.ui.text.style.n nVar2 = (i11 & 16) != 0 ? null : nVar;
        androidx.compose.ui.graphics.drawscope.i iVar2 = (i11 & 32) != 0 ? null : iVar;
        int iA = (i11 & 64) != 0 ? androidx.compose.ui.graphics.drawscope.f.R.a() : i10;
        g0Var.getClass();
        androidx.compose.ui.text.platform.e.a(g0Var, z1Var, x1Var, f11, h5Var2, nVar2, iVar2, iA);
    }

    private final void U(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.f36605a.g().m().length()) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        StringBuilder sbA = androidx.camera.camera2.internal.o3.a("offset(", i10, ") is out of bounds [0, ");
        sbA.append(this.f36605a.g().length());
        sbA.append(')');
        z0.a.e(sbA.toString());
    }

    private final void V(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 <= this.f36605a.g().m().length()) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        StringBuilder sbA = androidx.camera.camera2.internal.o3.a("offset(", i10, ") is out of bounds [0, ");
        sbA.append(this.f36605a.g().length());
        sbA.append(']');
        z0.a.e(sbA.toString());
    }

    private final void W(int i10) {
        boolean z10 = false;
        if (i10 >= 0 && i10 < this.f36610f) {
            z10 = true;
        }
        if (z10) {
            return;
        }
        StringBuilder sbA = androidx.camera.camera2.internal.o3.a("lineIndex(", i10, ") is out of bounds [0, ");
        sbA.append(this.f36610f);
        sbA.append(')');
        z0.a.e(sbA.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d(long j10, float[] fArr, Ref.IntRef intRef, Ref.FloatRef floatRef, p0 p0Var) {
        long jB = u4.b(p0Var.E(p0Var.o() > t4.l(j10) ? p0Var.o() : t4.l(j10)), p0Var.E(p0Var.k() < t4.k(j10) ? p0Var.k() : t4.k(j10)));
        p0Var.n().p(jB, fArr, intRef.f108334a);
        int iJ = (t4.j(jB) * 4) + intRef.f108334a;
        for (int i10 = intRef.f108334a; i10 < iJ; i10 += 4) {
            int i11 = i10 + 1;
            float f10 = fArr[i11];
            float f11 = floatRef.f108333a;
            fArr[i11] = f10 + f11;
            int i12 = i10 + 3;
            fArr[i12] = fArr[i12] + f11;
        }
        intRef.f108334a = iJ;
        floatRef.f108333a = p0Var.n().getHeight() + floatRef.f108333a;
        return Unit.f107790a;
    }

    private final f e() {
        return this.f36605a.g();
    }

    public static /* synthetic */ int s(g0 g0Var, int i10, boolean z10, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        return g0Var.r(i10, z10);
    }

    public final float A(int i10) {
        W(i10);
        p0 p0Var = this.f36612h.get(m0.e(this.f36612h, i10));
        return p0Var.n().I(p0Var.F(i10));
    }

    public final float B() {
        return this.f36605a.e();
    }

    public final int C() {
        return this.f36606b;
    }

    public final float D() {
        return this.f36605a.b();
    }

    public final int E(long j10) {
        p0 p0Var = this.f36612h.get(m0.f(this.f36612h, Float.intBitsToFloat((int) (4294967295L & j10))));
        return p0Var.m() == 0 ? p0Var.o() : p0Var.z(p0Var.n().k(p0Var.D(j10)));
    }

    @qd.l
    public final androidx.compose.ui.text.style.k F(int i10) {
        V(i10);
        p0 p0Var = this.f36612h.get(i10 == this.f36605a.g().length() ? CollectionsKt.L(this.f36612h) : m0.c(this.f36612h, i10));
        return p0Var.n().g(p0Var.E(i10));
    }

    @qd.l
    public final List<p0> G() {
        return this.f36612h;
    }

    @qd.l
    public final androidx.compose.ui.graphics.d4 H(final int i10, final int i11) {
        if (!(i10 >= 0 && i10 <= i11 && i11 <= this.f36605a.g().m().length())) {
            StringBuilder sbA = androidx.camera.camera2.internal.i1.a("Start(", i10, ") or End(", i11, ") is out of range [0..");
            sbA.append(this.f36605a.g().m().length());
            sbA.append("), or start > end!");
            z0.a.e(sbA.toString());
        }
        if (i10 == i11) {
            return androidx.compose.ui.graphics.c1.a();
        }
        final androidx.compose.ui.graphics.d4 d4VarA = androidx.compose.ui.graphics.c1.a();
        m0.g(this.f36612h, u4.b(i10, i11), new Function1() { // from class: androidx.compose.ui.text.f0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return g0.I(d4VarA, i10, i11, (p0) obj);
            }
        });
        return d4VarA;
    }

    @qd.l
    public final List<o0.j> J() {
        return this.f36611g;
    }

    public final long K(@qd.l o0.j jVar, int i10, @qd.l j4 j4Var) {
        t4.a aVar;
        t4.a aVar2;
        int iF = m0.f(this.f36612h, jVar.B());
        if (this.f36612h.get(iF).j() >= jVar.j() || iF == CollectionsKt.L(this.f36612h)) {
            p0 p0Var = this.f36612h.get(iF);
            return p0.y(p0Var, p0Var.n().u(p0Var.C(jVar), i10, j4Var), false, 1, null);
        }
        int iF2 = m0.f(this.f36612h, jVar.j());
        t4.f37106b.getClass();
        long jY = t4.f37107c;
        while (true) {
            aVar = t4.f37106b;
            aVar.getClass();
            if (!t4.g(jY, t4.f37107c) || iF > iF2) {
                break;
            }
            p0 p0Var2 = this.f36612h.get(iF);
            jY = p0.y(p0Var2, p0Var2.n().u(p0Var2.C(jVar), i10, j4Var), false, 1, null);
            iF++;
        }
        aVar.getClass();
        if (t4.g(jY, t4.f37107c)) {
            aVar.getClass();
            return t4.f37107c;
        }
        aVar.getClass();
        long jY2 = t4.f37107c;
        while (true) {
            aVar2 = t4.f37106b;
            aVar2.getClass();
            if (!t4.g(jY2, t4.f37107c) || iF > iF2) {
                break;
            }
            p0 p0Var3 = this.f36612h.get(iF2);
            jY2 = p0.y(p0Var3, p0Var3.n().u(p0Var3.C(jVar), i10, j4Var), false, 1, null);
            iF2--;
        }
        aVar2.getClass();
        return t4.g(jY2, t4.f37107c) ? jY : u4.b((int) (jY >> 32), (int) (4294967295L & jY2));
    }

    public final float L() {
        return this.f36608d;
    }

    public final long M(int i10) {
        V(i10);
        p0 p0Var = this.f36612h.get(i10 == this.f36605a.g().length() ? CollectionsKt.L(this.f36612h) : m0.c(this.f36612h, i10));
        return p0Var.x(p0Var.n().i(p0Var.E(i10)), false);
    }

    public final boolean N(int i10) {
        W(i10);
        return this.f36612h.get(m0.e(this.f36612h, i10)).n().x(i10);
    }

    public final void O(@qd.l androidx.compose.ui.graphics.z1 z1Var, long j10, @qd.m h5 h5Var, @qd.m androidx.compose.ui.text.style.n nVar, @qd.m androidx.compose.ui.graphics.drawscope.i iVar, int i10) {
        z1Var.I();
        List<p0> list = this.f36612h;
        int size = list.size();
        for (int i11 = 0; i11 < size; i11++) {
            p0 p0Var = list.get(i11);
            p0Var.n().w(z1Var, j10, h5Var, nVar, iVar, i10);
            z1Var.c(0.0f, p0Var.n().getHeight());
        }
        z1Var.x();
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Use the new paint function that takes canvas as the only required parameter.")
    public final /* synthetic */ void Q(androidx.compose.ui.graphics.z1 z1Var, long j10, h5 h5Var, androidx.compose.ui.text.style.n nVar) {
        z1Var.I();
        List<p0> list = this.f36612h;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            p0 p0Var = list.get(i10);
            o0.C(p0Var.n(), z1Var, j10, h5Var, nVar, null, 0, 48, null);
            z1Var.c(0.0f, p0Var.n().getHeight());
        }
        z1Var.x();
    }

    public final void S(@qd.l androidx.compose.ui.graphics.z1 z1Var, @qd.l androidx.compose.ui.graphics.x1 x1Var, float f10, @qd.m h5 h5Var, @qd.m androidx.compose.ui.text.style.n nVar, @qd.m androidx.compose.ui.graphics.drawscope.i iVar, int i10) {
        androidx.compose.ui.text.platform.e.a(this, z1Var, x1Var, f10, h5Var, nVar, iVar, i10);
    }

    @qd.l
    public final float[] c(final long j10, @qd.l final float[] fArr, @androidx.annotation.g0(from = 0) int i10) {
        U(t4.l(j10));
        V(t4.k(j10));
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.f108334a = i10;
        final Ref.FloatRef floatRef = new Ref.FloatRef();
        m0.g(this.f36612h, j10, new Function1() { // from class: androidx.compose.ui.text.e0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return g0.d(j10, fArr, intRef, floatRef, (p0) obj);
            }
        });
        return fArr;
    }

    @qd.l
    public final androidx.compose.ui.text.style.k f(int i10) {
        V(i10);
        p0 p0Var = this.f36612h.get(i10 == this.f36605a.g().length() ? CollectionsKt.L(this.f36612h) : m0.c(this.f36612h, i10));
        return p0Var.n().G(p0Var.E(i10));
    }

    @qd.l
    public final o0.j g(int i10) {
        U(i10);
        p0 p0Var = this.f36612h.get(m0.c(this.f36612h, i10));
        return p0Var.w(p0Var.n().f(p0Var.E(i10)));
    }

    @qd.l
    public final o0.j h(int i10) {
        V(i10);
        p0 p0Var = this.f36612h.get(i10 == this.f36605a.g().length() ? CollectionsKt.L(this.f36612h) : m0.c(this.f36612h, i10));
        return p0Var.w(p0Var.n().v(p0Var.E(i10)));
    }

    public final boolean i() {
        return this.f36607c;
    }

    public final float j() {
        if (this.f36612h.isEmpty()) {
            return 0.0f;
        }
        return this.f36612h.get(0).n().j();
    }

    public final float k() {
        return this.f36609e;
    }

    public final float l(int i10, boolean z10) {
        V(i10);
        p0 p0Var = this.f36612h.get(i10 == this.f36605a.g().length() ? CollectionsKt.L(this.f36612h) : m0.c(this.f36612h, i10));
        return p0Var.n().B(p0Var.E(i10), z10);
    }

    @qd.l
    public final j0 m() {
        return this.f36605a;
    }

    public final float n() {
        if (this.f36612h.isEmpty()) {
            return 0.0f;
        }
        p0 p0Var = (p0) CollectionsKt.u3(this.f36612h);
        return p0Var.B(p0Var.n().E());
    }

    public final float o(int i10) {
        W(i10);
        p0 p0Var = this.f36612h.get(m0.e(this.f36612h, i10));
        return p0Var.B(p0Var.n().n(p0Var.F(i10)));
    }

    public final float p(int i10) {
        W(i10);
        p0 p0Var = this.f36612h.get(m0.e(this.f36612h, i10));
        return p0Var.B(p0Var.n().q(p0Var.F(i10)));
    }

    public final int q() {
        return this.f36610f;
    }

    public final int r(int i10, boolean z10) {
        W(i10);
        p0 p0Var = this.f36612h.get(m0.e(this.f36612h, i10));
        return p0Var.z(p0Var.n().m(p0Var.F(i10), z10));
    }

    public final int t(int i10) {
        p0 p0Var = this.f36612h.get(i10 >= this.f36605a.g().length() ? CollectionsKt.L(this.f36612h) : i10 < 0 ? 0 : m0.c(this.f36612h, i10));
        return p0Var.A(p0Var.n().F(p0Var.E(i10)));
    }

    public final int u(float f10) {
        p0 p0Var = this.f36612h.get(m0.f(this.f36612h, f10));
        return p0Var.m() == 0 ? p0Var.p() : p0Var.A(p0Var.n().o(p0Var.G(f10)));
    }

    public final float v(int i10) {
        W(i10);
        p0 p0Var = this.f36612h.get(m0.e(this.f36612h, i10));
        return p0Var.n().a(p0Var.F(i10));
    }

    public final float w(int i10) {
        W(i10);
        p0 p0Var = this.f36612h.get(m0.e(this.f36612h, i10));
        return p0Var.n().c(p0Var.F(i10));
    }

    public final float x(int i10) {
        W(i10);
        p0 p0Var = this.f36612h.get(m0.e(this.f36612h, i10));
        return p0Var.n().d(p0Var.F(i10));
    }

    public final int y(int i10) {
        W(i10);
        p0 p0Var = this.f36612h.get(m0.e(this.f36612h, i10));
        return p0Var.z(p0Var.n().l(p0Var.F(i10)));
    }

    public final float z(int i10) {
        W(i10);
        p0 p0Var = this.f36612h.get(m0.e(this.f36612h, i10));
        return p0Var.B(p0Var.n().h(p0Var.F(i10)));
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Constructor with `ellipsis: Boolean` is deprecated, pass TextOverflow instead")
    public /* synthetic */ g0(f fVar, v4 v4Var, long j10, androidx.compose.ui.unit.e eVar, y.b bVar, List list, int i10, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, v4Var, j10, eVar, bVar, (List<f.e<w0>>) list, i10, z10);
    }

    public /* synthetic */ g0(j0 j0Var, long j10, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j0Var, j10, i10, i11);
    }

    public /* synthetic */ g0(j0 j0Var, long j10, int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j0Var, j10, (i11 & 4) != 0 ? Integer.MAX_VALUE : i10, (i11 & 8) != 0 ? false : z10);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Constructor with `ellipsis: Boolean` is deprecated, pass TextOverflow instead")
    public /* synthetic */ g0(j0 j0Var, long j10, int i10, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(j0Var, j10, i10, z10);
    }

    private g0(j0 j0Var, long j10, int i10, int i11) {
        boolean z10;
        int iO;
        this.f36605a = j0Var;
        this.f36606b = i10;
        if (androidx.compose.ui.unit.c.r(j10) != 0 || androidx.compose.ui.unit.c.q(j10) != 0) {
            z0.a.e("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
        }
        ArrayList arrayList = new ArrayList();
        List<q0> listH = j0Var.h();
        int size = listH.size();
        int i12 = 0;
        float f10 = 0.0f;
        int i13 = 0;
        while (i13 < size) {
            q0 q0Var = listH.get(i13);
            r0 r0VarG = q0Var.g();
            int iP = androidx.compose.ui.unit.c.p(j10);
            if (androidx.compose.ui.unit.c.i(j10)) {
                iO = androidx.compose.ui.unit.c.o(j10) - t0.o(f10);
                if (iO < 0) {
                    iO = 0;
                }
            } else {
                iO = androidx.compose.ui.unit.c.o(j10);
            }
            o0 o0VarB = androidx.compose.ui.text.platform.j.b(r0VarG, this.f36606b - i12, i11, androidx.compose.ui.unit.d.b(0, iP, 0, iO, 5, null));
            c cVar = (c) o0VarB;
            float height = cVar.getHeight() + f10;
            int iY = cVar.y() + i12;
            arrayList.add(new p0(o0VarB, q0Var.h(), q0Var.f(), i12, iY, f10, height));
            if (cVar.z() || (iY == this.f36606b && i13 != CollectionsKt.L(this.f36605a.h()))) {
                z10 = true;
                i12 = iY;
                f10 = height;
                break;
            } else {
                i13++;
                i12 = iY;
                f10 = height;
            }
        }
        z10 = false;
        this.f36609e = f10;
        this.f36610f = i12;
        this.f36607c = z10;
        this.f36612h = arrayList;
        this.f36608d = androidx.compose.ui.unit.c.p(j10);
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size2 = arrayList.size();
        for (int i14 = 0; i14 < size2; i14++) {
            p0 p0Var = (p0) arrayList.get(i14);
            List<o0.j> listH2 = p0Var.n().H();
            ArrayList arrayList3 = new ArrayList(listH2.size());
            int size3 = listH2.size();
            for (int i15 = 0; i15 < size3; i15++) {
                o0.j jVar = listH2.get(i15);
                arrayList3.add(jVar != null ? p0Var.w(jVar) : null);
            }
            CollectionsKt.s0(arrayList2, arrayList3);
        }
        int size4 = arrayList2.size();
        List<o0.j> listI4 = arrayList2;
        if (size4 < this.f36605a.i().size()) {
            int size5 = this.f36605a.i().size() - arrayList2.size();
            ArrayList arrayList4 = new ArrayList(size5);
            for (int i16 = 0; i16 < size5; i16++) {
                arrayList4.add(null);
            }
            listI4 = CollectionsKt.I4(arrayList2, arrayList4);
        }
        this.f36611g = listI4;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public g0(j0 j0Var, long j10, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        int i13 = (i12 & 4) != 0 ? Integer.MAX_VALUE : i10;
        if ((i12 & 8) != 0) {
            androidx.compose.ui.text.style.z.f37097b.getClass();
            i11 = androidx.compose.ui.text.style.z.f37098c;
        }
        this(j0Var, j10, i13, i11);
    }

    public g0(f fVar, v4 v4Var, float f10, androidx.compose.ui.unit.e eVar, y.b bVar, List list, int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, v4Var, f10, eVar, bVar, (List<f.e<w0>>) ((i11 & 32) != 0 ? EmptyList.f107855a : list), (i11 & 64) != 0 ? Integer.MAX_VALUE : i10, (i11 & 128) != 0 ? false : z10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public g0(f fVar, v4 v4Var, long j10, androidx.compose.ui.unit.e eVar, y.b bVar, List list, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        int i13;
        List list2 = (i12 & 32) != 0 ? EmptyList.f107855a : list;
        int i14 = (i12 & 64) != 0 ? Integer.MAX_VALUE : i10;
        if ((i12 & 128) != 0) {
            androidx.compose.ui.text.style.z.f37097b.getClass();
            i13 = androidx.compose.ui.text.style.z.f37098c;
        } else {
            i13 = i11;
        }
        this(fVar, v4Var, j10, eVar, bVar, (List<f.e<w0>>) list2, i14, i13);
    }

    public g0(f fVar, v4 v4Var, long j10, androidx.compose.ui.unit.e eVar, y.b bVar, List list, int i10, boolean z10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, v4Var, j10, eVar, bVar, (List<f.e<w0>>) ((i11 & 32) != 0 ? EmptyList.f107855a : list), (i11 & 64) != 0 ? Integer.MAX_VALUE : i10, (i11 & 128) != 0 ? false : z10);
    }

    public g0(f fVar, v4 v4Var, List list, int i10, boolean z10, float f10, androidx.compose.ui.unit.e eVar, x.b bVar, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, v4Var, (List<f.e<w0>>) ((i11 & 4) != 0 ? EmptyList.f107855a : list), (i11 & 8) != 0 ? Integer.MAX_VALUE : i10, (i11 & 16) != 0 ? false : z10, f10, eVar, bVar);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    private g0(j0 j0Var, long j10, int i10, boolean z10) {
        int i11;
        if (z10) {
            androidx.compose.ui.text.style.z.f37097b.getClass();
            i11 = androidx.compose.ui.text.style.z.f37099d;
        } else {
            androidx.compose.ui.text.style.z.f37097b.getClass();
            i11 = androidx.compose.ui.text.style.z.f37098c;
        }
        this(j0Var, j10, i10, i11);
    }

    public /* synthetic */ g0(j0 j0Var, int i10, boolean z10, float f10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(j0Var, (i11 & 2) != 0 ? Integer.MAX_VALUE : i10, (i11 & 4) != 0 ? false : z10, f10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated(message = "MultiParagraph that takes maximum allowed width is deprecated, pass constraints instead.", replaceWith = @ReplaceWith(expression = "MultiParagraph(intrinsics, Constraints(maxWidth = ceil(width).toInt()), maxLines, ellipsis)", imports = {"kotlin.math.ceil", "androidx.compose.ui.unit.Constraints"}))
    public g0(@qd.l j0 j0Var, int i10, boolean z10, float f10) {
        int i11;
        long jB = androidx.compose.ui.unit.d.b(0, t0.o(f10), 0, 0, 13, null);
        if (z10) {
            androidx.compose.ui.text.style.z.f37097b.getClass();
            i11 = androidx.compose.ui.text.style.z.f37099d;
        } else {
            androidx.compose.ui.text.style.z.f37097b.getClass();
            i11 = androidx.compose.ui.text.style.z.f37098c;
        }
        this(j0Var, jB, i10, i11);
    }

    @Deprecated(message = "Font.ResourceLoader is deprecated, use fontFamilyResolver instead", replaceWith = @ReplaceWith(expression = "MultiParagraph(annotatedString, style, placeholders, maxLines, ellipsis, width, density, fontFamilyResolver)", imports = {}))
    public g0(@qd.l f fVar, @qd.l v4 v4Var, @qd.l List<f.e<w0>> list, int i10, boolean z10, float f10, @qd.l androidx.compose.ui.unit.e eVar, @qd.l x.b bVar) {
        j0 j0Var = new j0(fVar, v4Var, list, eVar, androidx.compose.ui.text.font.s.a(bVar));
        androidx.compose.ui.text.style.z.f37097b.getClass();
        this(j0Var, androidx.compose.ui.unit.d.b(0, t0.o(f10), 0, 0, 13, null), i10, z10 ? androidx.compose.ui.text.style.z.f37099d : androidx.compose.ui.text.style.z.f37098c);
    }

    @Deprecated(message = "MultiParagraph that takes maximum allowed width is deprecated, pass constraints instead.", replaceWith = @ReplaceWith(expression = "MultiParagraph(annotatedString, style, Constraints(maxWidth = ceil(width).toInt()), density, fontFamilyResolver, placeholders, maxLines, ellipsis)", imports = {"kotlin.math.ceil", "androidx.compose.ui.unit.Constraints"}))
    public g0(@qd.l f fVar, @qd.l v4 v4Var, float f10, @qd.l androidx.compose.ui.unit.e eVar, @qd.l y.b bVar, @qd.l List<f.e<w0>> list, int i10, boolean z10) {
        j0 j0Var = new j0(fVar, v4Var, list, eVar, bVar);
        androidx.compose.ui.text.style.z.f37097b.getClass();
        this(j0Var, androidx.compose.ui.unit.d.b(0, t0.o(f10), 0, 0, 13, null), i10, z10 ? androidx.compose.ui.text.style.z.f37099d : androidx.compose.ui.text.style.z.f37098c);
    }

    private g0(f fVar, v4 v4Var, long j10, androidx.compose.ui.unit.e eVar, y.b bVar, List<f.e<w0>> list, int i10, boolean z10) {
        j0 j0Var = new j0(fVar, v4Var, list, eVar, bVar);
        androidx.compose.ui.text.style.z.f37097b.getClass();
        this(j0Var, j10, i10, z10 ? androidx.compose.ui.text.style.z.f37099d : androidx.compose.ui.text.style.z.f37098c);
    }

    private g0(f fVar, v4 v4Var, long j10, androidx.compose.ui.unit.e eVar, y.b bVar, List<f.e<w0>> list, int i10, int i11) {
        this(new j0(fVar, v4Var, list, eVar, bVar), j10, i10, i11);
    }
}