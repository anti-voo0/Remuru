package androidx.compose.runtime.composer.gapbuffer.changelist;

import androidx.compose.material3.ob;
import androidx.compose.runtime.c0;
import androidx.compose.runtime.composer.gapbuffer.changelist.e;
import androidx.compose.runtime.composer.gapbuffer.changelist.m;
import androidx.compose.runtime.composer.gapbuffer.p;
import androidx.compose.runtime.composer.gapbuffer.q;
import androidx.compose.runtime.g7;
import androidx.compose.runtime.internal.m0;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.j1;
import androidx.compose.runtime.l0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.u4;
import androidx.compose.runtime.u7;
import androidx.compose.runtime.v4;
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
@Metadata(d1 = {"\u0000Ú\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\u0003J5\u0010\u0011\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J3\u0010\u0016\u001a\u00020\u00072\n\u0010\f\u001a\u0006\u0012\u0002\b\u00030\u000b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fJ\u0015\u0010 \u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b \u0010\u001fJ\u0015\u0010!\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b!\u0010\u001fJ\u001f\u0010%\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\"2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J'\u0010)\u001a\u00020\u00072\b\u0010\u0019\u001a\u0004\u0018\u00010\"2\u0006\u0010(\u001a\u00020'2\u0006\u0010$\u001a\u00020#¢\u0006\u0004\b)\u0010*J\u001f\u0010+\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'2\b\u0010\u0019\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b+\u0010,J\u0015\u0010.\u001a\u00020\u00072\u0006\u0010-\u001a\u00020#¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u0007¢\u0006\u0004\b0\u0010\u0003J\r\u00101\u001a\u00020\u0007¢\u0006\u0004\b1\u0010\u0003J\u0017\u00103\u001a\u00020\u00072\b\u00102\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u0007¢\u0006\u0004\b5\u0010\u0003J\u0015\u00106\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b6\u00107J\r\u00108\u001a\u00020\u0007¢\u0006\u0004\b8\u0010\u0003J\r\u00109\u001a\u00020\u0007¢\u0006\u0004\b9\u0010\u0003J\r\u0010:\u001a\u00020\u0007¢\u0006\u0004\b:\u0010\u0003J\u001d\u0010=\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'2\u0006\u0010<\u001a\u00020;¢\u0006\u0004\b=\u0010>J%\u0010A\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'2\u0006\u0010<\u001a\u00020;2\u0006\u0010@\u001a\u00020?¢\u0006\u0004\bA\u0010BJ\u0015\u0010D\u001a\u00020\u00072\u0006\u0010C\u001a\u00020#¢\u0006\u0004\bD\u0010/J)\u0010I\u001a\u00020\u00072\u0012\u0010G\u001a\u000e\u0012\u0004\u0012\u00020F\u0012\u0004\u0012\u00020\u00070E2\u0006\u0010H\u001a\u00020F¢\u0006\u0004\bI\u0010JJ\u0017\u0010L\u001a\u00020\u00072\b\u0010K\u001a\u0004\u0018\u00010\"¢\u0006\u0004\bL\u00104J@\u0010R\u001a\u00020\u0007\"\u0004\b\u0000\u0010M\"\u0004\b\u0001\u0010N2\u0006\u0010\u0019\u001a\u00028\u00012\u001d\u0010Q\u001a\u0019\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\u00070O¢\u0006\u0002\bP¢\u0006\u0004\bR\u0010SJ\u001d\u0010V\u001a\u00020\u00072\u0006\u0010T\u001a\u00020#2\u0006\u0010U\u001a\u00020#¢\u0006\u0004\bV\u0010WJ%\u0010Y\u001a\u00020\u00072\u0006\u0010X\u001a\u00020#2\u0006\u0010<\u001a\u00020#2\u0006\u0010-\u001a\u00020#¢\u0006\u0004\bY\u0010ZJ\u0015\u0010\\\u001a\u00020\u00072\u0006\u0010[\u001a\u00020#¢\u0006\u0004\b\\\u0010/J\u0015\u0010]\u001a\u00020\u00072\u0006\u0010-\u001a\u00020#¢\u0006\u0004\b]\u0010/J\u001d\u0010`\u001a\u00020\u00072\u000e\u0010_\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0^¢\u0006\u0004\b`\u0010aJ\u001b\u0010d\u001a\u00020\u00072\f\u0010c\u001a\b\u0012\u0004\u0012\u00020\u00070b¢\u0006\u0004\bd\u0010eJ\u001d\u0010h\u001a\u00020\u00072\u0006\u0010g\u001a\u00020f2\u0006\u0010(\u001a\u00020'¢\u0006\u0004\bh\u0010iJ%\u0010l\u001a\u00020\u00072\u000e\u0010_\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0j2\u0006\u0010k\u001a\u00020f¢\u0006\u0004\bl\u0010mJ/\u0010s\u001a\u00020\u00072\b\u0010o\u001a\u0004\u0018\u00010n2\u0006\u0010q\u001a\u00020p2\u0006\u0010<\u001a\u00020r2\u0006\u0010X\u001a\u00020r¢\u0006\u0004\bs\u0010tJ%\u0010w\u001a\u00020\u00072\u0006\u0010H\u001a\u00020u2\u0006\u0010q\u001a\u00020p2\u0006\u0010v\u001a\u00020r¢\u0006\u0004\bw\u0010xJ\r\u0010y\u001a\u00020\u0007¢\u0006\u0004\by\u0010\u0003J!\u0010{\u001a\u00020\u00072\u0006\u0010z\u001a\u00020\u00002\n\b\u0002\u0010k\u001a\u0004\u0018\u00010f¢\u0006\u0004\b{\u0010|J\u0018\u0010\u007f\u001a\u00020}2\u0006\u0010~\u001a\u00020}H\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001R\u0017\u0010\u0083\u0001\u001a\u00030\u0081\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\b\u0010\u0082\u0001R\u0014\u0010\u0086\u0001\u001a\u00020#8F¢\u0006\b\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001¨\u0006\u0087\u0001"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/a;", "Landroidx/compose/runtime/o;", "<init>", "()V", "", "e", "()Z", "", "c", "Landroidx/compose/runtime/u7;", "slotStorage", "Landroidx/compose/runtime/h;", "applier", "Le0/e;", "rememberManager", "Landroidx/compose/runtime/tooling/n;", "errorContext", "d", "(Landroidx/compose/runtime/u7;Landroidx/compose/runtime/h;Le0/e;Landroidx/compose/runtime/tooling/n;)V", "Landroidx/compose/runtime/composer/gapbuffer/q;", "slots", "Landroidx/compose/runtime/composer/gapbuffer/changelist/h;", "g", "(Landroidx/compose/runtime/h;Landroidx/compose/runtime/composer/gapbuffer/q;Le0/e;Landroidx/compose/runtime/composer/gapbuffer/changelist/h;)V", "Landroidx/compose/runtime/g7;", "value", "C", "(Landroidx/compose/runtime/g7;)V", "Landroidx/compose/runtime/m6;", "scope", "D", "(Landroidx/compose/runtime/m6;)V", "J", "s", "", "", "groupSlotIndex", "O", "(Ljava/lang/Object;I)V", "Landroidx/compose/runtime/composer/gapbuffer/e;", "anchor", "L", "(Ljava/lang/Object;Landroidx/compose/runtime/composer/gapbuffer/e;I)V", "j", "(Landroidx/compose/runtime/composer/gapbuffer/e;Ljava/lang/Object;)V", "count", "K", "(I)V", "G", "m", "data", "M", "(Ljava/lang/Object;)V", "u", "t", "(Landroidx/compose/runtime/composer/gapbuffer/e;)V", "q", "I", "E", "Landroidx/compose/runtime/composer/gapbuffer/n;", "from", "x", "(Landroidx/compose/runtime/composer/gapbuffer/e;Landroidx/compose/runtime/composer/gapbuffer/n;)V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/d;", "fixups", "y", "(Landroidx/compose/runtime/composer/gapbuffer/e;Landroidx/compose/runtime/composer/gapbuffer/n;Landroidx/compose/runtime/composer/gapbuffer/changelist/d;)V", "offset", "z", "Lkotlin/Function1;", "Landroidx/compose/runtime/l0;", "action", "composition", "p", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/l0;)V", "node", "Q", "T", "V", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "block", "N", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "removeFrom", "moveCount", "F", "(II)V", "to", "A", "(III)V", "distance", "i", "P", "", "nodes", "o", "([Ljava/lang/Object;)V", "Lkotlin/Function0;", "effect", "H", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/runtime/internal/m0;", "effectiveNodeIndexOut", "n", "(Landroidx/compose/runtime/internal/m0;Landroidx/compose/runtime/composer/gapbuffer/e;)V", "", "effectiveNodeIndex", "k", "(Ljava/util/List;Landroidx/compose/runtime/internal/m0;)V", "Landroidx/compose/runtime/u4;", "resolvedState", "Landroidx/compose/runtime/m0;", "parentContext", "Landroidx/compose/runtime/v4;", "l", "(Landroidx/compose/runtime/u4;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/v4;Landroidx/compose/runtime/v4;)V", "Landroidx/compose/runtime/j1;", "reference", "B", "(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/v4;)V", "r", "changeList", "v", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/a;Landroidx/compose/runtime/internal/m0;)V", "", "linePrefix", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/m;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/m;", "operations", "h", "()I", "size", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nChangeList.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChangeList.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/ChangeList\n+ 2 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTable\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Operations.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operations\n+ 5 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$Remember\n+ 6 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$RememberPausingScope\n+ 7 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$StartResumingScope\n+ 8 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$EndResumingScope\n+ 9 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$UpdateValue\n+ 10 Operations.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operations$WriteScope\n+ 11 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$UpdateAnchoredValue\n+ 12 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$AppendValue\n+ 13 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$TrimParentValues\n+ 14 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$UpdateAuxData\n+ 15 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$EnsureGroupStarted\n+ 16 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$InsertSlots\n+ 17 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$InsertSlotsWithFixups\n+ 18 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$MoveCurrentGroup\n+ 19 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$EndCompositionScope\n+ 20 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$UpdateNode\n+ 21 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$RemoveNode\n+ 22 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$MoveNode\n+ 23 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$AdvanceSlotsBy\n+ 24 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$Ups\n+ 25 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$Downs\n+ 26 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$SideEffect\n+ 27 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$DetermineMovableContentNodeIndex\n+ 28 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$CopyNodesToNewAnchorLocation\n+ 29 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$CopySlotTableToAnchorLocation\n+ 30 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$ReleaseMovableGroupAtCurrent\n+ 31 Operation.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/Operation$ApplyChangeList\n*L\n1#1,360:1\n207#2,4:361\n212#2,3:366\n1#3:365\n204#4,2:369\n207#4,2:372\n204#4,2:374\n207#4,2:377\n204#4,2:379\n207#4,2:382\n204#4,2:384\n207#4,2:387\n204#4,2:389\n360#4:402\n357#4:403\n207#4,2:405\n204#4,2:407\n360#4:423\n357#4:424\n207#4,2:426\n204#4,2:428\n207#4,2:434\n204#4,2:436\n360#4:448\n357#4:449\n207#4,2:451\n204#4,2:453\n207#4,2:456\n204#4,2:458\n207#4,2:461\n204#4,2:463\n207#4,2:469\n204#4,2:471\n207#4,2:476\n204#4,2:478\n360#4:490\n357#4:491\n207#4,2:493\n204#4,2:495\n207#4,2:499\n204#4,2:501\n207#4,2:507\n204#4,2:509\n357#4:525\n207#4,2:530\n204#4,2:532\n357#4:553\n207#4,2:559\n204#4,2:561\n360#4:573\n357#4:574\n207#4,2:576\n204#4,2:578\n360#4:590\n357#4:591\n207#4,2:593\n204#4,2:595\n207#4,2:598\n204#4,2:600\n207#4,2:603\n204#4,2:605\n207#4,2:609\n204#4,2:611\n207#4,2:615\n204#4,2:617\n207#4,2:623\n204#4,2:625\n207#4,2:630\n204#4,2:632\n207#4,2:636\n176#5:371\n196#6:376\n217#7:381\n238#8:386\n317#9:391\n320#9:392\n371#10,9:393\n380#10:404\n371#10,9:414\n380#10:425\n371#10,9:439\n380#10:450\n371#10,9:481\n380#10:492\n388#10,10:515\n398#10,4:526\n411#10,11:542\n422#10,5:554\n371#10,9:564\n380#10:575\n371#10,9:581\n380#10:592\n356#11,4:409\n362#11:413\n259#12,4:430\n288#13:438\n404#14:455\n435#15:460\n624#16,4:465\n657#17:473\n660#17:474\n663#17:475\n466#18:480\n508#19:497\n511#19:498\n546#20,4:503\n572#21,4:511\n599#22:534\n596#22,7:535\n133#23:563\n89#24:580\n109#25:597\n156#26:602\n809#27:607\n812#27:608\n845#28:613\n842#28:614\n874#29:619\n877#29:620\n883#29:621\n880#29:622\n946#30:627\n949#30:628\n952#30:629\n984#31:634\n987#31:635\n*S KotlinDebug\n*F\n+ 1 ChangeList.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/ChangeList\n*L\n93#1:361,4\n93#1:366,3\n93#1:365\n117#1:369,2\n117#1:372,2\n121#1:374,2\n121#1:377,2\n125#1:379,2\n125#1:382,2\n129#1:384,2\n129#1:387,2\n133#1:389,2\n135#1:402\n135#1:403\n133#1:405,2\n140#1:407,2\n142#1:423\n142#1:424\n140#1:426,2\n147#1:428,2\n147#1:434,2\n153#1:436,2\n153#1:448\n153#1:449\n153#1:451,2\n165#1:453,2\n165#1:456,2\n173#1:458,2\n173#1:461,2\n189#1:463,2\n189#1:469,2\n195#1:471,2\n195#1:476,2\n208#1:478,2\n208#1:490\n208#1:491\n208#1:493,2\n212#1:495,2\n212#1:499,2\n229#1:501,2\n229#1:507,2\n236#1:509,2\n237#1:525\n236#1:530,2\n242#1:532,2\n243#1:553\n242#1:559,2\n248#1:561,2\n248#1:573\n248#1:574\n248#1:576,2\n252#1:578,2\n252#1:590\n252#1:591\n252#1:593,2\n257#1:595,2\n257#1:598,2\n262#1:600,2\n262#1:603,2\n266#1:605,2\n266#1:609,2\n278#1:611,2\n278#1:615,2\n296#1:617,2\n296#1:623,2\n316#1:625,2\n316#1:630,2\n334#1:632,2\n334#1:636,2\n117#1:371\n121#1:376\n125#1:381\n129#1:386\n134#1:391\n135#1:392\n135#1:393,9\n135#1:404\n142#1:414,9\n142#1:425\n153#1:439,9\n153#1:450\n208#1:481,9\n208#1:492\n237#1:515,10\n237#1:526,4\n243#1:542,11\n243#1:554,5\n248#1:564,9\n248#1:575\n252#1:581,9\n252#1:592\n141#1:409,4\n142#1:413\n148#1:430,4\n153#1:438\n165#1:455\n173#1:460\n190#1:465,4\n197#1:473\n199#1:474\n201#1:475\n208#1:480\n214#1:497\n216#1:498\n231#1:503,4\n237#1:511,4\n243#1:534\n243#1:535,7\n248#1:563\n252#1:580\n257#1:597\n262#1:602\n268#1:607\n270#1:608\n280#1:613\n282#1:614\n298#1:619\n300#1:620\n302#1:621\n304#1:622\n318#1:627\n320#1:628\n322#1:629\n336#1:634\n338#1:635\n*E\n"})
public final class a extends androidx.compose.runtime.o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f29614d = 8;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final m f29615c = new m();

    public static /* synthetic */ void w(a aVar, a aVar2, m0 m0Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            m0Var = null;
        }
        aVar.v(aVar2, m0Var);
    }

    public final void A(int i10, int i11, int i12) {
        m mVar = this.f29615c;
        mVar.F(e.s.f29699d);
        int iD = mVar.f29725e - mVar.f29722b[mVar.f29723c - 1].d();
        int[] iArr = mVar.f29724d;
        iArr[iD + 1] = i10;
        iArr[iD] = i11;
        iArr[iD + 2] = i12;
    }

    public final void B(@qd.l j1 j1Var, @qd.l androidx.compose.runtime.m0 m0Var, @qd.l v4 v4Var) {
        m mVar = this.f29615c;
        mVar.F(e.v.f29704d);
        m.b.l(mVar, 0, j1Var, 1, m0Var, 2, v4Var);
    }

    public final void C(@qd.l g7 g7Var) {
        m mVar = this.f29615c;
        mVar.F(e.w.f29706d);
        m.b.j(mVar, 0, g7Var);
    }

    public final void D(@qd.l m6 m6Var) {
        m mVar = this.f29615c;
        mVar.F(e.x.f29708d);
        m.b.j(mVar, 0, m6Var);
    }

    public final void E() {
        this.f29615c.F(e.y.f29710d);
    }

    public final void F(int i10, int i11) {
        m mVar = this.f29615c;
        mVar.F(e.z.f29712d);
        int iD = mVar.f29725e - mVar.f29722b[mVar.f29723c - 1].d();
        int[] iArr = mVar.f29724d;
        iArr[iD] = i10;
        iArr[iD + 1] = i11;
    }

    public final void G() {
        this.f29615c.F(e.a0.f29639d);
    }

    public final void H(@qd.l Function0<Unit> function0) {
        m mVar = this.f29615c;
        mVar.F(e.b0.f29643d);
        m.b.j(mVar, 0, function0);
    }

    public final void I() {
        this.f29615c.F(e.c0.f29647d);
    }

    public final void J(@qd.l m6 m6Var) {
        m mVar = this.f29615c;
        mVar.F(e.d0.f29651d);
        m.b.j(mVar, 0, m6Var);
    }

    public final void K(int i10) {
        m mVar = this.f29615c;
        mVar.F(e.f0.f29661d);
        mVar.f29724d[mVar.f29725e - mVar.f29722b[mVar.f29723c - 1].d()] = i10;
    }

    public final void L(@qd.m Object obj, @qd.l androidx.compose.runtime.composer.gapbuffer.e eVar, int i10) {
        m mVar = this.f29615c;
        mVar.F(e.g0.f29665d);
        m.b.k(mVar, 0, obj, 1, eVar);
        mVar.f29724d[mVar.f29725e - mVar.f29722b[mVar.f29723c - 1].d()] = i10;
    }

    public final void M(@qd.m Object obj) {
        m mVar = this.f29615c;
        mVar.F(e.h0.f29669d);
        m.b.j(mVar, 0, obj);
    }

    public final <T, V> void N(V v10, @qd.l Function2<? super T, ? super V, Unit> function2) {
        m mVar = this.f29615c;
        mVar.F(e.i0.f29673d);
        Intrinsics.n(function2, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
        TypeIntrinsics.q(function2, 2);
        m.b.k(mVar, 0, v10, 1, function2);
    }

    public final void O(@qd.m Object obj, int i10) {
        m mVar = this.f29615c;
        mVar.F(e.j0.f29677d);
        m.b.j(mVar, 0, obj);
        mVar.f29724d[mVar.f29725e - mVar.f29722b[mVar.f29723c - 1].d()] = i10;
    }

    public final void P(int i10) {
        m mVar = this.f29615c;
        mVar.F(e.k0.f29681d);
        mVar.f29724d[mVar.f29725e - mVar.f29722b[mVar.f29723c - 1].d()] = i10;
    }

    public final void Q(@qd.m Object obj) {
        if (obj instanceof c0) {
            this.f29615c.F(e.l0.f29685d);
        }
    }

    @Override // e0.a
    @qd.l
    public String a(@qd.l String str) {
        StringBuilder sbA = ob.a("ChangeList instance containing ");
        sbA.append(this.f29615c.f29723c);
        sbA.append(" operations");
        if (sbA.length() > 0) {
            sbA.append(":\n");
            sbA.append(this.f29615c.a(str));
        }
        return sbA.toString();
    }

    @Override // androidx.compose.runtime.o
    public void c() {
        this.f29615c.i();
    }

    @Override // androidx.compose.runtime.o
    public void d(@qd.l u7 u7Var, @qd.l androidx.compose.runtime.h<?> hVar, @qd.l e0.e eVar, @qd.m androidx.compose.runtime.tooling.n nVar) {
        q qVarE0 = p.z(u7Var).E0();
        try {
            g(hVar, qVarE0, eVar, nVar);
            Unit unit = Unit.f107790a;
            qVarE0.N(true);
        } catch (Throwable th) {
            qVarE0.N(false);
            throw th;
        }
    }

    @Override // androidx.compose.runtime.o
    public boolean e() {
        return this.f29615c.y();
    }

    public final void g(@qd.l androidx.compose.runtime.h<?> hVar, @qd.l q qVar, @qd.l e0.e eVar, @qd.m h hVar2) {
        this.f29615c.s(hVar, qVar, eVar, hVar2);
    }

    public final int h() {
        return this.f29615c.f29723c;
    }

    public final void i(int i10) {
        m mVar = this.f29615c;
        mVar.F(e.a.f29637d);
        mVar.f29724d[mVar.f29725e - mVar.f29722b[mVar.f29723c - 1].d()] = i10;
    }

    public final void j(@qd.l androidx.compose.runtime.composer.gapbuffer.e eVar, @qd.m Object obj) {
        m mVar = this.f29615c;
        mVar.F(e.b.f29641d);
        m.b.k(mVar, 0, eVar, 1, obj);
    }

    public final void k(@qd.l List<? extends Object> list, @qd.l m0 m0Var) {
        if (list.isEmpty()) {
            return;
        }
        m mVar = this.f29615c;
        mVar.F(e.d.f29649d);
        m.b.k(mVar, 1, list, 0, m0Var);
    }

    public final void l(@qd.m u4 u4Var, @qd.l androidx.compose.runtime.m0 m0Var, @qd.l v4 v4Var, @qd.l v4 v4Var2) {
        m mVar = this.f29615c;
        mVar.F(e.C0212e.f29653d);
        m.b.m(mVar, 0, u4Var, 1, m0Var, 3, v4Var2, 2, v4Var);
    }

    public final void m() {
        this.f29615c.F(e.f.f29659d);
    }

    public final void n(@qd.l m0 m0Var, @qd.l androidx.compose.runtime.composer.gapbuffer.e eVar) {
        m mVar = this.f29615c;
        mVar.F(e.g.f29663d);
        m.b.k(mVar, 0, m0Var, 1, eVar);
    }

    public final void o(@qd.l Object[] objArr) {
        if (objArr.length == 0) {
            return;
        }
        m mVar = this.f29615c;
        mVar.F(e.h.f29667d);
        m.b.j(mVar, 0, objArr);
    }

    public final void p(@qd.l Function1<? super l0, Unit> function1, @qd.l l0 l0Var) {
        m mVar = this.f29615c;
        mVar.F(e.i.f29671d);
        m.b.k(mVar, 0, function1, 1, l0Var);
    }

    public final void q() {
        this.f29615c.F(e.j.f29675d);
    }

    public final void r() {
        this.f29615c.F(e.k.f29679d);
    }

    public final void s(@qd.l m6 m6Var) {
        m mVar = this.f29615c;
        mVar.F(e.l.f29683d);
        m.b.j(mVar, 0, m6Var);
    }

    public final void t(@qd.l androidx.compose.runtime.composer.gapbuffer.e eVar) {
        m mVar = this.f29615c;
        mVar.F(e.m.f29687d);
        m.b.j(mVar, 0, eVar);
    }

    public final void u() {
        this.f29615c.F(e.n.f29689d);
    }

    public final void v(@qd.l a aVar, @qd.m m0 m0Var) {
        if (aVar.f()) {
            m mVar = this.f29615c;
            mVar.F(e.c.f29645d);
            m.b.k(mVar, 0, aVar, 1, m0Var);
        }
    }

    public final void x(@qd.l androidx.compose.runtime.composer.gapbuffer.e eVar, @qd.l androidx.compose.runtime.composer.gapbuffer.n nVar) {
        m mVar = this.f29615c;
        mVar.F(e.p.f29693d);
        m.b.k(mVar, 0, eVar, 1, nVar);
    }

    public final void y(@qd.l androidx.compose.runtime.composer.gapbuffer.e eVar, @qd.l androidx.compose.runtime.composer.gapbuffer.n nVar, @qd.l d dVar) {
        m mVar = this.f29615c;
        mVar.F(e.q.f29695d);
        m.b.l(mVar, 0, eVar, 1, nVar, 2, dVar);
    }

    public final void z(int i10) {
        m mVar = this.f29615c;
        mVar.F(e.r.f29697d);
        mVar.f29724d[mVar.f29725e - mVar.f29722b[mVar.f29723c - 1].d()] = i10;
    }
}