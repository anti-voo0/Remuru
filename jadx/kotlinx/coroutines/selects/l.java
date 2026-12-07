package kotlinx.coroutines.selects;

import androidx.compose.runtime.c6;
import androidx.compose.runtime.d0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.internal.LowPriorityInOverloadResolution;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.a2;
import kotlinx.coroutines.internal.u0;
import kotlinx.coroutines.m1;

/* JADX INFO: compiled from: Select.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0011\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u0004:\u0001%B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u0010\u0010\nJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u000fJ!\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u0017\u001a\u000e\u0018\u00010\u0016R\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00028\u0000H\u0082@¢\u0006\u0004\b\u0019\u0010\nJ,\u0010\u001b\u001a\u00028\u00002\u0010\u0010\u001a\u001a\f0\u0016R\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u000bH\u0082@¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\r2\u0010\u0010\u001d\u001a\f0\u0016R\b\u0012\u0004\u0012\u00028\u00000\u0000H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00028\u0000H\u0091@¢\u0006\u0004\b \u0010\nJ2\u0010%\u001a\u00020\r*\u00020!2\u001c\u0010$\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000#\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\"H\u0096\u0002¢\u0006\u0004\b%\u0010&JD\u0010*\u001a\u00020\r\"\u0004\b\u0001\u0010'*\b\u0012\u0004\u0012\u00028\u00010(2\"\u0010$\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000#\u0012\u0006\u0012\u0004\u0018\u00010\u000b0)H\u0096\u0002¢\u0006\u0004\b*\u0010+JX\u0010/\u001a\u00020\r\"\u0004\b\u0001\u0010,\"\u0004\b\u0002\u0010'*\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020-2\u0006\u0010.\u001a\u00028\u00012\"\u0010$\u001a\u001e\b\u0001\u0012\u0004\u0012\u00028\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000#\u0012\u0006\u0012\u0004\u0018\u00010\u000b0)H\u0096\u0002¢\u0006\u0004\b/\u00100J'\u00103\u001a\u00020\r*\f0\u0016R\b\u0012\u0004\u0012\u00028\u00000\u00002\b\b\u0002\u00102\u001a\u000201H\u0001¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\r2\u0006\u00106\u001a\u000205H\u0016¢\u0006\u0004\b7\u00108J#\u0010<\u001a\u00020\r2\n\u0010:\u001a\u0006\u0012\u0002\b\u0003092\u0006\u0010;\u001a\u00020\u0013H\u0016¢\u0006\u0004\b<\u0010=J\u0019\u0010>\u001a\u00020\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b>\u0010\u000fJ!\u0010@\u001a\u0002012\u0006\u0010\f\u001a\u00020\u000b2\b\u0010?\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b@\u0010AJ\u001f\u0010C\u001a\u00020B2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010?\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\bC\u0010DJ\u0019\u0010G\u001a\u00020\r2\b\u0010F\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bG\u0010HR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010I\u001a\u0004\bJ\u0010KR(\u0010N\u001a\u0014\u0012\u000e\u0012\f0\u0016R\b\u0012\u0004\u0012\u00028\u00000\u0000\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010MR\u0018\u0010P\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010OR\u0016\u0010S\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010OR\u0014\u0010V\u001a\u0002018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bT\u0010UR\u0014\u0010X\u001a\u0002018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bW\u0010UR\u0014\u0010Z\u001a\u0002018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bY\u0010UR\u0011\u0010\\\u001a\b\u0012\u0004\u0012\u00020\u000b0[8\u0002X\u0082\u0004¨\u0006]"}, d2 = {"Lkotlinx/coroutines/selects/l;", "R", "Lkotlinx/coroutines/m;", "Lkotlinx/coroutines/selects/c;", "Lkotlinx/coroutines/selects/n;", "Lkotlin/coroutines/CoroutineContext;", "context", "<init>", "(Lkotlin/coroutines/CoroutineContext;)V", "y", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "clauseObject", "", "t", "(Ljava/lang/Object;)V", "O", "J", "internalResult", "", "M", "(Ljava/lang/Object;Ljava/lang/Object;)I", "Lkotlinx/coroutines/selects/l$a;", "z", "(Ljava/lang/Object;)Lkotlinx/coroutines/selects/l$a;", "v", "clause", "G", "(Lkotlinx/coroutines/selects/l$a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "selectedClause", "u", "(Lkotlinx/coroutines/selects/l$a;)V", "w", "Lkotlinx/coroutines/selects/e;", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "block", "a", "(Lkotlinx/coroutines/selects/e;Lkotlin/jvm/functions/Function1;)V", "Q", "Lkotlinx/coroutines/selects/g;", "Lkotlin/Function2;", "j", "(Lkotlinx/coroutines/selects/g;Lkotlin/jvm/functions/Function2;)V", "P", "Lkotlinx/coroutines/selects/i;", "param", "c", "(Lkotlinx/coroutines/selects/i;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "", "reregister", "H", "(Lkotlinx/coroutines/selects/l$a;Z)V", "Lkotlinx/coroutines/m1;", "disposableHandle", "g", "(Lkotlinx/coroutines/m1;)V", "Lkotlinx/coroutines/internal/u0;", "segment", "index", "b", "(Lkotlinx/coroutines/internal/u0;I)V", "f", "result", "i", "(Ljava/lang/Object;Ljava/lang/Object;)Z", "Lkotlinx/coroutines/selects/r;", "L", "(Ljava/lang/Object;Ljava/lang/Object;)Lkotlinx/coroutines/selects/r;", "", "cause", "e", "(Ljava/lang/Throwable;)V", "Lkotlin/coroutines/CoroutineContext;", "getContext", "()Lkotlin/coroutines/CoroutineContext;", "", "Ljava/util/List;", "clauses", "Ljava/lang/Object;", "disposableHandleOrSegment", "d", "I", "indexInSegment", "A", "()Z", "inRegistrationPhase", "E", "isSelected", "D", "isCancelled", "Lkotlinx/atomicfu/AtomicRef;", "state", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
@PublishedApi
@SourceDebugExtension({"SMAP\nSelect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Select.kt\nkotlinx/coroutines/selects/SelectImplementation\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 5 StackTraceRecovery.kt\nkotlinx/coroutines/internal/StackTraceRecoveryKt\n*L\n1#1,904:1\n1#2:905\n2632#3,3:906\n1863#3,2:918\n1863#3,2:926\n1863#3,2:928\n351#4,9:909\n360#4,2:920\n149#5,4:922\n*S KotlinDebug\n*F\n+ 1 Select.kt\nkotlinx/coroutines/selects/SelectImplementation\n*L\n529#1:906,3\n593#1:918,2\n749#1:926,2\n774#1:928,2\n569#1:909,9\n569#1:920,2\n734#1:922,4\n*E\n"})
public class l<R> implements kotlinx.coroutines.m, kotlinx.coroutines.selects.c<R>, n<R> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f110689f = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "state$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final CoroutineContext f110690a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.m
    private Object f110692c;
    private volatile /* synthetic */ Object state$volatile = o.f110716f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.m
    private List<l<R>.a> f110691b = new ArrayList(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f110693d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.m
    private Object f110694e = o.f110719i;

    /* JADX INFO: compiled from: Select.kt */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0004\b\u0080\u0004\u0018\u00002\u00020\u0001BÆ\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012U\u0010\u000b\u001aQ\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0002\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0006¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0003j\u0002`\n\u0012U\u0010\u000e\u001aQ\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0002\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003j\u0002`\r\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0001\u0012\u0006\u0010\u000f\u001a\u00020\u0001\u0012u\u0010\u0014\u001aq\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0006¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0010\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\t0\u0003\u0018\u00010\u0003j\u0004\u0018\u0001`\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0019\u001a\u00020\u00182\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001f\u001a\u00028\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u0086@¢\u0006\u0004\b\u001f\u0010 J\r\u0010!\u001a\u00020\t¢\u0006\u0004\b!\u0010\"J?\u0010#\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\t\u0018\u00010\u00032\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0002\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010%Rc\u0010\u000b\u001aQ\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0002\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0006¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0003j\u0002`\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010&Rc\u0010\u000e\u001aQ\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0002\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\f\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0003j\u0002`\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010&R\u0016\u0010\b\u001a\u0004\u0018\u00010\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010%R\u0014\u0010\u000f\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010%R\u0083\u0001\u0010\u0014\u001aq\u0012\u0017\u0012\u0015\u0012\u0002\b\u00030\u0006¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0007\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00010\u0001¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0010\u0012\u001e\u0012\u001c\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\t0\u0003\u0018\u00010\u0003j\u0004\u0018\u0001`\u00138\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b'\u0010&R\u0018\u0010)\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b(\u0010%R\u0016\u0010-\u001a\u00020*8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b+\u0010,¨\u0006."}, d2 = {"Lkotlinx/coroutines/selects/l$a;", "", "clauseObject", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "Lkotlinx/coroutines/selects/m;", "select", "param", "", "Lkotlinx/coroutines/selects/RegistrationFunction;", "regFunc", "clauseResult", "Lkotlinx/coroutines/selects/ProcessResultFunction;", "processResFunc", "block", "internalResult", "", "Lkotlin/coroutines/CoroutineContext;", "Lkotlinx/coroutines/selects/OnCancellationConstructor;", "onCancellationConstructor", "<init>", "(Lkotlinx/coroutines/selects/l;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)V", "Lkotlinx/coroutines/selects/l;", "", "e", "(Lkotlinx/coroutines/selects/l;)Z", "result", "d", "(Ljava/lang/Object;)Ljava/lang/Object;", "argument", "c", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "b", "()V", "a", "(Lkotlinx/coroutines/selects/m;Ljava/lang/Object;)Lkotlin/jvm/functions/Function3;", "Ljava/lang/Object;", "Lkotlin/jvm/functions/Function3;", "f", "g", "disposableHandleOrSegment", "", "h", "I", "indexInSegment", "kotlinx-coroutines-core"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSelect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Select.kt\nkotlinx/coroutines/selects/SelectImplementation$ClauseData\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,904:1\n1#2:905\n*E\n"})
    public final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        @JvmField
        public final Object f110695a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final Function3<Object, m<?>, Object, Unit> f110696b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final Function3<Object, Object, Object, Object> f110697c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.m
        private final Object f110698d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.l
        private final Object f110699e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.m
        @JvmField
        public final Function3<m<?>, Object, Object, Function3<Throwable, Object, CoroutineContext, Unit>> f110700f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.m
        @JvmField
        public Object f110701g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @JvmField
        public int f110702h = -1;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@qd.l Object obj, @qd.l Function3<Object, ? super m<?>, Object, Unit> function3, @qd.l Function3<Object, Object, Object, ? extends Object> function32, @qd.m Object obj2, @qd.l Object obj3, @qd.m Function3<? super m<?>, Object, Object, ? extends Function3<? super Throwable, Object, ? super CoroutineContext, Unit>> function33) {
            this.f110695a = obj;
            this.f110696b = function3;
            this.f110697c = function32;
            this.f110698d = obj2;
            this.f110699e = obj3;
            this.f110700f = function33;
        }

        @qd.m
        public final Function3<Throwable, Object, CoroutineContext, Unit> a(@qd.l m<?> mVar, @qd.m Object obj) {
            Function3<m<?>, Object, Object, Function3<Throwable, Object, CoroutineContext, Unit>> function3 = this.f110700f;
            if (function3 != null) {
                return (Function3) function3.r(mVar, this.f110698d, obj);
            }
            return null;
        }

        public final void b() {
            Object obj = this.f110701g;
            l<R> lVar = l.this;
            if (obj instanceof u0) {
                ((u0) obj).z(this.f110702h, null, lVar.getContext());
                return;
            }
            m1 m1Var = obj instanceof m1 ? (m1) obj : null;
            if (m1Var != null) {
                m1Var.dispose();
            }
        }

        @qd.m
        public final Object c(@qd.m Object obj, @qd.l Continuation<? super R> continuation) {
            Object obj2 = this.f110699e;
            if (this.f110698d == o.l()) {
                Intrinsics.n(obj2, "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction0<R of kotlinx.coroutines.selects.SelectImplementation>");
                return ((Function1) obj2).invoke(continuation);
            }
            Intrinsics.n(obj2, "null cannot be cast to non-null type kotlin.coroutines.SuspendFunction1<kotlin.Any?, R of kotlinx.coroutines.selects.SelectImplementation>");
            return ((Function2) obj2).invoke(obj, continuation);
        }

        @qd.m
        public final Object d(@qd.m Object obj) {
            return this.f110697c.r(this.f110695a, this.f110698d, obj);
        }

        public final boolean e(@qd.l l<R> lVar) {
            this.f110696b.r(this.f110695a, lVar, this.f110698d);
            return ((l) lVar).f110694e == o.f110719i;
        }
    }

    /* JADX INFO: compiled from: Select.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.selects.SelectImplementation", f = "Select.kt", i = {0}, l = {453, 456}, m = "doSelectSuspend", n = {"this"}, s = {"L$0"})
    static final class b extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f110704a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f110705b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ l<R> f110706c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        int f110707d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(l<R> lVar, Continuation<? super b> continuation) {
            super(continuation);
            this.f110706c = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f110705b = obj;
            this.f110707d |= Integer.MIN_VALUE;
            return this.f110706c.y(this);
        }
    }

    /* JADX INFO: compiled from: Select.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "kotlinx.coroutines.selects.SelectImplementation", f = "Select.kt", i = {}, l = {729}, m = "processResultAndInvokeBlockRecoveringException", n = {}, s = {})
    static final class c extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        /* synthetic */ Object f110708a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l<R> f110709b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        int f110710c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(l<R> lVar, Continuation<? super c> continuation) {
            super(continuation);
            this.f110709b = lVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f110708a = obj;
            this.f110710c |= Integer.MIN_VALUE;
            return this.f110709b.G(null, null, this);
        }
    }

    public l(@qd.l CoroutineContext coroutineContext) {
        this.f110690a = coroutineContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean A() {
        Object obj = f110689f.get(this);
        return obj == o.f110716f || (obj instanceof List);
    }

    private final /* synthetic */ Object B() {
        return this.state$volatile;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean D() {
        return f110689f.get(this) == o.f110718h;
    }

    private final boolean E() {
        return f110689f.get(this) instanceof a;
    }

    private final /* synthetic */ void F(Object obj, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, Function1<Object, Unit> function1) {
        while (true) {
            function1.invoke(atomicReferenceFieldUpdater.get(obj));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object G(l<R>.a aVar, Object obj, Continuation<? super R> continuation) throws Throwable {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i10 = cVar.f110710c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f110710c = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(this, continuation);
            }
        }
        Object obj2 = cVar.f110708a;
        Object obj3 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = cVar.f110710c;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj2);
            return obj2;
        }
        ResultKt.n(obj2);
        Object objD = aVar.d(obj);
        cVar.f110710c = 1;
        Object objC = aVar.c(objD, cVar);
        return objC == obj3 ? obj3 : objC;
    }

    public static /* synthetic */ void I(l lVar, a aVar, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: register");
        }
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        lVar.H(aVar, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J(Object obj) {
        l<R>.a aVarZ = z(obj);
        Intrinsics.m(aVarZ);
        aVarZ.f110701g = null;
        aVarZ.f110702h = -1;
        H(aVarZ, true);
    }

    private final /* synthetic */ void K(Object obj) {
        this.state$volatile = obj;
    }

    private final int M(Object obj, Object obj2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110689f;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (obj3 instanceof kotlinx.coroutines.n) {
                l<R>.a aVarZ = z(obj);
                if (aVarZ == null) {
                    continue;
                } else {
                    Function3<Throwable, Object, CoroutineContext, Unit> function3A = aVarZ.a(this, obj2);
                    if (androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, this, obj3, aVarZ)) {
                        this.f110694e = obj2;
                        if (o.o((kotlinx.coroutines.n) obj3, function3A)) {
                            return 0;
                        }
                        this.f110694e = o.f110719i;
                        return 2;
                    }
                }
            } else {
                if (Intrinsics.g(obj3, o.f110717g) || (obj3 instanceof a)) {
                    return 3;
                }
                if (Intrinsics.g(obj3, o.f110718h)) {
                    return 2;
                }
                if (Intrinsics.g(obj3, o.f110716f)) {
                    if (androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, this, obj3, CollectionsKt.l(obj))) {
                        return 1;
                    }
                } else {
                    if (!(obj3 instanceof List)) {
                        throw new IllegalStateException(c6.a("Unexpected state: ", obj3));
                    }
                    if (androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, this, obj3, CollectionsKt.J4((Collection) obj3, obj))) {
                        return 1;
                    }
                }
            }
        }
    }

    private final /* synthetic */ void N(Object obj, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, Function1<Object, ? extends Object> function1) {
        Object obj2;
        do {
            obj2 = atomicReferenceFieldUpdater.get(obj);
        } while (!androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, obj, obj2, function1.invoke(obj2)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005a, code lost:
    
        r5 = r0.x();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0060, code lost:
    
        if (r5 != kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0062, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0065, code lost:
    
        return kotlin.Unit.f107790a;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object O(Continuation<? super Unit> continuation) {
        kotlinx.coroutines.p pVar = new kotlinx.coroutines.p(IntrinsicsKt.e(continuation), 1);
        pVar.j0();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110689f;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == o.f110716f) {
                if (androidx.concurrent.futures.c.a(f110689f, this, obj, pVar)) {
                    kotlinx.coroutines.r.c(pVar, this);
                    break;
                }
            } else if (obj instanceof List) {
                if (androidx.concurrent.futures.c.a(f110689f, this, obj, o.f110716f)) {
                    Iterator it = ((Iterable) obj).iterator();
                    while (it.hasNext()) {
                        J(it.next());
                    }
                }
            } else {
                if (!(obj instanceof a)) {
                    throw new IllegalStateException(c6.a("unexpected state: ", obj));
                }
                pVar.M(Unit.f107790a, ((a) obj).a(this, this.f110694e));
            }
        }
    }

    private final void t(Object obj) {
        List<l<R>.a> list = this.f110691b;
        Intrinsics.m(list);
        List<l<R>.a> list2 = list;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return;
        }
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            if (((a) it.next()).f110695a == obj) {
                throw new IllegalStateException(d0.a("Cannot use select clauses on the same object: ", obj).toString());
            }
        }
    }

    private final void u(l<R>.a aVar) {
        List<l<R>.a> list = this.f110691b;
        if (list == null) {
            return;
        }
        for (l<R>.a aVar2 : list) {
            if (aVar2 != aVar) {
                aVar2.b();
            }
        }
        f110689f.set(this, o.f110717g);
        this.f110694e = o.f110719i;
        this.f110691b = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object v(Continuation<? super R> continuation) {
        Object obj = f110689f.get(this);
        Intrinsics.n(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation.ClauseData<R of kotlinx.coroutines.selects.SelectImplementation>");
        l<R>.a aVar = (a) obj;
        Object obj2 = this.f110694e;
        u(aVar);
        return aVar.c(aVar.d(obj2), continuation);
    }

    @PublishedApi
    static /* synthetic */ <R> Object x(l<R> lVar, Continuation<? super R> continuation) {
        return lVar.E() ? lVar.v(continuation) : lVar.y(continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y(Continuation<? super R> continuation) throws Throwable {
        b bVar;
        l lVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i10 = bVar.f110707d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f110707d = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(this, continuation);
            }
        }
        Object obj = bVar.f110705b;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = bVar.f110707d;
        if (i11 == 0) {
            ResultKt.n(obj);
            bVar.f110704a = this;
            bVar.f110707d = 1;
            if (O(bVar) != obj2) {
                lVar = this;
            }
        }
        if (i11 != 1) {
            if (i11 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.n(obj);
            return obj;
        }
        l lVar2 = (l) bVar.f110704a;
        ResultKt.n(obj);
        lVar = lVar2;
        bVar.f110704a = null;
        bVar.f110707d = 2;
        Object objV = lVar.v(bVar);
        return objV == obj2 ? obj2 : objV;
    }

    private final l<R>.a z(Object obj) {
        List<l<R>.a> list = this.f110691b;
        Object obj2 = null;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((a) next).f110695a == obj) {
                obj2 = next;
                break;
            }
        }
        l<R>.a aVar = (a) obj2;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    @JvmName(name = "register")
    public final void H(@qd.l l<R>.a aVar, boolean z10) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110689f;
        if (atomicReferenceFieldUpdater.get(this) instanceof a) {
            return;
        }
        if (!z10) {
            t(aVar.f110695a);
        }
        if (!aVar.e(this)) {
            atomicReferenceFieldUpdater.set(this, aVar);
            return;
        }
        if (!z10) {
            List<l<R>.a> list = this.f110691b;
            Intrinsics.m(list);
            list.add(aVar);
        }
        aVar.f110701g = this.f110692c;
        aVar.f110702h = this.f110693d;
        this.f110692c = null;
        this.f110693d = -1;
    }

    @qd.l
    public final r L(@qd.l Object obj, @qd.m Object obj2) {
        return o.d(M(obj, obj2));
    }

    @Override // kotlinx.coroutines.selects.c
    public void a(@qd.l e eVar, @qd.l Function1<? super Continuation<? super R>, ? extends Object> function1) {
        I(this, new a(eVar.d(), eVar.c(), eVar.b(), o.l(), function1, eVar.a()), false, 1, null);
    }

    @Override // kotlinx.coroutines.a4
    public void b(@qd.l u0<?> u0Var, int i10) {
        this.f110692c = u0Var;
        this.f110693d = i10;
    }

    @Override // kotlinx.coroutines.selects.c
    public <P, Q> void c(@qd.l i<? super P, ? extends Q> iVar, P p10, @qd.l Function2<? super Q, ? super Continuation<? super R>, ? extends Object> function2) {
        I(this, new a(iVar.d(), iVar.c(), iVar.b(), p10, function2, iVar.a()), false, 1, null);
    }

    @Override // kotlinx.coroutines.selects.c
    @Deprecated(level = DeprecationLevel.ERROR, message = "Replaced with the same extension function", replaceWith = @ReplaceWith(expression = "onTimeout", imports = {"kotlinx.coroutines.selects.onTimeout"}))
    @LowPriorityInOverloadResolution
    @a2
    public void d(long j10, @qd.l Function1<? super Continuation<? super R>, ? extends Object> function1) {
        kotlinx.coroutines.selects.b.a(this, j10, function1);
    }

    @Override // kotlinx.coroutines.m
    public void e(@qd.m Throwable th) {
        Object obj;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f110689f;
        do {
            obj = atomicReferenceFieldUpdater.get(this);
            if (obj == o.f110717g) {
                return;
            }
        } while (!androidx.concurrent.futures.c.a(atomicReferenceFieldUpdater, this, obj, o.f110718h));
        List<l<R>.a> list = this.f110691b;
        if (list == null) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((a) it.next()).b();
        }
        this.f110694e = o.f110719i;
        this.f110691b = null;
    }

    @Override // kotlinx.coroutines.selects.m
    public void f(@qd.m Object obj) {
        this.f110694e = obj;
    }

    @Override // kotlinx.coroutines.selects.m
    public void g(@qd.l m1 m1Var) {
        this.f110692c = m1Var;
    }

    @Override // kotlinx.coroutines.selects.m
    @qd.l
    public CoroutineContext getContext() {
        return this.f110690a;
    }

    @Override // kotlinx.coroutines.selects.c
    public <P, Q> void h(@qd.l i<? super P, ? extends Q> iVar, @qd.l Function2<? super Q, ? super Continuation<? super R>, ? extends Object> function2) {
        c(iVar, null, function2);
    }

    @Override // kotlinx.coroutines.selects.m
    public boolean i(@qd.l Object obj, @qd.m Object obj2) {
        return M(obj, obj2) == 0;
    }

    @Override // kotlinx.coroutines.selects.c
    public <Q> void j(@qd.l g<? extends Q> gVar, @qd.l Function2<? super Q, ? super Continuation<? super R>, ? extends Object> function2) {
        I(this, new a(gVar.d(), gVar.c(), gVar.b(), null, function2, gVar.a()), false, 1, null);
    }

    @qd.m
    @PublishedApi
    public Object w(@qd.l Continuation<? super R> continuation) {
        return x(this, continuation);
    }
}