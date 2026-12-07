package androidx.compose.ui.node;

import androidx.compose.ui.g0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: NodeChain.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0089\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d*\u0001`\b\u0001\u0018\u00002\u00020\u0001:\u0002\\aB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\r\u0010\u000eJG\u0010\u0019\u001a\u00060\u0018R\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJC\u0010!\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u00102\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010 \u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b$\u0010\u000bJ\u0017\u0010%\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b%\u0010\u000bJ\u001f\u0010(\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00062\u0006\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010+J'\u0010.\u001a\u00020\f2\u0006\u0010,\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u0006H\u0002¢\u0006\u0004\b.\u0010/J\u0019\u00102\u001a\u00020\f2\b\u00101\u001a\u0004\u0018\u000100H\u0000¢\u0006\u0004\b2\u00103J\u0017\u00106\u001a\u00020\f2\u0006\u00105\u001a\u000204H\u0000¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\fH\u0000¢\u0006\u0004\b8\u0010\u000eJ\r\u00109\u001a\u00020\f¢\u0006\u0004\b9\u0010\u000eJ\r\u0010:\u001a\u00020\f¢\u0006\u0004\b:\u0010\u000eJ\r\u0010;\u001a\u00020\f¢\u0006\u0004\b;\u0010\u000eJ\u0013\u0010>\u001a\b\u0012\u0004\u0012\u00020=0<¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u00020\fH\u0000¢\u0006\u0004\b@\u0010\u000eJ\u000f\u0010A\u001a\u00020\fH\u0000¢\u0006\u0004\bA\u0010\u000eJ<\u0010G\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010B\u0018\u00012\f\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000C2\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00160EH\u0080\b¢\u0006\u0004\bG\u0010HJ:\u0010I\u001a\u00020\f\"\u0006\b\u0000\u0010B\u0018\u00012\f\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000C2\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0EH\u0080\b¢\u0006\u0004\bI\u0010JJ,\u0010L\u001a\u00020\f2\u0006\u0010K\u001a\u00020\u00102\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0EH\u0080\b¢\u0006\u0004\bL\u0010JJ$\u0010M\u001a\u00020\f2\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0EH\u0080\b¢\u0006\u0004\bM\u0010NJ$\u0010O\u001a\u00020\f2\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0EH\u0080\b¢\u0006\u0004\bO\u0010NJ:\u0010P\u001a\u00020\f\"\u0006\b\u0000\u0010B\u0018\u00012\f\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000C2\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\f0EH\u0080\b¢\u0006\u0004\bP\u0010JJ,\u0010Q\u001a\u00020\f2\u0006\u0010K\u001a\u00020\u00102\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0EH\u0080\b¢\u0006\u0004\bQ\u0010JJ$\u0010R\u001a\u00020\f2\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\f0EH\u0080\b¢\u0006\u0004\bR\u0010NJ(\u0010S\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010B\u0018\u00012\f\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000CH\u0080\b¢\u0006\u0004\bS\u0010TJ(\u0010U\u001a\u0004\u0018\u00018\u0000\"\u0006\b\u0000\u0010B\u0018\u00012\f\u0010D\u001a\b\u0012\u0004\u0012\u00028\u00000CH\u0080\b¢\u0006\u0004\bU\u0010TJ\u001b\u0010V\u001a\u00020\u00162\n\u0010D\u001a\u0006\u0012\u0002\b\u00030CH\u0000¢\u0006\u0004\bV\u0010WJ\u0017\u0010X\u001a\u00020\u00162\u0006\u0010K\u001a\u00020\u0010H\u0000¢\u0006\u0004\bX\u0010WJ\u000f\u0010Z\u001a\u00020YH\u0016¢\u0006\u0004\bZ\u0010[R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R\u0014\u0010c\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u001a\u0010h\u001a\u00020d8\u0000X\u0080\u0004¢\u0006\f\n\u0004\be\u0010f\u001a\u0004\b5\u0010gR$\u0010n\u001a\u00020\u001c2\u0006\u0010i\u001a\u00020\u001c8\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR\u001a\u0010 \u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010\bR$\u0010\u000f\u001a\u00020\u00062\u0006\u0010i\u001a\u00020\u00068\u0000@BX\u0080\u000e¢\u0006\f\n\u0004\br\u0010p\u001a\u0004\bs\u0010\bR\u001e\u0010u\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010tR\u001e\u0010v\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010tR\u001a\u0010w\u001a\b\u0012\u0004\u0012\u0002040\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010tR\u001c\u0010z\u001a\b\u0018\u00010\u0018R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0018\u00101\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010{R\u0014\u0010}\u001a\u00020\u00108BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bx\u0010|R\u0015\u0010\u0080\u0001\u001a\u00020\u00168@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b~\u0010\u007f¨\u0006\u0081\u0001"}, d2 = {"Landroidx/compose/ui/node/k1;", "", "Landroidx/compose/ui/node/l0;", "layoutNode", "<init>", "(Landroidx/compose/ui/node/l0;)V", "Landroidx/compose/ui/g0$d;", "C", "()Landroidx/compose/ui/g0$d;", "paddedHead", "P", "(Landroidx/compose/ui/g0$d;)Landroidx/compose/ui/g0$d;", "", "J", "()V", "head", "", "offset", "Landroidx/compose/runtime/collection/d;", "Landroidx/compose/ui/g0$c;", "before", "after", "", "shouldAttachOnInsert", "Landroidx/compose/ui/node/k1$a;", "k", "(Landroidx/compose/ui/g0$d;ILandroidx/compose/runtime/collection/d;Landroidx/compose/runtime/collection/d;Z)Landroidx/compose/ui/node/k1$a;", "start", "Landroidx/compose/ui/node/m1;", "coordinator", "D", "(Landroidx/compose/ui/g0$d;Landroidx/compose/ui/node/m1;)V", "tail", "I", "(ILandroidx/compose/runtime/collection/d;Landroidx/compose/runtime/collection/d;Landroidx/compose/ui/g0$d;Z)V", "node", "h", "E", "element", "parent", "g", "(Landroidx/compose/ui/g0$c;Landroidx/compose/ui/g0$d;)Landroidx/compose/ui/g0$d;", "y", "(Landroidx/compose/ui/g0$d;Landroidx/compose/ui/g0$d;)Landroidx/compose/ui/g0$d;", "prev", "next", "R", "(Landroidx/compose/ui/g0$c;Landroidx/compose/ui/g0$c;Landroidx/compose/ui/g0$d;)V", "Landroidx/compose/ui/node/k1$b;", "logger", "S", "(Landroidx/compose/ui/node/k1$b;)V", "Landroidx/compose/ui/g0;", "m", "Q", "(Landroidx/compose/ui/g0;)V", "F", "K", "A", "G", "", "Landroidx/compose/ui/layout/l1;", "o", "()Ljava/util/List;", "B", "H", "T", "Landroidx/compose/ui/node/o1;", "type", "Lkotlin/Function1;", "block", "i", "(ILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "w", "(ILkotlin/jvm/functions/Function1;)V", "mask", "u", "v", "(Lkotlin/jvm/functions/Function1;)V", "x", "O", "M", "N", "L", "(I)Ljava/lang/Object;", "t", "s", "(I)Z", "r", "", "toString", "()Ljava/lang/String;", "a", "Landroidx/compose/ui/node/l0;", "n", "()Landroidx/compose/ui/node/l0;", "androidx/compose/ui/node/k1$c", "b", "Landroidx/compose/ui/node/k1$c;", "sentinelHead", "Landroidx/compose/ui/node/y;", "c", "Landroidx/compose/ui/node/y;", "()Landroidx/compose/ui/node/y;", "innerCoordinator", "value", "d", "Landroidx/compose/ui/node/m1;", "p", "()Landroidx/compose/ui/node/m1;", "outerCoordinator", "e", "Landroidx/compose/ui/g0$d;", "q", "f", "l", "Landroidx/compose/runtime/collection/d;", "current", "buffer", "stack", "j", "Landroidx/compose/ui/node/k1$a;", "cachedDiffer", "Landroidx/compose/ui/node/k1$b;", "()I", "aggregateChildKindSet", "z", "()Z", "isUpdating", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
@SourceDebugExtension({"SMAP\nNodeChain.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeChain.kt\nandroidx/compose/ui/node/NodeChain\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 6 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 7 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 8 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 9 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n*L\n1#1,778:1\n683#1,6:822\n654#1,6:828\n654#1,6:834\n662#1,3:841\n665#1,3:847\n683#1,6:850\n683#1,6:856\n633#1,6:868\n654#1,3:874\n639#1,2:877\n642#1,2:929\n657#1,3:931\n644#1:934\n634#1:935\n637#1,2:936\n654#1,3:938\n639#1,2:941\n642#1,2:993\n657#1,3:995\n644#1:998\n654#1,6:999\n674#1,12:1005\n686#1,3:1067\n680#1:1070\n683#1,6:1071\n670#1,16:1077\n686#1,3:1143\n680#1:1146\n671#1:1147\n633#1,6:1148\n654#1,3:1154\n639#1,2:1157\n642#1,2:1209\n657#1,3:1211\n644#1:1214\n634#1:1215\n662#1,6:1216\n1#2:779\n1086#3:780\n1107#3:793\n1085#3,2:794\n1085#3,2:820\n1086#3:840\n1107#3:906\n1085#3,2:907\n1107#3:970\n1085#3,2:971\n1107#3:1044\n1085#3,2:1045\n1107#3:1120\n1085#3,2:1121\n1107#3:1186\n1085#3,2:1187\n57#4,4:781\n57#4,4:785\n57#4,4:789\n78#4,5:796\n78#4,5:803\n78#4,5:808\n78#4,5:814\n57#4,4:864\n472#5:801\n472#5:802\n472#5:813\n472#5:819\n472#5:844\n643#5,2:845\n83#6:862\n247#7:863\n247#7:892\n247#7:956\n247#7:1030\n247#7:1106\n247#7:1172\n573#8:879\n586#8,12:880\n602#8,2:893\n604#8,8:898\n612#8,9:909\n621#8,8:921\n573#8:943\n586#8,12:944\n602#8,2:957\n604#8,8:962\n612#8,9:973\n621#8,8:985\n573#8:1017\n586#8,12:1018\n602#8,2:1031\n604#8,8:1036\n612#8,9:1047\n621#8,8:1059\n573#8:1093\n586#8,12:1094\n602#8,2:1107\n604#8,8:1112\n612#8,9:1123\n621#8,8:1135\n573#8:1159\n586#8,12:1160\n602#8,2:1173\n604#8,8:1178\n612#8,9:1189\n621#8,8:1201\n240#9,3:895\n243#9,3:918\n240#9,3:959\n243#9,3:982\n240#9,3:1033\n243#9,3:1056\n240#9,3:1109\n243#9,3:1132\n240#9,3:1175\n243#9,3:1198\n*S KotlinDebug\n*F\n+ 1 NodeChain.kt\nandroidx/compose/ui/node/NodeChain\n*L\n215#1:822,6\n274#1:828,6\n282#1:834,6\n307#1:841,3\n307#1:847,3\n346#1:850,6\n350#1:856,6\n628#1:868,6\n628#1:874,3\n628#1:877,2\n628#1:929,2\n628#1:931,3\n628#1:934\n628#1:935\n633#1:936,2\n633#1:938,3\n633#1:941,2\n633#1:993,2\n633#1:995,3\n633#1:998\n638#1:999,6\n670#1:1005,12\n670#1:1067,3\n670#1:1070\n675#1:1071,6\n691#1:1077,16\n691#1:1143,3\n691#1:1146\n691#1:1147\n698#1:1148,6\n698#1:1154,3\n698#1:1157,2\n698#1:1209,2\n698#1:1211,3\n698#1:1214\n698#1:1215\n714#1:1216,6\n51#1:780\n122#1:793\n122#1:794,2\n198#1:820,2\n305#1:840\n628#1:906\n628#1:907,2\n633#1:970\n633#1:971,2\n670#1:1044\n670#1:1045,2\n691#1:1120\n691#1:1121,2\n698#1:1186\n698#1:1187,2\n70#1:781,4\n78#1:785,4\n86#1:789,4\n132#1:796,5\n162#1:803,5\n163#1:808,5\n186#1:814,5\n570#1:864,4\n133#1:801\n134#1:802\n178#1:813\n190#1:819\n340#1:844\n340#1:845,2\n391#1:862\n391#1:863\n628#1:892\n633#1:956\n670#1:1030\n691#1:1106\n698#1:1172\n628#1:879\n628#1:880,12\n628#1:893,2\n628#1:898,8\n628#1:909,9\n628#1:921,8\n633#1:943\n633#1:944,12\n633#1:957,2\n633#1:962,8\n633#1:973,9\n633#1:985,8\n670#1:1017\n670#1:1018,12\n670#1:1031,2\n670#1:1036,8\n670#1:1047,9\n670#1:1059,8\n691#1:1093\n691#1:1094,12\n691#1:1107,2\n691#1:1112,8\n691#1:1123,9\n691#1:1135,8\n698#1:1159\n698#1:1160,12\n698#1:1173,2\n698#1:1178,8\n698#1:1189,9\n698#1:1201,8\n628#1:895,3\n628#1:918,3\n633#1:959,3\n633#1:982,3\n670#1:1033,3\n670#1:1056,3\n691#1:1109,3\n691#1:1132,3\n698#1:1175,3\n698#1:1198,3\n*E\n"})
public final class k1 {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f34620l = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final l0 f34621a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final c f34622b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final y f34623c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private m1 f34624d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final g0.d f34625e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private g0.d f34626f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private androidx.compose.runtime.collection.d<g0.c> f34627g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private androidx.compose.runtime.collection.d<g0.c> f34628h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final androidx.compose.runtime.collection.d<androidx.compose.ui.g0> f34629i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private a f34630j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private b f34631k;

    /* JADX INFO: compiled from: NodeChain.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u001c\b\u0082\u0004\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0017R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\u0014R(\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\"\u001a\u0004\b'\u0010$\"\u0004\b(\u0010&R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006."}, d2 = {"Landroidx/compose/ui/node/k1$a;", "Landroidx/compose/ui/node/q;", "Landroidx/compose/ui/g0$d;", "node", "", "offset", "Landroidx/compose/runtime/collection/d;", "Landroidx/compose/ui/g0$c;", "before", "after", "", "shouldAttachOnInsert", "<init>", "(Landroidx/compose/ui/node/k1;Landroidx/compose/ui/g0$d;ILandroidx/compose/runtime/collection/d;Landroidx/compose/runtime/collection/d;Z)V", "oldIndex", "newIndex", "a", "(II)Z", "", "c", "(I)V", "atIndex", "b", "(II)V", "d", "Landroidx/compose/ui/g0$d;", "g", "()Landroidx/compose/ui/g0$d;", "l", "(Landroidx/compose/ui/g0$d;)V", "I", "h", "()I", "m", "Landroidx/compose/runtime/collection/d;", "f", "()Landroidx/compose/runtime/collection/d;", "k", "(Landroidx/compose/runtime/collection/d;)V", "e", "j", "Z", "i", "()Z", "n", "(Z)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nNodeChain.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NodeChain.kt\nandroidx/compose/ui/node/NodeChain$Differ\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 3 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 4 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n*L\n1#1,778:1\n472#2:779\n472#2:780\n472#2:781\n472#2:782\n472#2:785\n472#2:786\n83#3:783\n247#4:784\n*S KotlinDebug\n*F\n+ 1 NodeChain.kt\nandroidx/compose/ui/node/NodeChain$Differ\n*L\n405#1:779\n412#1:780\n413#1:781\n438#1:782\n454#1:785\n455#1:786\n439#1:783\n439#1:784\n*E\n"})
    private final class a implements q {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private g0.d f34632a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f34633b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private androidx.compose.runtime.collection.d<g0.c> f34634c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private androidx.compose.runtime.collection.d<g0.c> f34635d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f34636e;

        public a(@qd.l g0.d dVar, int i10, @qd.l androidx.compose.runtime.collection.d<g0.c> dVar2, @qd.l androidx.compose.runtime.collection.d<g0.c> dVar3, boolean z10) {
            this.f34632a = dVar;
            this.f34633b = i10;
            this.f34634c = dVar2;
            this.f34635d = dVar3;
            this.f34636e = z10;
        }

        @Override // androidx.compose.ui.node.q
        public boolean a(int i10, int i11) {
            androidx.compose.runtime.collection.d<g0.c> dVar = this.f34634c;
            int i12 = this.f34633b;
            return l1.c((g0.c) dVar.f29587a[i10 + i12], (g0.c) this.f34635d.f29587a[i12 + i11]) != 0;
        }

        @Override // androidx.compose.ui.node.q
        public void b(int i10, int i11) {
            g0.d dVarZb = this.f34632a.zb();
            Intrinsics.m(dVarZb);
            b bVar = k1.this.f34631k;
            if (bVar != null) {
                androidx.compose.runtime.collection.d<g0.c> dVar = this.f34634c;
                bVar.d(i11, (g0.c) dVar.f29587a[this.f34633b + i11], dVarZb);
            }
            if ((dVarZb.Eb() & 2) != 0) {
                m1 m1VarAb = dVarZb.Ab();
                Intrinsics.m(m1VarAb);
                m1 m1VarY6 = m1VarAb.y6();
                m1 m1VarV6 = m1VarAb.v6();
                Intrinsics.m(m1VarV6);
                if (m1VarY6 != null) {
                    m1VarY6.d9(m1VarV6);
                }
                m1VarV6.e9(m1VarY6);
                k1.this.D(this.f34632a, m1VarV6);
            }
            this.f34632a = k1.this.h(dVarZb);
        }

        @Override // androidx.compose.ui.node.q
        public void c(int i10) {
            int i11 = this.f34633b + i10;
            g0.d dVar = this.f34632a;
            this.f34632a = k1.this.g((g0.c) this.f34635d.f29587a[i11], dVar);
            b bVar = k1.this.f34631k;
            if (bVar != null) {
                bVar.a(i11, i11, (g0.c) this.f34635d.f29587a[i11], dVar, this.f34632a);
            }
            if (!this.f34636e) {
                this.f34632a.Zb(true);
                return;
            }
            g0.d dVarZb = this.f34632a.zb();
            Intrinsics.m(dVarZb);
            m1 m1VarAb = dVarZb.Ab();
            Intrinsics.m(m1VarAb);
            g0 g0VarF = k.f(this.f34632a);
            if (g0VarF != null) {
                h0 h0Var = new h0(k1.this.n(), g0VarF);
                this.f34632a.fc(h0Var);
                k1.this.D(this.f34632a, h0Var);
                h0Var.e9(m1VarAb.y6());
                h0Var.d9(m1VarAb);
                m1VarAb.e9(h0Var);
            } else {
                this.f34632a.fc(m1VarAb);
            }
            this.f34632a.Nb();
            this.f34632a.Tb();
            p1.a(this.f34632a);
        }

        @Override // androidx.compose.ui.node.q
        public void d(int i10, int i11) {
            g0.d dVarZb = this.f34632a.zb();
            Intrinsics.m(dVarZb);
            this.f34632a = dVarZb;
            androidx.compose.runtime.collection.d<g0.c> dVar = this.f34634c;
            int i12 = this.f34633b;
            g0.c cVar = (g0.c) dVar.f29587a[i12 + i10];
            g0.c cVar2 = (g0.c) this.f34635d.f29587a[i12 + i11];
            if (Intrinsics.g(cVar, cVar2)) {
                b bVar = k1.this.f34631k;
                if (bVar != null) {
                    int i13 = this.f34633b;
                    bVar.e(i13 + i10, i13 + i11, cVar, cVar2, this.f34632a);
                    return;
                }
                return;
            }
            k1.this.R(cVar, cVar2, this.f34632a);
            b bVar2 = k1.this.f34631k;
            if (bVar2 != null) {
                int i14 = this.f34633b;
                bVar2.b(i14 + i10, i14 + i11, cVar, cVar2, this.f34632a);
            }
        }

        @qd.l
        public final androidx.compose.runtime.collection.d<g0.c> e() {
            return this.f34635d;
        }

        @qd.l
        public final androidx.compose.runtime.collection.d<g0.c> f() {
            return this.f34634c;
        }

        @qd.l
        public final g0.d g() {
            return this.f34632a;
        }

        public final int h() {
            return this.f34633b;
        }

        public final boolean i() {
            return this.f34636e;
        }

        public final void j(@qd.l androidx.compose.runtime.collection.d<g0.c> dVar) {
            this.f34635d = dVar;
        }

        public final void k(@qd.l androidx.compose.runtime.collection.d<g0.c> dVar) {
            this.f34634c = dVar;
        }

        public final void l(@qd.l g0.d dVar) {
            this.f34632a = dVar;
        }

        public final void m(int i10) {
            this.f34633b = i10;
        }

        public final void n(boolean z10) {
            this.f34636e = z10;
        }
    }

    /* JADX INFO: compiled from: NodeChain.kt */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\b`\u0018\u00002\u00020\u0001J/\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0010\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0010\u0010\u000fJ7\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u0007H&¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0017\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0017\u0010\u0018ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0019À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/node/k1$b;", "", "", "index", "Landroidx/compose/ui/g0$c;", "prev", "next", "Landroidx/compose/ui/g0$d;", "node", "", "c", "(ILandroidx/compose/ui/g0$c;Landroidx/compose/ui/g0$c;Landroidx/compose/ui/g0$d;)V", "oldIndex", "newIndex", "b", "(IILandroidx/compose/ui/g0$c;Landroidx/compose/ui/g0$c;Landroidx/compose/ui/g0$d;)V", "e", "atIndex", "element", "child", "inserted", "a", "(IILandroidx/compose/ui/g0$c;Landroidx/compose/ui/g0$d;Landroidx/compose/ui/g0$d;)V", "d", "(ILandroidx/compose/ui/g0$c;Landroidx/compose/ui/g0$d;)V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface b {
        void a(int i10, int i11, @qd.l g0.c cVar, @qd.l g0.d dVar, @qd.l g0.d dVar2);

        void b(int i10, int i11, @qd.l g0.c cVar, @qd.l g0.c cVar2, @qd.l g0.d dVar);

        void c(int i10, @qd.l g0.c cVar, @qd.l g0.c cVar2, @qd.l g0.d dVar);

        void d(int i10, @qd.l g0.c cVar, @qd.l g0.d dVar);

        void e(int i10, int i11, @qd.l g0.c cVar, @qd.l g0.c cVar2, @qd.l g0.d dVar);
    }

    /* JADX INFO: compiled from: NodeChain.kt */
    @Metadata(d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"androidx/compose/ui/node/k1$c", "Landroidx/compose/ui/g0$d;", "", "toString", "()Ljava/lang/String;", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class c extends g0.d {
        c() {
        }

        public String toString() {
            return "<Head>";
        }
    }

    public k1(@qd.l l0 l0Var) {
        this.f34621a = l0Var;
        c cVar = new c();
        cVar.Vb(-1);
        this.f34622b = cVar;
        y yVar = new y(l0Var);
        this.f34623c = yVar;
        this.f34624d = yVar;
        o2 o2VarJa = yVar.ja();
        this.f34625e = o2VarJa;
        this.f34626f = o2VarJa;
        this.f34629i = new androidx.compose.runtime.collection.d<>(new androidx.compose.ui.g0[16], 0);
    }

    private final g0.d C() {
        if (!(this.f34626f != this.f34622b)) {
            u0.a.i("padChain called on already padded chain");
        }
        g0.d dVar = this.f34626f;
        dVar.cc(this.f34622b);
        this.f34622b.Xb(dVar);
        return this.f34622b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void D(g0.d dVar, m1 m1Var) {
        for (g0.d dVarHb = dVar.Hb(); dVarHb != null; dVarHb = dVarHb.Hb()) {
            if (dVarHb == this.f34622b) {
                l0 l0VarL0 = this.f34621a.L0();
                m1Var.e9(l0VarL0 != null ? l0VarL0.i0() : null);
                this.f34624d = m1Var;
                return;
            } else {
                if ((dVarHb.Eb() & 2) != 0) {
                    return;
                }
                dVarHb.fc(m1Var);
            }
        }
    }

    private final g0.d E(g0.d dVar) {
        g0.d dVarZb = dVar.zb();
        g0.d dVarHb = dVar.Hb();
        if (dVarZb != null) {
            dVarZb.cc(dVarHb);
            dVar.Xb(null);
        }
        if (dVarHb != null) {
            dVarHb.Xb(dVarZb);
            dVar.cc(null);
        }
        Intrinsics.m(dVarHb);
        return dVarHb;
    }

    private final void I(int i10, androidx.compose.runtime.collection.d<g0.c> dVar, androidx.compose.runtime.collection.d<g0.c> dVar2, g0.d dVar3, boolean z10) {
        j1.e(dVar.J() - i10, dVar2.J() - i10, k(dVar3, i10, dVar, dVar2, z10));
        J();
    }

    private final void J() {
        int iEb = 0;
        for (g0.d dVarHb = this.f34625e.Hb(); dVarHb != null && dVarHb != this.f34622b; dVarHb = dVarHb.Hb()) {
            iEb |= dVarHb.Eb();
            dVarHb.Vb(iEb);
        }
    }

    private final g0.d P(g0.d dVar) {
        if (!(dVar == this.f34622b)) {
            u0.a.i("trimChain called on already trimmed chain");
        }
        g0.d dVarZb = this.f34622b.zb();
        if (dVarZb == null) {
            dVarZb = this.f34625e;
        }
        dVarZb.cc(null);
        this.f34622b.Xb(null);
        this.f34622b.Vb(-1);
        this.f34622b.fc(null);
        if (!(dVarZb != this.f34622b)) {
            u0.a.i("trimChain did not update the head");
        }
        return dVarZb;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void R(g0.c cVar, g0.c cVar2, g0.d dVar) {
        if ((cVar instanceof g1) && (cVar2 instanceof g1)) {
            l1.e((g1) cVar2, dVar);
            if (dVar.Lb()) {
                p1.e(dVar);
                return;
            } else {
                dVar.dc(true);
                return;
            }
        }
        if (!(dVar instanceof androidx.compose.ui.node.c)) {
            u0.a.i("Unknown Modifier.Node type");
            return;
        }
        ((androidx.compose.ui.node.c) dVar).lc(cVar2);
        if (dVar.Lb()) {
            p1.e(dVar);
        } else {
            dVar.dc(true);
        }
    }

    public static final int c(k1 k1Var) {
        return k1Var.f34626f.yb();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final g0.d g(g0.c cVar, g0.d dVar) {
        g0.d cVar2;
        if (cVar instanceof g1) {
            cVar2 = ((g1) cVar).a();
            cVar2.ac(p1.h(cVar2));
        } else {
            cVar2 = new androidx.compose.ui.node.c(cVar);
        }
        if (cVar2.Lb()) {
            u0.a.i("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        cVar2.Zb(true);
        y(cVar2, dVar);
        return cVar2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final g0.d h(g0.d dVar) {
        if (dVar.Lb()) {
            p1.d(dVar);
            dVar.Ub();
            dVar.Ob();
        }
        return E(dVar);
    }

    private final int j() {
        return this.f34626f.yb();
    }

    private final a k(g0.d dVar, int i10, androidx.compose.runtime.collection.d<g0.c> dVar2, androidx.compose.runtime.collection.d<g0.c> dVar3, boolean z10) {
        a aVar = this.f34630j;
        if (aVar == null) {
            a aVar2 = new a(dVar, i10, dVar2, dVar3, z10);
            this.f34630j = aVar2;
            return aVar2;
        }
        aVar.l(dVar);
        aVar.m(i10);
        aVar.k(dVar2);
        aVar.j(dVar3);
        aVar.n(z10);
        return aVar;
    }

    private final g0.d y(g0.d dVar, g0.d dVar2) {
        g0.d dVarZb = dVar2.zb();
        if (dVarZb != null) {
            dVarZb.cc(dVar);
            dVar.Xb(dVarZb);
        }
        dVar2.Xb(dVar);
        dVar.cc(dVar2);
        return dVar;
    }

    public final void A() {
        for (g0.d dVarZb = this.f34626f; dVarZb != null; dVarZb = dVarZb.zb()) {
            dVarZb.Nb();
        }
    }

    public final void B() {
        for (g0.d dVarHb = this.f34625e; dVarHb != null; dVarHb = dVarHb.Hb()) {
            if (dVarHb.Lb()) {
                dVarHb.Ob();
            }
        }
    }

    public final void F() {
        for (g0.d dVarHb = this.f34625e; dVarHb != null; dVarHb = dVarHb.Hb()) {
            if (dVarHb.Lb()) {
                dVarHb.Sb();
            }
        }
        H();
        B();
    }

    public final void G() {
        for (g0.d dVarZb = this.f34626f; dVarZb != null; dVarZb = dVarZb.zb()) {
            dVarZb.Tb();
            if (dVarZb.Db()) {
                p1.a(dVarZb);
            }
            if (dVarZb.Kb()) {
                p1.e(dVarZb);
            }
            dVarZb.Zb(false);
            dVarZb.dc(false);
        }
    }

    public final void H() {
        for (g0.d dVarHb = this.f34625e; dVarHb != null; dVarHb = dVarHb.Hb()) {
            if (dVarHb.Lb()) {
                dVarHb.Ub();
            }
        }
    }

    public final void K() {
        m1 h0Var;
        m1 m1Var = this.f34623c;
        for (g0.d dVarHb = this.f34625e.Hb(); dVarHb != null; dVarHb = dVarHb.Hb()) {
            g0 g0VarF = k.f(dVarHb);
            if (g0VarF != null) {
                if (dVarHb.Ab() != null) {
                    m1 m1VarAb = dVarHb.Ab();
                    Intrinsics.n(m1VarAb, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
                    h0Var = (h0) m1VarAb;
                    g0 g0VarLa = h0Var.la();
                    h0Var.za(g0VarF);
                    if (g0VarLa != dVarHb) {
                        h0Var.t7();
                    }
                } else {
                    h0Var = new h0(this.f34621a, g0VarF);
                    dVarHb.fc(h0Var);
                }
                m1Var.e9(h0Var);
                h0Var.d9(m1Var);
                m1Var = h0Var;
            } else {
                dVarHb.fc(m1Var);
            }
        }
        l0 l0VarL0 = this.f34621a.L0();
        m1Var.e9(l0VarL0 != null ? l0VarL0.i0() : null);
        this.f34624d = m1Var;
    }

    public final <T> T L(int i10) {
        if ((this.f34626f.yb() & i10) != 0) {
            for (g0.d dVarHb = this.f34625e; dVarHb != null; dVarHb = dVarHb.Hb()) {
                if ((dVarHb.Eb() & i10) != 0) {
                    Intrinsics.P();
                    throw null;
                }
            }
        }
        return null;
    }

    public final void M(int i10, @qd.l Function1<? super g0.d, Unit> function1) {
        if ((this.f34626f.yb() & i10) == 0) {
            return;
        }
        for (g0.d dVarHb = this.f34625e; dVarHb != null; dVarHb = dVarHb.Hb()) {
            if ((dVarHb.Eb() & i10) != 0) {
                function1.invoke(dVarHb);
            }
        }
    }

    public final void N(@qd.l Function1<? super g0.d, Unit> function1) {
        for (g0.d dVarHb = this.f34625e; dVarHb != null; dVarHb = dVarHb.Hb()) {
            function1.invoke(dVarHb);
        }
    }

    public final <T> void O(int i10, Function1<? super T, Unit> function1) {
        if ((this.f34626f.yb() & i10) != 0) {
            for (g0.d dVarHb = this.f34625e; dVarHb != null; dVarHb = dVarHb.Hb()) {
                if ((dVarHb.Eb() & i10) != 0) {
                    Intrinsics.P();
                    throw null;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q(@qd.l androidx.compose.ui.g0 g0Var) {
        androidx.compose.runtime.collection.d<g0.c> dVar;
        g0.d dVar2;
        g0.d dVarHb;
        g0.d dVar3;
        b bVar;
        g0.d dVarC = C();
        androidx.compose.runtime.collection.d<g0.c> dVar4 = this.f34627g;
        boolean z10 = false;
        int iJ = dVar4 != null ? dVar4.J() : 0;
        androidx.compose.runtime.collection.d<g0.c> dVar5 = this.f34628h;
        if (dVar5 == null) {
            dVar5 = new androidx.compose.runtime.collection.d<>(new g0.c[16], 0);
        }
        l1.a(g0Var, dVar5, this.f34629i);
        androidx.compose.runtime.collection.d<g0.c> dVar6 = null;
        if (dVar5.J() == iJ) {
            g0.d dVarZb = dVarC.zb();
            for (int i10 = 0; dVarZb != null && i10 < iJ; i10++) {
                if (dVar4 == null) {
                    throw androidx.compose.ui.autofill.a.a("expected prior modifier list to be non-empty");
                }
                g0.c cVar = (g0.c) dVar4.f29587a[i10];
                g0.c cVar2 = (g0.c) dVar5.f29587a[i10];
                int iC = l1.c(cVar, cVar2);
                if (iC != 0) {
                    if (iC != 1) {
                        if (iC == 2 && (bVar = this.f34631k) != null) {
                            bVar.e(i10, i10, cVar, cVar2, dVarZb);
                        }
                        dVar3 = dVarZb;
                    } else {
                        dVar3 = dVarZb;
                        R(cVar, cVar2, dVar3);
                        b bVar2 = this.f34631k;
                        if (bVar2 != null) {
                            bVar2.b(i10, i10, cVar, cVar2, dVar3);
                        }
                    }
                    dVarZb = dVar3.zb();
                } else {
                    g0.d dVar7 = dVarZb;
                    b bVar3 = this.f34631k;
                    if (bVar3 != null) {
                        bVar3.c(i10, cVar, cVar2, dVar7);
                    }
                    dVarHb = dVar7.Hb();
                    if (i10 < iJ) {
                        if (dVar4 == null) {
                            throw androidx.compose.ui.autofill.a.a("expected prior modifier list to be non-empty");
                        }
                        if (dVarHb == null) {
                            throw androidx.compose.ui.autofill.a.a("structuralUpdate requires a non-null tail");
                        }
                        dVar = dVar5;
                        I(i10, dVar4, dVar, dVarHb, !this.f34621a.R());
                        dVar2 = dVarC;
                        z10 = true;
                    }
                    dVar = dVar5;
                    dVar2 = dVarC;
                }
            }
            dVarHb = dVarZb;
            if (i10 < iJ) {
            }
            dVar = dVar5;
            dVar2 = dVarC;
        } else if (this.f34621a.R() && iJ == 0) {
            int i11 = 0;
            g0.d dVar8 = dVarC;
            while (i11 < dVar5.J()) {
                g0.c cVar3 = (g0.c) dVar5.f29587a[i11];
                g0.d dVarG = g(cVar3, dVar8);
                b bVar4 = this.f34631k;
                if (bVar4 != null) {
                    bVar4.a(0, i11, cVar3, dVar8, dVarG);
                }
                i11++;
                dVar8 = dVarG;
            }
            J();
            dVar = dVar5;
            dVar2 = dVarC;
            z10 = true;
        } else if (dVar5.J() != 0) {
            if (dVar4 == null) {
                dVar4 = new androidx.compose.runtime.collection.d<>(new g0.c[16], 0);
            }
            dVar = dVar5;
            dVar2 = dVarC;
            I(0, dVar4, dVar, dVar2, !this.f34621a.R());
            z10 = true;
        } else {
            if (dVar4 == null) {
                throw androidx.compose.ui.autofill.a.a("expected prior modifier list to be non-empty");
            }
            g0.d dVarZb2 = dVarC.zb();
            for (int i12 = 0; dVarZb2 != null && i12 < dVar4.J(); i12++) {
                b bVar5 = this.f34631k;
                if (bVar5 != null) {
                    bVar5.d(i12, (g0.c) dVar4.f29587a[i12], dVarZb2);
                }
                dVarZb2 = h(dVarZb2).zb();
            }
            y yVar = this.f34623c;
            l0 l0VarL0 = this.f34621a.L0();
            yVar.e9(l0VarL0 != null ? l0VarL0.i0() : null);
            this.f34624d = this.f34623c;
            dVar = dVar5;
            dVar2 = dVarC;
        }
        this.f34627g = dVar;
        if (dVar4 != null) {
            dVar4.clear();
            dVar6 = dVar4;
        }
        this.f34628h = dVar6;
        this.f34626f = P(dVar2);
        if (z10) {
            K();
        }
    }

    public final void S(@qd.m b bVar) {
        this.f34631k = bVar;
    }

    public final <T> T i(int i10, Function1<? super T, Boolean> function1) {
        if ((this.f34626f.yb() & i10) != 0) {
            for (g0.d dVarZb = this.f34626f; dVarZb != null; dVarZb = dVarZb.zb()) {
                if ((dVarZb.Eb() & i10) != 0) {
                    Intrinsics.P();
                    throw null;
                }
                if ((dVarZb.yb() & i10) == 0) {
                    break;
                }
            }
        }
        return null;
    }

    @qd.l
    public final g0.d l() {
        return this.f34626f;
    }

    @qd.l
    public final y m() {
        return this.f34623c;
    }

    @qd.l
    public final l0 n() {
        return this.f34621a;
    }

    @qd.l
    public final List<androidx.compose.ui.layout.l1> o() {
        androidx.compose.runtime.collection.d<g0.c> dVar = this.f34627g;
        if (dVar == null) {
            return EmptyList.f107855a;
        }
        int i10 = 0;
        androidx.compose.runtime.collection.d dVar2 = new androidx.compose.runtime.collection.d(new androidx.compose.ui.layout.l1[dVar.J()], 0);
        g0.d dVarZb = this.f34626f;
        while (dVarZb != null && dVarZb != this.f34625e) {
            m1 m1VarAb = dVarZb.Ab();
            if (m1VarAb == null) {
                throw new IllegalArgumentException("getModifierInfo called on node with no coordinator");
            }
            y1 y1VarW5 = m1VarAb.W5();
            y1 y1VarW52 = this.f34623c.W5();
            g0.d dVarZb2 = dVarZb.zb();
            if (dVarZb2 != this.f34625e || dVarZb.Ab() == dVarZb2.Ab()) {
                y1VarW52 = null;
            }
            if (y1VarW5 == null) {
                y1VarW5 = y1VarW52;
            }
            dVar2.add(new androidx.compose.ui.layout.l1((androidx.compose.ui.g0) dVar.f29587a[i10], m1VarAb, y1VarW5));
            dVarZb = dVarZb.zb();
            i10++;
        }
        return dVar2.i();
    }

    @qd.l
    public final m1 p() {
        return this.f34624d;
    }

    @qd.l
    public final g0.d q() {
        return this.f34625e;
    }

    public final boolean r(int i10) {
        return (i10 & this.f34626f.yb()) != 0;
    }

    public final boolean s(int i10) {
        return (i10 & this.f34626f.yb()) != 0;
    }

    public final <T> T t(int i10) {
        if ((this.f34626f.yb() & i10) != 0) {
            for (g0.d dVarZb = this.f34626f; dVarZb != null; dVarZb = dVarZb.zb()) {
                if ((dVarZb.Eb() & i10) != 0) {
                    Intrinsics.P();
                    throw null;
                }
                if ((dVarZb.yb() & i10) == 0) {
                    break;
                }
            }
        }
        return null;
    }

    @qd.l
    public String toString() {
        StringBuilder sb2 = new StringBuilder("[");
        g0.d dVarZb = this.f34626f;
        if (dVarZb == this.f34625e) {
            sb2.append("]");
        } else {
            while (true) {
                if (dVarZb == null || dVarZb == this.f34625e) {
                    break;
                }
                sb2.append(String.valueOf(dVarZb));
                if (dVarZb.zb() == this.f34625e) {
                    sb2.append("]");
                    break;
                }
                sb2.append(",");
                dVarZb = dVarZb.zb();
            }
        }
        return sb2.toString();
    }

    public final void u(int i10, @qd.l Function1<? super g0.d, Unit> function1) {
        if ((this.f34626f.yb() & i10) == 0) {
            return;
        }
        for (g0.d dVarZb = this.f34626f; dVarZb != null; dVarZb = dVarZb.zb()) {
            if ((dVarZb.Eb() & i10) != 0) {
                function1.invoke(dVarZb);
            }
            if ((dVarZb.yb() & i10) == 0) {
                return;
            }
        }
    }

    public final void v(@qd.l Function1<? super g0.d, Unit> function1) {
        for (g0.d dVarZb = this.f34626f; dVarZb != null; dVarZb = dVarZb.zb()) {
            function1.invoke(dVarZb);
        }
    }

    public final <T> void w(int i10, Function1<? super T, Unit> function1) {
        if ((this.f34626f.yb() & i10) != 0) {
            for (g0.d dVarZb = this.f34626f; dVarZb != null; dVarZb = dVarZb.zb()) {
                if ((dVarZb.Eb() & i10) != 0) {
                    Intrinsics.P();
                    throw null;
                }
                if ((dVarZb.yb() & i10) == 0) {
                    return;
                }
            }
        }
    }

    public final void x(@qd.l Function1<? super g0.d, Unit> function1) {
        for (g0.d dVarZb = this.f34626f; dVarZb != null && dVarZb != this.f34625e; dVarZb = dVarZb.zb()) {
            function1.invoke(dVarZb);
        }
    }

    public final boolean z() {
        return this.f34622b.zb() != null;
    }
}