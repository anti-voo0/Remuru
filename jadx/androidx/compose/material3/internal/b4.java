package androidx.compose.material3.internal;

import androidx.compose.animation.core.n3;
import androidx.compose.foundation.layout.g8;
import androidx.compose.material.sb;
import androidx.compose.material.xo;
import androidx.compose.material3.f7;
import androidx.compose.material3.internal.b4;
import androidx.compose.material3.j40;
import androidx.compose.material3.jm;
import androidx.compose.material3.ka0;
import androidx.compose.material3.qj;
import androidx.compose.material3.u40;
import androidx.compose.material3.v40;
import androidx.compose.material3.w40;
import androidx.compose.material3.wq;
import androidx.compose.material3.xi;
import androidx.compose.runtime.d9;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.h0;
import androidx.compose.runtime.h6;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.n6;
import androidx.compose.runtime.o7;
import androidx.compose.runtime.q9;
import androidx.compose.runtime.t8;
import androidx.compose.runtime.y8;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.graphics.h2;
import androidx.compose.ui.graphics.j5;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.compose.ui.text.v4;
import androidx.compose.ui.text.w4;
import androidx.media3.exoplayer.i5;
import androidx.profileinstaller.n;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ULong;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function7;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.PropertyReference0Impl;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextFieldImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0018\u0002\n\u0002\b\b\u001a\u009b\u0002\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0011\u0010\u0007\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u00062\u0006\u0010\t\u001a\u00020\b2\u001e\u0010\r\u001a\u001a\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n¢\u0006\u0002\b\u0006¢\u0006\u0002\b\f2\u0013\u0010\u000e\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u00062\u0013\u0010\u000f\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u00062\u0013\u0010\u0010\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u00062\u0013\u0010\u0011\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u00062\u0013\u0010\u0012\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u00062\u0013\u0010\u0013\u001a\u000f\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0002\b\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0011\u0010\u001e\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006H\u0001¢\u0006\u0004\b\u001f\u0010 \u001a2\u0010&\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\u0006\u0010$\u001a\u00020#2\u0011\u0010%\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006H\u0003¢\u0006\u0004\b&\u0010'\u001a*\u0010(\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020!2\u0011\u0010%\u001a\r\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0002\b\u0006H\u0003¢\u0006\u0004\b(\u0010)\u001a#\u0010-\u001a\u00020**\u00020*2\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010,\u001a\u00020+H\u0000¢\u0006\u0004\b-\u0010.\u001a#\u00103\u001a\u00020**\u00020*2\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0000¢\u0006\u0004\b3\u00104\u001a!\u00107\u001a\u00020**\u00020*2\f\u00106\u001a\b\u0012\u0004\u0012\u0002050\u0004H\u0000¢\u0006\u0004\b7\u00108\u001aÔ\u0001\u0010I\u001a\u00020\u00052\u0006\u0010:\u001a\u0002092\u0006\u0010;\u001a\u00020!2\u0006\u0010<\u001a\u00020!2\u0006\u0010=\u001a\u00020!2\u0006\u0010>\u001a\u00020\u00142\u0099\u0001\u0010%\u001a\u0094\u0001\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020A0@¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(D\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020!0@¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(E\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020!0@¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(F\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020A0@¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(G\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020A0@¢\u0006\f\bB\u0012\b\bC\u0012\u0004\b\b(H\u0012\u0004\u0012\u00020\u00050?¢\u0006\u0002\b\u0006H\u0083\b¢\u0006\u0004\bI\u0010J\u001aE\u0010O\u001a\b\u0012\u0004\u0012\u00020N0@2\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00142\u0006\u0010K\u001a\u00020\u00142\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010L\u001a\u0002052\u0006\u0010M\u001a\u000205H\u0001¢\u0006\u0004\bO\u0010P\u001a\u000f\u0010Q\u001a\u000205H\u0001¢\u0006\u0004\bQ\u0010R\u001a\u000f\u0010S\u001a\u000205H\u0001¢\u0006\u0004\bS\u0010R\"\u0014\u0010V\u001a\u00020+8\u0000X\u0080T¢\u0006\u0006\n\u0004\bT\u0010U\"\u0014\u0010X\u001a\u00020+8\u0000X\u0080T¢\u0006\u0006\n\u0004\bW\u0010U\"\u0014\u0010Z\u001a\u00020+8\u0000X\u0080T¢\u0006\u0006\n\u0004\bY\u0010U\"\u0014\u0010\\\u001a\u00020+8\u0000X\u0080T¢\u0006\u0006\n\u0004\b[\u0010U\"\u0014\u0010^\u001a\u00020+8\u0000X\u0080T¢\u0006\u0006\n\u0004\b]\u0010U\"\u0014\u0010`\u001a\u00020+8\u0000X\u0080T¢\u0006\u0006\n\u0004\b_\u0010U\"\u0014\u0010b\u001a\u00020+8\u0000X\u0080T¢\u0006\u0006\n\u0004\ba\u0010U\"\u0014\u0010d\u001a\u00020+8\u0000X\u0080T¢\u0006\u0006\n\u0004\bc\u0010U\"\u0014\u0010f\u001a\u00020+8\u0000X\u0080T¢\u0006\u0006\n\u0004\be\u0010U\"\u001a\u0010k\u001a\u0002058\u0000X\u0080\u0004¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u001a\u0010n\u001a\u0002058\u0000X\u0080\u0004¢\u0006\f\n\u0004\bl\u0010h\u001a\u0004\bm\u0010j\"\u001a\u0010p\u001a\u0002058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010h\u001a\u0004\bo\u0010j\"\u001a\u0010s\u001a\u0002058\u0000X\u0080\u0004¢\u0006\f\n\u0004\bq\u0010h\u001a\u0004\br\u0010j\"\u001a\u0010v\u001a\u0002058\u0000X\u0080\u0004¢\u0006\f\n\u0004\bt\u0010h\u001a\u0004\bu\u0010j\"\u001a\u0010y\u001a\u0002058\u0000X\u0080\u0004¢\u0006\f\n\u0004\bw\u0010h\u001a\u0004\bx\u0010j\"\u001a\u0010{\u001a\u0002058\u0000X\u0080\u0004¢\u0006\f\n\u0004\bz\u0010h\u001a\u0004\bh\u0010j\"\u001a\u0010~\u001a\u0002058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b|\u0010h\u001a\u0004\b}\u0010j\"\u0019\u0010>\u001a\u00020\u0014*\u00020\b8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u001c\u0010\u0084\u0001\u001a\u00030\u0081\u0001*\u00020\b8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0082\u0001\u0010\u0083\u0001\"\u001c\u0010\u0086\u0001\u001a\u00030\u0081\u0001*\u00020\b8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0085\u0001\u0010\u0083\u0001¨\u0006\u0089\u0001²\u0006\r\u0010\u0087\u0001\u001a\u00020\u00148\nX\u008a\u0084\u0002²\u0006\r\u0010\u0088\u0001\u001a\u00020\u00148\nX\u008a\u0084\u0002"}, d2 = {"Landroidx/compose/material3/internal/f4;", "type", "", "visualText", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "innerTextField", "Landroidx/compose/material3/v40;", "labelPosition", "Lkotlin/Function1;", "Landroidx/compose/material3/w40;", "Lkotlin/ExtensionFunctionType;", "label", "placeholder", "leadingIcon", "trailingIcon", "prefix", "suffix", "supportingText", "", "singleLine", "enabled", "isError", "Landroidx/compose/foundation/interaction/h;", "interactionSource", "Landroidx/compose/foundation/layout/g8;", "contentPadding", "Landroidx/compose/material3/j40;", "colors", "container", "l", "(Landroidx/compose/material3/internal/f4;Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/v40;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZZZLandroidx/compose/foundation/interaction/h;Landroidx/compose/foundation/layout/g8;Landroidx/compose/material3/j40;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/graphics/h2;", "contentColor", "Landroidx/compose/ui/text/v4;", "textStyle", "content", "s", "(JLandroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "t", "(JLkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;I)V", "Landroidx/compose/ui/g0;", "", "defaultErrorMessage", "A", "(Landroidx/compose/ui/g0;ZLjava/lang/String;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/graphics/o2;", "color", "Landroidx/compose/ui/graphics/j5;", "shape", "O", "(Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/o2;Landroidx/compose/ui/graphics/j5;)Landroidx/compose/ui/g0;", "Landroidx/compose/ui/unit/i;", "minHeight", "S", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/g0;", "Landroidx/compose/material3/internal/r2;", "inputState", "focusedLabelTextStyleColor", "unfocusedLabelTextStyleColor", "labelColor", "showExpandedLabel", "Lkotlin/Function5;", "Landroidx/compose/runtime/d9;", "", "Lkotlin/ParameterName;", "name", "labelProgress", "labelTextStyleColor", "labelContentColor", "placeholderOpacity", "prefixSuffixOpacity", "w", "(Landroidx/compose/material3/internal/r2;JJJZLkotlin/jvm/functions/Function7;Landroidx/compose/runtime/h0;I)V", "focused", "focusedBorderThickness", "unfocusedBorderThickness", "Landroidx/compose/foundation/l1;", "z", "(ZZZLandroidx/compose/material3/j40;FFLandroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "R", "(Landroidx/compose/runtime/h0;I)F", "N", "a", "Ljava/lang/String;", "TextFieldId", "b", "PlaceholderId", "c", "LabelId", "d", "LeadingId", "e", "TrailingId", "f", "PrefixId", "g", "SuffixId", "h", "SupportingId", "i", "ContainerId", "j", "F", "M", "()F", "TextFieldPadding", "k", "D", "AboveLabelHorizontalPadding", "C", "AboveLabelBottomPadding", "m", "L", "SupportingTopPadding", "n", "J", "PrefixSuffixTextPadding", "o", "H", "MinTextLineHeight", "p", "MinFocusedLabelLineHeight", "q", "G", "MinSupportingTextLineHeight", "K", "(Landroidx/compose/material3/v40;)Z", "Landroidx/compose/ui/e$b;", "I", "(Landroidx/compose/material3/v40;)Landroidx/compose/ui/e$b;", "minimizedAlignment", "E", "expandedAlignment", "showPlaceholder", "showPrefixSuffix", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextFieldImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n+ 3 Transition.kt\nandroidx/compose/animation/core/TransitionKt\n+ 4 Transition.kt\nandroidx/compose/animation/TransitionKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 7 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 8 Dp.kt\nandroidx/compose/ui/unit/Dp\n+ 9 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 11 Size.kt\nandroidx/compose/ui/geometry/Size\n+ 12 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 13 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n+ 14 Size.kt\nandroidx/compose/ui/geometry/SizeKt\n*L\n1#1,543:1\n382#1,10:548\n392#1,4:562\n390#1,14:570\n417#1,4:587\n401#1:595\n425#1,2:596\n429#1,4:601\n424#1:609\n436#1,5:610\n442#1,3:617\n437#1:635\n450#1,4:636\n448#1,14:643\n463#1:687\n646#2:544\n635#2:545\n646#2:546\n635#2:547\n1925#3:558\n1832#3,3:559\n1835#3,4:566\n1832#3,3:584\n1835#3,4:591\n1832#3,3:598\n1835#3,4:605\n1832#3,7:628\n1925#3:688\n1832#3,7:689\n1925#3:696\n1832#3,7:697\n1925#3:704\n1832#3,7:705\n1832#3,7:722\n1832#3,7:739\n67#4,2:615\n69#4:620\n71#4:627\n69#4,3:640\n67#4,3:712\n71#4:721\n67#4,3:729\n71#4:738\n1247#5,6:621\n1282#5,6:657\n1282#5,6:663\n1282#5,6:669\n1282#5,6:675\n1282#5,6:681\n1247#5,6:715\n1247#5,6:732\n75#6:746\n75#6:760\n102#7:747\n113#7:748\n113#7:758\n152#7:759\n113#7:781\n113#7:782\n113#7:783\n113#7:784\n113#7:785\n113#7:786\n113#7:787\n113#7:788\n52#8,9:749\n60#8:762\n1#9:761\n85#10:763\n85#10:764\n57#11:765\n61#11:768\n57#11:771\n61#11:774\n60#12:766\n70#12:769\n60#12:772\n70#12:775\n53#12,3:778\n22#13:767\n22#13:770\n22#13:773\n22#13:776\n33#14:777\n*S KotlinDebug\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt\n*L\n117#1:548,10\n117#1:562,4\n117#1:570,14\n117#1:587,4\n117#1:595\n117#1:596,2\n117#1:601,4\n117#1:609\n117#1:610,5\n117#1:617,3\n117#1:635\n117#1:636,4\n117#1:643,14\n117#1:687\n121#1:544\n121#1:545\n125#1:546\n125#1:547\n117#1:558\n117#1:559,3\n117#1:566,4\n117#1:584,3\n117#1:591,4\n117#1:598,3\n117#1:605,4\n117#1:628,7\n391#1:688\n391#1:689,7\n402#1:696\n402#1:697,7\n425#1:704\n425#1:705,7\n438#1:722,7\n450#1:739,7\n117#1:615,2\n117#1:620\n117#1:627\n117#1:640,3\n438#1:712,3\n438#1:721\n450#1:729,3\n450#1:738\n117#1:621,6\n131#1:657,6\n156#1:663,6\n173#1:669,6\n254#1:675,6\n280#1:681,6\n438#1:715,6\n450#1:732,6\n522#1:746\n532#1:760\n523#1:747\n523#1:748\n524#1:758\n524#1:759\n535#1:781\n536#1:782\n537#1:783\n538#1:784\n539#1:785\n540#1:786\n541#1:787\n542#1:788\n524#1:749,9\n532#1:762\n156#1:763\n173#1:764\n285#1:765\n286#1:768\n288#1:771\n289#1:774\n285#1:766\n286#1:769\n288#1:772\n289#1:775\n291#1:778,3\n285#1:767\n286#1:770\n288#1:773\n289#1:776\n291#1:777\n*E\n"})
public final class b4 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f23060j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f23061k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final float f23062l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final float f23063m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final float f23066p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final float f23067q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    public static final String f23051a = "TextField";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final String f23052b = "Hint";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    public static final String f23053c = "Label";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    public static final String f23054d = "Leading";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    public static final String f23055e = "Trailing";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    public static final String f23056f = "Prefix";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    public static final String f23057g = "Suffix";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    public static final String f23058h = "Supporting";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    public static final String f23059i = "Container";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final float f23064n = 2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final float f23065o = 24;

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt$CommonDecorationBox$3$borderContainerWithId$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,543:1\n70#2:544\n67#2,9:545\n77#2:584\n79#3,6:554\n86#3,3:569\n89#3,2:578\n93#3:583\n347#4,9:560\n356#4,3:580\n4206#5,6:572\n*S KotlinDebug\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt$CommonDecorationBox$3$borderContainerWithId$1\n*L\n256#1:544\n256#1:545,9\n256#1:584\n256#1:554,6\n256#1:569,3\n256#1:578,2\n256#1:583\n256#1:560,9\n256#1:580,3\n256#1:572,6\n*E\n"})
    static final class c implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ e5<o0.n> f23068a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v40 f23069b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ g8 f23070c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f23071d;

        /* JADX WARN: Multi-variable type inference failed */
        c(e5<o0.n> e5Var, v40 v40Var, g8 g8Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f23068a = e5Var;
            this.f23069b = v40Var;
            this.f23070c = g8Var;
            this.f23071d = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(528115858, i10, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:255)");
            }
            androidx.compose.ui.g0 g0VarP = wq.p(androidx.compose.ui.layout.n0.b(androidx.compose.ui.g0.O, "Container"), new MutablePropertyReference0Impl(this.f23068a) { // from class: androidx.compose.material3.internal.b4.c.a
                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((e5) this.receiver).getValue();
                }

                @Override // kotlin.jvm.internal.MutablePropertyReference0Impl, kotlin.reflect.KMutableProperty0
                public void set(Object obj) {
                    ((e5) this.receiver).setValue(obj);
                }
            }, b4.I(this.f23069b), this.f23070c);
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f23071d;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), true);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarP);
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            if (sb.a(function2, h0Var, androidx.compose.material.j.a(aVar, h0Var, g0VarN, 0))) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt$CommonDecorationBox$3$containerWithId$1\n+ 2 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,543:1\n70#2:544\n67#2,9:545\n77#2:584\n79#3,6:554\n86#3,3:569\n89#3,2:578\n93#3:583\n347#4,9:560\n356#4,3:580\n4206#5,6:572\n*S KotlinDebug\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt$CommonDecorationBox$3$containerWithId$1\n*L\n230#1:544\n230#1:545,9\n230#1:584\n230#1:554,6\n230#1:569,3\n230#1:578,2\n230#1:583\n230#1:560,9\n230#1:580,3\n230#1:572,6\n*E\n"})
    static final class d implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f23072a;

        /* JADX WARN: Multi-variable type inference failed */
        d(Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f23072a = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1729858187, i10, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:229)");
            }
            androidx.compose.ui.g0 g0VarB = androidx.compose.ui.layout.n0.b(androidx.compose.ui.g0.O, "Container");
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f23072a;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), true);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarB);
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            if (sb.a(function2, h0Var, androidx.compose.material.j.a(aVar, h0Var, g0VarN, 0))) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class e implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ v4 f23073a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v4 f23074b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ d9<Float> f23075c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d9<androidx.compose.ui.graphics.h2> f23076d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f23077e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ d9<androidx.compose.ui.graphics.h2> f23078f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ Function3<w40, androidx.compose.runtime.h0, Integer, Unit> f23079g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ l f23080h;

        /* JADX INFO: compiled from: TextFieldImpl.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        static final class a implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ Function3<w40, androidx.compose.runtime.h0, Integer, Unit> f23081a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ l f23082b;

            /* JADX WARN: Multi-variable type inference failed */
            a(Function3<? super w40, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, l lVar) {
                this.f23081a = function3;
                this.f23082b = lVar;
            }

            @androidx.compose.runtime.q
            @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
            public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
                if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                    h0Var.E();
                    return;
                }
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.Q(1157484991, i10, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:147)");
                }
                this.f23081a.r(this.f23082b, h0Var, 6);
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
                d(h0Var, num.intValue());
                return Unit.f107790a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        e(v4 v4Var, v4 v4Var2, d9<Float> d9Var, d9<androidx.compose.ui.graphics.h2> d9Var2, boolean z10, d9<androidx.compose.ui.graphics.h2> d9Var3, Function3<? super w40, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, l lVar) {
            this.f23073a = v4Var;
            this.f23074b = v4Var2;
            this.f23075c = d9Var;
            this.f23076d = d9Var2;
            this.f23077e = z10;
            this.f23078f = d9Var3;
            this.f23079g = function3;
            this.f23080h = lVar;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1076580032, i10, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:139)");
            }
            v4 v4VarC = w4.c(this.f23073a, this.f23074b, this.f23075c.getValue().floatValue());
            boolean z10 = this.f23077e;
            d9<androidx.compose.ui.graphics.h2> d9Var = this.f23078f;
            if (z10) {
                v4VarC = v4.m(v4VarC, d9Var.getValue().M(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
            }
            b4.s(this.f23076d.getValue().M(), v4VarC, androidx.compose.runtime.internal.a0.e(1157484991, true, new a(this.f23079g, this.f23080h), h0Var, 54), h0Var, i5.R0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class f implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f23083a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f23084b;

        /* JADX WARN: Multi-variable type inference failed */
        f(long j10, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f23083a = j10;
            this.f23084b = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1736293487, i10, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:205)");
            }
            b4.t(this.f23083a, this.f23084b, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt$CommonDecorationBox$3$decoratedPlaceholder$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,543:1\n1282#2,6:544\n70#3:550\n67#3,9:551\n77#3:590\n79#4,6:560\n86#4,3:575\n89#4,2:584\n93#4:589\n347#5,9:566\n356#5,3:586\n4206#6,6:578\n*S KotlinDebug\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt$CommonDecorationBox$3$decoratedPlaceholder$1\n*L\n162#1:544,6\n162#1:550\n162#1:551,9\n162#1:590\n162#1:560,6\n162#1:575,3\n162#1:584,2\n162#1:589\n162#1:566,9\n162#1:586,3\n162#1:578,6\n*E\n"})
    static final class g implements Function3<androidx.compose.ui.g0, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d9<Float> f23085a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f23086b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ v4 f23087c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f23088d;

        /* JADX WARN: Multi-variable type inference failed */
        g(d9<Float> d9Var, long j10, v4 v4Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f23085a = d9Var;
            this.f23086b = j10;
            this.f23087c = v4Var;
            this.f23088d = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit h(d9 d9Var, androidx.compose.ui.graphics.j3 j3Var) {
            j3Var.setAlpha(((Number) d9Var.getValue()).floatValue());
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, int i10) {
            if ((i10 & 6) == 0) {
                i10 |= h0Var.M(g0Var) ? 4 : 2;
            }
            if (!h0Var.r((i10 & 19) != 18, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1405547205, i10, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:161)");
            }
            boolean zM = h0Var.M(this.f23085a);
            final d9<Float> d9Var = this.f23085a;
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material3.internal.c4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return b4.g.h(d9Var, (androidx.compose.ui.graphics.j3) obj);
                    }
                };
                h0Var.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarC = androidx.compose.ui.graphics.i3.c(g0Var, (Function1) objR0);
            long j10 = this.f23086b;
            v4 v4Var = this.f23087c;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f23088d;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarC);
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            q9.o(h0Var, g0VarN, aVar.g());
            b4.s(j10, v4Var, function2, h0Var, 0);
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(androidx.compose.ui.g0 g0Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            e(g0Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt$CommonDecorationBox$3$decoratedPrefix$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,543:1\n1282#2,6:544\n70#3:550\n67#3,9:551\n77#3:590\n79#4,6:560\n86#4,3:575\n89#4,2:584\n93#4:589\n347#5,9:566\n356#5,3:586\n4206#6,6:578\n*S KotlinDebug\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt$CommonDecorationBox$3$decoratedPrefix$1\n*L\n179#1:544,6\n179#1:550\n179#1:551,9\n179#1:590\n179#1:560,6\n179#1:575,3\n179#1:584,2\n179#1:589\n179#1:566,9\n179#1:586,3\n179#1:578,6\n*E\n"})
    static final class h implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d9<Float> f23089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f23090b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ v4 f23091c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f23092d;

        /* JADX WARN: Multi-variable type inference failed */
        h(d9<Float> d9Var, long j10, v4 v4Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f23089a = d9Var;
            this.f23090b = j10;
            this.f23091c = v4Var;
            this.f23092d = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit h(d9 d9Var, androidx.compose.ui.graphics.j3 j3Var) {
            j3Var.setAlpha(((Number) d9Var.getValue()).floatValue());
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(606594655, i10, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:178)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            boolean zM = h0Var.M(this.f23089a);
            final d9<Float> d9Var = this.f23089a;
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material3.internal.d4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return b4.h.h(d9Var, (androidx.compose.ui.graphics.j3) obj);
                    }
                };
                h0Var.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarC = androidx.compose.ui.graphics.i3.c(aVar, (Function1) objR0);
            long j10 = this.f23090b;
            v4 v4Var = this.f23091c;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f23092d;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarC);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            q9.o(h0Var, g0VarN, aVar2.g());
            b4.s(j10, v4Var, function2, h0Var, 0);
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            e(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTextFieldImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt$CommonDecorationBox$3$decoratedSuffix$1\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,543:1\n1282#2,6:544\n70#3:550\n67#3,9:551\n77#3:590\n79#4,6:560\n86#4,3:575\n89#4,2:584\n93#4:589\n347#5,9:566\n356#5,3:586\n4206#6,6:578\n*S KotlinDebug\n*F\n+ 1 TextFieldImpl.kt\nandroidx/compose/material3/internal/TextFieldImplKt$CommonDecorationBox$3$decoratedSuffix$1\n*L\n193#1:544,6\n193#1:550\n193#1:551,9\n193#1:590\n193#1:560,6\n193#1:575,3\n193#1:584,2\n193#1:589\n193#1:566,9\n193#1:586,3\n193#1:578,6\n*E\n"})
    static final class i implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d9<Float> f23093a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f23094b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ v4 f23095c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f23096d;

        /* JADX WARN: Multi-variable type inference failed */
        i(d9<Float> d9Var, long j10, v4 v4Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f23093a = d9Var;
            this.f23094b = j10;
            this.f23095c = v4Var;
            this.f23096d = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit h(d9 d9Var, androidx.compose.ui.graphics.j3 j3Var) {
            j3Var.setAlpha(((Number) d9Var.getValue()).floatValue());
            return Unit.f107790a;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void e(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-45078754, i10, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous> (TextFieldImpl.kt:192)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            boolean zM = h0Var.M(this.f23093a);
            final d9<Float> d9Var = this.f23093a;
            Object objR0 = h0Var.r0();
            if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                objR0 = new Function1() { // from class: androidx.compose.material3.internal.e4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return b4.i.h(d9Var, (androidx.compose.ui.graphics.j3) obj);
                    }
                };
                h0Var.h0(objR0);
            }
            androidx.compose.ui.g0 g0VarC = androidx.compose.ui.graphics.i3.c(aVar, (Function1) objR0);
            long j10 = this.f23094b;
            v4 v4Var = this.f23095c;
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f23096d;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(androidx.compose.ui.e.f31990a.C(), false);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarC);
            g.a aVar2 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar2.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar2, h0Var, f1VarK, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            q9.o(h0Var, g0VarN, aVar2.g());
            b4.s(j10, v4Var, function2, h0Var, 0);
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            e(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class j implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f23097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ v4 f23098b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f23099c;

        /* JADX WARN: Multi-variable type inference failed */
        j(long j10, v4 v4Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f23097a = j10;
            this.f23098b = v4Var;
            this.f23099c = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(837168720, i10, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:218)");
            }
            b4.s(this.f23097a, this.f23098b, this.f23099c, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class k implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ long f23100a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f23101b;

        /* JADX WARN: Multi-variable type inference failed */
        k(long j10, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f23100a = j10;
            this.f23101b = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1334518521, i10, -1, "androidx.compose.material3.internal.CommonDecorationBox.<anonymous>.<anonymous>.<anonymous> (TextFieldImpl.kt:211)");
            }
            b4.t(this.f23100a, this.f23101b, h0Var, 0);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"androidx/compose/material3/internal/b4$l", "Landroidx/compose/material3/w40;", "", "a", "()F", "labelMinimizedProgress", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class l implements w40 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d9<Float> f23102a;

        l(d9<Float> d9Var) {
            this.f23102a = d9Var;
        }

        @Override // androidx.compose.material3.w40
        public float a() {
            return this.f23102a.getValue().floatValue();
        }
    }

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class m implements Function3<n3.b<r2>, androidx.compose.runtime.h0, Integer, androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> f23103a;

        public m(androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> z0Var) {
            this.f23103a = z0Var;
        }

        @androidx.compose.runtime.q
        public final androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> d(n3.b<r2> bVar, androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(1190923886);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1190923886, i10, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:450)");
            }
            androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> z0Var = this.f23103a;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return z0Var;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> r(n3.b<r2> bVar, androidx.compose.runtime.h0 h0Var, Integer num) {
            return d(bVar, h0Var, num.intValue());
        }
    }

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class n implements Function3<n3.b<r2>, androidx.compose.runtime.h0, Integer, androidx.compose.animation.core.z0<Float>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.z0<Float> f23104a;

        public n(androidx.compose.animation.core.z0<Float> z0Var) {
            this.f23104a = z0Var;
        }

        @androidx.compose.runtime.q
        public final androidx.compose.animation.core.z0<Float> d(n3.b<r2> bVar, androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(-709912974);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-709912974, i10, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:390)");
            }
            androidx.compose.animation.core.z0<Float> z0Var = this.f23104a;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return z0Var;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ androidx.compose.animation.core.z0<Float> r(n3.b<r2> bVar, androidx.compose.runtime.h0 h0Var, Integer num) {
            return d(bVar, h0Var, num.intValue());
        }
    }

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class o implements Function3<n3.b<r2>, androidx.compose.runtime.h0, Integer, androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> f23105a;

        public o(androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> z0Var) {
            this.f23105a = z0Var;
        }

        @androidx.compose.runtime.q
        public final androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> d(n3.b<r2> bVar, androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(1954111929);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1954111929, i10, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:438)");
            }
            androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> z0Var = this.f23105a;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return z0Var;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ androidx.compose.animation.core.z0<androidx.compose.ui.graphics.h2> r(n3.b<r2> bVar, androidx.compose.runtime.h0 h0Var, Integer num) {
            return d(bVar, h0Var, num.intValue());
        }
    }

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class p implements Function3<n3.b<r2>, androidx.compose.runtime.h0, Integer, androidx.compose.animation.core.z0<Float>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.z0<Float> f23106a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.z0<Float> f23107b;

        public p(androidx.compose.animation.core.z0<Float> z0Var, androidx.compose.animation.core.z0<Float> z0Var2) {
            this.f23106a = z0Var;
            this.f23107b = z0Var2;
        }

        @androidx.compose.runtime.q
        public final androidx.compose.animation.core.z0<Float> d(n3.b<r2> bVar, androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(-984009111);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-984009111, i10, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:404)");
            }
            r2 r2Var = r2.Focused;
            r2 r2Var2 = r2.UnfocusedEmpty;
            androidx.compose.animation.core.z0<Float> z0Var = bVar.f(r2Var, r2Var2) ? this.f23106a : (bVar.f(r2Var2, r2Var) || bVar.f(r2.UnfocusedNotEmpty, r2Var2)) ? this.f23107b : this.f23106a;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return z0Var;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ androidx.compose.animation.core.z0<Float> r(n3.b<r2> bVar, androidx.compose.runtime.h0 h0Var, Integer num) {
            return d(bVar, h0Var, num.intValue());
        }
    }

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public static final class q implements Function3<n3.b<r2>, androidx.compose.runtime.h0, Integer, androidx.compose.animation.core.z0<Float>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.animation.core.z0<Float> f23108a;

        public q(androidx.compose.animation.core.z0<Float> z0Var) {
            this.f23108a = z0Var;
        }

        @androidx.compose.runtime.q
        public final androidx.compose.animation.core.z0<Float> d(n3.b<r2> bVar, androidx.compose.runtime.h0 h0Var, int i10) {
            h0Var.N(2126293195);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(2126293195, i10, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:426)");
            }
            androidx.compose.animation.core.z0<Float> z0Var = this.f23108a;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
            h0Var.J();
            return z0Var;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ androidx.compose.animation.core.z0<Float> r(n3.b<r2> bVar, androidx.compose.runtime.h0 h0Var, Integer num) {
            return d(bVar, h0Var, num.intValue());
        }
    }

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    public /* synthetic */ class r {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23109a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f23110b;

        static {
            int[] iArr = new int[f4.values().length];
            try {
                iArr[f4.Filled.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[f4.Outlined.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f23109a = iArr;
            int[] iArr2 = new int[r2.values().length];
            try {
                iArr2[r2.Focused.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[r2.UnfocusedEmpty.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[r2.UnfocusedNotEmpty.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f23110b = iArr2;
        }
    }

    /* JADX INFO: compiled from: TextFieldImpl.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class s implements o2, FunctionAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final /* synthetic */ Function0 f23111a;

        s(Function0 function0) {
            this.f23111a = function0;
        }

        public final boolean equals(@qd.m Object obj) {
            if ((obj instanceof o2) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.g(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @qd.l
        public final Function<?> getFunctionDelegate() {
            return this.f23111a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.compose.material3.internal.o2
        public final /* synthetic */ float invoke() {
            return ((Number) this.f23111a.invoke()).floatValue();
        }
    }

    static {
        float f10 = 16;
        f23060j = f10;
        float f11 = 4;
        f23061k = f11;
        f23062l = f11;
        f23063m = f11;
        f23066p = f10;
        f23067q = f10;
    }

    @qd.l
    public static final androidx.compose.ui.g0 A(@qd.l androidx.compose.ui.g0 g0Var, boolean z10, @qd.l final String str) {
        return z10 ? androidx.compose.ui.semantics.y.f(g0Var, false, new Function1() { // from class: androidx.compose.material3.internal.x3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return b4.g(str, (androidx.compose.ui.semantics.k0) obj);
            }
        }, 1, null) : g0Var;
    }

    private static final Unit B(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.q(k0Var, str);
        return Unit.f107790a;
    }

    public static final float C() {
        return f23062l;
    }

    public static final float D() {
        return f23061k;
    }

    @qd.l
    public static final e.b E(@qd.l v40 v40Var) {
        if (v40Var instanceof v40.a) {
            return ((v40.a) v40Var).a();
        }
        if (v40Var instanceof v40.b) {
            return ((v40.b) v40Var).b();
        }
        throw new IllegalArgumentException("Unknown position: " + v40Var);
    }

    public static final float F() {
        return f23066p;
    }

    public static final float G() {
        return f23067q;
    }

    public static final float H() {
        return f23065o;
    }

    @qd.l
    public static final e.b I(@qd.l v40 v40Var) {
        if (v40Var instanceof v40.a) {
            return ((v40.a) v40Var).a();
        }
        if (v40Var instanceof v40.b) {
            return ((v40.b) v40Var).c();
        }
        throw new IllegalArgumentException("Unknown position: " + v40Var);
    }

    public static final float J() {
        return f23064n;
    }

    private static final boolean K(v40 v40Var) {
        return (v40Var instanceof v40.b) && !((v40.b) v40Var).a();
    }

    public static final float L() {
        return f23063m;
    }

    public static final float M() {
        return f23060j;
    }

    @androidx.compose.runtime.q
    public static final float N(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1251545215, i10, -1, "androidx.compose.material3.internal.minimizedLabelHalfHeight (TextFieldImpl.kt:527)");
        }
        long jI = qj.f26453a.e(h0Var, 6).i().I();
        long jA = c0.d3.f66934a.A();
        if (!androidx.compose.ui.unit.a0.q(jI)) {
            jI = jA;
        }
        float fH = ((androidx.compose.ui.unit.e) h0Var.f0(androidx.compose.ui.platform.o1.m())).H(jI) / 2;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return fH;
    }

    @qd.l
    public static final androidx.compose.ui.g0 O(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final androidx.compose.ui.graphics.o2 o2Var, @qd.l final j5 j5Var) {
        return androidx.compose.ui.draw.q.c(g0Var, new Function1() { // from class: androidx.compose.material3.internal.z3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return b4.P(j5Var, o2Var, (androidx.compose.ui.draw.k) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.draw.r P(j5 j5Var, final androidx.compose.ui.graphics.o2 o2Var, androidx.compose.ui.draw.k kVar) {
        final androidx.compose.ui.graphics.y3 y3VarA = j5Var.a(kVar.e(), kVar.getLayoutDirection(), kVar);
        return kVar.M(new Function1() { // from class: androidx.compose.material3.internal.y3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return b4.Q(y3VarA, o2Var, (androidx.compose.ui.graphics.drawscope.f) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Q(androidx.compose.ui.graphics.y3 y3Var, androidx.compose.ui.graphics.o2 o2Var, androidx.compose.ui.graphics.drawscope.f fVar) {
        androidx.compose.ui.graphics.z3.f(fVar, y3Var, o2Var.a(), 0.0f, null, null, 0, 60, null);
        return Unit.f107790a;
    }

    @androidx.compose.runtime.q
    public static final float R(@qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1986450462, i10, -1, "androidx.compose.material3.internal.textFieldHorizontalIconPadding (TextFieldImpl.kt:520)");
        }
        float fU = ((androidx.compose.ui.unit.i) h0Var.f0(xi.g())).u();
        if (Float.isNaN(fU)) {
            fU = 0;
        }
        float f10 = (fU - c0.n2.f67572a.f()) / 2;
        float f11 = 0;
        if (f10 < f11) {
            f10 = f11;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return f10;
    }

    @qd.l
    public static final androidx.compose.ui.g0 S(@qd.l androidx.compose.ui.g0 g0Var, @qd.l final Function0<androidx.compose.ui.unit.i> function0) {
        return androidx.compose.ui.layout.v0.a(g0Var, new Function3() { // from class: androidx.compose.material3.internal.w3
            @Override // kotlin.jvm.functions.Function3
            public final Object r(Object obj, Object obj2, Object obj3) {
                return b4.T(function0, (androidx.compose.ui.layout.h1) obj, (androidx.compose.ui.layout.e1) obj2, (androidx.compose.ui.unit.c) obj3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 T(Function0 function0, androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.unit.c cVar) {
        float fU = ((androidx.compose.ui.unit.i) function0.invoke()).u();
        long jX = cVar.x();
        androidx.compose.ui.unit.i.f37235b.getClass();
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(androidx.compose.ui.unit.c.d(cVar.x(), 0, 0, androidx.compose.ui.unit.d.h(jX, !androidx.compose.ui.unit.i.l(fU, androidx.compose.ui.unit.i.f37238e) ? h1Var.f8(fU) : 0), 0, 11, null));
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), t2VarZ0.t1(), null, new Function1() { // from class: androidx.compose.material3.internal.q3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return b4.U(t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U(androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        t2.a.P(aVar, t2Var, 0, 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    public static Unit g(String str, androidx.compose.ui.semantics.k0 k0Var) {
        androidx.compose.ui.semantics.h0.q(k0Var, str);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:190:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x038a  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x042d  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0433  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0445  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x04f0  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x050c  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0532  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0540  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x054b  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0567  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0571  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x057e  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x05c3  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x05ea  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x060d  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0618  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0634  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x063a  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x0641  */
    /* JADX WARN: Removed duplicated region for block: B:346:0x066f  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x067e  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x069e  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x06e1  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x071c  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0734  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0747  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0771  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x07a2  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x07b2  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x07bf  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x07dd  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x07ec  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x080f  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x081d  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x0841  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x0908  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x096d  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void l(@qd.l final f4 f4Var, @qd.l final CharSequence charSequence, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l final v40 v40Var, @qd.m final Function3<? super w40, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26, @qd.m final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27, final boolean z10, final boolean z11, final boolean z12, @qd.l final androidx.compose.foundation.interaction.h hVar, @qd.l final g8 g8Var, @qd.l final j40 j40Var, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) throws Throwable {
        int i12;
        int i13;
        int i14;
        j40 j40Var2;
        androidx.compose.runtime.h0 h0Var2;
        boolean z13;
        float f10;
        int[] iArr;
        int i15;
        float f11;
        r2 r2Var;
        int i16;
        float f12;
        r2 r2Var2;
        int i17;
        float f13;
        r2 r2Var3;
        int i18;
        float f14;
        r2 r2Var4;
        int i19;
        float f15;
        r2 r2Var5;
        androidx.compose.ui.graphics.colorspace.c cVarE;
        boolean zM;
        Object objR0;
        androidx.compose.ui.graphics.h2 h2Var;
        r2 r2Var6;
        androidx.compose.ui.graphics.colorspace.c cVarE2;
        boolean zM2;
        Object objR02;
        int i20;
        Object objR03;
        h0.a aVar;
        boolean z14;
        j40 j40Var3;
        androidx.compose.runtime.h0 h0Var3;
        int i21;
        d9 d9Var;
        boolean z15;
        int i22;
        boolean z16;
        int i23;
        v4 v4Var;
        v4 v4Var2;
        final d9 d9Var2;
        androidx.compose.runtime.internal.g gVar;
        Object objR04;
        androidx.compose.runtime.internal.g gVar2;
        Object objR05;
        final d9 d9Var3;
        d9 d9Var4;
        androidx.compose.runtime.internal.g gVar3;
        androidx.compose.runtime.internal.g gVarE;
        androidx.compose.runtime.internal.g gVarE2;
        androidx.compose.runtime.internal.g gVar4;
        androidx.compose.runtime.internal.g gVar5;
        int i24;
        androidx.compose.runtime.internal.g gVarE3;
        int i25;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(546805032);
        if ((i10 & 6) == 0) {
            i12 = (h0VarA0.T(f4Var.ordinal()) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i13 = i12 | (h0VarA0.t0(charSequence) ? 32 : 16);
        } else {
            i13 = i12;
        }
        if ((i10 & i5.R0) == 0) {
            i13 |= h0VarA0.t0(function2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i13 |= h0VarA0.M(v40Var) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i13 |= h0VarA0.t0(function3) ? 16384 : 8192;
        }
        if ((i10 & n.c.f61245m) == 0) {
            i13 |= h0VarA0.t0(function22) ? 131072 : 65536;
        }
        if ((i10 & 1572864) == 0) {
            i13 |= h0VarA0.t0(function23) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i13 |= h0VarA0.t0(function24) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i13 |= h0VarA0.t0(function25) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if ((i10 & 805306368) == 0) {
            i13 |= h0VarA0.t0(function26) ? 536870912 : 268435456;
        }
        int i26 = i13;
        if ((i11 & 6) == 0) {
            i14 = i11 | (h0VarA0.t0(function27) ? 4 : 2);
        } else {
            i14 = i11;
        }
        if ((i11 & 48) == 0) {
            i14 |= h0VarA0.P(z10) ? 32 : 16;
        }
        if ((i11 & i5.R0) == 0) {
            i14 |= h0VarA0.P(z11) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i14 |= h0VarA0.P(z12) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i14 |= h0VarA0.M(hVar) ? 16384 : 8192;
        }
        if ((i11 & n.c.f61245m) == 0) {
            i14 |= h0VarA0.M(g8Var) ? 131072 : 65536;
        }
        if ((i11 & 1572864) == 0) {
            j40Var2 = j40Var;
            i14 |= h0VarA0.M(j40Var2) ? 1048576 : 524288;
        } else {
            j40Var2 = j40Var;
        }
        if ((i11 & 12582912) == 0) {
            i14 |= h0VarA0.t0(function28) ? 8388608 : 4194304;
        }
        int i27 = i14;
        if (h0VarA0.r(((i26 & 306783379) == 306783378 && (4793491 & i27) == 4793490) ? false : true, i26 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(546805032, i26, i27, "androidx.compose.material3.internal.CommonDecorationBox (TextFieldImpl.kt:98)");
            }
            boolean zBooleanValue = ((Boolean) androidx.compose.foundation.interaction.d.a(hVar, h0VarA0, (i27 >> 12) & 14).getValue()).booleanValue();
            r2 r2Var7 = zBooleanValue ? r2.Focused : charSequence.length() == 0 ? r2.UnfocusedEmpty : r2.UnfocusedNotEmpty;
            long jY = j40Var2.Y(z11, z12, zBooleanValue);
            ka0 ka0VarE = qj.f26453a.e(h0VarA0, 6);
            v4 v4VarE = ka0VarE.e();
            v4 v4VarI = ka0VarE.i();
            long jT = v4VarE.t();
            h2.a aVar2 = androidx.compose.ui.graphics.h2.f32494b;
            aVar2.getClass();
            boolean z17 = (ULong.o(jT, androidx.compose.ui.graphics.h2.f32507o) && !ULong.o(v4VarI.t(), androidx.compose.ui.graphics.h2.f32507o)) || (!ULong.o(v4VarE.t(), androidx.compose.ui.graphics.h2.f32507o) && ULong.o(v4VarI.t(), androidx.compose.ui.graphics.h2.f32507o));
            long jT2 = v4VarI.t();
            if (z17 && jT2 == 16) {
                jT2 = jY;
            }
            long jT3 = v4VarE.t();
            long j10 = (z17 && jT3 == 16) ? jY : jT3;
            boolean z18 = function3 != null && K(v40Var);
            boolean z19 = z17;
            long j11 = jT2;
            androidx.compose.animation.core.n3 n3VarI = androidx.compose.animation.core.y3.I(r2Var7, "TextFieldInputState", h0VarA0, 48, 0);
            n nVar = new n(jm.b(c0.h1.FastSpatial, h0VarA0, 6));
            FloatCompanionObject floatCompanionObject = FloatCompanionObject.f108300a;
            androidx.compose.animation.core.b4 b4VarP = androidx.compose.animation.core.v4.P(floatCompanionObject);
            r2 r2Var8 = (r2) n3VarI.p();
            h0VarA0.N(-1436405362);
            if (androidx.compose.runtime.j0.G()) {
                z13 = z18;
                androidx.compose.runtime.j0.Q(-1436405362, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:391)");
            } else {
                z13 = z18;
            }
            int[] iArr2 = r.f23110b;
            int i28 = iArr2[r2Var8.ordinal()];
            if (i28 == 1) {
                f10 = 1.0f;
                if (androidx.compose.runtime.j0.G()) {
                    androidx.compose.runtime.j0.P();
                }
                h0VarA0.J();
                Float fValueOf = Float.valueOf(f10);
                r2 r2Var9 = (r2) n3VarI.y();
                h0VarA0.N(-1436405362);
                if (androidx.compose.runtime.j0.G()) {
                    iArr = iArr2;
                    androidx.compose.runtime.j0.Q(-1436405362, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:391)");
                } else {
                    iArr = iArr2;
                }
                i15 = iArr[r2Var9.ordinal()];
                if (i15 == 1) {
                    f11 = 1.0f;
                    if (androidx.compose.runtime.j0.G()) {
                        androidx.compose.runtime.j0.P();
                    }
                    h0VarA0.J();
                    d9 d9VarB = androidx.compose.animation.core.y3.B(n3VarI, fValueOf, Float.valueOf(f11), nVar.r(n3VarI.w(), h0VarA0, 0), b4VarP, "LabelProgress", h0VarA0, n.c.f61245m);
                    c0.h1 h1Var = c0.h1.FastEffects;
                    androidx.compose.animation.core.z0 z0VarB = jm.b(h1Var, h0VarA0, 6);
                    p pVar = new p(z0VarB, jm.b(c0.h1.SlowEffects, h0VarA0, 6));
                    androidx.compose.animation.core.b4 b4VarP2 = androidx.compose.animation.core.v4.P(floatCompanionObject);
                    r2 r2Var10 = (r2) n3VarI.p();
                    h0VarA0.N(-1093194547);
                    if (androidx.compose.runtime.j0.G()) {
                        r2Var = r2Var10;
                        androidx.compose.runtime.j0.Q(-1093194547, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:416)");
                    } else {
                        r2Var = r2Var10;
                    }
                    i16 = iArr[r2Var.ordinal()];
                    if (i16 == 1) {
                        f12 = 1.0f;
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        h0VarA0.J();
                        Float fValueOf2 = Float.valueOf(f12);
                        r2 r2Var11 = (r2) n3VarI.y();
                        h0VarA0.N(-1093194547);
                        if (androidx.compose.runtime.j0.G()) {
                            r2Var2 = r2Var11;
                            androidx.compose.runtime.j0.Q(-1093194547, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:416)");
                        } else {
                            r2Var2 = r2Var11;
                        }
                        i17 = iArr[r2Var2.ordinal()];
                        if (i17 == 1) {
                            f13 = 1.0f;
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            h0VarA0.J();
                            final d9 d9VarB2 = androidx.compose.animation.core.y3.B(n3VarI, fValueOf2, Float.valueOf(f13), pVar.r(n3VarI.w(), h0VarA0, 0), b4VarP2, "PlaceholderOpacity", h0VarA0, n.c.f61245m);
                            q qVar = new q(z0VarB);
                            androidx.compose.animation.core.b4 b4VarP3 = androidx.compose.animation.core.v4.P(floatCompanionObject);
                            r2 r2Var12 = (r2) n3VarI.p();
                            h0VarA0.N(-1258455321);
                            if (androidx.compose.runtime.j0.G()) {
                                r2Var3 = r2Var12;
                                androidx.compose.runtime.j0.Q(-1258455321, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:428)");
                            } else {
                                r2Var3 = r2Var12;
                            }
                            i18 = iArr[r2Var3.ordinal()];
                            if (i18 == 1) {
                                f14 = 1.0f;
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                h0VarA0.J();
                                Float fValueOf3 = Float.valueOf(f14);
                                r2 r2Var13 = (r2) n3VarI.y();
                                h0VarA0.N(-1258455321);
                                if (androidx.compose.runtime.j0.G()) {
                                    r2Var4 = r2Var13;
                                    androidx.compose.runtime.j0.Q(-1258455321, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:428)");
                                } else {
                                    r2Var4 = r2Var13;
                                }
                                i19 = iArr[r2Var4.ordinal()];
                                if (i19 != 1) {
                                    if (i19 == 2) {
                                        if (z13) {
                                            f15 = 0.0f;
                                        }
                                        if (androidx.compose.runtime.j0.G()) {
                                            androidx.compose.runtime.j0.P();
                                        }
                                        h0VarA0.J();
                                        d9 d9VarB3 = androidx.compose.animation.core.y3.B(n3VarI, fValueOf3, Float.valueOf(f15), qVar.r(n3VarI.w(), h0VarA0, 0), b4VarP3, "PrefixSuffixOpacity", h0VarA0, n.c.f61245m);
                                        androidx.compose.animation.core.z0 z0VarB2 = jm.b(h1Var, h0VarA0, 6);
                                        o oVar = new o(z0VarB2);
                                        r2 r2Var14 = (r2) n3VarI.y();
                                        h0VarA0.N(-12973394);
                                        if (androidx.compose.runtime.j0.G()) {
                                            r2Var5 = r2Var14;
                                        } else {
                                            r2Var5 = r2Var14;
                                            androidx.compose.runtime.j0.Q(-12973394, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:441)");
                                        }
                                        long j12 = iArr[r2Var5.ordinal()] != 1 ? j11 : j10;
                                        if (androidx.compose.runtime.j0.G()) {
                                            androidx.compose.runtime.j0.P();
                                        }
                                        h0VarA0.J();
                                        cVarE = androidx.compose.ui.graphics.h2.E(j12);
                                        zM = h0VarA0.M(cVarE);
                                        objR0 = h0VarA0.r0();
                                        if (!zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                            objR0 = (androidx.compose.animation.core.b4) androidx.compose.animation.c0.a(aVar2).invoke(cVarE);
                                            h0VarA0.h0(objR0);
                                        }
                                        androidx.compose.animation.core.b4 b4Var = (androidx.compose.animation.core.b4) objR0;
                                        r2 r2Var15 = (r2) n3VarI.p();
                                        h0VarA0.N(-12973394);
                                        if (androidx.compose.runtime.j0.G()) {
                                            androidx.compose.runtime.j0.Q(-12973394, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:441)");
                                        }
                                        long j13 = iArr[r2Var15.ordinal()] != 1 ? j11 : j10;
                                        if (androidx.compose.runtime.j0.G()) {
                                            androidx.compose.runtime.j0.P();
                                        }
                                        h0VarA0.J();
                                        androidx.compose.ui.graphics.h2 h2VarN = androidx.compose.ui.graphics.h2.n(j13);
                                        r2 r2Var16 = (r2) n3VarI.y();
                                        h0VarA0.N(-12973394);
                                        if (androidx.compose.runtime.j0.G()) {
                                            h2Var = h2VarN;
                                            r2Var6 = r2Var16;
                                        } else {
                                            h2Var = h2VarN;
                                            r2Var6 = r2Var16;
                                            androidx.compose.runtime.j0.Q(-12973394, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:441)");
                                        }
                                        if (iArr[r2Var6.ordinal()] == 1) {
                                            j10 = j11;
                                        }
                                        if (androidx.compose.runtime.j0.G()) {
                                            androidx.compose.runtime.j0.P();
                                        }
                                        h0VarA0.J();
                                        d9 d9VarB4 = androidx.compose.animation.core.y3.B(n3VarI, h2Var, androidx.compose.ui.graphics.h2.n(j10), oVar.r(n3VarI.w(), h0VarA0, 0), b4Var, "LabelTextStyleColor", h0VarA0, n.c.f61245m);
                                        m mVar = new m(z0VarB2);
                                        h0VarA0.N(-464752477);
                                        if (androidx.compose.runtime.j0.G()) {
                                            androidx.compose.runtime.j0.Q(-464752477, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:452)");
                                        }
                                        if (androidx.compose.runtime.j0.G()) {
                                            androidx.compose.runtime.j0.P();
                                        }
                                        h0VarA0.J();
                                        cVarE2 = androidx.compose.ui.graphics.h2.E(jY);
                                        zM2 = h0VarA0.M(cVarE2);
                                        objR02 = h0VarA0.r0();
                                        if (!zM2 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                            objR02 = (androidx.compose.animation.core.b4) androidx.compose.animation.c0.a(aVar2).invoke(cVarE2);
                                            h0VarA0.h0(objR02);
                                        }
                                        androidx.compose.animation.core.b4 b4Var2 = (androidx.compose.animation.core.b4) objR02;
                                        h0VarA0.N(-464752477);
                                        if (androidx.compose.runtime.j0.G()) {
                                            androidx.compose.runtime.j0.Q(-464752477, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:452)");
                                        }
                                        if (androidx.compose.runtime.j0.G()) {
                                            androidx.compose.runtime.j0.P();
                                        }
                                        h0VarA0.J();
                                        androidx.compose.ui.graphics.h2 h2VarN2 = androidx.compose.ui.graphics.h2.n(jY);
                                        h0VarA0.N(-464752477);
                                        if (androidx.compose.runtime.j0.G()) {
                                            i20 = 0;
                                        } else {
                                            i20 = 0;
                                            androidx.compose.runtime.j0.Q(-464752477, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:452)");
                                        }
                                        if (androidx.compose.runtime.j0.G()) {
                                            androidx.compose.runtime.j0.P();
                                        }
                                        h0VarA0.J();
                                        d9 d9VarB5 = androidx.compose.animation.core.y3.B(n3VarI, h2VarN2, androidx.compose.ui.graphics.h2.n(jY), mVar.r(n3VarI.w(), h0VarA0, Integer.valueOf(i20)), b4Var2, "LabelContentColor", h0VarA0, n.c.f61245m);
                                        objR03 = h0VarA0.r0();
                                        aVar = androidx.compose.runtime.h0.f30440a;
                                        if (objR03 == aVar.a()) {
                                            objR03 = new l(d9VarB);
                                            h0VarA0.h0(objR03);
                                        }
                                        l lVar = (l) objR03;
                                        if (function3 != null) {
                                            h0VarA0.N(-1891724857);
                                            h0VarA0.J();
                                            z14 = z12;
                                            j40Var3 = j40Var;
                                            h0Var3 = h0VarA0;
                                            i22 = i20;
                                            gVar = null;
                                            i21 = i26;
                                            d9Var = d9VarB3;
                                            v4Var2 = v4VarI;
                                            v4Var = v4VarE;
                                            z15 = zBooleanValue;
                                            z16 = z11;
                                            d9Var2 = d9VarB;
                                            i23 = 54;
                                        } else {
                                            h0VarA0.N(-1891724856);
                                            z14 = z12;
                                            j40Var3 = j40Var;
                                            h0Var3 = h0VarA0;
                                            i21 = i26;
                                            d9Var = d9VarB3;
                                            z15 = zBooleanValue;
                                            i22 = 0;
                                            z16 = z11;
                                            i23 = 54;
                                            e eVar = new e(v4VarE, v4VarI, d9VarB, d9VarB5, z19, d9VarB4, function3, lVar);
                                            v4Var = v4VarE;
                                            v4Var2 = v4VarI;
                                            d9Var2 = d9VarB;
                                            androidx.compose.runtime.internal.g gVarE4 = androidx.compose.runtime.internal.a0.e(-1076580032, true, eVar, h0Var3, 54);
                                            h0Var3.J();
                                            gVar = gVarE4;
                                        }
                                        long jA0 = j40Var3.a0(z16, z14, z15);
                                        objR04 = h0Var3.r0();
                                        if (objR04 == aVar.a()) {
                                            objR04 = t8.d(t8.A(), new Function0() { // from class: androidx.compose.material3.internal.s3
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return Boolean.valueOf(b4.p(d9VarB2));
                                                }
                                            });
                                            h0Var3.h0(objR04);
                                        }
                                        d9 d9Var5 = (d9) objR04;
                                        if (function22 == null && charSequence.length() == 0 && q(d9Var5)) {
                                            h0Var3.N(-1890614312);
                                            androidx.compose.runtime.internal.g gVarE5 = androidx.compose.runtime.internal.a0.e(1405547205, true, new g(d9VarB2, jA0, v4Var, function22), h0Var3, i23);
                                            h0Var3.J();
                                            gVar2 = gVarE5;
                                        } else {
                                            h0Var3.N(-1890217110);
                                            h0Var3.J();
                                            gVar2 = null;
                                        }
                                        long jB0 = j40Var3.b0(z16, z14, z15);
                                        objR05 = h0Var3.r0();
                                        if (objR05 != aVar.a()) {
                                            d9Var3 = d9Var;
                                            objR05 = t8.d(t8.A(), new Function0() { // from class: androidx.compose.material3.internal.t3
                                                @Override // kotlin.jvm.functions.Function0
                                                public final Object invoke() {
                                                    return Boolean.valueOf(b4.m(d9Var3));
                                                }
                                            });
                                            h0Var3.h0(objR05);
                                        } else {
                                            d9Var3 = d9Var;
                                        }
                                        d9 d9Var6 = (d9) objR05;
                                        if (function25 == null && n(d9Var6)) {
                                            h0Var3.N(-1889877907);
                                            d9Var4 = d9Var3;
                                            androidx.compose.runtime.internal.g gVarE6 = androidx.compose.runtime.internal.a0.e(606594655, true, new h(d9Var4, jB0, v4Var, function25), h0Var3, i23);
                                            h0Var3.J();
                                            gVar3 = gVarE6;
                                        } else {
                                            d9Var4 = d9Var3;
                                            h0Var3.N(-1889500886);
                                            h0Var3.J();
                                            gVar3 = null;
                                        }
                                        long jC0 = j40Var3.c0(z16, z14, z15);
                                        if (function26 == null && n(d9Var6)) {
                                            h0Var3.N(-1889301555);
                                            gVarE = androidx.compose.runtime.internal.a0.e(-45078754, true, new i(d9Var4, jC0, v4Var, function26), h0Var3, i23);
                                            h0Var3.J();
                                        } else {
                                            h0Var3.N(-1888924534);
                                            h0Var3.J();
                                            gVarE = null;
                                        }
                                        long jZ = j40Var3.Z(z16, z14, z15);
                                        if (function23 != null) {
                                            h0Var3.N(-1888749663);
                                            h0Var3.J();
                                            gVarE2 = null;
                                        } else {
                                            h0Var3.N(-1888749662);
                                            gVarE2 = androidx.compose.runtime.internal.a0.e(-1736293487, true, new f(jZ, function23), h0Var3, i23);
                                            h0Var3.J();
                                        }
                                        long jG0 = j40Var3.g0(z16, z14, z15);
                                        if (function24 != null) {
                                            h0Var3.N(-1888469888);
                                            h0Var3.J();
                                            gVar4 = gVarE;
                                            gVar5 = null;
                                        } else {
                                            h0Var3.N(-1888469887);
                                            gVar4 = gVarE;
                                            androidx.compose.runtime.internal.g gVarE7 = androidx.compose.runtime.internal.a0.e(1334518521, true, new k(jG0, function24), h0Var3, 54);
                                            h0Var3.J();
                                            gVar5 = gVarE7;
                                        }
                                        long jD0 = j40Var3.d0(z16, z14, z15);
                                        if (function27 != null) {
                                            h0Var3.N(-1888176380);
                                            h0Var3.J();
                                            gVarE3 = null;
                                            i24 = 1;
                                        } else {
                                            h0Var3.N(-1888176379);
                                            i24 = 1;
                                            gVarE3 = androidx.compose.runtime.internal.a0.e(837168720, true, new j(jD0, v4Var2, function27), h0Var3, 54);
                                            h0Var3.J();
                                        }
                                        i25 = r.f23109a[f4Var.ordinal()];
                                        if (i25 != i24) {
                                            androidx.compose.runtime.h0 h0Var4 = h0Var3;
                                            h0Var4.N(-1887830698);
                                            u40.l(androidx.compose.ui.g0.O, function2, gVar, gVar2, gVarE2, gVar5, gVar3, gVar4, z10, v40Var, new s(new PropertyReference0Impl(d9Var2) { // from class: androidx.compose.material3.internal.b4.a
                                                @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                                                public Object get() {
                                                    return ((d9) this.receiver).getValue();
                                                }
                                            }), androidx.compose.runtime.internal.a0.e(-1729858187, true, new d(function28), h0Var4, 54), gVarE3, g8Var, h0Var4, ((i21 >> 3) & org.objectweb.asm.w.Y1) | 6 | ((i27 << 21) & 234881024) | ((i21 << 18) & androidx.media3.common.z.J), ((i27 >> 6) & 7168) | 48);
                                            h0Var2 = h0Var4;
                                            h0Var2.J();
                                            Unit unit = Unit.f107790a;
                                        } else {
                                            if (i25 != 2) {
                                                throw xo.a(h0Var3, 493292232);
                                            }
                                            h0Var3.N(-1886778186);
                                            Object objR06 = h0Var3.r0();
                                            if (objR06 == aVar.a()) {
                                                o0.n.f114514b.getClass();
                                                objR06 = y8.g(o0.n.c(o0.n.f114515c), null, 2, null);
                                                h0Var3.h0(objR06);
                                            }
                                            final e5 e5Var = (e5) objR06;
                                            androidx.compose.runtime.internal.g gVar6 = gVarE3;
                                            androidx.compose.runtime.internal.g gVar7 = gVarE2;
                                            androidx.compose.runtime.internal.g gVarE8 = androidx.compose.runtime.internal.a0.e(528115858, true, new c(e5Var, v40Var, g8Var, function28), h0Var3, 54);
                                            g0.a aVar3 = androidx.compose.ui.g0.O;
                                            s sVar = new s(new PropertyReference0Impl(d9Var2) { // from class: androidx.compose.material3.internal.b4.b
                                                @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                                                public Object get() {
                                                    return ((d9) this.receiver).getValue();
                                                }
                                            });
                                            int i29 = i21;
                                            int i30 = ((i29 & 7168) == 2048 ? 1 : i22) | (h0Var3.M(d9Var2) ? 1 : 0);
                                            Object objR07 = h0Var3.r0();
                                            if (i30 != 0 || objR07 == aVar.a()) {
                                                objR07 = new Function1() { // from class: androidx.compose.material3.internal.u3
                                                    @Override // kotlin.jvm.functions.Function1
                                                    public final Object invoke(Object obj) {
                                                        return b4.o(v40Var, d9Var2, e5Var, (o0.n) obj);
                                                    }
                                                };
                                                h0Var3.h0(objR07);
                                            }
                                            androidx.compose.runtime.h0 h0Var5 = h0Var3;
                                            wq.m(aVar3, function2, gVar2, gVar, gVar7, gVar5, gVar3, gVar4, z10, v40Var, sVar, (Function1) objR07, gVarE8, gVar6, g8Var, h0Var5, ((i29 >> 3) & org.objectweb.asm.w.Y1) | 6 | ((i27 << 21) & 234881024) | ((i29 << 18) & androidx.media3.common.z.J), (57344 & (i27 >> 3)) | i5.R0);
                                            h0Var5.J();
                                            Unit unit2 = Unit.f107790a;
                                            h0Var2 = h0Var5;
                                        }
                                        if (androidx.compose.runtime.j0.G()) {
                                            androidx.compose.runtime.j0.P();
                                        }
                                    } else if (i19 != 3) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                }
                                f15 = 1.0f;
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                h0VarA0.J();
                                d9 d9VarB32 = androidx.compose.animation.core.y3.B(n3VarI, fValueOf3, Float.valueOf(f15), qVar.r(n3VarI.w(), h0VarA0, 0), b4VarP3, "PrefixSuffixOpacity", h0VarA0, n.c.f61245m);
                                androidx.compose.animation.core.z0 z0VarB22 = jm.b(h1Var, h0VarA0, 6);
                                o oVar2 = new o(z0VarB22);
                                r2 r2Var142 = (r2) n3VarI.y();
                                h0VarA0.N(-12973394);
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                if (iArr[r2Var5.ordinal()] != 1) {
                                }
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                h0VarA0.J();
                                cVarE = androidx.compose.ui.graphics.h2.E(j12);
                                zM = h0VarA0.M(cVarE);
                                objR0 = h0VarA0.r0();
                                if (!zM) {
                                    objR0 = (androidx.compose.animation.core.b4) androidx.compose.animation.c0.a(aVar2).invoke(cVarE);
                                    h0VarA0.h0(objR0);
                                    androidx.compose.animation.core.b4 b4Var3 = (androidx.compose.animation.core.b4) objR0;
                                    r2 r2Var152 = (r2) n3VarI.p();
                                    h0VarA0.N(-12973394);
                                    if (androidx.compose.runtime.j0.G()) {
                                    }
                                    if (iArr[r2Var152.ordinal()] != 1) {
                                    }
                                    if (androidx.compose.runtime.j0.G()) {
                                    }
                                    h0VarA0.J();
                                    androidx.compose.ui.graphics.h2 h2VarN3 = androidx.compose.ui.graphics.h2.n(j13);
                                    r2 r2Var162 = (r2) n3VarI.y();
                                    h0VarA0.N(-12973394);
                                    if (androidx.compose.runtime.j0.G()) {
                                    }
                                    if (iArr[r2Var6.ordinal()] == 1) {
                                    }
                                    if (androidx.compose.runtime.j0.G()) {
                                    }
                                    h0VarA0.J();
                                    d9 d9VarB42 = androidx.compose.animation.core.y3.B(n3VarI, h2Var, androidx.compose.ui.graphics.h2.n(j10), oVar2.r(n3VarI.w(), h0VarA0, 0), b4Var3, "LabelTextStyleColor", h0VarA0, n.c.f61245m);
                                    m mVar2 = new m(z0VarB22);
                                    h0VarA0.N(-464752477);
                                    if (androidx.compose.runtime.j0.G()) {
                                    }
                                    if (androidx.compose.runtime.j0.G()) {
                                    }
                                    h0VarA0.J();
                                    cVarE2 = androidx.compose.ui.graphics.h2.E(jY);
                                    zM2 = h0VarA0.M(cVarE2);
                                    objR02 = h0VarA0.r0();
                                    if (!zM2) {
                                        objR02 = (androidx.compose.animation.core.b4) androidx.compose.animation.c0.a(aVar2).invoke(cVarE2);
                                        h0VarA0.h0(objR02);
                                        androidx.compose.animation.core.b4 b4Var22 = (androidx.compose.animation.core.b4) objR02;
                                        h0VarA0.N(-464752477);
                                        if (androidx.compose.runtime.j0.G()) {
                                        }
                                        if (androidx.compose.runtime.j0.G()) {
                                        }
                                        h0VarA0.J();
                                        androidx.compose.ui.graphics.h2 h2VarN22 = androidx.compose.ui.graphics.h2.n(jY);
                                        h0VarA0.N(-464752477);
                                        if (androidx.compose.runtime.j0.G()) {
                                        }
                                        if (androidx.compose.runtime.j0.G()) {
                                        }
                                        h0VarA0.J();
                                        d9 d9VarB52 = androidx.compose.animation.core.y3.B(n3VarI, h2VarN22, androidx.compose.ui.graphics.h2.n(jY), mVar2.r(n3VarI.w(), h0VarA0, Integer.valueOf(i20)), b4Var22, "LabelContentColor", h0VarA0, n.c.f61245m);
                                        objR03 = h0VarA0.r0();
                                        aVar = androidx.compose.runtime.h0.f30440a;
                                        if (objR03 == aVar.a()) {
                                        }
                                        l lVar2 = (l) objR03;
                                        if (function3 != null) {
                                        }
                                        long jA02 = j40Var3.a0(z16, z14, z15);
                                        objR04 = h0Var3.r0();
                                        if (objR04 == aVar.a()) {
                                        }
                                        d9 d9Var52 = (d9) objR04;
                                        if (function22 == null) {
                                            h0Var3.N(-1890217110);
                                            h0Var3.J();
                                            gVar2 = null;
                                            long jB02 = j40Var3.b0(z16, z14, z15);
                                            objR05 = h0Var3.r0();
                                            if (objR05 != aVar.a()) {
                                            }
                                            d9 d9Var62 = (d9) objR05;
                                            if (function25 == null) {
                                                d9Var4 = d9Var3;
                                                h0Var3.N(-1889500886);
                                                h0Var3.J();
                                                gVar3 = null;
                                                long jC02 = j40Var3.c0(z16, z14, z15);
                                                if (function26 == null) {
                                                    h0Var3.N(-1888924534);
                                                    h0Var3.J();
                                                    gVarE = null;
                                                    long jZ2 = j40Var3.Z(z16, z14, z15);
                                                    if (function23 != null) {
                                                    }
                                                    long jG02 = j40Var3.g0(z16, z14, z15);
                                                    if (function24 != null) {
                                                    }
                                                    long jD02 = j40Var3.d0(z16, z14, z15);
                                                    if (function27 != null) {
                                                    }
                                                    i25 = r.f23109a[f4Var.ordinal()];
                                                    if (i25 != i24) {
                                                    }
                                                    if (androidx.compose.runtime.j0.G()) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                if (i18 == 2) {
                                    if (z13) {
                                        f14 = 0.0f;
                                    }
                                    if (androidx.compose.runtime.j0.G()) {
                                    }
                                    h0VarA0.J();
                                    Float fValueOf32 = Float.valueOf(f14);
                                    r2 r2Var132 = (r2) n3VarI.y();
                                    h0VarA0.N(-1258455321);
                                    if (androidx.compose.runtime.j0.G()) {
                                    }
                                    i19 = iArr[r2Var4.ordinal()];
                                    if (i19 != 1) {
                                    }
                                    f15 = 1.0f;
                                    if (androidx.compose.runtime.j0.G()) {
                                    }
                                    h0VarA0.J();
                                    d9 d9VarB322 = androidx.compose.animation.core.y3.B(n3VarI, fValueOf32, Float.valueOf(f15), qVar.r(n3VarI.w(), h0VarA0, 0), b4VarP3, "PrefixSuffixOpacity", h0VarA0, n.c.f61245m);
                                    androidx.compose.animation.core.z0 z0VarB222 = jm.b(h1Var, h0VarA0, 6);
                                    o oVar22 = new o(z0VarB222);
                                    r2 r2Var1422 = (r2) n3VarI.y();
                                    h0VarA0.N(-12973394);
                                    if (androidx.compose.runtime.j0.G()) {
                                    }
                                    if (iArr[r2Var5.ordinal()] != 1) {
                                    }
                                    if (androidx.compose.runtime.j0.G()) {
                                    }
                                    h0VarA0.J();
                                    cVarE = androidx.compose.ui.graphics.h2.E(j12);
                                    zM = h0VarA0.M(cVarE);
                                    objR0 = h0VarA0.r0();
                                    if (!zM) {
                                    }
                                } else if (i18 != 3) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                f14 = 1.0f;
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                h0VarA0.J();
                                Float fValueOf322 = Float.valueOf(f14);
                                r2 r2Var1322 = (r2) n3VarI.y();
                                h0VarA0.N(-1258455321);
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                i19 = iArr[r2Var4.ordinal()];
                                if (i19 != 1) {
                                }
                                f15 = 1.0f;
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                h0VarA0.J();
                                d9 d9VarB3222 = androidx.compose.animation.core.y3.B(n3VarI, fValueOf322, Float.valueOf(f15), qVar.r(n3VarI.w(), h0VarA0, 0), b4VarP3, "PrefixSuffixOpacity", h0VarA0, n.c.f61245m);
                                androidx.compose.animation.core.z0 z0VarB2222 = jm.b(h1Var, h0VarA0, 6);
                                o oVar222 = new o(z0VarB2222);
                                r2 r2Var14222 = (r2) n3VarI.y();
                                h0VarA0.N(-12973394);
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                if (iArr[r2Var5.ordinal()] != 1) {
                                }
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                h0VarA0.J();
                                cVarE = androidx.compose.ui.graphics.h2.E(j12);
                                zM = h0VarA0.M(cVarE);
                                objR0 = h0VarA0.r0();
                                if (!zM) {
                                }
                            }
                        } else {
                            if (i17 == 2) {
                                if (z13) {
                                }
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                h0VarA0.J();
                                final d9 d9VarB22 = androidx.compose.animation.core.y3.B(n3VarI, fValueOf2, Float.valueOf(f13), pVar.r(n3VarI.w(), h0VarA0, 0), b4VarP2, "PlaceholderOpacity", h0VarA0, n.c.f61245m);
                                q qVar2 = new q(z0VarB);
                                androidx.compose.animation.core.b4 b4VarP32 = androidx.compose.animation.core.v4.P(floatCompanionObject);
                                r2 r2Var122 = (r2) n3VarI.p();
                                h0VarA0.N(-1258455321);
                                if (androidx.compose.runtime.j0.G()) {
                                }
                                i18 = iArr[r2Var3.ordinal()];
                                if (i18 == 1) {
                                }
                            } else if (i17 != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            f13 = 0.0f;
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            h0VarA0.J();
                            final d9 d9VarB222 = androidx.compose.animation.core.y3.B(n3VarI, fValueOf2, Float.valueOf(f13), pVar.r(n3VarI.w(), h0VarA0, 0), b4VarP2, "PlaceholderOpacity", h0VarA0, n.c.f61245m);
                            q qVar22 = new q(z0VarB);
                            androidx.compose.animation.core.b4 b4VarP322 = androidx.compose.animation.core.v4.P(floatCompanionObject);
                            r2 r2Var1222 = (r2) n3VarI.p();
                            h0VarA0.N(-1258455321);
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            i18 = iArr[r2Var3.ordinal()];
                            if (i18 == 1) {
                            }
                        }
                    } else {
                        if (i16 == 2) {
                            if (z13) {
                            }
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            h0VarA0.J();
                            Float fValueOf22 = Float.valueOf(f12);
                            r2 r2Var112 = (r2) n3VarI.y();
                            h0VarA0.N(-1093194547);
                            if (androidx.compose.runtime.j0.G()) {
                            }
                            i17 = iArr[r2Var2.ordinal()];
                            if (i17 == 1) {
                            }
                        } else if (i16 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        f12 = 0.0f;
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        h0VarA0.J();
                        Float fValueOf222 = Float.valueOf(f12);
                        r2 r2Var1122 = (r2) n3VarI.y();
                        h0VarA0.N(-1093194547);
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        i17 = iArr[r2Var2.ordinal()];
                        if (i17 == 1) {
                        }
                    }
                } else {
                    if (i15 == 2) {
                        if (z13) {
                            f11 = 0.0f;
                        }
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        h0VarA0.J();
                        d9 d9VarB6 = androidx.compose.animation.core.y3.B(n3VarI, fValueOf, Float.valueOf(f11), nVar.r(n3VarI.w(), h0VarA0, 0), b4VarP, "LabelProgress", h0VarA0, n.c.f61245m);
                        c0.h1 h1Var2 = c0.h1.FastEffects;
                        androidx.compose.animation.core.z0 z0VarB3 = jm.b(h1Var2, h0VarA0, 6);
                        p pVar2 = new p(z0VarB3, jm.b(c0.h1.SlowEffects, h0VarA0, 6));
                        androidx.compose.animation.core.b4 b4VarP22 = androidx.compose.animation.core.v4.P(floatCompanionObject);
                        r2 r2Var102 = (r2) n3VarI.p();
                        h0VarA0.N(-1093194547);
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        i16 = iArr[r2Var.ordinal()];
                        if (i16 == 1) {
                        }
                    } else if (i15 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    f11 = 1.0f;
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    h0VarA0.J();
                    d9 d9VarB62 = androidx.compose.animation.core.y3.B(n3VarI, fValueOf, Float.valueOf(f11), nVar.r(n3VarI.w(), h0VarA0, 0), b4VarP, "LabelProgress", h0VarA0, n.c.f61245m);
                    c0.h1 h1Var22 = c0.h1.FastEffects;
                    androidx.compose.animation.core.z0 z0VarB32 = jm.b(h1Var22, h0VarA0, 6);
                    p pVar22 = new p(z0VarB32, jm.b(c0.h1.SlowEffects, h0VarA0, 6));
                    androidx.compose.animation.core.b4 b4VarP222 = androidx.compose.animation.core.v4.P(floatCompanionObject);
                    r2 r2Var1022 = (r2) n3VarI.p();
                    h0VarA0.N(-1093194547);
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    i16 = iArr[r2Var.ordinal()];
                    if (i16 == 1) {
                    }
                }
            } else {
                if (i28 == 2) {
                    if (z13) {
                        f10 = 0.0f;
                    }
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    h0VarA0.J();
                    Float fValueOf4 = Float.valueOf(f10);
                    r2 r2Var92 = (r2) n3VarI.y();
                    h0VarA0.N(-1436405362);
                    if (androidx.compose.runtime.j0.G()) {
                    }
                    i15 = iArr[r2Var92.ordinal()];
                    if (i15 == 1) {
                    }
                } else if (i28 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                f10 = 1.0f;
                if (androidx.compose.runtime.j0.G()) {
                }
                h0VarA0.J();
                Float fValueOf42 = Float.valueOf(f10);
                r2 r2Var922 = (r2) n3VarI.y();
                h0VarA0.N(-1436405362);
                if (androidx.compose.runtime.j0.G()) {
                }
                i15 = iArr[r2Var922.ordinal()];
                if (i15 == 1) {
                }
            }
        } else {
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.internal.v3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return b4.r(f4Var, charSequence, function2, v40Var, function3, function22, function23, function24, function25, function26, function27, z10, z11, z12, hVar, g8Var, j40Var, function28, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean m(d9 d9Var) {
        return ((Number) d9Var.getValue()).floatValue() > 0.0f;
    }

    private static final boolean n(d9<Boolean> d9Var) {
        return d9Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit o(v40 v40Var, d9 d9Var, e5 e5Var, o0.n nVar) {
        if (v40Var instanceof v40.a) {
            return Unit.f107790a;
        }
        float fFloatValue = ((Number) d9Var.getValue()).floatValue();
        float fIntBitsToFloat = Float.intBitsToFloat((int) (nVar.y() >> 32)) * fFloatValue;
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (nVar.y() & 4294967295L)) * fFloatValue;
        if (Float.intBitsToFloat((int) (((o0.n) e5Var.getValue()).y() >> 32)) != fIntBitsToFloat || Float.intBitsToFloat((int) (((o0.n) e5Var.getValue()).y() & 4294967295L)) != fIntBitsToFloat2) {
            e5Var.setValue(o0.n.c((((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L)));
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean p(d9 d9Var) {
        return ((Number) d9Var.getValue()).floatValue() > 0.0f;
    }

    private static final boolean q(d9<Boolean> d9Var) {
        return d9Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r(f4 f4Var, CharSequence charSequence, Function2 function2, v40 v40Var, Function3 function3, Function2 function22, Function2 function23, Function2 function24, Function2 function25, Function2 function26, Function2 function27, boolean z10, boolean z11, boolean z12, androidx.compose.foundation.interaction.h hVar, g8 g8Var, j40 j40Var, Function2 function28, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) throws Throwable {
        l(f4Var, charSequence, function2, v40Var, function3, function22, function23, function24, function25, function26, function27, z10, z11, z12, hVar, g8Var, j40Var, function28, h0Var, n6.a(i10 | 1), n6.a(i11));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    public static final void s(long j10, v4 v4Var, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22;
        final v4 v4Var2;
        final long j11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(396611577);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.U(j10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.M(v4Var) ? 32 : 16;
        }
        if ((i10 & i5.R0) == 0) {
            i11 |= h0VarA0.t0(function2) ? 256 : 128;
        }
        if (h0VarA0.r((i11 & org.objectweb.asm.w.H2) != 146, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(396611577, i11, -1, "androidx.compose.material3.internal.Decoration (TextFieldImpl.kt:325)");
            }
            k3.b(j10, v4Var, function2, h0VarA0, i11 & androidx.media3.exoplayer.analytics.b.f50371b0);
            j11 = j10;
            v4Var2 = v4Var;
            function22 = function2;
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            function22 = function2;
            v4Var2 = v4Var;
            j11 = j10;
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.internal.a4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return b4.u(j11, v4Var2, function22, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    public static final void t(final long j10, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, androidx.compose.runtime.h0 h0Var, final int i10) {
        int i11;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(590397809);
        if ((i10 & 6) == 0) {
            i11 = (h0VarA0.U(j10) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= h0VarA0.t0(function2) ? 32 : 16;
        }
        if (h0VarA0.r((i11 & 19) != 18, i11 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(590397809, i11, -1, "androidx.compose.material3.internal.Decoration (TextFieldImpl.kt:330)");
            }
            androidx.compose.runtime.y0.f(f7.a().e(androidx.compose.ui.graphics.h2.n(j10)), function2, h0VarA0, (i11 & org.objectweb.asm.w.Y1) | h6.f30453i);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            h0VarA0.E();
        }
        o7 o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
            ((m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.internal.r3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return b4.v(j10, function2, i10, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit u(long j10, v4 v4Var, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        s(j10, v4Var, function2, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v(long j10, Function2 function2, int i10, androidx.compose.runtime.h0 h0Var, int i11) {
        t(j10, function2, h0Var, n6.a(i10 | 1));
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0147  */
    @androidx.compose.runtime.r(scheme = "[0[0]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void w(r2 r2Var, long j10, long j11, long j12, boolean z10, Function7<? super d9<Float>, ? super d9<androidx.compose.ui.graphics.h2>, ? super d9<androidx.compose.ui.graphics.h2>, ? super d9<Float>, ? super d9<Float>, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function7, androidx.compose.runtime.h0 h0Var, int i10) throws Throwable {
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        androidx.compose.animation.core.n3 n3VarI = androidx.compose.animation.core.y3.I(r2Var, "TextFieldInputState", h0Var, (i10 & 14) | 48, 0);
        n nVar = new n(jm.b(c0.h1.FastSpatial, h0Var, 6));
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.f108300a;
        androidx.compose.animation.core.b4 b4VarP = androidx.compose.animation.core.v4.P(floatCompanionObject);
        r2 r2Var2 = (r2) n3VarI.p();
        h0Var.N(-1436405362);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1436405362, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:391)");
        }
        int[] iArr = r.f23110b;
        int i11 = iArr[r2Var2.ordinal()];
        float f15 = 0.0f;
        if (i11 == 1) {
            f10 = 1.0f;
        } else {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (z10) {
                f10 = 0.0f;
            }
            f10 = 1.0f;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        Float fValueOf = Float.valueOf(f10);
        r2 r2Var3 = (r2) n3VarI.y();
        h0Var.N(-1436405362);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1436405362, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:391)");
        }
        int i12 = iArr[r2Var3.ordinal()];
        if (i12 == 1) {
            f11 = 1.0f;
        } else {
            if (i12 != 2) {
                if (i12 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (z10) {
                f11 = 0.0f;
            }
            f11 = 1.0f;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        d9 d9VarB = androidx.compose.animation.core.y3.B(n3VarI, fValueOf, Float.valueOf(f11), nVar.r(n3VarI.w(), h0Var, 0), b4VarP, "LabelProgress", h0Var, n.c.f61245m);
        c0.h1 h1Var = c0.h1.FastEffects;
        androidx.compose.animation.core.z0 z0VarB = jm.b(h1Var, h0Var, 6);
        p pVar = new p(z0VarB, jm.b(c0.h1.SlowEffects, h0Var, 6));
        androidx.compose.animation.core.b4 b4VarP2 = androidx.compose.animation.core.v4.P(floatCompanionObject);
        r2 r2Var4 = (r2) n3VarI.p();
        h0Var.N(-1093194547);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1093194547, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:416)");
        }
        int i13 = iArr[r2Var4.ordinal()];
        if (i13 == 1) {
            f12 = 1.0f;
        } else {
            if (i13 != 2) {
                if (i13 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (z10) {
            }
            f12 = 0.0f;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        Float fValueOf2 = Float.valueOf(f12);
        r2 r2Var5 = (r2) n3VarI.y();
        h0Var.N(-1093194547);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1093194547, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:416)");
        }
        int i14 = iArr[r2Var5.ordinal()];
        if (i14 == 1) {
            f13 = 1.0f;
        } else {
            if (i14 != 2) {
                if (i14 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (z10) {
            }
            f13 = 0.0f;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        d9 d9VarB2 = androidx.compose.animation.core.y3.B(n3VarI, fValueOf2, Float.valueOf(f13), pVar.r(n3VarI.w(), h0Var, 0), b4VarP2, "PlaceholderOpacity", h0Var, n.c.f61245m);
        q qVar = new q(z0VarB);
        androidx.compose.animation.core.b4 b4VarP3 = androidx.compose.animation.core.v4.P(floatCompanionObject);
        r2 r2Var6 = (r2) n3VarI.p();
        h0Var.N(-1258455321);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1258455321, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:428)");
        }
        int i15 = iArr[r2Var6.ordinal()];
        if (i15 == 1) {
            f14 = 1.0f;
        } else {
            if (i15 != 2) {
                if (i15 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (z10) {
                f14 = 0.0f;
            }
            f14 = 1.0f;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        Float fValueOf3 = Float.valueOf(f14);
        r2 r2Var7 = (r2) n3VarI.y();
        h0Var.N(-1258455321);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1258455321, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:428)");
        }
        int i16 = iArr[r2Var7.ordinal()];
        if (i16 == 1) {
            f15 = 1.0f;
        } else {
            if (i16 != 2) {
                if (i16 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
            } else if (!z10) {
            }
            f15 = 1.0f;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        d9 d9VarB3 = androidx.compose.animation.core.y3.B(n3VarI, fValueOf3, Float.valueOf(f15), qVar.r(n3VarI.w(), h0Var, 0), b4VarP3, "PrefixSuffixOpacity", h0Var, n.c.f61245m);
        androidx.compose.animation.core.z0 z0VarB2 = jm.b(h1Var, h0Var, 6);
        o oVar = new o(z0VarB2);
        r2 r2Var8 = (r2) n3VarI.y();
        h0Var.N(-12973394);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-12973394, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:441)");
        }
        long j13 = iArr[r2Var8.ordinal()] == 1 ? j10 : j11;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        androidx.compose.ui.graphics.colorspace.c cVarE = androidx.compose.ui.graphics.h2.E(j13);
        boolean zM = h0Var.M(cVarE);
        Object objR0 = h0Var.r0();
        if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = (androidx.compose.animation.core.b4) androidx.compose.animation.c0.a(androidx.compose.ui.graphics.h2.f32494b).invoke(cVarE);
            h0Var.h0(objR0);
        }
        androidx.compose.animation.core.b4 b4Var = (androidx.compose.animation.core.b4) objR0;
        r2 r2Var9 = (r2) n3VarI.p();
        h0Var.N(-12973394);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-12973394, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:441)");
        }
        long j14 = iArr[r2Var9.ordinal()] == 1 ? j10 : j11;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        androidx.compose.ui.graphics.h2 h2VarN = androidx.compose.ui.graphics.h2.n(j14);
        r2 r2Var10 = (r2) n3VarI.y();
        h0Var.N(-12973394);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-12973394, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:441)");
        }
        long j15 = iArr[r2Var10.ordinal()] == 1 ? j10 : j11;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        d9 d9VarB4 = androidx.compose.animation.core.y3.B(n3VarI, h2VarN, androidx.compose.ui.graphics.h2.n(j15), oVar.r(n3VarI.w(), h0Var, 0), b4Var, "LabelTextStyleColor", h0Var, n.c.f61245m);
        m mVar = new m(z0VarB2);
        h0Var.N(-464752477);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-464752477, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:452)");
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        androidx.compose.ui.graphics.colorspace.c cVarE2 = androidx.compose.ui.graphics.h2.E(j12);
        boolean zM2 = h0Var.M(cVarE2);
        Object objR02 = h0Var.r0();
        if (zM2 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
            objR02 = (androidx.compose.animation.core.b4) androidx.compose.animation.c0.a(androidx.compose.ui.graphics.h2.f32494b).invoke(cVarE2);
            h0Var.h0(objR02);
        }
        androidx.compose.animation.core.b4 b4Var2 = (androidx.compose.animation.core.b4) objR02;
        h0Var.N(-464752477);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-464752477, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:452)");
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        androidx.compose.ui.graphics.h2 h2VarN2 = androidx.compose.ui.graphics.h2.n(j12);
        h0Var.N(-464752477);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-464752477, 0, -1, "androidx.compose.material3.internal.TextFieldTransitionScope.<anonymous> (TextFieldImpl.kt:452)");
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        h0Var.J();
        function7.P(d9VarB, d9VarB4, androidx.compose.animation.core.y3.B(n3VarI, h2VarN2, androidx.compose.ui.graphics.h2.n(j12), mVar.r(n3VarI.w(), h0Var, 0), b4Var2, "LabelContentColor", h0Var, n.c.f61245m), d9VarB2, d9VarB3, h0Var, Integer.valueOf(i10 & org.objectweb.asm.w.f117652d));
    }

    @qd.l
    @androidx.compose.runtime.q
    public static final d9<androidx.compose.foundation.l1> z(boolean z10, boolean z11, boolean z12, @qd.l j40 j40Var, float f10, float f11, @qd.m androidx.compose.runtime.h0 h0Var, int i10) {
        d9 d9VarW;
        d9 d9VarW2;
        androidx.compose.runtime.h0 h0Var2 = h0Var;
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(2047013045, i10, -1, "androidx.compose.material3.internal.animateBorderStrokeAsState (TextFieldImpl.kt:472)");
        }
        long jX = j40Var.X(z10, z11, z12);
        androidx.compose.animation.core.z0 z0VarB = jm.b(c0.h1.FastEffects, h0Var2, 6);
        if (z10) {
            h0Var2.N(-1674507999);
            d9VarW = androidx.compose.animation.i2.c(jX, z0VarB, null, null, h0Var, 0, 12);
            h0Var2 = h0Var;
            h0Var2.J();
        } else {
            h0Var2.N(-1674427244);
            d9VarW = t8.w(androidx.compose.ui.graphics.h2.n(jX), h0Var2, 0);
            h0Var2.J();
        }
        d9 d9Var = d9VarW;
        androidx.compose.animation.core.z0 z0VarB2 = jm.b(c0.h1.FastSpatial, h0Var2, 6);
        if (z10) {
            h0Var2.N(-1674245832);
            d9VarW2 = androidx.compose.animation.core.f.d(z12 ? f10 : f11, z0VarB2, null, null, h0Var2, 0, 12);
            h0Var2.J();
        } else {
            h0Var2.N(-1674063769);
            d9VarW2 = t8.w(androidx.compose.ui.unit.i.d(f11), h0Var2, (i10 >> 15) & 14);
            h0Var2.J();
        }
        d9<androidx.compose.foundation.l1> d9VarW3 = t8.w(androidx.compose.foundation.m1.a(((androidx.compose.ui.unit.i) d9VarW2.getValue()).u(), ((androidx.compose.ui.graphics.h2) d9Var.getValue()).M()), h0Var2, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarW3;
    }
}