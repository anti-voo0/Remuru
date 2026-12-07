package androidx.compose.foundation.lazy.layout;

import android.os.Trace;
import androidx.compose.foundation.lazy.layout.d3;
import androidx.compose.foundation.lazy.layout.t1;
import androidx.compose.runtime.p7;
import androidx.compose.ui.layout.m3;
import androidx.compose.ui.node.r2;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.MonotonicTimeSource;
import kotlin.time.TimeSource;

/* JADX INFO: compiled from: LazyLayoutPrefetchState.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.foundation.w2
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0001\u0018\u00002\u00020\u0001:\u0001&B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015JH\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0019\u0010\u001b\u001a\u0015\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u0018¢\u0006\u0002\b\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010 \u001a\u00020\u0013*\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b \u0010!J%\u0010\"\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\"\u0010#J\u001d\u0010$\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010-\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010,R(\u00103\u001a\u00020\f8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\"\u0010,\u0012\u0004\b2\u0010\u0015\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00064"}, d2 = {"Landroidx/compose/foundation/lazy/layout/d3;", "", "Landroidx/compose/foundation/lazy/layout/p0;", "itemContentFactory", "Landroidx/compose/ui/layout/m3;", "subcomposeLayoutState", "Landroidx/compose/foundation/lazy/layout/h3;", "executor", "<init>", "(Landroidx/compose/foundation/lazy/layout/p0;Landroidx/compose/ui/layout/m3;Landroidx/compose/foundation/lazy/layout/h3;)V", "", "index", "", "isHighPriority", "Landroidx/compose/foundation/lazy/layout/e3;", "prefetchMetrics", "Landroidx/compose/foundation/lazy/layout/t1$b;", "j", "(IZLandroidx/compose/foundation/lazy/layout/e3;)Landroidx/compose/foundation/lazy/layout/t1$b;", "", "i", "()V", "Landroidx/compose/ui/unit/c;", "constraints", "Lkotlin/Function1;", "Landroidx/compose/foundation/lazy/layout/t1$c;", "Lkotlin/ExtensionFunctionType;", "onItemPremeasured", "k", "(IJLandroidx/compose/foundation/lazy/layout/e3;ZLkotlin/jvm/functions/Function1;)Landroidx/compose/foundation/lazy/layout/t1$b;", "Landroidx/compose/foundation/lazy/layout/f3;", "request", "f", "(Landroidx/compose/foundation/lazy/layout/h3;Landroidx/compose/foundation/lazy/layout/f3;Z)V", "e", "(IJLandroidx/compose/foundation/lazy/layout/e3;)Landroidx/compose/foundation/lazy/layout/f3;", "d", "(ILandroidx/compose/foundation/lazy/layout/e3;)Landroidx/compose/foundation/lazy/layout/f3;", "a", "Landroidx/compose/foundation/lazy/layout/p0;", "b", "Landroidx/compose/ui/layout/m3;", "c", "Landroidx/compose/foundation/lazy/layout/h3;", "Z", "isStateActive", "g", "()Z", "l", "(Z)V", "h", "shouldPauseBetweenPrecompositionAndPremeasure", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
@androidx.compose.runtime.internal.y0(parameters = 0)
public final class d3 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f11373f = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private final p0 f11374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    private final androidx.compose.ui.layout.m3 f11375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @qd.l
    private final h3 f11376c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f11377d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11378e;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: LazyLayoutPrefetchState.kt */
    @androidx.compose.foundation.w2
    @Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0083\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001;B<\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0019\u0010\r\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0002\b\f¢\u0006\u0004\b\u000e\u0010\u000fBF\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0019\u0010\r\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0002\b\f¢\u0006\u0004\b\u000e\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001e\u0010\u001dJ\u0013\u0010 \u001a\u00020\u0016*\u00020\u001fH\u0002¢\u0006\u0004\b \u0010!J-\u0010'\u001a\u00020\u000b*\u00020\u001f2\u0006\u0010#\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010\"2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J!\u0010)\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\"2\b\u0010$\u001a\u0004\u0018\u00010\"H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u000bH\u0002¢\u0006\u0004\b+\u0010\u001dJ\u0017\u0010,\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b,\u0010\u001bJ\u0019\u0010/\u001a\f\u0018\u00010-R\u00060\u0000R\u00020.H\u0002¢\u0006\u0004\b/\u00100J\u000f\u00101\u001a\u00020\u000bH\u0016¢\u0006\u0004\b1\u0010\u001dJ\u000f\u00102\u001a\u00020\u000bH\u0016¢\u0006\u0004\b2\u0010\u001dJ\u0017\u00105\u001a\u0002042\u0006\u00103\u001a\u00020\u0004H\u0016¢\u0006\u0004\b5\u00106J\u0013\u00107\u001a\u00020\u0016*\u00020\u001fH\u0016¢\u0006\u0004\b7\u0010!J\u000f\u00109\u001a\u000208H\u0016¢\u0006\u0004\b9\u0010:R\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010?R\u0016\u0010\t\u001a\u0004\u0018\u00010\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u0010@R'\u0010\r\u001a\u0015\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0002\b\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010AR\u0018\u0010D\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0016\u0010N\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010MR\u0016\u0010O\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010MR\u0016\u0010Q\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010MR\u0018\u0010S\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010RR\u0016\u0010T\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010MR \u0010V\u001a\f\u0018\u00010-R\u00060\u0000R\u00020.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010UR\u0016\u0010W\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010MR\u0016\u0010\u0019\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010YR\u0016\u0010Z\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010YR\u0016\u0010\\\u001a\u00020[8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010YR\u0016\u0010^\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010MR\u0014\u0010`\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bP\u0010_R\u0014\u0010a\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b;\u0010>¨\u0006b"}, d2 = {"Landroidx/compose/foundation/lazy/layout/d3$a;", "Landroidx/compose/foundation/lazy/layout/t1$b;", "Landroidx/compose/foundation/lazy/layout/f3;", "Landroidx/compose/foundation/lazy/layout/t1$c;", "", "index", "Landroidx/compose/foundation/lazy/layout/e3;", "prefetchMetrics", "Landroidx/compose/foundation/lazy/layout/j3;", "priorityPrefetchScheduler", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "onItemPremeasured", "<init>", "(Landroidx/compose/foundation/lazy/layout/d3;ILandroidx/compose/foundation/lazy/layout/e3;Landroidx/compose/foundation/lazy/layout/j3;Lkotlin/jvm/functions/Function1;)V", "Landroidx/compose/ui/unit/c;", "constraints", "(Landroidx/compose/foundation/lazy/layout/d3;IJLandroidx/compose/foundation/lazy/layout/e3;Landroidx/compose/foundation/lazy/layout/j3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "available", "average", "", "s", "(JJ)Z", "availableTimeNanos", "p", "(J)V", "t", "()V", "h", "Landroidx/compose/foundation/lazy/layout/g3;", "i", "(Landroidx/compose/foundation/lazy/layout/g3;)Z", "", "key", "contentType", "Landroidx/compose/foundation/lazy/layout/c;", "averages", "n", "(Landroidx/compose/foundation/lazy/layout/g3;Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/foundation/lazy/layout/c;)V", "l", "(Ljava/lang/Object;Ljava/lang/Object;)V", "k", "m", "Landroidx/compose/foundation/lazy/layout/d3$a$a;", "Landroidx/compose/foundation/lazy/layout/d3;", "q", "()Landroidx/compose/foundation/lazy/layout/d3$a$a;", "cancel", "c", "placeableIndex", "Landroidx/compose/ui/unit/v;", "b", "(I)J", "d", "", "toString", "()Ljava/lang/String;", "a", "I", "getIndex", "()I", "Landroidx/compose/foundation/lazy/layout/e3;", "Landroidx/compose/foundation/lazy/layout/j3;", "Lkotlin/jvm/functions/Function1;", "e", "Landroidx/compose/ui/unit/c;", "premeasureConstraints", "Landroidx/compose/ui/layout/m3$b;", "f", "Landroidx/compose/ui/layout/m3$b;", "precomposeHandle", "Landroidx/compose/ui/layout/m3$a;", "g", "Landroidx/compose/ui/layout/m3$a;", "pausedPrecomposition", "Z", "isMeasured", "isCanceled", "j", "isApplied", "Ljava/lang/Object;", "keyUsedForComposition", "hasResolvedNestedPrefetches", "Landroidx/compose/foundation/lazy/layout/d3$a$a;", "nestedPrefetchController", "isUrgent", "o", "J", "elapsedTimeNanos", "Lkotlin/time/TimeSource$Monotonic$ValueTimeMark;", "startTime", "r", "pauseRequested", "()Z", "isComposed", "placeablesCount", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLazyLayoutPrefetchState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPrefetchState.kt\nandroidx/compose/foundation/lazy/layout/PrefetchHandleProvider$HandleAndRequestImpl\n+ 2 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,973:1\n27#2,5:974\n27#2,5:979\n27#2,5:984\n27#2,5:989\n27#2,5:994\n27#2,5:999\n97#3,4:1004\n97#3,4:1009\n97#3,4:1013\n109#3,5:1017\n109#3,5:1022\n1#4:1008\n*S KotlinDebug\n*F\n+ 1 LazyLayoutPrefetchState.kt\nandroidx/compose/foundation/lazy/layout/PrefetchHandleProvider$HandleAndRequestImpl\n*L\n604#1:974,5\n653#1:979,5\n659#1:984,5\n673#1:989,5\n686#1:994,5\n717#1:999,5\n789#1:1004,4\n804#1:1009,4\n808#1:1013,4\n811#1:1017,5\n821#1:1022,5\n*E\n"})
    final class a implements t1.b, f3, t1.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f11379a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final e3 f11380b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.m
        private final j3 f11381c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.m
        private final Function1<t1.c, Unit> f11382d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @qd.m
        private androidx.compose.ui.unit.c f11383e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @qd.m
        private m3.b f11384f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.m
        private m3.a f11385g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f11386h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f11387i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private boolean f11388j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @qd.m
        private Object f11389k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f11390l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @qd.m
        private C0084a f11391m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f11392n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private long f11393o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private long f11394p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private long f11395q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private boolean f11396r;

        /* JADX INFO: renamed from: androidx.compose.foundation.lazy.layout.d3$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: LazyLayoutPrefetchState.kt */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\f\u001a\u00020\n*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\u000fR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0011R\"\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014R\u0016\u0010\u0017\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0016R\"\u0010\u001e\u001a\u00020\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u001c\"\u0004\b\u001a\u0010\u001d¨\u0006\u001f"}, d2 = {"Landroidx/compose/foundation/lazy/layout/d3$a$a;", "", "", "Landroidx/compose/foundation/lazy/layout/t1;", "states", "<init>", "(Landroidx/compose/foundation/lazy/layout/d3$a;Ljava/util/List;)V", "Landroidx/compose/foundation/lazy/layout/g3;", "", "nestedPrefetchCount", "", "isUrgent", "c", "(Landroidx/compose/foundation/lazy/layout/g3;IZ)Z", "a", "()I", "b", "Ljava/util/List;", "", "Landroidx/compose/foundation/lazy/layout/f3;", "[Ljava/util/List;", "requestsByState", "I", "stateIndex", "d", "requestIndex", "e", "Z", "()Z", "(Z)V", "executedNestedPrefetch", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nLazyLayoutPrefetchState.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutPrefetchState.kt\nandroidx/compose/foundation/lazy/layout/PrefetchHandleProvider$HandleAndRequestImpl$NestedPrefetchController\n+ 2 InlineClassHelper.kt\nandroidx/compose/foundation/internal/InlineClassHelperKt\n+ 3 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 4 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,973:1\n97#2,4:974\n51#2,4:978\n27#3,3:982\n31#3:990\n27#3,5:991\n35#4,5:985\n35#4,5:996\n35#4,5:1001\n*S KotlinDebug\n*F\n+ 1 LazyLayoutPrefetchState.kt\nandroidx/compose/foundation/lazy/layout/PrefetchHandleProvider$HandleAndRequestImpl$NestedPrefetchController\n*L\n851#1:974,4\n863#1:978,4\n869#1:982,3\n869#1:990\n872#1:991,5\n870#1:985,5\n915#1:996,5\n924#1:1001,5\n*E\n"})
        private final class C0084a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @qd.l
            private final List<t1> f11398a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @qd.l
            private final List<f3>[] f11399b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private int f11400c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private int f11401d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private boolean f11402e;

            public C0084a(@qd.l List<t1> list) {
                this.f11398a = list;
                this.f11399b = new List[list.size()];
                if (list.isEmpty()) {
                    androidx.compose.foundation.internal.g.g("NestedPrefetchController shouldn't be created with no states");
                }
            }

            public final int a() {
                List<t1> list = this.f11398a;
                int size = list.size();
                int iMin = Integer.MAX_VALUE;
                for (int i10 = 0; i10 < size; i10++) {
                    iMin = Math.min(iMin, list.get(i10).c());
                }
                if (iMin == Integer.MAX_VALUE) {
                    return 0;
                }
                return iMin;
            }

            public final int b() {
                List<t1> list = this.f11398a;
                int size = list.size();
                int iMin = Integer.MAX_VALUE;
                for (int i10 = 0; i10 < size; i10++) {
                    iMin = Math.min(iMin, list.get(i10).d());
                }
                if (iMin == Integer.MAX_VALUE) {
                    return 0;
                }
                return iMin;
            }

            /* JADX WARN: Finally extract failed */
            public final boolean c(@qd.l g3 g3Var, int i10, boolean z10) {
                if (this.f11400c >= this.f11398a.size()) {
                    return false;
                }
                if (a.this.f11387i) {
                    androidx.compose.foundation.internal.g.i("Should not execute nested prefetch on canceled request");
                }
                Trace.beginSection("compose:lazy:prefetch:update_nested_prefetch_count");
                try {
                    List<t1> list = this.f11398a;
                    int size = list.size();
                    for (int i11 = 0; i11 < size; i11++) {
                        list.get(i11).u(i10);
                    }
                    Unit unit = Unit.f107790a;
                    Trace.endSection();
                    Trace.beginSection("compose:lazy:prefetch:nested");
                    while (this.f11400c < this.f11398a.size()) {
                        try {
                            if (this.f11399b[this.f11400c] == null) {
                                if (g3Var.a() <= 0) {
                                    Trace.endSection();
                                    return true;
                                }
                                List<f3>[] listArr = this.f11399b;
                                int i12 = this.f11400c;
                                listArr[i12] = this.f11398a.get(i12).b();
                            }
                            List<f3> list2 = this.f11399b[this.f11400c];
                            Intrinsics.m(list2);
                            while (this.f11401d < list2.size()) {
                                f3 f3Var = list2.get(this.f11401d);
                                if (z10) {
                                    a aVar = f3Var instanceof a ? (a) f3Var : null;
                                    if (aVar != null) {
                                        aVar.c();
                                    }
                                }
                                this.f11402e = true;
                                if (f3Var.d(g3Var)) {
                                    Trace.endSection();
                                    return true;
                                }
                                this.f11401d++;
                            }
                            this.f11401d = 0;
                            this.f11400c++;
                        } finally {
                            Trace.endSection();
                        }
                    }
                    Unit unit2 = Unit.f107790a;
                    Trace.endSection();
                    return false;
                } catch (Throwable th) {
                    throw th;
                }
            }

            public final boolean d() {
                return this.f11402e;
            }

            public final void e(boolean z10) {
                this.f11402e = z10;
            }
        }

        public /* synthetic */ a(d3 d3Var, int i10, long j10, e3 e3Var, j3 j3Var, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
            this(d3Var, i10, j10, e3Var, j3Var, function1);
        }

        private final void h() {
            m3.a aVar = this.f11385g;
            if (aVar != null) {
                aVar.cancel();
            }
            this.f11385g = null;
            m3.b bVar = this.f11384f;
            if (bVar != null) {
                bVar.dispose();
            }
            this.f11384f = null;
            this.f11391m = null;
        }

        /* JADX WARN: Removed duplicated region for block: B:36:0x00b0  */
        /* JADX WARN: Removed duplicated region for block: B:48:0x00df  */
        /* JADX WARN: Removed duplicated region for block: B:56:0x00ff  */
        /* JADX WARN: Removed duplicated region for block: B:58:0x0103  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x010e  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x0112  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        private final boolean i(g3 g3Var) {
            C0084a c0084a;
            androidx.compose.ui.util.b.b("compose:lazy:prefetch:execute:item", this.f11379a);
            t0 t0VarInvoke = d3.this.f11374a.d().invoke();
            if (!this.f11387i) {
                int iA = t0VarInvoke.a();
                int i10 = this.f11379a;
                if (i10 >= 0 && i10 < iA) {
                    Object objG0 = t0VarInvoke.g0(i10);
                    Object obj = this.f11389k;
                    if (obj != null && !objG0.equals(obj)) {
                        h();
                        return false;
                    }
                    Object objI0 = t0VarInvoke.i0(this.f11379a);
                    c cVarA = this.f11380b.a(objI0);
                    boolean zJ = j();
                    p(g3Var.a());
                    if (!j()) {
                        if (androidx.compose.foundation.k2.f9693e) {
                            if (s(this.f11393o, cVarA.i() + cVarA.h())) {
                                Trace.beginSection("compose:lazy:prefetch:compose");
                                try {
                                    n(g3Var, objG0, objI0, cVarA);
                                    Unit unit = Unit.f107790a;
                                } finally {
                                }
                            }
                        } else if (s(this.f11393o, cVarA.e())) {
                            Trace.beginSection("compose:lazy:prefetch:compose");
                            try {
                                l(objG0, objI0);
                                Unit unit2 = Unit.f107790a;
                                Trace.endSection();
                                t();
                                cVarA.k(this.f11394p);
                            } finally {
                            }
                        }
                        if (j()) {
                        }
                    } else if (this.f11385g == null) {
                        if (this.f11390l) {
                            c0084a = this.f11391m;
                            if (!(c0084a == null ? c0084a.c(g3Var, cVarA.g(), this.f11392n) : false)) {
                                C0084a c0084a2 = this.f11391m;
                                if (c0084a2 != null && c0084a2.d()) {
                                    t();
                                    androidx.compose.ui.util.b.b("compose:lazy:prefetch:execute:item", this.f11379a);
                                    C0084a c0084a3 = this.f11391m;
                                    if (c0084a3 != null) {
                                        c0084a3.e(false);
                                    }
                                }
                                androidx.compose.ui.unit.c cVar = this.f11383e;
                                if (!this.f11386h && cVar != null) {
                                    if ((!d3.this.g() || zJ) && s(this.f11393o, cVarA.f())) {
                                        Trace.beginSection("compose:lazy:prefetch:measure");
                                        try {
                                            m(cVar.x());
                                            Unit unit3 = Unit.f107790a;
                                            Trace.endSection();
                                            t();
                                            cVarA.l(this.f11394p);
                                            Function1<t1.c, Unit> function1 = this.f11382d;
                                            if (function1 != null) {
                                                function1.invoke(this);
                                            }
                                        } finally {
                                        }
                                    }
                                }
                                C0084a c0084a4 = this.f11391m;
                                if (this.f11386h && this.f11390l && c0084a4 != null) {
                                    int iA2 = c0084a4.a();
                                    cVarA.m(iA2);
                                    if (c0084a4.b() < iA2) {
                                        cVarA.c();
                                    }
                                }
                                return false;
                            }
                        } else if (this.f11393o > 0) {
                            Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                            try {
                                this.f11391m = q();
                                this.f11390l = true;
                                Unit unit4 = Unit.f107790a;
                                c0084a = this.f11391m;
                                if (!(c0084a == null ? c0084a.c(g3Var, cVarA.g(), this.f11392n) : false)) {
                                }
                            } finally {
                            }
                        }
                    } else if (s(this.f11393o, cVarA.d())) {
                        Trace.beginSection("compose:lazy:prefetch:apply");
                        try {
                            k();
                            Unit unit5 = Unit.f107790a;
                            Trace.endSection();
                            t();
                            cVarA.j(this.f11394p);
                            if (this.f11390l) {
                            }
                        } finally {
                        }
                    }
                    return true;
                }
            }
            h();
            return false;
        }

        private final boolean j() {
            m3.a aVar;
            return this.f11388j || ((aVar = this.f11385g) != null && aVar.b());
        }

        private final void k() {
            m3.a aVar = this.f11385g;
            if (aVar == null) {
                throw new IllegalArgumentException("Nothing to apply!");
            }
            this.f11384f = aVar.apply();
            this.f11385g = null;
            this.f11388j = true;
        }

        private final void l(Object obj, Object obj2) {
            if (!(this.f11384f == null)) {
                androidx.compose.foundation.internal.g.g("Request was already composed!");
            }
            Function2<androidx.compose.runtime.h0, Integer, Unit> function2B = d3.this.f11374a.b(this.f11379a, obj, obj2);
            this.f11389k = obj;
            this.f11384f = d3.this.f11375b.j(obj, function2B);
            this.f11388j = true;
        }

        private final void m(long j10) {
            if (this.f11387i) {
                androidx.compose.foundation.internal.g.g("Callers should check whether the request is still valid before calling performMeasure()");
            }
            if (this.f11386h) {
                androidx.compose.foundation.internal.g.g("Request was already measured!");
            }
            this.f11386h = true;
            m3.b bVar = this.f11384f;
            if (bVar == null) {
                throw androidx.compose.foundation.internal.f.a("performComposition() must be called before performMeasure()");
            }
            int iA = bVar.a();
            for (int i10 = 0; i10 < iA; i10++) {
                bVar.d(i10, j10);
            }
        }

        private final void n(g3 g3Var, Object obj, Object obj2, final c cVar) {
            m3.a aVarD = this.f11385g;
            if (aVarD == null) {
                d3 d3Var = d3.this;
                aVarD = d3Var.f11375b.d(obj, d3Var.f11374a.b(this.f11379a, obj, obj2));
                this.f11385g = aVarD;
                this.f11389k = obj;
            }
            this.f11396r = false;
            while (!aVarD.b() && !this.f11396r) {
                aVarD.c(new p7() { // from class: androidx.compose.foundation.lazy.layout.c3
                    @Override // androidx.compose.runtime.p7
                    public final boolean a() {
                        return d3.a.o(this.f11360a, cVar);
                    }
                });
            }
            t();
            if (this.f11396r) {
                cVar.n(this.f11394p);
            } else {
                cVar.o(this.f11394p);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean o(a aVar, c cVar) {
            if (!aVar.f11396r) {
                aVar.t();
                cVar.o(aVar.f11394p);
                aVar.f11396r = !aVar.s(aVar.f11393o, cVar.h() + cVar.i());
            }
            return aVar.f11396r;
        }

        private final void p(long j10) {
            this.f11393o = j10;
            TimeSource.Monotonic.f108902b.getClass();
            this.f11395q = MonotonicTimeSource.f108897b.e();
            this.f11394p = 0L;
            androidx.compose.ui.util.b.b("compose:lazy:prefetch:available_time_nanos", j10);
        }

        private final C0084a q() {
            m3.b bVar = this.f11384f;
            if (bVar == null) {
                throw androidx.compose.foundation.internal.f.a("Should precompose before resolving nested prefetch states");
            }
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            bVar.c("androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode", new Function1() { // from class: androidx.compose.foundation.lazy.layout.b3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return d3.a.r(objectRef, (androidx.compose.ui.node.r2) obj);
                }
            });
            List list = (List) objectRef.f108336a;
            if (list != null) {
                return new C0084a(list);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final r2.a.EnumC0258a r(Ref.ObjectRef objectRef, androidx.compose.ui.node.r2 r2Var) {
            T tU;
            Intrinsics.n(r2Var, "null cannot be cast to non-null type androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode");
            t1 t1VarGc = ((p3) r2Var).gc();
            List list = (List) objectRef.f108336a;
            if (list != null) {
                list.add(t1VarGc);
                tU = list;
            } else {
                tU = CollectionsKt.U(t1VarGc);
            }
            objectRef.f108336a = tU;
            return r2.a.EnumC0258a.SkipSubtreeAndContinueTraversal;
        }

        private final boolean s(long j10, long j11) {
            if (this.f11392n) {
                j11 = 0;
            }
            return j10 > j11;
        }

        private final void t() {
            TimeSource.Monotonic.f108902b.getClass();
            long jE = MonotonicTimeSource.f108897b.e();
            long jW = Duration.w(TimeSource.Monotonic.ValueTimeMark.n(jE, this.f11395q));
            this.f11394p = jW;
            long j10 = this.f11393o - jW;
            this.f11393o = j10;
            this.f11395q = jE;
            androidx.compose.ui.util.b.b("compose:lazy:prefetch:available_time_nanos", j10);
        }

        @Override // androidx.compose.foundation.lazy.layout.t1.c
        public int a() {
            m3.b bVar = this.f11384f;
            if (bVar != null) {
                return bVar.a();
            }
            return 0;
        }

        @Override // androidx.compose.foundation.lazy.layout.t1.c
        public long b(int i10) {
            m3.b bVar = this.f11384f;
            if (bVar != null) {
                return bVar.b(i10);
            }
            androidx.compose.ui.unit.v.f37266b.getClass();
            return androidx.compose.ui.unit.v.f37267c;
        }

        @Override // androidx.compose.foundation.lazy.layout.t1.b
        public void c() {
            this.f11392n = true;
        }

        @Override // androidx.compose.foundation.lazy.layout.t1.b
        public void cancel() {
            if (this.f11387i) {
                return;
            }
            this.f11387i = true;
            h();
        }

        @Override // androidx.compose.foundation.lazy.layout.f3
        public boolean d(@qd.l g3 g3Var) {
            boolean zI;
            if (!d3.this.f11377d) {
                return false;
            }
            if (this.f11392n) {
                Trace.beginSection("compose:lazy:prefetch:execute:urgent");
                try {
                    zI = i(g3Var);
                } finally {
                    Trace.endSection();
                }
            } else {
                zI = i(g3Var);
            }
            androidx.compose.ui.util.b.b("compose:lazy:prefetch:execute:item", -1L);
            return zI;
        }

        @Override // androidx.compose.foundation.lazy.layout.t1.c
        public int getIndex() {
            return this.f11379a;
        }

        @qd.l
        public String toString() {
            StringBuilder sb2 = new StringBuilder("HandleAndRequestImpl { index = ");
            sb2.append(this.f11379a);
            sb2.append(", constraints = ");
            sb2.append(this.f11383e);
            sb2.append(", isComposed = ");
            sb2.append(j());
            sb2.append(", isMeasured = ");
            sb2.append(this.f11386h);
            sb2.append(", isCanceled = ");
            return androidx.appcompat.app.h.a(sb2, this.f11387i, " }");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(int i10, @qd.l e3 e3Var, @qd.m j3 j3Var, @qd.m Function1<? super t1.c, Unit> function1) {
            this.f11379a = i10;
            this.f11380b = e3Var;
            this.f11381c = j3Var;
            this.f11382d = function1;
            TimeSource.Monotonic.f108902b.getClass();
            this.f11395q = MonotonicTimeSource.f108897b.e();
        }

        private a(d3 d3Var, int i10, long j10, e3 e3Var, j3 j3Var, Function1<? super t1.c, Unit> function1) {
            this(i10, e3Var, j3Var, function1);
            this.f11383e = androidx.compose.ui.unit.c.a(j10);
        }
    }

    public d3(@qd.l p0 p0Var, @qd.l androidx.compose.ui.layout.m3 m3Var, @qd.l h3 h3Var) {
        this.f11374a = p0Var;
        this.f11375b = m3Var;
        this.f11376c = h3Var;
    }

    @androidx.annotation.m1
    public static /* synthetic */ void h() {
    }

    @qd.l
    public final f3 d(int i10, @qd.l e3 e3Var) {
        h3 h3Var = this.f11376c;
        return new a(i10, e3Var, h3Var instanceof j3 ? (j3) h3Var : null, null);
    }

    @qd.l
    public final f3 e(int i10, long j10, @qd.l e3 e3Var) {
        h3 h3Var = this.f11376c;
        return new a(this, i10, j10, e3Var, h3Var instanceof j3 ? (j3) h3Var : null, null, null);
    }

    public final void f(@qd.l h3 h3Var, @qd.l f3 f3Var, boolean z10) {
        if (!(h3Var instanceof j3)) {
            h3Var.a(f3Var);
        } else if (z10) {
            ((j3) h3Var).b(f3Var);
        } else {
            ((j3) h3Var).c(f3Var);
        }
    }

    public final boolean g() {
        return this.f11378e;
    }

    public final void i() {
        this.f11377d = false;
    }

    @qd.l
    public final t1.b j(int i10, boolean z10, @qd.l e3 e3Var) {
        h3 h3Var = this.f11376c;
        a aVar = new a(i10, e3Var, h3Var instanceof j3 ? (j3) h3Var : null, null);
        f(this.f11376c, aVar, z10);
        androidx.compose.ui.util.b.b("compose:lazy:schedule_prefetch:index", i10);
        return aVar;
    }

    @qd.l
    public final t1.b k(int i10, long j10, @qd.l e3 e3Var, boolean z10, @qd.m Function1<? super t1.c, Unit> function1) {
        h3 h3Var = this.f11376c;
        a aVar = new a(this, i10, j10, e3Var, h3Var instanceof j3 ? (j3) h3Var : null, function1, null);
        f(this.f11376c, aVar, z10);
        androidx.compose.ui.util.b.b("compose:lazy:schedule_prefetch:index", i10);
        return aVar;
    }

    public final void l(boolean z10) {
        this.f11378e = z10;
    }
}