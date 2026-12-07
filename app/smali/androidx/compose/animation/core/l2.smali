.class public final Landroidx/compose/animation/core/l2;
.super Landroidx/compose/animation/core/z3;
.source "Transition.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/animation/core/l2$a;,
        Landroidx/compose/animation/core/l2$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<S:",
        "Ljava/lang/Object;",
        ">",
        "Landroidx/compose/animation/core/z3<",
        "TS;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/SeekableTransitionState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 VectorConverters.kt\nandroidx/compose/animation/core/VectorConvertersKt\n+ 5 Preconditions.kt\nandroidx/compose/animation/core/PreconditionsKt\n+ 6 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 7 ObjectList.kt\nandroidx/collection/MutableObjectList\n+ 8 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,2188:1\n85#2:2189\n117#2,2:2190\n85#2:2192\n117#2,2:2193\n80#3:2195\n113#3,2:2196\n71#4:2198\n34#5,4:2199\n53#5,4:2227\n351#6,11:2203\n351#6,11:2214\n919#7,2:2225\n943#7,4:2237\n947#7,8:2242\n287#8,6:2231\n84#8:2241\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/SeekableTransitionState\n*L\n215#1:2189\n215#1:2190,2\n218#1:2192\n218#1:2193,2\n258#1:2195\n258#1:2196,2\n421#1:2198\n490#1:2199,4\n687#1:2227,4\n531#1:2203,11\n552#1:2214,11\n581#1:2225,2\n315#1:2237,4\n315#1:2242,8\n308#1:2231,6\n315#1:2241\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0008\n\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u001b\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0007\u0018\u0000 r*\u0004\u0008\u0000\u0010\u00012\u0008\u0012\u0004\u0012\u00028\u00000\u0002:\u0002,0B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0010\u0010\t\u001a\u00020\u0006H\u0082@\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0006H\u0082@\u00a2\u0006\u0004\u0008\u000b\u0010\nJ\u0010\u0010\u000c\u001a\u00020\u0006H\u0082@\u00a2\u0006\u0004\u0008\u000c\u0010\nJ\u001f\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0006H\u0082@\u00a2\u0006\u0004\u0008\u0013\u0010\nJ\u0010\u0010\u0014\u001a\u00020\u0006H\u0082@\u00a2\u0006\u0004\u0008\u0014\u0010\nJ\u000f\u0010\u0015\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0015\u0010\u0008J\u000f\u0010\u0016\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0008J\u0018\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00028\u0000H\u0086@\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J$\u0010\u001c\u001a\u00020\u00062\u0008\u0008\u0001\u0010\u001b\u001a\u00020\u001a2\u0008\u0008\u0002\u0010\u0017\u001a\u00028\u0000H\u0086@\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ,\u0010 \u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0017\u001a\u00028\u00002\u0010\u0008\u0002\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u001eH\u0086@\u00a2\u0006\u0004\u0008 \u0010!J\u001d\u0010$\u001a\u00020\u00062\u000c\u0010#\u001a\u0008\u0012\u0004\u0012\u00028\u00000\"H\u0010\u00a2\u0006\u0004\u0008$\u0010%J\u000f\u0010&\u001a\u00020\u0006H\u0010\u00a2\u0006\u0004\u0008&\u0010\u0008J\u000f\u0010\'\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008\'\u0010\u0008J\u000f\u0010(\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008(\u0010\u0008R+\u0010\u0017\u001a\u00028\u00002\u0006\u0010)\u001a\u00028\u00008V@PX\u0096\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008*\u0010+\u001a\u0004\u0008,\u0010-\"\u0004\u0008.\u0010\u0005R+\u00101\u001a\u00028\u00002\u0006\u0010)\u001a\u00028\u00008V@PX\u0096\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008/\u0010+\u001a\u0004\u00080\u0010-\"\u0004\u0008/\u0010\u0005R\"\u00106\u001a\u00028\u00008\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u00082\u00103\u001a\u0004\u00084\u0010-\"\u0004\u00085\u0010\u0005R\u001e\u0010#\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\"8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008.\u00107R\"\u0010=\u001a\u00020\u000f8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008$\u00108\u001a\u0004\u00089\u0010:\"\u0004\u0008;\u0010<R\u001a\u0010@\u001a\u0008\u0012\u0004\u0012\u00020\u00060>8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008&\u0010?R.\u0010I\u001a\u0004\u0018\u00010A2\u0008\u0010B\u001a\u0004\u0018\u00010A8\u0000@@X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008C\u0010D\u001a\u0004\u0008E\u0010F\"\u0004\u0008G\u0010HR+\u0010\u001b\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020\u001a8G@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008J\u0010K\u001a\u0004\u0008L\u0010M\"\u0004\u0008N\u0010OR*\u0010V\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010P8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008Q\u0010R\u001a\u0004\u00088\u0010S\"\u0004\u0008T\u0010UR\u001a\u0010\\\u001a\u00020W8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008X\u0010Y\u001a\u0004\u0008Z\u0010[R\u0014\u0010`\u001a\u00020]8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008^\u0010_R\u0016\u0010b\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008a\u00108R\u001a\u0010f\u001a\u0008\u0012\u0004\u0012\u00020\r0c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008d\u0010eR\u0018\u0010i\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008g\u0010hR \u0010m\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060j8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008k\u0010lR\u0016\u0010o\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008n\u0010\u000bR \u0010q\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00060j8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008p\u0010l\u00a8\u0006s"
    }
    d2 = {
        "Landroidx/compose/animation/core/l2;",
        "S",
        "Landroidx/compose/animation/core/z3;",
        "initialState",
        "<init>",
        "(Ljava/lang/Object;)V",
        "",
        "G",
        "()V",
        "T",
        "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "F",
        "B",
        "Landroidx/compose/animation/core/l2$b;",
        "animation",
        "",
        "deltaPlayTimeNanos",
        "R",
        "(Landroidx/compose/animation/core/l2$b;J)V",
        "e0",
        "d0",
        "O",
        "W",
        "targetState",
        "c0",
        "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "",
        "fraction",
        "U",
        "(FLjava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/animation/core/z0;",
        "animationSpec",
        "D",
        "(Ljava/lang/Object;Landroidx/compose/animation/core/z0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/animation/core/n3;",
        "transition",
        "g",
        "(Landroidx/compose/animation/core/n3;)V",
        "h",
        "P",
        "Q",
        "<set-?>",
        "c",
        "Landroidx/compose/runtime/e5;",
        "b",
        "()Ljava/lang/Object;",
        "f",
        "d",
        "a",
        "currentState",
        "e",
        "Ljava/lang/Object;",
        "I",
        "X",
        "composedTargetState",
        "Landroidx/compose/animation/core/n3;",
        "J",
        "N",
        "()J",
        "b0",
        "(J)V",
        "totalDurationNanos",
        "Lkotlin/Function0;",
        "Lkotlin/jvm/functions/Function0;",
        "recalculateTotalDurationNanos",
        "Landroidx/compose/runtime/snapshots/q0;",
        "value",
        "i",
        "Landroidx/compose/runtime/snapshots/q0;",
        "M",
        "()Landroidx/compose/runtime/snapshots/q0;",
        "a0",
        "(Landroidx/compose/runtime/snapshots/q0;)V",
        "snapshotStateObserver",
        "j",
        "Landroidx/compose/runtime/b5;",
        "L",
        "()F",
        "Z",
        "(F)V",
        "Lkotlinx/coroutines/n;",
        "k",
        "Lkotlinx/coroutines/n;",
        "()Lkotlinx/coroutines/n;",
        "Y",
        "(Lkotlinx/coroutines/n;)V",
        "compositionContinuation",
        "Lkotlinx/coroutines/sync/a;",
        "l",
        "Lkotlinx/coroutines/sync/a;",
        "K",
        "()Lkotlinx/coroutines/sync/a;",
        "compositionContinuationMutex",
        "Landroidx/compose/animation/core/b2;",
        "m",
        "Landroidx/compose/animation/core/b2;",
        "mutatorMutex",
        "n",
        "lastFrameTimeNanos",
        "Landroidx/collection/n2;",
        "o",
        "Landroidx/collection/n2;",
        "initialValueAnimations",
        "p",
        "Landroidx/compose/animation/core/l2$b;",
        "currentAnimation",
        "Lkotlin/Function1;",
        "q",
        "Lkotlin/jvm/functions/Function1;",
        "firstFrameLambda",
        "r",
        "durationScale",
        "s",
        "animateOneFrameLambda",
        "t",
        "animation-core"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/SeekableTransitionState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotFloatState.kt\nandroidx/compose/runtime/PrimitiveSnapshotStateKt__SnapshotFloatStateKt\n+ 4 VectorConverters.kt\nandroidx/compose/animation/core/VectorConvertersKt\n+ 5 Preconditions.kt\nandroidx/compose/animation/core/PreconditionsKt\n+ 6 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 7 ObjectList.kt\nandroidx/collection/MutableObjectList\n+ 8 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,2188:1\n85#2:2189\n117#2,2:2190\n85#2:2192\n117#2,2:2193\n80#3:2195\n113#3,2:2196\n71#4:2198\n34#5,4:2199\n53#5,4:2227\n351#6,11:2203\n351#6,11:2214\n919#7,2:2225\n943#7,4:2237\n947#7,8:2242\n287#8,6:2231\n84#8:2241\n*S KotlinDebug\n*F\n+ 1 Transition.kt\nandroidx/compose/animation/core/SeekableTransitionState\n*L\n215#1:2189\n215#1:2190,2\n218#1:2192\n218#1:2193,2\n258#1:2195\n258#1:2196,2\n421#1:2198\n490#1:2199,4\n687#1:2227,4\n531#1:2203,11\n552#1:2214,11\n581#1:2225,2\n315#1:2237,4\n315#1:2242,8\n308#1:2231,6\n315#1:2241\n*E\n"
    }
.end annotation


# static fields
.field private static final t:Landroidx/compose/animation/core/l2$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final u:I = 0x8

.field private static final v:Landroidx/compose/animation/core/r;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final w:Landroidx/compose/animation/core/r;
    .annotation build Lqd/l;
    .end annotation
.end field


# instance fields
.field private final c:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TS;"
        }
    .end annotation
.end field

.field private f:Landroidx/compose/animation/core/n3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/n3<",
            "TS;>;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private g:J

.field private final h:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private i:Landroidx/compose/runtime/snapshots/q0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final j:Landroidx/compose/runtime/b5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private k:Lkotlinx/coroutines/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/n<",
            "-TS;>;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private final l:Lkotlinx/coroutines/sync/a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final m:Landroidx/compose/animation/core/b2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private n:J

.field private final o:Landroidx/collection/n2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/n2<",
            "Landroidx/compose/animation/core/l2$b;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private p:Landroidx/compose/animation/core/l2$b;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final q:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private r:F

.field private final s:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Ljava/lang/Long;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/core/l2$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/animation/core/l2;->t:Landroidx/compose/animation/core/l2$a;

    .line 8
    new-instance v0, Landroidx/compose/animation/core/r;

    .line 10
    const/4 v1, 0x0

    .line 11
    invoke-direct {v0, v1}, Landroidx/compose/animation/core/r;-><init>(F)V

    .line 14
    sput-object v0, Landroidx/compose/animation/core/l2;->v:Landroidx/compose/animation/core/r;

    .line 16
    new-instance v0, Landroidx/compose/animation/core/r;

    .line 18
    const/high16 v1, 0x3f800000    # 1.0f

    .line 20
    invoke-direct {v0, v1}, Landroidx/compose/animation/core/r;-><init>(F)V

    .line 23
    sput-object v0, Landroidx/compose/animation/core/l2;->w:Landroidx/compose/animation/core/r;

    .line 25
    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;)V"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Landroidx/compose/animation/core/z3;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    const/4 v1, 0x2

    .line 6
    invoke-static {p1, v0, v1, v0}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 9
    move-result-object v2

    .line 10
    iput-object v2, p0, Landroidx/compose/animation/core/l2;->c:Landroidx/compose/runtime/e5;

    .line 12
    invoke-static {p1, v0, v1, v0}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 15
    move-result-object v1

    .line 16
    iput-object v1, p0, Landroidx/compose/animation/core/l2;->d:Landroidx/compose/runtime/e5;

    .line 18
    iput-object p1, p0, Landroidx/compose/animation/core/l2;->e:Ljava/lang/Object;

    .line 20
    new-instance p1, Landroidx/compose/animation/core/i2;

    .line 22
    invoke-direct {p1, p0}, Landroidx/compose/animation/core/i2;-><init>(Landroidx/compose/animation/core/l2;)V

    .line 25
    iput-object p1, p0, Landroidx/compose/animation/core/l2;->h:Lkotlin/jvm/functions/Function0;

    .line 27
    const/4 p1, 0x0

    .line 28
    invoke-static {p1}, Landroidx/compose/runtime/a6;->b(F)Landroidx/compose/runtime/b5;

    .line 31
    move-result-object p1

    .line 32
    iput-object p1, p0, Landroidx/compose/animation/core/l2;->j:Landroidx/compose/runtime/b5;

    .line 34
    const/4 p1, 0x0

    .line 35
    const/4 v1, 0x1

    .line 36
    invoke-static {p1, v1, v0}, Lkotlinx/coroutines/sync/g;->b(ZILjava/lang/Object;)Lkotlinx/coroutines/sync/a;

    .line 39
    move-result-object v2

    .line 40
    iput-object v2, p0, Landroidx/compose/animation/core/l2;->l:Lkotlinx/coroutines/sync/a;

    .line 42
    new-instance v2, Landroidx/compose/animation/core/b2;

    .line 44
    invoke-direct {v2}, Landroidx/compose/animation/core/b2;-><init>()V

    .line 47
    iput-object v2, p0, Landroidx/compose/animation/core/l2;->m:Landroidx/compose/animation/core/b2;

    .line 49
    const-wide/high16 v2, -0x8000000000000000L

    .line 51
    iput-wide v2, p0, Landroidx/compose/animation/core/l2;->n:J

    .line 53
    new-instance v2, Landroidx/collection/n2;

    .line 55
    invoke-direct {v2, p1, v1, v0}, Landroidx/collection/n2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 58
    iput-object v2, p0, Landroidx/compose/animation/core/l2;->o:Landroidx/collection/n2;

    .line 60
    new-instance p1, Landroidx/compose/animation/core/j2;

    .line 62
    invoke-direct {p1, p0}, Landroidx/compose/animation/core/j2;-><init>(Landroidx/compose/animation/core/l2;)V

    .line 65
    iput-object p1, p0, Landroidx/compose/animation/core/l2;->q:Lkotlin/jvm/functions/Function1;

    .line 67
    new-instance p1, Landroidx/compose/animation/core/k2;

    .line 69
    invoke-direct {p1, p0}, Landroidx/compose/animation/core/k2;-><init>(Landroidx/compose/animation/core/l2;)V

    .line 72
    iput-object p1, p0, Landroidx/compose/animation/core/l2;->s:Lkotlin/jvm/functions/Function1;

    .line 74
    return-void
.end method

.method public static final synthetic A(Landroidx/compose/animation/core/l2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/animation/core/l2;->e0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final B(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p1}, Lkotlin/coroutines/Continuation;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Landroidx/compose/animation/core/h3;->J(Lkotlin/coroutines/CoroutineContext;)F

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    cmpg-float v1, v0, v1

    .line 12
    if-gtz v1, :cond_0

    .line 14
    invoke-direct {p0}, Landroidx/compose/animation/core/l2;->G()V

    .line 17
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 19
    return-object p1

    .line 20
    :cond_0
    iput v0, p0, Landroidx/compose/animation/core/l2;->r:F

    .line 22
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->s:Lkotlin/jvm/functions/Function1;

    .line 24
    invoke-interface {p1}, Lkotlin/coroutines/Continuation;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 27
    move-result-object v1

    .line 28
    invoke-static {v1}, Landroidx/compose/runtime/b4;->a(Lkotlin/coroutines/CoroutineContext;)Landroidx/compose/runtime/a4;

    .line 31
    move-result-object v1

    .line 32
    invoke-interface {v1, v0, p1}, Landroidx/compose/runtime/a4;->z(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 35
    move-result-object p1

    .line 36
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 38
    if-ne p1, v0, :cond_1

    .line 40
    return-object p1

    .line 41
    :cond_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 43
    return-object p1
.end method

.method private static final C(Landroidx/compose/animation/core/l2;J)Lkotlin/Unit;
    .locals 9

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/animation/core/l2;->n:J

    .line 3
    sub-long v0, p1, v0

    .line 5
    iput-wide p1, p0, Landroidx/compose/animation/core/l2;->n:J

    .line 7
    long-to-double p1, v0

    .line 8
    iget v0, p0, Landroidx/compose/animation/core/l2;->r:F

    .line 10
    float-to-double v0, v0

    .line 11
    div-double/2addr p1, v0

    .line 12
    invoke-static {p1, p2}, Lkotlin/math/MathKt;->M0(D)J

    .line 15
    move-result-wide p1

    .line 16
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->o:Landroidx/collection/n2;

    .line 18
    invoke-virtual {v0}, Landroidx/collection/z2;->I()Z

    .line 21
    move-result v0

    .line 22
    const/4 v1, 0x0

    .line 23
    if-eqz v0, :cond_4

    .line 25
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->o:Landroidx/collection/n2;

    .line 27
    iget-object v2, v0, Landroidx/collection/z2;->a:[Ljava/lang/Object;

    .line 29
    iget v0, v0, Landroidx/collection/z2;->b:I

    .line 31
    const/4 v3, 0x0

    .line 32
    move v4, v3

    .line 33
    :goto_0
    if-ge v4, v0, :cond_0

    .line 35
    aget-object v5, v2, v4

    .line 37
    check-cast v5, Landroidx/compose/animation/core/l2$b;

    .line 39
    invoke-direct {p0, v5, p1, p2}, Landroidx/compose/animation/core/l2;->R(Landroidx/compose/animation/core/l2$b;J)V

    .line 42
    const/4 v6, 0x1

    .line 43
    invoke-virtual {v5, v6}, Landroidx/compose/animation/core/l2$b;->k(Z)V

    .line 46
    add-int/lit8 v4, v4, 0x1

    .line 48
    goto :goto_0

    .line 49
    :cond_0
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->f:Landroidx/compose/animation/core/n3;

    .line 51
    if-eqz v0, :cond_1

    .line 53
    invoke-virtual {v0}, Landroidx/compose/animation/core/n3;->b0()V

    .line 56
    :cond_1
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->o:Landroidx/collection/n2;

    .line 58
    iget v2, v0, Landroidx/collection/z2;->b:I

    .line 60
    iget-object v4, v0, Landroidx/collection/z2;->a:[Ljava/lang/Object;

    .line 62
    invoke-static {v3, v2}, Lkotlin/ranges/RangesKt;->W1(II)Lkotlin/ranges/IntRange;

    .line 65
    move-result-object v5

    .line 66
    invoke-virtual {v5}, Lkotlin/ranges/IntProgression;->j()I

    .line 69
    move-result v6

    .line 70
    invoke-virtual {v5}, Lkotlin/ranges/IntProgression;->l()I

    .line 73
    move-result v5

    .line 74
    if-gt v6, v5, :cond_3

    .line 76
    :goto_1
    sub-int v7, v6, v3

    .line 78
    aget-object v8, v4, v6

    .line 80
    aput-object v8, v4, v7

    .line 82
    aget-object v7, v4, v6

    .line 84
    check-cast v7, Landroidx/compose/animation/core/l2$b;

    .line 86
    invoke-virtual {v7}, Landroidx/compose/animation/core/l2$b;->h()Z

    .line 89
    move-result v7

    .line 90
    if-eqz v7, :cond_2

    .line 92
    add-int/lit8 v3, v3, 0x1

    .line 94
    :cond_2
    if-eq v6, v5, :cond_3

    .line 96
    add-int/lit8 v6, v6, 0x1

    .line 98
    goto :goto_1

    .line 99
    :cond_3
    sub-int v5, v2, v3

    .line 101
    invoke-static {v4, v1, v5, v2}, Lkotlin/collections/ArraysKt;->M1([Ljava/lang/Object;Ljava/lang/Object;II)V

    .line 104
    iget v2, v0, Landroidx/collection/z2;->b:I

    .line 106
    sub-int/2addr v2, v3

    .line 107
    iput v2, v0, Landroidx/collection/z2;->b:I

    .line 109
    :cond_4
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->p:Landroidx/compose/animation/core/l2$b;

    .line 111
    if-eqz v0, :cond_6

    .line 113
    iget-wide v2, p0, Landroidx/compose/animation/core/l2;->g:J

    .line 115
    invoke-virtual {v0, v2, v3}, Landroidx/compose/animation/core/l2$b;->l(J)V

    .line 118
    invoke-direct {p0, v0, p1, p2}, Landroidx/compose/animation/core/l2;->R(Landroidx/compose/animation/core/l2$b;J)V

    .line 121
    invoke-virtual {v0}, Landroidx/compose/animation/core/l2$b;->g()F

    .line 124
    move-result p1

    .line 125
    invoke-direct {p0, p1}, Landroidx/compose/animation/core/l2;->Z(F)V

    .line 128
    invoke-virtual {v0}, Landroidx/compose/animation/core/l2$b;->g()F

    .line 131
    move-result p1

    .line 132
    const/high16 p2, 0x3f800000    # 1.0f

    .line 134
    cmpg-float p1, p1, p2

    .line 136
    if-nez p1, :cond_5

    .line 138
    iput-object v1, p0, Landroidx/compose/animation/core/l2;->p:Landroidx/compose/animation/core/l2$b;

    .line 140
    :cond_5
    invoke-direct {p0}, Landroidx/compose/animation/core/l2;->W()V

    .line 143
    :cond_6
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 145
    return-object p0
.end method

.method public static E(Landroidx/compose/animation/core/l2;Ljava/lang/Object;Landroidx/compose/animation/core/z0;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    if-eqz p5, :cond_0

    .line 5
    iget-object p1, p0, Landroidx/compose/animation/core/l2;->c:Landroidx/compose/runtime/e5;

    .line 7
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    :cond_0
    and-int/lit8 p4, p4, 0x2

    .line 13
    if-eqz p4, :cond_1

    .line 15
    const/4 p2, 0x0

    .line 16
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/animation/core/l2;->D(Ljava/lang/Object;Landroidx/compose/animation/core/z0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 19
    move-result-object p0

    .line 20
    return-object p0
.end method

.method private final F(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/animation/core/l2;->n:J

    .line 3
    const-wide/high16 v2, -0x8000000000000000L

    .line 5
    cmp-long v0, v0, v2

    .line 7
    if-nez v0, :cond_1

    .line 9
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->q:Lkotlin/jvm/functions/Function1;

    .line 11
    invoke-static {v0, p1}, Landroidx/compose/runtime/b4;->f(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    move-result-object p1

    .line 15
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 17
    if-ne p1, v0, :cond_0

    .line 19
    return-object p1

    .line 20
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 22
    return-object p1

    .line 23
    :cond_1
    invoke-direct {p0, p1}, Landroidx/compose/animation/core/l2;->B(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 26
    move-result-object p1

    .line 27
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    if-ne p1, v0, :cond_2

    .line 31
    return-object p1

    .line 32
    :cond_2
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    return-object p1
.end method

.method private final G()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->f:Landroidx/compose/animation/core/n3;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/animation/core/n3;->n()V

    .line 8
    :cond_0
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->o:Landroidx/collection/n2;

    .line 10
    invoke-virtual {v0}, Landroidx/collection/n2;->l0()V

    .line 13
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->p:Landroidx/compose/animation/core/l2$b;

    .line 15
    if-eqz v0, :cond_1

    .line 17
    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, Landroidx/compose/animation/core/l2;->p:Landroidx/compose/animation/core/l2$b;

    .line 20
    const/high16 v0, 0x3f800000    # 1.0f

    .line 22
    invoke-direct {p0, v0}, Landroidx/compose/animation/core/l2;->Z(F)V

    .line 25
    invoke-direct {p0}, Landroidx/compose/animation/core/l2;->W()V

    .line 28
    :cond_1
    return-void
.end method

.method private static final H(Landroidx/compose/animation/core/l2;J)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/animation/core/l2;->n:J

    .line 3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    return-object p0
.end method

.method private final O()V
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->f:Landroidx/compose/animation/core/n3;

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v1, p0, Landroidx/compose/animation/core/l2;->p:Landroidx/compose/animation/core/l2$b;

    .line 8
    const/4 v2, 0x0

    .line 9
    if-nez v1, :cond_4

    .line 11
    iget-wide v3, p0, Landroidx/compose/animation/core/l2;->g:J

    .line 13
    const-wide/16 v5, 0x0

    .line 15
    cmp-long v1, v3, v5

    .line 17
    if-lez v1, :cond_3

    .line 19
    iget-object v1, p0, Landroidx/compose/animation/core/l2;->j:Landroidx/compose/runtime/b5;

    .line 21
    invoke-interface {v1}, Landroidx/compose/runtime/d2;->d()F

    .line 24
    move-result v1

    .line 25
    const/high16 v3, 0x3f800000    # 1.0f

    .line 27
    cmpg-float v1, v1, v3

    .line 29
    if-nez v1, :cond_1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    iget-object v1, p0, Landroidx/compose/animation/core/l2;->d:Landroidx/compose/runtime/e5;

    .line 34
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 37
    move-result-object v1

    .line 38
    iget-object v3, p0, Landroidx/compose/animation/core/l2;->c:Landroidx/compose/runtime/e5;

    .line 40
    invoke-interface {v3}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 43
    move-result-object v3

    .line 44
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 47
    move-result v1

    .line 48
    if-eqz v1, :cond_2

    .line 50
    goto :goto_0

    .line 51
    :cond_2
    new-instance v1, Landroidx/compose/animation/core/l2$b;

    .line 53
    invoke-direct {v1}, Landroidx/compose/animation/core/l2$b;-><init>()V

    .line 56
    iget-object v3, p0, Landroidx/compose/animation/core/l2;->j:Landroidx/compose/runtime/b5;

    .line 58
    invoke-interface {v3}, Landroidx/compose/runtime/d2;->d()F

    .line 61
    move-result v3

    .line 62
    invoke-virtual {v1, v3}, Landroidx/compose/animation/core/l2$b;->p(F)V

    .line 65
    iget-wide v3, p0, Landroidx/compose/animation/core/l2;->g:J

    .line 67
    invoke-virtual {v1, v3, v4}, Landroidx/compose/animation/core/l2$b;->l(J)V

    .line 70
    long-to-double v3, v3

    .line 71
    iget-object v5, p0, Landroidx/compose/animation/core/l2;->j:Landroidx/compose/runtime/b5;

    .line 73
    invoke-interface {v5}, Landroidx/compose/runtime/d2;->d()F

    .line 76
    move-result v5

    .line 77
    float-to-double v5, v5

    .line 78
    const-wide/high16 v7, 0x3ff0000000000000L    # 1.0

    .line 80
    sub-double/2addr v7, v5

    .line 81
    mul-double/2addr v7, v3

    .line 82
    invoke-static {v7, v8}, Lkotlin/math/MathKt;->M0(D)J

    .line 85
    move-result-wide v3

    .line 86
    invoke-virtual {v1, v3, v4}, Landroidx/compose/animation/core/l2$b;->j(J)V

    .line 89
    invoke-virtual {v1}, Landroidx/compose/animation/core/l2$b;->f()Landroidx/compose/animation/core/r;

    .line 92
    move-result-object v3

    .line 93
    iget-object v4, p0, Landroidx/compose/animation/core/l2;->j:Landroidx/compose/runtime/b5;

    .line 95
    invoke-interface {v4}, Landroidx/compose/runtime/d2;->d()F

    .line 98
    move-result v4

    .line 99
    const/4 v5, 0x0

    .line 100
    invoke-virtual {v3, v5, v4}, Landroidx/compose/animation/core/r;->e(IF)V

    .line 103
    goto :goto_1

    .line 104
    :cond_3
    :goto_0
    move-object v1, v2

    .line 105
    :cond_4
    :goto_1
    if-eqz v1, :cond_5

    .line 107
    iget-wide v3, p0, Landroidx/compose/animation/core/l2;->g:J

    .line 109
    invoke-virtual {v1, v3, v4}, Landroidx/compose/animation/core/l2$b;->l(J)V

    .line 112
    iget-object v3, p0, Landroidx/compose/animation/core/l2;->o:Landroidx/collection/n2;

    .line 114
    invoke-virtual {v3, v1}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 117
    invoke-virtual {v0, v1}, Landroidx/compose/animation/core/n3;->R(Landroidx/compose/animation/core/l2$b;)V

    .line 120
    :cond_5
    iput-object v2, p0, Landroidx/compose/animation/core/l2;->p:Landroidx/compose/animation/core/l2$b;

    .line 122
    return-void
.end method

.method private final R(Landroidx/compose/animation/core/l2$b;J)V
    .locals 8

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/animation/core/l2$b;->e()J

    .line 4
    move-result-wide v0

    .line 5
    add-long v3, v0, p2

    .line 7
    invoke-virtual {p1, v3, v4}, Landroidx/compose/animation/core/l2$b;->n(J)V

    .line 10
    invoke-virtual {p1}, Landroidx/compose/animation/core/l2$b;->b()J

    .line 13
    move-result-wide p2

    .line 14
    cmp-long v0, v3, p2

    .line 16
    const/high16 v1, 0x3f800000    # 1.0f

    .line 18
    if-ltz v0, :cond_0

    .line 20
    invoke-virtual {p1, v1}, Landroidx/compose/animation/core/l2$b;->p(F)V

    .line 23
    return-void

    .line 24
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/animation/core/l2$b;->a()Landroidx/compose/animation/core/w4;

    .line 27
    move-result-object v2

    .line 28
    const/4 v0, 0x0

    .line 29
    if-eqz v2, :cond_2

    .line 31
    invoke-virtual {p1}, Landroidx/compose/animation/core/l2$b;->f()Landroidx/compose/animation/core/r;

    .line 34
    move-result-object v5

    .line 35
    sget-object v6, Landroidx/compose/animation/core/l2;->w:Landroidx/compose/animation/core/r;

    .line 37
    invoke-virtual {p1}, Landroidx/compose/animation/core/l2$b;->d()Landroidx/compose/animation/core/r;

    .line 40
    move-result-object p2

    .line 41
    if-nez p2, :cond_1

    .line 43
    sget-object p2, Landroidx/compose/animation/core/l2;->v:Landroidx/compose/animation/core/r;

    .line 45
    :cond_1
    move-object v7, p2

    .line 46
    invoke-interface/range {v2 .. v7}, Landroidx/compose/animation/core/w4;->i(JLandroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;Landroidx/compose/animation/core/v;)Landroidx/compose/animation/core/v;

    .line 49
    move-result-object p2

    .line 50
    check-cast p2, Landroidx/compose/animation/core/r;

    .line 52
    invoke-virtual {p2, v0}, Landroidx/compose/animation/core/r;->a(I)F

    .line 55
    move-result p2

    .line 56
    const/4 p3, 0x0

    .line 57
    invoke-static {p2, p3, v1}, Lkotlin/ranges/RangesKt;->H(FFF)F

    .line 60
    move-result p2

    .line 61
    invoke-virtual {p1, p2}, Landroidx/compose/animation/core/l2$b;->p(F)V

    .line 64
    return-void

    .line 65
    :cond_2
    invoke-virtual {p1}, Landroidx/compose/animation/core/l2$b;->f()Landroidx/compose/animation/core/r;

    .line 68
    move-result-object v2

    .line 69
    invoke-virtual {v2, v0}, Landroidx/compose/animation/core/r;->a(I)F

    .line 72
    move-result v0

    .line 73
    long-to-float v2, v3

    .line 74
    long-to-float p2, p2

    .line 75
    div-float/2addr v2, p2

    .line 76
    const/4 p2, 0x1

    .line 77
    int-to-float p2, p2

    .line 78
    sub-float/2addr p2, v2

    .line 79
    mul-float/2addr p2, v0

    .line 80
    mul-float/2addr v2, v1

    .line 81
    add-float/2addr v2, p2

    .line 82
    invoke-virtual {p1, v2}, Landroidx/compose/animation/core/l2$b;->p(F)V

    .line 85
    return-void
.end method

.method private static final S(Landroidx/compose/animation/core/l2;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->f:Landroidx/compose/animation/core/n3;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/animation/core/n3;->z()J

    .line 8
    move-result-wide v0

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const-wide/16 v0, 0x0

    .line 12
    :goto_0
    iput-wide v0, p0, Landroidx/compose/animation/core/l2;->g:J

    .line 14
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    return-object p0
.end method

.method private final T(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/animation/core/l2$d;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/compose/animation/core/l2$d;

    .line 8
    iget v1, v0, Landroidx/compose/animation/core/l2$d;->c:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/animation/core/l2$d;->c:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/animation/core/l2$d;

    .line 22
    invoke-direct {v0, p0, p1}, Landroidx/compose/animation/core/l2$d;-><init>(Landroidx/compose/animation/core/l2;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p1, v0, Landroidx/compose/animation/core/l2$d;->a:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/animation/core/l2$d;->c:I

    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    const-wide/high16 v5, -0x8000000000000000L

    .line 35
    if-eqz v2, :cond_3

    .line 37
    if-eq v2, v4, :cond_2

    .line 39
    if-ne v2, v3, :cond_1

    .line 41
    goto :goto_1

    .line 42
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 44
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 46
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 49
    throw p1

    .line 50
    :cond_2
    :goto_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 53
    goto :goto_2

    .line 54
    :cond_3
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 57
    iget-object p1, p0, Landroidx/compose/animation/core/l2;->o:Landroidx/collection/n2;

    .line 59
    invoke-virtual {p1}, Landroidx/collection/z2;->H()Z

    .line 62
    move-result p1

    .line 63
    if-eqz p1, :cond_4

    .line 65
    iget-object p1, p0, Landroidx/compose/animation/core/l2;->p:Landroidx/compose/animation/core/l2$b;

    .line 67
    if-nez p1, :cond_4

    .line 69
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 71
    return-object p1

    .line 72
    :cond_4
    invoke-interface {v0}, Lkotlin/coroutines/Continuation;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 75
    move-result-object p1

    .line 76
    invoke-static {p1}, Landroidx/compose/animation/core/h3;->J(Lkotlin/coroutines/CoroutineContext;)F

    .line 79
    move-result p1

    .line 80
    const/4 v2, 0x0

    .line 81
    cmpg-float p1, p1, v2

    .line 83
    if-nez p1, :cond_5

    .line 85
    invoke-direct {p0}, Landroidx/compose/animation/core/l2;->G()V

    .line 88
    iput-wide v5, p0, Landroidx/compose/animation/core/l2;->n:J

    .line 90
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 92
    return-object p1

    .line 93
    :cond_5
    iget-wide v7, p0, Landroidx/compose/animation/core/l2;->n:J

    .line 95
    cmp-long p1, v7, v5

    .line 97
    if-nez p1, :cond_6

    .line 99
    iget-object p1, p0, Landroidx/compose/animation/core/l2;->q:Lkotlin/jvm/functions/Function1;

    .line 101
    iput v4, v0, Landroidx/compose/animation/core/l2$d;->c:I

    .line 103
    invoke-interface {v0}, Lkotlin/coroutines/Continuation;->getContext()Lkotlin/coroutines/CoroutineContext;

    .line 106
    move-result-object v2

    .line 107
    invoke-static {v2}, Landroidx/compose/runtime/b4;->a(Lkotlin/coroutines/CoroutineContext;)Landroidx/compose/runtime/a4;

    .line 110
    move-result-object v2

    .line 111
    invoke-interface {v2, p1, v0}, Landroidx/compose/runtime/a4;->z(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 114
    move-result-object p1

    .line 115
    if-ne p1, v1, :cond_6

    .line 117
    goto :goto_4

    .line 118
    :cond_6
    :goto_2
    iget-object p1, p0, Landroidx/compose/animation/core/l2;->o:Landroidx/collection/n2;

    .line 120
    invoke-virtual {p1}, Landroidx/collection/z2;->I()Z

    .line 123
    move-result p1

    .line 124
    if-nez p1, :cond_8

    .line 126
    iget-object p1, p0, Landroidx/compose/animation/core/l2;->p:Landroidx/compose/animation/core/l2$b;

    .line 128
    if-eqz p1, :cond_7

    .line 130
    goto :goto_3

    .line 131
    :cond_7
    iput-wide v5, p0, Landroidx/compose/animation/core/l2;->n:J

    .line 133
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 135
    return-object p1

    .line 136
    :cond_8
    :goto_3
    iput v3, v0, Landroidx/compose/animation/core/l2$d;->c:I

    .line 138
    invoke-direct {p0, v0}, Landroidx/compose/animation/core/l2;->B(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 141
    move-result-object p1

    .line 142
    if-ne p1, v1, :cond_6

    .line 144
    :goto_4
    return-object v1
.end method

.method public static V(Landroidx/compose/animation/core/l2;FLjava/lang/Object;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p4, 0x2

    .line 3
    if-eqz p4, :cond_0

    .line 5
    iget-object p2, p0, Landroidx/compose/animation/core/l2;->c:Landroidx/compose/runtime/e5;

    .line 7
    invoke-interface {p2}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 10
    move-result-object p2

    .line 11
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Landroidx/compose/animation/core/l2;->U(FLjava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method private final W()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->f:Landroidx/compose/animation/core/n3;

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v1, p0, Landroidx/compose/animation/core/l2;->j:Landroidx/compose/runtime/b5;

    .line 8
    invoke-interface {v1}, Landroidx/compose/runtime/d2;->d()F

    .line 11
    move-result v1

    .line 12
    float-to-double v1, v1

    .line 13
    invoke-virtual {v0}, Landroidx/compose/animation/core/n3;->z()J

    .line 16
    move-result-wide v3

    .line 17
    long-to-double v3, v3

    .line 18
    mul-double/2addr v1, v3

    .line 19
    invoke-static {v1, v2}, Lkotlin/math/MathKt;->M0(D)J

    .line 22
    move-result-wide v1

    .line 23
    invoke-virtual {v0, v1, v2}, Landroidx/compose/animation/core/n3;->Q(J)V

    .line 26
    return-void
.end method

.method private final Z(F)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->j:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/b5;->A(F)V

    .line 6
    return-void
.end method

.method private final d0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/animation/core/l2$g;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/compose/animation/core/l2$g;

    .line 8
    iget v1, v0, Landroidx/compose/animation/core/l2$g;->d:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/animation/core/l2$g;->d:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/animation/core/l2$g;

    .line 22
    invoke-direct {v0, p0, p1}, Landroidx/compose/animation/core/l2$g;-><init>(Landroidx/compose/animation/core/l2;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p1, v0, Landroidx/compose/animation/core/l2$g;->b:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/animation/core/l2$g;->d:I

    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_3

    .line 36
    if-eq v2, v5, :cond_2

    .line 38
    if-ne v2, v3, :cond_1

    .line 40
    iget-object v0, v0, Landroidx/compose/animation/core/l2$g;->a:Ljava/lang/Object;

    .line 42
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 45
    goto :goto_3

    .line 46
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 48
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    throw p1

    .line 54
    :cond_2
    iget-object v2, v0, Landroidx/compose/animation/core/l2$g;->a:Ljava/lang/Object;

    .line 56
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 59
    move-object p1, v2

    .line 60
    goto :goto_1

    .line 61
    :cond_3
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 64
    iget-object p1, p0, Landroidx/compose/animation/core/l2;->c:Landroidx/compose/runtime/e5;

    .line 66
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 69
    move-result-object p1

    .line 70
    iget-object v2, p0, Landroidx/compose/animation/core/l2;->l:Lkotlinx/coroutines/sync/a;

    .line 72
    iput-object p1, v0, Landroidx/compose/animation/core/l2$g;->a:Ljava/lang/Object;

    .line 74
    iput v5, v0, Landroidx/compose/animation/core/l2$g;->d:I

    .line 76
    invoke-static {v2, v4, v0, v5, v4}, Lkotlinx/coroutines/sync/a$a;->b(Lkotlinx/coroutines/sync/a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 79
    move-result-object v2

    .line 80
    if-ne v2, v1, :cond_4

    .line 82
    goto :goto_2

    .line 83
    :cond_4
    :goto_1
    iput-object p1, v0, Landroidx/compose/animation/core/l2$g;->a:Ljava/lang/Object;

    .line 85
    iput v3, v0, Landroidx/compose/animation/core/l2$g;->d:I

    .line 87
    new-instance v2, Lkotlinx/coroutines/p;

    .line 89
    invoke-static {v0}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->e(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 92
    move-result-object v0

    .line 93
    invoke-direct {v2, v0, v5}, Lkotlinx/coroutines/p;-><init>(Lkotlin/coroutines/Continuation;I)V

    .line 96
    invoke-virtual {v2}, Lkotlinx/coroutines/p;->j0()V

    .line 99
    iput-object v2, p0, Landroidx/compose/animation/core/l2;->k:Lkotlinx/coroutines/n;

    .line 101
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->l:Lkotlinx/coroutines/sync/a;

    .line 103
    invoke-static {v0, v4, v5, v4}, Lkotlinx/coroutines/sync/a$a;->d(Lkotlinx/coroutines/sync/a;Ljava/lang/Object;ILjava/lang/Object;)V

    .line 106
    invoke-virtual {v2}, Lkotlinx/coroutines/p;->x()Ljava/lang/Object;

    .line 109
    move-result-object v0

    .line 110
    if-ne v0, v1, :cond_5

    .line 112
    :goto_2
    return-object v1

    .line 113
    :cond_5
    move-object v6, v0

    .line 114
    move-object v0, p1

    .line 115
    move-object p1, v6

    .line 116
    :goto_3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 119
    move-result p1

    .line 120
    if-eqz p1, :cond_6

    .line 122
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 124
    return-object p1

    .line 125
    :cond_6
    const-wide/high16 v0, -0x8000000000000000L

    .line 127
    iput-wide v0, p0, Landroidx/compose/animation/core/l2;->n:J

    .line 129
    new-instance p1, Ljava/util/concurrent/CancellationException;

    .line 131
    const-string v0, "targetState while waiting for composition"

    .line 133
    invoke-direct {p1, v0}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 136
    throw p1
.end method

.method private final e0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p1, Landroidx/compose/animation/core/l2$h;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p1

    .line 6
    check-cast v0, Landroidx/compose/animation/core/l2$h;

    .line 8
    iget v1, v0, Landroidx/compose/animation/core/l2$h;->d:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/animation/core/l2$h;->d:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/animation/core/l2$h;

    .line 22
    invoke-direct {v0, p0, p1}, Landroidx/compose/animation/core/l2$h;-><init>(Landroidx/compose/animation/core/l2;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p1, v0, Landroidx/compose/animation/core/l2$h;->b:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/animation/core/l2$h;->d:I

    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x0

    .line 33
    const/4 v5, 0x1

    .line 34
    if-eqz v2, :cond_3

    .line 36
    if-eq v2, v5, :cond_2

    .line 38
    if-ne v2, v3, :cond_1

    .line 40
    iget-object v0, v0, Landroidx/compose/animation/core/l2$h;->a:Ljava/lang/Object;

    .line 42
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 45
    goto :goto_3

    .line 46
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 48
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 50
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 53
    throw p1

    .line 54
    :cond_2
    iget-object v2, v0, Landroidx/compose/animation/core/l2$h;->a:Ljava/lang/Object;

    .line 56
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 59
    move-object p1, v2

    .line 60
    goto :goto_1

    .line 61
    :cond_3
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 64
    iget-object p1, p0, Landroidx/compose/animation/core/l2;->c:Landroidx/compose/runtime/e5;

    .line 66
    invoke-interface {p1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 69
    move-result-object p1

    .line 70
    iget-object v2, p0, Landroidx/compose/animation/core/l2;->l:Lkotlinx/coroutines/sync/a;

    .line 72
    iput-object p1, v0, Landroidx/compose/animation/core/l2$h;->a:Ljava/lang/Object;

    .line 74
    iput v5, v0, Landroidx/compose/animation/core/l2$h;->d:I

    .line 76
    invoke-static {v2, v4, v0, v5, v4}, Lkotlinx/coroutines/sync/a$a;->b(Lkotlinx/coroutines/sync/a;Ljava/lang/Object;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 79
    move-result-object v2

    .line 80
    if-ne v2, v1, :cond_4

    .line 82
    goto :goto_2

    .line 83
    :cond_4
    :goto_1
    iget-object v2, p0, Landroidx/compose/animation/core/l2;->e:Ljava/lang/Object;

    .line 85
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 88
    move-result v2

    .line 89
    if-eqz v2, :cond_5

    .line 91
    iget-object p1, p0, Landroidx/compose/animation/core/l2;->l:Lkotlinx/coroutines/sync/a;

    .line 93
    invoke-static {p1, v4, v5, v4}, Lkotlinx/coroutines/sync/a$a;->d(Lkotlinx/coroutines/sync/a;Ljava/lang/Object;ILjava/lang/Object;)V

    .line 96
    goto :goto_4

    .line 97
    :cond_5
    iput-object p1, v0, Landroidx/compose/animation/core/l2$h;->a:Ljava/lang/Object;

    .line 99
    iput v3, v0, Landroidx/compose/animation/core/l2$h;->d:I

    .line 101
    new-instance v2, Lkotlinx/coroutines/p;

    .line 103
    invoke-static {v0}, Lkotlin/coroutines/intrinsics/IntrinsicsKt;->e(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 106
    move-result-object v0

    .line 107
    invoke-direct {v2, v0, v5}, Lkotlinx/coroutines/p;-><init>(Lkotlin/coroutines/Continuation;I)V

    .line 110
    invoke-virtual {v2}, Lkotlinx/coroutines/p;->j0()V

    .line 113
    iput-object v2, p0, Landroidx/compose/animation/core/l2;->k:Lkotlinx/coroutines/n;

    .line 115
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->l:Lkotlinx/coroutines/sync/a;

    .line 117
    invoke-static {v0, v4, v5, v4}, Lkotlinx/coroutines/sync/a$a;->d(Lkotlinx/coroutines/sync/a;Ljava/lang/Object;ILjava/lang/Object;)V

    .line 120
    invoke-virtual {v2}, Lkotlinx/coroutines/p;->x()Ljava/lang/Object;

    .line 123
    move-result-object v0

    .line 124
    if-ne v0, v1, :cond_6

    .line 126
    :goto_2
    return-object v1

    .line 127
    :cond_6
    move-object v6, v0

    .line 128
    move-object v0, p1

    .line 129
    move-object p1, v6

    .line 130
    :goto_3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 133
    move-result v1

    .line 134
    if-eqz v1, :cond_7

    .line 136
    :goto_4
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 138
    return-object p1

    .line 139
    :cond_7
    const-wide/high16 v1, -0x8000000000000000L

    .line 141
    iput-wide v1, p0, Landroidx/compose/animation/core/l2;->n:J

    .line 143
    new-instance v1, Ljava/util/concurrent/CancellationException;

    .line 145
    new-instance v2, Ljava/lang/StringBuilder;

    .line 147
    const-string v3, "snapTo() was canceled because state was changed to "

    .line 149
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 152
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 155
    const-string p1, " instead of "

    .line 157
    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 160
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 163
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 166
    move-result-object p1

    .line 167
    invoke-direct {v1, p1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    .line 170
    throw v1
.end method

.method public static synthetic i(Landroidx/compose/animation/core/l2;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/animation/core/l2;->S(Landroidx/compose/animation/core/l2;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic j(Landroidx/compose/animation/core/l2;J)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/animation/core/l2;->C(Landroidx/compose/animation/core/l2;J)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static k(Landroidx/compose/animation/core/l2;J)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/animation/core/l2;->n:J

    .line 3
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    return-object p0
.end method

.method public static final synthetic l(Landroidx/compose/animation/core/l2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/animation/core/l2;->B(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic m(Landroidx/compose/animation/core/l2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/animation/core/l2;->F(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic n(Landroidx/compose/animation/core/l2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/animation/core/l2;->G()V

    .line 4
    return-void
.end method

.method public static final synthetic o()Landroidx/compose/animation/core/l2$a;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/core/l2;->t:Landroidx/compose/animation/core/l2$a;

    .line 3
    return-object v0
.end method

.method public static final synthetic p(Landroidx/compose/animation/core/l2;)Landroidx/compose/animation/core/l2$b;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/animation/core/l2;->p:Landroidx/compose/animation/core/l2$b;

    .line 3
    return-object p0
.end method

.method public static final synthetic q(Landroidx/compose/animation/core/l2;)Landroidx/collection/n2;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/animation/core/l2;->o:Landroidx/collection/n2;

    .line 3
    return-object p0
.end method

.method public static final synthetic r()Landroidx/compose/animation/core/r;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/core/l2;->w:Landroidx/compose/animation/core/r;

    .line 3
    return-object v0
.end method

.method public static final synthetic s()Landroidx/compose/animation/core/r;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/core/l2;->v:Landroidx/compose/animation/core/r;

    .line 3
    return-object v0
.end method

.method public static final synthetic t(Landroidx/compose/animation/core/l2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/animation/core/l2;->O()V

    .line 4
    return-void
.end method

.method public static final synthetic u(Landroidx/compose/animation/core/l2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/animation/core/l2;->T(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic v(Landroidx/compose/animation/core/l2;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/animation/core/l2;->W()V

    .line 4
    return-void
.end method

.method public static final synthetic w(Landroidx/compose/animation/core/l2;Landroidx/compose/animation/core/l2$b;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/core/l2;->p:Landroidx/compose/animation/core/l2$b;

    .line 3
    return-void
.end method

.method public static final synthetic x(Landroidx/compose/animation/core/l2;F)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/animation/core/l2;->Z(F)V

    .line 4
    return-void
.end method

.method public static final synthetic y(Landroidx/compose/animation/core/l2;J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/animation/core/l2;->n:J

    .line 3
    return-void
.end method

.method public static final synthetic z(Landroidx/compose/animation/core/l2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/animation/core/l2;->d0(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final D(Ljava/lang/Object;Landroidx/compose/animation/core/z0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .param p2    # Landroidx/compose/animation/core/z0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;",
            "Landroidx/compose/animation/core/z0<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v1, p0, Landroidx/compose/animation/core/l2;->f:Landroidx/compose/animation/core/n3;

    .line 3
    if-nez v1, :cond_0

    .line 5
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    return-object p1

    .line 8
    :cond_0
    iget-object v6, p0, Landroidx/compose/animation/core/l2;->m:Landroidx/compose/animation/core/b2;

    .line 10
    new-instance v0, Landroidx/compose/animation/core/l2$c;

    .line 12
    const/4 v5, 0x0

    .line 13
    move-object v2, p0

    .line 14
    move-object v3, p1

    .line 15
    move-object v4, p2

    .line 16
    invoke-direct/range {v0 .. v5}, Landroidx/compose/animation/core/l2$c;-><init>(Landroidx/compose/animation/core/n3;Landroidx/compose/animation/core/l2;Ljava/lang/Object;Landroidx/compose/animation/core/z0;Lkotlin/coroutines/Continuation;)V

    .line 19
    const/4 v4, 0x1

    .line 20
    const/4 v1, 0x0

    .line 21
    move-object v3, p3

    .line 22
    move-object v2, v0

    .line 23
    move-object v0, v6

    .line 24
    invoke-static/range {v0 .. v5}, Landroidx/compose/animation/core/b2;->e(Landroidx/compose/animation/core/b2;Landroidx/compose/animation/core/z1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 27
    move-result-object p1

    .line 28
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 30
    if-ne p1, p2, :cond_1

    .line 32
    return-object p1

    .line 33
    :cond_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 35
    return-object p1
.end method

.method public final I()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TS;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->e:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public final J()Lkotlinx/coroutines/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/n<",
            "TS;>;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->k:Lkotlinx/coroutines/n;

    .line 3
    return-object v0
.end method

.method public final K()Lkotlinx/coroutines/sync/a;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->l:Lkotlinx/coroutines/sync/a;

    .line 3
    return-object v0
.end method

.method public final L()F
    .locals 1
    .annotation build Landroidx/annotation/x;
        from = 0.0
        to = 1.0
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->j:Landroidx/compose/runtime/b5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d2;->d()F

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public final M()Landroidx/compose/runtime/snapshots/q0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->i:Landroidx/compose/runtime/snapshots/q0;

    .line 3
    return-object v0
.end method

.method public final N()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/animation/core/l2;->g:J

    .line 3
    return-wide v0
.end method

.method public final P()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->i:Landroidx/compose/runtime/snapshots/q0;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-static {}, Landroidx/compose/animation/core/y3;->m()Lkotlin/jvm/functions/Function1;

    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, Landroidx/compose/animation/core/l2;->h:Lkotlin/jvm/functions/Function0;

    .line 11
    invoke-virtual {v0, p0, v1, v2}, Landroidx/compose/runtime/snapshots/q0;->m(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V

    .line 14
    :cond_0
    return-void
.end method

.method public final Q()V
    .locals 5

    .prologue
    .line 1
    iget-wide v0, p0, Landroidx/compose/animation/core/l2;->g:J

    .line 3
    invoke-virtual {p0}, Landroidx/compose/animation/core/l2;->P()V

    .line 6
    iget-wide v2, p0, Landroidx/compose/animation/core/l2;->g:J

    .line 8
    cmp-long v0, v0, v2

    .line 10
    if-eqz v0, :cond_2

    .line 12
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->p:Landroidx/compose/animation/core/l2$b;

    .line 14
    if-eqz v0, :cond_1

    .line 16
    invoke-virtual {v0}, Landroidx/compose/animation/core/l2$b;->e()J

    .line 19
    move-result-wide v1

    .line 20
    iget-wide v3, p0, Landroidx/compose/animation/core/l2;->g:J

    .line 22
    cmp-long v1, v1, v3

    .line 24
    if-lez v1, :cond_0

    .line 26
    invoke-direct {p0}, Landroidx/compose/animation/core/l2;->G()V

    .line 29
    return-void

    .line 30
    :cond_0
    invoke-virtual {v0, v3, v4}, Landroidx/compose/animation/core/l2$b;->l(J)V

    .line 33
    invoke-virtual {v0}, Landroidx/compose/animation/core/l2$b;->a()Landroidx/compose/animation/core/w4;

    .line 36
    move-result-object v1

    .line 37
    if-nez v1, :cond_2

    .line 39
    invoke-virtual {v0}, Landroidx/compose/animation/core/l2$b;->f()Landroidx/compose/animation/core/r;

    .line 42
    move-result-object v1

    .line 43
    const/4 v2, 0x0

    .line 44
    invoke-virtual {v1, v2}, Landroidx/compose/animation/core/r;->a(I)F

    .line 47
    move-result v1

    .line 48
    float-to-double v1, v1

    .line 49
    const-wide/high16 v3, 0x3ff0000000000000L    # 1.0

    .line 51
    sub-double/2addr v3, v1

    .line 52
    iget-wide v1, p0, Landroidx/compose/animation/core/l2;->g:J

    .line 54
    long-to-double v1, v1

    .line 55
    mul-double/2addr v3, v1

    .line 56
    invoke-static {v3, v4}, Lkotlin/math/MathKt;->M0(D)J

    .line 59
    move-result-wide v1

    .line 60
    invoke-virtual {v0, v1, v2}, Landroidx/compose/animation/core/l2$b;->j(J)V

    .line 63
    return-void

    .line 64
    :cond_1
    const-wide/16 v0, 0x0

    .line 66
    cmp-long v0, v2, v0

    .line 68
    if-eqz v0, :cond_2

    .line 70
    invoke-direct {p0}, Landroidx/compose/animation/core/l2;->W()V

    .line 73
    :cond_2
    return-void
.end method

.method public final U(FLjava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 12
    .param p1    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(FTS;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpg-float v0, v0, p1

    .line 4
    if-gtz v0, :cond_0

    .line 6
    const/high16 v0, 0x3f800000    # 1.0f

    .line 8
    cmpg-float v0, p1, v0

    .line 10
    if-gtz v0, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 15
    const-string v1, "Expecting fraction between 0 and 1. Got "

    .line 17
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 20
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    move-result-object v0

    .line 27
    invoke-static {v0}, Landroidx/compose/animation/core/d2;->d(Ljava/lang/String;)V

    .line 30
    :goto_0
    iget-object v5, p0, Landroidx/compose/animation/core/l2;->f:Landroidx/compose/animation/core/n3;

    .line 32
    if-nez v5, :cond_1

    .line 34
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 36
    return-object p1

    .line 37
    :cond_1
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->c:Landroidx/compose/runtime/e5;

    .line 39
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 42
    move-result-object v3

    .line 43
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->m:Landroidx/compose/animation/core/b2;

    .line 45
    new-instance v1, Landroidx/compose/animation/core/l2$e;

    .line 47
    const/4 v7, 0x0

    .line 48
    move-object v4, p0

    .line 49
    move v6, p1

    .line 50
    move-object v2, p2

    .line 51
    invoke-direct/range {v1 .. v7}, Landroidx/compose/animation/core/l2$e;-><init>(Ljava/lang/Object;Ljava/lang/Object;Landroidx/compose/animation/core/l2;Landroidx/compose/animation/core/n3;FLkotlin/coroutines/Continuation;)V

    .line 54
    const/4 v11, 0x0

    .line 55
    const/4 v10, 0x1

    .line 56
    move-object v9, p3

    .line 57
    move-object v6, v0

    .line 58
    move-object v8, v1

    .line 59
    invoke-static/range {v6 .. v11}, Landroidx/compose/animation/core/b2;->e(Landroidx/compose/animation/core/b2;Landroidx/compose/animation/core/z1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 62
    move-result-object p1

    .line 63
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 65
    if-ne p1, p2, :cond_2

    .line 67
    return-object p1

    .line 68
    :cond_2
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 70
    return-object p1
.end method

.method public final X(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/core/l2;->e:Ljava/lang/Object;

    .line 3
    return-void
.end method

.method public final Y(Lkotlinx/coroutines/n;)V
    .locals 0
    .param p1    # Lkotlinx/coroutines/n;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/n<",
            "-TS;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/core/l2;->k:Lkotlinx/coroutines/n;

    .line 3
    return-void
.end method

.method public a()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TS;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->d:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final a0(Landroidx/compose/runtime/snapshots/q0;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/snapshots/q0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->i:Landroidx/compose/runtime/snapshots/q0;

    .line 3
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_3

    .line 9
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->i:Landroidx/compose/runtime/snapshots/q0;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    invoke-virtual {v0, p0}, Landroidx/compose/runtime/snapshots/q0;->g(Ljava/lang/Object;)V

    .line 16
    :cond_0
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->i:Landroidx/compose/runtime/snapshots/q0;

    .line 18
    if-eqz v0, :cond_1

    .line 20
    invoke-virtual {v0}, Landroidx/compose/runtime/snapshots/q0;->u()V

    .line 23
    :cond_1
    iput-object p1, p0, Landroidx/compose/animation/core/l2;->i:Landroidx/compose/runtime/snapshots/q0;

    .line 25
    if-eqz p1, :cond_2

    .line 27
    invoke-virtual {p1}, Landroidx/compose/runtime/snapshots/q0;->t()V

    .line 30
    :cond_2
    invoke-virtual {p0}, Landroidx/compose/animation/core/l2;->P()V

    .line 33
    :cond_3
    return-void
.end method

.method public b()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TS;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->c:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final b0(J)V
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Landroidx/compose/animation/core/l2;->g:J

    .line 3
    return-void
.end method

.method public final c0(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->f:Landroidx/compose/animation/core/n3;

    .line 3
    if-nez v0, :cond_0

    .line 5
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 7
    return-object p1

    .line 8
    :cond_0
    iget-object v1, p0, Landroidx/compose/animation/core/l2;->d:Landroidx/compose/runtime/e5;

    .line 10
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 13
    move-result-object v1

    .line 14
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    move-result v1

    .line 18
    if-eqz v1, :cond_1

    .line 20
    iget-object v1, p0, Landroidx/compose/animation/core/l2;->c:Landroidx/compose/runtime/e5;

    .line 22
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 25
    move-result-object v1

    .line 26
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_1

    .line 32
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 34
    return-object p1

    .line 35
    :cond_1
    move-object v1, v0

    .line 36
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->m:Landroidx/compose/animation/core/b2;

    .line 38
    new-instance v2, Landroidx/compose/animation/core/l2$f;

    .line 40
    const/4 v3, 0x0

    .line 41
    invoke-direct {v2, p0, p1, v1, v3}, Landroidx/compose/animation/core/l2$f;-><init>(Landroidx/compose/animation/core/l2;Ljava/lang/Object;Landroidx/compose/animation/core/n3;Lkotlin/coroutines/Continuation;)V

    .line 44
    const/4 v5, 0x0

    .line 45
    const/4 v1, 0x0

    .line 46
    const/4 v4, 0x1

    .line 47
    move-object v3, p2

    .line 48
    invoke-static/range {v0 .. v5}, Landroidx/compose/animation/core/b2;->e(Landroidx/compose/animation/core/b2;Landroidx/compose/animation/core/z1;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 51
    move-result-object p1

    .line 52
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 54
    if-ne p1, p2, :cond_2

    .line 56
    return-object p1

    .line 57
    :cond_2
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 59
    return-object p1
.end method

.method public d(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->d:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public f(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TS;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->c:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method public g(Landroidx/compose/animation/core/n3;)V
    .locals 2
    .param p1    # Landroidx/compose/animation/core/n3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n3<",
            "TS;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->f:Landroidx/compose/animation/core/n3;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    if-eqz v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    goto :goto_1

    .line 14
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 15
    :goto_1
    if-nez v0, :cond_2

    .line 17
    new-instance v0, Ljava/lang/StringBuilder;

    .line 19
    const-string v1, "An instance of SeekableTransitionState has been used in different Transitions. Previous instance: "

    .line 21
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 24
    iget-object v1, p0, Landroidx/compose/animation/core/l2;->f:Landroidx/compose/animation/core/n3;

    .line 26
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 29
    const-string v1, ", new instance: "

    .line 31
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 34
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 37
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 40
    move-result-object v0

    .line 41
    invoke-static {v0}, Landroidx/compose/animation/core/d2;->e(Ljava/lang/String;)V

    .line 44
    :cond_2
    iput-object p1, p0, Landroidx/compose/animation/core/l2;->f:Landroidx/compose/animation/core/n3;

    .line 46
    return-void
.end method

.method public h()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/compose/animation/core/l2;->f:Landroidx/compose/animation/core/n3;

    .line 4
    iget-object v0, p0, Landroidx/compose/animation/core/l2;->i:Landroidx/compose/runtime/snapshots/q0;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {v0, p0}, Landroidx/compose/runtime/snapshots/q0;->g(Ljava/lang/Object;)V

    .line 11
    :cond_0
    return-void
.end method
