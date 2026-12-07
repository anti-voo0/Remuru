package androidx.compose.foundation.text.modifiers;

import android.os.Trace;
import androidx.compose.animation.y2;
import androidx.compose.foundation.text.m6;
import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.h5;
import androidx.compose.ui.graphics.o2;
import androidx.compose.ui.graphics.x1;
import androidx.compose.ui.graphics.z1;
import androidx.compose.ui.layout.e1;
import androidx.compose.ui.layout.g1;
import androidx.compose.ui.layout.h1;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.k2;
import androidx.compose.ui.text.f;
import androidx.compose.ui.text.font.y;
import androidx.compose.ui.text.l4;
import androidx.compose.ui.text.m4;
import androidx.compose.ui.text.v4;
import androidx.compose.ui.text.w0;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextAnnotatedStringNode.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0011\b\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u0090\u0001BÓ\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0016\b\u0002\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0013\u0012\u0016\b\u0002\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u0016\u0012\u001e\b\u0002\u0010\u001b\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001c\u0012\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001e\u0012\n\b\u0002\u0010!\u001a\u0004\u0018\u00010 \u0012\u0016\b\u0002\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0004\b$\u0010%J\u0017\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\u0005H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\rH\u0002¢\u0006\u0004\b.\u0010/J\u001f\u00101\u001a\u00020\u00112\b\u00100\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u00112\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b3\u0010-J]\u00104\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00072\u0014\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010!\u001a\u0004\u0018\u00010 ¢\u0006\u0004\b4\u00105Ja\u00106\u001a\u00020\u00112\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b2\u001c\u0010\u001b\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b¢\u0006\u0004\b6\u00107J-\u0010<\u001a\u00020\r2\u0006\u00108\u001a\u00020\u00112\u0006\u00109\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\u00112\u0006\u0010;\u001a\u00020\u0011¢\u0006\u0004\b<\u0010=J\u000f\u0010>\u001a\u00020\rH\u0000¢\u0006\u0004\b>\u0010/J\u0013\u0010@\u001a\u00020\r*\u00020?H\u0016¢\u0006\u0004\b@\u0010AJ%\u0010I\u001a\u00020H2\u0006\u0010C\u001a\u00020B2\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020F¢\u0006\u0004\bI\u0010JJ#\u0010K\u001a\u00020H*\u00020B2\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020FH\u0016¢\u0006\u0004\bK\u0010JJ%\u0010P\u001a\u00020\u00132\u0006\u0010M\u001a\u00020L2\u0006\u0010E\u001a\u00020N2\u0006\u0010O\u001a\u00020\u0013¢\u0006\u0004\bP\u0010QJ#\u0010R\u001a\u00020\u0013*\u00020L2\u0006\u0010E\u001a\u00020N2\u0006\u0010O\u001a\u00020\u0013H\u0016¢\u0006\u0004\bR\u0010QJ%\u0010T\u001a\u00020\u00132\u0006\u0010M\u001a\u00020L2\u0006\u0010E\u001a\u00020N2\u0006\u0010S\u001a\u00020\u0013¢\u0006\u0004\bT\u0010QJ#\u0010U\u001a\u00020\u0013*\u00020L2\u0006\u0010E\u001a\u00020N2\u0006\u0010S\u001a\u00020\u0013H\u0016¢\u0006\u0004\bU\u0010QJ%\u0010V\u001a\u00020\u00132\u0006\u0010M\u001a\u00020L2\u0006\u0010E\u001a\u00020N2\u0006\u0010O\u001a\u00020\u0013¢\u0006\u0004\bV\u0010QJ#\u0010W\u001a\u00020\u0013*\u00020L2\u0006\u0010E\u001a\u00020N2\u0006\u0010O\u001a\u00020\u0013H\u0016¢\u0006\u0004\bW\u0010QJ%\u0010X\u001a\u00020\u00132\u0006\u0010M\u001a\u00020L2\u0006\u0010E\u001a\u00020N2\u0006\u0010S\u001a\u00020\u0013¢\u0006\u0004\bX\u0010QJ#\u0010Y\u001a\u00020\u0013*\u00020L2\u0006\u0010E\u001a\u00020N2\u0006\u0010S\u001a\u00020\u0013H\u0016¢\u0006\u0004\bY\u0010QJ\u0015\u0010\\\u001a\u00020\r2\u0006\u0010[\u001a\u00020Z¢\u0006\u0004\b\\\u0010]J\u0013\u0010^\u001a\u00020\r*\u00020ZH\u0016¢\u0006\u0004\b^\u0010]R\u0016\u0010\u0006\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0016\u0010\n\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR$\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010fR\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bg\u0010hR\u0016\u0010\u0012\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010\u0014\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010hR\u0016\u0010\u0015\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010hR$\u0010\u0019\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0017\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR,\u0010\u001b\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0016\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010fR\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010sR\u0018\u0010!\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR$\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\r\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010fR*\u0010|\u001a\u0010\u0012\u0004\u0012\u00020x\u0012\u0004\u0012\u00020\u0013\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\by\u0010z\u0012\u0004\b{\u0010/R\u0018\u0010\u007f\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b}\u0010~R-\u0010\u0082\u0001\u001a\u0017\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\f0\u0080\u0001\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010fR+\u0010\u0089\u0001\u001a\u0004\u0018\u00010\"8\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0083\u0001\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R\u0017\u0010\u008c\u0001\u001a\u00020(8BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R\u0017\u0010\u008f\u0001\u001a\u00020\u00118VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001¨\u0006\u0091\u0001"}, d2 = {"Landroidx/compose/foundation/text/modifiers/b0;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/g0;", "Landroidx/compose/ui/node/t;", "Landroidx/compose/ui/node/k2;", "Landroidx/compose/ui/text/f;", "text", "Landroidx/compose/ui/text/v4;", "style", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "Lkotlin/Function1;", "Landroidx/compose/ui/text/m4;", "", "onTextLayout", "Landroidx/compose/ui/text/style/z;", "overflow", "", "softWrap", "", "maxLines", "minLines", "", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/w0;", "placeholders", "Lo0/j;", "onPlaceholderLayout", "Landroidx/compose/foundation/text/modifiers/p;", "selectionController", "Landroidx/compose/ui/graphics/o2;", "overrideColor", "Landroidx/compose/foundation/text/m6;", "autoSize", "Landroidx/compose/foundation/text/modifiers/b0$a;", "onShowTranslation", "<init>", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/text/font/y$b;Lkotlin/jvm/functions/Function1;IZIILjava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/p;Landroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/unit/e;", "density", "Landroidx/compose/foundation/text/modifiers/h;", "uc", "(Landroidx/compose/ui/unit/e;)Landroidx/compose/foundation/text/modifiers/h;", "updatedText", "Dc", "(Landroidx/compose/ui/text/f;)Z", "wc", "()V", "color", "Gc", "(Landroidx/compose/ui/graphics/o2;Landroidx/compose/ui/text/v4;)Z", "Ic", "Hc", "(Landroidx/compose/ui/text/v4;Ljava/util/List;IIZLandroidx/compose/ui/text/font/y$b;ILandroidx/compose/foundation/text/m6;)Z", "Fc", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/p;Lkotlin/jvm/functions/Function1;)Z", "drawChanged", "textChanged", "layoutChanged", "callbacksChanged", "qc", "(ZZZZ)V", "pc", "Landroidx/compose/ui/semantics/k0;", "w0", "(Landroidx/compose/ui/semantics/k0;)V", "Landroidx/compose/ui/layout/h1;", "measureScope", "Landroidx/compose/ui/layout/e1;", "measurable", "Landroidx/compose/ui/unit/c;", "constraints", "Landroidx/compose/ui/layout/g1;", "zc", "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;", "i", "Landroidx/compose/ui/layout/b0;", "intrinsicMeasureScope", "Landroidx/compose/ui/layout/a0;", "height", "Cc", "(Landroidx/compose/ui/layout/b0;Landroidx/compose/ui/layout/a0;I)I", "Y", "width", "Bc", "q0", "yc", "b0", "xc", "j0", "Landroidx/compose/ui/graphics/drawscope/c;", "contentDrawScope", "rc", "(Landroidx/compose/ui/graphics/drawscope/c;)V", "S", "p", "Landroidx/compose/ui/text/f;", "q", "Landroidx/compose/ui/text/v4;", "r", "Landroidx/compose/ui/text/font/y$b;", "s", "Lkotlin/jvm/functions/Function1;", "t", "I", "u", "Z", "v", "w", "x", "Ljava/util/List;", "y", "z", "Landroidx/compose/foundation/text/modifiers/p;", "A", "Landroidx/compose/ui/graphics/o2;", "B", "Landroidx/compose/foundation/text/m6;", "C", "", "Landroidx/compose/ui/layout/a;", "D", "Ljava/util/Map;", "sc", "baselineCache", "E", "Landroidx/compose/foundation/text/modifiers/h;", "_layoutCache", "", "F", "semanticsTextLayoutResult", "G", "Landroidx/compose/foundation/text/modifiers/b0$a;", "vc", "()Landroidx/compose/foundation/text/modifiers/b0$a;", "Ec", "(Landroidx/compose/foundation/text/modifiers/b0$a;)V", "textSubstitution", "tc", "()Landroidx/compose/foundation/text/modifiers/h;", "layoutCache", "Ib", "()Z", "shouldAutoInvalidate", "a", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nTextAnnotatedStringNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextAnnotatedStringNode.kt\nandroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 4 InlineClassHelper.jvmAndAndroid.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 5 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 6 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 7 DrawScope.kt\nandroidx/compose/ui/graphics/drawscope/DrawScopeKt\n+ 8 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n+ 9 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,595:1\n1#2:596\n27#3,3:597\n31#3:614\n27#4:600\n27#4:601\n54#5:602\n54#5:604\n59#5:606\n59#5:608\n54#5:610\n59#5:612\n54#5:616\n59#5:618\n85#6:603\n85#6:605\n90#6:607\n90#6:609\n85#6:611\n90#6:613\n85#6:617\n90#6:619\n53#6,3:621\n233#7:615\n33#8:620\n635#9:624\n635#9:625\n*S KotlinDebug\n*F\n+ 1 TextAnnotatedStringNode.kt\nandroidx/compose/foundation/text/modifiers/TextAnnotatedStringNode\n*L\n424#1:597,3\n424#1:614\n439#1:600\n440#1:601\n451#1:602\n452#1:604\n453#1:606\n454#1:608\n459#1:610\n460#1:612\n535#1:616\n536#1:618\n451#1:603\n452#1:605\n453#1:607\n454#1:609\n459#1:611\n460#1:613\n535#1:617\n536#1:619\n537#1:621,3\n529#1:615\n537#1:620\n559#1:624\n561#1:625\n*E\n"})
public final class b0 extends g0.d implements androidx.compose.ui.node.g0, androidx.compose.ui.node.t, k2 {
    public static final int H = 8;

    @qd.m
    private o2 A;

    @qd.m
    private m6 B;

    @qd.m
    private Function1<? super a, Unit> C;

    @qd.m
    private Map<androidx.compose.ui.layout.a, Integer> D;

    @qd.m
    private h E;

    @qd.m
    private Function1<? super List<m4>, Boolean> F;

    @qd.m
    private a G;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.text.f f14820p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private v4 f14821q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private y.b f14822r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.m
    private Function1<? super m4, Unit> f14823s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f14824t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f14825u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f14826v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f14827w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.m
    private List<f.e<w0>> f14828x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @qd.m
    private Function1<? super List<o0.j>, Unit> f14829y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.m
    private p f14830z;

    public /* synthetic */ b0(androidx.compose.ui.text.f fVar, v4 v4Var, y.b bVar, Function1 function1, int i10, boolean z10, int i11, int i12, List list, Function1 function12, p pVar, o2 o2Var, m6 m6Var, Function1 function13, DefaultConstructorMarker defaultConstructorMarker) {
        this(fVar, v4Var, bVar, function1, i10, z10, i11, i12, list, function12, pVar, o2Var, m6Var, function13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Ac(t2 t2Var, t2.a aVar) {
        t2.a.P(aVar, t2Var, 0, 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    private final boolean Dc(androidx.compose.ui.text.f fVar) {
        a aVar = this.G;
        if (aVar != null) {
            if (Intrinsics.g(fVar, aVar.i())) {
                return false;
            }
            aVar.m(fVar);
            h hVarG = aVar.g();
            if (hVarG == null) {
                return false;
            }
            hVarG.B(fVar, this.f14821q, this.f14822r, this.f14824t, this.f14825u, this.f14826v, this.f14827w, EmptyList.f107855a, this.B);
            return true;
        }
        a aVar2 = new a(this.f14820p, fVar, false, null, 12, null);
        h hVar = new h(fVar, this.f14821q, this.f14822r, this.f14824t, this.f14825u, this.f14826v, this.f14827w, EmptyList.f107855a, this.B, null);
        hVar.w(tc().h());
        aVar2.k(hVar);
        this.G = aVar2;
        return true;
    }

    public static /* synthetic */ boolean ic(b0 b0Var) throws Throwable {
        oc(b0Var);
        return true;
    }

    public static /* synthetic */ boolean jc(b0 b0Var, androidx.compose.ui.text.f fVar) throws Throwable {
        mc(b0Var, fVar);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean lc(b0 b0Var, List list) {
        m4 m4VarB;
        long jA;
        m4 m4VarL = b0Var.tc().l();
        if (m4VarL != null) {
            androidx.compose.ui.text.f fVarN = m4VarL.l().n();
            v4 v4Var = b0Var.f14821q;
            o2 o2Var = b0Var.A;
            if (o2Var != null) {
                jA = o2Var.a();
            } else {
                h2.f32494b.getClass();
                jA = h2.f32507o;
            }
            m4VarB = m4.b(m4VarL, new l4(fVarN, v4.j0(v4Var, jA, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, 0, 0, null, null, 16777214, null), m4VarL.l().i(), m4VarL.l().g(), m4VarL.l().l(), m4VarL.l().h(), m4VarL.l().d(), m4VarL.l().f(), m4VarL.l().e(), m4VarL.l().c(), (DefaultConstructorMarker) null), 0L, 2, null);
            list.add(m4VarB);
        } else {
            m4VarB = null;
        }
        return m4VarB != null;
    }

    private static final boolean mc(b0 b0Var, androidx.compose.ui.text.f fVar) throws Throwable {
        b0Var.Dc(fVar);
        b0Var.wc();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean nc(b0 b0Var, boolean z10) throws Throwable {
        a aVar = b0Var.G;
        if (aVar == null) {
            return false;
        }
        Function1<? super a, Unit> function1 = b0Var.C;
        if (function1 != null) {
            Intrinsics.m(aVar);
            function1.invoke(aVar);
        }
        a aVar2 = b0Var.G;
        if (aVar2 != null) {
            aVar2.l(z10);
        }
        b0Var.wc();
        return true;
    }

    private static final boolean oc(b0 b0Var) throws Throwable {
        b0Var.G = null;
        b0Var.wc();
        return true;
    }

    private static /* synthetic */ void sc() {
    }

    private final h tc() {
        if (this.E == null) {
            this.E = new h(this.f14820p, this.f14821q, this.f14822r, this.f14824t, this.f14825u, this.f14826v, this.f14827w, this.f14828x, this.B, null);
        }
        h hVar = this.E;
        Intrinsics.m(hVar);
        return hVar;
    }

    private final h uc(androidx.compose.ui.unit.e eVar) {
        h hVarG;
        a aVar = this.G;
        if (aVar != null && aVar.j() && (hVarG = aVar.g()) != null) {
            hVarG.w(eVar);
            return hVarG;
        }
        h hVarTc = tc();
        hVarTc.w(eVar);
        return hVarTc;
    }

    private final void wc() throws Throwable {
        androidx.compose.ui.node.k.z(this).i1();
        androidx.compose.ui.node.k.z(this).f1();
        androidx.compose.ui.node.u.b(this);
    }

    public final int Bc(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return q0(b0Var, a0Var, i10);
    }

    public final int Cc(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return Y(b0Var, a0Var, i10);
    }

    public final void Ec(@qd.m a aVar) {
        this.G = aVar;
    }

    public final boolean Fc(@qd.m Function1<? super m4, Unit> function1, @qd.m Function1<? super List<o0.j>, Unit> function12, @qd.m p pVar, @qd.m Function1<? super a, Unit> function13) {
        boolean z10;
        if (this.f14823s != function1) {
            this.f14823s = function1;
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.f14829y != function12) {
            this.f14829y = function12;
            z10 = true;
        }
        if (!Intrinsics.g(this.f14830z, pVar)) {
            this.f14830z = pVar;
            z10 = true;
        }
        if (this.C == function13) {
            return z10;
        }
        this.C = function13;
        return true;
    }

    public final boolean Gc(@qd.m o2 o2Var, @qd.l v4 v4Var) {
        boolean zG = Intrinsics.g(o2Var, this.A);
        this.A = o2Var;
        return (zG && v4Var.Z(this.f14821q)) ? false : true;
    }

    public final boolean Hc(@qd.l v4 v4Var, @qd.m List<f.e<w0>> list, int i10, int i11, boolean z10, @qd.l y.b bVar, int i12, @qd.m m6 m6Var) {
        boolean z11 = !this.f14821q.a0(v4Var);
        this.f14821q = v4Var;
        if (!Intrinsics.g(this.f14828x, list)) {
            this.f14828x = list;
            z11 = true;
        }
        if (this.f14827w != i10) {
            this.f14827w = i10;
            z11 = true;
        }
        if (this.f14826v != i11) {
            this.f14826v = i11;
            z11 = true;
        }
        if (this.f14825u != z10) {
            this.f14825u = z10;
            z11 = true;
        }
        if (!Intrinsics.g(this.f14822r, bVar)) {
            this.f14822r = bVar;
            z11 = true;
        }
        if (this.f14824t != i12) {
            this.f14824t = i12;
            z11 = true;
        }
        if (Intrinsics.g(this.B, m6Var)) {
            return z11;
        }
        this.B = m6Var;
        return true;
    }

    @Override // androidx.compose.ui.g0.d
    public boolean Ib() {
        return false;
    }

    public final boolean Ic(@qd.l androidx.compose.ui.text.f fVar) {
        boolean zG = Intrinsics.g(this.f14820p.m(), fVar.m());
        boolean z10 = (zG && this.f14820p.p(fVar)) ? false : true;
        if (z10) {
            this.f14820p = fVar;
        }
        if (!zG) {
            this.G = null;
        }
        return z10;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    @Override // androidx.compose.ui.node.t
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void S(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        boolean z10;
        long jT;
        if (Lb()) {
            p pVar = this.f14830z;
            if (pVar != null) {
                pVar.d(cVar);
            }
            z1 z1VarG = cVar.j5().g();
            m4 m4VarM = uc(cVar).m();
            androidx.compose.ui.text.g0 g0VarX = m4VarM.x();
            boolean z11 = true;
            if (m4VarM.i()) {
                int i10 = this.f14824t;
                androidx.compose.ui.text.style.z.f37097b.getClass();
                z10 = i10 != androidx.compose.ui.text.style.z.f37100e;
            }
            if (z10) {
                float fC = (int) (m4VarM.C() >> 32);
                float fC2 = (int) (m4VarM.C() & 4294967295L);
                o0.g.f114490b.getClass();
                o0.j jVarC = o0.k.c(o0.g.f114491c, (((long) Float.floatToRawIntBits(fC)) << 32) | (((long) Float.floatToRawIntBits(fC2)) & 4294967295L));
                z1VarG.I();
                z1.f(z1VarG, jVarC, 0, 2, null);
            }
            try {
                androidx.compose.ui.text.style.n nVarS = this.f14821q.S();
                if (nVarS == null) {
                    androidx.compose.ui.text.style.n.f37056b.getClass();
                    nVarS = androidx.compose.ui.text.style.n.f37058d;
                }
                androidx.compose.ui.text.style.n nVar = nVarS;
                h5 h5VarN = this.f14821q.N();
                if (h5VarN == null) {
                    h5.f32536d.getClass();
                    h5VarN = h5.f32538f;
                }
                h5 h5Var = h5VarN;
                androidx.compose.ui.graphics.drawscope.i iVarU = this.f14821q.u();
                if (iVarU == null) {
                    iVarU = androidx.compose.ui.graphics.drawscope.m.f32414b;
                }
                androidx.compose.ui.graphics.drawscope.i iVar = iVarU;
                x1 x1VarS = this.f14821q.s();
                if (x1VarS != null) {
                    androidx.compose.ui.text.g0.T(g0VarX, z1VarG, x1VarS, this.f14821q.p(), h5Var, nVar, iVar, 0, 64, null);
                } else {
                    o2 o2Var = this.A;
                    if (o2Var != null) {
                        jT = o2Var.a();
                    } else {
                        h2.f32494b.getClass();
                        jT = h2.f32507o;
                    }
                    if (jT == 16) {
                        if (this.f14821q.t() != 16) {
                            jT = this.f14821q.t();
                        } else {
                            h2.f32494b.getClass();
                            jT = h2.f32495c;
                        }
                    }
                    androidx.compose.ui.text.g0.P(g0VarX, z1VarG, jT, h5Var, nVar, iVar, 0, 32, null);
                }
                if (z10) {
                    z1VarG.x();
                }
                a aVar = this.G;
                if (!((aVar == null || !aVar.j()) ? c0.a(this.f14820p) : false)) {
                    List<f.e<w0>> list = this.f14828x;
                    if (list != null && !list.isEmpty()) {
                        z11 = false;
                    }
                    if (z11) {
                        return;
                    }
                }
                cVar.d6();
            } catch (Throwable th) {
                if (z10) {
                    z1VarG.x();
                }
                throw th;
            }
        }
    }

    @Override // androidx.compose.ui.node.g0
    public int Y(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return uc(b0Var).t(b0Var.getLayoutDirection());
    }

    @Override // androidx.compose.ui.node.g0
    public int b0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return uc(b0Var).s(b0Var.getLayoutDirection());
    }

    @Override // androidx.compose.ui.node.g0
    @qd.l
    public g1 i(@qd.l h1 h1Var, @qd.l e1 e1Var, long j10) {
        Trace.beginSection("TextAnnotatedStringNode:measure");
        try {
            h hVarUc = uc(h1Var);
            boolean zP = hVarUc.p(j10, h1Var.getLayoutDirection());
            m4 m4VarM = hVarUc.m();
            m4VarM.x().m().a();
            if (zP) {
                androidx.compose.ui.node.k.u(this, 2).f7();
                Function1<? super m4, Unit> function1 = this.f14823s;
                if (function1 != null) {
                    function1.invoke(m4VarM);
                }
                p pVar = this.f14830z;
                if (pVar != null) {
                    pVar.k(m4VarM);
                }
                Map<androidx.compose.ui.layout.a, Integer> linkedHashMap = this.D;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap<>(2);
                }
                linkedHashMap.put(androidx.compose.ui.layout.b.a(), Integer.valueOf(Math.round(m4VarM.h())));
                linkedHashMap.put(androidx.compose.ui.layout.b.b(), Integer.valueOf(Math.round(m4VarM.k())));
                this.D = linkedHashMap;
            }
            Function1<? super List<o0.j>, Unit> function12 = this.f14829y;
            if (function12 != null) {
                function12.invoke(m4VarM.B());
            }
            final t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.c.f37204b.b((int) (m4VarM.C() >> 32), (int) (m4VarM.C() >> 32), (int) (m4VarM.C() & 4294967295L), (int) (m4VarM.C() & 4294967295L)));
            int iC = (int) (m4VarM.C() >> 32);
            int iC2 = (int) (m4VarM.C() & 4294967295L);
            Map<androidx.compose.ui.layout.a, Integer> map = this.D;
            Intrinsics.m(map);
            g1 g1VarK9 = h1Var.k9(iC, iC2, map, new Function1() { // from class: androidx.compose.foundation.text.modifiers.w
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return b0.Ac(t2VarZ0, (t2.a) obj);
                }
            });
            Trace.endSection();
            return g1VarK9;
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // androidx.compose.ui.node.g0
    public int j0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return uc(b0Var).n(i10, b0Var.getLayoutDirection());
    }

    public final void pc() {
        this.G = null;
    }

    @Override // androidx.compose.ui.node.g0
    public int q0(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return uc(b0Var).n(i10, b0Var.getLayoutDirection());
    }

    public final void qc(boolean z10, boolean z11, boolean z12, boolean z13) throws Throwable {
        if (z11 || z12 || z13) {
            tc().B(this.f14820p, this.f14821q, this.f14822r, this.f14824t, this.f14825u, this.f14826v, this.f14827w, this.f14828x, this.B);
        }
        if (Lb()) {
            if (z11 || (z10 && this.F != null)) {
                androidx.compose.ui.node.k.z(this).i1();
            }
            if (z11 || z12 || z13) {
                androidx.compose.ui.node.k.z(this).f1();
                androidx.compose.ui.node.u.b(this);
            }
            if (z10) {
                androidx.compose.ui.node.u.b(this);
            }
        }
    }

    public final void rc(@qd.l androidx.compose.ui.graphics.drawscope.c cVar) {
        S(cVar);
    }

    @qd.m
    public final a vc() {
        return this.G;
    }

    @Override // androidx.compose.ui.node.k2
    public void w0(@qd.l androidx.compose.ui.semantics.k0 k0Var) {
        Function1<? super List<m4>, Boolean> function1 = this.F;
        if (function1 == null) {
            function1 = new Function1() { // from class: androidx.compose.foundation.text.modifiers.x
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return Boolean.valueOf(b0.lc(this.f14992a, (List) obj));
                }
            };
            this.F = function1;
        }
        androidx.compose.ui.semantics.h0.d2(k0Var, this.f14820p);
        a aVar = this.G;
        if (aVar != null) {
            androidx.compose.ui.semantics.h0.i2(k0Var, aVar.i());
            androidx.compose.ui.semantics.h0.a2(k0Var, aVar.j());
        }
        androidx.compose.ui.semantics.h0.k2(k0Var, null, new Function1() { // from class: androidx.compose.foundation.text.modifiers.y
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) throws Throwable {
                b0.jc(this.f14993a, (androidx.compose.ui.text.f) obj);
                return Boolean.TRUE;
            }
        }, 1, null);
        androidx.compose.ui.semantics.h0.q2(k0Var, null, new Function1() { // from class: androidx.compose.foundation.text.modifiers.z
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(b0.nc(this.f14994a, ((Boolean) obj).booleanValue()));
            }
        }, 1, null);
        androidx.compose.ui.semantics.h0.f(k0Var, null, new Function0() { // from class: androidx.compose.foundation.text.modifiers.a0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() throws Throwable {
                b0.ic(this.f14813a);
                return Boolean.TRUE;
            }
        }, 1, null);
        androidx.compose.ui.semantics.h0.r0(k0Var, null, function1, 1, null);
    }

    public final int xc(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return j0(b0Var, a0Var, i10);
    }

    public final int yc(@qd.l androidx.compose.ui.layout.b0 b0Var, @qd.l androidx.compose.ui.layout.a0 a0Var, int i10) {
        return b0(b0Var, a0Var, i10);
    }

    @qd.l
    public final g1 zc(@qd.l h1 h1Var, @qd.l e1 e1Var, long j10) {
        return i(h1Var, e1Var, j10);
    }

    private b0(androidx.compose.ui.text.f fVar, v4 v4Var, y.b bVar, Function1<? super m4, Unit> function1, int i10, boolean z10, int i11, int i12, List<f.e<w0>> list, Function1<? super List<o0.j>, Unit> function12, p pVar, o2 o2Var, m6 m6Var, Function1<? super a, Unit> function13) {
        this.f14820p = fVar;
        this.f14821q = v4Var;
        this.f14822r = bVar;
        this.f14823s = function1;
        this.f14824t = i10;
        this.f14825u = z10;
        this.f14826v = i11;
        this.f14827w = i12;
        this.f14828x = list;
        this.f14829y = function12;
        this.f14830z = pVar;
        this.A = o2Var;
        this.B = m6Var;
        this.C = function13;
    }

    /* JADX INFO: compiled from: TextAnnotatedStringNode.kt */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000e\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J:\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001b\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u001d\u001a\u0004\b\u001f\u0010\f\"\u0004\b \u0010!R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\"\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010%R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010&\u001a\u0004\b'\u0010\u0011\"\u0004\b(\u0010)¨\u0006*"}, d2 = {"Landroidx/compose/foundation/text/modifiers/b0$a;", "", "Landroidx/compose/ui/text/f;", "original", "substitution", "", "isShowingSubstitution", "Landroidx/compose/foundation/text/modifiers/h;", "layoutCache", "<init>", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/f;ZLandroidx/compose/foundation/text/modifiers/h;)V", "a", "()Landroidx/compose/ui/text/f;", "b", "c", "()Z", "d", "()Landroidx/compose/foundation/text/modifiers/h;", "e", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/f;ZLandroidx/compose/foundation/text/modifiers/h;)Landroidx/compose/foundation/text/modifiers/b0$a;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/text/f;", "h", "i", "m", "(Landroidx/compose/ui/text/f;)V", "Z", "j", "l", "(Z)V", "Landroidx/compose/foundation/text/modifiers/h;", "g", "k", "(Landroidx/compose/foundation/text/modifiers/h;)V", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @y0(parameters = 0)
    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final int f14831e = 8;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final androidx.compose.ui.text.f f14832a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private androidx.compose.ui.text.f f14833b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f14834c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.m
        private h f14835d;

        public a(@qd.l androidx.compose.ui.text.f fVar, @qd.l androidx.compose.ui.text.f fVar2, boolean z10, @qd.m h hVar) {
            this.f14832a = fVar;
            this.f14833b = fVar2;
            this.f14834c = z10;
            this.f14835d = hVar;
        }

        public static a f(a aVar, androidx.compose.ui.text.f fVar, androidx.compose.ui.text.f fVar2, boolean z10, h hVar, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                fVar = aVar.f14832a;
            }
            if ((i10 & 2) != 0) {
                fVar2 = aVar.f14833b;
            }
            if ((i10 & 4) != 0) {
                z10 = aVar.f14834c;
            }
            if ((i10 & 8) != 0) {
                hVar = aVar.f14835d;
            }
            aVar.getClass();
            return new a(fVar, fVar2, z10, hVar);
        }

        @qd.l
        public final androidx.compose.ui.text.f a() {
            return this.f14832a;
        }

        @qd.l
        public final androidx.compose.ui.text.f b() {
            return this.f14833b;
        }

        public final boolean c() {
            return this.f14834c;
        }

        @qd.m
        public final h d() {
            return this.f14835d;
        }

        @qd.l
        public final a e(@qd.l androidx.compose.ui.text.f fVar, @qd.l androidx.compose.ui.text.f fVar2, boolean z10, @qd.m h hVar) {
            return new a(fVar, fVar2, z10, hVar);
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.g(this.f14832a, aVar.f14832a) && Intrinsics.g(this.f14833b, aVar.f14833b) && this.f14834c == aVar.f14834c && Intrinsics.g(this.f14835d, aVar.f14835d);
        }

        @qd.m
        public final h g() {
            return this.f14835d;
        }

        @qd.l
        public final androidx.compose.ui.text.f h() {
            return this.f14832a;
        }

        public int hashCode() {
            int iA = y2.a(this.f14834c, (this.f14833b.hashCode() + (this.f14832a.hashCode() * 31)) * 31, 31);
            h hVar = this.f14835d;
            return iA + (hVar == null ? 0 : hVar.hashCode());
        }

        @qd.l
        public final androidx.compose.ui.text.f i() {
            return this.f14833b;
        }

        public final boolean j() {
            return this.f14834c;
        }

        public final void k(@qd.m h hVar) {
            this.f14835d = hVar;
        }

        public final void l(boolean z10) {
            this.f14834c = z10;
        }

        public final void m(@qd.l androidx.compose.ui.text.f fVar) {
            this.f14833b = fVar;
        }

        @qd.l
        public String toString() {
            return "TextSubstitutionValue(original=" + ((Object) this.f14832a) + ", substitution=" + ((Object) this.f14833b) + ", isShowingSubstitution=" + this.f14834c + ", layoutCache=" + this.f14835d + ')';
        }

        public /* synthetic */ a(androidx.compose.ui.text.f fVar, androidx.compose.ui.text.f fVar2, boolean z10, h hVar, int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(fVar, fVar2, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? null : hVar);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public b0(androidx.compose.ui.text.f fVar, v4 v4Var, y.b bVar, Function1 function1, int i10, boolean z10, int i11, int i12, List list, Function1 function12, p pVar, o2 o2Var, m6 m6Var, Function1 function13, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        int i14;
        Function1 function14 = (i13 & 8) != 0 ? null : function1;
        if ((i13 & 16) != 0) {
            androidx.compose.ui.text.style.z.f37097b.getClass();
            i14 = androidx.compose.ui.text.style.z.f37098c;
        } else {
            i14 = i10;
        }
        this(fVar, v4Var, bVar, function14, i14, (i13 & 32) != 0 ? true : z10, (i13 & 64) != 0 ? Integer.MAX_VALUE : i11, (i13 & 128) != 0 ? 1 : i12, (i13 & 256) != 0 ? null : list, (i13 & 512) != 0 ? null : function12, (i13 & 1024) != 0 ? null : pVar, (i13 & 2048) != 0 ? null : o2Var, (i13 & 4096) != 0 ? null : m6Var, (i13 & 8192) != 0 ? null : function13);
    }
}