package androidx.compose.runtime.composer.gapbuffer.changelist;

import androidx.compose.runtime.a3;
import androidx.compose.runtime.c9;
import androidx.compose.runtime.g7;
import androidx.compose.runtime.internal.m0;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.j0;
import androidx.compose.runtime.j1;
import androidx.compose.runtime.l0;
import androidx.compose.runtime.m2;
import androidx.compose.runtime.m6;
import androidx.compose.runtime.t3;
import androidx.compose.runtime.u4;
import androidx.compose.runtime.v4;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ComposerChangeListWriter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u0000 \u00132\u00020\u0001:\u0001>B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0019\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\nJ\u0017\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0016\u001a\u00020\b2\b\b\u0002\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u000fJ\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\nJ\u001f\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010 \u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018H\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010\nJ\u0015\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u0018¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u0018¢\u0006\u0004\b&\u0010%J\r\u0010'\u001a\u00020\b¢\u0006\u0004\b'\u0010\nJ&\u0010+\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u00042\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\b0)H\u0086\b¢\u0006\u0004\b+\u0010,J\u001e\u0010-\u001a\u00020\b2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\b0)H\u0086\b¢\u0006\u0004\b-\u0010.J\u0015\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020/¢\u0006\u0004\b1\u00102J\u0015\u00105\u001a\u00020\b2\u0006\u00104\u001a\u000203¢\u0006\u0004\b5\u00106J\u0015\u00107\u001a\u00020\b2\u0006\u00104\u001a\u000203¢\u0006\u0004\b7\u00106J\u0015\u00108\u001a\u00020\b2\u0006\u00104\u001a\u000203¢\u0006\u0004\b8\u00106J\u001f\u0010:\u001a\u00020\b2\b\u00100\u001a\u0004\u0018\u00010\u00012\u0006\u00109\u001a\u00020\u0018¢\u0006\u0004\b:\u0010;J'\u0010<\u001a\u00020\b2\b\u00100\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u00109\u001a\u00020\u0018¢\u0006\u0004\b<\u0010=J\u001f\u0010>\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\b\u00100\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b>\u0010?J\u0015\u0010@\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020\u0018¢\u0006\u0004\b@\u0010%J\r\u0010A\u001a\u00020\b¢\u0006\u0004\bA\u0010\nJ\u0017\u0010C\u001a\u00020\b2\b\u0010B\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bC\u0010DJ\r\u0010E\u001a\u00020\b¢\u0006\u0004\bE\u0010\nJ\r\u0010F\u001a\u00020\b¢\u0006\u0004\bF\u0010\nJ\r\u0010G\u001a\u00020\b¢\u0006\u0004\bG\u0010\nJ\r\u0010H\u001a\u00020\b¢\u0006\u0004\bH\u0010\nJ\u001d\u0010J\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020I¢\u0006\u0004\bJ\u0010KJ%\u0010N\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020I2\u0006\u0010M\u001a\u00020L¢\u0006\u0004\bN\u0010OJ\u0015\u0010Q\u001a\u00020\b2\u0006\u0010P\u001a\u00020\u0018¢\u0006\u0004\bQ\u0010%J)\u0010V\u001a\u00020\b2\u0012\u0010T\u001a\u000e\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020\b0R2\u0006\u0010U\u001a\u00020S¢\u0006\u0004\bV\u0010WJ\u0017\u0010Y\u001a\u00020\b2\b\u0010X\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bY\u0010DJ@\u0010^\u001a\u00020\b\"\u0004\b\u0000\u0010Z\"\u0004\b\u0001\u0010[2\u0006\u00100\u001a\u00028\u00012\u001d\u0010*\u001a\u0019\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00020\b0\\¢\u0006\u0002\b]¢\u0006\u0004\b^\u0010_J\u001d\u0010Z\u001a\u00020\b2\u0006\u0010`\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018¢\u0006\u0004\bZ\u0010\u001cJ%\u0010a\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020\u0018¢\u0006\u0004\ba\u0010!J\r\u0010b\u001a\u00020\b¢\u0006\u0004\bb\u0010\nJ\r\u0010c\u001a\u00020\b¢\u0006\u0004\bc\u0010\nJ\u001d\u0010e\u001a\u00020\b2\u0006\u0010`\u001a\u00020\u00182\u0006\u0010d\u001a\u00020\u0018¢\u0006\u0004\be\u0010\u001cJ\r\u0010f\u001a\u00020\b¢\u0006\u0004\bf\u0010\nJ\u0017\u0010g\u001a\u00020\b2\b\u0010X\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\bg\u0010DJ\u001b\u0010i\u001a\u00020\b2\f\u0010h\u001a\b\u0012\u0004\u0012\u00020\b0)¢\u0006\u0004\bi\u0010.J\u001d\u0010l\u001a\u00020\b2\u0006\u0010k\u001a\u00020j2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\bl\u0010mJ%\u0010q\u001a\u00020\b2\u000e\u0010o\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010n2\u0006\u0010p\u001a\u00020j¢\u0006\u0004\bq\u0010rJ/\u0010x\u001a\u00020\b2\b\u0010t\u001a\u0004\u0018\u00010s2\u0006\u0010v\u001a\u00020u2\u0006\u0010\u001e\u001a\u00020w2\u0006\u0010\u001d\u001a\u00020w¢\u0006\u0004\bx\u0010yJ%\u0010|\u001a\u00020\b2\u0006\u0010U\u001a\u00020z2\u0006\u0010v\u001a\u00020u2\u0006\u0010{\u001a\u00020w¢\u0006\u0004\b|\u0010}J\r\u0010~\u001a\u00020\b¢\u0006\u0004\b~\u0010\nJ$\u0010\u0080\u0001\u001a\u00020\b2\u0006\u0010\u007f\u001a\u00020\u00042\n\b\u0002\u0010p\u001a\u0004\u0018\u00010j¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J\u000f\u0010\u0082\u0001\u001a\u00020\b¢\u0006\u0005\b\u0082\u0001\u0010\nJ\r\u0010[\u001a\u00020\b¢\u0006\u0004\b[\u0010\nJ\u000f\u0010\u0083\u0001\u001a\u00020\b¢\u0006\u0005\b\u0083\u0001\u0010\nR\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b>\u0010\u0084\u0001R'\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0005\bq\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R\u0017\u0010\u008a\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010GR\u0018\u0010\u008d\u0001\u001a\u00030\u008b\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u008c\u0001R&\u0010\u0091\u0001\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0004\bl\u0010G\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0005\b\u0090\u0001\u0010\u000fR\u0017\u0010\u0092\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010 R\u0017\u0010\u0093\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010 R\u001f\u0010\u0096\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0094\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b~\u0010\u0095\u0001R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010 R\u0017\u0010\u0097\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\be\u0010 R\u0017\u0010\u0098\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u0010 R\u0016\u0010\u001a\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010 R\u0018\u0010\u009c\u0001\u001a\u00030\u0099\u00018BX\u0082\u0004¢\u0006\b\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001R\u0014\u0010\u009e\u0001\u001a\u00020\f8F¢\u0006\b\u001a\u0006\b\u009d\u0001\u0010\u008f\u0001¨\u0006\u009f\u0001"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/c;", "", "Landroidx/compose/runtime/m2;", "composer", "Landroidx/compose/runtime/composer/gapbuffer/changelist/a;", "changeList", "<init>", "(Landroidx/compose/runtime/m2;Landroidx/compose/runtime/composer/gapbuffer/changelist/a;)V", "", "D", "()V", "F", "", "useParentSlot", "G", "(Z)V", "n", "Landroidx/compose/runtime/composer/gapbuffer/e;", "anchor", "m", "(Landroidx/compose/runtime/composer/gapbuffer/e;)V", "forParent", "K", "J", "", "removeFrom", "moveCount", "M", "(II)V", "to", "from", "count", "I", "(III)V", "E", "location", "A", "(I)V", "B", "N", "newChangeList", "Lkotlin/Function0;", "block", "h0", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/a;Lkotlin/jvm/functions/Function0;)V", "i0", "(Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/runtime/g7;", "value", "Q", "(Landroidx/compose/runtime/g7;)V", "Landroidx/compose/runtime/m6;", "scope", "R", "(Landroidx/compose/runtime/m6;)V", "a0", "k", "groupSlotIndex", "f0", "(Ljava/lang/Object;I)V", "c0", "(Ljava/lang/Object;Landroidx/compose/runtime/composer/gapbuffer/e;I)V", "a", "(Landroidx/compose/runtime/composer/gapbuffer/e;Ljava/lang/Object;)V", "b0", "U", "data", "d0", "(Ljava/lang/Object;)V", "l", "g", "Z", "S", "Landroidx/compose/runtime/composer/gapbuffer/n;", "v", "(Landroidx/compose/runtime/composer/gapbuffer/e;Landroidx/compose/runtime/composer/gapbuffer/n;)V", "Landroidx/compose/runtime/composer/gapbuffer/changelist/d;", "fixups", "w", "(Landroidx/compose/runtime/composer/gapbuffer/e;Landroidx/compose/runtime/composer/gapbuffer/n;Landroidx/compose/runtime/composer/gapbuffer/changelist/d;)V", "offset", "x", "Lkotlin/Function1;", "Landroidx/compose/runtime/l0;", "action", "composition", "f", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/l0;)V", "node", "g0", "T", "V", "Lkotlin/Function2;", "Lkotlin/ExtensionFunctionType;", "e0", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "nodeIndex", "z", "O", "i", "group", "j", "C", "y", "effect", "Y", "Landroidx/compose/runtime/internal/m0;", "effectiveNodeIndexOut", "e", "(Landroidx/compose/runtime/internal/m0;Landroidx/compose/runtime/composer/gapbuffer/e;)V", "", "nodes", "effectiveNodeIndex", "b", "(Ljava/util/List;Landroidx/compose/runtime/internal/m0;)V", "Landroidx/compose/runtime/u4;", "resolvedState", "Landroidx/compose/runtime/m0;", "parentContext", "Landroidx/compose/runtime/v4;", "c", "(Landroidx/compose/runtime/u4;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/v4;Landroidx/compose/runtime/v4;)V", "Landroidx/compose/runtime/j1;", "reference", "P", "(Landroidx/compose/runtime/j1;Landroidx/compose/runtime/m0;Landroidx/compose/runtime/v4;)V", "h", "other", "t", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/a;Landroidx/compose/runtime/internal/m0;)V", "o", "d", "Landroidx/compose/runtime/m2;", "Landroidx/compose/runtime/composer/gapbuffer/changelist/a;", "p", "()Landroidx/compose/runtime/composer/gapbuffer/changelist/a;", "W", "(Landroidx/compose/runtime/composer/gapbuffer/changelist/a;)V", "startedGroup", "Landroidx/compose/runtime/a3;", "Landroidx/compose/runtime/a3;", "startedGroups", "q", "()Z", "X", "implicitRootStart", "writersReaderDelta", "pendingUps", "Landroidx/compose/runtime/c9;", "Ljava/util/ArrayList;", "pendingDownNodes", "moveFrom", "moveTo", "Landroidx/compose/runtime/composer/gapbuffer/l;", "s", "()Landroidx/compose/runtime/composer/gapbuffer/l;", "reader", "r", "pastParent", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nComposerChangeListWriter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposerChangeListWriter.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/ComposerChangeListWriter\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Stack.kt\nandroidx/compose/runtime/IntStack\n*L\n1#1,477:1\n1395#2,4:478\n1395#2,4:482\n1395#2,4:486\n1395#2,4:491\n84#3:490\n*S KotlinDebug\n*F\n+ 1 ComposerChangeListWriter.kt\nandroidx/compose/runtime/composer/gapbuffer/changelist/ComposerChangeListWriter\n*L\n162#1:478,4\n251#1:482,4\n309#1:486,4\n449#1:491,4\n449#1:490\n*E\n"})
public final class c {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.l
    public static final a f29616m = new a();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f29617n = 8;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f29618o = -2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final m2 f29619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private androidx.compose.runtime.composer.gapbuffer.changelist.a f29620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f29621c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f29624f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f29625g;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f29630l;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private final a3 f29622d = new a3();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f29623e = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final ArrayList<Object> f29626h = c9.d(null, 1, null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f29627i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f29628j = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f29629k = -1;

    /* JADX INFO: compiled from: ComposerChangeListWriter.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/runtime/composer/gapbuffer/changelist/c$a;", "", "<init>", "()V", "", "invalidGroupLocation", "I", "runtime"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public c(@qd.l m2 m2Var, @qd.l androidx.compose.runtime.composer.gapbuffer.changelist.a aVar) {
        this.f29619a = m2Var;
        this.f29620b = aVar;
    }

    private final void D() {
        E();
    }

    private final void E() {
        int i10 = this.f29625g;
        if (i10 > 0) {
            this.f29620b.P(i10);
            this.f29625g = 0;
        }
        if (c9.j(this.f29626h)) {
            this.f29620b.o(c9.o(this.f29626h));
            this.f29626h.clear();
        }
    }

    private final void F() {
        L(this, false, 1, null);
        N();
    }

    private final void G(boolean z10) {
        K(z10);
    }

    static void H(c cVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        cVar.K(z10);
    }

    private final void I(int i10, int i11, int i12) {
        E();
        this.f29620b.A(i10, i11, i12);
    }

    private final void J() {
        int i10 = this.f29630l;
        if (i10 > 0) {
            int i11 = this.f29627i;
            if (i11 >= 0) {
                M(i11, i10);
                this.f29627i = -1;
            } else {
                I(this.f29629k, this.f29628j, i10);
                this.f29628j = -1;
                this.f29629k = -1;
            }
            this.f29630l = 0;
        }
    }

    private final void K(boolean z10) {
        int iZ = z10 ? this.f29619a.H1().z() : this.f29619a.H1().m();
        int i10 = iZ - this.f29624f;
        if (!(i10 >= 0)) {
            j0.d("Tried to seek backward");
        }
        if (i10 > 0) {
            this.f29620b.i(i10);
            this.f29624f = iZ;
        }
    }

    static /* synthetic */ void L(c cVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        cVar.K(z10);
    }

    private final void M(int i10, int i11) {
        E();
        this.f29620b.F(i10, i11);
    }

    private final void m(androidx.compose.runtime.composer.gapbuffer.e eVar) {
        H(this, false, 1, null);
        this.f29620b.t(eVar);
        this.f29621c = true;
    }

    private final void n() {
        if (this.f29621c || !this.f29623e) {
            return;
        }
        H(this, false, 1, null);
        this.f29620b.u();
        this.f29621c = true;
    }

    private final androidx.compose.runtime.composer.gapbuffer.l s() {
        return this.f29619a.H1();
    }

    public static /* synthetic */ void u(c cVar, androidx.compose.runtime.composer.gapbuffer.changelist.a aVar, m0 m0Var, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            m0Var = null;
        }
        cVar.t(aVar, m0Var);
    }

    public final void A(int i10) {
        this.f29624f = (i10 - this.f29619a.H1().m()) + this.f29624f;
    }

    public final void B(int i10) {
        this.f29624f = i10;
    }

    public final void C() {
        J();
        if (c9.j(this.f29626h)) {
            c9.m(this.f29626h);
        } else {
            this.f29625g++;
        }
    }

    public final void N() {
        androidx.compose.runtime.composer.gapbuffer.l lVarH1;
        int iZ;
        if (this.f29619a.H1().C() <= 0 || this.f29622d.i(-2) == (iZ = (lVarH1 = this.f29619a.H1()).z())) {
            return;
        }
        n();
        if (iZ > 0) {
            androidx.compose.runtime.composer.gapbuffer.e eVarA = lVarH1.a(iZ);
            this.f29622d.l(iZ);
            m(eVarA);
        }
    }

    public final void O() {
        E();
        if (this.f29621c) {
            Z();
            l();
        }
    }

    public final void P(@qd.l j1 j1Var, @qd.l androidx.compose.runtime.m0 m0Var, @qd.l v4 v4Var) {
        this.f29620b.B(j1Var, m0Var, v4Var);
    }

    public final void Q(@qd.l g7 g7Var) {
        this.f29620b.C(g7Var);
    }

    public final void R(@qd.l m6 m6Var) {
        this.f29620b.D(m6Var);
    }

    public final void S() {
        F();
        this.f29620b.E();
        this.f29624f = this.f29619a.H1().s() + this.f29624f;
    }

    public final void T(int i10, int i11) {
        if (i11 > 0) {
            if (!(i10 >= 0)) {
                t3.a("Invalid remove index ", i10);
            }
            if (this.f29627i == i10) {
                this.f29630l += i11;
                return;
            }
            J();
            this.f29627i = i10;
            this.f29630l = i11;
        }
    }

    public final void U() {
        this.f29620b.G();
    }

    public final void V() {
        this.f29621c = false;
        this.f29622d.f29555b = 0;
        this.f29624f = 0;
        this.f29623e = true;
        this.f29625g = 0;
        this.f29626h.clear();
        this.f29627i = -1;
        this.f29628j = -1;
        this.f29629k = -1;
        this.f29630l = 0;
    }

    public final void W(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.a aVar) {
        this.f29620b = aVar;
    }

    public final void X(boolean z10) {
        this.f29623e = z10;
    }

    public final void Y(@qd.l Function0<Unit> function0) {
        this.f29620b.H(function0);
    }

    public final void Z() {
        this.f29620b.I();
    }

    public final void a(@qd.l androidx.compose.runtime.composer.gapbuffer.e eVar, @qd.m Object obj) {
        this.f29620b.j(eVar, obj);
    }

    public final void a0(@qd.l m6 m6Var) {
        this.f29620b.J(m6Var);
    }

    public final void b(@qd.l List<? extends Object> list, @qd.l m0 m0Var) {
        this.f29620b.k(list, m0Var);
    }

    public final void b0(int i10) {
        if (i10 > 0) {
            F();
            this.f29620b.K(i10);
        }
    }

    public final void c(@qd.m u4 u4Var, @qd.l androidx.compose.runtime.m0 m0Var, @qd.l v4 v4Var, @qd.l v4 v4Var2) {
        this.f29620b.l(u4Var, m0Var, v4Var, v4Var2);
    }

    public final void c0(@qd.m Object obj, @qd.l androidx.compose.runtime.composer.gapbuffer.e eVar, int i10) {
        this.f29620b.L(obj, eVar, i10);
    }

    public final void d() {
        H(this, false, 1, null);
        this.f29620b.m();
    }

    public final void d0(@qd.m Object obj) {
        H(this, false, 1, null);
        this.f29620b.M(obj);
    }

    public final void e(@qd.l m0 m0Var, @qd.l androidx.compose.runtime.composer.gapbuffer.e eVar) {
        E();
        this.f29620b.n(m0Var, eVar);
    }

    public final <T, V> void e0(V v10, @qd.l Function2<? super T, ? super V, Unit> function2) {
        E();
        this.f29620b.N(v10, function2);
    }

    public final void f(@qd.l Function1<? super l0, Unit> function1, @qd.l l0 l0Var) {
        this.f29620b.p(function1, l0Var);
    }

    public final void f0(@qd.m Object obj, int i10) {
        K(true);
        this.f29620b.O(obj, i10);
    }

    public final void g() {
        int iZ = this.f29619a.H1().z();
        if (!(this.f29622d.i(-1) <= iZ)) {
            j0.d("Missed recording an endGroup");
        }
        if (this.f29622d.i(-1) == iZ) {
            H(this, false, 1, null);
            this.f29622d.j();
            this.f29620b.q();
        }
    }

    public final void g0(@qd.m Object obj) {
        E();
        this.f29620b.Q(obj);
    }

    public final void h() {
        E();
        this.f29620b.r();
        this.f29624f = 0;
    }

    public final void h0(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.a aVar, @qd.l Function0<Unit> function0) {
        androidx.compose.runtime.composer.gapbuffer.changelist.a aVar2 = this.f29620b;
        try {
            this.f29620b = aVar;
            function0.invoke();
        } finally {
            this.f29620b = aVar2;
        }
    }

    public final void i() {
        J();
    }

    public final void i0(@qd.l Function0<Unit> function0) {
        boolean z10 = this.f29623e;
        try {
            this.f29623e = false;
            function0.invoke();
        } finally {
            this.f29623e = z10;
        }
    }

    public final void j(int i10, int i11) {
        J();
        E();
        int iV = this.f29619a.H1().R(i11) ? 1 : this.f29619a.H1().V(i11);
        if (iV > 0) {
            T(i10, iV);
        }
    }

    public final void k(@qd.l m6 m6Var) {
        this.f29620b.s(m6Var);
    }

    public final void l() {
        if (this.f29621c) {
            H(this, false, 1, null);
            H(this, false, 1, null);
            this.f29620b.q();
            this.f29621c = false;
        }
    }

    public final void o() {
        E();
        if (this.f29622d.f29555b == 0) {
            return;
        }
        j0.d("Missed recording an endGroup()");
    }

    @qd.l
    public final androidx.compose.runtime.composer.gapbuffer.changelist.a p() {
        return this.f29620b;
    }

    public final boolean q() {
        return this.f29623e;
    }

    public final boolean r() {
        return this.f29619a.H1().z() - this.f29624f < 0;
    }

    public final void t(@qd.l androidx.compose.runtime.composer.gapbuffer.changelist.a aVar, @qd.m m0 m0Var) {
        this.f29620b.v(aVar, m0Var);
    }

    public final void v(@qd.l androidx.compose.runtime.composer.gapbuffer.e eVar, @qd.l androidx.compose.runtime.composer.gapbuffer.n nVar) {
        E();
        F();
        J();
        this.f29620b.x(eVar, nVar);
    }

    public final void w(@qd.l androidx.compose.runtime.composer.gapbuffer.e eVar, @qd.l androidx.compose.runtime.composer.gapbuffer.n nVar, @qd.l d dVar) {
        E();
        F();
        J();
        this.f29620b.y(eVar, nVar, dVar);
    }

    public final void x(int i10) {
        F();
        this.f29620b.z(i10);
    }

    public final void y(@qd.m Object obj) {
        J();
        this.f29626h.add(obj);
    }

    public final void z(int i10, int i11, int i12) {
        if (i12 > 0) {
            int i13 = this.f29630l;
            if (i13 > 0 && this.f29628j == i10 - i13 && this.f29629k == i11 - i13) {
                this.f29630l = i13 + i12;
                return;
            }
            J();
            this.f29628j = i10;
            this.f29629k = i11;
            this.f29630l = i12;
        }
    }
}