package androidx.compose.runtime.composer.gapbuffer;

import androidx.collection.a2;
import androidx.collection.b2;
import androidx.compose.runtime.o0;
import androidx.compose.runtime.u7;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: SlotTable.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0017\n\u0002\u0010 \n\u0002\b\u000b\n\u0002\u0010\u001c\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0016\n\u0002\b/\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a4\u0010\u0005\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u0002H\u0082\b¢\u0006\u0004\b\u0005\u0010\u0006\u001a@\u0010\u000b\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\u0012\u0012\u0004\u0012\u00028\u00000\u0007j\b\u0012\u0004\u0012\u00028\u0000`\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\u0002H\u0082\b¢\u0006\u0004\b\u000b\u0010\f\u001a>\u0010\u000e\u001a\u00020\r\"\u0004\b\u0000\u0010\u0000*\u0012\u0012\u0004\u0012\u00028\u00000\u0007j\b\u0012\u0004\u0012\u00028\u0000`\b2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\u0002H\u0082\b¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0012\u001a\u00020\u0010*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0017\u001a\u00020\u0016*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001c\u0010\u001b\u001a\u00020\r*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0082\b¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001c\u0010\u001d\u001a\u00020\t*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0082\b¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001c\u0010\u001f\u001a\u00020\r*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0082\b¢\u0006\u0004\b\u001f\u0010\u001c\u001a\u001c\u0010 \u001a\u00020\t*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0082\b¢\u0006\u0004\b \u0010\u001e\u001a\u001b\u0010!\u001a\u00020\r*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b!\u0010\u001c\u001a\u001c\u0010\u0000\u001a\u00020\t*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0082\b¢\u0006\u0004\b\u0000\u0010\u001e\u001a\u001b\u0010\"\u001a\u00020\u0003*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b\"\u0010#\u001a\u001c\u0010$\u001a\u00020\t*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0082\b¢\u0006\u0004\b$\u0010\u001e\u001a#\u0010&\u001a\u00020\u0003*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010%\u001a\u00020\tH\u0002¢\u0006\u0004\b&\u0010'\u001a\u001c\u0010(\u001a\u00020\t*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0082\b¢\u0006\u0004\b(\u0010\u001e\u001a#\u0010)\u001a\u00020\u0003*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010%\u001a\u00020\tH\u0002¢\u0006\u0004\b)\u0010'\u001a\u001c\u0010*\u001a\u00020\t*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0082\b¢\u0006\u0004\b*\u0010\u001e\u001a\u001b\u0010+\u001a\u00020\r*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b+\u0010\u001c\u001a\u001b\u0010,\u001a\u00020\r*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b,\u0010\u001c\u001a\u0018\u0010-\u001a\u00020\r2\u0006\u0010%\u001a\u00020\rH\u0082\b¢\u0006\u0004\b-\u0010.\u001a\u001c\u0010/\u001a\u00020\r*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0082\b¢\u0006\u0004\b/\u0010\u001c\u001a#\u00102\u001a\b\u0012\u0004\u0012\u00020\r01*\u00020\u00192\b\b\u0002\u00100\u001a\u00020\rH\u0002¢\u0006\u0004\b2\u00103\u001a\u001c\u00104\u001a\u00020\r*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0082\b¢\u0006\u0004\b4\u0010\u001c\u001a#\u00105\u001a\u00020\u0003*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010%\u001a\u00020\rH\u0002¢\u0006\u0004\b5\u00106\u001a#\u00107\u001a\b\u0012\u0004\u0012\u00020\r01*\u00020\u00192\b\b\u0002\u00100\u001a\u00020\rH\u0002¢\u0006\u0004\b7\u00103\u001a\u001c\u00108\u001a\u00020\r*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0082\b¢\u0006\u0004\b8\u0010\u001c\u001a$\u00109\u001a\u00020\u0003*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010%\u001a\u00020\rH\u0082\b¢\u0006\u0004\b9\u00106\u001a#\u0010:\u001a\b\u0012\u0004\u0012\u00020\r01*\u00020\u00192\b\b\u0002\u00100\u001a\u00020\rH\u0002¢\u0006\u0004\b:\u00103\u001a\u001b\u0010;\u001a\u00020\r*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0002¢\u0006\u0004\b;\u0010\u001c\u001a#\u0010<\u001a\u00020\u0003*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010%\u001a\u00020\rH\u0002¢\u0006\u0004\b<\u00106\u001a'\u0010?\u001a\b\u0012\u0004\u0012\u00020\r01*\u00020\u00192\f\u0010>\u001a\b\u0012\u0004\u0012\u00020\r0=H\u0002¢\u0006\u0004\b?\u0010@\u001a#\u0010A\u001a\b\u0012\u0004\u0012\u00020\r01*\u00020\u00192\b\b\u0002\u00100\u001a\u00020\rH\u0002¢\u0006\u0004\bA\u00103\u001a\u001c\u0010B\u001a\u00020\r*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\rH\u0082\b¢\u0006\u0004\bB\u0010\u001c\u001a$\u0010D\u001a\u00020\u0003*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010C\u001a\u00020\rH\u0082\b¢\u0006\u0004\bD\u00106\u001a#\u0010E\u001a\b\u0012\u0004\u0012\u00020\r01*\u00020\u00192\b\b\u0002\u00100\u001a\u00020\rH\u0002¢\u0006\u0004\bE\u00103\u001aK\u0010L\u001a\u00020\u0003*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010F\u001a\u00020\r2\u0006\u0010G\u001a\u00020\t2\u0006\u0010H\u001a\u00020\t2\u0006\u0010I\u001a\u00020\t2\u0006\u0010J\u001a\u00020\r2\u0006\u0010K\u001a\u00020\rH\u0002¢\u0006\u0004\bL\u0010M\u001a\u0014\u0010N\u001a\u00020\r*\u00020\tH\u0082\b¢\u0006\u0004\bN\u0010O\u001a#\u0010P\u001a\u00020\u0003*\u00020\u00192\u0006\u0010\u001a\u001a\u00020\r2\u0006\u0010F\u001a\u00020\rH\u0002¢\u0006\u0004\bP\u00106\u001aB\u0010V\u001a\u00020Q*\u0012\u0012\u0004\u0012\u00020Q0\u0007j\b\u0012\u0004\u0012\u00020Q`\b2\u0006\u0010R\u001a\u00020\r2\u0006\u0010S\u001a\u00020\r2\f\u0010U\u001a\b\u0012\u0004\u0012\u00020Q0TH\u0082\b¢\u0006\u0004\bV\u0010W\u001a5\u0010X\u001a\u0004\u0018\u00010Q*\u0012\u0012\u0004\u0012\u00020Q0\u0007j\b\u0012\u0004\u0012\u00020Q`\b2\u0006\u0010R\u001a\u00020\r2\u0006\u0010S\u001a\u00020\rH\u0002¢\u0006\u0004\bX\u0010Y\u001a3\u0010[\u001a\u00020\r*\u0012\u0012\u0004\u0012\u00020Q0\u0007j\b\u0012\u0004\u0012\u00020Q`\b2\u0006\u0010Z\u001a\u00020\r2\u0006\u0010S\u001a\u00020\rH\u0002¢\u0006\u0004\b[\u0010\\\u001a3\u0010]\u001a\u00020\r*\u0012\u0012\u0004\u0012\u00020Q0\u0007j\b\u0012\u0004\u0012\u00020Q`\b2\u0006\u0010R\u001a\u00020\r2\u0006\u0010S\u001a\u00020\rH\u0002¢\u0006\u0004\b]\u0010\\\u001a)\u0010`\u001a\u00020\u0003*\b\u0012\u0004\u0012\u00020_0^2\u0006\u0010F\u001a\u00020\r2\u0006\u0010%\u001a\u00020\rH\u0002¢\u0006\u0004\b`\u0010a\u001a\u000f\u0010b\u001a\u00020\u0003H\u0000¢\u0006\u0004\bb\u0010c\u001a\u0013\u0010e\u001a\u00020\u0014*\u00020dH\u0000¢\u0006\u0004\be\u0010f\"\u0014\u0010j\u001a\u00020g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bh\u0010i\"\u0014\u0010l\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\bk\u0010\u0005\"\u0014\u0010n\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\bm\u0010\u0005\"\u0014\u0010p\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\bo\u0010\u0005\"\u0014\u0010r\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\bq\u0010\u0005\"\u0014\u0010t\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\bs\u0010\u0005\"\u0014\u0010v\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\bu\u0010\u0005\"\u0014\u0010x\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\bw\u0010\u0005\"\u0014\u0010z\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\by\u0010\u0005\"\u0014\u0010|\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b{\u0010\u0005\"\u0014\u0010~\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b}\u0010\u0005\"\u0015\u0010\u0080\u0001\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u007f\u0010\u0005\"\u0016\u0010\u0082\u0001\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010\u0005\"\u0016\u0010\u0084\u0001\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u0083\u0001\u0010\u0005\"\u0016\u0010\u0086\u0001\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010\u0005\"\u0016\u0010\u0088\u0001\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010\u0005\"\u0016\u0010\u008a\u0001\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010\u0005\"\u0016\u0010\u008c\u0001\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u008b\u0001\u0010\u0005\"\u0016\u0010\u008e\u0001\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u008d\u0001\u0010\u0005\"\u0016\u0010\u0090\u0001\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u008f\u0001\u0010\u0005\"\u0016\u0010\u0092\u0001\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u0091\u0001\u0010\u0005\"\u0016\u0010\u0094\u0001\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u0093\u0001\u0010\u0005\"\u0016\u0010\u0096\u0001\u001a\u00020\r8\u0002X\u0082T¢\u0006\u0007\n\u0005\b\u0095\u0001\u0010\u0005\"\u001d\u0010\u009a\u0001\u001a\u00020\r*\u00030\u0097\u00018Â\u0002X\u0082\u0004¢\u0006\b\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001\"\u001c\u0010\u009e\u0001\u001a\u00020\r*\u00030\u009b\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u009c\u0001\u0010\u009d\u0001¨\u0006\u009f\u0001"}, d2 = {"T", "", "Lkotlin/Function1;", "", "action", "I", "([Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "", "predicate", "K", "(Ljava/util/ArrayList;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "", "J", "(Ljava/util/ArrayList;Lkotlin/jvm/functions/Function1;)I", "", "size", "n0", "(Ljava/lang/String;I)Ljava/lang/String;", "Landroidx/compose/runtime/composer/gapbuffer/n;", "group", "Landroidx/compose/runtime/tooling/q;", "B", "(Landroidx/compose/runtime/composer/gapbuffer/n;I)Landroidx/compose/runtime/tooling/q;", "", "address", "P", "([II)I", "X", "([II)Z", "f0", "V", "g0", "y", "([II)V", "U", "value", "u0", "([IIZ)V", "D", "q0", "C", "A", "m0", "E", "(I)I", "Y", "len", "", "Z", "([II)Ljava/util/List;", "c0", "v0", "([III)V", "d0", "h0", "w0", "i0", "Q", "t0", "", "indices", "l0", "([ILjava/lang/Iterable;)Ljava/util/List;", "R", "F", "anchor", "r0", "G", "key", "isNode", "hasDataKey", "hasData", "parentAnchor", "dataAnchor", "W", "([IIIZZZII)V", "p0", "(Z)I", "s0", "Landroidx/compose/runtime/composer/gapbuffer/e;", "index", "effectiveSize", "Lkotlin/Function0;", "block", "O", "(Ljava/util/ArrayList;IILkotlin/jvm/functions/Function0;)Landroidx/compose/runtime/composer/gapbuffer/e;", "L", "(Ljava/util/ArrayList;II)Landroidx/compose/runtime/composer/gapbuffer/e;", "location", "k0", "(Ljava/util/ArrayList;II)I", "b0", "Landroidx/collection/a2;", "Landroidx/collection/b2;", "x", "(Landroidx/collection/a2;II)V", "o0", "()V", "Landroidx/compose/runtime/u7;", "z", "(Landroidx/compose/runtime/u7;)Landroidx/compose/runtime/composer/gapbuffer/n;", "", "a", "[J", "EmptyLongArray", "b", "parentAnchorPivot", "c", "Key_Offset", "d", "GroupInfo_Offset", "e", "ParentAnchor_Offset", "f", "Size_Offset", "g", "DataAnchor_Offset", "h", "Group_Fields_Size", "i", "NodeBit_Mask", "j", "NodeBit_Shift", "k", "ObjectKey_Mask", "l", "ObjectKey_Shift", "m", "Aux_Mask", "n", "Aux_Shift", "o", "Mark_Mask", "p", "Mark_Shift", "q", "ContainsMark_Mask", "r", "ContainsMark_Shift", "s", "Slots_Shift", "t", "NodeCount_Mask", "u", "MinGroupGrowthSize", "v", "MinSlotsGrowthSize", "w", "LIVE_EDIT_INVALID_KEY", "", "M", "(J)I", "firstBitSet", "Landroidx/compose/runtime/composer/gapbuffer/q;", "N", "(Landroidx/compose/runtime/composer/gapbuffer/q;)I", "nextGroup", "runtime"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSlotTable.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTableKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 ListUtils.kt\nandroidx/compose/runtime/snapshots/ListUtilsKt\n*L\n1#1,4244:1\n4001#1:4246\n4088#1:4247\n4088#1:4248\n4001#1:4249\n4001#1:4250\n4088#1:4269\n4088#1:4270\n4088#1:4271\n1#2:4245\n1414#3:4251\n1409#3,4:4252\n1414#3:4264\n1409#3,4:4265\n97#4,2:4256\n35#4,5:4258\n99#4:4263\n*S KotlinDebug\n*F\n+ 1 SlotTable.kt\nandroidx/compose/runtime/composer/gapbuffer/SlotTableKt\n*L\n3955#1:4246\n3972#1:4247\n3982#1:4248\n3993#1:4249\n3998#1:4250\n4080#1:4269\n4081#1:4270\n4082#1:4271\n4014#1:4251\n4014#1:4252,4\n4037#1:4264\n4037#1:4265,4\n4020#1:4256,2\n4020#1:4258,5\n4020#1:4263\n*E\n"})
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final long[] f29802a = new long[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f29803b = -2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f29804c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f29805d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final int f29806e = 2;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f29807f = 3;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f29808g = 4;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f29809h = 5;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f29810i = 1073741824;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f29811j = 30;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f29812k = 536870912;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f29813l = 29;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f29814m = 268435456;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int f29815n = 28;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f29816o = 134217728;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f29817p = 27;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f29818q = 67108864;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f29819r = 26;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f29820s = 28;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f29821t = 67108863;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f29822u = 32;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f29823v = 32;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f29824w = -3;

    /* JADX INFO: Access modifiers changed from: private */
    public static final int A(int[] iArr, int i10) {
        int i11 = i10 * 5;
        if (i11 >= iArr.length) {
            return iArr.length;
        }
        return Integer.bitCount(iArr[i11 + 1] >> 29) + iArr[i11 + 4];
    }

    @qd.l
    public static final androidx.compose.runtime.tooling.q B(@qd.l n nVar, int i10) {
        return new o(nVar, i10, nVar.x0());
    }

    private static final boolean C(int[] iArr, int i10) {
        return (iArr[(i10 * 5) + 1] & 201326592) != 0;
    }

    private static final boolean D(int[] iArr, int i10) {
        return (iArr[(i10 * 5) + 1] & 67108864) != 0;
    }

    private static final int E(int i10) {
        return Integer.bitCount(i10);
    }

    private static final int F(int[] iArr, int i10) {
        return iArr[(i10 * 5) + 4];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Integer> G(int[] iArr, int i10) {
        return l0(iArr, RangesKt.B1(RangesKt.W1(4, i10), 5));
    }

    static /* synthetic */ List H(int[] iArr, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = iArr.length;
        }
        return G(iArr, i10);
    }

    private static final <T> void I(T[] tArr, Function1<? super T, Unit> function1) {
        for (T t10 : tArr) {
            function1.invoke(t10);
        }
    }

    private static final <T> int J(ArrayList<T> arrayList, Function1<? super T, Boolean> function1) {
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (function1.invoke(arrayList.get(i10)).booleanValue()) {
                return i10;
            }
        }
        return -1;
    }

    private static final <T> T K(ArrayList<T> arrayList, Function1<? super T, Boolean> function1) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            T t10 = arrayList.get(size);
            if (function1.invoke(t10).booleanValue()) {
                return t10;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final e L(ArrayList<e> arrayList, int i10, int i11) {
        int iK0 = k0(arrayList, i10, i11);
        if (iK0 >= 0) {
            return arrayList.get(iK0);
        }
        return null;
    }

    private static final int M(long j10) {
        return Long.numberOfTrailingZeros(j10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int N(q qVar) {
        return qVar.u0(qVar.i0()) + qVar.i0();
    }

    private static final e O(ArrayList<e> arrayList, int i10, int i11, Function0<e> function0) {
        int iK0 = k0(arrayList, i10, i11);
        if (iK0 >= 0) {
            return arrayList.get(iK0);
        }
        e eVarInvoke = function0.invoke();
        arrayList.add(-(iK0 + 1), eVarInvoke);
        return eVarInvoke;
    }

    private static final int P(int[] iArr, int i10) {
        return iArr[(i10 * 5) + 1];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int Q(int[] iArr, int i10) {
        return iArr[(i10 * 5) + 3];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Integer> R(int[] iArr, int i10) {
        return l0(iArr, RangesKt.B1(RangesKt.W1(3, i10), 5));
    }

    static /* synthetic */ List S(int[] iArr, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = iArr.length;
        }
        return R(iArr, i10);
    }

    private static final boolean T(int[] iArr, int i10) {
        return (iArr[(i10 * 5) + 1] & 268435456) != 0;
    }

    private static final boolean U(int[] iArr, int i10) {
        return (iArr[(i10 * 5) + 1] & 134217728) != 0;
    }

    private static final boolean V(int[] iArr, int i10) {
        return (iArr[(i10 * 5) + 1] & 536870912) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void W(int[] iArr, int i10, int i11, boolean z10, boolean z11, boolean z12, int i12, int i13) {
        int i14 = i10 * 5;
        iArr[i14] = i11;
        iArr[i14 + 1] = ((z10 ? 1 : 0) << 30) | ((z11 ? 1 : 0) << 29) | ((z12 ? 1 : 0) << 28);
        iArr[i14 + 2] = i12;
        iArr[i14 + 3] = 0;
        iArr[i14 + 4] = i13;
    }

    private static final boolean X(int[] iArr, int i10) {
        return (iArr[(i10 * 5) + 1] & 1073741824) != 0;
    }

    private static final int Y(int[] iArr, int i10) {
        return iArr[i10 * 5];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Integer> Z(int[] iArr, int i10) {
        return l0(iArr, RangesKt.B1(RangesKt.W1(0, i10), 5));
    }

    static /* synthetic */ List a0(int[] iArr, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = iArr.length;
        }
        return Z(iArr, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int b0(ArrayList<e> arrayList, int i10, int i11) {
        int iK0 = k0(arrayList, i10, i11);
        return iK0 >= 0 ? iK0 : -(iK0 + 1);
    }

    private static final int c0(int[] iArr, int i10) {
        return iArr[(i10 * 5) + 1] & f29821t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Integer> d0(int[] iArr, int i10) {
        List<Integer> listL0 = l0(iArr, RangesKt.B1(RangesKt.W1(1, i10), 5));
        ArrayList arrayList = (ArrayList) listL0;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = listL0.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList2.add(Integer.valueOf(((Number) arrayList.get(i11)).intValue() & f29821t));
        }
        return arrayList2;
    }

    static /* synthetic */ List e0(int[] iArr, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = iArr.length;
        }
        return d0(iArr, i10);
    }

    private static final int f0(int[] iArr, int i10) {
        return iArr[(i10 * 5) + 4];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int g0(int[] iArr, int i10) {
        int i11 = i10 * 5;
        return Integer.bitCount(iArr[i11 + 1] >> 30) + iArr[i11 + 4];
    }

    private static final int h0(int[] iArr, int i10) {
        return iArr[(i10 * 5) + 2];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<Integer> i0(int[] iArr, int i10) {
        return l0(iArr, RangesKt.B1(RangesKt.W1(2, i10), 5));
    }

    static /* synthetic */ List j0(int[] iArr, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = iArr.length;
        }
        return i0(iArr, i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int k0(ArrayList<e> arrayList, int i10, int i11) {
        int size = arrayList.size() - 1;
        int i12 = 0;
        while (i12 <= size) {
            int i13 = (i12 + size) >>> 1;
            int iB = arrayList.get(i13).b();
            if (iB < 0) {
                iB += i11;
            }
            int iT = Intrinsics.t(iB, i10);
            if (iT < 0) {
                i12 = i13 + 1;
            } else {
                if (iT <= 0) {
                    return i13;
                }
                size = i13 - 1;
            }
        }
        return -(i12 + 1);
    }

    private static final List<Integer> l0(int[] iArr, Iterable<Integer> iterable) {
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(iArr[it.next().intValue()]));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int m0(int[] iArr, int i10) {
        int i11 = i10 * 5;
        return Integer.bitCount(iArr[i11 + 1] >> 28) + iArr[i11 + 4];
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String n0(String str, int i10) {
        String strZ2 = StringsKt.z2(StringsKt.z2(StringsKt.z2(StringsKt.z2(StringsKt.z2(StringsKt.z2(StringsKt.z2(StringsKt.z2(StringsKt.z2(StringsKt.z2(str, "androidx.", "a.", false, 4, null), "compose.", "c.", false, 4, null), "runtime.", "r.", false, 4, null), "internal.", "ι.", false, 4, null), "ui.", "u.", false, 4, null), "Modifier", "μ", false, 4, null), "material.", "m.", false, 4, null), "Function", "λ", false, 4, null), "OpaqueKey", "κ", false, 4, null), "MutableState", "σ", false, 4, null);
        String strSubstring = strZ2.substring(0, Math.min(i10, strZ2.length()));
        Intrinsics.o(strSubstring, "substring(...)");
        return strSubstring;
    }

    public static final void o0() {
        throw new ConcurrentModificationException();
    }

    private static final int p0(boolean z10) {
        return z10 ? 1 : 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q0(int[] iArr, int i10, boolean z10) {
        int i11 = (i10 * 5) + 1;
        iArr[i11] = ((z10 ? 1 : 0) << 26) | (iArr[i11] & (-67108865));
    }

    private static final void r0(int[] iArr, int i10, int i11) {
        iArr[(i10 * 5) + 4] = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void s0(int[] iArr, int i10, int i11) {
        iArr[i10 * 5] = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void t0(int[] iArr, int i10, int i11) {
        iArr[(i10 * 5) + 3] = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void u0(int[] iArr, int i10, boolean z10) {
        int i11 = (i10 * 5) + 1;
        iArr[i11] = ((z10 ? 1 : 0) << 27) | (iArr[i11] & (-134217729));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void v0(int[] iArr, int i10, int i11) {
        if (i11 >= 0) {
        }
        int i12 = (i10 * 5) + 1;
        iArr[i12] = i11 | (iArr[i12] & (-67108864));
    }

    private static final void w0(int[] iArr, int i10, int i11) {
        iArr[(i10 * 5) + 2] = i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void x(a2<b2> a2Var, int i10, int i11) {
        b2 b2VarN = a2Var.n(i10);
        if (b2VarN == null) {
            b2VarN = new b2(0, 1, null);
            a2Var.j0(i10, b2VarN);
        }
        b2VarN.G(i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void y(int[] iArr, int i10) {
        int i11 = (i10 * 5) + 1;
        iArr[i11] = iArr[i11] | 268435456;
    }

    @qd.l
    public static final n z(@qd.l u7 u7Var) {
        n nVar = u7Var instanceof n ? (n) u7Var : null;
        if (nVar != null) {
            return nVar;
        }
        throw o0.a("Inconsistent composition");
    }
}