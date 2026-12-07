package androidx.compose.ui.draganddrop;

import androidx.compose.runtime.internal.y0;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.j0;
import androidx.compose.ui.node.m1;
import androidx.compose.ui.node.r2;
import androidx.compose.ui.node.s2;
import androidx.compose.ui.unit.v;
import androidx.compose.ui.unit.w;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import o0.g;
import o0.o;

/* JADX INFO: compiled from: DragAndDropNode.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0001\u0018\u0000 P2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006:\u0001QBD\u0012!\b\u0002\u0010\f\u001a\u001b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007¢\u0006\u0002\b\u000b\u0012\u0018\b\u0002\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\r¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0019\u0010\u0017J'\u0010\u001d\u001a\u00020\n*\u00020\b2\u0006\u0010\u0018\u001a\u00020\t2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ8\u0010%\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0017\u0010$\u001a\u0013\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\n0\r¢\u0006\u0002\b\u000bH\u0017¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u001b2\u0006\u0010'\u001a\u00020\u000eH\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\n2\u0006\u0010*\u001a\u00020\u000eH\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010-\u001a\u00020\n2\u0006\u0010*\u001a\u00020\u000eH\u0016¢\u0006\u0004\b-\u0010,J\u0017\u0010.\u001a\u00020\n2\u0006\u0010*\u001a\u00020\u000eH\u0016¢\u0006\u0004\b.\u0010,J\u0017\u0010/\u001a\u00020\n2\u0006\u0010*\u001a\u00020\u000eH\u0016¢\u0006\u0004\b/\u0010,J\u0017\u00100\u001a\u00020\n2\u0006\u0010*\u001a\u00020\u000eH\u0016¢\u0006\u0004\b0\u0010,J\u0017\u00101\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020\u000eH\u0016¢\u0006\u0004\b1\u0010)J\u0017\u00102\u001a\u00020\n2\u0006\u0010*\u001a\u00020\u000eH\u0016¢\u0006\u0004\b2\u0010,R/\u0010\f\u001a\u001b\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007¢\u0006\u0002\b\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R$\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u00106R\u001a\u0010<\u001a\u0002078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u0018\u0010?\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0018\u0010B\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\"\u0010\u0015\u001a\u00020\u00148\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bC\u0010\u0019\u001a\u0004\bD\u0010E\"\u0004\bF\u0010\u0017R\u0014\u0010J\u001a\u00020G8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bH\u0010IR\u0011\u0010M\u001a\u00020\u001b8G¢\u0006\u0006\u001a\u0004\bK\u0010LR\u0014\u0010O\u001a\u00020\u001b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bN\u0010L¨\u0006R"}, d2 = {"Landroidx/compose/ui/draganddrop/f;", "Landroidx/compose/ui/g0$d;", "Landroidx/compose/ui/node/r2;", "Landroidx/compose/ui/draganddrop/e;", "Landroidx/compose/ui/draganddrop/h;", "Landroidx/compose/ui/draganddrop/k;", "Landroidx/compose/ui/draganddrop/j;", "Lkotlin/Function2;", "Landroidx/compose/ui/draganddrop/i;", "Lo0/g;", "", "Lkotlin/ExtensionFunctionType;", "onStartTransfer", "Lkotlin/Function1;", "Landroidx/compose/ui/draganddrop/c;", "onDropTargetValidate", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)V", "Qb", "()V", "Landroidx/compose/ui/unit/v;", "size", "w", "(J)V", "offset", "J", "Lkotlin/Function0;", "", "isTransferStarted", "qc", "(Landroidx/compose/ui/draganddrop/i;JLkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/draganddrop/l;", "transferData", "Lo0/n;", "decorationSize", "Landroidx/compose/ui/graphics/drawscope/f;", "drawDragDecoration", "j9", "(Landroidx/compose/ui/draganddrop/l;JLkotlin/jvm/functions/Function1;)V", "startEvent", "G8", "(Landroidx/compose/ui/draganddrop/c;)Z", "event", "F0", "(Landroidx/compose/ui/draganddrop/c;)V", "Y7", "u6", "k2", "w1", "m3", "g6", "p", "Lkotlin/jvm/functions/Function2;", "q", "Lkotlin/jvm/functions/Function1;", "", "r", "Ljava/lang/Object;", "v6", "()Ljava/lang/Object;", "traverseKey", "s", "Landroidx/compose/ui/draganddrop/f;", "lastChildDragAndDropModifierNode", "t", "Landroidx/compose/ui/draganddrop/j;", "thisDragAndDropTarget", "u", "nc", "()J", "pc", "Landroidx/compose/ui/draganddrop/d;", "mc", "()Landroidx/compose/ui/draganddrop/d;", "dragAndDropManager", "oc", "()Z", "hasEligibleDropTarget", "l0", "isRequestDragAndDropTransferRequired", "v", "a", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
@y0(parameters = 0)
@SourceDebugExtension({"SMAP\nDragAndDropNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNode\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 3 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNodeKt\n*L\n1#1,493:1\n66#2,4:494\n66#2,4:498\n482#3,10:502\n*S KotlinDebug\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNode\n*L\n257#1:494,4\n313#1:498,4\n381#1:502,10\n*E\n"})
public final class f extends g0.d implements r2, androidx.compose.ui.draganddrop.e, h, k, j {

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @qd.l
    private static final a f31851v = new a();

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f31852w = 8;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @qd.m
    private Function2<? super i, ? super o0.g, Unit> f31853p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @qd.m
    private final Function1<androidx.compose.ui.draganddrop.c, j> f31854q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @qd.l
    private final Object f31855r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @qd.m
    private f f31856s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @qd.m
    private j f31857t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f31858u;

    /* JADX INFO: compiled from: DragAndDropNode.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0082\u0003\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Landroidx/compose/ui/draganddrop/f$a;", "", "<init>", "()V", "a", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
    private static final class a {

        /* JADX INFO: renamed from: androidx.compose.ui.draganddrop.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: DragAndDropNode.kt */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/draganddrop/f$a$a;", "", "<init>", "()V", "ui"}, k = 1, mv = {2, 1, 0}, xi = 48)
        private static final class C0228a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @qd.l
            public static final C0228a f31859a = new C0228a();

            private C0228a() {
            }
        }

        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: DragAndDropNode.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/draganddrop/f;", "currentNode", "Landroidx/compose/ui/node/r2$a$a;", "d", "(Landroidx/compose/ui/draganddrop/f;)Landroidx/compose/ui/node/r2$a$a;"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nDragAndDropNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNode$acceptDragAndDropTransfer$1\n+ 2 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,493:1\n57#2,4:494\n*S KotlinDebug\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNode$acceptDragAndDropTransfer$1\n*L\n337#1:494,4\n*E\n"})
    static final class b extends Lambda implements Function1<f, r2.a.EnumC0258a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.draganddrop.c f31860b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f f31861c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Ref.BooleanRef f31862d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(androidx.compose.ui.draganddrop.c cVar, f fVar, Ref.BooleanRef booleanRef) {
            super(1);
            this.f31860b = cVar;
            this.f31861c = fVar;
            this.f31862d = booleanRef;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final r2.a.EnumC0258a invoke(f fVar) {
            if (!fVar.Lb()) {
                return r2.a.EnumC0258a.SkipSubtreeAndContinueTraversal;
            }
            if (fVar.f31857t != null) {
                u0.a.i("DragAndDropTarget self reference must be null at the start of a drag and drop session");
            }
            Function1 function1 = fVar.f31854q;
            fVar.f31857t = function1 != null ? (j) function1.invoke(this.f31860b) : null;
            boolean z10 = fVar.f31857t != null;
            if (z10) {
                ((androidx.compose.ui.draganddrop.a) this.f31861c.mc()).m0(fVar);
            }
            Ref.BooleanRef booleanRef = this.f31862d;
            booleanRef.f108329a = booleanRef.f108329a || z10;
            return r2.a.EnumC0258a.ContinueTraversal;
        }
    }

    /* JADX INFO: compiled from: DragAndDropNode.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/draganddrop/i;", "Lo0/g;", "it", "", "d", "(Landroidx/compose/ui/draganddrop/i;J)V"}, k = 3, mv = {2, 1, 0})
    static final class c extends Lambda implements Function2<i, o0.g, Unit> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l f31863b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ long f31864c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Function1<androidx.compose.ui.graphics.drawscope.f, Unit> f31865d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        c(l lVar, long j10, Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function1) {
            super(2);
            this.f31863b = lVar;
            this.f31864c = j10;
            this.f31865d = function1;
        }

        public final void d(i iVar, long j10) {
            iVar.a(this.f31863b, this.f31864c, this.f31865d);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(i iVar, o0.g gVar) {
            d(iVar, gVar.B());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: DragAndDropNode.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/draganddrop/f;", "currentNode", "Landroidx/compose/ui/node/r2$a$a;", "d", "(Landroidx/compose/ui/draganddrop/f;)Landroidx/compose/ui/node/r2$a$a;"}, k = 3, mv = {2, 1, 0})
    static final class d extends Lambda implements Function1<f, r2.a.EnumC0258a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.draganddrop.c f31866b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(androidx.compose.ui.draganddrop.c cVar) {
            super(1);
            this.f31866b = cVar;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final r2.a.EnumC0258a invoke(f fVar) {
            if (!fVar.z().Lb()) {
                return r2.a.EnumC0258a.SkipSubtreeAndContinueTraversal;
            }
            j jVar = fVar.f31857t;
            if (jVar != null) {
                jVar.g6(this.f31866b);
            }
            fVar.f31857t = null;
            fVar.f31856s = null;
            return r2.a.EnumC0258a.ContinueTraversal;
        }
    }

    /* JADX INFO: compiled from: DragAndDropNode.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/ui/node/r2;", "T", "child", "Landroidx/compose/ui/node/r2$a$a;", "d", "(Landroidx/compose/ui/node/r2;)Landroidx/compose/ui/node/r2$a$a;", "androidx/compose/ui/draganddrop/g$c"}, k = 3, mv = {2, 1, 0})
    @SourceDebugExtension({"SMAP\nDragAndDropNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNodeKt$firstDescendantOrNull$1\n+ 2 DragAndDropNode.kt\nandroidx/compose/ui/draganddrop/DragAndDropNode\n*L\n1#1,493:1\n383#2,2:494\n*E\n"})
    public static final class e extends Lambda implements Function1<f, r2.a.EnumC0258a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Ref.ObjectRef f31867b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ f f31868c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ androidx.compose.ui.draganddrop.c f31869d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Ref.ObjectRef objectRef, f fVar, androidx.compose.ui.draganddrop.c cVar) {
            super(1);
            this.f31867b = objectRef;
            this.f31868c = fVar;
            this.f31869d = cVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final r2.a.EnumC0258a invoke(f fVar) {
            f fVar2 = fVar;
            if (!((androidx.compose.ui.draganddrop.a) this.f31868c.mc()).o0(fVar2) || !g.h(fVar2, m.a(this.f31869d))) {
                return r2.a.EnumC0258a.ContinueTraversal;
            }
            this.f31867b.f108336a = fVar;
            return r2.a.EnumC0258a.CancelTraversal;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.ui.draganddrop.f$f, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DragAndDropNode.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/draganddrop/f;", "currentNode", "Landroidx/compose/ui/node/r2$a$a;", "d", "(Landroidx/compose/ui/draganddrop/f;)Landroidx/compose/ui/node/r2$a$a;"}, k = 3, mv = {2, 1, 0})
    static final class C0229f extends Lambda implements Function1<f, r2.a.EnumC0258a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ long f31870b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ j0 f31871c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ i f31872d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function0<Boolean> f31873e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0229f(long j10, j0 j0Var, i iVar, Function0<Boolean> function0) {
            super(1);
            this.f31870b = j10;
            this.f31871c = j0Var;
            this.f31872d = iVar;
            this.f31873e = function0;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public final r2.a.EnumC0258a invoke(f fVar) {
            if (!fVar.Lb()) {
                return r2.a.EnumC0258a.SkipSubtreeAndContinueTraversal;
            }
            Function2 function2 = fVar.f31853p;
            if (function2 == null) {
                return r2.a.EnumC0258a.ContinueTraversal;
            }
            long j10 = this.f31870b;
            g.a aVar = o0.g.f114490b;
            aVar.getClass();
            if (o0.g.l(j10, o0.g.f114493e)) {
                i iVar = this.f31872d;
                aVar.getClass();
                function2.invoke(iVar, o0.g.d(o0.g.f114493e));
            } else {
                long jS = ((m1) androidx.compose.ui.node.k.z(fVar).X()).S(this.f31871c, this.f31870b, true);
                if (!o.m(w.h(fVar.nc())).f(jS)) {
                    return r2.a.EnumC0258a.ContinueTraversal;
                }
                function2.invoke(this.f31872d, o0.g.d(jS));
            }
            return this.f31873e.invoke().booleanValue() ? r2.a.EnumC0258a.CancelTraversal : r2.a.EnumC0258a.ContinueTraversal;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final androidx.compose.ui.draganddrop.d mc() {
        return androidx.compose.ui.node.k.A(this).z0();
    }

    @Override // androidx.compose.ui.draganddrop.j
    public void F0(@qd.l androidx.compose.ui.draganddrop.c cVar) {
        j jVar = this.f31857t;
        if (jVar != null) {
            jVar.F0(cVar);
            return;
        }
        f fVar = this.f31856s;
        if (fVar != null) {
            fVar.F0(cVar);
        }
    }

    @Override // androidx.compose.ui.draganddrop.e
    public boolean G8(@qd.l androidx.compose.ui.draganddrop.c cVar) {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        g.k(this, new b(cVar, this, booleanRef));
        return booleanRef.f108329a;
    }

    @Override // androidx.compose.ui.draganddrop.h
    public void J(long j10) {
        if (this.f31853p == null) {
            u0.a.i("Check failed.");
        }
        ((androidx.compose.ui.draganddrop.a) mc()).n0(this, j10);
    }

    @Override // androidx.compose.ui.g0.d
    public void Qb() {
        this.f31857t = null;
        this.f31856s = null;
    }

    @Override // androidx.compose.ui.draganddrop.j
    public void Y7(@qd.l androidx.compose.ui.draganddrop.c cVar) {
        j jVar = this.f31857t;
        if (jVar != null) {
            jVar.Y7(cVar);
            return;
        }
        f fVar = this.f31856s;
        if (fVar != null) {
            fVar.Y7(cVar);
        }
    }

    @Override // androidx.compose.ui.draganddrop.j
    public void g6(@qd.l androidx.compose.ui.draganddrop.c cVar) {
        g.k(this, new d(cVar));
    }

    @Override // androidx.compose.ui.draganddrop.e
    @Deprecated(message = "Use DragAndDropSourceModifierNode.requestDragAndDropTransfer instead")
    public void j9(@qd.l l lVar, long j10, @qd.l Function1<? super androidx.compose.ui.graphics.drawscope.f, Unit> function1) {
        if (this.f31853p != null) {
            u0.a.i("Check failed.");
        }
        this.f31853p = new c(lVar, j10, function1);
        androidx.compose.ui.draganddrop.d dVarMc = mc();
        o0.g.f114490b.getClass();
        ((androidx.compose.ui.draganddrop.a) dVarMc).n0(this, o0.g.f114493e);
        this.f31853p = null;
    }

    @Override // androidx.compose.ui.draganddrop.j
    public void k2(@qd.l androidx.compose.ui.draganddrop.c cVar) {
        j jVar = this.f31857t;
        if (jVar != null) {
            jVar.k2(cVar);
            return;
        }
        f fVar = this.f31856s;
        if (fVar != null) {
            fVar.k2(cVar);
        }
    }

    @Override // androidx.compose.ui.draganddrop.h
    public boolean l0() {
        mc().getClass();
        return true;
    }

    @Override // androidx.compose.ui.draganddrop.j
    public boolean m3(@qd.l androidx.compose.ui.draganddrop.c cVar) {
        f fVar = this.f31856s;
        if (fVar != null) {
            return fVar.m3(cVar);
        }
        j jVar = this.f31857t;
        if (jVar != null) {
            return jVar.m3(cVar);
        }
        return false;
    }

    public final long nc() {
        return this.f31858u;
    }

    @JvmName(name = "hasEligibleDropTarget")
    public final boolean oc() {
        return (this.f31856s == null && this.f31857t == null) ? false : true;
    }

    public final void pc(long j10) {
        this.f31858u = j10;
    }

    public final void qc(@qd.l i iVar, long j10, @qd.l Function0<Boolean> function0) {
        g.k(this, new C0229f(j10, androidx.compose.ui.node.k.z(this).X(), iVar, function0));
    }

    @Override // androidx.compose.ui.draganddrop.j
    public void u6(@qd.l androidx.compose.ui.draganddrop.c cVar) {
        r2 r2Var;
        f fVar;
        f fVar2 = this.f31856s;
        if (fVar2 == null || !g.h(fVar2, m.a(cVar))) {
            if (z().Lb()) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                s2.h(this, new e(objectRef, this, cVar));
                r2Var = (r2) objectRef.f108336a;
            } else {
                r2Var = null;
            }
            fVar = (f) r2Var;
        } else {
            fVar = fVar2;
        }
        if (fVar != null && fVar2 == null) {
            g.i(fVar, cVar);
            j jVar = this.f31857t;
            if (jVar != null) {
                jVar.w1(cVar);
            }
        } else if (fVar == null && fVar2 != null) {
            j jVar2 = this.f31857t;
            if (jVar2 != null) {
                g.i(jVar2, cVar);
            }
            fVar2.w1(cVar);
        } else if (!Intrinsics.g(fVar, fVar2)) {
            if (fVar != null) {
                g.i(fVar, cVar);
            }
            if (fVar2 != null) {
                fVar2.w1(cVar);
            }
        } else if (fVar != null) {
            fVar.u6(cVar);
        } else {
            j jVar3 = this.f31857t;
            if (jVar3 != null) {
                jVar3.u6(cVar);
            }
        }
        this.f31856s = fVar;
    }

    @Override // androidx.compose.ui.node.r2
    @qd.l
    public Object v6() {
        return this.f31855r;
    }

    @Override // androidx.compose.ui.node.f0, androidx.compose.ui.node.e1
    public void w(long j10) {
        this.f31858u = j10;
    }

    @Override // androidx.compose.ui.draganddrop.j
    public void w1(@qd.l androidx.compose.ui.draganddrop.c cVar) {
        j jVar = this.f31857t;
        if (jVar != null) {
            jVar.w1(cVar);
        }
        f fVar = this.f31856s;
        if (fVar != null) {
            fVar.w1(cVar);
        }
        this.f31856s = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public f(@qd.m Function2<? super i, ? super o0.g, Unit> function2, @qd.m Function1<? super androidx.compose.ui.draganddrop.c, ? extends j> function1) {
        this.f31853p = function2;
        this.f31854q = function1;
        this.f31855r = a.C0228a.f31859a;
        v.f37266b.getClass();
        this.f31858u = v.f37267c;
    }

    public /* synthetic */ f(Function2 function2, Function1 function1, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : function2, (i10 & 2) != 0 ? null : function1);
    }
}