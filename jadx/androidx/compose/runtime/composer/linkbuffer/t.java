package androidx.compose.runtime.composer.linkbuffer;

import androidx.annotation.m1;
import androidx.camera.camera2.internal.o3;
import androidx.collection.a2;
import androidx.collection.b2;
import androidx.collection.i3;
import androidx.collection.l0;
import androidx.collection.r0;
import androidx.collection.r2;
import androidx.collection.t0;
import androidx.collection.x1;
import androidx.compose.runtime.a3;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.o0;
import androidx.compose.runtime.t3;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.UInt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: SlotTableAddresSpace.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\b\u0001\u0018\u0000 \\2\u00020\u0001:\u0001vB\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u001d\b\u0016\u0012\b\b\u0001\u0010\t\u001a\u00020\b\u0012\b\b\u0001\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\u000bB\t\b\u0016¢\u0006\u0004\b\u0006\u0010\fJ\u001b\u0010\u0010\u001a\u00020\u000f2\n\u0010\u000e\u001a\u00060\bj\u0002`\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0012\u001a\u00020\u000f2\n\u0010\u000e\u001a\u00060\bj\u0002`\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u0019\u001a\u00020\b2\n\u0010\u0016\u001a\u00060\bj\u0002`\r2\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001d\u001a\u00060\bj\u0002`\u001b2\n\u0010\u001c\u001a\u00060\bj\u0002`\u001b2\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001d\u0010\u001aJ/\u0010\u001e\u001a\u00060\bj\u0002`\u001b2\n\u0010\u0016\u001a\u00060\bj\u0002`\r2\u0006\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\u001aJ\u001b\u0010 \u001a\u00020\u000f2\n\u0010\u001f\u001a\u00060\bj\u0002`\u001bH\u0002¢\u0006\u0004\b \u0010\u0011J\u001f\u0010!\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b!\u0010\u000bJ\u000f\u0010\"\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\"\u0010\fJ\u0017\u0010$\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020\bH\u0002¢\u0006\u0004\b$\u0010\u0011J\u0013\u0010%\u001a\u00020\u000f*\u00020\u0002H\u0002¢\u0006\u0004\b%\u0010&J\r\u0010'\u001a\u00020\u000f¢\u0006\u0004\b'\u0010\fJ4\u0010,\u001a\u00060\bj\u0002`\r2\u0006\u0010(\u001a\u00020\b2\n\u0010)\u001a\u00060\bj\u0002`\r2\n\u0010+\u001a\u00060\bj\u0002`*H\u0086\b¢\u0006\u0004\b,\u0010\u001aJ\u0019\u0010-\u001a\u00020\u000f2\n\u0010\u000e\u001a\u00060\bj\u0002`\r¢\u0006\u0004\b-\u0010\u0011J\r\u0010/\u001a\u00020.¢\u0006\u0004\b/\u00100J\u001d\u00103\u001a\u00020\u000f2\u0006\u00101\u001a\u00020\b2\u0006\u00102\u001a\u00020\b¢\u0006\u0004\b3\u0010\u000bJ\u001d\u00104\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\b¢\u0006\u0004\b4\u0010\u000bJ#\u00106\u001a\u0004\u0018\u00010\u00012\n\u0010\u0016\u001a\u00060\bj\u0002`\r2\u0006\u00105\u001a\u00020\b¢\u0006\u0004\b6\u00107J/\u00109\u001a\u00060\bj\u0002`\u001b2\n\u0010\u0016\u001a\u00060\bj\u0002`\r2\u0006\u00105\u001a\u00020\b2\b\u00108\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b9\u0010:J\u001b\u0010<\u001a\u0004\u0018\u00010;2\n\u0010\u0016\u001a\u00060\bj\u0002`\r¢\u0006\u0004\b<\u0010=J/\u0010@\u001a\u00020;2\n\u0010)\u001a\u00060\bj\u0002`\r2\b\u0010?\u001a\u0004\u0018\u00010>2\n\u0010\u0016\u001a\u00060\bj\u0002`\r¢\u0006\u0004\b@\u0010AJ\u001d\u0010C\u001a\u00020\u000f2\u0006\u0010(\u001a\u00020\b2\u0006\u0010B\u001a\u00020\b¢\u0006\u0004\bC\u0010\u000bJ-\u0010D\u001a\u00060\bj\u0002`\u001b2\n\u0010\u0016\u001a\u00060\bj\u0002`\r2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\b¢\u0006\u0004\bD\u0010\u001aJ%\u0010E\u001a\u00060\bj\u0002`\u001b2\n\u0010\u0016\u001a\u00060\bj\u0002`\r2\u0006\u0010\u0018\u001a\u00020\b¢\u0006\u0004\bE\u0010FJ%\u0010I\u001a\u00060\bj\u0002`\r2\u0006\u0010G\u001a\u00020\u00002\n\u0010H\u001a\u00060\bj\u0002`\r¢\u0006\u0004\bI\u0010JJ%\u0010L\u001a\u00020\u000f2\n\u0010\u0016\u001a\u00060\bj\u0002`\r2\n\u0010K\u001a\u00060\bj\u0002`\r¢\u0006\u0004\bL\u0010\u000bJ\u0019\u0010N\u001a\u00020M2\n\u0010\u000e\u001a\u00060\bj\u0002`\r¢\u0006\u0004\bN\u0010OJ\u0015\u0010R\u001a\u00020Q2\u0006\u0010P\u001a\u00020M¢\u0006\u0004\bR\u0010SJ/\u0010V\u001a\u0004\u0018\u00010M2\u0006\u0010G\u001a\u00020\u00002\n\u0010T\u001a\u00060\bj\u0002`\r2\n\u0010U\u001a\u00060\bj\u0002`\r¢\u0006\u0004\bV\u0010WJ\u001f\u0010X\u001a\u00020\u000f2\u0006\u0010G\u001a\u00020\u00002\b\u0010P\u001a\u0004\u0018\u00010M¢\u0006\u0004\bX\u0010YJ'\u0010\\\u001a\u00020\b2\n\u0010Z\u001a\u00060\bj\u0002`\r2\n\u0010[\u001a\u00060\bj\u0002`\rH\u0000¢\u0006\u0004\b\\\u0010FJC\u0010a\u001a\u00020\u000f2\n\u0010\u0016\u001a\u00060\bj\u0002`\r2%\u0010`\u001a!\u0012\u0017\u0012\u00150\bj\u0002`\r¢\u0006\f\b^\u0012\b\b_\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u000f0]H\u0080\b¢\u0006\u0004\ba\u0010bJC\u0010c\u001a\u00020\u000f2\n\u0010\u0016\u001a\u00060\bj\u0002`\r2%\u0010`\u001a!\u0012\u0017\u0012\u00150\bj\u0002`\r¢\u0006\f\b^\u0012\b\b_\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u000f0]H\u0080\b¢\u0006\u0004\bc\u0010bJC\u0010d\u001a\u00020\u000f2\n\u0010)\u001a\u00060\bj\u0002`\r2%\u0010`\u001a!\u0012\u0017\u0012\u00150\bj\u0002`\r¢\u0006\f\b^\u0012\b\b_\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u000f0]H\u0080\b¢\u0006\u0004\bd\u0010bJC\u0010e\u001a\u00020\u000f2\n\u0010\u0016\u001a\u00060\bj\u0002`\r2%\u0010`\u001a!\u0012\u0017\u0012\u00150\bj\u0002`\r¢\u0006\f\b^\u0012\b\b_\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u000f0]H\u0080\b¢\u0006\u0004\be\u0010bJM\u0010g\u001a\u00020\u000f2\n\u0010\u0016\u001a\u00060\bj\u0002`\r2\b\b\u0002\u0010f\u001a\u00020Q2%\u0010`\u001a!\u0012\u0017\u0012\u00150\bj\u0002`\r¢\u0006\f\b^\u0012\b\b_\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u000f0]H\u0080\b¢\u0006\u0004\bg\u0010hJM\u0010j\u001a\u00020\u000f2\n\u00101\u001a\u00060\bj\u0002`\r2\b\b\u0002\u0010i\u001a\u00020Q2%\u0010`\u001a!\u0012\u0017\u0012\u00150\bj\u0002`\r¢\u0006\f\b^\u0012\b\b_\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u000f0]H\u0080\b¢\u0006\u0004\bj\u0010hJM\u0010k\u001a\u00020\u000f2\n\u00101\u001a\u00060\bj\u0002`\r2\b\b\u0002\u0010i\u001a\u00020Q2%\u0010`\u001a!\u0012\u0017\u0012\u00150\bj\u0002`\r¢\u0006\f\b^\u0012\b\b_\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020Q0]H\u0080\b¢\u0006\u0004\bk\u0010hJC\u0010l\u001a\u00020\u000f2\n\u0010)\u001a\u00060\bj\u0002`\r2%\u0010`\u001a!\u0012\u0017\u0012\u00150\bj\u0002`\r¢\u0006\f\b^\u0012\b\b_\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u00020\u000f0]H\u0080\b¢\u0006\u0004\bl\u0010bJ\u001c\u0010m\u001a\u00020Q2\n\u0010\u0016\u001a\u00060\bj\u0002`\rH\u0086\u0002¢\u0006\u0004\bm\u0010nJ\u001c\u0010o\u001a\u00020\b2\n\u0010\u001f\u001a\u00060\bj\u0002`\u001bH\u0086\b¢\u0006\u0004\bo\u0010\u0015JV\u0010r\u001a\u00028\u0000\"\u0004\b\u0000\u0010<2\u0006\u0010\u001f\u001a\u00020\b26\u0010q\u001a2\u0012\u0013\u0012\u00110\b¢\u0006\f\b^\u0012\b\b_\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\b¢\u0006\f\b^\u0012\b\b_\u0012\u0004\b\b(\u0013\u0012\u0004\u0012\u00028\u00000pH\u0086\b¢\u0006\u0004\br\u0010sJ\r\u0010t\u001a\u00020>¢\u0006\u0004\bt\u0010uR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010&R+\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0013\n\u0004\b{\u0010|\u001a\u0004\b}\u0010~\"\u0005\b\u007f\u0010\u0080\u0001R\u001b\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0081\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b,\u0010\u0082\u0001R\u0017\u0010\u0084\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u00103R\u0017\u0010\u0085\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u00103R\u0017\u0010\u0086\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u00103R\u001f\u0010\u0089\u0001\u001a\t\u0012\u0004\u0012\u00020M0\u0087\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bm\u0010\u0088\u0001R>\u0010\u0091\u0001\u001a\u0011\u0012\u0004\u0012\u00020M\u0012\u0004\u0012\u00020;\u0018\u00010\u008a\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u001e\n\u0005\bI\u0010\u008b\u0001\u0012\u0005\b\u0090\u0001\u0010\f\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R3\u0010\u0098\u0001\u001a\f\u0012\u0005\u0012\u00030\u0092\u0001\u0018\u00010\u0087\u00018\u0000@\u0000X\u0080\u000e¢\u0006\u0018\n\u0006\b\u0093\u0001\u0010\u0088\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001\"\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0018\u0010\u009b\u0001\u001a\u00030\u0081\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001¨\u0006\u009c\u0001"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/t;", "", "", "groups", "", "slots", "<init>", "([I[Ljava/lang/Object;)V", "", "groupsCapacity", "slotsCapacity", "(II)V", "()V", "Landroidx/compose/runtime/composer/linkbuffer/GroupAddress;", "address", "", "E", "(I)V", "k", "size", "d", "(I)I", "group", "currentSize", "newSize", "v", "(III)I", "Landroidx/compose/runtime/composer/linkbuffer/SlotRange;", "range", "N", "O", "slotRange", "m", "n", "u", "required", "f", "f0", "([I)V", "e0", "key", "parent", "Landroidx/compose/runtime/composer/linkbuffer/GroupFlags;", "flags", "c", "l", "", "F", "()J", "start", "end", "I", "B", "offset", "z", "(II)Ljava/lang/Object;", "value", "h0", "(IILjava/lang/Object;)I", "Landroidx/compose/runtime/composer/linkbuffer/m;", "R", "(I)Landroidx/compose/runtime/composer/linkbuffer/m;", "", "sourceInformation", "D", "(ILjava/lang/String;I)Landroidx/compose/runtime/composer/linkbuffer/m;", "parentKey", "A", "H", "G", "(II)I", "sourceSpace", "sourceAddress", "h", "(Landroidx/compose/runtime/composer/linkbuffer/t;I)I", "previous", "C", "Landroidx/compose/runtime/composer/linkbuffer/k;", "e", "(I)Landroidx/compose/runtime/composer/linkbuffer/k;", "anchor", "", "y", "(Landroidx/compose/runtime/composer/linkbuffer/k;)Z", "oldAddress", "newAddress", "w", "(Landroidx/compose/runtime/composer/linkbuffer/t;II)Landroidx/compose/runtime/composer/linkbuffer/k;", "x", "(Landroidx/compose/runtime/composer/linkbuffer/t;Landroidx/compose/runtime/composer/linkbuffer/k;)V", "groupAddress", "common", "j", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "visit", "c0", "(ILkotlin/jvm/functions/Function1;)V", "d0", "U", "b0", "includeGroup", "X", "(IZLkotlin/jvm/functions/Function1;)V", "includeSiblingsOfStartGroup", "V", "Z", "T", "g", "(I)Z", "Q", "Lkotlin/Function2;", "block", "P", "(ILkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "S", "()Ljava/lang/String;", "a", "[I", "p", "()[I", "K", "b", "[Ljava/lang/Object;", "r", "()[Ljava/lang/Object;", "L", "([Ljava/lang/Object;)V", "Landroidx/collection/x1;", "Landroidx/collection/x1;", "_largeSizes", "unallocatedStart", "unallocatedEnd", "freeSlotCount", "Landroidx/collection/a2;", "Landroidx/collection/a2;", "anchors", "Landroidx/collection/r2;", "Landroidx/collection/r2;", "s", "()Landroidx/collection/r2;", "M", "(Landroidx/collection/r2;)V", "t", "sourceInformationMap", "Landroidx/collection/b2;", "i", "o", "()Landroidx/collection/a2;", "J", "(Landroidx/collection/a2;)V", "calledByMap", "q", "()Landroidx/collection/x1;", "largeSizes", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nSlotTableAddresSpace.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n+ 2 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddresSpaceKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 GroupFlags.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupFlagsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 ScatterMap.kt\nandroidx/collection/MutableScatterMap\n+ 7 IntObjectMap.kt\nandroidx/collection/MutableIntObjectMap\n+ 8 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 9 Stack.kt\nandroidx/compose/runtime/IntStack\n+ 10 IntIntMap.kt\nandroidx/collection/IntIntMap\n*L\n1#1,1132:1\n709#1:1173\n710#1:1175\n711#1:1177\n712#1:1179\n702#1,2:1192\n704#1:1195\n705#1:1198\n535#1,2:1221\n537#1,5:1224\n542#1:1233\n549#1,8:1253\n557#1,7:1262\n564#1,4:1270\n709#1:1315\n710#1:1317\n711#1:1319\n712#1:1321\n709#1:1339\n710#1:1341\n711#1:1343\n712#1:1345\n709#1:1355\n710#1:1357\n711#1:1359\n712#1:1361\n191#1,6:1365\n709#1:1372\n710#1:1374\n711#1:1376\n712#1:1378\n709#1:1389\n710#1:1391\n711#1:1393\n712#1:1395\n946#2:1133\n949#2:1134\n952#2:1135\n955#2:1136\n958#2:1137\n961#2:1138\n952#2:1143\n958#2:1144\n961#2:1150\n996#2,2:1151\n955#2:1153\n949#2:1154\n949#2:1155\n968#2,2:1156\n972#2,2:1158\n968#2,2:1160\n980#2,2:1162\n961#2:1168\n1077#2:1169\n961#2:1170\n996#2,2:1171\n1080#2:1174\n1077#2:1176\n1082#2:1178\n1077#2:1180\n955#2:1183\n949#2:1184\n1082#2:1188\n1082#2:1189\n961#2:1190\n961#2:1191\n1080#2:1194\n1082#2:1196\n1077#2:1197\n952#2:1199\n952#2:1215\n949#2:1216\n949#2:1217\n949#2:1218\n955#2:1219\n949#2:1220\n952#2:1223\n952#2:1234\n952#2:1235\n952#2:1240\n952#2:1241\n949#2:1242\n955#2:1243\n949#2:1245\n955#2:1246\n949#2:1247\n955#2:1248\n949#2:1250\n955#2:1251\n955#2:1252\n949#2:1261\n955#2:1274\n961#2:1283\n1077#2:1284\n1000#2,2:1285\n996#2,2:1287\n1118#2,6:1289\n1000#2,2:1295\n996#2,2:1297\n1077#2:1299\n961#2:1300\n1077#2:1301\n996#2,2:1302\n1077#2:1304\n1082#2:1305\n961#2:1306\n996#2,2:1307\n1080#2:1309\n1082#2:1310\n1077#2:1311\n1080#2:1312\n1077#2:1313\n1082#2:1314\n1080#2:1316\n1077#2:1318\n1082#2:1320\n1000#2,2:1326\n1082#2:1328\n955#2:1329\n949#2:1330\n949#2:1331\n955#2:1337\n961#2:1338\n1080#2:1340\n1077#2:1342\n1082#2:1344\n1082#2:1346\n996#2,2:1347\n955#2:1353\n961#2:1354\n1080#2:1356\n1077#2:1358\n1082#2:1360\n958#2:1363\n946#2:1364\n961#2:1371\n1080#2:1373\n1077#2:1375\n1082#2:1377\n1077#2:1379\n996#2,2:1380\n955#2:1382\n976#2,2:1383\n968#2,2:1385\n949#2:1387\n961#2:1388\n1080#2:1390\n1077#2:1392\n1082#2:1394\n1409#3,4:1139\n1395#3,4:1146\n1409#3,4:1164\n1395#3,4:1200\n1409#3,4:1207\n1409#3,4:1211\n1395#3,4:1229\n1395#3,4:1236\n1409#3,4:1275\n1409#3,4:1279\n1409#3,4:1322\n1414#3:1332\n1409#3,4:1333\n1395#3,4:1349\n137#4:1145\n1#5:1181\n1#5:1185\n1#5:1187\n1#5:1205\n683#6:1182\n679#7:1186\n679#7:1204\n425#8:1206\n84#9:1244\n84#9:1249\n84#9:1269\n430#10:1362\n*S KotlinDebug\n*F\n+ 1 SlotTableAddresSpace.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableAddressSpace\n*L\n279#1:1173\n279#1:1175\n279#1:1177\n279#1:1179\n366#1:1192,2\n366#1:1195\n366#1:1198\n527#1:1221,2\n527#1:1224,5\n527#1:1233\n599#1:1253,8\n599#1:1262,7\n599#1:1270,4\n717#1:1315\n717#1:1317\n717#1:1319\n717#1:1321\n823#1:1339\n823#1:1341\n823#1:1343\n823#1:1345\n859#1:1355\n859#1:1357\n859#1:1359\n859#1:1361\n379#1:1365,6\n395#1:1372\n395#1:1374\n395#1:1376\n395#1:1378\n852#1:1389\n852#1:1391\n852#1:1393\n852#1:1395\n168#1:1133\n169#1:1134\n170#1:1135\n171#1:1136\n172#1:1137\n173#1:1138\n206#1:1143\n221#1:1144\n229#1:1150\n230#1:1151,2\n231#1:1153\n237#1:1154\n241#1:1155\n241#1:1156,2\n242#1:1158,2\n243#1:1160,2\n244#1:1162,2\n268#1:1168\n268#1:1169\n272#1:1170\n276#1:1171,2\n279#1:1174\n279#1:1176\n279#1:1178\n284#1:1180\n307#1:1183\n310#1:1184\n333#1:1188\n345#1:1189\n357#1:1190\n364#1:1191\n366#1:1194\n366#1:1196\n366#1:1197\n429#1:1199\n485#1:1215\n498#1:1216\n507#1:1217\n510#1:1218\n519#1:1219\n522#1:1220\n527#1:1223\n536#1:1234\n539#1:1235\n536#1:1240\n539#1:1241\n556#1:1242\n559#1:1243\n556#1:1245\n559#1:1246\n581#1:1247\n584#1:1248\n581#1:1250\n584#1:1251\n599#1:1252\n599#1:1261\n603#1:1274\n611#1:1283\n612#1:1284\n623#1:1285,2\n624#1:1287,2\n632#1:1289,6\n637#1:1295,2\n638#1:1297,2\n649#1:1299\n652#1:1300\n653#1:1301\n663#1:1302,2\n668#1:1304\n682#1:1305\n695#1:1306\n697#1:1307,2\n703#1:1309\n704#1:1310\n704#1:1311\n709#1:1312\n710#1:1313\n711#1:1314\n717#1:1316\n717#1:1318\n717#1:1320\n722#1:1326,2\n724#1:1328\n750#1:1329\n758#1:1330\n761#1:1331\n817#1:1337\n821#1:1338\n823#1:1340\n823#1:1342\n823#1:1344\n829#1:1346\n832#1:1347,2\n855#1:1353\n857#1:1354\n859#1:1356\n859#1:1358\n859#1:1360\n377#1:1363\n380#1:1364\n393#1:1371\n395#1:1373\n395#1:1375\n395#1:1377\n402#1:1379\n406#1:1380,2\n410#1:1382\n414#1:1383,2\n416#1:1385,2\n419#1:1387\n852#1:1388\n852#1:1390\n852#1:1392\n852#1:1394\n167#1:1139,4\n221#1:1146,4\n255#1:1164,4\n441#1:1200,4\n452#1:1207,4\n471#1:1211,4\n527#1:1229,4\n541#1:1236,4\n606#1:1275,4\n610#1:1279,4\n721#1:1322,4\n808#1:1332\n808#1:1333,4\n837#1:1349,4\n221#1:1145\n301#1:1185\n323#1:1187\n442#1:1205\n301#1:1182\n323#1:1186\n442#1:1204\n452#1:1206\n563#1:1244\n588#1:1249\n599#1:1269\n865#1:1362\n*E\n"})
public final class t {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f30176k = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private int[] f30179a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private Object[] f30180b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private x1 f30181c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f30182d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f30183e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f30184f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private a2<k> f30185g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.m
    private r2<k, m> f30186h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.m
    private a2<b2> f30187i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    public static final a f30175j = new a();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private static final int[] f30177l = s.C(6);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    private static final Object[] f30178m = s.D(0);

    /* JADX INFO: compiled from: SlotTableAddresSpace.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u001c\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/t$a;", "", "<init>", "()V", "", "EmptyGroupData", "[I", "", "EmptySlotData", "[Ljava/lang/Object;", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public t(@qd.l int[] iArr, @qd.l Object[] objArr) {
        this.f30179a = iArr;
        this.f30180b = objArr;
        this.f30183e = objArr.length;
        this.f30185g = r0.j();
    }

    private final void E(int i10) {
        k kVar;
        k kVar2;
        m mVar;
        r2<k, m> r2Var = this.f30186h;
        if (r2Var == null || (kVar = (k) this.f30185g.n(i10)) == null || (kVar2 = (k) this.f30185g.n(this.f30179a[i10 + 2])) == null || (mVar = (m) r2Var.p(kVar2)) == null) {
            return;
        }
        mVar.l(kVar);
    }

    private final int N(int i10, int i11, int i12) {
        int i13 = i10 >> 4;
        if (i12 == 0) {
            if (i10 != -1) {
                n(i13, i11);
            }
            return -1;
        }
        int i14 = i11 - i12;
        int i15 = i13 + i12;
        if (i14 > 0) {
            n(i15, i14);
        }
        if (i12 > 15) {
            q().k0(i13, i12);
        }
        return s.F(i13, i12);
    }

    private final int O(int i10, int i11, int i12) {
        int i13 = i10 + 5;
        int iN = N(this.f30179a[i13], i11, i12);
        this.f30179a[i13] = iN;
        return iN;
    }

    public static void W(t tVar, int i10, boolean z10, Function1 function1, int i11, Object obj) {
        int i12;
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if (i10 < 0) {
            return;
        }
        a3 a3Var = new a3();
        int[] iArr = tVar.f30179a;
        int iJ = i10;
        while (true) {
            function1.invoke(Integer.valueOf(iJ));
            if ((iJ != i10 || z10) && (i12 = iArr[iJ + 1]) >= 0) {
                a3Var.l(i12);
            }
            iJ = iArr[iJ + 3];
            if (iJ < 0) {
                if (a3Var.f29555b == 0) {
                    return;
                } else {
                    iJ = a3Var.j();
                }
            }
        }
    }

    public static void Y(t tVar, int i10, boolean z10, Function1 function1, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            z10 = true;
        }
        int[] iArr = tVar.f30179a;
        int i12 = !z10 ? iArr[i10 + 2] : i10;
        while (i12 > 0) {
            i12 = iArr[l0.a(i12, function1, i12, 2)];
        }
        if (i12 != 0) {
            return;
        }
        t3.a("Traversing parent of group not in the slot table: ", i10);
    }

    public static void a0(t tVar, int i10, boolean z10, Function1 function1, int i11, Object obj) {
        int i12;
        if ((i11 & 2) != 0) {
            z10 = false;
        }
        if (i10 < 0) {
            return;
        }
        a3 a3Var = new a3();
        int[] iArr = tVar.f30179a;
        int iJ = i10;
        while (true) {
            boolean zBooleanValue = ((Boolean) function1.invoke(Integer.valueOf(iJ))).booleanValue();
            if ((iJ != i10 || z10) && (i12 = iArr[iJ + 1]) >= 0) {
                a3Var.l(i12);
            }
            iJ = iArr[iJ + 3];
            if (!zBooleanValue || iJ < 0) {
                if (a3Var.f29555b == 0) {
                    return;
                } else {
                    iJ = a3Var.j();
                }
            }
        }
    }

    private final int d(int i10) {
        int i11 = this.f30182d;
        int i12 = i11 + i10;
        if (i12 <= this.f30183e) {
            this.f30182d = i12;
            if (i10 > 15) {
                q().k0(i11, i10);
            }
            ArraysKt.M1(this.f30180b, androidx.compose.runtime.h0.f30440a.a(), i11, i12);
            return s.F(i11, i10);
        }
        f(i10);
        int i13 = this.f30182d;
        int i14 = i13 + i10;
        if (i14 > this.f30183e) {
            throw o0.a("compactAndMaybeGrow did not grow enough");
        }
        this.f30182d = i14;
        if (i10 > 15) {
            q().k0(i13, i10);
        }
        ArraysKt.M1(this.f30180b, androidx.compose.runtime.h0.f30440a.a(), i13, i14);
        return s.F(i13, i10);
    }

    private final void f(int i10) {
        Object[] objArrD;
        Object[] objArr = this.f30180b;
        int length = objArr.length;
        int length2 = objArr.length - ((this.f30183e - this.f30182d) + this.f30184f);
        int iNumberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros((i10 + length2) + (objArr.length >> 5)));
        if (iNumberOfLeadingZeros < length) {
            iNumberOfLeadingZeros = length;
        }
        if (iNumberOfLeadingZeros != length) {
            if (iNumberOfLeadingZeros < 256) {
                iNumberOfLeadingZeros = 256;
            }
            objArrD = s.D(iNumberOfLeadingZeros);
        } else {
            objArrD = objArr;
        }
        x1 x1VarJ = androidx.collection.i0.j();
        int i11 = this.f30179a[3];
        q qVar = new q(objArr, objArrD);
        int i12 = 6;
        int iC = ProgressionUtilKt.c(6, i11 - 1, 6);
        int i13 = 0;
        if (6 <= iC) {
            while (true) {
                int i14 = i12 + 5;
                int i15 = this.f30179a[i14];
                if (i15 != -1) {
                    int iN = (i15 & 15) + 1;
                    int i16 = i15 >> 4;
                    if (iN > 15) {
                        iN = q().n(i16);
                    }
                    qVar.e(i13, i16, i16 + iN);
                    if (iN > 15) {
                        x1VarJ.k0(i13, iN);
                    }
                    this.f30179a[i14] = s.F(i13, iN);
                    i13 += iN;
                }
                if (i12 == iC) {
                    break;
                } else {
                    i12 += 6;
                }
            }
        }
        if (!(i13 == length2)) {
            androidx.compose.runtime.j0.d("Unexpected slot compaction result, computed we had " + length2 + " slots, but copied " + i13 + " slots");
        }
        this.f30180b = qVar.a();
        if (!x1VarJ.y()) {
            x1VarJ = null;
        }
        this.f30181c = x1VarJ;
        this.f30182d = i13;
        this.f30183e = objArrD.length;
        this.f30184f = 0;
    }

    private final void f0(int[] iArr) {
        x1 x1VarJ = androidx.collection.i0.j();
        int length = this.f30180b.length;
        int i10 = 6;
        int iC = ProgressionUtilKt.c(6, iArr[3] - 1, 6);
        if (6 <= iC) {
            while (true) {
                int i11 = iArr[i10 + 5];
                if (i11 != -1) {
                    int iN = (i11 & 15) + 1;
                    int i12 = i11 >> 4;
                    if (iN > 15) {
                        iN = q().n(i12);
                    }
                    if (i12 < 0) {
                        throw new IllegalStateException(("Group " + i10 + " has an invalid slot address").toString());
                    }
                    int i13 = iN + i12;
                    if (i13 > length) {
                        throw new IllegalStateException(("Group " + i10 + " slot range extends beyond the slot size").toString());
                    }
                    while (i12 < i13) {
                        if (x1VarJ.e(i12)) {
                            int iN2 = x1VarJ.n(i12);
                            StringBuilder sbA = o3.a("Group ", i10, " contains a slot address (");
                            androidx.compose.runtime.composer.gapbuffer.changelist.l.a(sbA, g0(this, iArr, i10), ") that overlaps with group ", iN2, "'s address (");
                            sbA.append(g0(this, iArr, iN2));
                            sbA.append(')');
                            throw new IllegalStateException(sbA.toString().toString());
                        }
                        x1VarJ.k0(i12, i10);
                        i12++;
                    }
                }
                if (i10 == iC) {
                    break;
                } else {
                    i10 += 6;
                }
            }
        }
        int length2 = (this.f30180b.length - x1VarJ.f5996e) - (this.f30183e - this.f30182d);
        if (this.f30184f == length2) {
            return;
        }
        throw new IllegalStateException(("Unexpected freeSlotCount, " + this.f30184f + ", expected " + length2).toString());
    }

    private static final String g0(t tVar, int[] iArr, int i10) {
        int i11 = iArr[i10 + 5];
        int iN = (i11 & 15) + 1;
        int i12 = i11 >> 4;
        if (iN > 15) {
            iN = tVar.q().n(i12);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(i12);
        sb2.append(org.objectweb.asm.signature.b.f117578c);
        sb2.append(i12 + iN);
        return sb2.toString();
    }

    private static final int i(t tVar, t tVar2, int i10, int i11) {
        int[] iArr = tVar.f30179a;
        Object[] objArr = tVar.f30180b;
        int i12 = iArr[i11 + 4];
        int i13 = iArr[i11];
        int iJ = s.j(tVar2.f30179a, i13, i10, i12);
        if (iJ < 0) {
            tVar2.u();
            iJ = s.j(tVar2.f30179a, i13, i10, i12);
        }
        tVar2.x(tVar, tVar2.w(tVar, i11, iJ));
        int i14 = iArr[i11 + 5];
        if (i14 != -1) {
            int iN = (i14 & 15) + 1;
            int i15 = i14 >> 4;
            if (iN > 15) {
                iN = tVar.q().n(i15);
            }
            int iD = tVar2.d(iN);
            ArraysKt.B0(objArr, tVar2.f30180b, iD >> 4, i15, iN + i15);
            tVar2.f30179a[iJ + 5] = iD;
        }
        int i16 = iArr[i11 + 3];
        int i17 = -1;
        while (i16 != -1) {
            int i18 = i(tVar, tVar2, iJ, i16);
            if (i17 == -1) {
                tVar2.f30179a[iJ + 3] = i18;
            } else {
                tVar2.f30179a[i17 + 1] = i18;
            }
            i16 = iArr[i16 + 1];
            i17 = i18;
        }
        return iJ;
    }

    private final void k(int i10) {
        int[] iArr = this.f30179a;
        if (i10 + 6 > iArr.length) {
            return;
        }
        int i11 = i10 + 4;
        if ((iArr[i11] & g.f30058e) == 8388607) {
            t3.a("Recursive loop in group structure detected at ", i10);
        }
        k kVar = (k) this.f30185g.n(i10);
        if (kVar != null) {
            kVar.c(-1);
            this.f30185g.e0(i10);
            r2<k, m> r2Var = this.f30186h;
            if (r2Var != null) {
            }
        }
        int i12 = i10 + 5;
        m(iArr[i12]);
        iArr[i12] = -1;
        int i13 = iArr[i10 + 3];
        while (i13 != -1) {
            if (i13 + 6 > iArr.length) {
                return;
            }
            int i14 = iArr[i13 + 1];
            k(i13);
            i13 = i14;
        }
        iArr[i10 + 1] = iArr[1];
        iArr[i10 + 2] = -1;
        iArr[1] = i10;
        iArr[i11] = 8388607;
    }

    private final void m(int i10) {
        if (i10 != -1) {
            int iN = (i10 & 15) + 1;
            int i11 = i10 >> 4;
            if (iN > 15) {
                iN = q().n(i11);
            }
            n(i11, iN);
        }
    }

    private final void n(int i10, int i11) {
        Object[] objArr = this.f30180b;
        int i12 = i10 + i11;
        if (i12 == i10 + 1) {
            objArr[i10] = s.f30174q;
        } else {
            ArraysKt.M1(objArr, s.f30174q, i10, i12);
        }
        this.f30184f += i11;
        if (i11 > 15) {
            q().f0(i10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final x1 q() {
        x1 x1Var = this.f30181c;
        if (x1Var != null) {
            return x1Var;
        }
        x1 x1VarJ = androidx.collection.i0.j();
        this.f30181c = x1VarJ;
        return x1VarJ;
    }

    @m1
    public static /* synthetic */ void t() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void u() {
        int[] iArr = this.f30179a;
        int length = iArr.length;
        int length2 = iArr.length * 2;
        if (length2 < 768) {
            length2 = 768;
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, length2);
        Intrinsics.o(iArrCopyOf, "copyOf(...)");
        this.f30179a = iArrCopyOf;
        s.z(iArrCopyOf, length);
    }

    private final int v(int i10, int i11, int i12) {
        int i13;
        int i14 = this.f30182d;
        int i15 = this.f30183e;
        int i16 = i10 + 5;
        int i17 = this.f30179a[i16] >> 4;
        int i18 = i17 + i11;
        if (i18 == i14 && (i13 = i17 + i12) <= i15) {
            this.f30182d = (i12 - i11) + i14;
            if (i12 > 15) {
                q().k0(i17, i12);
            }
            int iF = s.F(i17, i12);
            Object[] objArr = this.f30180b;
            if (i13 == i18 + 1) {
                objArr[i18] = s.f30174q;
            } else {
                ArraysKt.M1(objArr, s.f30174q, i18, i13);
            }
            this.f30179a[i16] = iF;
            return iF;
        }
        int i19 = i12 - i11;
        Object[] objArr2 = this.f30180b;
        int i20 = i18 + i19;
        if (i20 < objArr2.length) {
            for (int i21 = i18; i21 < i20; i21++) {
                if (objArr2[i21] == s.f30174q) {
                }
            }
            if (i12 > 15) {
                q().k0(i17, i12);
            }
            int iF2 = s.F(i17, i12);
            Object[] objArr3 = this.f30180b;
            int i22 = i17 + i12;
            if (i22 == i18 + 1) {
                objArr3[i18] = s.f30174q;
            } else {
                ArraysKt.M1(objArr3, s.f30174q, i18, i22);
            }
            this.f30179a[i16] = iF2;
            this.f30184f -= i19;
            return iF2;
        }
        int i23 = i12 + 8;
        int iN = N(d(i23), i23, i12);
        int i24 = iN >> 4;
        int i25 = this.f30179a[i16] >> 4;
        if (i24 != i25) {
            Object[] objArr4 = this.f30180b;
            ArraysKt.B0(objArr4, objArr4, i24, i25, i25 + i11);
            n(i25, i11);
        }
        this.f30179a[i16] = iN;
        return iN;
    }

    public final void A(int i10, int i11) {
        a2<b2> a2VarJ = this.f30187i;
        if (a2VarJ == null) {
            a2VarJ = r0.j();
            this.f30187i = a2VarJ;
        }
        Object objN = a2VarJ.n(i10);
        if (objN == null) {
            objN = t0.k();
            a2VarJ.j0(i10, objN);
        }
        ((b2) objN).G(i11);
    }

    public final void B(int i10, int i11) {
        q().k0(i10, i11);
    }

    public final void C(int i10, int i11) {
        m mVar;
        r2<k, m> r2Var = this.f30186h;
        if (r2Var == null) {
            return;
        }
        k kVar = (k) this.f30185g.n(this.f30179a[i10 + 2]);
        if (kVar == null || (mVar = (m) r2Var.p(kVar)) == null) {
            return;
        }
        mVar.g(i11 != -1 ? e(i11) : null, e(i10));
    }

    @qd.l
    public final m D(int i10, @qd.m String str, int i11) {
        r2<k, m> r2VarU = this.f30186h;
        if (r2VarU == null) {
            r2VarU = i3.u();
            this.f30186h = r2VarU;
        }
        k kVarE = e(i10);
        Object objP = r2VarU.p(kVarE);
        Object obj = objP;
        if (objP == null) {
            m mVar = new m(0, str, 0);
            if (str == null) {
                int i12 = this.f30179a[i10 + 3];
                while (i12 != i11 && i12 != -1) {
                    mVar.m(e(i12));
                    i12 = this.f30179a[i12 + 1];
                }
            }
            r2VarU.q0(kVarE, mVar);
            obj = mVar;
        }
        return (m) obj;
    }

    public final long F() {
        int i10 = this.f30182d;
        int i11 = this.f30183e;
        this.f30182d = i11;
        UInt.h(i10);
        return ((((long) i11) & 4294967295L) << 32) | (((long) i10) & 4294967295L);
    }

    public final int G(int i10, int i11) {
        int iN;
        int i12 = this.f30179a[i10 + 5];
        if (i12 == -1 && i11 == 0) {
            return i12;
        }
        if (i12 == -1) {
            iN = 0;
        } else {
            int i13 = (i12 & 15) + 1;
            iN = i13 > 15 ? q().n(i12 >> 4) : i13;
        }
        return H(i10, iN, i11);
    }

    public final int H(int i10, int i11, int i12) {
        return i12 == i11 ? this.f30179a[i10 + 5] : i12 > i11 ? v(i10, i11, i12) : O(i10, i11, i12);
    }

    public final void I(int i10, int i11) {
        if (i11 == this.f30183e) {
            this.f30182d = i10;
        }
    }

    public final void J(@qd.m a2<b2> a2Var) {
        this.f30187i = a2Var;
    }

    public final void K(@qd.l int[] iArr) {
        this.f30179a = iArr;
    }

    public final void L(@qd.l Object[] objArr) {
        this.f30180b = objArr;
    }

    public final void M(@qd.m r2<k, m> r2Var) {
        this.f30186h = r2Var;
    }

    public final <R> R P(int i10, @qd.l Function2<? super Integer, ? super Integer, ? extends R> function2) {
        int iN = (i10 & 15) + 1;
        int i11 = i10 >> 4;
        if (iN > 15) {
            iN = q().n(i11);
        }
        return function2.invoke(Integer.valueOf(i11), Integer.valueOf(iN));
    }

    public final int Q(int i10) {
        if (i10 == -1) {
            return 0;
        }
        int i11 = (i10 & 15) + 1;
        return i11 > 15 ? q().n(i10 >> 4) : i11;
    }

    @qd.m
    public final m R(int i10) {
        k kVar;
        r2<k, m> r2Var = this.f30186h;
        if (r2Var == null || (kVar = (k) this.f30185g.n(i10)) == null) {
            return null;
        }
        return (m) r2Var.p(kVar);
    }

    @qd.l
    public final String S() {
        StringBuilder sb2 = new StringBuilder("SlotTableAddressSpace:\n  Group size: ");
        int[] iArr = this.f30179a;
        sb2.append(iArr.length);
        sb2.append("\n  Slots size: ");
        sb2.append(this.f30180b.length);
        sb2.append("\n\n Groups:\n  Unallocated groups: ");
        int length = (iArr.length - iArr[3]) / 6;
        sb2.append(length);
        sb2.append('\n');
        int i10 = 0;
        for (int i11 = iArr[1]; i11 != -1; i11 = iArr[i11 + 1]) {
            i10++;
        }
        sb2.append("  Free groups:        ");
        sb2.append(i10);
        sb2.append("\n  Total free groups:  ");
        int i12 = i10 + length;
        sb2.append(i12);
        sb2.append("\n  Used group%:        ");
        sb2.append(((double) ((iArr.length / 6) - i12)) / ((double) (iArr.length / 6)));
        sb2.append("\n\n Slots:\n  Unallocated slots: ");
        int i13 = this.f30183e - this.f30182d;
        sb2.append(i13);
        sb2.append("\n  Slot used%:    ");
        int length2 = this.f30180b.length;
        sb2.append(((double) ((length2 - this.f30184f) - i13)) / ((double) length2));
        sb2.append('\n');
        return sb2.toString();
    }

    public final void T(int i10, @qd.l Function1<? super Integer, Unit> function1) {
        int iJ;
        if (i10 < 0 || (iJ = this.f30179a[i10 + 3]) < 0) {
            return;
        }
        a3 a3Var = new a3();
        int[] iArr = this.f30179a;
        while (true) {
            int i11 = iArr[l0.a(iJ, function1, iJ, 1)];
            if (i11 >= 0) {
                a3Var.l(i11);
            }
            iJ = iArr[iJ + 3];
            if (iJ < 0) {
                if (a3Var.f29555b == 0) {
                    return;
                } else {
                    iJ = a3Var.j();
                }
            }
        }
    }

    public final void U(int i10, @qd.l Function1<? super Integer, Unit> function1) {
        int[] iArr = this.f30179a;
        int i11 = iArr[i10 + 3];
        while (i11 > 0) {
            i11 = iArr[l0.a(i11, function1, i11, 1)];
        }
    }

    public final void V(int i10, boolean z10, @qd.l Function1<? super Integer, Unit> function1) {
        int i11;
        if (i10 < 0) {
            return;
        }
        a3 a3Var = new a3();
        int[] iArr = this.f30179a;
        int iJ = i10;
        while (true) {
            function1.invoke(Integer.valueOf(iJ));
            if ((iJ != i10 || z10) && (i11 = iArr[iJ + 1]) >= 0) {
                a3Var.l(i11);
            }
            iJ = iArr[iJ + 3];
            if (iJ < 0) {
                if (a3Var.f29555b == 0) {
                    return;
                } else {
                    iJ = a3Var.j();
                }
            }
        }
    }

    public final void X(int i10, boolean z10, @qd.l Function1<? super Integer, Unit> function1) {
        int[] iArr = this.f30179a;
        int i11 = !z10 ? iArr[i10 + 2] : i10;
        while (i11 > 0) {
            i11 = iArr[l0.a(i11, function1, i11, 2)];
        }
        if (i11 != 0) {
            return;
        }
        t3.a("Traversing parent of group not in the slot table: ", i10);
    }

    public final void Z(int i10, boolean z10, @qd.l Function1<? super Integer, Boolean> function1) {
        int i11;
        if (i10 < 0) {
            return;
        }
        a3 a3Var = new a3();
        int[] iArr = this.f30179a;
        int iJ = i10;
        while (true) {
            boolean zBooleanValue = function1.invoke(Integer.valueOf(iJ)).booleanValue();
            if ((iJ != i10 || z10) && (i11 = iArr[iJ + 1]) >= 0) {
                a3Var.l(i11);
            }
            iJ = iArr[iJ + 3];
            if (!zBooleanValue || iJ < 0) {
                if (a3Var.f29555b == 0) {
                    return;
                } else {
                    iJ = a3Var.j();
                }
            }
        }
    }

    public final void b0(int i10, @qd.l Function1<? super Integer, Unit> function1) {
        int[] iArr = this.f30179a;
        int i11 = iArr[i10 + 2];
        while (i11 > 0) {
            i11 = iArr[l0.a(i11, function1, i11, 2)];
        }
        if (i11 != 0) {
            return;
        }
        t3.a("Traversing parent of group not in the slot table: ", i10);
    }

    public final int c(int i10, int i11, int i12) {
        int iJ = s.j(this.f30179a, i10, i11, i12);
        if (iJ >= 0) {
            return iJ;
        }
        u();
        return s.j(this.f30179a, i10, i11, i12);
    }

    public final void c0(int i10, @qd.l Function1<? super Integer, Unit> function1) {
        int[] iArr = this.f30179a;
        while (i10 >= 0) {
            i10 = iArr[l0.a(i10, function1, i10, 1)];
        }
    }

    public final void d0(int i10, @qd.l Function1<? super Integer, Unit> function1) {
        int[] iArr = this.f30179a;
        int i11 = iArr[i10 + 1];
        while (i11 >= 0) {
            i11 = iArr[l0.a(i11, function1, i11, 1)];
        }
    }

    @qd.l
    public final k e(int i10) {
        if (i10 == -1) {
            return l.e();
        }
        if (i10 == 0) {
            return l.d();
        }
        if (!(i10 >= 0)) {
            t3.a("Invalid anchor address ", i10);
        }
        a2<k> a2Var = this.f30185g;
        Object objN = a2Var.n(i10);
        if (objN == null) {
            objN = new k(i10);
            a2Var.j0(i10, objN);
        }
        return (k) objN;
    }

    public final void e0() {
        s.H(this.f30179a);
        f0(this.f30179a);
    }

    public final boolean g(int i10) {
        return i10 > 0 && i10 < this.f30179a[3];
    }

    public final int h(@qd.l t tVar, int i10) {
        return i(tVar, this, -1, i10);
    }

    public final int h0(int i10, int i11, @qd.m Object obj) {
        int iD;
        int[] iArr = this.f30179a;
        int i12 = i10 + 5;
        int iV = iArr[i12];
        if (iV == -1) {
            iD = d(i11 + 1);
            iArr[i12] = iD;
        } else {
            int iN = (iV & 15) + 1;
            int i13 = iV >> 4;
            if (iN > 15) {
                iN = q().n(i13);
            }
            if (i11 >= iN) {
                iV = v(i10, iN, i11 + 1);
            }
            iD = iV;
        }
        this.f30180b[(iD >> 4) + i11] = obj;
        return iD;
    }

    public final int j(int i10, int i11) {
        int[] iArr = this.f30179a;
        int i12 = 0;
        while (i10 != i11 && i10 >= 0) {
            i12++;
            i10 = iArr[i10 + 2];
        }
        return i12;
    }

    public final void l(int i10) {
        E(i10);
        k(i10);
    }

    @qd.m
    public final a2<b2> o() {
        return this.f30187i;
    }

    @qd.l
    public final int[] p() {
        return this.f30179a;
    }

    @qd.l
    public final Object[] r() {
        return this.f30180b;
    }

    @qd.m
    public final r2<k, m> s() {
        return this.f30186h;
    }

    @qd.m
    public final k w(@qd.l t tVar, int i10, int i11) {
        this.f30185g.e(i11);
        k kVar = (k) tVar.f30185g.e0(i10);
        if (kVar == null) {
            return null;
        }
        kVar.c(i11);
        this.f30185g.j0(i11, kVar);
        return kVar;
    }

    public final void x(@qd.l t tVar, @qd.m k kVar) {
        r2<k, m> r2Var;
        m mVar;
        if (kVar == null || (r2Var = tVar.f30186h) == null || (mVar = (m) r2Var.p(kVar)) == null) {
            return;
        }
        r2<k, m> r2VarU = this.f30186h;
        if (r2VarU == null) {
            r2VarU = i3.u();
            this.f30186h = r2VarU;
        } else {
            r2VarU.f(kVar);
        }
        r2VarU.q0(kVar, mVar);
        r2Var.l0(kVar);
    }

    public final boolean y(@qd.l k kVar) {
        return this.f30185g.n(kVar.b()) == kVar;
    }

    @qd.m
    public final Object z(int i10, int i11) {
        return this.f30180b[(this.f30179a[i10 + 5] >> 4) + i11];
    }

    public t(@androidx.annotation.g0(from = 1) int i10, @androidx.annotation.g0(from = 0) int i11) {
        this(s.C(i10), s.D(i11));
    }

    public t() {
        this(f30177l, f30178m);
        int[] iArr = this.f30179a;
        if (iArr[0] == 0 && iArr[1] == -1 && iArr[2] == 0 && iArr[3] == 6 && iArr[4] == 0) {
            int i10 = iArr[5];
        }
    }
}