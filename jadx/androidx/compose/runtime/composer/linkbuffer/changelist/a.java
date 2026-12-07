package androidx.compose.runtime.composer.linkbuffer.changelist;

import androidx.compose.material3.ob;
import androidx.compose.runtime.c0;
import androidx.compose.runtime.composer.linkbuffer.changelist.f;
import androidx.compose.runtime.composer.linkbuffer.changelist.n;
import androidx.compose.runtime.composer.linkbuffer.d0;
import androidx.compose.runtime.composer.linkbuffer.r;
import androidx.compose.runtime.composer.linkbuffer.t;
import androidx.compose.runtime.composer.linkbuffer.w;
import androidx.compose.runtime.g7;
import androidx.compose.runtime.internal.m0;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.j1;
import androidx.compose.runtime.l0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.u4;
import androidx.compose.runtime.u7;
import androidx.compose.runtime.v4;
import androidx.compose.runtime.y3;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: compiled from: ChangeList.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0084\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\u0006J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\u0003J5\u0010\u0012\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u0017\u001a\u00020\b2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\f2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010!\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b!\u0010 J\u0015\u0010\"\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\"\u0010 J\u001d\u0010'\u001a\u00020\b2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u001f\u0010,\u001a\u00020\b2\u0006\u0010*\u001a\u00020)2\b\u0010\u001a\u001a\u0004\u0018\u00010+¢\u0006\u0004\b,\u0010-J#\u00100\u001a\u00020\b2\n\u0010/\u001a\u00060)j\u0002`.2\b\u0010\u001a\u001a\u0004\u0018\u00010+¢\u0006\u0004\b0\u0010-J\u0017\u00101\u001a\u00020\b2\b\u0010\u001a\u001a\u0004\u0018\u00010+¢\u0006\u0004\b1\u00102J!\u00106\u001a\u00020\b2\n\u00104\u001a\u00060)j\u0002`32\u0006\u00105\u001a\u00020)¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\b¢\u0006\u0004\b8\u0010\u0003J\r\u00109\u001a\u00020\b¢\u0006\u0004\b9\u0010\u0003J\u0017\u0010;\u001a\u00020\b2\b\u0010:\u001a\u0004\u0018\u00010+¢\u0006\u0004\b;\u00102J\r\u0010<\u001a\u00020\b¢\u0006\u0004\b<\u0010\u0003J!\u0010B\u001a\u00020\b2\u0006\u0010>\u001a\u00020=2\n\u0010A\u001a\u00060?j\u0002`@¢\u0006\u0004\bB\u0010CJ)\u0010F\u001a\u00020\b2\u0006\u0010>\u001a\u00020=2\n\u0010A\u001a\u00060?j\u0002`@2\u0006\u0010E\u001a\u00020D¢\u0006\u0004\bF\u0010GJ\u0015\u0010I\u001a\u00020\b2\u0006\u0010H\u001a\u00020)¢\u0006\u0004\bI\u0010JJ\r\u0010K\u001a\u00020\b¢\u0006\u0004\bK\u0010\u0003J)\u0010P\u001a\u00020\b2\u0012\u0010N\u001a\u000e\u0012\u0004\u0012\u00020M\u0012\u0004\u0012\u00020\b0L2\u0006\u0010O\u001a\u00020M¢\u0006\u0004\bP\u0010QJ\u0017\u0010S\u001a\u00020\b2\b\u0010R\u001a\u0004\u0018\u00010+¢\u0006\u0004\bS\u00102J@\u0010X\u001a\u00020\b\"\u0004\b\u0000\u0010S\"\u0004\b\u0001\u0010T2\u0006\u0010\u001a\u001a\u00028\u00012\u001d\u0010W\u001a\u0019\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\b0U¢\u0006\u0002\bV¢\u0006\u0004\bX\u0010YJ\u001d\u0010\\\u001a\u00020\b2\u0006\u0010Z\u001a\u00020)2\u0006\u0010[\u001a\u00020)¢\u0006\u0004\b\\\u00107J%\u0010_\u001a\u00020\b2\u0006\u0010]\u001a\u00020)2\u0006\u0010^\u001a\u00020)2\u0006\u00105\u001a\u00020)¢\u0006\u0004\b_\u0010`J\u0019\u0010b\u001a\u00020\b2\n\u0010a\u001a\u00060?j\u0002`@¢\u0006\u0004\bb\u0010cJ!\u0010f\u001a\u00020\b2\u0006\u0010e\u001a\u00020d2\n\u0010a\u001a\u00060?j\u0002`@¢\u0006\u0004\bf\u0010gJ\r\u0010h\u001a\u00020\b¢\u0006\u0004\bh\u0010\u0003J\r\u0010i\u001a\u00020\b¢\u0006\u0004\bi\u0010\u0003J\u0015\u0010j\u001a\u00020\b2\u0006\u00105\u001a\u00020)¢\u0006\u0004\bj\u0010JJ\u001d\u0010m\u001a\u00020\b2\u000e\u0010l\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0k¢\u0006\u0004\bm\u0010nJ\u001b\u0010q\u001a\u00020\b2\f\u0010p\u001a\b\u0012\u0004\u0012\u00020\b0o¢\u0006\u0004\bq\u0010rJ!\u0010v\u001a\u00020\b2\u0006\u0010t\u001a\u00020s2\n\u0010u\u001a\u00060?j\u0002`@¢\u0006\u0004\bv\u0010wJ%\u0010z\u001a\u00020\b2\u000e\u0010l\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010+0x2\u0006\u0010y\u001a\u00020s¢\u0006\u0004\bz\u0010{J4\u0010\u0081\u0001\u001a\u00020\b2\b\u0010}\u001a\u0004\u0018\u00010|2\u0006\u0010\u007f\u001a\u00020~2\u0007\u0010^\u001a\u00030\u0080\u00012\u0007\u0010]\u001a\u00030\u0080\u0001¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J+\u0010\u0085\u0001\u001a\u00020\b2\u0007\u0010O\u001a\u00030\u0083\u00012\u0006\u0010\u007f\u001a\u00020~2\b\u0010\u0084\u0001\u001a\u00030\u0080\u0001¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J\u000f\u0010\u0087\u0001\u001a\u00020\b¢\u0006\u0005\b\u0087\u0001\u0010\u0003J\u0018\u0010\u0088\u0001\u001a\u00020\b2\u0006\u0010}\u001a\u00020|¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J%\u0010\u008b\u0001\u001a\u00020\b2\u0007\u0010\u008a\u0001\u001a\u00020\u00002\n\b\u0002\u0010y\u001a\u0004\u0018\u00010s¢\u0006\u0006\b\u008b\u0001\u0010\u008c\u0001J\u001d\u0010\u008f\u0001\u001a\u00030\u008d\u00012\b\u0010\u008e\u0001\u001a\u00030\u008d\u0001H\u0016¢\u0006\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0017\u0010\u0093\u0001\u001a\u00030\u0091\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\t\u0010\u0092\u0001R\u0014\u0010\u0096\u0001\u001a\u00020)8F¢\u0006\b\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001¨\u0006\u0097\u0001"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/a;", "Landroidx/compose/runtime/o;", "<init>", "()V", "", "e", "()Z", "i", "", "c", "Landroidx/compose/runtime/u7;", "slotStorage", "Landroidx/compose/runtime/h;", "applier", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/tooling/n;", "errorContext", "d", "(Landroidx/compose/runtime/u7;Landroidx/compose/runtime/h;Le0/e;Landroidx/compose/runtime/tooling/n;)V", "Landroidx/compose/runtime/composer/linkbuffer/w;", "slots", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "g", "(Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/linkbuffer/w;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Landroidx/compose/runtime/g7;", "value", "B", "(Landroidx/compose/runtime/g7;)V", "Landroidx/compose/runtime/m6;", "scope", "C", "(Landroidx/compose/runtime/m6;)V", "M", "t", "Landroidx/compose/runtime/y3;", "holder", "Landroidx/compose/runtime/composer/linkbuffer/k;", "after", "Q", "(Landroidx/compose/runtime/y3;Landroidx/compose/runtime/composer/linkbuffer/k;)V", "", "slotIndex", "", "P", "(ILjava/lang/Object;)V", "Landroidx/compose/runtime/composer/linkbuffer/SlotAddress;", "groupSlotAddress", "R", "j", "(Ljava/lang/Object;)V", "Landroidx/compose/runtime/composer/linkbuffer/GroupAddress;", "firstTailGroupToRemove", "count", "F", "(II)V", "G", "n", "data", "N", "D", "Landroidx/compose/runtime/composer/linkbuffer/r;", "sourceTable", "", "Landroidx/compose/runtime/composer/linkbuffer/GroupHandle;", "source", "w", "(Landroidx/compose/runtime/composer/linkbuffer/r;J)V", "Landroidx/compose/runtime/composer/linkbuffer/changelist/e;", "fixups", "x", "(Landroidx/compose/runtime/composer/linkbuffer/r;JLandroidx/compose/runtime/composer/linkbuffer/changelist/e;)V", "offset", "y", "(I)V", "k", "Lkotlin/Function1;", "Landroidx/compose/runtime/l0;", "action", "composition", "r", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/l0;)V", "node", "T", "V", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "block", "O", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "nodeIndex", "removeCount", "E", "to", "from", "z", "(III)V", "handle", "I", "(J)V", "Landroidx/compose/runtime/composer/linkbuffer/t;", "addressSpace", "H", "(Landroidx/compose/runtime/composer/linkbuffer/t;J)V", "L", "K", "S", "", "nodes", "q", "([Ljava/lang/Object;)V", "Lkotlin/Function0;", "effect", "J", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/runtime/internal/m0;", "effectiveNodeIndexOut", "groupHandle", "o", "(Landroidx/compose/runtime/internal/m0;J)V", "", "effectiveNodeIndex", "l", "(Ljava/util/List;Landroidx/compose/runtime/internal/m0;)V", "Landroidx/compose/runtime/u4;", "resolvedState", "Landroidx/compose/runtime/m0;", "parentContext", "Landroidx/compose/runtime/v4;", "m", "(Landroidx/compose/runtime/u4;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/v4;Landroidx/compose/runtime/v4;)V", "Landroidx/compose/runtime/j1;", "reference", "A", "(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/v4;)V", "s", "p", "(Landroidx/compose/runtime/u4;)V", "changeList", "u", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/a;Landroidx/compose/runtime/internal/m0;)V", "", "linePrefix", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/n;", "Landroidx/compose/runtime/composer/linkbuffer/changelist/n;", "operations", "h", "()I", "size", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nChangeList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChangeList.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/ChangeList\n+ 2 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable\n+ 3 Operations.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operations\n+ 4 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$Remember\n+ 5 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$RememberPausingScope\n+ 6 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$StartResumingScope\n+ 7 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$EndResumingScope\n+ 8 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$UpdateRememberObserverHolderOrdering\n+ 9 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$UpdateValueRelative\n+ 10 Operations.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operations$WriteScope\n+ 11 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$UpdateValue\n+ 12 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$AppendValue\n+ 13 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$RemoveTailGroupsAndValues\n+ 14 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$UpdateAuxData\n+ 15 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$InsertSlots\n+ 16 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$InsertSlotsWithFixups\n+ 17 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$MoveGroup\n+ 18 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$EndCompositionScope\n+ 19 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$UpdateNode\n+ 20 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$RemoveNode\n+ 21 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$MoveNode\n+ 22 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$SeekToGroupHandle\n+ 23 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$SeekToAnchor\n+ 24 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$Ups\n+ 25 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$Downs\n+ 26 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$SideEffect\n+ 27 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$DetermineMovableContentNodeIndex\n+ 28 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$CopyNodesToNewAnchorLocation\n+ 29 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$CopySlotTableToHandleLocation\n+ 30 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$ReleaseMovableGroup\n+ 31 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$DisposeMovableContentState\n+ 32 Operation.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/Operation$ApplyChangeList\n*L\n1#1,409:1\n87#2,7:410\n227#3,2:417\n230#3,2:420\n227#3,2:422\n230#3,2:425\n227#3,2:427\n230#3,2:430\n227#3,2:432\n230#3,2:435\n227#3,2:437\n230#3,2:441\n227#3,2:443\n383#3:455\n380#3:456\n230#3,2:459\n227#3,2:461\n383#3:474\n380#3:475\n230#3,2:477\n227#3,2:479\n230#3,2:482\n227#3,2:484\n380#3:498\n230#3,2:503\n227#3,2:505\n230#3,2:508\n227#3,2:510\n230#3,2:515\n227#3,2:517\n230#3,2:523\n227#3,2:525\n383#3:537\n380#3:538\n230#3,2:540\n227#3,2:542\n230#3,2:546\n227#3,2:548\n230#3,2:554\n227#3,2:556\n380#3:572\n230#3,2:577\n227#3,2:579\n380#3:600\n230#3,2:606\n227#3,2:608\n230#3,2:612\n227#3,2:614\n230#3,2:617\n227#3,2:619\n383#3:631\n380#3:632\n230#3,2:634\n227#3,2:636\n230#3,2:639\n227#3,2:641\n230#3,2:644\n227#3,2:646\n230#3,2:651\n227#3,2:653\n230#3,2:657\n227#3,2:659\n230#3,2:665\n227#3,2:667\n230#3,2:672\n227#3,2:674\n230#3,2:677\n227#3,2:679\n230#3,2:683\n249#4:419\n269#5:424\n290#6:429\n311#7:434\n444#8:439\n441#8:440\n468#9:445\n471#9:458\n394#10,9:446\n403#10:457\n394#10,9:465\n403#10:476\n416#10,10:488\n426#10,4:499\n394#10,9:528\n403#10:539\n416#10,10:562\n426#10,4:573\n439#10,11:589\n450#10,5:601\n394#10,9:622\n403#10:633\n407#11:463\n404#11:464\n332#12:481\n356#13:486\n359#13:487\n509#14:507\n687#15:512\n690#15:513\n693#15:514\n724#16:519\n727#16:520\n730#16:521\n733#16:522\n540#17:527\n571#18:544\n574#18:545\n609#19,4:550\n635#20,4:558\n662#21:581\n659#21,7:582\n179#22:610\n182#22:611\n158#23:616\n114#24:621\n134#25:638\n229#26:643\n966#27:648\n972#27:649\n969#27:650\n1011#28:655\n1008#28:656\n1054#29:661\n1057#29:662\n1063#29:663\n1060#29:664\n1122#30:669\n1125#30:670\n1128#30:671\n1157#31:676\n1178#32:681\n1181#32:682\n*S KotlinDebug\n*F\n+ 1 ChangeList.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/ChangeList\n*L\n101#1:410,7\n120#1:417,2\n120#1:420,2\n124#1:422,2\n124#1:425,2\n128#1:427,2\n128#1:430,2\n132#1:432,2\n132#1:435,2\n139#1:437,2\n139#1:441,2\n146#1:443,2\n147#1:455\n147#1:456\n146#1:459,2\n153#1:461,2\n155#1:474\n155#1:475\n153#1:477,2\n160#1:479,2\n160#1:482,2\n164#1:484,2\n165#1:498\n164#1:503,2\n183#1:505,2\n183#1:508,2\n191#1:510,2\n191#1:515,2\n202#1:517,2\n202#1:523,2\n218#1:525,2\n218#1:537\n218#1:538\n218#1:540,2\n226#1:542,2\n226#1:546,2\n243#1:548,2\n243#1:554,2\n250#1:556,2\n251#1:572\n250#1:577,2\n256#1:579,2\n257#1:600\n256#1:606,2\n262#1:608,2\n262#1:612,2\n272#1:614,2\n272#1:617,2\n286#1:619,2\n286#1:631\n286#1:632\n286#1:634,2\n291#1:636,2\n291#1:639,2\n296#1:641,2\n296#1:644,2\n303#1:646,2\n303#1:651,2\n315#1:653,2\n315#1:657,2\n333#1:659,2\n333#1:665,2\n353#1:667,2\n353#1:672,2\n371#1:674,2\n371#1:677,2\n378#1:679,2\n378#1:683,2\n120#1:419\n124#1:424\n128#1:429\n132#1:434\n140#1:439\n141#1:440\n147#1:445\n148#1:458\n147#1:446,9\n147#1:457\n155#1:465,9\n155#1:476\n165#1:488,10\n165#1:499,4\n218#1:528,9\n218#1:539\n251#1:562,10\n251#1:573,4\n257#1:589,11\n257#1:601,5\n286#1:622,9\n286#1:633\n154#1:463\n155#1:464\n160#1:481\n166#1:486\n168#1:487\n183#1:507\n193#1:512\n194#1:513\n197#1:514\n204#1:519\n205#1:520\n209#1:521\n211#1:522\n218#1:527\n228#1:544\n230#1:545\n245#1:550,4\n251#1:558,4\n257#1:581\n257#1:582,7\n264#1:610\n265#1:611\n273#1:616\n286#1:621\n291#1:638\n296#1:643\n304#1:648\n306#1:649\n307#1:650\n317#1:655\n319#1:656\n335#1:661\n337#1:662\n339#1:663\n341#1:664\n355#1:669\n357#1:670\n359#1:671\n372#1:676\n380#1:681\n382#1:682\n*E\n"})
public final class a extends androidx.compose.runtime.o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f29885d = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final n f29886c = new n();

    public static /* synthetic */ void v(a aVar, a aVar2, m0 m0Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            m0Var = null;
        }
        aVar.u(aVar2, m0Var);
    }

    public final void A(@qd.l j1 j1Var, @qd.l androidx.compose.runtime.m0 m0Var, @qd.l v4 v4Var) {
        n nVar = this.f29886c;
        nVar.H(f.v.f29982e);
        n.b.n(nVar, 0, j1Var, 1, m0Var, 2, v4Var);
    }

    public final void B(@qd.l g7 g7Var) {
        n nVar = this.f29886c;
        nVar.H(f.w.f29984e);
        n.b.l(nVar, 0, g7Var);
    }

    public final void C(@qd.l m6 m6Var) {
        n nVar = this.f29886c;
        nVar.H(f.x.f29986e);
        n.b.l(nVar, 0, m6Var);
    }

    public final void D() {
        this.f29886c.H(f.y.f29988e);
    }

    public final void E(int i10, int i11) {
        n nVar = this.f29886c;
        nVar.H(f.z.f29990e);
        int iD = nVar.f30007f - nVar.f30004c[nVar.f30005d - 1].d();
        int[] iArr = nVar.f30006e;
        iArr[iD] = i10;
        iArr[iD + 1] = i11;
    }

    public final void F(int i10, int i11) {
        n nVar = this.f29886c;
        nVar.H(f.a0.f29909e);
        int iD = nVar.f30007f - nVar.f30004c[nVar.f30005d - 1].d();
        int[] iArr = nVar.f30006e;
        iArr[iD] = i10;
        iArr[iD + 1] = i11;
    }

    public final void G() {
        this.f29886c.H(f.b0.f29913e);
    }

    public final void H(@qd.l t tVar, long j10) {
        n nVar = this.f29886c;
        nVar.H(f.c0.f29917e);
        n.b.l(nVar, 0, androidx.compose.runtime.composer.linkbuffer.l.a(tVar, j10));
    }

    public final void I(long j10) {
        n nVar = this.f29886c;
        nVar.H(f.d0.f29921e);
        n.b.k(nVar, 0, 1, j10);
    }

    public final void J(@qd.l Function0<Unit> function0) {
        n nVar = this.f29886c;
        nVar.H(f.e0.f29925e);
        n.b.l(nVar, 0, function0);
    }

    public final void K() {
        this.f29886c.H(f.f0.f29929e);
    }

    public final void L() {
        this.f29886c.H(f.g0.f29933e);
    }

    public final void M(@qd.l m6 m6Var) {
        n nVar = this.f29886c;
        nVar.H(f.h0.f29937e);
        n.b.l(nVar, 0, m6Var);
    }

    public final void N(@qd.m Object obj) {
        n nVar = this.f29886c;
        nVar.H(f.j0.f29947e);
        n.b.l(nVar, 0, obj);
    }

    public final <T, V> void O(V v10, @qd.l Function2<? super T, ? super V, Unit> function2) {
        n nVar = this.f29886c;
        nVar.H(f.k0.f29951e);
        Intrinsics.n(function2, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        TypeIntrinsics.q(function2, 2);
        n.b.m(nVar, 0, v10, 1, function2);
    }

    public final void P(int i10, @qd.m Object obj) {
        n nVar = this.f29886c;
        nVar.H(f.n0.f29963e);
        nVar.f30006e[nVar.f30007f - nVar.f30004c[nVar.f30005d - 1].d()] = i10;
        n.b.l(nVar, 0, obj);
    }

    public final void Q(@qd.l y3 y3Var, @qd.l androidx.compose.runtime.composer.linkbuffer.k kVar) {
        n nVar = this.f29886c;
        nVar.H(f.l0.f29955e);
        n.b.l(nVar, 1, y3Var);
        n.b.l(nVar, 0, kVar);
    }

    public final void R(int i10, @qd.m Object obj) {
        n nVar = this.f29886c;
        nVar.H(f.m0.f29959e);
        n.b.l(nVar, 0, obj);
        nVar.f30006e[nVar.f30007f - nVar.f30004c[nVar.f30005d - 1].d()] = i10;
    }

    public final void S(int i10) {
        n nVar = this.f29886c;
        nVar.H(f.o0.f29967e);
        nVar.f30006e[nVar.f30007f - nVar.f30004c[nVar.f30005d - 1].d()] = i10;
    }

    public final void T(@qd.m Object obj) {
        if (obj instanceof c0) {
            this.f29886c.H(f.p0.f29971e);
        }
    }

    @Override // e0.a
    @qd.l
    public String a(@qd.l String str) {
        StringBuilder sbA = ob.a("ChangeList instance containing ");
        sbA.append(this.f29886c.f30005d);
        sbA.append(" operations");
        if (sbA.length() > 0) {
            sbA.append(":\n");
            sbA.append(this.f29886c.a(str));
        }
        return sbA.toString();
    }

    @Override // androidx.compose.runtime.o
    public void c() {
        this.f29886c.j();
    }

    @Override // androidx.compose.runtime.o
    public void d(@qd.l u7 u7Var, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.tooling.n nVar) {
        w wVarP0 = d0.h(u7Var).P0();
        try {
            g(hVar, wVarP0, eVar, nVar);
            Unit unit = Unit.f107790a;
        } finally {
            wVarP0.e();
        }
    }

    @Override // androidx.compose.runtime.o
    public boolean e() {
        return this.f29886c.A();
    }

    public final void g(@qd.l androidx.compose.runtime.h<?> hVar, @qd.l w wVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.composer.gapbuffer.changelist.h hVar2) {
        this.f29886c.t(hVar, wVar, eVar, hVar2);
    }

    public final int h() {
        return this.f29886c.f30005d;
    }

    public final boolean i() {
        return this.f29886c.x();
    }

    public final void j(@qd.m Object obj) {
        n nVar = this.f29886c;
        nVar.H(f.a.f29907e);
        n.b.l(nVar, 0, obj);
    }

    public final void k() {
        this.f29886c.H(f.c.f29915e);
    }

    public final void l(@qd.l List<? extends Object> list, @qd.l m0 m0Var) {
        if (list.isEmpty()) {
            return;
        }
        n nVar = this.f29886c;
        nVar.H(f.d.f29919e);
        n.b.m(nVar, 1, list, 0, m0Var);
    }

    public final void m(@qd.m u4 u4Var, @qd.l androidx.compose.runtime.m0 m0Var, @qd.l v4 v4Var, @qd.l v4 v4Var2) {
        n nVar = this.f29886c;
        nVar.H(f.e.f29923e);
        n.b.o(nVar, 0, u4Var, 1, m0Var, 3, v4Var2, 2, v4Var);
    }

    public final void n() {
        this.f29886c.H(f.C0214f.f29927e);
    }

    public final void o(@qd.l m0 m0Var, long j10) {
        n nVar = this.f29886c;
        nVar.H(f.g.f29931e);
        n.b.l(nVar, 0, m0Var);
        n.b.k(nVar, 1, 0, j10);
    }

    public final void p(@qd.l u4 u4Var) {
        n nVar = this.f29886c;
        nVar.H(f.h.f29935e);
        n.b.l(nVar, 0, u4Var);
    }

    public final void q(@qd.l Object[] objArr) {
        if (objArr.length == 0) {
            return;
        }
        n nVar = this.f29886c;
        nVar.H(f.i.f29939e);
        n.b.l(nVar, 0, objArr);
    }

    public final void r(@qd.l Function1<? super l0, Unit> function1, @qd.l l0 l0Var) {
        n nVar = this.f29886c;
        nVar.H(f.j.f29945e);
        n.b.m(nVar, 0, function1, 1, l0Var);
    }

    public final void s() {
        this.f29886c.H(f.k.f29949e);
    }

    public final void t(@qd.l m6 m6Var) {
        n nVar = this.f29886c;
        nVar.H(f.l.f29953e);
        n.b.l(nVar, 0, m6Var);
    }

    public final void u(@qd.l a aVar, @qd.m m0 m0Var) {
        if (aVar.f()) {
            n nVar = this.f29886c;
            nVar.H(f.b.f29911e);
            n.b.m(nVar, 0, aVar, 1, m0Var);
            if (aVar.f29886c.x()) {
                nVar.f30003b = true;
            }
        }
    }

    public final void w(@qd.l r rVar, long j10) {
        n nVar = this.f29886c;
        nVar.H(f.o.f29965e);
        n.b.k(nVar, 0, 1, j10);
        n.b.l(nVar, 0, rVar);
    }

    public final void x(@qd.l r rVar, long j10, @qd.l e eVar) {
        n nVar = this.f29886c;
        nVar.H(f.p.f29969e);
        n.b.k(nVar, 0, 1, j10);
        n.b.m(nVar, 0, rVar, 1, eVar);
    }

    public final void y(int i10) {
        n nVar = this.f29886c;
        nVar.H(f.q.f29973e);
        nVar.f30006e[nVar.f30007f - nVar.f30004c[nVar.f30005d - 1].d()] = i10;
    }

    public final void z(int i10, int i11, int i12) {
        n nVar = this.f29886c;
        nVar.H(f.r.f29975e);
        int iD = nVar.f30007f - nVar.f30004c[nVar.f30005d - 1].d();
        int[] iArr = nVar.f30006e;
        iArr[iD + 1] = i10;
        iArr[iD] = i11;
        iArr[iD + 2] = i12;
    }
}