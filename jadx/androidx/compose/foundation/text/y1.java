package androidx.compose.foundation.text;

import androidx.compose.foundation.text.modifiers.b0;
import androidx.compose.ui.node.g;
import androidx.compose.ui.text.f;
import androidx.compose.ui.text.font.y;
import androidx.profileinstaller.n;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: BasicText.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u0083\u0001\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0099\u0001\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00172\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00190\u00182\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001aw\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u008d\u0001\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00172\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00190\u00182\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0007¢\u0006\u0004\b\u001f\u0010 \u001aa\u0010!\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b!\u0010\"\u001aw\u0010#\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00172\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00190\u0018H\u0007¢\u0006\u0004\b#\u0010$\u001ak\u0010%\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eH\u0007¢\u0006\u0004\b%\u0010&\u001a\u0081\u0001\u0010'\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00172\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0016\b\u0002\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00190\u0018H\u0007¢\u0006\u0004\b'\u0010(\u001a%\u0010-\u001a\u000e\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020,0+2\b\u0010*\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0004\b-\u0010.\u001aG\u00107\u001a\u001e\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u000205\u0012\f\u0012\n\u0012\u0004\u0012\u000206\u0018\u00010204\u0018\u00010/2\f\u00101\u001a\b\u0012\u0004\u0012\u0002000/2\f\u00103\u001a\b\u0012\u0004\u0012\u00020\f02H\u0002¢\u0006\u0004\b7\u00108\u001aÉ\u0001\u0010D\u001a\u00020\u0002*\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010:\u001a\u0002092\u0014\u0010=\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0;\u0018\u00010/2\u001c\u0010?\u001a\u0018\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010>0/\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\b\u0010A\u001a\u0004\u0018\u00010@2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0014\u0010C\u001a\u0010\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\bD\u0010E\u001a·\u0001\u0010G\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00172\u0014\u0010\t\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\u0006\u0010F\u001a\u00020\f2\u0014\b\u0002\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010:\u001a\u0002092\b\u0010A\u001a\u0004\u0018\u00010@2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0014\u0010C\u001a\u0010\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020\b\u0018\u00010\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0003¢\u0006\u0004\bG\u0010H¨\u0006J²\u0006\u000e\u0010I\u001a\u00020\u00178\n@\nX\u008a\u008e\u0002"}, d2 = {"", "text", "Landroidx/compose/ui/g0;", "modifier", "Landroidx/compose/ui/text/v4;", "style", "Lkotlin/Function1;", "Landroidx/compose/ui/text/m4;", "", "onTextLayout", "Landroidx/compose/ui/text/style/z;", "overflow", "", "softWrap", "", "maxLines", "minLines", "Landroidx/compose/ui/graphics/o2;", "color", "Landroidx/compose/foundation/text/m6;", "autoSize", "A", "(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/text/f;", "", "Landroidx/compose/foundation/text/y4;", "inlineContent", "y", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/ui/graphics/o2;Landroidx/compose/foundation/text/m6;Landroidx/compose/runtime/h0;III)V", "C", "(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/graphics/o2;Landroidx/compose/runtime/h0;II)V", "z", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/ui/graphics/o2;Landroidx/compose/runtime/h0;II)V", "x", "(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZILandroidx/compose/runtime/h0;II)V", "v", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZILjava/util/Map;Landroidx/compose/runtime/h0;II)V", "w", "(Ljava/lang/String;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/runtime/h0;II)V", "B", "(Landroidx/compose/ui/text/f;Landroidx/compose/ui/g0;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILjava/util/Map;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/foundation/text/selection/w3;", "selectionRegistrar", "Landroidx/compose/runtime/saveable/d0;", "", "b0", "(Landroidx/compose/foundation/text/selection/w3;)Landroidx/compose/runtime/saveable/d0;", "", "Landroidx/compose/ui/layout/e1;", "measurables", "Lkotlin/Function0;", "shouldMeasureLinks", "Lkotlin/Pair;", "Landroidx/compose/ui/layout/t2;", "Landroidx/compose/ui/unit/r;", "a0", "(Ljava/util/List;Lkotlin/jvm/functions/Function0;)Ljava/util/List;", "Landroidx/compose/ui/text/font/y$b;", "fontFamilyResolver", "Landroidx/compose/ui/text/f$e;", "Landroidx/compose/ui/text/w0;", "placeholders", "Lo0/j;", "onPlaceholderLayout", "Landroidx/compose/foundation/text/modifiers/p;", "selectionController", "Landroidx/compose/foundation/text/modifiers/b0$a;", "onShowTranslation", "e0", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/text/f;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function1;IZIILandroidx/compose/ui/text/font/y$b;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/modifiers/p;Landroidx/compose/ui/graphics/o2;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/m6;)Landroidx/compose/ui/g0;", "hasInlineContent", "Q", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/text/f;Lkotlin/jvm/functions/Function1;ZLjava/util/Map;Landroidx/compose/ui/text/v4;IZIILandroidx/compose/ui/text/font/y$b;Landroidx/compose/foundation/text/modifiers/p;Landroidx/compose/ui/graphics/o2;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/text/m6;Landroidx/compose/runtime/h0;III)V", "displayedText", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBasicText.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicText.kt\nandroidx/compose/foundation/text/BasicTextKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 7 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 8 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,749:1\n75#2:750\n75#2:751\n75#2:764\n75#2:765\n75#2:790\n75#2:791\n75#2:804\n1047#3,6:752\n1047#3,6:758\n1047#3,6:792\n1047#3,6:798\n1047#3,6:829\n1047#3,6:835\n1047#3,6:850\n1047#3,6:856\n1047#3,6:862\n1047#3,6:868\n1047#3,6:874\n1047#3,6:880\n1047#3,6:886\n1047#3,6:892\n1047#3,6:898\n124#4,6:766\n131#4,6:781\n138#4:789\n124#4,6:805\n131#4,6:820\n138#4:828\n81#4,6:904\n88#4,6:919\n96#4:928\n327#5,9:772\n336#5,2:787\n327#5,9:811\n336#5,2:826\n402#5,9:910\n411#5,3:925\n304#6,2:841\n71#6,3:843\n75#6:848\n306#6:849\n1#7:846\n1#7:847\n85#8:929\n117#8,2:930\n*S KotlinDebug\n*F\n+ 1 BasicText.kt\nandroidx/compose/foundation/text/BasicTextKt\n*L\n105#1:750\n108#1:751\n120#1:764\n134#1:765\n203#1:790\n206#1:791\n220#1:804\n110#1:752,6\n113#1:758,6\n208#1:792,6\n211#1:798,6\n254#1:829,6\n270#1:835,6\n651#1:850,6\n658#1:856,6\n660#1:862,6\n671#1:868,6\n676#1:874,6\n695#1:880,6\n714#1:886,6\n718#1:892,6\n719#1:898,6\n155#1:766,6\n155#1:781,6\n155#1:789\n231#1:805,6\n231#1:820,6\n231#1:828\n686#1:904,6\n686#1:919,6\n686#1:928\n155#1:772,9\n155#1:787,2\n231#1:811,9\n231#1:826,2\n686#1:910,9\n686#1:925,3\n553#1:841,2\n553#1:843,3\n553#1:848\n553#1:849\n553#1:847\n254#1:929\n254#1:930,2\n*E\n"})
public final class y1 {
    /* JADX WARN: Removed duplicated region for block: B:110:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:180:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0114 A[PHI: r21
      0x0114: PHI (r21v15 int) = (r21v4 int), (r21v10 int), (r21v11 int) binds: [B:97:0x0112, B:107:0x012f, B:106:0x012c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0117  */
    @androidx.compose.runtime.internal.k0(endOffset = 7495, key = -1040751001, startOffset = 4983)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A(@qd.l final String str, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m Function1<? super androidx.compose.ui.text.m4, Unit> function1, int i10, boolean z10, int i11, int i12, @qd.m androidx.compose.ui.graphics.o2 o2Var, @qd.m m6 m6Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i13, final int i14) {
        int i15;
        androidx.compose.ui.g0 g0Var2;
        int i16;
        androidx.compose.ui.text.v4 v4Var2;
        int i17;
        Function1<? super androidx.compose.ui.text.m4, Unit> function12;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        final boolean z11;
        final int i27;
        final m6 m6Var2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.ui.text.v4 v4Var3;
        final Function1<? super androidx.compose.ui.text.m4, Unit> function13;
        final int i28;
        final int i29;
        final androidx.compose.ui.graphics.o2 o2Var2;
        androidx.compose.runtime.o7 o7VarC0;
        int i30;
        int i31;
        androidx.compose.foundation.text.modifiers.p pVar;
        int i32;
        int i33;
        androidx.compose.ui.text.v4 v4Var4;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.ui.g0 g0VarE0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1040751001);
        if ((i13 & 6) == 0) {
            i15 = (h0VarA0.M(str) ? 4 : 2) | i13;
        } else {
            i15 = i13;
        }
        int i34 = i14 & 2;
        if (i34 != 0) {
            i15 |= 48;
        } else {
            if ((i13 & 48) == 0) {
                g0Var2 = g0Var;
                i15 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i16 = i14 & 4;
            if (i16 == 0) {
                i15 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i13 & androidx.media3.exoplayer.i5.R0) == 0) {
                    v4Var2 = v4Var;
                    i15 |= h0VarA0.M(v4Var2) ? 256 : 128;
                }
                i17 = i14 & 8;
                if (i17 != 0) {
                    i15 |= 3072;
                } else {
                    if ((i13 & 3072) == 0) {
                        function12 = function1;
                        i15 |= h0VarA0.t0(function12) ? 2048 : 1024;
                    }
                    i18 = i14 & 16;
                    if (i18 == 0) {
                        i15 |= 24576;
                    } else {
                        if ((i13 & 24576) == 0) {
                            i19 = i10;
                            i15 |= h0VarA0.T(i19) ? 16384 : 8192;
                        }
                        i20 = i14 & 32;
                        if (i20 != 0) {
                            i15 |= n.c.f61245m;
                        } else if ((i13 & n.c.f61245m) == 0) {
                            i15 |= h0VarA0.P(z10) ? 131072 : 65536;
                        }
                        i21 = i14 & 64;
                        if (i21 != 0) {
                            i15 |= 1572864;
                        } else if ((i13 & 1572864) == 0) {
                            i15 |= h0VarA0.T(i11) ? 1048576 : 524288;
                        }
                        i22 = i14 & 128;
                        if (i22 != 0) {
                            i15 |= 12582912;
                        } else {
                            if ((i13 & 12582912) == 0) {
                                i23 = i22;
                                i15 |= h0VarA0.T(i12) ? 8388608 : 4194304;
                            }
                            i24 = i14 & 256;
                            if (i24 != 0) {
                                if ((i13 & 100663296) == 0) {
                                    i25 = i24;
                                    i15 |= h0VarA0.t0(o2Var) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                                }
                                i26 = i14 & 512;
                                int i35 = 805306368;
                                if (i26 != 0) {
                                    i15 |= i35;
                                } else if ((i13 & 805306368) == 0) {
                                    i35 = (i13 & 1073741824) == 0 ? h0VarA0.M(m6Var) : h0VarA0.t0(m6Var) ? 536870912 : 268435456;
                                    i15 |= i35;
                                }
                                if (h0VarA0.r((i15 & 306783379) != 306783378, i15 & 1)) {
                                    if (i34 != 0) {
                                        g0Var2 = androidx.compose.ui.g0.O;
                                    }
                                    if (i16 != 0) {
                                        androidx.compose.ui.text.v4.f37127d.getClass();
                                        v4Var2 = androidx.compose.ui.text.v4.f37129f;
                                    }
                                    Function1<? super androidx.compose.ui.text.m4, Unit> function14 = i17 != 0 ? null : function12;
                                    if (i18 != 0) {
                                        androidx.compose.ui.text.style.z.f37097b.getClass();
                                        i30 = androidx.compose.ui.text.style.z.f37098c;
                                    } else {
                                        i30 = i19;
                                    }
                                    boolean z12 = i20 != 0 ? true : z10;
                                    int i36 = i21 != 0 ? Integer.MAX_VALUE : i11;
                                    int i37 = i23 != 0 ? 1 : i12;
                                    androidx.compose.ui.graphics.o2 o2Var3 = i25 != 0 ? null : o2Var;
                                    m6 m6Var3 = i26 != 0 ? null : m6Var;
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(-1040751001, i15, -1, "androidx.compose.foundation.text.BasicText (BasicText.kt:102)");
                                    }
                                    q4.h(i37, i36);
                                    final androidx.compose.foundation.text.selection.w3 w3Var = (androidx.compose.foundation.text.selection.w3) h0VarA0.f0(androidx.compose.foundation.text.selection.e4.c());
                                    if (w3Var != null) {
                                        h0VarA0.N(356423075);
                                        long jA = ((androidx.compose.foundation.text.selection.v5) h0VarA0.f0(androidx.compose.foundation.text.selection.x5.c())).a();
                                        Object[] objArr = {w3Var};
                                        androidx.compose.runtime.saveable.d0<Long, Long> d0VarB0 = b0(w3Var);
                                        boolean zT0 = h0VarA0.t0(w3Var);
                                        Object objR0 = h0VarA0.r0();
                                        if (zT0 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                            objR0 = new Function0() { // from class: androidx.compose.foundation.text.r1
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return Long.valueOf(w3Var.e());
                                                }
                                            };
                                            h0VarA0.h0(objR0);
                                        }
                                        Number number = (Number) androidx.compose.runtime.saveable.j.l(objArr, d0VarB0, (Function0) objR0, h0VarA0, 0);
                                        i31 = i15;
                                        long jLongValue = number.longValue();
                                        boolean zU = h0VarA0.U(jLongValue) | h0VarA0.M(w3Var) | h0VarA0.U(jA);
                                        Object objR02 = h0VarA0.r0();
                                        if (zU || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                            objR02 = new androidx.compose.foundation.text.modifiers.p(jLongValue, w3Var, jA, null, 8, null);
                                            h0VarA0.h0(objR02);
                                        }
                                        h0VarA0.J();
                                        pVar = (androidx.compose.foundation.text.modifiers.p) objR02;
                                    } else {
                                        i31 = i15;
                                        h0VarA0.N(356914239);
                                        h0VarA0.J();
                                        pVar = null;
                                    }
                                    y.b bVar = (y.b) h0VarA0.f0(androidx.compose.ui.platform.o1.o());
                                    c2.e(str, v4Var2, bVar, h0VarA0, (i31 & 14) | ((i31 >> 3) & org.objectweb.asm.w.Y1));
                                    if (pVar == null && function14 == null && m6Var3 == null) {
                                        h0VarA0.N(357875859);
                                        h0VarA0.J();
                                        int i38 = i36;
                                        int i39 = i37;
                                        androidx.compose.ui.text.v4 v4Var5 = v4Var2;
                                        v4Var4 = v4Var5;
                                        i32 = i38;
                                        i33 = i39;
                                        g0VarE0 = g0Var2.w3(new androidx.compose.foundation.text.modifiers.e0(str, v4Var5, bVar, i30, z12, i38, i39, o2Var3, null));
                                        g0Var4 = g0Var2;
                                    } else {
                                        i32 = i36;
                                        i33 = i37;
                                        v4Var4 = v4Var2;
                                        h0VarA0.N(357232113);
                                        g0Var4 = g0Var2;
                                        g0VarE0 = e0(g0Var4, new androidx.compose.ui.text.f(str, null, 2, null), v4Var4, function14, i30, z12, i32, i33, (y.b) h0VarA0.f0(androidx.compose.ui.platform.o1.o()), null, null, pVar, o2Var3, null, m6Var3);
                                        h0VarA0.J();
                                    }
                                    l4 l4Var = l4.f14736a;
                                    int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
                                    androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarE0);
                                    androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                                    g.a aVar = androidx.compose.ui.node.g.S;
                                    Function0<androidx.compose.ui.node.g> function0B = aVar.b();
                                    if (h0VarA0.b0() == null) {
                                        androidx.compose.runtime.a0.r();
                                        throw null;
                                    }
                                    h0VarA0.A();
                                    if (h0VarA0.Y()) {
                                        h0VarA0.z0(function0B);
                                    } else {
                                        h0VarA0.v();
                                    }
                                    androidx.compose.runtime.q9.o(h0VarA0, l4Var, aVar.f());
                                    androidx.compose.runtime.q9.o(h0VarA0, z0VarU, aVar.h());
                                    androidx.compose.runtime.q9.l(h0VarA0, aVar.a());
                                    androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar.g());
                                    androidx.compose.runtime.q9.o(h0VarA0, Integer.valueOf(iHashCode), aVar.c());
                                    h0VarA0.y();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    h0Var2 = h0VarA0;
                                    g0Var3 = g0Var4;
                                    v4Var3 = v4Var4;
                                    function13 = function14;
                                    i28 = i30;
                                    z11 = z12;
                                    i29 = i32;
                                    i27 = i33;
                                    o2Var2 = o2Var3;
                                    m6Var2 = m6Var3;
                                } else {
                                    h0VarA0.E();
                                    z11 = z10;
                                    i27 = i12;
                                    m6Var2 = m6Var;
                                    h0Var2 = h0VarA0;
                                    g0Var3 = g0Var2;
                                    v4Var3 = v4Var2;
                                    function13 = function12;
                                    i28 = i19;
                                    i29 = i11;
                                    o2Var2 = o2Var;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.s1
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return y1.M(str, g0Var3, v4Var3, function13, i28, z11, i29, i27, o2Var2, m6Var2, i13, i14, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i15 |= 100663296;
                            i25 = i24;
                            i26 = i14 & 512;
                            int i352 = 805306368;
                            if (i26 != 0) {
                            }
                            if (h0VarA0.r((i15 & 306783379) != 306783378, i15 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        i23 = i22;
                        i24 = i14 & 256;
                        if (i24 != 0) {
                        }
                        i25 = i24;
                        i26 = i14 & 512;
                        int i3522 = 805306368;
                        if (i26 != 0) {
                        }
                        if (h0VarA0.r((i15 & 306783379) != 306783378, i15 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    i19 = i10;
                    i20 = i14 & 32;
                    if (i20 != 0) {
                    }
                    i21 = i14 & 64;
                    if (i21 != 0) {
                    }
                    i22 = i14 & 128;
                    if (i22 != 0) {
                    }
                    i23 = i22;
                    i24 = i14 & 256;
                    if (i24 != 0) {
                    }
                    i25 = i24;
                    i26 = i14 & 512;
                    int i35222 = 805306368;
                    if (i26 != 0) {
                    }
                    if (h0VarA0.r((i15 & 306783379) != 306783378, i15 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function12 = function1;
                i18 = i14 & 16;
                if (i18 == 0) {
                }
                i19 = i10;
                i20 = i14 & 32;
                if (i20 != 0) {
                }
                i21 = i14 & 64;
                if (i21 != 0) {
                }
                i22 = i14 & 128;
                if (i22 != 0) {
                }
                i23 = i22;
                i24 = i14 & 256;
                if (i24 != 0) {
                }
                i25 = i24;
                i26 = i14 & 512;
                int i352222 = 805306368;
                if (i26 != 0) {
                }
                if (h0VarA0.r((i15 & 306783379) != 306783378, i15 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            v4Var2 = v4Var;
            i17 = i14 & 8;
            if (i17 != 0) {
            }
            function12 = function1;
            i18 = i14 & 16;
            if (i18 == 0) {
            }
            i19 = i10;
            i20 = i14 & 32;
            if (i20 != 0) {
            }
            i21 = i14 & 64;
            if (i21 != 0) {
            }
            i22 = i14 & 128;
            if (i22 != 0) {
            }
            i23 = i22;
            i24 = i14 & 256;
            if (i24 != 0) {
            }
            i25 = i24;
            i26 = i14 & 512;
            int i3522222 = 805306368;
            if (i26 != 0) {
            }
            if (h0VarA0.r((i15 & 306783379) != 306783378, i15 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i16 = i14 & 4;
        if (i16 == 0) {
        }
        v4Var2 = v4Var;
        i17 = i14 & 8;
        if (i17 != 0) {
        }
        function12 = function1;
        i18 = i14 & 16;
        if (i18 == 0) {
        }
        i19 = i10;
        i20 = i14 & 32;
        if (i20 != 0) {
        }
        i21 = i14 & 64;
        if (i21 != 0) {
        }
        i22 = i14 & 128;
        if (i22 != 0) {
        }
        i23 = i22;
        i24 = i14 & 256;
        if (i24 != 0) {
        }
        i25 = i24;
        i26 = i14 & 512;
        int i35222222 = 805306368;
        if (i26 != 0) {
        }
        if (h0VarA0.r((i15 & 306783379) != 306783378, i15 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0117  */
    @androidx.compose.runtime.internal.k0(endOffset = 20521, key = 851408699, startOffset = 19860)
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compat")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void B(final androidx.compose.ui.text.f fVar, androidx.compose.ui.g0 g0Var, androidx.compose.ui.text.v4 v4Var, Function1 function1, int i10, boolean z10, int i11, int i12, Map map, androidx.compose.runtime.h0 h0Var, final int i13, final int i14) {
        int i15;
        androidx.compose.ui.g0 g0Var2;
        int i16;
        androidx.compose.ui.text.v4 v4Var2;
        int i17;
        Function1 function12;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        androidx.compose.runtime.h0 h0Var2;
        final int i25;
        final int i26;
        final Map map2;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.ui.text.v4 v4Var3;
        final Function1 function13;
        final boolean z11;
        final int i27;
        androidx.compose.runtime.o7 o7VarC0;
        int i28;
        androidx.compose.ui.text.v4 v4Var4;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(851408699);
        if ((i13 & 6) == 0) {
            i15 = (h0VarA0.M(fVar) ? 4 : 2) | i13;
        } else {
            i15 = i13;
        }
        int i35 = i14 & 2;
        if (i35 != 0) {
            i15 |= 48;
        } else {
            if ((i13 & 48) == 0) {
                g0Var2 = g0Var;
                i15 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i16 = i14 & 4;
            if (i16 == 0) {
                i15 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i13 & androidx.media3.exoplayer.i5.R0) == 0) {
                    v4Var2 = v4Var;
                    i15 |= h0VarA0.M(v4Var2) ? 256 : 128;
                }
                i17 = i14 & 8;
                if (i17 != 0) {
                    i15 |= 3072;
                } else {
                    if ((i13 & 3072) == 0) {
                        function12 = function1;
                        i15 |= h0VarA0.t0(function12) ? 2048 : 1024;
                    }
                    i18 = i14 & 16;
                    if (i18 == 0) {
                        i15 |= 24576;
                    } else {
                        if ((i13 & 24576) == 0) {
                            i15 |= h0VarA0.T(i10) ? 16384 : 8192;
                        }
                        i19 = i14 & 32;
                        if (i19 != 0) {
                            i15 |= n.c.f61245m;
                        } else {
                            if ((196608 & i13) == 0) {
                                i15 |= h0VarA0.P(z10) ? 131072 : 65536;
                            }
                            i20 = i14 & 64;
                            if (i20 == 0) {
                                i15 |= 1572864;
                            } else if ((i13 & 1572864) == 0) {
                                i15 |= h0VarA0.T(i11) ? 1048576 : 524288;
                            }
                            i21 = i14 & 128;
                            if (i21 == 0) {
                                i15 |= 12582912;
                            } else {
                                if ((i13 & 12582912) == 0) {
                                    i22 = i21;
                                    i15 |= h0VarA0.T(i12) ? 8388608 : 4194304;
                                }
                                i23 = i14 & 256;
                                if (i23 == 0) {
                                    if ((i13 & 100663296) == 0) {
                                        i24 = i23;
                                        i15 |= h0VarA0.t0(map) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                                    }
                                    if (h0VarA0.r((i15 & 38347923) == 38347922, i15 & 1)) {
                                        h0Var2 = h0VarA0;
                                        h0Var2.E();
                                        i25 = i10;
                                        i26 = i11;
                                        map2 = map;
                                        g0Var3 = g0Var2;
                                        v4Var3 = v4Var2;
                                        function13 = function12;
                                        z11 = z10;
                                        i27 = i12;
                                    } else {
                                        androidx.compose.ui.g0 g0Var4 = i35 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                        if (i16 != 0) {
                                            androidx.compose.ui.text.v4.f37127d.getClass();
                                            v4Var4 = androidx.compose.ui.text.v4.f37129f;
                                            i28 = i19;
                                        } else {
                                            i28 = i19;
                                            v4Var4 = v4Var2;
                                        }
                                        Function1 function14 = i17 != 0 ? null : function12;
                                        if (i18 != 0) {
                                            androidx.compose.ui.text.style.z.f37097b.getClass();
                                            i30 = androidx.compose.ui.text.style.z.f37098c;
                                            i29 = i20;
                                        } else {
                                            i29 = i20;
                                            i30 = i10;
                                        }
                                        boolean z12 = i28 != 0 ? true : z10;
                                        if (i29 != 0) {
                                            int i36 = i22;
                                            i32 = Integer.MAX_VALUE;
                                            i31 = i36;
                                        } else {
                                            i31 = i22;
                                            i32 = i11;
                                        }
                                        if (i31 != 0) {
                                            i33 = i24;
                                            i34 = 1;
                                        } else {
                                            i33 = i24;
                                            i34 = i12;
                                        }
                                        Map mapZ = i33 != 0 ? MapsKt.z() : map;
                                        if (androidx.compose.runtime.j0.G()) {
                                            androidx.compose.runtime.j0.Q(851408699, i15, -1, "androidx.compose.foundation.text.BasicText (BasicText.kt:448)");
                                        }
                                        h0Var2 = h0VarA0;
                                        y(fVar, g0Var4, v4Var4, function14, i30, z12, i32, i34, mapZ, null, null, h0Var2, i15 & 268435454, 0, 1536);
                                        if (androidx.compose.runtime.j0.G()) {
                                            androidx.compose.runtime.j0.P();
                                        }
                                        g0Var3 = g0Var4;
                                        v4Var3 = v4Var4;
                                        function13 = function14;
                                        i25 = i30;
                                        z11 = z12;
                                        i26 = i32;
                                        i27 = i34;
                                        map2 = mapZ;
                                    }
                                    o7VarC0 = h0Var2.c0();
                                    if (o7VarC0 == null) {
                                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.q1
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj, Object obj2) {
                                                return y1.P(fVar, g0Var3, v4Var3, function13, i25, z11, i26, i27, map2, i13, i14, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                            }
                                        });
                                        return;
                                    }
                                    return;
                                }
                                i15 |= 100663296;
                                i24 = i23;
                                if (h0VarA0.r((i15 & 38347923) == 38347922, i15 & 1)) {
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 == null) {
                                }
                            }
                            i22 = i21;
                            i23 = i14 & 256;
                            if (i23 == 0) {
                            }
                            i24 = i23;
                            if (h0VarA0.r((i15 & 38347923) == 38347922, i15 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                            }
                        }
                        i20 = i14 & 64;
                        if (i20 == 0) {
                        }
                        i21 = i14 & 128;
                        if (i21 == 0) {
                        }
                        i22 = i21;
                        i23 = i14 & 256;
                        if (i23 == 0) {
                        }
                        i24 = i23;
                        if (h0VarA0.r((i15 & 38347923) == 38347922, i15 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i19 = i14 & 32;
                    if (i19 != 0) {
                    }
                    i20 = i14 & 64;
                    if (i20 == 0) {
                    }
                    i21 = i14 & 128;
                    if (i21 == 0) {
                    }
                    i22 = i21;
                    i23 = i14 & 256;
                    if (i23 == 0) {
                    }
                    i24 = i23;
                    if (h0VarA0.r((i15 & 38347923) == 38347922, i15 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                function12 = function1;
                i18 = i14 & 16;
                if (i18 == 0) {
                }
                i19 = i14 & 32;
                if (i19 != 0) {
                }
                i20 = i14 & 64;
                if (i20 == 0) {
                }
                i21 = i14 & 128;
                if (i21 == 0) {
                }
                i22 = i21;
                i23 = i14 & 256;
                if (i23 == 0) {
                }
                i24 = i23;
                if (h0VarA0.r((i15 & 38347923) == 38347922, i15 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            v4Var2 = v4Var;
            i17 = i14 & 8;
            if (i17 != 0) {
            }
            function12 = function1;
            i18 = i14 & 16;
            if (i18 == 0) {
            }
            i19 = i14 & 32;
            if (i19 != 0) {
            }
            i20 = i14 & 64;
            if (i20 == 0) {
            }
            i21 = i14 & 128;
            if (i21 == 0) {
            }
            i22 = i21;
            i23 = i14 & 256;
            if (i23 == 0) {
            }
            i24 = i23;
            if (h0VarA0.r((i15 & 38347923) == 38347922, i15 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i16 = i14 & 4;
        if (i16 == 0) {
        }
        v4Var2 = v4Var;
        i17 = i14 & 8;
        if (i17 != 0) {
        }
        function12 = function1;
        i18 = i14 & 16;
        if (i18 == 0) {
        }
        i19 = i14 & 32;
        if (i19 != 0) {
        }
        i20 = i14 & 64;
        if (i20 == 0) {
        }
        i21 = i14 & 128;
        if (i21 == 0) {
        }
        i22 = i21;
        i23 = i14 & 256;
        if (i23 == 0) {
        }
        i24 = i23;
        if (h0VarA0.r((i15 & 38347923) == 38347922, i15 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:141:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0117  */
    @androidx.compose.runtime.internal.k0(endOffset = 15414, key = -1186827822, startOffset = 14975)
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void C(final String str, androidx.compose.ui.g0 g0Var, androidx.compose.ui.text.v4 v4Var, Function1 function1, int i10, boolean z10, int i11, int i12, androidx.compose.ui.graphics.o2 o2Var, androidx.compose.runtime.h0 h0Var, final int i13, final int i14) {
        int i15;
        androidx.compose.ui.g0 g0Var2;
        int i16;
        androidx.compose.ui.text.v4 v4Var2;
        int i17;
        Function1 function12;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        androidx.compose.runtime.h0 h0Var2;
        final int i25;
        final int i26;
        final androidx.compose.ui.graphics.o2 o2Var2;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.ui.text.v4 v4Var3;
        final Function1 function13;
        final boolean z11;
        final int i27;
        androidx.compose.runtime.o7 o7VarC0;
        int i28;
        androidx.compose.ui.text.v4 v4Var4;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1186827822);
        if ((i13 & 6) == 0) {
            i15 = (h0VarA0.M(str) ? 4 : 2) | i13;
        } else {
            i15 = i13;
        }
        int i35 = i14 & 2;
        if (i35 != 0) {
            i15 |= 48;
        } else {
            if ((i13 & 48) == 0) {
                g0Var2 = g0Var;
                i15 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i16 = i14 & 4;
            if (i16 == 0) {
                i15 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i13 & androidx.media3.exoplayer.i5.R0) == 0) {
                    v4Var2 = v4Var;
                    i15 |= h0VarA0.M(v4Var2) ? 256 : 128;
                }
                i17 = i14 & 8;
                if (i17 != 0) {
                    i15 |= 3072;
                } else {
                    if ((i13 & 3072) == 0) {
                        function12 = function1;
                        i15 |= h0VarA0.t0(function12) ? 2048 : 1024;
                    }
                    i18 = i14 & 16;
                    if (i18 == 0) {
                        i15 |= 24576;
                    } else {
                        if ((i13 & 24576) == 0) {
                            i15 |= h0VarA0.T(i10) ? 16384 : 8192;
                        }
                        i19 = i14 & 32;
                        if (i19 != 0) {
                            i15 |= n.c.f61245m;
                        } else {
                            if ((196608 & i13) == 0) {
                                i15 |= h0VarA0.P(z10) ? 131072 : 65536;
                            }
                            i20 = i14 & 64;
                            if (i20 == 0) {
                                i15 |= 1572864;
                            } else if ((i13 & 1572864) == 0) {
                                i15 |= h0VarA0.T(i11) ? 1048576 : 524288;
                            }
                            i21 = i14 & 128;
                            if (i21 == 0) {
                                i15 |= 12582912;
                            } else {
                                if ((i13 & 12582912) == 0) {
                                    i22 = i21;
                                    i15 |= h0VarA0.T(i12) ? 8388608 : 4194304;
                                }
                                i23 = i14 & 256;
                                if (i23 == 0) {
                                    if ((i13 & 100663296) == 0) {
                                        i24 = i23;
                                        i15 |= h0VarA0.t0(o2Var) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                                    }
                                    if (h0VarA0.r((i15 & 38347923) == 38347922, i15 & 1)) {
                                        h0Var2 = h0VarA0;
                                        h0Var2.E();
                                        i25 = i10;
                                        i26 = i11;
                                        o2Var2 = o2Var;
                                        g0Var3 = g0Var2;
                                        v4Var3 = v4Var2;
                                        function13 = function12;
                                        z11 = z10;
                                        i27 = i12;
                                    } else {
                                        androidx.compose.ui.g0 g0Var4 = i35 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                        if (i16 != 0) {
                                            androidx.compose.ui.text.v4.f37127d.getClass();
                                            v4Var4 = androidx.compose.ui.text.v4.f37129f;
                                            i28 = i19;
                                        } else {
                                            i28 = i19;
                                            v4Var4 = v4Var2;
                                        }
                                        Function1 function14 = i17 != 0 ? null : function12;
                                        if (i18 != 0) {
                                            androidx.compose.ui.text.style.z.f37097b.getClass();
                                            i30 = androidx.compose.ui.text.style.z.f37098c;
                                            i29 = i20;
                                        } else {
                                            i29 = i20;
                                            i30 = i10;
                                        }
                                        boolean z12 = i28 != 0 ? true : z10;
                                        if (i29 != 0) {
                                            int i36 = i22;
                                            i32 = Integer.MAX_VALUE;
                                            i31 = i36;
                                        } else {
                                            i31 = i22;
                                            i32 = i11;
                                        }
                                        if (i31 != 0) {
                                            i33 = i24;
                                            i34 = 1;
                                        } else {
                                            i33 = i24;
                                            i34 = i12;
                                        }
                                        androidx.compose.ui.graphics.o2 o2Var3 = i33 != 0 ? null : o2Var;
                                        if (androidx.compose.runtime.j0.G()) {
                                            androidx.compose.runtime.j0.Q(-1186827822, i15, -1, "androidx.compose.foundation.text.BasicText (BasicText.kt:317)");
                                        }
                                        h0Var2 = h0VarA0;
                                        A(str, g0Var4, v4Var4, function14, i30, z12, i32, i34, o2Var3, null, h0Var2, i15 & 268435454, 512);
                                        if (androidx.compose.runtime.j0.G()) {
                                            androidx.compose.runtime.j0.P();
                                        }
                                        g0Var3 = g0Var4;
                                        v4Var3 = v4Var4;
                                        function13 = function14;
                                        i25 = i30;
                                        z11 = z12;
                                        i26 = i32;
                                        i27 = i34;
                                        o2Var2 = o2Var3;
                                    }
                                    o7VarC0 = h0Var2.c0();
                                    if (o7VarC0 == null) {
                                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.t1
                                            @Override // kotlin.jvm.functions.Function2
                                            public final Object invoke(Object obj, Object obj2) {
                                                return y1.O(str, g0Var3, v4Var3, function13, i25, z11, i26, i27, o2Var2, i13, i14, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                            }
                                        });
                                        return;
                                    }
                                    return;
                                }
                                i15 |= 100663296;
                                i24 = i23;
                                if (h0VarA0.r((i15 & 38347923) == 38347922, i15 & 1)) {
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 == null) {
                                }
                            }
                            i22 = i21;
                            i23 = i14 & 256;
                            if (i23 == 0) {
                            }
                            i24 = i23;
                            if (h0VarA0.r((i15 & 38347923) == 38347922, i15 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                            }
                        }
                        i20 = i14 & 64;
                        if (i20 == 0) {
                        }
                        i21 = i14 & 128;
                        if (i21 == 0) {
                        }
                        i22 = i21;
                        i23 = i14 & 256;
                        if (i23 == 0) {
                        }
                        i24 = i23;
                        if (h0VarA0.r((i15 & 38347923) == 38347922, i15 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i19 = i14 & 32;
                    if (i19 != 0) {
                    }
                    i20 = i14 & 64;
                    if (i20 == 0) {
                    }
                    i21 = i14 & 128;
                    if (i21 == 0) {
                    }
                    i22 = i21;
                    i23 = i14 & 256;
                    if (i23 == 0) {
                    }
                    i24 = i23;
                    if (h0VarA0.r((i15 & 38347923) == 38347922, i15 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                function12 = function1;
                i18 = i14 & 16;
                if (i18 == 0) {
                }
                i19 = i14 & 32;
                if (i19 != 0) {
                }
                i20 = i14 & 64;
                if (i20 == 0) {
                }
                i21 = i14 & 128;
                if (i21 == 0) {
                }
                i22 = i21;
                i23 = i14 & 256;
                if (i23 == 0) {
                }
                i24 = i23;
                if (h0VarA0.r((i15 & 38347923) == 38347922, i15 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            v4Var2 = v4Var;
            i17 = i14 & 8;
            if (i17 != 0) {
            }
            function12 = function1;
            i18 = i14 & 16;
            if (i18 == 0) {
            }
            i19 = i14 & 32;
            if (i19 != 0) {
            }
            i20 = i14 & 64;
            if (i20 == 0) {
            }
            i21 = i14 & 128;
            if (i21 == 0) {
            }
            i22 = i21;
            i23 = i14 & 256;
            if (i23 == 0) {
            }
            i24 = i23;
            if (h0VarA0.r((i15 & 38347923) == 38347922, i15 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i16 = i14 & 4;
        if (i16 == 0) {
        }
        v4Var2 = v4Var;
        i17 = i14 & 8;
        if (i17 != 0) {
        }
        function12 = function1;
        i18 = i14 & 16;
        if (i18 == 0) {
        }
        i19 = i14 & 32;
        if (i19 != 0) {
        }
        i20 = i14 & 64;
        if (i20 == 0) {
        }
        i21 = i14 & 128;
        if (i21 == 0) {
        }
        i22 = i21;
        i23 = i14 & 256;
        if (i23 == 0) {
        }
        i24 = i23;
        if (h0VarA0.r((i15 & 38347923) == 38347922, i15 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit D(androidx.compose.ui.text.f fVar, androidx.compose.ui.g0 g0Var, androidx.compose.ui.text.v4 v4Var, Function1 function1, int i10, boolean z10, int i11, Map map, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        v(fVar, g0Var, v4Var, function1, i10, z10, i11, map, h0Var, androidx.compose.runtime.n6.a(i12 | 1), i13);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E(String str, androidx.compose.ui.g0 g0Var, androidx.compose.ui.text.v4 v4Var, Function1 function1, int i10, boolean z10, int i11, int i12, int i13, int i14, androidx.compose.runtime.h0 h0Var, int i15) {
        w(str, g0Var, v4Var, function1, i10, z10, i11, i12, h0Var, androidx.compose.runtime.n6.a(i13 | 1), i14);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F(String str, androidx.compose.ui.g0 g0Var, androidx.compose.ui.text.v4 v4Var, Function1 function1, int i10, boolean z10, int i11, int i12, int i13, androidx.compose.runtime.h0 h0Var, int i14) {
        x(str, g0Var, v4Var, function1, i10, z10, i11, h0Var, androidx.compose.runtime.n6.a(i12 | 1), i13);
        return Unit.f107790a;
    }

    private static final long G(androidx.compose.foundation.text.selection.w3 w3Var) {
        return w3Var.e();
    }

    private static final androidx.compose.ui.text.f H(androidx.compose.runtime.e5<androidx.compose.ui.text.f> e5Var) {
        return e5Var.getValue();
    }

    private static final void I(androidx.compose.runtime.e5<androidx.compose.ui.text.f> e5Var, androidx.compose.ui.text.f fVar) {
        e5Var.setValue(fVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit J(androidx.compose.runtime.e5 e5Var, b0.a aVar) {
        e5Var.setValue(aVar.j() ? aVar.i() : aVar.h());
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K(androidx.compose.ui.text.f fVar, androidx.compose.ui.g0 g0Var, androidx.compose.ui.text.v4 v4Var, Function1 function1, int i10, boolean z10, int i11, int i12, Map map, androidx.compose.ui.graphics.o2 o2Var, m6 m6Var, int i13, int i14, int i15, androidx.compose.runtime.h0 h0Var, int i16) {
        y(fVar, g0Var, v4Var, function1, i10, z10, i11, i12, map, o2Var, m6Var, h0Var, androidx.compose.runtime.n6.a(i13 | 1), androidx.compose.runtime.n6.a(i14), i15);
        return Unit.f107790a;
    }

    private static final long L(androidx.compose.foundation.text.selection.w3 w3Var) {
        return w3Var.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit M(String str, androidx.compose.ui.g0 g0Var, androidx.compose.ui.text.v4 v4Var, Function1 function1, int i10, boolean z10, int i11, int i12, androidx.compose.ui.graphics.o2 o2Var, m6 m6Var, int i13, int i14, androidx.compose.runtime.h0 h0Var, int i15) {
        A(str, g0Var, v4Var, function1, i10, z10, i11, i12, o2Var, m6Var, h0Var, androidx.compose.runtime.n6.a(i13 | 1), i14);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit N(androidx.compose.ui.text.f fVar, androidx.compose.ui.g0 g0Var, androidx.compose.ui.text.v4 v4Var, Function1 function1, int i10, boolean z10, int i11, int i12, Map map, androidx.compose.ui.graphics.o2 o2Var, int i13, int i14, androidx.compose.runtime.h0 h0Var, int i15) {
        z(fVar, g0Var, v4Var, function1, i10, z10, i11, i12, map, o2Var, h0Var, androidx.compose.runtime.n6.a(i13 | 1), i14);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit O(String str, androidx.compose.ui.g0 g0Var, androidx.compose.ui.text.v4 v4Var, Function1 function1, int i10, boolean z10, int i11, int i12, androidx.compose.ui.graphics.o2 o2Var, int i13, int i14, androidx.compose.runtime.h0 h0Var, int i15) {
        C(str, g0Var, v4Var, function1, i10, z10, i11, i12, o2Var, h0Var, androidx.compose.runtime.n6.a(i13 | 1), i14);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit P(androidx.compose.ui.text.f fVar, androidx.compose.ui.g0 g0Var, androidx.compose.ui.text.v4 v4Var, Function1 function1, int i10, boolean z10, int i11, int i12, Map map, int i13, int i14, androidx.compose.runtime.h0 h0Var, int i15) {
        B(fVar, g0Var, v4Var, function1, i10, z10, i11, i12, map, h0Var, androidx.compose.runtime.n6.a(i13 | 1), i14);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:240:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0121  */
    @androidx.compose.runtime.internal.k0(endOffset = 29875, key = -2118572703, startOffset = 26702)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void Q(final androidx.compose.ui.g0 g0Var, final androidx.compose.ui.text.f fVar, final Function1<? super androidx.compose.ui.text.m4, Unit> function1, final boolean z10, Map<String, y4> map, final androidx.compose.ui.text.v4 v4Var, final int i10, final boolean z11, final int i11, final int i12, final y.b bVar, final androidx.compose.foundation.text.modifiers.p pVar, final androidx.compose.ui.graphics.o2 o2Var, final Function1<? super b0.a, Unit> function12, final m6 m6Var, androidx.compose.runtime.h0 h0Var, final int i13, final int i14, final int i15) {
        int i16;
        int i17;
        int i18;
        final Map<String, y4> map2;
        androidx.compose.runtime.o7 o7VarC0;
        final g9 g9Var;
        Function0 function0;
        List<f.e<Function3<String, androidx.compose.runtime.h0, Integer, Unit>>> list;
        int i19;
        final androidx.compose.runtime.e5 e5Var;
        int i20;
        Function1 function13;
        androidx.compose.ui.layout.f1 j9Var;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-2118572703);
        if ((i13 & 6) == 0) {
            i16 = (h0VarA0.M(g0Var) ? 4 : 2) | i13;
        } else {
            i16 = i13;
        }
        if ((i13 & 48) == 0) {
            i16 |= h0VarA0.M(fVar) ? 32 : 16;
        }
        if ((i13 & androidx.media3.exoplayer.i5.R0) == 0) {
            i16 |= h0VarA0.t0(function1) ? 256 : 128;
        }
        if ((i13 & 3072) == 0) {
            i16 |= h0VarA0.P(z10) ? 2048 : 1024;
        }
        int i21 = i15 & 16;
        if (i21 == 0) {
            if ((i13 & 24576) == 0) {
                i16 |= h0VarA0.t0(map) ? 16384 : 8192;
            }
            if ((i13 & n.c.f61245m) == 0) {
                i16 |= h0VarA0.M(v4Var) ? 131072 : 65536;
            }
            if ((i13 & 1572864) == 0) {
                i16 |= h0VarA0.T(i10) ? 1048576 : 524288;
            }
            if ((i13 & 12582912) == 0) {
                i16 |= h0VarA0.P(z11) ? 8388608 : 4194304;
            }
            if ((i13 & 100663296) == 0) {
                i16 |= h0VarA0.T(i11) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
            }
            if ((i13 & 805306368) == 0) {
                i16 |= h0VarA0.T(i12) ? 536870912 : 268435456;
            }
            if ((i14 & 6) != 0) {
                i17 = i14 | (h0VarA0.t0(bVar) ? 4 : 2);
            } else {
                i17 = i14;
            }
            if ((i14 & 48) == 0) {
                i17 |= h0VarA0.t0(pVar) ? 32 : 16;
            }
            if ((i14 & androidx.media3.exoplayer.i5.R0) == 0) {
                i17 |= h0VarA0.t0(o2Var) ? 256 : 128;
            }
            if ((i14 & 3072) == 0) {
                i17 |= h0VarA0.t0(function12) ? 2048 : 1024;
            }
            if ((i14 & 24576) == 0) {
                i17 |= (32768 & i14) == 0 ? h0VarA0.M(m6Var) : h0VarA0.t0(m6Var) ? 16384 : 8192;
            }
            i18 = i17;
            if (h0VarA0.r((i16 & 306783379) == 306783378 || (i18 & 9363) != 9362, i16 & 1)) {
                h0VarA0.E();
                map2 = map;
            } else {
                Map<String, y4> mapZ = i21 != 0 ? MapsKt.z() : map;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(-2118572703, i16, i18, "androidx.compose.foundation.text.LayoutWithLinksAndInlineContent (BasicText.kt:646)");
                }
                if (androidx.compose.foundation.text.modifiers.c0.a(fVar)) {
                    h0VarA0.N(145641571);
                    boolean z12 = (i16 & org.objectweb.asm.w.Y1) == 32;
                    Object objR0 = h0VarA0.r0();
                    if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR0 = new g9(fVar);
                        h0VarA0.h0(objR0);
                    }
                    g9Var = (g9) objR0;
                    h0VarA0.J();
                } else {
                    h0VarA0.N(145707228);
                    h0VarA0.J();
                    g9Var = null;
                }
                if (fVar.q(0, fVar.length())) {
                    h0VarA0.N(145905443);
                    boolean zM = ((i16 & org.objectweb.asm.w.Y1) == 32) | h0VarA0.M(g9Var);
                    Object objR02 = h0VarA0.r0();
                    if (zM || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR02 = new Function0() { // from class: androidx.compose.foundation.text.f1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return y1.R(g9Var, fVar);
                            }
                        };
                        h0VarA0.h0(objR02);
                    }
                    function0 = (Function0) objR02;
                    h0VarA0.J();
                } else {
                    h0VarA0.N(146002721);
                    boolean z13 = (i16 & org.objectweb.asm.w.Y1) == 32;
                    Object objR03 = h0VarA0.r0();
                    if (z13 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR03 = new Function0() { // from class: androidx.compose.foundation.text.g1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return fVar;
                            }
                        };
                        h0VarA0.h0(objR03);
                    }
                    function0 = (Function0) objR03;
                    h0VarA0.J();
                }
                Pair<List<f.e<androidx.compose.ui.text.w0>>, List<f.e<Function3<String, androidx.compose.runtime.h0, Integer, Unit>>>> pairE = z10 ? j.e(fVar, mapZ) : new Pair<>(null, null);
                List<f.e<androidx.compose.ui.text.w0>> listA = pairE.a();
                List<f.e<Function3<String, androidx.compose.runtime.h0, Integer, Unit>>> listB = pairE.b();
                if (z10) {
                    h0VarA0.N(146318828);
                    Object objR04 = h0VarA0.r0();
                    list = listB;
                    if (objR04 == androidx.compose.runtime.h0.f30440a.a()) {
                        i19 = i18;
                        objR04 = androidx.compose.runtime.y8.g(null, null, 2, null);
                        h0VarA0.h0(objR04);
                    } else {
                        i19 = i18;
                    }
                    e5Var = (androidx.compose.runtime.e5) objR04;
                    h0VarA0.J();
                } else {
                    list = listB;
                    i19 = i18;
                    h0VarA0.N(146406588);
                    h0VarA0.J();
                    e5Var = null;
                }
                if (z10) {
                    h0VarA0.N(146499837);
                    boolean zM2 = h0VarA0.M(e5Var);
                    Object objR05 = h0VarA0.r0();
                    if (zM2 || objR05 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR05 = new Function1() { // from class: androidx.compose.foundation.text.h1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return y1.U(e5Var, (List) obj);
                            }
                        };
                        h0VarA0.h0(objR05);
                    }
                    h0VarA0.J();
                    i20 = i19;
                    function13 = (Function1) objR05;
                } else {
                    h0VarA0.N(146571260);
                    h0VarA0.J();
                    i20 = i19;
                    function13 = null;
                }
                int i22 = (i16 >> 3) & 14;
                final androidx.compose.runtime.e5 e5Var2 = e5Var;
                Function0 function02 = function0;
                List<f.e<Function3<String, androidx.compose.runtime.h0, Integer, Unit>>> list2 = list;
                int i23 = i16;
                final g9 g9Var2 = g9Var;
                c2.d(fVar, v4Var, bVar, listA, h0VarA0, ((i16 >> 12) & org.objectweb.asm.w.Y1) | i22 | ((i20 << 6) & 896));
                androidx.compose.ui.text.f fVar2 = (androidx.compose.ui.text.f) function02.invoke();
                boolean zT0 = h0VarA0.t0(g9Var2) | ((i23 & 896) == 256);
                Object objR06 = h0VarA0.r0();
                if (zT0 || objR06 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR06 = new Function1() { // from class: androidx.compose.foundation.text.i1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return y1.V(g9Var2, function1, (androidx.compose.ui.text.m4) obj);
                        }
                    };
                    h0VarA0.h0(objR06);
                }
                Map<String, y4> map3 = mapZ;
                androidx.compose.ui.g0 g0VarE0 = e0(g0Var, fVar2, v4Var, (Function1) objR06, i10, z11, i11, i12, bVar, listA, function13, pVar, o2Var, function12, m6Var);
                if (z10) {
                    h0VarA0.N(147927697);
                    boolean zT02 = h0VarA0.t0(g9Var2);
                    Object objR07 = h0VarA0.r0();
                    if (zT02 || objR07 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR07 = new Function0() { // from class: androidx.compose.foundation.text.k1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Boolean.valueOf(y1.X(g9Var2));
                            }
                        };
                        h0VarA0.h0(objR07);
                    }
                    Function0 function03 = (Function0) objR07;
                    boolean zM3 = h0VarA0.M(e5Var2);
                    Object objR08 = h0VarA0.r0();
                    if (zM3 || objR08 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR08 = new Function0() { // from class: androidx.compose.foundation.text.l1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return y1.Y(e5Var2);
                            }
                        };
                        h0VarA0.h0(objR08);
                    }
                    j9Var = new j9(function03, (Function0) objR08);
                    h0VarA0.J();
                } else {
                    h0VarA0.N(147750935);
                    boolean zT03 = h0VarA0.t0(g9Var2);
                    Object objR09 = h0VarA0.r0();
                    if (zT03 || objR09 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR09 = new Function0() { // from class: androidx.compose.foundation.text.j1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Boolean.valueOf(y1.W(g9Var2));
                            }
                        };
                        h0VarA0.h0(objR09);
                    }
                    j9Var = new v5((Function0) objR09);
                    h0VarA0.J();
                }
                int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
                androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarE0);
                g.a aVar = androidx.compose.ui.node.g.S;
                Function0<androidx.compose.ui.node.g> function0B = aVar.b();
                if (h0VarA0.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0VarA0.A();
                if (h0VarA0.Y()) {
                    h0VarA0.z0(function0B);
                } else {
                    h0VarA0.v();
                }
                androidx.compose.animation.h0.a(aVar, h0VarA0, j9Var, h0VarA0, z0VarU);
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN, androidx.compose.foundation.q0.a(aVar, h0VarA0, Integer.valueOf(iHashCode), h0VarA0));
                if (g9Var2 == null) {
                    h0VarA0.N(-433557001);
                    h0VarA0.J();
                } else {
                    h0VarA0.N(-291080374);
                    g9Var2.n(h0VarA0, 0);
                    h0VarA0.J();
                    Unit unit = Unit.f107790a;
                }
                if (list2 == null) {
                    h0VarA0.N(-433506223);
                } else {
                    h0VarA0.N(-433506222);
                    j.b(fVar, list2, h0VarA0, i22);
                    Unit unit2 = Unit.f107790a;
                }
                h0VarA0.J();
                h0VarA0.y();
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                map2 = map3;
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.m1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return y1.S(g0Var, fVar, function1, z10, map2, v4Var, i10, z11, i11, i12, bVar, pVar, o2Var, function12, m6Var, i13, i14, i15, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                    }
                });
                return;
            }
            return;
        }
        i16 |= 24576;
        if ((i13 & n.c.f61245m) == 0) {
        }
        if ((i13 & 1572864) == 0) {
        }
        if ((i13 & 12582912) == 0) {
        }
        if ((i13 & 100663296) == 0) {
        }
        if ((i13 & 805306368) == 0) {
        }
        if ((i14 & 6) != 0) {
        }
        if ((i14 & 48) == 0) {
        }
        if ((i14 & androidx.media3.exoplayer.i5.R0) == 0) {
        }
        if ((i14 & 3072) == 0) {
        }
        if ((i14 & 24576) == 0) {
        }
        i18 = i17;
        if (h0VarA0.r((i16 & 306783379) == 306783378 || (i18 & 9363) != 9362, i16 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.text.f R(g9 g9Var, androidx.compose.ui.text.f fVar) {
        androidx.compose.ui.text.f fVarY;
        return (g9Var == null || (fVarY = g9Var.y()) == null) ? fVar : fVarY;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit S(androidx.compose.ui.g0 g0Var, androidx.compose.ui.text.f fVar, Function1 function1, boolean z10, Map map, androidx.compose.ui.text.v4 v4Var, int i10, boolean z11, int i11, int i12, y.b bVar, androidx.compose.foundation.text.modifiers.p pVar, androidx.compose.ui.graphics.o2 o2Var, Function1 function12, m6 m6Var, int i13, int i14, int i15, androidx.compose.runtime.h0 h0Var, int i16) {
        Q(g0Var, fVar, function1, z10, map, v4Var, i10, z11, i11, i12, bVar, pVar, o2Var, function12, m6Var, h0Var, androidx.compose.runtime.n6.a(i13 | 1), androidx.compose.runtime.n6.a(i14), i15);
        return Unit.f107790a;
    }

    private static final androidx.compose.ui.text.f T(androidx.compose.ui.text.f fVar) {
        return fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U(androidx.compose.runtime.e5 e5Var, List list) {
        if (e5Var != null) {
            e5Var.setValue(list);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V(g9 g9Var, Function1 function1, androidx.compose.ui.text.m4 m4Var) {
        if (g9Var != null) {
            g9Var.K(m4Var);
        }
        if (function1 != null) {
            function1.invoke(m4Var);
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean W(g9 g9Var) {
        if (g9Var != null) {
            return ((Boolean) new v8(g9Var).invoke()).booleanValue();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean X(g9 g9Var) {
        if (g9Var != null) {
            return ((Boolean) new v8(g9Var).invoke()).booleanValue();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List Y(androidx.compose.runtime.e5 e5Var) {
        if (e5Var != null) {
            return (List) e5Var.getValue();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Pair<androidx.compose.ui.layout.t2, Function0<androidx.compose.ui.unit.r>>> a0(List<? extends androidx.compose.ui.layout.e1> list, Function0<Boolean> function0) {
        if (!function0.invoke().booleanValue()) {
            return null;
        }
        m9 m9Var = new m9();
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            androidx.compose.ui.layout.e1 e1Var = list.get(i10);
            Object objI = e1Var.i();
            Intrinsics.n(objI, "null cannot be cast to non-null type androidx.compose.foundation.text.TextRangeLayoutModifier");
            l9 l9VarA = ((n9) objI).a().a(m9Var);
            arrayList.add(new Pair(e1Var.Z0(androidx.compose.ui.unit.c.f37204b.b(l9VarA.c(), l9VarA.c(), l9VarA.a(), l9VarA.a())), l9VarA.b()));
        }
        return arrayList;
    }

    private static final androidx.compose.runtime.saveable.d0<Long, Long> b0(final androidx.compose.foundation.text.selection.w3 w3Var) {
        return androidx.compose.runtime.saveable.g0.e(new Function2() { // from class: androidx.compose.foundation.text.u1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return y1.c0(w3Var, (androidx.compose.runtime.saveable.h0) obj, ((Long) obj2).longValue());
            }
        }, new v1());
    }

    public static androidx.compose.ui.text.f c(androidx.compose.ui.text.f fVar) {
        return fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Long c0(androidx.compose.foundation.text.selection.w3 w3Var, androidx.compose.runtime.saveable.h0 h0Var, long j10) {
        if (androidx.compose.foundation.text.selection.e4.d(w3Var, j10)) {
            return Long.valueOf(j10);
        }
        return null;
    }

    public static Long d(long j10) {
        return Long.valueOf(j10);
    }

    private static final Long d0(long j10) {
        return Long.valueOf(j10);
    }

    private static final androidx.compose.ui.g0 e0(androidx.compose.ui.g0 g0Var, androidx.compose.ui.text.f fVar, androidx.compose.ui.text.v4 v4Var, Function1<? super androidx.compose.ui.text.m4, Unit> function1, int i10, boolean z10, int i11, int i12, y.b bVar, List<f.e<androidx.compose.ui.text.w0>> list, Function1<? super List<o0.j>, Unit> function12, androidx.compose.foundation.text.modifiers.p pVar, androidx.compose.ui.graphics.o2 o2Var, Function1<? super b0.a, Unit> function13, m6 m6Var) {
        if (pVar == null) {
            return g0Var.w3(androidx.compose.ui.g0.O).w3(new androidx.compose.foundation.text.modifiers.v(fVar, v4Var, bVar, function1, i10, z10, i11, i12, list, function12, null, o2Var, m6Var, function13, null));
        }
        return g0Var.w3(pVar.e()).w3(new androidx.compose.foundation.text.modifiers.k(fVar, v4Var, bVar, function1, i10, z10, i11, i12, list, function12, pVar, o2Var, m6Var, null));
    }

    public static long f(androidx.compose.foundation.text.selection.w3 w3Var) {
        return w3Var.e();
    }

    public static long r(androidx.compose.foundation.text.selection.w3 w3Var) {
        return w3Var.e();
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0101  */
    @androidx.compose.runtime.internal.k0(endOffset = 19286, key = -648605928, startOffset = 18653)
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void v(final androidx.compose.ui.text.f fVar, androidx.compose.ui.g0 g0Var, androidx.compose.ui.text.v4 v4Var, Function1 function1, int i10, boolean z10, int i11, Map map, androidx.compose.runtime.h0 h0Var, final int i12, final int i13) {
        int i14;
        androidx.compose.ui.g0 g0Var2;
        int i15;
        androidx.compose.ui.text.v4 v4Var2;
        int i16;
        Function1 function12;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        androidx.compose.runtime.h0 h0Var2;
        final int i22;
        final int i23;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.ui.text.v4 v4Var3;
        final Function1 function13;
        final boolean z11;
        final Map map2;
        androidx.compose.runtime.o7 o7VarC0;
        int i24;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.ui.text.v4 v4Var4;
        int i25;
        Function1 function14;
        int i26;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-648605928);
        if ((i12 & 6) == 0) {
            i14 = (h0VarA0.M(fVar) ? 4 : 2) | i12;
        } else {
            i14 = i12;
        }
        int i27 = i13 & 2;
        if (i27 != 0) {
            i14 |= 48;
        } else {
            if ((i12 & 48) == 0) {
                g0Var2 = g0Var;
                i14 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i15 = i13 & 4;
            if (i15 == 0) {
                i14 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                    v4Var2 = v4Var;
                    i14 |= h0VarA0.M(v4Var2) ? 256 : 128;
                }
                i16 = i13 & 8;
                if (i16 != 0) {
                    i14 |= 3072;
                } else {
                    if ((i12 & 3072) == 0) {
                        function12 = function1;
                        i14 |= h0VarA0.t0(function12) ? 2048 : 1024;
                    }
                    i17 = i13 & 16;
                    if (i17 == 0) {
                        i14 |= 24576;
                    } else {
                        if ((i12 & 24576) == 0) {
                            i14 |= h0VarA0.T(i10) ? 16384 : 8192;
                        }
                        i18 = i13 & 32;
                        if (i18 != 0) {
                            i14 |= n.c.f61245m;
                        } else {
                            if ((196608 & i12) == 0) {
                                i14 |= h0VarA0.P(z10) ? 131072 : 65536;
                            }
                            i19 = i13 & 64;
                            if (i19 == 0) {
                                i14 |= 1572864;
                            } else if ((i12 & 1572864) == 0) {
                                i14 |= h0VarA0.T(i11) ? 1048576 : 524288;
                            }
                            i20 = i13 & 128;
                            if (i20 != 0) {
                                if ((i12 & 12582912) == 0) {
                                    i21 = i20;
                                    i14 |= h0VarA0.t0(map) ? 8388608 : 4194304;
                                }
                                if (h0VarA0.r((i14 & 4793491) != 4793490, i14 & 1)) {
                                    if (i27 != 0) {
                                        g0Var4 = androidx.compose.ui.g0.O;
                                        i24 = i17;
                                    } else {
                                        i24 = i17;
                                        g0Var4 = g0Var2;
                                    }
                                    if (i15 != 0) {
                                        androidx.compose.ui.text.v4.f37127d.getClass();
                                        v4Var4 = androidx.compose.ui.text.v4.f37129f;
                                    } else {
                                        v4Var4 = v4Var2;
                                    }
                                    if (i16 != 0) {
                                        function14 = null;
                                        i25 = i18;
                                    } else {
                                        i25 = i18;
                                        function14 = function12;
                                    }
                                    if (i24 != 0) {
                                        androidx.compose.ui.text.style.z.f37097b.getClass();
                                        i26 = androidx.compose.ui.text.style.z.f37098c;
                                    } else {
                                        i26 = i10;
                                    }
                                    boolean z12 = i25 != 0 ? true : z10;
                                    int i28 = i19 != 0 ? Integer.MAX_VALUE : i11;
                                    Map mapZ = i21 != 0 ? MapsKt.z() : map;
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(-648605928, i14, -1, "androidx.compose.foundation.text.BasicText (BasicText.kt:408)");
                                    }
                                    h0Var2 = h0VarA0;
                                    y(fVar, g0Var4, v4Var4, function14, i26, z12, i28, 1, mapZ, null, null, h0Var2, (i14 & 14) | 12582912 | (i14 & org.objectweb.asm.w.Y1) | (i14 & 896) | (i14 & 7168) | (57344 & i14) | (458752 & i14) | (3670016 & i14) | ((i14 << 3) & 234881024), 0, 1536);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    g0Var3 = g0Var4;
                                    v4Var3 = v4Var4;
                                    function13 = function14;
                                    i22 = i26;
                                    z11 = z12;
                                    i23 = i28;
                                    map2 = mapZ;
                                } else {
                                    h0Var2 = h0VarA0;
                                    h0Var2.E();
                                    i22 = i10;
                                    i23 = i11;
                                    g0Var3 = g0Var2;
                                    v4Var3 = v4Var2;
                                    function13 = function12;
                                    z11 = z10;
                                    map2 = map;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.p1
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return y1.D(fVar, g0Var3, v4Var3, function13, i22, z11, i23, map2, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i14 |= 12582912;
                            i21 = i20;
                            if (h0VarA0.r((i14 & 4793491) != 4793490, i14 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        i19 = i13 & 64;
                        if (i19 == 0) {
                        }
                        i20 = i13 & 128;
                        if (i20 != 0) {
                        }
                        i21 = i20;
                        if (h0VarA0.r((i14 & 4793491) != 4793490, i14 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    i18 = i13 & 32;
                    if (i18 != 0) {
                    }
                    i19 = i13 & 64;
                    if (i19 == 0) {
                    }
                    i20 = i13 & 128;
                    if (i20 != 0) {
                    }
                    i21 = i20;
                    if (h0VarA0.r((i14 & 4793491) != 4793490, i14 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function12 = function1;
                i17 = i13 & 16;
                if (i17 == 0) {
                }
                i18 = i13 & 32;
                if (i18 != 0) {
                }
                i19 = i13 & 64;
                if (i19 == 0) {
                }
                i20 = i13 & 128;
                if (i20 != 0) {
                }
                i21 = i20;
                if (h0VarA0.r((i14 & 4793491) != 4793490, i14 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            v4Var2 = v4Var;
            i16 = i13 & 8;
            if (i16 != 0) {
            }
            function12 = function1;
            i17 = i13 & 16;
            if (i17 == 0) {
            }
            i18 = i13 & 32;
            if (i18 != 0) {
            }
            i19 = i13 & 64;
            if (i19 == 0) {
            }
            i20 = i13 & 128;
            if (i20 != 0) {
            }
            i21 = i20;
            if (h0VarA0.r((i14 & 4793491) != 4793490, i14 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i15 = i13 & 4;
        if (i15 == 0) {
        }
        v4Var2 = v4Var;
        i16 = i13 & 8;
        if (i16 != 0) {
        }
        function12 = function1;
        i17 = i13 & 16;
        if (i17 == 0) {
        }
        i18 = i13 & 32;
        if (i18 != 0) {
        }
        i19 = i13 & 64;
        if (i19 == 0) {
        }
        i20 = i13 & 128;
        if (i20 != 0) {
        }
        i21 = i20;
        if (h0VarA0.r((i14 & 4793491) != 4793490, i14 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0101  */
    @androidx.compose.runtime.internal.k0(endOffset = 19769, key = 1542716361, startOffset = 19377)
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compat")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void w(final String str, androidx.compose.ui.g0 g0Var, androidx.compose.ui.text.v4 v4Var, Function1 function1, int i10, boolean z10, int i11, int i12, androidx.compose.runtime.h0 h0Var, final int i13, final int i14) {
        int i15;
        androidx.compose.ui.g0 g0Var2;
        int i16;
        androidx.compose.ui.text.v4 v4Var2;
        int i17;
        Function1 function12;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        androidx.compose.runtime.h0 h0Var2;
        final int i23;
        final int i24;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.ui.text.v4 v4Var3;
        final Function1 function13;
        final boolean z11;
        final int i25;
        androidx.compose.runtime.o7 o7VarC0;
        int i26;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.ui.text.v4 v4Var4;
        int i27;
        Function1 function14;
        int i28;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1542716361);
        if ((i13 & 6) == 0) {
            i15 = (h0VarA0.M(str) ? 4 : 2) | i13;
        } else {
            i15 = i13;
        }
        int i29 = i14 & 2;
        if (i29 != 0) {
            i15 |= 48;
        } else {
            if ((i13 & 48) == 0) {
                g0Var2 = g0Var;
                i15 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i16 = i14 & 4;
            if (i16 == 0) {
                i15 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i13 & androidx.media3.exoplayer.i5.R0) == 0) {
                    v4Var2 = v4Var;
                    i15 |= h0VarA0.M(v4Var2) ? 256 : 128;
                }
                i17 = i14 & 8;
                if (i17 != 0) {
                    i15 |= 3072;
                } else {
                    if ((i13 & 3072) == 0) {
                        function12 = function1;
                        i15 |= h0VarA0.t0(function12) ? 2048 : 1024;
                    }
                    i18 = i14 & 16;
                    if (i18 == 0) {
                        i15 |= 24576;
                    } else {
                        if ((i13 & 24576) == 0) {
                            i15 |= h0VarA0.T(i10) ? 16384 : 8192;
                        }
                        i19 = i14 & 32;
                        if (i19 != 0) {
                            i15 |= n.c.f61245m;
                        } else {
                            if ((196608 & i13) == 0) {
                                i15 |= h0VarA0.P(z10) ? 131072 : 65536;
                            }
                            i20 = i14 & 64;
                            if (i20 == 0) {
                                i15 |= 1572864;
                            } else if ((i13 & 1572864) == 0) {
                                i15 |= h0VarA0.T(i11) ? 1048576 : 524288;
                            }
                            i21 = i14 & 128;
                            if (i21 != 0) {
                                if ((i13 & 12582912) == 0) {
                                    i22 = i21;
                                    i15 |= h0VarA0.T(i12) ? 8388608 : 4194304;
                                }
                                if (h0VarA0.r((i15 & 4793491) != 4793490, i15 & 1)) {
                                    if (i29 != 0) {
                                        g0Var4 = androidx.compose.ui.g0.O;
                                        i26 = i18;
                                    } else {
                                        i26 = i18;
                                        g0Var4 = g0Var2;
                                    }
                                    if (i16 != 0) {
                                        androidx.compose.ui.text.v4.f37127d.getClass();
                                        v4Var4 = androidx.compose.ui.text.v4.f37129f;
                                    } else {
                                        v4Var4 = v4Var2;
                                    }
                                    if (i17 != 0) {
                                        function14 = null;
                                        i27 = i19;
                                    } else {
                                        i27 = i19;
                                        function14 = function12;
                                    }
                                    if (i26 != 0) {
                                        androidx.compose.ui.text.style.z.f37097b.getClass();
                                        i28 = androidx.compose.ui.text.style.z.f37098c;
                                    } else {
                                        i28 = i10;
                                    }
                                    boolean z12 = i27 != 0 ? true : z10;
                                    int i30 = i20 != 0 ? Integer.MAX_VALUE : i11;
                                    int i31 = i22 != 0 ? 1 : i12;
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(1542716361, i15, -1, "androidx.compose.foundation.text.BasicText (BasicText.kt:433)");
                                    }
                                    h0Var2 = h0VarA0;
                                    A(str, g0Var4, v4Var4, function14, i28, z12, i30, i31, null, null, h0Var2, i15 & 33554430, com.google.android.material.internal.g0.f79620a);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    g0Var3 = g0Var4;
                                    v4Var3 = v4Var4;
                                    function13 = function14;
                                    i23 = i28;
                                    z11 = z12;
                                    i24 = i30;
                                    i25 = i31;
                                } else {
                                    h0Var2 = h0VarA0;
                                    h0Var2.E();
                                    i23 = i10;
                                    i24 = i11;
                                    g0Var3 = g0Var2;
                                    v4Var3 = v4Var2;
                                    function13 = function12;
                                    z11 = z10;
                                    i25 = i12;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.d1
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return y1.E(str, g0Var3, v4Var3, function13, i23, z11, i24, i25, i13, i14, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i15 |= 12582912;
                            i22 = i21;
                            if (h0VarA0.r((i15 & 4793491) != 4793490, i15 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        i20 = i14 & 64;
                        if (i20 == 0) {
                        }
                        i21 = i14 & 128;
                        if (i21 != 0) {
                        }
                        i22 = i21;
                        if (h0VarA0.r((i15 & 4793491) != 4793490, i15 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    i19 = i14 & 32;
                    if (i19 != 0) {
                    }
                    i20 = i14 & 64;
                    if (i20 == 0) {
                    }
                    i21 = i14 & 128;
                    if (i21 != 0) {
                    }
                    i22 = i21;
                    if (h0VarA0.r((i15 & 4793491) != 4793490, i15 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function12 = function1;
                i18 = i14 & 16;
                if (i18 == 0) {
                }
                i19 = i14 & 32;
                if (i19 != 0) {
                }
                i20 = i14 & 64;
                if (i20 == 0) {
                }
                i21 = i14 & 128;
                if (i21 != 0) {
                }
                i22 = i21;
                if (h0VarA0.r((i15 & 4793491) != 4793490, i15 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            v4Var2 = v4Var;
            i17 = i14 & 8;
            if (i17 != 0) {
            }
            function12 = function1;
            i18 = i14 & 16;
            if (i18 == 0) {
            }
            i19 = i14 & 32;
            if (i19 != 0) {
            }
            i20 = i14 & 64;
            if (i20 == 0) {
            }
            i21 = i14 & 128;
            if (i21 != 0) {
            }
            i22 = i21;
            if (h0VarA0.r((i15 & 4793491) != 4793490, i15 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i16 = i14 & 4;
        if (i16 == 0) {
        }
        v4Var2 = v4Var;
        i17 = i14 & 8;
        if (i17 != 0) {
        }
        function12 = function1;
        i18 = i14 & 16;
        if (i18 == 0) {
        }
        i19 = i14 & 32;
        if (i19 != 0) {
        }
        i20 = i14 & 64;
        if (i20 == 0) {
        }
        i21 = i14 & 128;
        if (i21 != 0) {
        }
        i22 = i21;
        if (h0VarA0.r((i15 & 4793491) != 4793490, i15 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00dc  */
    @androidx.compose.runtime.internal.k0(endOffset = 18555, key = 1022429478, startOffset = 18031)
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void x(final String str, androidx.compose.ui.g0 g0Var, androidx.compose.ui.text.v4 v4Var, Function1 function1, int i10, boolean z10, int i11, androidx.compose.runtime.h0 h0Var, final int i12, final int i13) {
        int i14;
        androidx.compose.ui.g0 g0Var2;
        int i15;
        androidx.compose.ui.text.v4 v4Var2;
        int i16;
        int i17;
        int i18;
        boolean z11;
        int i19;
        androidx.compose.runtime.h0 h0Var2;
        final int i20;
        final int i21;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.ui.text.v4 v4Var3;
        final Function1 function12;
        androidx.compose.runtime.o7 o7VarC0;
        int i22;
        androidx.compose.ui.text.v4 v4Var4;
        int i23;
        int i24;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1022429478);
        if ((i12 & 6) == 0) {
            i14 = (h0VarA0.M(str) ? 4 : 2) | i12;
        } else {
            i14 = i12;
        }
        int i25 = i13 & 2;
        if (i25 != 0) {
            i14 |= 48;
        } else {
            if ((i12 & 48) == 0) {
                g0Var2 = g0Var;
                i14 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i15 = i13 & 4;
            if (i15 == 0) {
                i14 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
                    v4Var2 = v4Var;
                    i14 |= h0VarA0.M(v4Var2) ? 256 : 128;
                }
                i16 = i13 & 8;
                if (i16 != 0) {
                    i14 |= 3072;
                } else {
                    if ((i12 & 3072) == 0) {
                        i14 |= h0VarA0.t0(function1) ? 2048 : 1024;
                    }
                    i17 = i13 & 16;
                    if (i17 == 0) {
                        i14 |= 24576;
                    } else {
                        if ((i12 & 24576) == 0) {
                            i14 |= h0VarA0.T(i10) ? 16384 : 8192;
                        }
                        i18 = i13 & 32;
                        if (i18 == 0) {
                            if ((196608 & i12) == 0) {
                                z11 = z10;
                                i14 |= h0VarA0.P(z11) ? 131072 : 65536;
                            }
                            i19 = i13 & 64;
                            if (i19 == 0) {
                                i14 |= 1572864;
                            } else if ((i12 & 1572864) == 0) {
                                i14 |= h0VarA0.T(i11) ? 1048576 : 524288;
                            }
                            if (h0VarA0.r((i14 & 599187) == 599186, i14 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                i20 = i10;
                                i21 = i11;
                                g0Var3 = g0Var2;
                                v4Var3 = v4Var2;
                                function12 = function1;
                            } else {
                                androidx.compose.ui.g0 g0Var4 = i25 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if (i15 != 0) {
                                    androidx.compose.ui.text.v4.f37127d.getClass();
                                    v4Var4 = androidx.compose.ui.text.v4.f37129f;
                                    i22 = i17;
                                } else {
                                    i22 = i17;
                                    v4Var4 = v4Var2;
                                }
                                Function1 function13 = i16 != 0 ? null : function1;
                                if (i22 != 0) {
                                    androidx.compose.ui.text.style.z.f37097b.getClass();
                                    i24 = androidx.compose.ui.text.style.z.f37098c;
                                    i23 = i18;
                                } else {
                                    i23 = i18;
                                    i24 = i10;
                                }
                                if (i23 != 0) {
                                    z11 = true;
                                }
                                int i26 = i19 != 0 ? Integer.MAX_VALUE : i11;
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(1022429478, i14, -1, "androidx.compose.foundation.text.BasicText (BasicText.kt:384)");
                                }
                                h0Var2 = h0VarA0;
                                A(str, g0Var4, v4Var4, function13, i24, z11, i26, 1, null, null, h0Var2, (i14 & 14) | 12582912 | (i14 & org.objectweb.asm.w.Y1) | (i14 & 896) | (i14 & 7168) | (57344 & i14) | (458752 & i14) | (i14 & 3670016), com.google.android.material.internal.g0.f79620a);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                g0Var3 = g0Var4;
                                v4Var3 = v4Var4;
                                function12 = function13;
                                i20 = i24;
                                i21 = i26;
                            }
                            final boolean z12 = z11;
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.n1
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return y1.F(str, g0Var3, v4Var3, function12, i20, z12, i21, i12, i13, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i14 |= n.c.f61245m;
                        z11 = z10;
                        i19 = i13 & 64;
                        if (i19 == 0) {
                        }
                        if (h0VarA0.r((i14 & 599187) == 599186, i14 & 1)) {
                        }
                        final boolean z122 = z11;
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    i18 = i13 & 32;
                    if (i18 == 0) {
                    }
                    z11 = z10;
                    i19 = i13 & 64;
                    if (i19 == 0) {
                    }
                    if (h0VarA0.r((i14 & 599187) == 599186, i14 & 1)) {
                    }
                    final boolean z1222 = z11;
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                i17 = i13 & 16;
                if (i17 == 0) {
                }
                i18 = i13 & 32;
                if (i18 == 0) {
                }
                z11 = z10;
                i19 = i13 & 64;
                if (i19 == 0) {
                }
                if (h0VarA0.r((i14 & 599187) == 599186, i14 & 1)) {
                }
                final boolean z12222 = z11;
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            v4Var2 = v4Var;
            i16 = i13 & 8;
            if (i16 != 0) {
            }
            i17 = i13 & 16;
            if (i17 == 0) {
            }
            i18 = i13 & 32;
            if (i18 == 0) {
            }
            z11 = z10;
            i19 = i13 & 64;
            if (i19 == 0) {
            }
            if (h0VarA0.r((i14 & 599187) == 599186, i14 & 1)) {
            }
            final boolean z122222 = z11;
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i15 = i13 & 4;
        if (i15 == 0) {
        }
        v4Var2 = v4Var;
        i16 = i13 & 8;
        if (i16 != 0) {
        }
        i17 = i13 & 16;
        if (i17 == 0) {
        }
        i18 = i13 & 32;
        if (i18 == 0) {
        }
        z11 = z10;
        i19 = i13 & 64;
        if (i19 == 0) {
        }
        if (h0VarA0.r((i14 & 599187) == 599186, i14 & 1)) {
        }
        final boolean z1222222 = z11;
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x040a  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:217:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0114  */
    @androidx.compose.runtime.internal.k0(endOffset = 13260, key = -1343466571, startOffset = 9755)
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void y(@qd.l androidx.compose.ui.text.f fVar, @qd.m androidx.compose.ui.g0 g0Var, @qd.m androidx.compose.ui.text.v4 v4Var, @qd.m Function1<? super androidx.compose.ui.text.m4, Unit> function1, int i10, boolean z10, int i11, int i12, @qd.m Map<String, y4> map, @qd.m androidx.compose.ui.graphics.o2 o2Var, @qd.m m6 m6Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i13, final int i14, final int i15) {
        int i16;
        int i17;
        androidx.compose.ui.text.v4 v4Var2;
        int i18;
        Function1<? super androidx.compose.ui.text.m4, Unit> function12;
        int i19;
        int i20;
        int i21;
        int i22;
        final int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final int i33;
        final Map<String, y4> map2;
        final androidx.compose.ui.graphics.o2 o2Var2;
        final int i34;
        final androidx.compose.ui.text.v4 v4Var3;
        final Function1<? super androidx.compose.ui.text.m4, Unit> function13;
        final boolean z11;
        final m6 m6Var2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.text.v4 v4Var4;
        int i35;
        androidx.compose.ui.g0 g0Var3;
        Function1<? super androidx.compose.ui.text.m4, Unit> function14;
        boolean z12;
        androidx.compose.foundation.text.modifiers.p pVar;
        androidx.compose.ui.text.v4 v4Var5;
        int i36;
        Function1<? super androidx.compose.ui.text.m4, Unit> function15;
        androidx.compose.ui.graphics.o2 o2Var3;
        boolean z13;
        long jLongValue;
        boolean zU;
        Object objR0;
        final androidx.compose.ui.text.f fVar2 = fVar;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1343466571);
        if ((i13 & 6) == 0) {
            i16 = (h0VarA0.M(fVar2) ? 4 : 2) | i13;
        } else {
            i16 = i13;
        }
        int i37 = i15 & 2;
        if (i37 != 0) {
            i16 |= 48;
        } else {
            if ((i13 & 48) == 0) {
                i16 |= h0VarA0.M(g0Var) ? 32 : 16;
            }
            i17 = i15 & 4;
            if (i17 == 0) {
                i16 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i13 & androidx.media3.exoplayer.i5.R0) == 0) {
                    v4Var2 = v4Var;
                    i16 |= h0VarA0.M(v4Var2) ? 256 : 128;
                }
                i18 = i15 & 8;
                if (i18 != 0) {
                    i16 |= 3072;
                } else {
                    if ((i13 & 3072) == 0) {
                        function12 = function1;
                        i16 |= h0VarA0.t0(function12) ? 2048 : 1024;
                    }
                    i19 = i15 & 16;
                    if (i19 == 0) {
                        i16 |= 24576;
                    } else {
                        if ((i13 & 24576) == 0) {
                            i20 = i10;
                            i16 |= h0VarA0.T(i20) ? 16384 : 8192;
                        }
                        i21 = i15 & 32;
                        if (i21 != 0) {
                            i16 |= n.c.f61245m;
                        } else if ((i13 & n.c.f61245m) == 0) {
                            i16 |= h0VarA0.P(z10) ? 131072 : 65536;
                        }
                        i22 = i15 & 64;
                        if (i22 != 0) {
                            i16 |= 1572864;
                            i23 = i11;
                        } else {
                            i23 = i11;
                            if ((i13 & 1572864) == 0) {
                                i16 |= h0VarA0.T(i23) ? 1048576 : 524288;
                            }
                        }
                        i24 = i15 & 128;
                        if (i24 != 0) {
                            i16 |= 12582912;
                        } else {
                            if ((i13 & 12582912) == 0) {
                                i25 = i24;
                                i16 |= h0VarA0.T(i12) ? 8388608 : 4194304;
                            }
                            i26 = i15 & 256;
                            if (i26 == 0) {
                                i16 |= 100663296;
                            } else {
                                if ((i13 & 100663296) == 0) {
                                    i27 = i26;
                                    i16 |= h0VarA0.t0(map) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                                }
                                i28 = i15 & 512;
                                if (i28 != 0) {
                                    i16 |= 805306368;
                                } else {
                                    if ((i13 & 805306368) == 0) {
                                        i29 = i28;
                                        i16 |= h0VarA0.t0(o2Var) ? 536870912 : 268435456;
                                    }
                                    i30 = i15 & 1024;
                                    if (i30 == 0) {
                                        i32 = i14 | 6;
                                    } else {
                                        if ((i14 & 6) != 0) {
                                            i31 = i14;
                                            if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i31 & 3) == 2) ? false : true, i16 & 1)) {
                                                androidx.compose.ui.g0 g0Var4 = i37 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                                if (i17 != 0) {
                                                    androidx.compose.ui.text.v4.f37127d.getClass();
                                                    v4Var4 = androidx.compose.ui.text.v4.f37129f;
                                                } else {
                                                    v4Var4 = v4Var2;
                                                }
                                                androidx.compose.ui.text.v4 v4Var6 = v4Var4;
                                                Function1<? super androidx.compose.ui.text.m4, Unit> function16 = i18 != 0 ? null : function12;
                                                if (i19 != 0) {
                                                    androidx.compose.ui.text.style.z.f37097b.getClass();
                                                    i20 = androidx.compose.ui.text.style.z.f37098c;
                                                }
                                                boolean z14 = i21 != 0 ? true : z10;
                                                if (i22 != 0) {
                                                    i23 = Integer.MAX_VALUE;
                                                }
                                                int i38 = i23;
                                                int i39 = i20;
                                                int i40 = i25 != 0 ? 1 : i12;
                                                Map<String, y4> mapZ = i27 != 0 ? MapsKt.z() : map;
                                                androidx.compose.ui.graphics.o2 o2Var4 = i29 != 0 ? null : o2Var;
                                                m6 m6Var3 = i30 != 0 ? null : m6Var;
                                                if (androidx.compose.runtime.j0.G()) {
                                                    androidx.compose.runtime.j0.Q(-1343466571, i16, i31, "androidx.compose.foundation.text.BasicText (BasicText.kt:200)");
                                                }
                                                q4.h(i40, i38);
                                                final androidx.compose.foundation.text.selection.w3 w3Var = (androidx.compose.foundation.text.selection.w3) h0VarA0.f0(androidx.compose.foundation.text.selection.e4.c());
                                                if (w3Var != null) {
                                                    h0VarA0.N(1588268245);
                                                    z12 = z14;
                                                    long jA = ((androidx.compose.foundation.text.selection.v5) h0VarA0.f0(androidx.compose.foundation.text.selection.x5.c())).a();
                                                    Object[] objArr = {w3Var};
                                                    i35 = i31;
                                                    androidx.compose.runtime.saveable.d0<Long, Long> d0VarB0 = b0(w3Var);
                                                    boolean zT0 = h0VarA0.t0(w3Var);
                                                    g0Var3 = g0Var4;
                                                    Object objR02 = h0VarA0.r0();
                                                    if (zT0) {
                                                        function14 = function16;
                                                    } else {
                                                        function14 = function16;
                                                        if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                                        }
                                                        jLongValue = ((Number) androidx.compose.runtime.saveable.j.l(objArr, d0VarB0, (Function0) objR02, h0VarA0, 0)).longValue();
                                                        zU = h0VarA0.U(jLongValue) | h0VarA0.M(w3Var) | h0VarA0.U(jA);
                                                        objR0 = h0VarA0.r0();
                                                        if (!zU || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                                            objR0 = new androidx.compose.foundation.text.modifiers.p(jLongValue, w3Var, jA, null, 8, null);
                                                            h0VarA0.h0(objR0);
                                                        }
                                                        h0VarA0.J();
                                                        pVar = (androidx.compose.foundation.text.modifiers.p) objR0;
                                                    }
                                                    objR02 = new Function0() { // from class: androidx.compose.foundation.text.w1
                                                        @Override // kotlin.jvm.functions.Function0
                                                        public final Object invoke() {
                                                            return Long.valueOf(w3Var.e());
                                                        }
                                                    };
                                                    h0VarA0.h0(objR02);
                                                    jLongValue = ((Number) androidx.compose.runtime.saveable.j.l(objArr, d0VarB0, (Function0) objR02, h0VarA0, 0)).longValue();
                                                    zU = h0VarA0.U(jLongValue) | h0VarA0.M(w3Var) | h0VarA0.U(jA);
                                                    objR0 = h0VarA0.r0();
                                                    if (!zU) {
                                                        objR0 = new androidx.compose.foundation.text.modifiers.p(jLongValue, w3Var, jA, null, 8, null);
                                                        h0VarA0.h0(objR0);
                                                        h0VarA0.J();
                                                        pVar = (androidx.compose.foundation.text.modifiers.p) objR0;
                                                    }
                                                } else {
                                                    i35 = i31;
                                                    g0Var3 = g0Var4;
                                                    function14 = function16;
                                                    z12 = z14;
                                                    h0VarA0.N(1588759409);
                                                    h0VarA0.J();
                                                    pVar = null;
                                                }
                                                boolean zD = j.d(fVar2);
                                                boolean zQ = fVar2.q(0, fVar2.length());
                                                y.b bVar = (y.b) h0VarA0.f0(androidx.compose.ui.platform.o1.o());
                                                if (zD || zQ) {
                                                    v4Var5 = v4Var6;
                                                    i36 = i39;
                                                    boolean z15 = z12;
                                                    function15 = function14;
                                                    androidx.compose.foundation.text.modifiers.p pVar2 = pVar;
                                                    o2Var3 = o2Var4;
                                                    h0VarA0.N(1590022070);
                                                    boolean z16 = (i16 & 14) == 4;
                                                    Object objR03 = h0VarA0.r0();
                                                    if (z16 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                                                        objR03 = androidx.compose.runtime.y8.g(fVar2, null, 2, null);
                                                        h0VarA0.h0(objR03);
                                                    }
                                                    final androidx.compose.runtime.e5 e5Var = (androidx.compose.runtime.e5) objR03;
                                                    androidx.compose.ui.text.f fVar3 = (androidx.compose.ui.text.f) e5Var.getValue();
                                                    boolean zM = h0VarA0.M(e5Var);
                                                    Object objR04 = h0VarA0.r0();
                                                    if (zM || objR04 == androidx.compose.runtime.h0.f30440a.a()) {
                                                        objR04 = new Function1() { // from class: androidx.compose.foundation.text.x1
                                                            @Override // kotlin.jvm.functions.Function1
                                                            public final Object invoke(Object obj) {
                                                                return y1.J(e5Var, (b0.a) obj);
                                                            }
                                                        };
                                                        h0VarA0.h0(objR04);
                                                    }
                                                    int i41 = i16 << 6;
                                                    h0Var2 = h0VarA0;
                                                    androidx.compose.ui.g0 g0Var5 = g0Var3;
                                                    Q(g0Var5, fVar3, function15, zD, mapZ, v4Var5, i36, z15, i38, i40, bVar, pVar2, o2Var3, (Function1) objR04, m6Var3, h0Var2, ((i16 >> 3) & 910) | ((i16 >> 12) & 57344) | ((i16 << 9) & org.objectweb.asm.w.f117652d) | (3670016 & i41) | (29360128 & i41) | (234881024 & i41) | (i41 & androidx.media3.common.z.J), ((i16 >> 21) & 896) | ((i35 << 12) & 57344), 0);
                                                    z13 = z15;
                                                    g0Var3 = g0Var5;
                                                    h0Var2.J();
                                                } else {
                                                    h0VarA0.N(1589006262);
                                                    c2.d(fVar2, v4Var6, bVar, null, h0VarA0, (i16 & 14) | 3072 | ((i16 >> 3) & org.objectweb.asm.w.Y1));
                                                    fVar2 = fVar;
                                                    i36 = i39;
                                                    boolean z17 = z12;
                                                    v4Var5 = v4Var6;
                                                    Function1<? super androidx.compose.ui.text.m4, Unit> function17 = function14;
                                                    o2Var3 = o2Var4;
                                                    androidx.compose.ui.g0 g0VarE0 = e0(g0Var3, fVar2, v4Var5, function17, i36, z17, i38, i40, bVar, null, null, pVar, o2Var3, null, m6Var3);
                                                    function15 = function17;
                                                    l4 l4Var = l4.f14736a;
                                                    int iHashCode = Long.hashCode(androidx.compose.runtime.a0.l(h0VarA0, 0));
                                                    androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0VarE0);
                                                    androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
                                                    g.a aVar = androidx.compose.ui.node.g.S;
                                                    Function0<androidx.compose.ui.node.g> function0B = aVar.b();
                                                    if (h0VarA0.b0() == null) {
                                                        androidx.compose.runtime.a0.r();
                                                        throw null;
                                                    }
                                                    h0VarA0.A();
                                                    if (h0VarA0.Y()) {
                                                        h0VarA0.z0(function0B);
                                                    } else {
                                                        h0VarA0.v();
                                                    }
                                                    androidx.compose.runtime.q9.o(h0VarA0, l4Var, aVar.f());
                                                    androidx.compose.runtime.q9.o(h0VarA0, z0VarU, aVar.h());
                                                    androidx.compose.runtime.q9.l(h0VarA0, aVar.a());
                                                    androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar.g());
                                                    androidx.compose.runtime.q9.o(h0VarA0, Integer.valueOf(iHashCode), aVar.c());
                                                    h0VarA0.y();
                                                    h0VarA0.J();
                                                    z13 = z17;
                                                    h0Var2 = h0VarA0;
                                                }
                                                if (androidx.compose.runtime.j0.G()) {
                                                    androidx.compose.runtime.j0.P();
                                                }
                                                v4Var3 = v4Var5;
                                                i33 = i40;
                                                o2Var2 = o2Var3;
                                                m6Var2 = m6Var3;
                                                map2 = mapZ;
                                                g0Var2 = g0Var3;
                                                i23 = i38;
                                                z11 = z13;
                                                i34 = i36;
                                                function13 = function15;
                                            } else {
                                                h0Var2 = h0VarA0;
                                                h0Var2.E();
                                                g0Var2 = g0Var;
                                                i33 = i12;
                                                map2 = map;
                                                o2Var2 = o2Var;
                                                i34 = i20;
                                                v4Var3 = v4Var2;
                                                function13 = function12;
                                                z11 = z10;
                                                m6Var2 = m6Var;
                                            }
                                            o7VarC0 = h0Var2.c0();
                                            if (o7VarC0 != null) {
                                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.e1
                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(Object obj, Object obj2) {
                                                        return y1.K(fVar2, g0Var2, v4Var3, function13, i34, z11, i23, i33, map2, o2Var2, m6Var2, i13, i14, i15, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                                    }
                                                });
                                                return;
                                            }
                                            return;
                                        }
                                        i32 = i14 | ((i14 & 8) == 0 ? h0VarA0.M(m6Var) : h0VarA0.t0(m6Var) ? 4 : 2);
                                    }
                                    i31 = i32;
                                    if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i31 & 3) == 2) ? false : true, i16 & 1)) {
                                    }
                                    o7VarC0 = h0Var2.c0();
                                    if (o7VarC0 != null) {
                                    }
                                }
                                i29 = i28;
                                i30 = i15 & 1024;
                                if (i30 == 0) {
                                }
                                i31 = i32;
                                if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i31 & 3) == 2) ? false : true, i16 & 1)) {
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                }
                            }
                            i27 = i26;
                            i28 = i15 & 512;
                            if (i28 != 0) {
                            }
                            i29 = i28;
                            i30 = i15 & 1024;
                            if (i30 == 0) {
                            }
                            i31 = i32;
                            if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i31 & 3) == 2) ? false : true, i16 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        i25 = i24;
                        i26 = i15 & 256;
                        if (i26 == 0) {
                        }
                        i27 = i26;
                        i28 = i15 & 512;
                        if (i28 != 0) {
                        }
                        i29 = i28;
                        i30 = i15 & 1024;
                        if (i30 == 0) {
                        }
                        i31 = i32;
                        if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i31 & 3) == 2) ? false : true, i16 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    i20 = i10;
                    i21 = i15 & 32;
                    if (i21 != 0) {
                    }
                    i22 = i15 & 64;
                    if (i22 != 0) {
                    }
                    i24 = i15 & 128;
                    if (i24 != 0) {
                    }
                    i25 = i24;
                    i26 = i15 & 256;
                    if (i26 == 0) {
                    }
                    i27 = i26;
                    i28 = i15 & 512;
                    if (i28 != 0) {
                    }
                    i29 = i28;
                    i30 = i15 & 1024;
                    if (i30 == 0) {
                    }
                    i31 = i32;
                    if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i31 & 3) == 2) ? false : true, i16 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function12 = function1;
                i19 = i15 & 16;
                if (i19 == 0) {
                }
                i20 = i10;
                i21 = i15 & 32;
                if (i21 != 0) {
                }
                i22 = i15 & 64;
                if (i22 != 0) {
                }
                i24 = i15 & 128;
                if (i24 != 0) {
                }
                i25 = i24;
                i26 = i15 & 256;
                if (i26 == 0) {
                }
                i27 = i26;
                i28 = i15 & 512;
                if (i28 != 0) {
                }
                i29 = i28;
                i30 = i15 & 1024;
                if (i30 == 0) {
                }
                i31 = i32;
                if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i31 & 3) == 2) ? false : true, i16 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            v4Var2 = v4Var;
            i18 = i15 & 8;
            if (i18 != 0) {
            }
            function12 = function1;
            i19 = i15 & 16;
            if (i19 == 0) {
            }
            i20 = i10;
            i21 = i15 & 32;
            if (i21 != 0) {
            }
            i22 = i15 & 64;
            if (i22 != 0) {
            }
            i24 = i15 & 128;
            if (i24 != 0) {
            }
            i25 = i24;
            i26 = i15 & 256;
            if (i26 == 0) {
            }
            i27 = i26;
            i28 = i15 & 512;
            if (i28 != 0) {
            }
            i29 = i28;
            i30 = i15 & 1024;
            if (i30 == 0) {
            }
            i31 = i32;
            if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i31 & 3) == 2) ? false : true, i16 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        i17 = i15 & 4;
        if (i17 == 0) {
        }
        v4Var2 = v4Var;
        i18 = i15 & 8;
        if (i18 != 0) {
        }
        function12 = function1;
        i19 = i15 & 16;
        if (i19 == 0) {
        }
        i20 = i10;
        i21 = i15 & 32;
        if (i21 != 0) {
        }
        i22 = i15 & 64;
        if (i22 != 0) {
        }
        i24 = i15 & 128;
        if (i24 != 0) {
        }
        i25 = i24;
        i26 = i15 & 256;
        if (i26 == 0) {
        }
        i27 = i26;
        i28 = i15 & 512;
        if (i28 != 0) {
        }
        i29 = i28;
        i30 = i15 & 1024;
        if (i30 == 0) {
        }
        i31 = i32;
        if (h0VarA0.r(((i16 & 306783379) == 306783378 && (i31 & 3) == 2) ? false : true, i16 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:155:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010f  */
    @androidx.compose.runtime.internal.k0(endOffset = 17933, key = -1064305212, startOffset = 17322)
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    @androidx.compose.runtime.q
    @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void z(final androidx.compose.ui.text.f fVar, androidx.compose.ui.g0 g0Var, androidx.compose.ui.text.v4 v4Var, Function1 function1, int i10, boolean z10, int i11, int i12, Map map, androidx.compose.ui.graphics.o2 o2Var, androidx.compose.runtime.h0 h0Var, final int i13, final int i14) {
        int i15;
        androidx.compose.ui.g0 g0Var2;
        int i16;
        androidx.compose.ui.text.v4 v4Var2;
        int i17;
        Function1 function12;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        androidx.compose.runtime.h0 h0Var2;
        final int i28;
        final Map map2;
        final androidx.compose.ui.g0 g0Var3;
        final androidx.compose.ui.text.v4 v4Var3;
        final Function1 function13;
        final int i29;
        final boolean z11;
        final int i30;
        final androidx.compose.ui.graphics.o2 o2Var2;
        androidx.compose.runtime.o7 o7VarC0;
        int i31;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.ui.text.v4 v4Var4;
        int i32;
        int i33;
        boolean z12;
        int i34;
        int i35;
        int i36;
        int i37;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1064305212);
        if ((i13 & 6) == 0) {
            i15 = (h0VarA0.M(fVar) ? 4 : 2) | i13;
        } else {
            i15 = i13;
        }
        int i38 = i14 & 2;
        if (i38 != 0) {
            i15 |= 48;
        } else {
            if ((i13 & 48) == 0) {
                g0Var2 = g0Var;
                i15 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i16 = i14 & 4;
            if (i16 == 0) {
                i15 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i13 & androidx.media3.exoplayer.i5.R0) == 0) {
                    v4Var2 = v4Var;
                    i15 |= h0VarA0.M(v4Var2) ? 256 : 128;
                }
                i17 = i14 & 8;
                if (i17 != 0) {
                    i15 |= 3072;
                } else {
                    if ((i13 & 3072) == 0) {
                        function12 = function1;
                        i15 |= h0VarA0.t0(function12) ? 2048 : 1024;
                    }
                    i18 = i14 & 16;
                    if (i18 == 0) {
                        i15 |= 24576;
                    } else {
                        if ((i13 & 24576) == 0) {
                            i19 = i10;
                            i15 |= h0VarA0.T(i19) ? 16384 : 8192;
                        }
                        i20 = i14 & 32;
                        if (i20 != 0) {
                            i15 |= n.c.f61245m;
                        } else {
                            if ((196608 & i13) == 0) {
                                i15 |= h0VarA0.P(z10) ? 131072 : 65536;
                            }
                            i21 = i14 & 64;
                            if (i21 == 0) {
                                i15 |= 1572864;
                            } else if ((i13 & 1572864) == 0) {
                                i15 |= h0VarA0.T(i11) ? 1048576 : 524288;
                            }
                            i22 = i14 & 128;
                            if (i22 == 0) {
                                i15 |= 12582912;
                            } else {
                                if ((i13 & 12582912) == 0) {
                                    i23 = i22;
                                    i15 |= h0VarA0.T(i12) ? 8388608 : 4194304;
                                }
                                i24 = i14 & 256;
                                if (i24 != 0) {
                                    i15 |= 100663296;
                                } else {
                                    if ((i13 & 100663296) == 0) {
                                        i25 = i24;
                                        i15 |= h0VarA0.t0(map) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                                    }
                                    i26 = i14 & 512;
                                    if (i26 != 0) {
                                        if ((i13 & 805306368) == 0) {
                                            i27 = i26;
                                            i15 |= h0VarA0.t0(o2Var) ? 536870912 : 268435456;
                                        }
                                        if (h0VarA0.r((i15 & 306783379) != 306783378, i15 & 1)) {
                                            if (i38 != 0) {
                                                g0Var4 = androidx.compose.ui.g0.O;
                                                i31 = i20;
                                            } else {
                                                i31 = i20;
                                                g0Var4 = g0Var2;
                                            }
                                            if (i16 != 0) {
                                                androidx.compose.ui.text.v4.f37127d.getClass();
                                                v4Var4 = androidx.compose.ui.text.v4.f37129f;
                                            } else {
                                                v4Var4 = v4Var2;
                                            }
                                            Function1 function14 = i17 != 0 ? null : function12;
                                            if (i18 != 0) {
                                                androidx.compose.ui.text.style.z.f37097b.getClass();
                                                i32 = androidx.compose.ui.text.style.z.f37098c;
                                            } else {
                                                i32 = i19;
                                            }
                                            if (i31 != 0) {
                                                i33 = i23;
                                                z12 = true;
                                            } else {
                                                i33 = i23;
                                                z12 = z10;
                                            }
                                            if (i21 != 0) {
                                                int i39 = i25;
                                                i35 = Integer.MAX_VALUE;
                                                i34 = i39;
                                            } else {
                                                i34 = i25;
                                                i35 = i11;
                                            }
                                            if (i33 != 0) {
                                                i36 = i27;
                                                i37 = 1;
                                            } else {
                                                i36 = i27;
                                                i37 = i12;
                                            }
                                            Map mapZ = i34 != 0 ? MapsKt.z() : map;
                                            androidx.compose.ui.graphics.o2 o2Var3 = i36 != 0 ? null : o2Var;
                                            if (androidx.compose.runtime.j0.G()) {
                                                androidx.compose.runtime.j0.Q(-1064305212, i15, -1, "androidx.compose.foundation.text.BasicText (BasicText.kt:359)");
                                            }
                                            h0Var2 = h0VarA0;
                                            y(fVar, g0Var4, v4Var4, function14, i32, z12, i35, i37, mapZ, o2Var3, null, h0Var2, i15 & 2147483646, 0, 1024);
                                            if (androidx.compose.runtime.j0.G()) {
                                                androidx.compose.runtime.j0.P();
                                            }
                                            g0Var3 = g0Var4;
                                            v4Var3 = v4Var4;
                                            function13 = function14;
                                            i29 = i32;
                                            z11 = z12;
                                            i28 = i35;
                                            i30 = i37;
                                            map2 = mapZ;
                                            o2Var2 = o2Var3;
                                        } else {
                                            h0Var2 = h0VarA0;
                                            h0Var2.E();
                                            i28 = i11;
                                            map2 = map;
                                            g0Var3 = g0Var2;
                                            v4Var3 = v4Var2;
                                            function13 = function12;
                                            i29 = i19;
                                            z11 = z10;
                                            i30 = i12;
                                            o2Var2 = o2Var;
                                        }
                                        o7VarC0 = h0Var2.c0();
                                        if (o7VarC0 != null) {
                                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.foundation.text.o1
                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj, Object obj2) {
                                                    return y1.N(fVar, g0Var3, v4Var3, function13, i29, z11, i28, i30, map2, o2Var2, i13, i14, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                                }
                                            });
                                            return;
                                        }
                                        return;
                                    }
                                    i15 |= 805306368;
                                    i27 = i26;
                                    if (h0VarA0.r((i15 & 306783379) != 306783378, i15 & 1)) {
                                    }
                                    o7VarC0 = h0Var2.c0();
                                    if (o7VarC0 != null) {
                                    }
                                }
                                i25 = i24;
                                i26 = i14 & 512;
                                if (i26 != 0) {
                                }
                                i27 = i26;
                                if (h0VarA0.r((i15 & 306783379) != 306783378, i15 & 1)) {
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                }
                            }
                            i23 = i22;
                            i24 = i14 & 256;
                            if (i24 != 0) {
                            }
                            i25 = i24;
                            i26 = i14 & 512;
                            if (i26 != 0) {
                            }
                            i27 = i26;
                            if (h0VarA0.r((i15 & 306783379) != 306783378, i15 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        i21 = i14 & 64;
                        if (i21 == 0) {
                        }
                        i22 = i14 & 128;
                        if (i22 == 0) {
                        }
                        i23 = i22;
                        i24 = i14 & 256;
                        if (i24 != 0) {
                        }
                        i25 = i24;
                        i26 = i14 & 512;
                        if (i26 != 0) {
                        }
                        i27 = i26;
                        if (h0VarA0.r((i15 & 306783379) != 306783378, i15 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    i19 = i10;
                    i20 = i14 & 32;
                    if (i20 != 0) {
                    }
                    i21 = i14 & 64;
                    if (i21 == 0) {
                    }
                    i22 = i14 & 128;
                    if (i22 == 0) {
                    }
                    i23 = i22;
                    i24 = i14 & 256;
                    if (i24 != 0) {
                    }
                    i25 = i24;
                    i26 = i14 & 512;
                    if (i26 != 0) {
                    }
                    i27 = i26;
                    if (h0VarA0.r((i15 & 306783379) != 306783378, i15 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function12 = function1;
                i18 = i14 & 16;
                if (i18 == 0) {
                }
                i19 = i10;
                i20 = i14 & 32;
                if (i20 != 0) {
                }
                i21 = i14 & 64;
                if (i21 == 0) {
                }
                i22 = i14 & 128;
                if (i22 == 0) {
                }
                i23 = i22;
                i24 = i14 & 256;
                if (i24 != 0) {
                }
                i25 = i24;
                i26 = i14 & 512;
                if (i26 != 0) {
                }
                i27 = i26;
                if (h0VarA0.r((i15 & 306783379) != 306783378, i15 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            v4Var2 = v4Var;
            i17 = i14 & 8;
            if (i17 != 0) {
            }
            function12 = function1;
            i18 = i14 & 16;
            if (i18 == 0) {
            }
            i19 = i10;
            i20 = i14 & 32;
            if (i20 != 0) {
            }
            i21 = i14 & 64;
            if (i21 == 0) {
            }
            i22 = i14 & 128;
            if (i22 == 0) {
            }
            i23 = i22;
            i24 = i14 & 256;
            if (i24 != 0) {
            }
            i25 = i24;
            i26 = i14 & 512;
            if (i26 != 0) {
            }
            i27 = i26;
            if (h0VarA0.r((i15 & 306783379) != 306783378, i15 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i16 = i14 & 4;
        if (i16 == 0) {
        }
        v4Var2 = v4Var;
        i17 = i14 & 8;
        if (i17 != 0) {
        }
        function12 = function1;
        i18 = i14 & 16;
        if (i18 == 0) {
        }
        i19 = i10;
        i20 = i14 & 32;
        if (i20 != 0) {
        }
        i21 = i14 & 64;
        if (i21 == 0) {
        }
        i22 = i14 & 128;
        if (i22 == 0) {
        }
        i23 = i22;
        i24 = i14 & 256;
        if (i24 != 0) {
        }
        i25 = i24;
        i26 = i14 & 512;
        if (i26 != 0) {
        }
        i27 = i26;
        if (h0VarA0.r((i15 & 306783379) != 306783378, i15 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }
}