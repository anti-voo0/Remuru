package coil3.compose;

import android.os.Trace;
import androidx.compose.runtime.a6;
import androidx.compose.runtime.a9;
import androidx.compose.runtime.b5;
import androidx.compose.runtime.e5;
import androidx.compose.runtime.f7;
import androidx.compose.runtime.internal.y0;
import androidx.compose.runtime.t8;
import androidx.compose.ui.graphics.i2;
import coil3.request.f;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.n0;
import kotlinx.coroutines.flow.o0;
import kotlinx.coroutines.flow.x0;
import kotlinx.coroutines.flow.z0;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.m2;
import kotlinx.coroutines.r0;

/* JADX INFO: compiled from: AsyncImagePainter.kt */
/* JADX INFO: loaded from: classes3.dex */
@a9
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 Z2\u00020\u00012\u00020\u0002:\u0003\u001e|\u001aB\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\u000b\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0013\u0010\u0013\u001a\u00020\r*\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0013\u0010\u0016\u001a\u00020\u000f*\u00020\u0015H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u0018H\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u000fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\"\u0010!J\u000f\u0010#\u001a\u00020\u000fH\u0016¢\u0006\u0004\b#\u0010!J\r\u0010$\u001a\u00020\u000f¢\u0006\u0004\b$\u0010!R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020&0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u001a\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000f0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010(R/\u00102\u001a\u0004\u0018\u00010\u00012\b\u0010,\u001a\u0004\u0018\u00010\u00018B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R+\u0010\u0019\u001a\u00020\u00182\u0006\u0010,\u001a\u00020\u00188B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R/\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010,\u001a\u0004\u0018\u00010\u001c8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010-\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R(\u0010C\u001a\u0004\u0018\u00010=2\b\u0010>\u001a\u0004\u0018\u00010=8\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\b?\u0010@\"\u0004\bA\u0010BR\"\u0010K\u001a\u00020D8\u0000@\u0000X\u0080.¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR.\u0010S\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r0L8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bO\u0010P\"\u0004\bQ\u0010RR0\u0010W\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000f\u0018\u00010L8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bT\u0010N\u001a\u0004\bU\u0010P\"\u0004\bV\u0010RR\"\u0010^\u001a\u00020X8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b#\u0010Y\u001a\u0004\bZ\u0010[\"\u0004\b\\\u0010]R\"\u0010e\u001a\u00020_8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b`\u00107\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR$\u0010m\u001a\u0004\u0018\u00010f8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR \u0010s\u001a\b\u0012\u0004\u0012\u00020\u00030n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010rR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030t8\u0006¢\u0006\f\n\u0004\b5\u0010u\u001a\u0004\bv\u0010wR\u001a\u0010x\u001a\b\u0012\u0004\u0012\u00020\r0n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010pR\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0t8\u0006¢\u0006\f\n\u0004\b\"\u0010u\u001a\u0004\by\u0010wR\u0014\u0010{\u001a\u00020&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b*\u0010z¨\u0006}"}, d2 = {"Lcoil3/compose/g;", "Landroidx/compose/ui/graphics/painter/e;", "Landroidx/compose/runtime/f7;", "Lcoil3/compose/g$b;", "input", "<init>", "(Lcoil3/compose/g$b;)V", "Lcoil3/request/f;", "request", "", "isPreview", "T", "(Lcoil3/request/f;Z)Lcoil3/request/f;", "Lcoil3/compose/g$c;", "state", "", "U", "(Lcoil3/compose/g$c;)V", "Lcoil3/request/l;", "S", "(Lcoil3/request/l;)Lcoil3/compose/g$c;", "Landroidx/compose/ui/graphics/drawscope/f;", "l", "(Landroidx/compose/ui/graphics/drawscope/f;)V", "", "alpha", "a", "(F)Z", "Landroidx/compose/ui/graphics/i2;", "colorFilter", "b", "(Landroidx/compose/ui/graphics/i2;)Z", "j", "()V", "w", "q", "H", "Lkotlinx/coroutines/flow/h0;", "Lo0/n;", "h", "Lkotlinx/coroutines/flow/h0;", "drawSize", "i", "restartSignal", "<set-?>", "Landroidx/compose/runtime/e5;", "B", "()Landroidx/compose/ui/graphics/painter/e;", "N", "(Landroidx/compose/ui/graphics/painter/e;)V", "painter", "k", "Landroidx/compose/runtime/b5;", "u", "()F", "I", "(F)V", "v", "()Landroidx/compose/ui/graphics/i2;", "J", "(Landroidx/compose/ui/graphics/i2;)V", "Lkotlinx/coroutines/m2;", "value", "m", "Lkotlinx/coroutines/m2;", "P", "(Lkotlinx/coroutines/m2;)V", "rememberJob", "Lkotlinx/coroutines/r0;", "n", "Lkotlinx/coroutines/r0;", "D", "()Lkotlinx/coroutines/r0;", "Q", "(Lkotlinx/coroutines/r0;)V", "scope", "Lkotlin/Function1;", "o", "Lkotlin/jvm/functions/Function1;", "F", "()Lkotlin/jvm/functions/Function1;", "R", "(Lkotlin/jvm/functions/Function1;)V", "transform", "p", "A", "M", "onState", "Landroidx/compose/ui/layout/n;", "Landroidx/compose/ui/layout/n;", "x", "()Landroidx/compose/ui/layout/n;", "K", "(Landroidx/compose/ui/layout/n;)V", "contentScale", "Landroidx/compose/ui/graphics/c3;", "r", "y", "()I", "L", "(I)V", "filterQuality", "Lcoil3/compose/j;", "s", "Lcoil3/compose/j;", "C", "()Lcoil3/compose/j;", "O", "(Lcoil3/compose/j;)V", "previewHandler", "Lkotlinx/coroutines/flow/i0;", "t", "Lkotlinx/coroutines/flow/i0;", "G", "()Lkotlinx/coroutines/flow/i0;", "_input", "Lkotlinx/coroutines/flow/x0;", "Lkotlinx/coroutines/flow/x0;", "z", "()Lkotlinx/coroutines/flow/x0;", "_state", "E", "()J", "intrinsicSize", "c", "coil-compose-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAsyncImagePainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncImagePainter.kt\ncoil3/compose/AsyncImagePainter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 4 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 5 AndroidTrace.android.kt\nandroidx/compose/ui/util/AndroidTrace_androidKt\n+ 6 ImageRequest.kt\ncoil3/request/ImageRequest$Builder\n*L\n1#1,427:1\n1#2:428\n81#3:429\n107#3,2:430\n81#3:435\n107#3,2:436\n79#4:432\n112#4,2:433\n26#5,5:438\n377#6,9:443\n*S KotlinDebug\n*F\n+ 1 AsyncImagePainter.kt\ncoil3/compose/AsyncImagePainter\n*L\n172#1:429\n172#1:430,2\n174#1:435\n174#1:436,2\n173#1:432\n173#1:433,2\n219#1:438,5\n271#1:443,9\n*E\n"})
public final class g extends androidx.compose.ui.graphics.painter.e implements f7 {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f68727y = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.h0<o0.n> f68729h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.h0<Unit> f68730i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.l
    private final e5 f68731j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.l
    private final b5 f68732k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.l
    private final e5 f68733l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private m2 f68734m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public r0 f68735n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @qd.l
    private Function1<? super c, ? extends c> f68736o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.m
    private Function1<? super c, Unit> f68737p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.l
    private androidx.compose.ui.layout.n f68738q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f68739r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.m
    private j f68740s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.i0<b> f68741t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @qd.l
    private final x0<b> f68742u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private final kotlinx.coroutines.flow.i0<c> f68743v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @qd.l
    private final x0<c> f68744w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @qd.l
    public static final a f68726x = new a();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @qd.l
    private static final Function1<c, c> f68728z = new coil3.compose.f();

    /* JADX INFO: compiled from: AsyncImagePainter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R#\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcoil3/compose/g$a;", "", "<init>", "()V", "Lkotlin/Function1;", "Lcoil3/compose/g$c;", "DefaultTransform", "Lkotlin/jvm/functions/Function1;", "a", "()Lkotlin/jvm/functions/Function1;", "coil-compose-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        @qd.l
        public final Function1<c, c> a() {
            return g.f68728z;
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: AsyncImagePainter.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0014\u0010\u0019¨\u0006\u001a"}, d2 = {"Lcoil3/compose/g$b;", "", "Lcoil3/t;", "imageLoader", "Lcoil3/request/f;", "request", "Lcoil3/compose/e;", "modelEqualityDelegate", "<init>", "(Lcoil3/t;Lcoil3/request/f;Lcoil3/compose/e;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Lcoil3/t;", "()Lcoil3/t;", "b", "Lcoil3/request/f;", "c", "()Lcoil3/request/f;", "Lcoil3/compose/e;", "()Lcoil3/compose/e;", "coil-compose-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @y0(parameters = 1)
    public static final class b {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f68745d = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private final coil3.t f68746a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.l
        private final coil3.request.f f68747b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @qd.l
        private final coil3.compose.e f68748c;

        public b(@qd.l coil3.t tVar, @qd.l coil3.request.f fVar, @qd.l coil3.compose.e eVar) {
            this.f68746a = tVar;
            this.f68747b = fVar;
            this.f68748c = eVar;
        }

        @qd.l
        public final coil3.t a() {
            return this.f68746a;
        }

        @qd.l
        public final coil3.compose.e b() {
            return this.f68748c;
        }

        @qd.l
        public final coil3.request.f c() {
            return this.f68747b;
        }

        public boolean equals(@qd.m Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.g(this.f68746a, bVar.f68746a) && Intrinsics.g(this.f68748c, bVar.f68748c) && this.f68748c.equals(this.f68747b, bVar.f68747b);
        }

        public int hashCode() {
            return this.f68748c.hashCode(this.f68747b) + ((this.f68748c.hashCode() + (this.f68746a.hashCode() * 31)) * 31);
        }

        @qd.l
        public String toString() {
            return "Input(imageLoader=" + this.f68746a + ", request=" + this.f68747b + ", modelEqualityDelegate=" + this.f68748c + ')';
        }
    }

    /* JADX INFO: compiled from: AsyncImagePainter.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0003\u0006\u0007\bR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0001\u0004\t\n\u000b\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\rÀ\u0006\u0001"}, d2 = {"Lcoil3/compose/g$c;", "", "Landroidx/compose/ui/graphics/painter/e;", "a", "()Landroidx/compose/ui/graphics/painter/e;", "painter", "c", "d", "b", "Lcoil3/compose/g$c$a;", "Lcoil3/compose/g$c$b;", "Lcoil3/compose/g$c$c;", "Lcoil3/compose/g$c$d;", "coil-compose-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public interface c {

        /* JADX INFO: compiled from: AsyncImagePainter.kt */
        @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcoil3/compose/g$c$a;", "Lcoil3/compose/g$c;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroidx/compose/ui/graphics/painter/e;", "a", "()Landroidx/compose/ui/graphics/painter/e;", "painter", "coil-compose-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @y0(parameters = 1)
        public static final class a implements c {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @qd.l
            public static final a f68749a = new a();

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final int f68750b = 0;

            private a() {
            }

            @Override // coil3.compose.g.c
            @qd.m
            public androidx.compose.ui.graphics.painter.e a() {
                return null;
            }

            public boolean equals(@qd.m Object obj) {
                return this == obj || (obj instanceof a);
            }

            public int hashCode() {
                return -1625786264;
            }

            @qd.l
            public String toString() {
                return "Empty";
            }
        }

        /* JADX INFO: compiled from: AsyncImagePainter.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0012\u0010\b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcoil3/compose/g$c$b;", "Lcoil3/compose/g$c;", "Landroidx/compose/ui/graphics/painter/e;", "painter", "Lcoil3/request/e;", "result", "<init>", "(Landroidx/compose/ui/graphics/painter/e;Lcoil3/request/e;)V", "b", "()Landroidx/compose/ui/graphics/painter/e;", "c", "()Lcoil3/request/e;", "d", "(Landroidx/compose/ui/graphics/painter/e;Lcoil3/request/e;)Lcoil3/compose/g$c$b;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/compose/ui/graphics/painter/e;", "Lcoil3/request/e;", "f", "coil-compose-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @y0(parameters = 0)
        public static final class b implements c {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final int f68751c = 8;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @qd.m
            private final androidx.compose.ui.graphics.painter.e f68752a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @qd.l
            private final coil3.request.e f68753b;

            public b(@qd.m androidx.compose.ui.graphics.painter.e eVar, @qd.l coil3.request.e eVar2) {
                this.f68752a = eVar;
                this.f68753b = eVar2;
            }

            public static b e(b bVar, androidx.compose.ui.graphics.painter.e eVar, coil3.request.e eVar2, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    eVar = bVar.f68752a;
                }
                if ((i10 & 2) != 0) {
                    eVar2 = bVar.f68753b;
                }
                bVar.getClass();
                return new b(eVar, eVar2);
            }

            @Override // coil3.compose.g.c
            @qd.m
            public androidx.compose.ui.graphics.painter.e a() {
                return this.f68752a;
            }

            @qd.m
            public final androidx.compose.ui.graphics.painter.e b() {
                return this.f68752a;
            }

            @qd.l
            public final coil3.request.e c() {
                return this.f68753b;
            }

            @qd.l
            public final b d(@qd.m androidx.compose.ui.graphics.painter.e eVar, @qd.l coil3.request.e eVar2) {
                return new b(eVar, eVar2);
            }

            public boolean equals(@qd.m Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return Intrinsics.g(this.f68752a, bVar.f68752a) && Intrinsics.g(this.f68753b, bVar.f68753b);
            }

            @qd.l
            public final coil3.request.e f() {
                return this.f68753b;
            }

            public int hashCode() {
                androidx.compose.ui.graphics.painter.e eVar = this.f68752a;
                return this.f68753b.hashCode() + ((eVar == null ? 0 : eVar.hashCode()) * 31);
            }

            @qd.l
            public String toString() {
                return "Error(painter=" + this.f68752a + ", result=" + this.f68753b + ')';
            }
        }

        /* JADX INFO: renamed from: coil3.compose.g$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AsyncImagePainter.kt */
        @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001c\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0017"}, d2 = {"Lcoil3/compose/g$c$c;", "Lcoil3/compose/g$c;", "Landroidx/compose/ui/graphics/painter/e;", "painter", "<init>", "(Landroidx/compose/ui/graphics/painter/e;)V", "b", "()Landroidx/compose/ui/graphics/painter/e;", "c", "(Landroidx/compose/ui/graphics/painter/e;)Lcoil3/compose/g$c$c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/compose/ui/graphics/painter/e;", "coil-compose-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @y0(parameters = 0)
        public static final class C0683c implements c {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public static final int f68754b = 8;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @qd.m
            private final androidx.compose.ui.graphics.painter.e f68755a;

            public C0683c(@qd.m androidx.compose.ui.graphics.painter.e eVar) {
                this.f68755a = eVar;
            }

            public static C0683c d(C0683c c0683c, androidx.compose.ui.graphics.painter.e eVar, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    eVar = c0683c.f68755a;
                }
                c0683c.getClass();
                return new C0683c(eVar);
            }

            @Override // coil3.compose.g.c
            @qd.m
            public androidx.compose.ui.graphics.painter.e a() {
                return this.f68755a;
            }

            @qd.m
            public final androidx.compose.ui.graphics.painter.e b() {
                return this.f68755a;
            }

            @qd.l
            public final C0683c c(@qd.m androidx.compose.ui.graphics.painter.e eVar) {
                return new C0683c(eVar);
            }

            public boolean equals(@qd.m Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0683c) && Intrinsics.g(this.f68755a, ((C0683c) obj).f68755a);
            }

            public int hashCode() {
                androidx.compose.ui.graphics.painter.e eVar = this.f68755a;
                if (eVar == null) {
                    return 0;
                }
                return eVar.hashCode();
            }

            @qd.l
            public String toString() {
                return "Loading(painter=" + this.f68755a + ')';
            }
        }

        /* JADX INFO: compiled from: AsyncImagePainter.kt */
        @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ$\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, d2 = {"Lcoil3/compose/g$c$d;", "Lcoil3/compose/g$c;", "Landroidx/compose/ui/graphics/painter/e;", "painter", "Lcoil3/request/t;", "result", "<init>", "(Landroidx/compose/ui/graphics/painter/e;Lcoil3/request/t;)V", "b", "()Landroidx/compose/ui/graphics/painter/e;", "c", "()Lcoil3/request/t;", "d", "(Landroidx/compose/ui/graphics/painter/e;Lcoil3/request/t;)Lcoil3/compose/g$c$d;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/compose/ui/graphics/painter/e;", "Lcoil3/request/t;", "f", "coil-compose-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
        @y0(parameters = 0)
        public static final class d implements c {

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public static final int f68756c = 8;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @qd.l
            private final androidx.compose.ui.graphics.painter.e f68757a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @qd.l
            private final coil3.request.t f68758b;

            public d(@qd.l androidx.compose.ui.graphics.painter.e eVar, @qd.l coil3.request.t tVar) {
                this.f68757a = eVar;
                this.f68758b = tVar;
            }

            public static d e(d dVar, androidx.compose.ui.graphics.painter.e eVar, coil3.request.t tVar, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    eVar = dVar.f68757a;
                }
                if ((i10 & 2) != 0) {
                    tVar = dVar.f68758b;
                }
                dVar.getClass();
                return new d(eVar, tVar);
            }

            @Override // coil3.compose.g.c
            @qd.l
            public androidx.compose.ui.graphics.painter.e a() {
                return this.f68757a;
            }

            @qd.l
            public final androidx.compose.ui.graphics.painter.e b() {
                return this.f68757a;
            }

            @qd.l
            public final coil3.request.t c() {
                return this.f68758b;
            }

            @qd.l
            public final d d(@qd.l androidx.compose.ui.graphics.painter.e eVar, @qd.l coil3.request.t tVar) {
                return new d(eVar, tVar);
            }

            public boolean equals(@qd.m Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof d)) {
                    return false;
                }
                d dVar = (d) obj;
                return Intrinsics.g(this.f68757a, dVar.f68757a) && Intrinsics.g(this.f68758b, dVar.f68758b);
            }

            @qd.l
            public final coil3.request.t f() {
                return this.f68758b;
            }

            public int hashCode() {
                return this.f68758b.hashCode() + (this.f68757a.hashCode() * 31);
            }

            @qd.l
            public String toString() {
                return "Success(painter=" + this.f68757a + ", result=" + this.f68758b + ')';
            }
        }

        @qd.m
        androidx.compose.ui.graphics.painter.e a();
    }

    /* JADX INFO: compiled from: AsyncImagePainter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "coil3.compose.AsyncImagePainter$onRemembered$1$1", f = "AsyncImagePainter.kt", i = {}, l = {230}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nAsyncImagePainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncImagePainter.kt\ncoil3/compose/AsyncImagePainter$onRemembered$1$1\n+ 2 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt\n*L\n1#1,427:1\n189#2:428\n*S KotlinDebug\n*F\n+ 1 AsyncImagePainter.kt\ncoil3/compose/AsyncImagePainter$onRemembered$1$1\n*L\n227#1:428\n*E\n"})
    static final class d extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f68759a;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ j f68761c;

        /* JADX INFO: compiled from: AsyncImagePainter.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcoil3/compose/g$b;", "it", "Lcoil3/compose/g$c;", "<anonymous>", "(Lcoil3/compose/g$b;)Lcoil3/compose/g$c;"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "coil3.compose.AsyncImagePainter$onRemembered$1$1$2", f = "AsyncImagePainter.kt", i = {}, l = {229}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<b, Continuation<? super c>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f68762a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f68763b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ g f68764c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ j f68765d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(g gVar, j jVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f68764c = gVar;
                this.f68765d = jVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f68764c, this.f68765d, continuation);
                aVar.f68763b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f68762a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                    return obj;
                }
                ResultKt.n(obj);
                b bVar = (b) this.f68763b;
                coil3.request.f fVarT = this.f68764c.T(bVar.c(), true);
                j jVar = this.f68765d;
                coil3.t tVarA = bVar.a();
                this.f68762a = 1;
                Object objA = jVar.a(tVarA, fVarT, this);
                return objA == coroutineSingletons ? coroutineSingletons : objA;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(b bVar, Continuation<? super c> continuation) {
                return ((a) create(bVar, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: AsyncImagePainter.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        /* synthetic */ class b implements kotlinx.coroutines.flow.j, FunctionAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ g f68766a;

            b(g gVar) {
                this.f68766a = gVar;
            }

            @Override // kotlinx.coroutines.flow.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(c cVar, Continuation<? super Unit> continuation) {
                this.f68766a.U(cVar);
                Unit unit = Unit.f107790a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                return unit;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof kotlinx.coroutines.flow.j) && (obj instanceof FunctionAdapter)) {
                    return Intrinsics.g(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                }
                return false;
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function<?> getFunctionDelegate() {
                return new AdaptedFunctionReference(2, this.f68766a, g.class, "updateState", "updateState(Lcoil3/compose/AsyncImagePainter$State;)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        /* JADX INFO: compiled from: Merge.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\t\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0015\u0010\u0006\u001a\u00118\u0001¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005H\n¨\u0006\b"}, d2 = {"R", "T", "Lkotlinx/coroutines/flow/j;", "Lkotlin/ParameterName;", "name", "value", "it", "", "kotlinx/coroutines/flow/z$b", "<anonymous>"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "coil3.compose.AsyncImagePainter$onRemembered$1$1$invokeSuspend$$inlined$flatMapLatest$1", f = "AsyncImagePainter.kt", i = {}, l = {189}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nMerge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1\n+ 2 AsyncImagePainter.kt\ncoil3/compose/AsyncImagePainter$onRemembered$1$1\n*L\n1#1,189:1\n227#2:190\n*E\n"})
        public static final class c extends SuspendLambda implements Function3<kotlinx.coroutines.flow.j<? super b>, Unit, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f68767a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f68768b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f68769c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ g f68770d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Continuation continuation, g gVar) {
                super(3, continuation);
                this.f68770d = gVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f68767a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    kotlinx.coroutines.flow.j jVar = (kotlinx.coroutines.flow.j) this.f68768b;
                    kotlinx.coroutines.flow.i0<b> i0VarG = this.f68770d.G();
                    this.f68767a = 1;
                    if (kotlinx.coroutines.flow.k.m0(jVar, i0VarG, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object r(kotlinx.coroutines.flow.j<? super b> jVar, Unit unit, Continuation<? super Unit> continuation) {
                c cVar = new c(continuation, this.f68770d);
                cVar.f68768b = jVar;
                cVar.f68769c = unit;
                return cVar.invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(j jVar, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f68761c = jVar;
        }

        public static final /* synthetic */ Object j(g gVar, c cVar, Continuation continuation) {
            gVar.U(cVar);
            return Unit.f107790a;
        }

        private static final /* synthetic */ Object n(g gVar, c cVar, Continuation continuation) {
            gVar.U(cVar);
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return g.this.new d(this.f68761c, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f68759a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.flow.i iVarW0 = kotlinx.coroutines.flow.k.W0(kotlinx.coroutines.flow.k.c2(g.this.f68730i, new c(null, g.this)), new a(g.this, this.f68761c, null));
                b bVar = new b(g.this);
                this.f68759a = 1;
                if (((kotlinx.coroutines.flow.internal.g) iVarW0).collect(bVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((d) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: AsyncImagePainter.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/r0;", "", "<anonymous>", "(Lkotlinx/coroutines/r0;)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "coil3.compose.AsyncImagePainter$onRemembered$1$2", f = "AsyncImagePainter.kt", i = {}, l = {238}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nAsyncImagePainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncImagePainter.kt\ncoil3/compose/AsyncImagePainter$onRemembered$1$2\n+ 2 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt\n*L\n1#1,427:1\n189#2:428\n*S KotlinDebug\n*F\n+ 1 AsyncImagePainter.kt\ncoil3/compose/AsyncImagePainter$onRemembered$1$2\n*L\n235#1:428\n*E\n"})
    static final class e extends SuspendLambda implements Function2<r0, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f68771a;

        /* JADX INFO: compiled from: AsyncImagePainter.kt */
        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcoil3/compose/g$b;", "it", "Lcoil3/compose/g$c;", "<anonymous>", "(Lcoil3/compose/g$b;)Lcoil3/compose/g$c;"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "coil3.compose.AsyncImagePainter$onRemembered$1$2$2", f = "AsyncImagePainter.kt", i = {}, l = {237}, m = "invokeSuspend", n = {}, s = {})
        static final class a extends SuspendLambda implements Function2<b, Continuation<? super c>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f68773a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f68774b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ g f68775c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(g gVar, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f68775c = gVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f68775c, continuation);
                aVar.f68774b = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                g gVar;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f68773a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    b bVar = (b) this.f68774b;
                    coil3.request.f fVarT = this.f68775c.T(bVar.c(), false);
                    g gVar2 = this.f68775c;
                    coil3.t tVarA = bVar.a();
                    this.f68774b = gVar2;
                    this.f68773a = 1;
                    obj = tVarA.e(fVarT, this);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    gVar = gVar2;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    gVar = (g) this.f68774b;
                    ResultKt.n(obj);
                }
                return gVar.S((coil3.request.l) obj);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object invoke(b bVar, Continuation<? super c> continuation) {
                return ((a) create(bVar, continuation)).invokeSuspend(Unit.f107790a);
            }
        }

        /* JADX INFO: compiled from: AsyncImagePainter.kt */
        @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
        /* synthetic */ class b implements kotlinx.coroutines.flow.j, FunctionAdapter {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ g f68776a;

            b(g gVar) {
                this.f68776a = gVar;
            }

            @Override // kotlinx.coroutines.flow.j
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(c cVar, Continuation<? super Unit> continuation) {
                this.f68776a.U(cVar);
                Unit unit = Unit.f107790a;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                return unit;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof kotlinx.coroutines.flow.j) && (obj instanceof FunctionAdapter)) {
                    return Intrinsics.g(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                }
                return false;
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function<?> getFunctionDelegate() {
                return new AdaptedFunctionReference(2, this.f68776a, g.class, "updateState", "updateState(Lcoil3/compose/AsyncImagePainter$State;)V", 4);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        /* JADX INFO: compiled from: Merge.kt */
        @Metadata(d1 = {"\u0000\u0018\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\t\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0015\u0010\u0006\u001a\u00118\u0001¢\u0006\f\b\u0003\u0012\b\b\u0004\u0012\u0004\b\b(\u0005H\n¨\u0006\b"}, d2 = {"R", "T", "Lkotlinx/coroutines/flow/j;", "Lkotlin/ParameterName;", "name", "value", "it", "", "kotlinx/coroutines/flow/z$b", "<anonymous>"}, k = 3, mv = {2, 0, 0})
        @DebugMetadata(c = "coil3.compose.AsyncImagePainter$onRemembered$1$2$invokeSuspend$$inlined$flatMapLatest$1", f = "AsyncImagePainter.kt", i = {}, l = {189}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nMerge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Merge.kt\nkotlinx/coroutines/flow/FlowKt__MergeKt$flatMapLatest$1\n+ 2 AsyncImagePainter.kt\ncoil3/compose/AsyncImagePainter$onRemembered$1$2\n*L\n1#1,189:1\n235#2:190\n*E\n"})
        public static final class c extends SuspendLambda implements Function3<kotlinx.coroutines.flow.j<? super b>, Unit, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            int f68777a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private /* synthetic */ Object f68778b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            /* synthetic */ Object f68779c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            final /* synthetic */ g f68780d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Continuation continuation, g gVar) {
                super(3, continuation);
                this.f68780d = gVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                int i10 = this.f68777a;
                if (i10 == 0) {
                    ResultKt.n(obj);
                    kotlinx.coroutines.flow.j jVar = (kotlinx.coroutines.flow.j) this.f68778b;
                    kotlinx.coroutines.flow.i0<b> i0VarG = this.f68780d.G();
                    this.f68777a = 1;
                    if (kotlinx.coroutines.flow.k.m0(jVar, i0VarG, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.n(obj);
                }
                return Unit.f107790a;
            }

            @Override // kotlin.jvm.functions.Function3
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public final Object r(kotlinx.coroutines.flow.j<? super b> jVar, Unit unit, Continuation<? super Unit> continuation) {
                c cVar = new c(continuation, this.f68780d);
                cVar.f68778b = jVar;
                cVar.f68779c = unit;
                return cVar.invokeSuspend(Unit.f107790a);
            }
        }

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        public static final /* synthetic */ Object j(g gVar, c cVar, Continuation continuation) {
            gVar.U(cVar);
            return Unit.f107790a;
        }

        private static final /* synthetic */ Object n(g gVar, c cVar, Continuation continuation) {
            gVar.U(cVar);
            return Unit.f107790a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return g.this.new e(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f68771a;
            if (i10 == 0) {
                ResultKt.n(obj);
                kotlinx.coroutines.flow.i iVarW0 = kotlinx.coroutines.flow.k.W0(kotlinx.coroutines.flow.k.c2(g.this.f68730i, new c(null, g.this)), new a(g.this, null));
                b bVar = new b(g.this);
                this.f68771a = 1;
                if (((kotlinx.coroutines.flow.internal.g) iVarW0).collect(bVar, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public final Object invoke(r0 r0Var, Continuation<? super Unit> continuation) {
            return ((e) create(r0Var, continuation)).invokeSuspend(Unit.f107790a);
        }
    }

    /* JADX INFO: compiled from: ImageRequest.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u0006¨\u0006\u000b¸\u0006\u0000"}, d2 = {"coil3/request/f$a$i", "Lcoil3/target/c;", "Lcoil3/n;", "placeholder", "", "a", "(Lcoil3/n;)V", "error", "d", "result", "c", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nImageRequest.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ImageRequest.kt\ncoil3/request/ImageRequest$Builder$target$4\n+ 2 AsyncImagePainter.kt\ncoil3/compose/AsyncImagePainter\n+ 3 ImageRequest.kt\ncoil3/request/ImageRequest$Builder$target$2\n+ 4 ImageRequest.kt\ncoil3/request/ImageRequest$Builder$target$3\n*L\n1#1,384:1\n273#2,3:385\n379#3:388\n380#4:389\n*E\n"})
    public static final class f implements coil3.target.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ coil3.request.f f68781a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ g f68782b;

        public f(coil3.request.f fVar, g gVar) {
            this.f68781a = fVar;
            this.f68782b = gVar;
        }

        @Override // coil3.target.c
        public void a(coil3.n nVar) {
            this.f68782b.U(new c.C0683c(nVar != null ? r.a(nVar, this.f68781a.c(), this.f68782b.y()) : null));
        }

        @Override // coil3.target.c
        public void c(coil3.n nVar) {
        }

        @Override // coil3.target.c
        public void d(coil3.n nVar) {
        }
    }

    public g(@qd.l b bVar) {
        kotlinx.coroutines.channels.j jVar = kotlinx.coroutines.channels.j.DROP_OLDEST;
        this.f68729h = o0.b(1, 0, jVar, 2, null);
        kotlinx.coroutines.flow.h0<Unit> h0VarB = o0.b(1, 0, jVar, 2, null);
        ((n0) h0VarB).e(Unit.f107790a);
        this.f68730i = h0VarB;
        this.f68731j = t8.l(null, null, 2, null);
        this.f68732k = a6.b(1.0f);
        this.f68733l = t8.l(null, null, 2, null);
        this.f68736o = f68728z;
        this.f68738q = androidx.compose.ui.layout.n.f34236a.i();
        this.f68739r = androidx.compose.ui.graphics.drawscope.f.R.b();
        kotlinx.coroutines.flow.i0<b> i0VarA = z0.a(bVar);
        this.f68741t = i0VarA;
        this.f68742u = kotlinx.coroutines.flow.k.l(i0VarA);
        kotlinx.coroutines.flow.i0<c> i0VarA2 = z0.a(c.a.f68749a);
        this.f68743v = i0VarA2;
        this.f68744w = kotlinx.coroutines.flow.k.l(i0VarA2);
    }

    private final androidx.compose.ui.graphics.painter.e B() {
        return (androidx.compose.ui.graphics.painter.e) this.f68731j.getValue();
    }

    private final void I(float f10) {
        this.f68732k.A(f10);
    }

    private final void J(i2 i2Var) {
        this.f68733l.setValue(i2Var);
    }

    private final void N(androidx.compose.ui.graphics.painter.e eVar) {
        this.f68731j.setValue(eVar);
    }

    private final void P(m2 m2Var) {
        m2 m2Var2 = this.f68734m;
        if (m2Var2 != null) {
            m2.a.b(m2Var2, null, 1, null);
        }
        this.f68734m = m2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final c S(coil3.request.l lVar) {
        if (lVar instanceof coil3.request.t) {
            coil3.request.t tVar = (coil3.request.t) lVar;
            return new c.d(r.a(tVar.i0(), tVar.getRequest().c(), this.f68739r), tVar);
        }
        if (!(lVar instanceof coil3.request.e)) {
            throw new NoWhenBranchMatchedException();
        }
        coil3.request.e eVar = (coil3.request.e) lVar;
        coil3.n nVarI0 = eVar.i0();
        return new c.b(nVarI0 != null ? r.a(nVarI0, eVar.getRequest().c(), this.f68739r) : null, eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final coil3.request.f T(coil3.request.f fVar, boolean z10) {
        coil3.size.k kVarA = fVar.A();
        if (kVarA instanceof o) {
            ((o) kVarA).e(this.f68729h);
        }
        f.a aVarE = coil3.request.f.E(fVar, null, 1, null);
        aVarE.T(new f(fVar, this));
        if (fVar.h().o() == null) {
            aVarE.S(coil3.size.k.f69567h1);
        }
        if (fVar.h().n() == null) {
            aVarE.N(coil3.compose.internal.i.s(this.f68738q));
        }
        if (fVar.h().m() == null) {
            aVarE.M(coil3.size.c.INEXACT);
        }
        if (z10) {
            aVarE.e(EmptyCoroutineContext.f108033a);
        }
        return aVarE.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void U(c cVar) {
        c value = this.f68743v.getValue();
        c cVarInvoke = this.f68736o.invoke(cVar);
        this.f68743v.setValue(cVarInvoke);
        androidx.compose.ui.graphics.painter.e eVarA = i.a(value, cVarInvoke, this.f68738q);
        if (eVarA == null) {
            eVarA = cVarInvoke.a();
        }
        N(eVarA);
        if (value.a() != cVarInvoke.a()) {
            Object objA = value.a();
            f7 f7Var = objA instanceof f7 ? (f7) objA : null;
            if (f7Var != null) {
                f7Var.w();
            }
            Object objA2 = cVarInvoke.a();
            f7 f7Var2 = objA2 instanceof f7 ? (f7) objA2 : null;
            if (f7Var2 != null) {
                f7Var2.j();
            }
        }
        Function1<? super c, Unit> function1 = this.f68737p;
        if (function1 != null) {
            function1.invoke(cVarInvoke);
        }
    }

    public static c m(c cVar) {
        return cVar;
    }

    private static final c n(c cVar) {
        return cVar;
    }

    private final float u() {
        return this.f68732k.d();
    }

    private final i2 v() {
        return (i2) this.f68733l.getValue();
    }

    @qd.m
    public final Function1<c, Unit> A() {
        return this.f68737p;
    }

    @qd.m
    public final j C() {
        return this.f68740s;
    }

    @qd.l
    public final r0 D() {
        r0 r0Var = this.f68735n;
        if (r0Var != null) {
            return r0Var;
        }
        Intrinsics.S("scope");
        throw null;
    }

    @qd.l
    public final x0<c> E() {
        return this.f68744w;
    }

    @qd.l
    public final Function1<c, c> F() {
        return this.f68736o;
    }

    @qd.l
    public final kotlinx.coroutines.flow.i0<b> G() {
        return this.f68741t;
    }

    public final void H() {
        this.f68730i.e(Unit.f107790a);
    }

    public final void K(@qd.l androidx.compose.ui.layout.n nVar) {
        this.f68738q = nVar;
    }

    public final void L(int i10) {
        this.f68739r = i10;
    }

    public final void M(@qd.m Function1<? super c, Unit> function1) {
        this.f68737p = function1;
    }

    public final void O(@qd.m j jVar) {
        this.f68740s = jVar;
    }

    public final void Q(@qd.l r0 r0Var) {
        this.f68735n = r0Var;
    }

    public final void R(@qd.l Function1<? super c, ? extends c> function1) {
        this.f68736o = function1;
    }

    @Override // androidx.compose.ui.graphics.painter.e
    protected boolean a(float f10) {
        I(f10);
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.e
    protected boolean b(@qd.m i2 i2Var) {
        J(i2Var);
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.e
    public long i() {
        androidx.compose.ui.graphics.painter.e eVarB = B();
        if (eVarB != null) {
            return eVarB.i();
        }
        o0.n.f114514b.getClass();
        return o0.n.f114516d;
    }

    @Override // androidx.compose.runtime.f7
    public void j() {
        Trace.beginSection("AsyncImagePainter.onRemembered");
        try {
            Object objB = B();
            f7 f7Var = objB instanceof f7 ? (f7) objB : null;
            if (f7Var != null) {
                f7Var.j();
            }
            j jVar = this.f68740s;
            if (jVar != null) {
                P(kotlinx.coroutines.k.f(D(), j1.g(), null, new d(jVar, null), 2, null));
            } else {
                P(kotlinx.coroutines.k.f(D(), coil3.compose.internal.i.i(), null, new e(null), 2, null));
            }
            Unit unit = Unit.f107790a;
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // androidx.compose.ui.graphics.painter.e
    protected void l(@qd.l androidx.compose.ui.graphics.drawscope.f fVar) {
        this.f68729h.e(o0.n.c(fVar.e()));
        androidx.compose.ui.graphics.painter.e eVarB = B();
        if (eVarB != null) {
            eVarB.g(fVar, fVar.e(), this.f68732k.d(), v());
        }
    }

    @Override // androidx.compose.runtime.f7
    public void q() {
        P(null);
        Object objB = B();
        f7 f7Var = objB instanceof f7 ? (f7) objB : null;
        if (f7Var != null) {
            f7Var.q();
        }
    }

    @Override // androidx.compose.runtime.f7
    public void w() {
        P(null);
        Object objB = B();
        f7 f7Var = objB instanceof f7 ? (f7) objB : null;
        if (f7Var != null) {
            f7Var.w();
        }
    }

    @qd.l
    public final androidx.compose.ui.layout.n x() {
        return this.f68738q;
    }

    public final int y() {
        return this.f68739r;
    }

    @qd.l
    public final x0<b> z() {
        return this.f68742u;
    }
}