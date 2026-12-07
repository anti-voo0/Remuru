package androidx.compose.runtime.composer.linkbuffer;

import androidx.camera.camera2.internal.y4;
import androidx.collection.s0;
import androidx.compose.runtime.a3;
import androidx.compose.runtime.g7;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.t3;
import androidx.compose.runtime.v3;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SlotTableEditor.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u001c\b\u0001\u0018\u00002\u00020\u0001:\u0001zB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\n\u001a\u00020\t2\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ;\u0010\u0011\u001a\u00020\t2\n\u0010\b\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012Jf\u0010\u001c\u001a\u00020\t*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u000628\u0010\u001b\u001a4\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\t0\u0016H\u0082\b¢\u0006\u0004\b\u001c\u0010\u001dJb\u0010 \u001a\u00020\t*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00132\n\u0010\u001f\u001a\u00060\u0006j\u0002`\u001e28\u0010\u001b\u001a4\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\t0\u0016H\u0082\b¢\u0006\u0004\b \u0010!J\u0019\u0010\"\u001a\u00020\u00062\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b\"\u0010#J\u001b\u0010$\u001a\u0004\u0018\u00010\u00012\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b$\u0010%J\u001b\u0010&\u001a\u0004\u0018\u00010\u00012\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b&\u0010%J%\u0010(\u001a\u00020\t2\f\b\u0002\u0010\b\u001a\u00060\u0006j\u0002`\u00072\b\u0010'\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b(\u0010)J\u0019\u0010*\u001a\u00020\u00062\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b*\u0010#J\u0019\u0010+\u001a\u00020\u000f2\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b+\u0010,J\u0019\u0010.\u001a\u00020\u00062\n\u0010-\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b.\u0010#J\u0019\u0010/\u001a\u00020\u00062\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b/\u0010#J\u0019\u00100\u001a\u00020\u00062\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b0\u0010#J\u0011\u00103\u001a\u000601j\u0002`2¢\u0006\u0004\b3\u00104J\u001d\u00106\u001a\u00060\u0006j\u0002`\u00072\n\u00105\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b6\u0010#J\r\u00107\u001a\u00020\t¢\u0006\u0004\b7\u00108J\r\u00109\u001a\u00020\t¢\u0006\u0004\b9\u00108J\r\u0010:\u001a\u00020\t¢\u0006\u0004\b:\u00108J\u0017\u0010<\u001a\u00020\t2\b\b\u0002\u0010;\u001a\u00020\u000f¢\u0006\u0004\b<\u0010=J!\u0010@\u001a\u00020\t2\u0006\u0010>\u001a\u00020\u00022\n\u0010?\u001a\u000601j\u0002`2¢\u0006\u0004\b@\u0010AJ\u0015\u0010C\u001a\u00020\t2\u0006\u0010B\u001a\u00020\u0006¢\u0006\u0004\bC\u0010\u000bJ\u0019\u0010D\u001a\u00020\t2\n\u0010?\u001a\u000601j\u0002`2¢\u0006\u0004\bD\u0010EJ/\u0010I\u001a\u00020\t2\u0006\u0010F\u001a\u00020\u00022\n\u0010G\u001a\u000601j\u0002`22\f\b\u0002\u0010H\u001a\u000601j\u0002`2¢\u0006\u0004\bI\u0010JJ3\u0010L\u001a\u000601j\u0002`22\u0006\u0010K\u001a\u00020\u00002\n\u0010G\u001a\u000601j\u0002`22\f\b\u0002\u0010H\u001a\u000601j\u0002`2¢\u0006\u0004\bL\u0010MJ\r\u0010N\u001a\u00020\u0006¢\u0006\u0004\bN\u0010OJ\r\u0010P\u001a\u00020\t¢\u0006\u0004\bP\u00108J\u0015\u0010S\u001a\u00020\t2\u0006\u0010R\u001a\u00020Q¢\u0006\u0004\bS\u0010TJ\u0019\u0010U\u001a\u00020\t2\n\u0010?\u001a\u000601j\u0002`2¢\u0006\u0004\bU\u0010EJ\u0017\u0010W\u001a\u00020\t2\b\u0010V\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bW\u0010XJ\u0017\u0010Y\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bY\u0010XJ%\u0010\\\u001a\u0004\u0018\u00010\u00012\n\u0010[\u001a\u00060\u0006j\u0002`Z2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\\\u0010]J!\u0010^\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0019\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b^\u0010]J\u0017\u0010_\u001a\u00020\t2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b_\u0010XJ\u0015\u0010a\u001a\u00020\t2\u0006\u0010`\u001a\u00020\u0006¢\u0006\u0004\ba\u0010\u000bJ\u0019\u0010c\u001a\u00020\u000f2\n\u0010b\u001a\u000601j\u0002`2¢\u0006\u0004\bc\u0010dJ)\u0010h\u001a\u00020\u00022\u0017\u0010\u001b\u001a\u0013\u0012\u0004\u0012\u00020f\u0012\u0004\u0012\u00020\t0e¢\u0006\u0002\bgH\u0086\b¢\u0006\u0004\bh\u0010iJ\u0017\u0010k\u001a\u00020\t2\u0006\u0010j\u001a\u00020\u0006H\u0000¢\u0006\u0004\bk\u0010\u000bJ!\u0010o\u001a\u00020\t2\n\u0010l\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010n\u001a\u00020m¢\u0006\u0004\bo\u0010pJ7\u0010s\u001a\u00020\t2\n\u0010l\u001a\u00060\u0006j\u0002`\u00072\n\u0010q\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010r\u001a\u00020\u00062\u0006\u0010n\u001a\u00020mH\u0000¢\u0006\u0004\bs\u0010tJ\u0019\u0010w\u001a\u00020\t2\n\u0010v\u001a\u00060\u0006j\u0002`u¢\u0006\u0004\bw\u0010\u000bJ!\u0010z\u001a\u00020\t2\u0006\u0010y\u001a\u00020x2\n\u0010v\u001a\u00060\u0006j\u0002`u¢\u0006\u0004\bz\u0010{J\r\u0010|\u001a\u00020\t¢\u0006\u0004\b|\u00108R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\bz\u0010}\u001a\u0004\b~\u0010\u007fR\u0017\u0010\u0080\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010DR\u0017\u0010\u0081\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010DR\u001f\u0010\u0086\u0001\u001a\u00030\u0082\u00018\u0000X\u0080\u0004¢\u0006\u000f\n\u0005\bh\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R'\u0010\u0089\u0001\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000f8\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0004\b7\u00109\u001a\u0006\b\u0087\u0001\u0010\u0088\u0001R&\u0010\u008b\u0001\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00068\u0006@BX\u0086\u000e¢\u0006\r\n\u0004\bc\u0010D\u001a\u0005\b\u008a\u0001\u0010OR\u0013\u0010\u008d\u0001\u001a\u00020\u00068F¢\u0006\u0007\u001a\u0005\b\u008c\u0001\u0010OR\u0013\u0010\u008f\u0001\u001a\u00020\u00068F¢\u0006\u0007\u001a\u0005\b\u008e\u0001\u0010OR\u0014\u0010\u0091\u0001\u001a\u00020\u000f8F¢\u0006\b\u001a\u0006\b\u0090\u0001\u0010\u0088\u0001R\u0014\u0010\u0093\u0001\u001a\u00020\u000f8F¢\u0006\b\u001a\u0006\b\u0092\u0001\u0010\u0088\u0001R\u0014\u0010\u0095\u0001\u001a\u00020\u000f8F¢\u0006\b\u001a\u0006\b\u0094\u0001\u0010\u0088\u0001R\u0013\u0010\u0097\u0001\u001a\u00020\u00068F¢\u0006\u0007\u001a\u0005\b\u0096\u0001\u0010OR\u0016\u0010\u009a\u0001\u001a\u0004\u0018\u00010\u00018F¢\u0006\b\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R\u0015\u0010V\u001a\u0004\u0018\u00010\u00018F¢\u0006\b\u001a\u0006\b\u009b\u0001\u0010\u0099\u0001R\u0014\u0010\u009d\u0001\u001a\u00020\u000f8F¢\u0006\b\u001a\u0006\b\u009c\u0001\u0010\u0088\u0001¨\u0006\u009e\u0001"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/w;", "", "Landroidx/compose/runtime/composer/linkbuffer/r;", "table", "<init>", "(Landroidx/compose/runtime/composer/linkbuffer/r;)V", "", "Landroidx/compose/runtime/composer/linkbuffer/GroupAddress;", "group", "", "v", "(I)V", "nodeCountDelta", "flagsToRemove", "flagsToAdd", "", "removingGroup", "O", "(IIIIZ)V", "", "start", "end", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "index", "value", "block", "j", "([Ljava/lang/Object;IILkotlin/jvm/functions/Function2;)V", "Landroidx/compose/runtime/composer/linkbuffer/SlotRange;", "slotRange", "k", "([Ljava/lang/Object;ILkotlin/jvm/functions/Function2;)V", "t", "(I)I", "L", "(I)Ljava/lang/Object;", "J", "newValue", "c0", "(ILjava/lang/Object;)V", "i", "B", "(I)Z", "groups", "K", "N", "h", "", "Landroidx/compose/runtime/composer/linkbuffer/GroupHandle;", "u", "()J", "groupAddress", "M", "e", "()V", "Z", "g", "freeGroup", "Q", "(Z)V", "insertTable", "handle", "w", "(Landroidx/compose/runtime/composer/linkbuffer/r;J)V", "offset", "H", "I", "(J)V", "sourceTable", "sourceHandle", "destination", "E", "(Landroidx/compose/runtime/composer/linkbuffer/r;JJ)V", "sourceEditor", "D", "(Landroidx/compose/runtime/composer/linkbuffer/w;JJ)J", "X", "()I", "Y", "Landroidx/compose/runtime/composer/linkbuffer/k;", "anchor", "U", "(Landroidx/compose/runtime/composer/linkbuffer/k;)V", "T", "node", "e0", "(Ljava/lang/Object;)V", "b0", "Landroidx/compose/runtime/composer/linkbuffer/SlotAddress;", "slotAddress", "V", "(ILjava/lang/Object;)Ljava/lang/Object;", "W", "b", "slots", "a0", "groupHandle", "f", "(J)Z", "Lkotlin/Function1;", "Landroidx/compose/runtime/composer/linkbuffer/u;", "Lkotlin/ExtensionFunctionType;", "d", "(Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/composer/linkbuffer/r;", "newKey", "c", "inGroup", "Landroidx/compose/runtime/composer/linkbuffer/w$a;", "callback", "f0", "(ILandroidx/compose/runtime/composer/linkbuffer/w$a;)V", "firstTailGroupToVisit", "tailSlots", "g0", "(IIILandroidx/compose/runtime/composer/linkbuffer/w$a;)V", "Landroidx/compose/runtime/composer/linkbuffer/GroupFlags;", "flags", "P", "Landroidx/collection/s0;", "groupSet", "a", "(Landroidx/collection/s0;I)V", "S", "Landroidx/compose/runtime/composer/linkbuffer/r;", "s", "()Landroidx/compose/runtime/composer/linkbuffer/r;", "parent", "current", "Landroidx/compose/runtime/composer/linkbuffer/t;", "Landroidx/compose/runtime/composer/linkbuffer/t;", "l", "()Landroidx/compose/runtime/composer/linkbuffer/t;", "addressSpace", "x", "()Z", "isClosed", "r", "previousSibling", "m", "currentGroup", "q", "parentGroup", "A", "isNode", "z", "isGroupEnd", "y", "isEmpty", "n", "groupKey", "p", "()Ljava/lang/Object;", "objectKey", "o", "C", "isParentGroupANode", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSlotTableEditor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTableEditor.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableEditor\n+ 2 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n+ 3 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilderKt\n+ 4 GroupFlags.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupFlagsKt\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 6 GroupHandle.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupHandleKt\n+ 7 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable\n+ 8 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 9 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 10 SlotTable.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTable$Companion\n+ 11 Stack.kt\nandroidx/compose/runtime/IntStack\n+ 12 IntSet.kt\nandroidx/collection/IntSet\n+ 13 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n*L\n1#1,825:1\n745#1,2:1053\n747#1:1062\n736#1,2:1063\n739#1,12:1072\n736#1,2:1096\n739#1:1105\n736#1,4:1212\n958#2:826\n946#2:828\n958#2:829\n946#2:831\n958#2:832\n961#2:834\n1077#2:835\n958#2:837\n961#2:839\n1077#2:840\n958#2:842\n961#2:848\n1077#2:849\n958#2:851\n984#2:853\n958#2:854\n952#2:858\n955#2:859\n952#2:861\n955#2:866\n949#2:871\n952#2:872\n958#2:873\n949#2:877\n976#2,2:878\n968#2,2:880\n976#2,2:889\n968#2,2:891\n972#2,2:893\n968#2,2:895\n958#2:897\n949#2:901\n949#2:903\n968#2,2:904\n968#2,2:906\n976#2,2:908\n968#2,2:910\n955#2:912\n949#2:913\n949#2:914\n949#2:915\n949#2:916\n968#2,2:917\n968#2,2:919\n976#2,2:921\n968#2,2:923\n949#2:937\n984#2:938\n958#2:939\n949#2:943\n952#2:949\n955#2:950\n949#2:951\n955#2:952\n949#2:958\n955#2:960\n949#2:961\n958#2:966\n961#2:972\n1077#2:973\n958#2:975\n961#2:981\n1077#2:982\n961#2:988\n1077#2:989\n961#2:990\n1080#2:992\n1077#2:994\n1082#2:996\n961#2:998\n1080#2:1001\n1082#2:1003\n1077#2:1004\n958#2:1006\n952#2:1018\n952#2:1021\n949#2:1027\n964#2,2:1050\n961#2:1052\n1080#2:1056\n1077#2:1058\n1082#2:1060\n955#2:1065\n949#2:1066\n1077#2:1071\n955#2:1084\n949#2:1085\n949#2:1086\n961#2:1087\n1077#2:1088\n1080#2:1091\n1082#2:1093\n1077#2:1094\n955#2:1098\n949#2:1099\n1077#2:1104\n955#2:1106\n949#2:1107\n949#2:1108\n958#2:1115\n980#2,2:1116\n949#2:1120\n955#2:1124\n952#2:1170\n958#2:1173\n987#2:1174\n958#2:1175\n990#2:1177\n958#2:1178\n991#2:1180\n980#2,2:1181\n992#2:1183\n955#2:1187\n958#2:1190\n949#2:1192\n980#2,2:1194\n1080#2:1206\n1077#2:1208\n1082#2:1210\n529#3:827\n529#3:830\n529#3:833\n529#3:838\n529#3:843\n529#3:852\n529#3:856\n529#3:875\n529#3:899\n529#3:941\n529#3:967\n529#3:976\n529#3:1184\n169#4:836\n178#4:841\n178#4:850\n114#4:855\n124#4:857\n114#4:874\n124#4:876\n114#4:898\n124#4:900\n114#4:940\n124#4:942\n178#4:974\n162#4:983\n124#4:1176\n133#4:1179\n1409#5,4:844\n1395#5,4:862\n1409#5,4:867\n1409#5,4:932\n1409#5,4:945\n1409#5,4:962\n1409#5,4:968\n1409#5,4:977\n1409#5,4:984\n1395#5,4:1007\n1395#5,4:1032\n1395#5,4:1067\n1395#5,4:1100\n1395#5,4:1199\n70#6:860\n70#6:936\n70#6:944\n87#7,7:882\n87#7,7:925\n1#8:902\n494#9,5:953\n500#9:959\n709#9:991\n710#9:993\n711#9:995\n712#9:997\n702#9,2:999\n704#9:1002\n705#9:1005\n530#9,7:1011\n537#9,2:1019\n494#9,5:1022\n500#9:1028\n539#9,3:1029\n542#9:1036\n709#9:1055\n710#9:1057\n711#9:1059\n712#9:1061\n702#9,2:1089\n704#9:1092\n705#9:1095\n574#9,6:1109\n580#9,2:1118\n582#9,3:1121\n585#9,4:1125\n589#9,4:1130\n527#9,10:1160\n537#9,2:1171\n518#9,2:1185\n520#9,2:1188\n522#9:1191\n524#9:1193\n539#9,3:1196\n542#9:1203\n528#9:1204\n709#9:1205\n710#9:1207\n711#9:1209\n712#9:1211\n702#10,4:1037\n701#10,9:1041\n84#11:1129\n255#12,4:1134\n225#12,7:1138\n236#12,3:1146\n239#12,9:1150\n259#12:1159\n1399#13:1145\n1270#13:1149\n*S KotlinDebug\n*F\n+ 1 SlotTableEditor.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableEditor\n*L\n533#1:1053,2\n533#1:1062\n533#1:1063,2\n533#1:1072,12\n585#1:1096,2\n585#1:1105\n747#1:1212,4\n46#1:826\n58#1:828\n67#1:829\n72#1:831\n76#1:832\n79#1:834\n79#1:835\n85#1:837\n88#1:839\n88#1:840\n97#1:842\n102#1:848\n103#1:849\n107#1:851\n111#1:853\n111#1:854\n113#1:858\n115#1:859\n120#1:861\n140#1:866\n156#1:871\n157#1:872\n166#1:873\n176#1:877\n184#1:878,2\n187#1:880,2\n211#1:889,2\n213#1:891,2\n215#1:893,2\n216#1:895,2\n217#1:897\n239#1:901\n242#1:903\n243#1:904,2\n244#1:906,2\n247#1:908,2\n249#1:910,2\n262#1:912\n263#1:913\n269#1:914\n270#1:915\n276#1:916\n277#1:917,2\n278#1:919,2\n280#1:921,2\n282#1:923,2\n341#1:937\n342#1:938\n342#1:939\n354#1:943\n375#1:949\n393#1:950\n394#1:951\n400#1:952\n403#1:958\n415#1:960\n416#1:961\n426#1:966\n430#1:972\n430#1:973\n437#1:975\n441#1:981\n441#1:982\n456#1:988\n456#1:989\n461#1:990\n465#1:992\n465#1:994\n465#1:996\n475#1:998\n476#1:1001\n476#1:1003\n476#1:1004\n478#1:1006\n494#1:1018\n499#1:1021\n501#1:1027\n520#1:1050,2\n531#1:1052\n533#1:1056\n533#1:1058\n533#1:1060\n539#1:1065\n540#1:1066\n552#1:1071\n559#1:1084\n560#1:1085\n564#1:1086\n580#1:1087\n581#1:1088\n582#1:1091\n582#1:1093\n582#1:1094\n591#1:1098\n592#1:1099\n607#1:1104\n614#1:1106\n615#1:1107\n622#1:1108\n641#1:1115\n646#1:1116,2\n637#1:1120\n637#1:1124\n686#1:1170\n687#1:1173\n689#1:1174\n689#1:1175\n690#1:1177\n690#1:1178\n690#1:1180\n690#1:1181,2\n690#1:1183\n697#1:1187\n700#1:1190\n697#1:1192\n712#1:1194,2\n746#1:1206\n746#1:1208\n746#1:1210\n46#1:827\n67#1:830\n77#1:833\n86#1:838\n98#1:843\n109#1:852\n111#1:856\n167#1:875\n218#1:899\n342#1:941\n427#1:967\n438#1:976\n691#1:1184\n79#1:836\n88#1:841\n103#1:850\n111#1:855\n111#1:857\n167#1:874\n167#1:876\n218#1:898\n218#1:900\n342#1:940\n342#1:942\n430#1:974\n441#1:983\n689#1:1176\n690#1:1179\n98#1:844,4\n134#1:862,4\n151#1:867,4\n300#1:932,4\n366#1:945,4\n411#1:962,4\n427#1:968,4\n438#1:977,4\n447#1:984,4\n479#1:1007,4\n494#1:1032,4\n542#1:1067,4\n594#1:1100,4\n686#1:1199,4\n117#1:860\n325#1:936\n362#1:944\n199#1:882,7\n292#1:925,7\n403#1:953,5\n403#1:959\n465#1:991\n465#1:993\n465#1:995\n465#1:997\n476#1:999,2\n476#1:1002\n476#1:1005\n494#1:1011,7\n494#1:1019,2\n501#1:1022,5\n501#1:1028\n494#1:1029,3\n494#1:1036\n533#1:1055\n533#1:1057\n533#1:1059\n533#1:1061\n582#1:1089,2\n582#1:1092\n582#1:1095\n637#1:1109,6\n637#1:1118,2\n637#1:1121,3\n637#1:1125,4\n637#1:1130,4\n686#1:1160,10\n686#1:1171,2\n697#1:1185,2\n697#1:1188,2\n697#1:1191\n697#1:1193\n686#1:1196,3\n686#1:1203\n686#1:1204\n746#1:1205\n746#1:1207\n746#1:1209\n746#1:1211\n508#1:1037,4\n508#1:1041,9\n637#1:1129\n653#1:1134,4\n653#1:1138,7\n653#1:1146,3\n653#1:1150,9\n653#1:1159\n653#1:1145\n653#1:1149\n*E\n"})
public final class w {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f30207g = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final r f30208a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f30210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final t f30211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f30212e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f30209b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f30213f = -1;

    /* JADX INFO: compiled from: SlotTableEditor.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J-\u0010\b\u001a\u00020\u00072\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0005\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b\b\u0010\tø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\nÀ\u0006\u0001"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/w$a;", "", "", "Landroidx/compose/runtime/composer/linkbuffer/GroupAddress;", "group", "slotIndex", "slot", "", "a", "(IILjava/lang/Object;)Z", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface a {
        boolean a(int i10, int i11, @qd.m Object obj);
    }

    public w(@qd.l r rVar) {
        this.f30208a = rVar;
        this.f30210c = rVar.x0();
        this.f30211d = rVar.q0();
    }

    public static /* synthetic */ long F(w wVar, w wVar2, long j10, long j11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            j11 = -1;
        }
        return wVar.D(wVar2, j10, j11);
    }

    public static /* synthetic */ void G(w wVar, r rVar, long j10, long j11, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            j11 = -1;
        }
        wVar.E(rVar, j10, j11);
    }

    private final void O(int i10, int i11, int i12, int i13, boolean z10) {
        int i14;
        int i15;
        int[] iArrP = this.f30211d.p();
        int[] iArrP2 = this.f30211d.p();
        int i16 = iArrP2[i10 + 2];
        while (true) {
            if (i16 <= 0) {
                if (i16 != 0) {
                    return;
                }
                t3.a("Traversing parent of group not in the slot table: ", i10);
                return;
            }
            int i17 = i16 + 4;
            int i18 = iArrP[i17];
            if (i11 != 0) {
                i18 = (i18 & (-8388608)) | ((8388607 & i18) + i11);
                iArrP[i17] = i18;
                if ((i18 & 8388608) == 8388608) {
                    i11 = 0;
                }
            }
            if (i12 == 0) {
                i14 = 0;
                break;
            }
            int i19 = (i12 >> 1) | i12;
            int[] iArrP3 = this.f30211d.p();
            for (int i20 = iArrP3[i16 + 3]; i20 > 0; i20 = iArrP3[i20 + 1]) {
                if ((!z10 || i20 != i10) && (iArrP[i20 + 4] & i19) != 0) {
                    i14 = 0;
                    break;
                }
            }
            i14 = i12;
            if ((i14 == 0 && i13 == 0) || (i15 = ((~i14) & i18) | i13) == i18) {
                i13 = 0;
            } else {
                iArrP[i17] = i15;
                i12 = i14;
            }
            if (i11 == 0 && i12 == 0 && i13 == 0) {
                return;
            } else {
                i16 = iArrP2[i16 + 2];
            }
        }
    }

    public static /* synthetic */ void R(w wVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = true;
        }
        wVar.Q(z10);
    }

    public static void d0(w wVar, int i10, Object obj, int i11, Object obj2) {
        if ((i11 & 1) != 0) {
            i10 = wVar.f30210c;
        }
        wVar.c0(i10, obj);
    }

    private final void j(Object[] objArr, int i10, int i11, Function2<? super Integer, Object, Unit> function2) {
        for (int i12 = i10; i12 < i11; i12++) {
            function2.invoke(Integer.valueOf(i12 - i10), objArr[i12]);
        }
    }

    private final void k(Object[] objArr, int i10, Function2<? super Integer, Object, Unit> function2) {
        if (i10 != -1) {
            t tVar = this.f30211d;
            int iN = (i10 & 15) + 1;
            int i11 = i10 >> 4;
            if (iN > 15) {
                iN = tVar.q().n(i11);
            }
            int i12 = iN + i11;
            for (int i13 = i11; i13 < i12; i13++) {
                function2.invoke(Integer.valueOf(i13 - i11), objArr[i13]);
            }
        }
    }

    private final void v(int i10) {
        int i11 = this.f30213f;
        int i12 = this.f30209b;
        int[] iArrP = this.f30211d.p();
        if (i11 != -1) {
            iArrP[i11 + 1] = i10;
        } else if (i12 == -1) {
            this.f30208a.X0(i10);
        } else {
            iArrP[i12 + 3] = i10;
        }
        iArrP[i10 + 2] = i12;
        iArrP[i10 + 1] = this.f30210c;
        int i13 = iArrP[i10 + 4];
        int i14 = (i13 & 8388608) != 8388608 ? i13 & g.f30058e : 1;
        this.f30210c = i10;
        O(i10, i14, 0, f.h(i13), false);
    }

    public final boolean A() {
        return (this.f30211d.p()[this.f30210c + 4] & 8388608) == 8388608;
    }

    public final boolean B(int i10) {
        return (i(i10) & 8388608) == 8388608;
    }

    public final boolean C() {
        return (this.f30211d.p()[this.f30209b + 4] & 8388608) == 8388608;
    }

    public final long D(@qd.l w wVar, long j10, long j11) {
        int iH;
        long jU;
        wVar.T(j10);
        if (Intrinsics.g(wVar.f30211d, this.f30211d)) {
            iH = (int) j10;
            wVar.Q(false);
        } else {
            iH = this.f30211d.h(wVar.f30211d, (int) j10);
            wVar.Q(true);
        }
        if (j11 != -1) {
            jU = u();
            T(j11);
        } else {
            jU = -1;
        }
        int i10 = this.f30213f;
        v(iH);
        this.f30213f = i10;
        this.f30210c = iH;
        UInt.h(iH);
        long j12 = (((long) i10) << 32) | (((long) iH) & 4294967295L);
        if (jU != -1) {
            T(jU);
        }
        if (this.f30208a.w0()) {
            this.f30211d.C(iH, i10);
        }
        return j12;
    }

    public final void E(@qd.l r rVar, long j10, long j11) {
        w wVarP0 = rVar.P0();
        try {
            D(wVarP0, j10, j11);
        } finally {
            wVarP0.e();
        }
    }

    public final void H(int i10) {
        if (i10 == 0) {
            return;
        }
        int i11 = this.f30210c;
        int i12 = this.f30213f;
        int[] iArrP = this.f30211d.p();
        int i13 = 0;
        int i14 = i11;
        int i15 = i12;
        while (i13 < i10) {
            int i16 = iArrP[i14 + 1];
            if (i16 == -1) {
                throw new IllegalStateException(y4.a("Offset(", i10, ") too large").toString());
            }
            i13++;
            i15 = i14;
            i14 = i16;
        }
        int i17 = i14 + 1;
        iArrP[i15 + 1] = iArrP[i17];
        iArrP[i17] = i11;
        if (i12 == -1) {
            iArrP[this.f30209b + 3] = i14;
        } else {
            iArrP[i12 + 1] = i14;
        }
        this.f30210c = i14;
    }

    public final void I(long j10) {
        int i10 = this.f30210c;
        int i11 = this.f30213f;
        int i12 = (int) j10;
        int i13 = (int) (j10 >>> 32);
        int[] iArrP = this.f30211d.p();
        int i14 = this.f30209b;
        if ((i13 == -1 && iArrP[i14 + 3] != i12) || (i13 != -1 && iArrP[i13 + 1] != i12)) {
            i13 = i10;
            while (i13 != -1) {
                int i15 = iArrP[i13 + 1];
                if (i15 == i12) {
                    break;
                } else {
                    i13 = i15;
                }
            }
            if (i13 == -1) {
                throw new IllegalStateException(androidx.compose.animation.core.z.a("Could not find the group previous to current(", i10, ')').toString());
            }
        }
        int i16 = i12 + 1;
        iArrP[i13 + 1] = iArrP[i16];
        iArrP[i16] = i10;
        if (i11 == -1) {
            iArrP[i14 + 3] = i12;
        } else {
            iArrP[i11 + 1] = i12;
        }
        this.f30210c = i12;
    }

    @qd.m
    public final Object J(int i10) {
        int[] iArrP = this.f30211d.p();
        if ((iArrP[i10 + 4] & 8388608) == 8388608) {
            return this.f30211d.r()[iArrP[i10 + 5] >> 4];
        }
        return null;
    }

    public final int K(int i10) {
        int i11 = this.f30211d.p()[i10 + 4];
        if ((i11 & 8388608) == 8388608) {
            return 1;
        }
        return i11 & g.f30058e;
    }

    @qd.m
    public final Object L(int i10) {
        int[] iArrP = this.f30211d.p();
        int i11 = iArrP[i10 + 4];
        if ((i11 & 16777216) != 16777216) {
            return androidx.compose.runtime.h0.f30440a.a();
        }
        return this.f30211d.r()[Integer.bitCount(8388608 & i11) + (iArrP[i10 + 5] >> 4)];
    }

    public final int M(int i10) {
        return this.f30211d.p()[i10 + 2];
    }

    public final int N(int i10) {
        return this.f30211d.p()[i10 + 2];
    }

    public final void P(int i10) {
        boolean z10;
        int iH = i10 | f.h(i10);
        t tVar = this.f30211d;
        int[] iArrP = tVar.p();
        int iX0 = this.f30208a.x0();
        if (iX0 < 0) {
            return;
        }
        a3 a3Var = new a3();
        int[] iArrP2 = tVar.p();
        while (true) {
            int i11 = iX0 + 4;
            int i12 = iArrP[i11];
            if ((iH & i12) == 0) {
                z10 = false;
            } else {
                iArrP[i11] = i12 & (~iH);
                z10 = true;
            }
            int i13 = iArrP2[iX0 + 1];
            if (i13 >= 0) {
                a3Var.l(i13);
            }
            iX0 = iArrP2[iX0 + 3];
            if (!z10 || iX0 < 0) {
                if (a3Var.f29555b == 0) {
                    return;
                } else {
                    iX0 = a3Var.j();
                }
            }
        }
    }

    public final void Q(boolean z10) {
        int[] iArrP = this.f30211d.p();
        int i10 = this.f30210c;
        int i11 = iArrP[i10 + 4];
        O(i10, -((i11 & 8388608) == 8388608 ? 1 : 8388607 & i11), f.h(i11), 0, true);
        int i12 = iArrP[i10 + 1];
        int i13 = this.f30213f;
        if (i13 == -1) {
            int i14 = this.f30209b;
            if (i14 == -1) {
                this.f30208a.X0(i12);
            } else {
                iArrP[i14 + 3] = i12;
            }
        } else {
            iArrP[i13 + 1] = i12;
        }
        if (z10) {
            this.f30211d.l(i10);
        }
        this.f30210c = i12;
    }

    public final void S() {
        this.f30209b = -1;
        this.f30213f = -1;
        this.f30210c = this.f30208a.x0();
    }

    public final void T(long j10) {
        f(j10);
        int i10 = (int) (j10 >>> 32);
        int[] iArrP = this.f30211d.p();
        int i11 = (int) j10;
        int i12 = i11 == -1 ? i10 : iArrP[i11 + 2];
        if (i11 == -1) {
            i10 = -1;
        }
        this.f30209b = i12;
        this.f30210c = i11;
        if (i10 != -1 ? iArrP[i10 + 1] != i11 : !(i12 != -1 ? iArrP[i12 + 3] == i11 : this.f30208a.x0() == i11)) {
            int[] iArrP2 = this.f30211d.p();
            int i13 = -1;
            for (int iX0 = i12 == -1 ? this.f30208a.x0() : iArrP[i12 + 3]; iX0 >= 0 && iX0 != i11; iX0 = iArrP2[iX0 + 1]) {
                i13 = iX0;
            }
            i10 = i13;
        }
        if (i10 != -1) {
            int i14 = iArrP[i10 + 1];
        } else if (i12 == -1) {
            this.f30208a.x0();
        } else {
            int i15 = iArrP[i12 + 3];
        }
        this.f30213f = i10;
    }

    public final void U(@qd.l k kVar) {
        int iB = kVar.b();
        UInt.h(iB);
        T((((long) 0) << 32) | (((long) iB) & 4294967295L));
    }

    @qd.m
    public final Object V(int i10, @qd.m Object obj) {
        Object[] objArrR = this.f30211d.r();
        if (i10 >= 0) {
            int length = objArrR.length;
        }
        Object obj2 = objArrR[i10];
        objArrR[i10] = obj;
        return obj2;
    }

    @qd.m
    public final Object W(int i10, @qd.m Object obj) {
        return V((this.f30211d.p()[this.f30209b + 5] >> 4) + i10, obj);
    }

    public final int X() {
        int i10 = this.f30210c;
        if (i10 == -1) {
            throw new IllegalStateException("Skipping past the end of a group");
        }
        this.f30213f = i10;
        this.f30210c = this.f30211d.p()[i10 + 1];
        int i11 = this.f30211d.p()[i10 + 4];
        if ((i11 & 8388608) == 8388608) {
            return 1;
        }
        return i11 & g.f30058e;
    }

    public final void Y() {
        int i10 = this.f30210c;
        if (i10 != -1) {
            int i11 = this.f30213f;
            int[] iArrP = this.f30211d.p();
            while (i10 != -1) {
                i11 = i10;
                i10 = iArrP[i10 + 1];
            }
            this.f30213f = i11;
            this.f30210c = -1;
        }
    }

    public final void Z() {
        int i10 = this.f30210c;
        if (!(i10 > 0)) {
            androidx.compose.runtime.j0.d("Cannot start a group because current does not refer to a child of a group");
        }
        this.f30209b = i10;
        int[] iArrP = this.f30211d.p();
        if (i10 + 6 > iArrP.length) {
            return;
        }
        this.f30210c = iArrP[i10 + 3];
        this.f30213f = -1;
    }

    public final void a(@qd.l s0 s0Var, int i10) {
        int[] iArr = s0Var.f6188b;
        long[] jArr = s0Var.f6187a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i11 = 0;
        while (true) {
            long j10 = jArr[i11];
            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i12 = 8 - ((~(i11 - length)) >>> 31);
                for (int i13 = 0; i13 < i12; i13++) {
                    if ((255 & j10) < 128) {
                        O(iArr[(i11 << 3) + i13], 0, 0, i10, false);
                    }
                    j10 >>= 8;
                }
                if (i12 != 8) {
                    return;
                }
            }
            if (i11 == length) {
                return;
            } else {
                i11++;
            }
        }
    }

    public final void a0(int i10) {
        int iN;
        t tVar = this.f30211d;
        int i11 = this.f30209b;
        int[] iArrP = tVar.p();
        int i12 = iArrP[i11 + 5];
        if (i12 == -1) {
            iN = 0;
        } else {
            iN = (i12 & 15) + 1;
            if (iN > 15) {
                iN = tVar.q().n(i12 >> 4);
            }
        }
        int i13 = iN - i10;
        if (!(i13 >= f.i(iArrP[i11 + 4]))) {
            androidx.compose.runtime.j0.d("Attempted to trim more slots than the group has");
        }
        tVar.G(i11, i13);
    }

    public final void b(@qd.m Object obj) {
        int[] iArrP = this.f30211d.p();
        int i10 = this.f30209b;
        int i11 = iArrP[i10 + 5];
        if (i11 == -1) {
            this.f30211d.h0(i10, 0, obj);
            return;
        }
        t tVar = this.f30211d;
        int iN = (i11 & 15) + 1;
        int i12 = i11 >> 4;
        if (iN > 15) {
            iN = tVar.q().n(i12);
        }
        this.f30211d.h0(i10, iN, obj);
    }

    public final void b0(@qd.m Object obj) {
        int[] iArrP = this.f30211d.p();
        int i10 = this.f30210c;
        int i11 = iArrP[i10 + 4];
        this.f30211d.r()[Integer.bitCount(25165824 & i11) + (iArrP[i10 + 5] >> 4)] = obj;
    }

    public final void c(int i10) {
        this.f30211d.p()[this.f30210c] = i10;
    }

    public final void c0(int i10, @qd.m Object obj) {
        t tVar = this.f30211d;
        int[] iArrP = tVar.p();
        Object[] objArrR = tVar.r();
        int i11 = iArrP[i10 + 4];
        objArrR[iArrP[i10 + 5] >> 4] = obj;
    }

    @qd.l
    public final r d(@qd.l Function1<? super u, Unit> function1) {
        u uVar = new u(this.f30211d, false, false);
        uVar.f();
        function1.invoke(uVar);
        return uVar.d();
    }

    public final void e() {
        if (this.f30212e) {
            return;
        }
        this.f30212e = true;
        this.f30208a.c0(this);
    }

    public final void e0(@qd.m Object obj) {
        int[] iArrP = this.f30211d.p();
        int i10 = this.f30209b;
        int i11 = iArrP[i10 + 4];
        this.f30211d.r()[iArrP[i10 + 5] >> 4] = obj;
    }

    public final boolean f(long j10) {
        int i10 = (int) j10;
        if (i10 == -1) {
            i10 = (int) (j10 >>> 32);
        }
        if (i10 == -1) {
            return false;
        }
        int iX0 = this.f30208a.x0();
        int[] iArrP = this.f30211d.p();
        int[] iArrP2 = this.f30211d.p();
        int i11 = i10;
        while (true) {
            if (i11 <= 0) {
                if (!(i11 != 0)) {
                    t3.a("Traversing parent of group not in the slot table: ", i10);
                }
                return false;
            }
            if (i11 == iX0) {
                return true;
            }
            if (i11 <= 0) {
                return false;
            }
            int i12 = i11 + 2;
            if (iArrP[i12] == -1) {
                int[] iArrP3 = this.f30211d.p();
                for (int i13 = iX0; i13 >= 0; i13 = iArrP3[i13 + 1]) {
                    if (i13 == i11) {
                        return true;
                    }
                }
            }
            i11 = iArrP2[i12];
        }
    }

    public final void f0(int i10, @qd.l a aVar) {
        if (i10 < 0) {
            return;
        }
        int[] iArrP = this.f30211d.p();
        Object[] objArrR = this.f30211d.r();
        int i11 = iArrP[i10 + 5];
        int i12 = -1;
        if (i11 != -1) {
            t tVar = this.f30211d;
            int iN = (i11 & 15) + 1;
            int i13 = i11 >> 4;
            if (iN > 15) {
                iN = tVar.q().n(i13);
            }
            int i14 = iN + i13;
            for (int i15 = i13; i15 < i14; i15++) {
                int i16 = i15 - i13;
                Object obj = objArrR[i15];
                if (obj instanceof g7) {
                    int iB = v3.l((g7) obj).c().b();
                    while (i12 != iB) {
                        i12 = i12 < 0 ? iArrP[i10 + 3] : iArrP[i12 + 1];
                        if (!(i12 >= 0)) {
                            androidx.compose.runtime.j0.d("A RememberObserver cannot be forgotten correctly because its group ordering metadata is inconsistent with the rest of the SlotTable");
                        }
                        f0(i12, aVar);
                    }
                }
                if (aVar.a(i10, i16, obj)) {
                    objArrR[i16 + i13] = androidx.compose.runtime.h0.f30440a.a();
                }
            }
        }
        for (int i17 = i12 < 0 ? iArrP[i10 + 3] : iArrP[i12 + 1]; i17 >= 0; i17 = iArrP[i17 + 1]) {
            f0(i17, aVar);
        }
    }

    public final void g() {
        int i10 = this.f30209b;
        int[] iArrP = this.f30211d.p();
        if (i10 + 6 > iArrP.length) {
            return;
        }
        int i11 = iArrP[i10 + 1];
        this.f30209b = iArrP[i10 + 2];
        this.f30213f = i10;
        this.f30210c = i11;
    }

    public final void g0(int i10, int i11, int i12, @qd.l a aVar) {
        int iN;
        if (i10 < 0) {
            return;
        }
        int[] iArrP = this.f30211d.p();
        Object[] objArrR = this.f30211d.r();
        int i13 = iArrP[i10 + 5];
        int i14 = i13 >> 4;
        t tVar = this.f30211d;
        int i15 = -1;
        if (i13 == -1) {
            iN = 0;
        } else {
            iN = (i13 & 15) + 1;
            if (iN > 15) {
                iN = tVar.q().n(i14);
            }
        }
        int i16 = (iN + i14) - i12;
        int i17 = i16 + i12;
        boolean z10 = false;
        for (int i18 = i16; i18 < i17; i18++) {
            int i19 = i18 - i16;
            Object obj = objArrR[i18];
            if (obj instanceof g7) {
                int iB = v3.l((g7) obj).c().b();
                while (i15 != iB) {
                    i15 = i15 < 0 ? iArrP[i10 + 3] : iArrP[i15 + 1];
                    if (!(i15 >= 0)) {
                        androidx.compose.runtime.j0.d("A RememberObserver cannot be forgotten correctly because its group ordering metadata is inconsistent with the rest of the SlotTable");
                    }
                    z10 |= i11 == i15;
                    if (z10) {
                        f0(i15, aVar);
                    }
                }
            }
            if (aVar.a(i10, i19, obj)) {
                objArrR[i19 + i14] = androidx.compose.runtime.h0.f30440a.a();
            }
        }
        int i20 = i15 < 0 ? iArrP[i10 + 3] : iArrP[i15 + 1];
        while (i20 >= 0) {
            z10 |= i11 == i20;
            if (z10) {
                f0(i20, aVar);
            }
            i20 = iArrP[i20 + 1];
        }
    }

    public final int h(int i10) {
        return this.f30211d.p()[i10 + 3];
    }

    public final int i(int i10) {
        return this.f30211d.p()[i10 + 4];
    }

    @qd.l
    public final t l() {
        return this.f30211d;
    }

    public final int m() {
        return this.f30210c;
    }

    public final int n() {
        return this.f30211d.p()[this.f30210c];
    }

    @qd.m
    public final Object o() {
        return J(this.f30210c);
    }

    @qd.m
    public final Object p() {
        return L(this.f30210c);
    }

    public final int q() {
        return this.f30209b;
    }

    public final int r() {
        return this.f30213f;
    }

    @qd.l
    public final r s() {
        return this.f30208a;
    }

    public final int t(int i10) {
        return this.f30211d.p()[i10];
    }

    public final long u() {
        int i10 = this.f30213f;
        int i11 = this.f30210c;
        long j10 = ((long) i10) << 32;
        UInt.h(i11);
        return (((long) i11) & 4294967295L) | j10;
    }

    public final void w(@qd.l r rVar, long j10) {
        if (!Intrinsics.g(rVar.q0(), this.f30208a.q0())) {
            throw new IllegalArgumentException("Cannot insert a group from an unrelated table");
        }
        w wVarP0 = rVar.P0();
        try {
            wVarP0.T(j10);
            wVarP0.Q(false);
            Unit unit = Unit.f107790a;
            wVarP0.e();
            v((int) j10);
        } catch (Throwable th) {
            wVarP0.e();
            throw th;
        }
    }

    public final boolean x() {
        return this.f30212e;
    }

    public final boolean y() {
        return this.f30208a.isEmpty();
    }

    public final boolean z() {
        return this.f30210c == -1;
    }
}