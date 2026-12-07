package androidx.compose.runtime.composer.linkbuffer.changelist;

import androidx.compose.runtime.c9;
import androidx.compose.runtime.composer.linkbuffer.e0;
import androidx.compose.runtime.composer.linkbuffer.r;
import androidx.compose.runtime.g7;
import androidx.compose.runtime.internal.m0;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.j1;
import androidx.compose.runtime.l0;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.u3;
import androidx.compose.runtime.u4;
import androidx.compose.runtime.v4;
import androidx.compose.runtime.y3;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ComposerChangeListWriter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000Ð\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0002¢\u0006\u0004\b\f\u0010\nJ&\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0082\b¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0013\u0010\nJ\u001f\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J'\u0010\u001c\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001e\u0010\nJ\r\u0010\u001f\u001a\u00020\b¢\u0006\u0004\b\u001f\u0010\nJ#\u0010%\u001a\u00020\b2\n\u0010\"\u001a\u00060 j\u0002`!2\b\b\u0002\u0010$\u001a\u00020#¢\u0006\u0004\b%\u0010&J\u001e\u0010'\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0086\b¢\u0006\u0004\b'\u0010(J*\u0010*\u001a\u00020\b2\n\u0010)\u001a\u00060 j\u0002`!2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0086\b¢\u0006\u0004\b*\u0010+J&\u0010-\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0086\b¢\u0006\u0004\b-\u0010.J\u001e\u0010/\u001a\u00020\b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000fH\u0086\b¢\u0006\u0004\b/\u0010(J\u0015\u00102\u001a\u00020\b2\u0006\u00101\u001a\u000200¢\u0006\u0004\b2\u00103J\u0015\u00106\u001a\u00020\b2\u0006\u00105\u001a\u000204¢\u0006\u0004\b6\u00107J\u0015\u00108\u001a\u00020\b2\u0006\u00105\u001a\u000204¢\u0006\u0004\b8\u00107J\u0015\u00109\u001a\u00020\b2\u0006\u00105\u001a\u000204¢\u0006\u0004\b9\u00107J\u001d\u0010>\u001a\u00020\b2\u0006\u0010;\u001a\u00020:2\u0006\u0010=\u001a\u00020<¢\u0006\u0004\b>\u0010?J\u001f\u0010A\u001a\u00020\b2\u0006\u0010@\u001a\u00020\u00142\b\u00101\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bA\u0010BJ\u0017\u0010C\u001a\u00020\b2\b\u00101\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bC\u0010DJ!\u0010G\u001a\u00020\b2\n\u0010F\u001a\u00060\u0014j\u0002`E2\u0006\u0010\u001b\u001a\u00020\u0014¢\u0006\u0004\bG\u0010\u0018J\r\u0010H\u001a\u00020\b¢\u0006\u0004\bH\u0010\nJ\u0017\u0010J\u001a\u00020\b2\b\u0010I\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bJ\u0010DJ\r\u0010K\u001a\u00020\b¢\u0006\u0004\bK\u0010\nJ!\u0010O\u001a\u00020\b2\u0006\u0010M\u001a\u00020L2\n\u0010N\u001a\u00060 j\u0002`!¢\u0006\u0004\bO\u0010PJ)\u0010S\u001a\u00020\b2\u0006\u0010M\u001a\u00020L2\n\u0010N\u001a\u00060 j\u0002`!2\u0006\u0010R\u001a\u00020Q¢\u0006\u0004\bS\u0010TJ\u0015\u0010V\u001a\u00020\b2\u0006\u0010U\u001a\u00020\u0014¢\u0006\u0004\bV\u0010WJ)\u0010\\\u001a\u00020\b2\u0012\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020Y\u0012\u0004\u0012\u00020\b0X2\u0006\u0010[\u001a\u00020Y¢\u0006\u0004\b\\\u0010]J\u0017\u0010_\u001a\u00020\b2\b\u0010^\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b_\u0010DJ@\u0010c\u001a\u00020\b\"\u0004\b\u0000\u0010%\"\u0004\b\u0001\u0010`2\u0006\u00101\u001a\u00028\u00012\u001d\u0010\u0010\u001a\u0019\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\b0a¢\u0006\u0002\bb¢\u0006\u0004\bc\u0010dJ\u001d\u0010e\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0014¢\u0006\u0004\be\u0010\u0018J%\u0010h\u001a\u00020\b2\u0006\u0010f\u001a\u00020\u00142\u0006\u0010g\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u0014¢\u0006\u0004\bh\u0010\u001dJ\r\u0010i\u001a\u00020\b¢\u0006\u0004\bi\u0010\nJ!\u0010k\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\n\u0010j\u001a\u00060\u0014j\u0002`E¢\u0006\u0004\bk\u0010\u0018J\r\u0010l\u001a\u00020\b¢\u0006\u0004\bl\u0010\nJ\u0017\u0010m\u001a\u00020\b2\b\u0010^\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bm\u0010DJ\u001b\u0010o\u001a\u00020\b2\f\u0010n\u001a\b\u0012\u0004\u0012\u00020\b0\u000f¢\u0006\u0004\bo\u0010(J!\u0010r\u001a\u00020\b2\u0006\u0010q\u001a\u00020p2\n\u0010\"\u001a\u00060 j\u0002`!¢\u0006\u0004\br\u0010sJ%\u0010w\u001a\u00020\b2\u000e\u0010u\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010t2\u0006\u0010v\u001a\u00020p¢\u0006\u0004\bw\u0010xJ/\u0010~\u001a\u00020\b2\b\u0010z\u001a\u0004\u0018\u00010y2\u0006\u0010|\u001a\u00020{2\u0006\u0010\u001a\u001a\u00020}2\u0006\u0010\u0019\u001a\u00020}¢\u0006\u0004\b~\u0010\u007fJ*\u0010\u0082\u0001\u001a\u00020\b2\u0007\u0010[\u001a\u00030\u0080\u00012\u0006\u0010|\u001a\u00020{2\u0007\u0010\u0081\u0001\u001a\u00020}¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u000f\u0010\u0084\u0001\u001a\u00020\b¢\u0006\u0005\b\u0084\u0001\u0010\nJ\u001a\u0010\u0085\u0001\u001a\u00020\b2\b\u0010z\u001a\u0004\u0018\u00010y¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J%\u0010\u0088\u0001\u001a\u00020\b2\u0007\u0010\u0087\u0001\u001a\u00020\u00042\n\b\u0002\u0010v\u001a\u0004\u0018\u00010p¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u000f\u0010\u008a\u0001\u001a\u00020\b¢\u0006\u0005\b\u008a\u0001\u0010\nJ\u000f\u0010\u008b\u0001\u001a\u00020\b¢\u0006\u0005\b\u008b\u0001\u0010\nJ\u000f\u0010\u008c\u0001\u001a\u00020\b¢\u0006\u0005\b\u008c\u0001\u0010\nR\u0016\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R(\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R'\u0010\u0099\u0001\u001a\u00020#8\u0006@\u0006X\u0086\u000e¢\u0006\u0016\n\u0004\bC\u0010\u001f\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001\"\u0006\b\u0097\u0001\u0010\u0098\u0001R\u0017\u0010\u009a\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010\u001cR\u001f\u0010\u009d\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u009b\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b~\u0010\u009c\u0001R\u0018\u0010\u009e\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u008c\u0001\u0010\u001cR\u0017\u0010\u009f\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010\u001cR\u0018\u0010 \u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010\u001cR\u0017\u0010¡\u0001\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010\u001cR(\u0010¦\u0001\u001a\u00020\r8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\b\u0084\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0005\b`\u0010¥\u0001R\u001b\u0010§\u0001\u001a\u00060 j\u0002`!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010\u0013R\u0018\u0010«\u0001\u001a\u00030¨\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b©\u0001\u0010ª\u0001R\u0014\u0010\u00ad\u0001\u001a\u00020#8F¢\u0006\b\u001a\u0006\b¬\u0001\u0010\u0096\u0001¨\u0006®\u0001"}, d2 = {"Landroidx/compose/runtime/composer/linkbuffer/changelist/c;", "", "Landroidx/compose/runtime/u3;", "composer", "Landroidx/compose/runtime/composer/linkbuffer/changelist/a;", "changeList", "<init>", "(Landroidx/compose/runtime/u3;Landroidx/compose/runtime/composer/linkbuffer/changelist/a;)V", "", "E", "()V", "G", "H", "Landroidx/compose/runtime/composer/linkbuffer/changelist/d;", "newMode", "Lkotlin/Function0;", "block", "t", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/d;Lkotlin/jvm/functions/Function0;)V", "J", "", "nodeIndex", "removeCount", "K", "(II)V", "to", "from", "count", "I", "(III)V", "F", "Z", "", "Landroidx/compose/runtime/composer/linkbuffer/GroupHandle;", "handle", "", "resetRelativeAddressing", "T", "(JZ)V", "s", "(Lkotlin/jvm/functions/Function0;)V", "relativeStart", "u", "(JLkotlin/jvm/functions/Function0;)V", "newChangeList", "g0", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/a;Lkotlin/jvm/functions/Function0;)V", "h0", "Landroidx/compose/runtime/g7;", "value", "M", "(Landroidx/compose/runtime/g7;)V", "Landroidx/compose/runtime/m6;", "scope", "N", "(Landroidx/compose/runtime/m6;)V", "a0", "m", "Landroidx/compose/runtime/y3;", "holder", "Landroidx/compose/runtime/composer/linkbuffer/k;", "after", "d0", "(Landroidx/compose/runtime/y3;Landroidx/compose/runtime/composer/linkbuffer/k;)V", "slotIndex", "e0", "(ILjava/lang/Object;)V", "c", "(Ljava/lang/Object;)V", "Landroidx/compose/runtime/composer/linkbuffer/GroupAddress;", "firstTailGroupToRemove", "Q", "R", "data", "b0", "O", "Landroidx/compose/runtime/composer/linkbuffer/r;", "sourceTable", "source", "x", "(Landroidx/compose/runtime/composer/linkbuffer/r;J)V", "Landroidx/compose/runtime/composer/linkbuffer/changelist/e;", "fixups", "y", "(Landroidx/compose/runtime/composer/linkbuffer/r;JLandroidx/compose/runtime/composer/linkbuffer/changelist/e;)V", "offset", "B", "(I)V", "Lkotlin/Function1;", "Landroidx/compose/runtime/l0;", "action", "composition", "i", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/l0;)V", "node", "f0", "V", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "c0", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "P", "fromNodeIndex", "toNodeIndex", "C", "k", "group", "l", "D", "A", "effect", "Y", "Landroidx/compose/runtime/internal/m0;", "effectiveNodeIndexOut", "g", "(Landroidx/compose/runtime/internal/m0;J)V", "", "nodes", "effectiveNodeIndex", "d", "(Ljava/util/List;Landroidx/compose/runtime/internal/m0;)V", "Landroidx/compose/runtime/u4;", "resolvedState", "Landroidx/compose/runtime/m0;", "parentContext", "Landroidx/compose/runtime/v4;", "e", "(Landroidx/compose/runtime/u4;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/v4;Landroidx/compose/runtime/v4;)V", "Landroidx/compose/runtime/j1;", "reference", "L", "(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/v4;)V", "j", "h", "(Landroidx/compose/runtime/u4;)V", "other", "v", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/a;Landroidx/compose/runtime/internal/m0;)V", "n", "S", "f", "a", "Landroidx/compose/runtime/u3;", "b", "Landroidx/compose/runtime/composer/linkbuffer/changelist/a;", "p", "()Landroidx/compose/runtime/composer/linkbuffer/changelist/a;", "W", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/a;)V", "q", "()Z", "X", "(Z)V", "implicitRootStart", "pendingUps", "Landroidx/compose/runtime/c9;", "Ljava/util/ArrayList;", "pendingDownNodes", "removeFromNodeIndex", "moveFromNodeIndex", "moveToNodeIndex", "moveCount", "Landroidx/compose/runtime/composer/linkbuffer/changelist/d;", "o", "()Landroidx/compose/runtime/composer/linkbuffer/changelist/d;", "(Landroidx/compose/runtime/composer/linkbuffer/changelist/d;)V", "addressMode", "editorCurrentPosition", "Landroidx/compose/runtime/composer/linkbuffer/e0;", "r", "()Landroidx/compose/runtime/composer/linkbuffer/e0;", "reader", "z", "isInAnchorMode", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nComposerChangeListWriter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposerChangeListWriter.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/ComposerChangeListWriter\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 GroupFlags.kt\nandroidx/compose/runtime/composer/linkbuffer/GroupFlagsKt\n+ 4 SlotTableBuilder.kt\nandroidx/compose/runtime/composer/linkbuffer/SlotTableBuilderKt\n*L\n1#1,474:1\n176#1,16:479\n176#1,16:495\n1395#2,4:475\n1395#2,4:511\n1395#2,4:515\n1395#2,4:519\n114#3:523\n124#3:525\n529#4:524\n*S KotlinDebug\n*F\n+ 1 ComposerChangeListWriter.kt\nandroidx/compose/runtime/composer/linkbuffer/changelist/ComposerChangeListWriter\n*L\n167#1:479,16\n172#1:495,16\n143#1:475,4\n272#1:511,4\n280#1:515,4\n288#1:519,4\n344#1:523\n344#1:525\n344#1:524\n*E\n"})
public final class c {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f29887l = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final u3 f29888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private androidx.compose.runtime.composer.linkbuffer.changelist.a f29889b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f29891d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f29890c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private final ArrayList<Object> f29892e = c9.d(null, 1, null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f29893f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f29894g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f29895h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f29896i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private d f29897j = d.AbsoluteAddressing;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f29898k = -1;

    /* JADX INFO: compiled from: ComposerChangeListWriter.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29899a;

        static {
            int[] iArr = new int[d.values().length];
            try {
                iArr[d.AbsoluteAddressing.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[d.AnchorAddressing.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[d.RelativeAddressing.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f29899a = iArr;
        }
    }

    public c(@qd.l u3 u3Var, @qd.l androidx.compose.runtime.composer.linkbuffer.changelist.a aVar) {
        this.f29888a = u3Var;
        this.f29889b = aVar;
    }

    private final void E() {
        F();
    }

    private final void F() {
        int i10 = this.f29891d;
        if (i10 > 0) {
            this.f29889b.S(i10);
            this.f29891d = 0;
        }
        if (c9.j(this.f29892e)) {
            this.f29889b.q(c9.o(this.f29892e));
            this.f29892e.clear();
        }
    }

    private final void G() {
        long jQ = this.f29888a.A1().Q();
        if (this.f29898k != jQ) {
            U(this, jQ, false, 2, null);
        }
    }

    private final void H() {
        U(this, this.f29888a.A1().Q(), false, 2, null);
    }

    private final void I(int i10, int i11, int i12) {
        F();
        this.f29889b.z(i10, i11, i12);
    }

    private final void J() {
        int i10 = this.f29896i;
        if (i10 > 0) {
            int i11 = this.f29893f;
            if (i11 >= 0) {
                K(i11, i10);
                this.f29893f = -1;
            } else {
                I(this.f29895h, this.f29894g, i10);
                this.f29895h = -1;
                this.f29894g = -1;
            }
            this.f29896i = 0;
        }
    }

    private final void K(int i10, int i11) {
        F();
        this.f29889b.E(i10, i11);
    }

    public static /* synthetic */ void U(c cVar, long j10, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        cVar.T(j10, z10);
    }

    private final e0 r() {
        return this.f29888a.A1();
    }

    private final void t(d dVar, Function0<Unit> function0) {
        d dVar2 = this.f29897j;
        long j10 = this.f29898k;
        this.f29897j = dVar;
        try {
            function0.invoke();
        } finally {
            this.f29897j = dVar2;
            if (dVar2 != d.RelativeAddressing) {
                j10 = -1;
            }
            this.f29898k = j10;
        }
    }

    public static /* synthetic */ void w(c cVar, androidx.compose.runtime.composer.linkbuffer.changelist.a aVar, m0 m0Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            m0Var = null;
        }
        cVar.v(aVar, m0Var);
    }

    public final void A(@qd.m Object obj) {
        J();
        this.f29892e.add(obj);
    }

    public final void B(int i10) {
        if (!(i10 >= 0)) {
            j0.d("Offset must not be negative");
        }
        H();
        this.f29889b.y(i10);
        this.f29898k = -1L;
    }

    public final void C(int i10, int i11, int i12) {
        if (i12 > 0) {
            int i13 = this.f29896i;
            if (i13 > 0 && this.f29894g == i10 && this.f29895h == i11) {
                this.f29896i = i13 + i12;
                return;
            }
            J();
            this.f29895h = i11;
            this.f29894g = i10;
            this.f29896i = i12;
        }
    }

    public final void D() {
        J();
        if (c9.j(this.f29892e)) {
            c9.m(this.f29892e);
        } else {
            this.f29891d++;
        }
    }

    public final void L(@qd.l j1 j1Var, @qd.l androidx.compose.runtime.m0 m0Var, @qd.l v4 v4Var) {
        this.f29889b.A(j1Var, m0Var, v4Var);
        this.f29898k = -1L;
    }

    public final void M(@qd.l g7 g7Var) {
        G();
        this.f29889b.B(g7Var);
    }

    public final void N(@qd.l m6 m6Var) {
        this.f29889b.C(m6Var);
    }

    public final void O() {
        G();
        this.f29889b.D();
    }

    public final void P(int i10, int i11) {
        if (i11 > 0) {
            if (this.f29893f == i10) {
                this.f29896i += i11;
                return;
            }
            J();
            this.f29893f = i10;
            this.f29896i = i11;
        }
    }

    public final void Q(int i10, int i11) {
        if (i10 >= 0 || i11 > 0) {
            G();
            this.f29889b.F(i10, i11);
        }
    }

    public final void R() {
        this.f29889b.G();
        this.f29898k = -1L;
    }

    public final void S() {
        this.f29890c = true;
        this.f29891d = 0;
        this.f29892e.clear();
        this.f29893f = -1;
        this.f29894g = -1;
        this.f29895h = -1;
        this.f29896i = -1;
        this.f29898k = -1L;
    }

    public final void T(long j10, boolean z10) {
        int i10 = a.f29899a[this.f29897j.ordinal()];
        if (i10 == 1) {
            this.f29889b.I(j10);
        } else if (i10 == 2) {
            this.f29889b.H(this.f29888a.A1().L().q0(), j10);
        } else {
            if (i10 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            int i11 = (int) j10;
            int iE0 = i11 == -1 ? (int) (j10 >>> 32) : this.f29888a.A1().e0(i11);
            if (!(iE0 == ((int) this.f29898k))) {
                j0.d("Relative addressing only supports navigating to a child of the current group");
            }
            this.f29889b.L();
            int iJ = this.f29888a.A1().j(iE0);
            while (iJ != i11) {
                this.f29889b.K();
                iJ = this.f29888a.A1().a0(iJ);
            }
            if (z10) {
                this.f29897j = d.AbsoluteAddressing;
            }
        }
        this.f29898k = j10;
    }

    public final void V(@qd.l d dVar) {
        this.f29897j = dVar;
    }

    public final void W(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.a aVar) {
        this.f29889b = aVar;
    }

    public final void X(boolean z10) {
        this.f29890c = z10;
    }

    public final void Y(@qd.l Function0<Unit> function0) {
        this.f29889b.J(function0);
    }

    public final void Z() {
        this.f29892e.clear();
        this.f29891d = 0;
        this.f29893f = -1;
        this.f29894g = -1;
        this.f29895h = -1;
        this.f29897j = d.AbsoluteAddressing;
        this.f29898k = -1L;
    }

    public final void a0(@qd.l m6 m6Var) {
        this.f29889b.M(m6Var);
    }

    public final void b0(@qd.m Object obj) {
        G();
        this.f29889b.N(obj);
    }

    public final void c(@qd.m Object obj) {
        G();
        this.f29889b.j(obj);
    }

    public final <T, V> void c0(V v10, @qd.l Function2<? super T, ? super V, Unit> function2) {
        F();
        this.f29889b.O(v10, function2);
    }

    public final void d(@qd.l List<? extends Object> list, @qd.l m0 m0Var) {
        this.f29889b.l(list, m0Var);
    }

    public final void d0(@qd.l y3 y3Var, @qd.l androidx.compose.runtime.composer.linkbuffer.k kVar) {
        if (Intrinsics.g(y3Var.c(), kVar)) {
            return;
        }
        this.f29889b.Q(y3Var, kVar);
    }

    public final void e(@qd.m u4 u4Var, @qd.l androidx.compose.runtime.m0 m0Var, @qd.l v4 v4Var, @qd.l v4 v4Var2) {
        this.f29889b.m(u4Var, m0Var, v4Var, v4Var2);
    }

    public final void e0(int i10, @qd.m Object obj) {
        G();
        this.f29889b.P(i10, obj);
    }

    public final void f() {
        G();
        this.f29889b.n();
    }

    public final void f0(@qd.m Object obj) {
        F();
        this.f29889b.T(obj);
    }

    public final void g(@qd.l m0 m0Var, long j10) {
        F();
        this.f29889b.o(m0Var, j10);
        this.f29898k = j10;
    }

    public final void g0(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.a aVar, @qd.l Function0<Unit> function0) {
        androidx.compose.runtime.composer.linkbuffer.changelist.a aVar2 = this.f29889b;
        try {
            this.f29889b = aVar;
            function0.invoke();
        } finally {
            this.f29889b = aVar2;
        }
    }

    public final void h(@qd.m u4 u4Var) {
        if (u4Var != null) {
            this.f29889b.p(u4Var);
        }
    }

    public final void h0(@qd.l Function0<Unit> function0) {
        boolean z10 = this.f29890c;
        try {
            this.f29890c = false;
            function0.invoke();
        } finally {
            this.f29890c = z10;
        }
    }

    public final void i(@qd.l Function1<? super l0, Unit> function1, @qd.l l0 l0Var) {
        this.f29889b.r(function1, l0Var);
    }

    public final void j() {
        this.f29889b.s();
        this.f29891d = 0;
    }

    public final void k() {
        J();
    }

    public final void l(int i10, int i11) {
        J();
        F();
        int iK = this.f29888a.A1().k(i11);
        P(i10, (iK & 8388608) == 8388608 ? 1 : iK & androidx.compose.runtime.composer.linkbuffer.g.f30058e);
    }

    public final void m(@qd.l m6 m6Var) {
        this.f29889b.t(m6Var);
    }

    public final void n() {
        F();
        this.f29889b.k();
        this.f29898k = -1L;
    }

    @qd.l
    public final d o() {
        return this.f29897j;
    }

    @qd.l
    public final androidx.compose.runtime.composer.linkbuffer.changelist.a p() {
        return this.f29889b;
    }

    public final boolean q() {
        return this.f29890c;
    }

    public final void s(@qd.l Function0<Unit> function0) {
        this.f29898k = -1L;
        d dVar = d.AnchorAddressing;
        d dVar2 = this.f29897j;
        this.f29897j = dVar;
        try {
            function0.invoke();
        } finally {
            this.f29897j = dVar2;
            d dVar3 = d.RelativeAddressing;
            this.f29898k = -1L;
        }
    }

    public final void u(long j10, @qd.l Function0<Unit> function0) {
        this.f29898k = j10;
        d dVar = d.RelativeAddressing;
        d dVar2 = this.f29897j;
        this.f29897j = dVar;
        try {
            function0.invoke();
            this.f29897j = dVar2;
            if (dVar2 != dVar) {
                j10 = -1;
            }
            this.f29898k = j10;
        } catch (Throwable th) {
            this.f29897j = dVar2;
            if (dVar2 != d.RelativeAddressing) {
                j10 = -1;
            }
            this.f29898k = j10;
            throw th;
        }
    }

    public final void v(@qd.l androidx.compose.runtime.composer.linkbuffer.changelist.a aVar, @qd.m m0 m0Var) {
        this.f29889b.u(aVar, m0Var);
    }

    public final void x(@qd.l r rVar, long j10) {
        if (!(j10 != -1)) {
            j0.d("Tried moving from an unspecified position");
        }
        F();
        G();
        J();
        this.f29889b.w(rVar, j10);
    }

    public final void y(@qd.l r rVar, long j10, @qd.l e eVar) {
        if (!(j10 != -1)) {
            j0.d("Tried moving from an unspecified position");
        }
        F();
        G();
        J();
        this.f29889b.x(rVar, j10, eVar);
    }

    public final boolean z() {
        return this.f29897j == d.AnchorAddressing;
    }
}