package androidx.compose.runtime.composer.linkbuffer;

import androidx.compose.runtime.a3;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.t3;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SlotTableReader.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0015\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006H\u0082\b¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\r\u001a\u0004\u0018\u00010\u00012\n\u0010\u000b\u001a\u00060\tj\u0002`\n2\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u000f\u001a\u0004\u0018\u00010\u00012\n\u0010\u000b\u001a\u00060\tj\u0002`\n2\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\t2\n\u0010\u000b\u001a\u00060\tj\u0002`\n¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0013\u001a\u0004\u0018\u00010\u00012\n\u0010\u0012\u001a\u00060\tj\u0002`\n¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\u00152\n\u0010\u000b\u001a\u00060\tj\u0002`\n¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0018\u001a\u0004\u0018\u00010\u00012\n\u0010\u000b\u001a\u00060\tj\u0002`\n¢\u0006\u0004\b\u0018\u0010\u0014J\u001b\u0010\u0019\u001a\u0004\u0018\u00010\u00012\n\u0010\u0012\u001a\u00060\tj\u0002`\n¢\u0006\u0004\b\u0019\u0010\u0014J\u0019\u0010\u001a\u001a\u00020\u00152\n\u0010\u0012\u001a\u00060\tj\u0002`\n¢\u0006\u0004\b\u001a\u0010\u0017J\u001b\u0010\u001b\u001a\u0004\u0018\u00010\u00012\n\u0010\u0012\u001a\u00060\tj\u0002`\n¢\u0006\u0004\b\u001b\u0010\u0014J\u001b\u0010\u001c\u001a\u0004\u0018\u00010\u00012\n\u0010\u0012\u001a\u00060\tj\u0002`\n¢\u0006\u0004\b\u001c\u0010\u0014J\u0019\u0010\u001d\u001a\u00020\t2\n\u0010\u0012\u001a\u00060\tj\u0002`\n¢\u0006\u0004\b\u001d\u0010\u0011J\u0019\u0010\u001e\u001a\u00020\t2\n\u0010\u0012\u001a\u00060\tj\u0002`\n¢\u0006\u0004\b\u001e\u0010\u0011J\u0019\u0010\u001f\u001a\u00020\t2\n\u0010\u0012\u001a\u00060\tj\u0002`\n¢\u0006\u0004\b\u001f\u0010\u0011J\u0019\u0010 \u001a\u00020\t2\n\u0010\u0012\u001a\u00060\tj\u0002`\n¢\u0006\u0004\b \u0010\u0011J\u0011\u0010#\u001a\u00060!j\u0002`\"¢\u0006\u0004\b#\u0010$J\u0011\u0010%\u001a\u00060!j\u0002`\"¢\u0006\u0004\b%\u0010$J\u0019\u0010&\u001a\u00020\u00152\n\u0010\u0012\u001a\u00060\tj\u0002`\n¢\u0006\u0004\b&\u0010\u0017J\u0019\u0010'\u001a\u00020\u00152\n\u0010\u0012\u001a\u00060\tj\u0002`\n¢\u0006\u0004\b'\u0010\u0017J\u001d\u0010)\u001a\u00060\tj\u0002`(2\n\u0010\u000b\u001a\u00060\tj\u0002`\n¢\u0006\u0004\b)\u0010\u0011J\u0011\u0010*\u001a\u00060\tj\u0002`(¢\u0006\u0004\b*\u0010+J\r\u0010-\u001a\u00020,¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020,¢\u0006\u0004\b/\u0010.J\r\u00100\u001a\u00020,¢\u0006\u0004\b0\u0010.J\r\u00101\u001a\u00020,¢\u0006\u0004\b1\u0010.J\r\u00102\u001a\u00020\t¢\u0006\u0004\b2\u0010+J\r\u00103\u001a\u00020,¢\u0006\u0004\b3\u0010.J\u0019\u00105\u001a\u00020,2\n\u00104\u001a\u00060\tj\u0002`\n¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b7\u00108J\u0019\u00109\u001a\u00020\t2\n\u0010\u0012\u001a\u00060\tj\u0002`\n¢\u0006\u0004\b9\u0010\u0011J\u0017\u0010;\u001a\u0004\u0018\u00010\u00012\u0006\u0010:\u001a\u00020\t¢\u0006\u0004\b;\u0010\u0014J\r\u0010<\u001a\u00020,¢\u0006\u0004\b<\u0010.J\r\u0010=\u001a\u00020,¢\u0006\u0004\b=\u0010.J\u0019\u0010>\u001a\u00020,2\n\u0010\u0012\u001a\u00060\tj\u0002`\n¢\u0006\u0004\b>\u00106J\u0019\u0010@\u001a\u00020,2\n\u0010?\u001a\u00060!j\u0002`\"¢\u0006\u0004\b@\u0010AJ\u0013\u0010D\u001a\b\u0012\u0004\u0012\u00020C0B¢\u0006\u0004\bD\u0010EJ'\u0010H\u001a\u00020,2\f\b\u0002\u0010F\u001a\u00060\tj\u0002`\n2\n\u0010G\u001a\u00060\tj\u0002`(¢\u0006\u0004\bH\u0010IJ\u0019\u0010J\u001a\u00020,2\n\u0010G\u001a\u00060\tj\u0002`(¢\u0006\u0004\bJ\u00106J%\u0010K\u001a\u00020,2\n\u0010\u0012\u001a\u00060\tj\u0002`\n2\n\u0010G\u001a\u00060\tj\u0002`(¢\u0006\u0004\bK\u0010IJM\u0010R\u001a\u00020,2\n\u0010L\u001a\u00060\tj\u0002`\n2\b\b\u0002\u0010M\u001a\u00020\u00152%\u0010Q\u001a!\u0012\u0017\u0012\u00150\tj\u0002`\n¢\u0006\f\bO\u0012\b\bP\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00150NH\u0086\b¢\u0006\u0004\bR\u0010SJ¸\u0001\u0010X\u001a\u00020,2\n\u0010\u0012\u001a\u00060\tj\u0002`\n2%\u0010T\u001a!\u0012\u0017\u0012\u00150\tj\u0002`\n¢\u0006\f\bO\u0012\b\bP\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00150N2%\u0010U\u001a!\u0012\u0017\u0012\u00150\tj\u0002`\n¢\u0006\f\bO\u0012\b\bP\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00150N2%\u0010V\u001a!\u0012\u0017\u0012\u00150\tj\u0002`\n¢\u0006\f\bO\u0012\b\bP\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020,0N2%\u0010W\u001a!\u0012\u0017\u0012\u00150\tj\u0002`\n¢\u0006\f\bO\u0012\b\bP\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020,0NH\u0086\b¢\u0006\u0004\bX\u0010YJC\u0010Z\u001a\u00020,2\n\u0010\u0012\u001a\u00060\tj\u0002`\n2%\u0010U\u001a!\u0012\u0017\u0012\u00150!j\u0002`\"¢\u0006\f\bO\u0012\b\bP\u0012\u0004\b\b(?\u0012\u0004\u0012\u00020,0NH\u0086\b¢\u0006\u0004\bZ\u0010[R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_R\u0016\u0010b\u001a\u00020`8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010aR\u0016\u0010f\u001a\u00020c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u001e\u0010h\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010gR\u0016\u00104\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010iR\u0016\u0010j\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010iR\"\u0010l\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010i\u001a\u0004\bi\u0010+\"\u0004\bk\u00106R\"\u0010o\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010i\u001a\u0004\bm\u0010+\"\u0004\bn\u00106R\u0014\u0010r\u001a\u00020p8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010qR\u0016\u0010s\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010iR$\u0010w\u001a\u00020\u00152\u0006\u0010t\u001a\u00020\u00158\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b)\u00107\u001a\u0004\bu\u0010vR$\u0010y\u001a\u00020\u00152\u0006\u0010t\u001a\u00020\u00158\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b;\u00107\u001a\u0004\bx\u0010vR\u0016\u0010z\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010iR,\u0010}\u001a\u00060\tj\u0002`\n2\n\u0010t\u001a\u00060\tj\u0002`\n8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b{\u0010+\"\u0004\b|\u00106R-\u0010\u0080\u0001\u001a\u00060\tj\u0002`\n2\n\u0010t\u001a\u00060\tj\u0002`\n8F@BX\u0086\u000e¢\u0006\f\u001a\u0004\b~\u0010+\"\u0004\b\u007f\u00106R\u0012\u0010\f\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\b\u0081\u0001\u0010+R\u0013\u0010\u0083\u0001\u001a\u00020\u00158F¢\u0006\u0007\u001a\u0005\b\u0082\u0001\u0010vR\u0013\u0010\u0085\u0001\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\b\u0084\u0001\u0010+R\u0013\u0010\u0087\u0001\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\b\u0086\u0001\u0010+R\u0015\u0010\u0089\u0001\u001a\u0004\u0018\u00010\u00018F¢\u0006\u0007\u001a\u0005\b\u0088\u0001\u00108R\u0013\u0010\u008b\u0001\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\b\u008a\u0001\u0010+R\u0015\u0010\u008d\u0001\u001a\u0004\u0018\u00010\u00018F¢\u0006\u0007\u001a\u0005\b\u008c\u0001\u00108R\u0015\u0010\u008f\u0001\u001a\u0004\u0018\u00010\u00018F¢\u0006\u0007\u001a\u0005\b\u008e\u0001\u00108R\u0013\u0010\u0091\u0001\u001a\u00020\u00158F¢\u0006\u0007\u001a\u0005\b\u0090\u0001\u0010vR\u0013\u0010\u0093\u0001\u001a\u00020\u00158F¢\u0006\u0007\u001a\u0005\b\u0092\u0001\u0010vR\u0013\u0010\u0095\u0001\u001a\u00020\u00158F¢\u0006\u0007\u001a\u0005\b\u0094\u0001\u0010vR\u0013\u0010\u0097\u0001\u001a\u00020\u00158F¢\u0006\u0007\u001a\u0005\b\u0096\u0001\u0010vR\u0017\u0010\u0099\u0001\u001a\u00060\tj\u0002`\n8F¢\u0006\u0007\u001a\u0005\b\u0098\u0001\u0010+R\u0017\u0010\u009b\u0001\u001a\u00060\tj\u0002`\n8F¢\u0006\u0007\u001a\u0005\b\u009a\u0001\u0010+R\u0015\u0010\u009f\u0001\u001a\u00030\u009c\u00018F¢\u0006\b\u001a\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0017\u0010¡\u0001\u001a\u00060!j\u0002`\"8F¢\u0006\u0007\u001a\u0005\b \u0001\u0010$R\u0015\u0010£\u0001\u001a\u0004\u0018\u00010\u00018F¢\u0006\u0007\u001a\u0005\b¢\u0001\u00108R\u0013\u0010¥\u0001\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\b¤\u0001\u0010+R\u0013\u0010§\u0001\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\b¦\u0001\u0010+R\u0018\u0010ª\u0001\u001a\u00070\tj\u0003`¨\u00018F¢\u0006\u0007\u001a\u0005\b©\u0001\u0010+R\u0013\u0010¬\u0001\u001a\u00020\t8F¢\u0006\u0007\u001a\u0005\b«\u0001\u0010+¨\u0006\u00ad\u0001"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/e0;", "", "Landroidx/compose/runtime/composer/linkbuffer/r;", "table", "<init>", "(Landroidx/compose/runtime/composer/linkbuffer/r;)V", "", "y0", "()[Ljava/lang/Object;", "", "Landroidx/compose/runtime/composer/linkbuffer/GroupAddress;", "address", "slotIndex", "m", "(II)Ljava/lang/Object;", "z", "c0", "(I)I", "group", "M", "(I)Ljava/lang/Object;", "", "R", "(I)Z", "P", "O", "X", "b0", "Y", "e0", "j", "a0", "e", "", "Landroidx/compose/runtime/composer/linkbuffer/GroupHandle;", "Q", "()J", "l0", "f0", "S", "Landroidx/compose/runtime/composer/linkbuffer/GroupFlags;", "k", "d0", "()I", "", "f", "()V", "s0", "t0", "h", "q0", "r0", "parent", "k0", "(I)V", "Z", "()Ljava/lang/Object;", "N", "index", "l", "d", "g", "i0", "handle", "j0", "(J)V", "", "Landroidx/compose/runtime/composer/linkbuffer/j;", "i", "()Ljava/util/List;", "groupAddress", "flags", "b", "(II)V", "g0", "h0", "start", "includeSiblingsOfStartGroup", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "visit", "w0", "(IZLkotlin/jvm/functions/Function1;)V", "enter", "block", "exit", "skip", "v0", "(ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "u0", "(ILkotlin/jvm/functions/Function1;)V", "a", "Landroidx/compose/runtime/composer/linkbuffer/r;", "L", "()Landroidx/compose/runtime/composer/linkbuffer/r;", "Landroidx/compose/runtime/composer/linkbuffer/t;", "Landroidx/compose/runtime/composer/linkbuffer/t;", "addressSpace", "", "c", "[I", "groups", "[Ljava/lang/Object;", "slots", "I", "_current", "o0", "slotCurrent", "J", "p0", "slotEnd", "Landroidx/compose/runtime/a3;", "Landroidx/compose/runtime/a3;", "previousSlotCurrentOffset", "emptyCount", "value", "u", "()Z", "hadNext", "T", "isClosed", "_previousSibling", "n", "m0", "current", "G", "n0", "previousSibling", "K", "U", "isEmpty", "H", "remainingSlots", "B", "parentCurrentSlotOffset", "p", "groupAux", "q", "groupKey", "s", "groupObjectKey", "r", "groupNode", "v", "hasObjectKey", "V", "isGroupEnd", "W", "isNode", "w", "inEmpty", "o", "currentGroup", "C", "parentGroup", "Landroidx/compose/runtime/composer/linkbuffer/k;", "A", "()Landroidx/compose/runtime/composer/linkbuffer/k;", "parentAnchor", "D", "parentHandle", "E", "parentNode", "y", "nodeCount", "F", "parentNodeCount", "Landroidx/compose/runtime/composer/linkbuffer/SlotAddress;", "t", "groupReferenceSlotStartAddress", "x", "nextParentSlotAddress", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSlotTableReader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTableReader.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableReader\n+ 2 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n+ 3 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 GroupFlags.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupFlagsKt\n+ 6 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilderKt\n+ 7 GroupHandle.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupHandleKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable\n+ 10 Stack.kt\nandroidx/compose/runtime/IntStack\n*L\n1#1,495:1\n451#1,7:518\n451#1,7:532\n451#1,7:544\n451#1,7:570\n961#2:496\n1077#2:497\n961#2:498\n958#2:499\n1080#2:501\n1077#2:503\n1082#2:505\n958#2:508\n961#2:512\n1077#2:513\n946#2:514\n958#2:515\n961#2:516\n1077#2:525\n958#2:527\n958#2:529\n961#2:530\n1077#2:539\n958#2:541\n961#2:542\n1077#2:551\n958#2:553\n958#2:555\n958#2:558\n958#2:560\n961#2:564\n1077#2:565\n961#2:566\n1077#2:567\n958#2:568\n961#2:577\n1077#2:578\n952#2:579\n955#2:580\n949#2:581\n958#2:582\n958#2:585\n958#2:587\n958#2:588\n955#2:589\n961#2:590\n958#2:591\n1077#2:592\n1077#2:593\n1080#2:596\n1082#2:598\n1077#2:599\n949#2:605\n952#2:606\n961#2:607\n1077#2:608\n1080#2:611\n1082#2:613\n1077#2:614\n958#2:616\n949#2:620\n946#2:621\n961#2:626\n1080#2:628\n1077#2:630\n1082#2:632\n952#2:643\n958#2:649\n961#2:650\n1077#2:651\n946#2:652\n949#2:660\n952#2:670\n958#2:673\n980#2,2:675\n958#2:685\n980#2,2:687\n952#2:699\n958#2:702\n955#2:705\n958#2:708\n949#2:710\n980#2,2:712\n949#2:731\n955#2:735\n949#2:753\n955#2:757\n709#3:500\n710#3:502\n711#3:504\n712#3:506\n702#3,2:594\n704#3:597\n705#3:600\n702#3,2:609\n704#3:612\n705#3:615\n709#3:627\n710#3:629\n711#3:631\n712#3:633\n494#3,4:645\n498#3:659\n500#3:661\n530#3,7:663\n537#3,2:671\n539#3,3:677\n542#3:684\n527#3,10:689\n537#3,2:700\n518#3,2:703\n520#3,2:706\n522#3:709\n524#3:711\n539#3,3:714\n542#3:721\n528#3:722\n574#3,8:723\n582#3,3:732\n585#3,4:736\n589#3,4:741\n574#3,8:745\n582#3,3:754\n585#3,8:758\n1#4:507\n114#5:509\n124#5:511\n162#5:526\n169#5:540\n178#5:552\n124#5:559\n114#5:561\n124#5:563\n124#5:583\n114#5:617\n124#5:619\n169#5:654\n114#5:656\n124#5:658\n529#6:510\n529#6:517\n529#6:528\n529#6:531\n529#6:543\n529#6:554\n529#6:556\n529#6:562\n529#6:569\n529#6:586\n529#6:618\n529#6:653\n529#6:657\n529#6:674\n529#6:686\n70#7:557\n70#7:584\n70#7:638\n70#7:655\n70#7:766\n70#7:767\n1395#8,4:601\n1395#8,4:622\n1409#8,4:634\n1395#8,4:639\n1395#8,4:680\n1395#8,4:717\n314#9:644\n319#9:662\n84#10:740\n*S KotlinDebug\n*F\n+ 1 SlotTableReader.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableReader\n*L\n112#1:518,7\n126#1:532,7\n134#1:544,7\n181#1:570,7\n43#1:496\n43#1:497\n71#1:498\n73#1:499\n74#1:501\n74#1:503\n74#1:505\n86#1:508\n90#1:512\n92#1:513\n100#1:514\n109#1:515\n110#1:516\n112#1:525\n120#1:527\n123#1:529\n124#1:530\n126#1:539\n131#1:541\n132#1:542\n134#1:551\n142#1:553\n147#1:555\n166#1:558\n169#1:560\n172#1:564\n172#1:565\n177#1:566\n177#1:567\n180#1:568\n181#1:577\n181#1:578\n184#1:579\n186#1:580\n188#1:581\n190#1:582\n201#1:585\n205#1:587\n207#1:588\n223#1:589\n226#1:590\n228#1:591\n229#1:592\n230#1:593\n230#1:596\n230#1:598\n230#1:599\n247#1:605\n248#1:606\n252#1:607\n253#1:608\n253#1:611\n253#1:613\n253#1:614\n261#1:616\n262#1:620\n296#1:621\n315#1:626\n317#1:628\n317#1:630\n317#1:632\n334#1:643\n349#1:649\n350#1:650\n350#1:651\n353#1:652\n348#1:660\n371#1:670\n372#1:673\n376#1:675,2\n386#1:685\n389#1:687,2\n394#1:699\n395#1:702\n397#1:705\n398#1:708\n397#1:710\n402#1:712,2\n411#1:731\n411#1:735\n411#1:753\n411#1:757\n74#1:500\n74#1:502\n74#1:504\n74#1:506\n230#1:594,2\n230#1:597\n230#1:600\n253#1:609,2\n253#1:612\n253#1:615\n317#1:627\n317#1:629\n317#1:631\n317#1:633\n348#1:645,4\n348#1:659\n348#1:661\n371#1:663,7\n371#1:671,2\n371#1:677,3\n371#1:684\n394#1:689,10\n394#1:700,2\n397#1:703,2\n397#1:706,2\n397#1:709\n397#1:711\n394#1:714,3\n394#1:721\n394#1:722\n411#1:723,8\n411#1:732,3\n411#1:736,4\n411#1:741,4\n411#1:745,8\n411#1:754,3\n411#1:758,8\n86#1:509\n86#1:511\n112#1:526\n126#1:540\n134#1:552\n166#1:559\n169#1:561\n169#1:563\n190#1:583\n261#1:617\n261#1:619\n356#1:654\n359#1:656\n359#1:658\n86#1:510\n111#1:517\n120#1:528\n125#1:531\n133#1:543\n142#1:554\n147#1:556\n169#1:562\n180#1:569\n201#1:586\n261#1:618\n355#1:653\n359#1:657\n375#1:674\n387#1:686\n159#1:557\n198#1:584\n327#1:638\n358#1:655\n442#1:766\n445#1:767\n239#1:601,4\n305#1:622,4\n326#1:634,4\n331#1:639,4\n371#1:680,4\n394#1:717,4\n348#1:644\n371#1:662\n411#1:740\n*E\n"})
public final class e0 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f30028n = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final r f30029a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private t f30030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private int[] f30031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private Object[] f30032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f30033e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f30034f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f30035g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f30036h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final a3 f30037i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f30038j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f30039k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f30040l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f30041m;

    public e0(@qd.l r rVar) {
        this.f30029a = rVar;
        t tVarQ0 = rVar.q0();
        this.f30030b = tVarQ0;
        this.f30031c = tVarQ0.p();
        this.f30032d = rVar.q0().r();
        this.f30033e = -1;
        this.f30034f = rVar.x0();
        this.f30037i = new a3();
        this.f30041m = -1;
    }

    public static void c(e0 e0Var, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = e0Var.f30033e;
        }
        e0Var.b(i10, i11);
    }

    private final void m0(int i10) {
        this.f30034f = i10;
    }

    private final int n() {
        return this.f30034f;
    }

    private final void n0(int i10) {
        this.f30041m = i10;
    }

    public static /* synthetic */ void x0(e0 e0Var, int i10, boolean z10, Function1 function1, int i11, Object obj) {
        int i12;
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        t tVar = e0Var.f30030b;
        if (i10 < 0) {
            return;
        }
        a3 a3Var = new a3();
        int[] iArrP = tVar.p();
        int iJ = i10;
        while (true) {
            boolean zBooleanValue = ((Boolean) function1.invoke(Integer.valueOf(iJ))).booleanValue();
            if ((iJ != i10 || z10) && (i12 = iArrP[iJ + 1]) >= 0) {
                a3Var.l(i12);
            }
            iJ = iArrP[iJ + 3];
            if (!zBooleanValue || iJ < 0) {
                if (a3Var.f29555b == 0) {
                    return;
                } else {
                    iJ = a3Var.j();
                }
            }
        }
    }

    private final Object[] y0() {
        if (this.f30038j > 0) {
            this.f30032d = this.f30030b.r();
        }
        return this.f30032d;
    }

    @qd.l
    public final k A() {
        return this.f30030b.e(this.f30033e);
    }

    public final int B() {
        int i10 = this.f30031c[this.f30033e + 5];
        if (i10 == -1) {
            return 0;
        }
        return this.f30035g - (i10 >> 4);
    }

    public final int C() {
        return this.f30033e;
    }

    public final long D() {
        int i10 = this.f30033e;
        UInt.h(i10);
        return (((long) 0) << 32) | (((long) i10) & 4294967295L);
    }

    @qd.m
    public final Object E() {
        return O(this.f30033e);
    }

    public final int F() {
        int i10 = this.f30033e;
        if (i10 == -1) {
            return 0;
        }
        int i11 = this.f30031c[i10 + 4];
        if ((i11 & 8388608) == 8388608) {
            return 1;
        }
        return i11 & g.f30058e;
    }

    public final int G() {
        return this.f30041m;
    }

    public final int H() {
        return this.f30036h - this.f30035g;
    }

    public final int I() {
        return this.f30035g;
    }

    public final int J() {
        return this.f30036h;
    }

    public final int K() {
        int i10 = this.f30033e;
        if (i10 >= 0) {
            return this.f30035g - (this.f30031c[i10 + 5] >> 4);
        }
        return 0;
    }

    @qd.l
    public final r L() {
        return this.f30029a;
    }

    @qd.m
    public final Object M(int i10) {
        int[] iArr = this.f30031c;
        int i11 = iArr[i10 + 4];
        int i12 = iArr[i10 + 5];
        if ((i11 & f.f30044c) != 33554432) {
            return androidx.compose.runtime.h0.f30440a.a();
        }
        if (this.f30038j > 0) {
            this.f30032d = this.f30030b.r();
        }
        return this.f30032d[Integer.bitCount(i11 & 25165824) + (i12 >> 4)];
    }

    public final int N(int i10) {
        return this.f30031c[i10];
    }

    @qd.m
    public final Object O(int i10) {
        int[] iArr = this.f30031c;
        int i11 = iArr[i10 + 4];
        int i12 = iArr[i10 + 5];
        if ((i11 & 8388608) != 8388608) {
            return null;
        }
        if (this.f30038j > 0) {
            this.f30032d = this.f30030b.r();
        }
        return this.f30032d[i12 >> 4];
    }

    @qd.m
    public final Object P(int i10) {
        int[] iArr = this.f30031c;
        int i11 = iArr[i10 + 4];
        int i12 = iArr[i10 + 5];
        if ((i11 & 16777216) != 16777216) {
            return null;
        }
        if (this.f30038j > 0) {
            this.f30032d = this.f30030b.r();
        }
        return this.f30032d[Integer.bitCount(i11 & 8388608) + (i12 >> 4)];
    }

    public final long Q() {
        return h.d(this.f30033e, this.f30041m, this.f30034f);
    }

    public final boolean R(int i10) {
        return (this.f30031c[i10 + 4] & 16777216) == 16777216;
    }

    public final boolean S(int i10) {
        return (this.f30031c[i10 + 4] & 201326592) != 0;
    }

    public final boolean T() {
        return this.f30040l;
    }

    public final boolean U() {
        return this.f30029a.isEmpty();
    }

    public final boolean V() {
        return this.f30034f == -1 && !w();
    }

    public final boolean W() {
        return (this.f30031c[this.f30034f + 4] & 8388608) == 8388608;
    }

    public final boolean X(int i10) {
        return (this.f30031c[i10 + 4] & 8388608) == 8388608;
    }

    @qd.m
    public final Object Y(int i10) {
        if ((this.f30031c[i10 + 4] & 8388608) != 8388608) {
            return androidx.compose.runtime.h0.f30440a.a();
        }
        if (this.f30038j > 0) {
            this.f30032d = this.f30030b.r();
        }
        return this.f30032d[this.f30031c[i10 + 5] >> 4];
    }

    @qd.m
    public final Object Z() {
        int i10;
        if (w() || (i10 = this.f30035g) >= this.f30036h) {
            this.f30039k = false;
            return androidx.compose.runtime.h0.f30440a.a();
        }
        this.f30039k = true;
        Object[] objArr = this.f30032d;
        this.f30035g = i10 + 1;
        return objArr[i10];
    }

    public final int a0(int i10) {
        return this.f30031c[i10 + 1];
    }

    public final void b(int i10, int i11) {
        int iH = f.h(i11);
        int[] iArrP = this.f30030b.p();
        int[] iArrP2 = this.f30029a.q0().p();
        int i12 = i10;
        while (i12 > 0) {
            int i13 = i12 + 4;
            int i14 = iArrP[i13];
            int i15 = i12 == i10 ? i11 : iH;
            if ((i15 & i14) == i15) {
                return;
            }
            iArrP[i13] = i14 | i15;
            i12 = iArrP2[i12 + 2];
        }
        if (i12 != 0) {
            return;
        }
        t3.a("Traversing parent of group not in the slot table: ", i10);
    }

    @qd.m
    public final Object b0(int i10) {
        return this.f30032d[this.f30031c[i10 + 5] >> 4];
    }

    public final int c0(int i10) {
        int i11 = this.f30031c[i10 + 4];
        if ((i11 & 8388608) == 8388608) {
            return 1;
        }
        return i11 & g.f30058e;
    }

    public final void d() {
        this.f30038j++;
    }

    public final int d0() {
        return k(this.f30033e);
    }

    public final int e(int i10) {
        return this.f30031c[i10 + 4] & g.f30058e;
    }

    public final int e0(int i10) {
        return this.f30031c[i10 + 2];
    }

    public final void f() {
        if (this.f30040l) {
            return;
        }
        this.f30040l = true;
        this.f30029a.e0(this);
    }

    public final boolean f0(int i10) {
        return (this.f30031c[i10 + 4] & 67108864) == 67108864;
    }

    public final void g() {
        if (!(this.f30038j > 0)) {
            androidx.compose.runtime.j0.d("Unbalanced begin/end empty");
        }
        int i10 = this.f30038j - 1;
        this.f30038j = i10;
        if (i10 == 0) {
            this.f30032d = this.f30030b.r();
            int[] iArrP = this.f30030b.p();
            this.f30031c = iArrP;
            int i11 = this.f30036h - this.f30035g;
            int i12 = iArrP[this.f30033e + 5];
            if (i12 != -1) {
                t tVar = this.f30030b;
                int iN = (i12 & 15) + 1;
                int i13 = i12 >> 4;
                if (iN > 15) {
                    iN = tVar.q().n(i13);
                }
                int i14 = i13 + iN;
                this.f30035g = i14 - i11;
                this.f30036h = i14;
            }
        }
    }

    public final void g0(int i10) {
        h0(this.f30033e, i10);
    }

    public final void h() {
        int iN;
        int i10 = this.f30033e;
        int[] iArr = this.f30031c;
        if (i10 + 6 > iArr.length) {
            return;
        }
        int i11 = iArr[i10 + 1];
        int i12 = iArr[i10 + 2];
        this.f30033e = i12;
        this.f30041m = i10;
        this.f30034f = i11;
        int i13 = iArr[i12 + 5];
        int i14 = i13 >> 4;
        t tVar = this.f30030b;
        if (i13 == -1) {
            iN = 0;
        } else {
            iN = (i13 & 15) + 1;
            if (iN > 15) {
                iN = tVar.q().n(i14);
            }
        }
        int i15 = i14 + iN;
        this.f30036h = i15;
        this.f30035g = i15 - this.f30037i.k(0);
    }

    public final void h0(int i10, int i11) {
        int[] iArrP = this.f30030b.p();
        int i12 = i10 + 4;
        int i13 = iArrP[i12];
        if ((i11 & i13) == i11) {
            int i14 = i13 & (~i11);
            iArrP[i12] = i14;
            int iH = f.h(i11);
            if ((i14 & iH) != 0) {
                return;
            }
            int i15 = i11 | iH;
            int[] iArrP2 = this.f30030b.p();
            int i16 = iArrP2[i10 + 2];
            while (i16 > 0) {
                int i17 = i16 + 4;
                int i18 = iArrP[i17];
                if ((i18 & iH) == 0) {
                    return;
                }
                int[] iArrP3 = this.f30030b.p();
                for (int i19 = iArrP3[i16 + 3]; i19 > 0; i19 = iArrP3[i19 + 1]) {
                    if ((iArrP[i19 + 4] & i15) != 0) {
                        return;
                    }
                }
                iArrP[i17] = i18 & (~iH);
                i16 = iArrP2[i16 + 2];
            }
            if (i16 != 0) {
                return;
            }
            t3.a("Traversing parent of group not in the slot table: ", i10);
        }
    }

    @qd.l
    public final List<j> i() {
        ArrayList arrayList = new ArrayList();
        if (!w()) {
            int i10 = this.f30041m;
            int[] iArr = this.f30031c;
            Object[] objArr = this.f30032d;
            r rVar = this.f30029a;
            int i11 = this.f30034f;
            int[] iArrP = rVar.q0().p();
            int i12 = i10;
            int i13 = i11;
            int i14 = 0;
            while (i13 >= 0) {
                int i15 = iArr[i13 + 4];
                int i16 = iArr[i13 + 5] >> 4;
                int i17 = iArr[i13];
                Object obj = (i15 & 16777216) == 16777216 ? objArr[Integer.bitCount(i15 & 8388608) + i16] : null;
                UInt.h(i13);
                arrayList.add(new j(i17, obj, (((long) i12) << 32) | (((long) i13) & 4294967295L), (i15 & 8388608) == 8388608 ? 1 : 8388607 & i15, i14));
                i12 = i13;
                i13 = iArrP[i13 + 1];
                i14++;
            }
        }
        return arrayList;
    }

    public final void i0(int i10) {
        UInt.h(i10);
        j0((((long) 0) << 32) | (((long) i10) & 4294967295L));
    }

    public final int j(int i10) {
        return this.f30031c[i10 + 3];
    }

    public final void j0(long j10) {
        if (w()) {
            androidx.compose.runtime.j0.d("Cannot reposition while in an empty region");
        }
        int i10 = (int) j10;
        this.f30034f = i10;
        this.f30041m = (int) (j10 >>> 32);
        this.f30033e = this.f30031c[i10 + 2];
    }

    public final int k(int i10) {
        return this.f30031c[i10 + 4];
    }

    public final void k0(int i10) {
        this.f30041m = 0;
        this.f30033e = i10;
        this.f30035g = 0;
        this.f30036h = 0;
    }

    @qd.m
    public final Object l(int i10) {
        return m(this.f30034f, i10);
    }

    public final long l0() {
        int iX0 = this.f30029a.x0();
        UInt.h(iX0);
        return (((long) (-1)) << 32) | (((long) iX0) & 4294967295L);
    }

    @qd.m
    public final Object m(int i10, int i11) {
        if (i11 >= 0) {
            int[] iArr = this.f30031c;
            Object[] objArr = this.f30032d;
            int i12 = iArr[i10 + 5];
            if (i12 != -1) {
                int i13 = iArr[i10 + 4];
                t tVar = this.f30030b;
                int iN = (i12 & 15) + 1;
                int i14 = i12 >> 4;
                if (iN > 15) {
                    iN = tVar.q().n(i14);
                }
                int i15 = f.i(i13) + i11;
                if (i15 < iN) {
                    return objArr[i14 + i15];
                }
            }
        }
        return androidx.compose.runtime.h0.f30440a.a();
    }

    public final int o() {
        return this.f30034f;
    }

    public final void o0(int i10) {
        this.f30035g = i10;
    }

    @qd.m
    public final Object p() {
        return M(this.f30034f);
    }

    public final void p0(int i10) {
        this.f30036h = i10;
    }

    public final int q() {
        int i10 = this.f30034f;
        if (i10 != -1) {
            return this.f30030b.p()[i10];
        }
        return 0;
    }

    public final int q0() {
        int i10 = this.f30034f;
        int[] iArr = this.f30031c;
        if (i10 + 6 > iArr.length) {
            return 0;
        }
        int i11 = iArr[i10 + 4];
        int i12 = (i11 & 8388608) == 8388608 ? 1 : i11 & g.f30058e;
        this.f30034f = iArr[i10 + 1];
        this.f30041m = i10;
        return i12;
    }

    @qd.m
    public final Object r() {
        return O(this.f30034f);
    }

    public final void r0() {
        this.f30034f = -1;
        this.f30041m = 0;
        this.f30035g = 0;
        this.f30036h = 0;
    }

    @qd.m
    public final Object s() {
        return P(this.f30034f);
    }

    public final void s0() {
        int iN;
        int i10 = this.f30034f;
        this.f30033e = i10;
        int[] iArr = this.f30031c;
        if (i10 + 6 > iArr.length) {
            return;
        }
        this.f30034f = iArr[i10 + 3];
        this.f30041m = -1;
        this.f30037i.l(this.f30036h - this.f30035g);
        int i11 = iArr[i10 + 5];
        if (i11 == -1) {
            this.f30035g = -1;
            this.f30036h = -1;
            return;
        }
        int i12 = iArr[i10 + 4];
        int i13 = i11 >> 4;
        this.f30035g = f.i(i12) + i13;
        t tVar = this.f30030b;
        if (i11 == -1) {
            iN = 0;
        } else {
            int i14 = (i11 & 15) + 1;
            iN = i14 > 15 ? tVar.q().n(i13) : i14;
        }
        this.f30036h = i13 + iN;
    }

    public final int t() {
        return this.f30031c[this.f30033e + 5] >> 4;
    }

    public final void t0() {
        if (!W()) {
            androidx.compose.runtime.j0.d("Expected a node group");
        }
        s0();
    }

    public final boolean u() {
        return this.f30039k;
    }

    public final void u0(int i10, @qd.l Function1<? super Long, Unit> function1) {
        int iJ = j(i10);
        long jA0 = ((long) (-1)) << 32;
        UInt.h(iJ);
        long j10 = ((long) iJ) & 4294967295L;
        while (true) {
            long j11 = jA0 | j10;
            int i11 = (int) j11;
            if (i11 == -1) {
                return;
            }
            function1.invoke(Long.valueOf(j11));
            j10 = ((long) i11) << 32;
            jA0 = ((long) a0(i11)) & 4294967295L;
        }
    }

    public final boolean v() {
        return R(this.f30034f);
    }

    public final void v0(int i10, @qd.l Function1<? super Integer, Boolean> function1, @qd.l Function1<? super Integer, Boolean> function12, @qd.l Function1<? super Integer, Unit> function13, @qd.l Function1<? super Integer, Unit> function14) {
        int iJ = j(i10);
        while (iJ != -1) {
            boolean zBooleanValue = function12.invoke(Integer.valueOf(iJ)).booleanValue();
            int iJ2 = j(iJ);
            if (zBooleanValue || iJ2 == -1 || !function1.invoke(Integer.valueOf(iJ)).booleanValue()) {
                if (iJ2 == -1 && !zBooleanValue) {
                    function14.invoke(Integer.valueOf(iJ));
                }
                int iE0 = iJ;
                iJ = a0(iJ);
                while (iJ == -1) {
                    iE0 = e0(iE0);
                    if (iE0 == -1 || iE0 == i10) {
                        return;
                    }
                    function13.invoke(Integer.valueOf(iE0));
                    iJ = a0(iE0);
                }
            } else {
                iJ = iJ2;
            }
        }
    }

    public final boolean w() {
        return this.f30038j > 0;
    }

    public final void w0(int i10, boolean z10, @qd.l Function1<? super Integer, Boolean> function1) {
        int i11;
        t tVar = this.f30030b;
        if (i10 < 0) {
            return;
        }
        a3 a3Var = new a3();
        int[] iArrP = tVar.p();
        int iJ = i10;
        while (true) {
            boolean zBooleanValue = function1.invoke(Integer.valueOf(iJ)).booleanValue();
            if ((iJ != i10 || z10) && (i11 = iArrP[iJ + 1]) >= 0) {
                a3Var.l(i11);
            }
            iJ = iArrP[iJ + 3];
            if (!zBooleanValue || iJ < 0) {
                if (a3Var.f29555b == 0) {
                    return;
                } else {
                    iJ = a3Var.j();
                }
            }
        }
    }

    public final int x() {
        return this.f30035g;
    }

    public final int y() {
        return this.f30031c[this.f30034f + 4] & g.f30058e;
    }

    @qd.m
    public final Object z(int i10, int i11) {
        Object objM = m(i10, i11);
        if (objM == null || objM.equals(androidx.compose.runtime.h0.f30440a.a())) {
            return null;
        }
        return objM;
    }
}