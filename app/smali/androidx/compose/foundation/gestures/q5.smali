.class public final Landroidx/compose/foundation/gestures/q5;
.super Landroidx/compose/foundation/gestures/n3;
.source "TrackpadScrollingLogic.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/gestures/q5$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTrackpadScrollingLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackpadScrollingLogic.kt\nandroidx/compose/foundation/gestures/TrackpadScrollingLogic\n+ 2 NonTouchScrollingLogic.kt\nandroidx/compose/foundation/gestures/NonTouchScrollingLogic\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n*L\n1#1,200:1\n46#2:201\n103#3:202\n35#3,5:203\n104#3:208\n35#3,3:209\n39#3:213\n150#4:212\n150#4:214\n*S KotlinDebug\n*F\n+ 1 TrackpadScrollingLogic.kt\nandroidx/compose/foundation/gestures/TrackpadScrollingLogic\n*L\n54#1:201\n54#1:202\n54#1:203,5\n54#1:208\n115#1:209,3\n115#1:213\n116#1:212\n130#1:214\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u0001:\u00017BJ\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00121\u0010\u000c\u001a-\u0008\u0001\u0012\u0013\u0012\u00110\u0005\u00a2\u0006\u000c\u0008\u0006\u0012\u0008\u0008\u0007\u0012\u0004\u0008\u0008(\u0008\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0004\u0012\u0006\u0010\u000e\u001a\u00020\r\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u001b\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\u0008\u0012\u0004\u0012\u00020\u00170\u0016H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u001b\u0010\u001c\u001a\u00020\u0013*\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u0017H\u0002\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u001c\u0010 \u001a\u00020\n*\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0017H\u0082@\u00a2\u0006\u0004\u0008 \u0010!J\u001b\u0010%\u001a\u00020#*\u00020\"2\u0006\u0010$\u001a\u00020#H\u0002\u00a2\u0006\u0004\u0008%\u0010&J\'\u0010+\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\'2\u0006\u0010*\u001a\u00020)H\u0016\u00a2\u0006\u0004\u0008+\u0010,J\u0017\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020-H\u0016\u00a2\u0006\u0004\u0008/\u00100R\u001a\u00103\u001a\u0008\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00081\u00102R\u0018\u00106\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008+\u00105\u00a8\u00068"
    }
    d2 = {
        "Landroidx/compose/foundation/gestures/q5;",
        "Landroidx/compose/foundation/gestures/n3;",
        "Landroidx/compose/foundation/gestures/g5;",
        "scrollingLogic",
        "Lkotlin/Function2;",
        "Landroidx/compose/ui/unit/d0;",
        "Lkotlin/ParameterName;",
        "name",
        "velocity",
        "Lkotlin/coroutines/Continuation;",
        "",
        "",
        "onScrollStopped",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "<init>",
        "(Landroidx/compose/foundation/gestures/g5;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/unit/e;)V",
        "Landroidx/compose/ui/input/pointer/s;",
        "pointerEvent",
        "",
        "x",
        "(Landroidx/compose/ui/input/pointer/s;)Z",
        "Lkotlinx/coroutines/channels/p;",
        "Landroidx/compose/foundation/gestures/q5$a;",
        "y",
        "(Lkotlinx/coroutines/channels/p;)Landroidx/compose/foundation/gestures/q5$a;",
        "Lo0/g;",
        "scrollDelta",
        "u",
        "(Landroidx/compose/foundation/gestures/g5;J)Z",
        "A",
        "(Landroidx/compose/foundation/gestures/q5$a;)V",
        "w",
        "(Landroidx/compose/foundation/gestures/g5;Landroidx/compose/foundation/gestures/q5$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/foundation/gestures/m3;",
        "",
        "delta",
        "v",
        "(Landroidx/compose/foundation/gestures/m3;F)F",
        "Landroidx/compose/ui/input/pointer/u;",
        "pass",
        "Landroidx/compose/ui/unit/v;",
        "bounds",
        "h",
        "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V",
        "Lkotlinx/coroutines/r0;",
        "coroutineScope",
        "k",
        "(Lkotlinx/coroutines/r0;)V",
        "g",
        "Lkotlinx/coroutines/channels/p;",
        "channel",
        "Lkotlinx/coroutines/m2;",
        "Lkotlinx/coroutines/m2;",
        "receivingPanEventsJob",
        "a",
        "foundation"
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
        "SMAP\nTrackpadScrollingLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackpadScrollingLogic.kt\nandroidx/compose/foundation/gestures/TrackpadScrollingLogic\n+ 2 NonTouchScrollingLogic.kt\nandroidx/compose/foundation/gestures/NonTouchScrollingLogic\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 Offset.kt\nandroidx/compose/ui/geometry/Offset\n*L\n1#1,200:1\n46#2:201\n103#3:202\n35#3,5:203\n104#3:208\n35#3,3:209\n39#3:213\n150#4:212\n150#4:214\n*S KotlinDebug\n*F\n+ 1 TrackpadScrollingLogic.kt\nandroidx/compose/foundation/gestures/TrackpadScrollingLogic\n*L\n54#1:201\n54#1:202\n54#1:203,5\n54#1:208\n115#1:209,3\n115#1:213\n116#1:212\n130#1:214\n*E\n"
    }
.end annotation


# static fields
.field public static final i:I = 0x8


# instance fields
.field private final g:Lkotlinx/coroutines/channels/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/channels/p<",
            "Landroidx/compose/foundation/gestures/q5$a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private h:Lkotlinx/coroutines/m2;
    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/foundation/gestures/g5;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/unit/e;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/gestures/g5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/g5;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/unit/d0;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Landroidx/compose/ui/unit/e;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/gestures/n3;-><init>(Landroidx/compose/foundation/gestures/g5;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/unit/e;)V

    .line 4
    const/4 p1, 0x0

    .line 5
    const/4 p2, 0x6

    .line 6
    const p3, 0x7fffffff

    .line 9
    invoke-static {p3, p1, p1, p2, p1}, Lkotlinx/coroutines/channels/s;->d(ILkotlinx/coroutines/channels/j;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lkotlinx/coroutines/channels/p;

    .line 12
    move-result-object p1

    .line 13
    iput-object p1, p0, Landroidx/compose/foundation/gestures/q5;->g:Lkotlinx/coroutines/channels/p;

    .line 15
    return-void
.end method

.method private final A(Landroidx/compose/foundation/gestures/q5$a;)V
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/n3;->e()Landroidx/compose/foundation/gestures/a1;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/q5$a;->a()J

    .line 8
    move-result-wide v1

    .line 9
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/q5$a;->b()J

    .line 12
    move-result-wide v3

    .line 13
    invoke-virtual {v0, v1, v2, v3, v4}, Landroidx/compose/foundation/gestures/a1;->a(JJ)V

    .line 16
    return-void
.end method

.method public static synthetic n(Lkotlinx/coroutines/channels/p;)Landroidx/compose/foundation/gestures/q5$a;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/gestures/q5;->z(Lkotlinx/coroutines/channels/p;)Landroidx/compose/foundation/gestures/q5$a;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic o(Landroidx/compose/foundation/gestures/q5;Landroidx/compose/foundation/gestures/m3;F)F
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/gestures/q5;->v(Landroidx/compose/foundation/gestures/m3;F)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic p(Landroidx/compose/foundation/gestures/q5;Landroidx/compose/foundation/gestures/g5;Landroidx/compose/foundation/gestures/q5$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Landroidx/compose/foundation/gestures/q5;->w(Landroidx/compose/foundation/gestures/g5;Landroidx/compose/foundation/gestures/q5$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic q(Landroidx/compose/foundation/gestures/q5;)Lkotlinx/coroutines/channels/p;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/gestures/q5;->g:Lkotlinx/coroutines/channels/p;

    .line 3
    return-object p0
.end method

.method public static final synthetic r(Landroidx/compose/foundation/gestures/q5;Lkotlinx/coroutines/m2;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/q5;->h:Lkotlinx/coroutines/m2;

    .line 3
    return-void
.end method

.method public static final synthetic s(Landroidx/compose/foundation/gestures/q5;Lkotlinx/coroutines/channels/p;)Landroidx/compose/foundation/gestures/q5$a;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/gestures/q5;->y(Lkotlinx/coroutines/channels/p;)Landroidx/compose/foundation/gestures/q5$a;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic t(Landroidx/compose/foundation/gestures/q5;Landroidx/compose/foundation/gestures/q5$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/gestures/q5;->A(Landroidx/compose/foundation/gestures/q5$a;)V

    .line 4
    return-void
.end method

.method private final u(Landroidx/compose/foundation/gestures/g5;J)Z
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1, p2, p3}, Landroidx/compose/foundation/gestures/g5;->A(J)J

    .line 4
    move-result-wide p2

    .line 5
    invoke-virtual {p1, p2, p3}, Landroidx/compose/foundation/gestures/g5;->K(J)F

    .line 8
    move-result p1

    .line 9
    const/4 p2, 0x0

    .line 10
    cmpg-float p1, p1, p2

    .line 12
    const/4 p2, 0x1

    .line 13
    if-nez p1, :cond_0

    .line 15
    move p1, p2

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    :goto_0
    xor-int/2addr p1, p2

    .line 19
    return p1
.end method

.method private final v(Landroidx/compose/foundation/gestures/m3;F)F
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/n3;->d()Landroidx/compose/foundation/gestures/g5;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0, p2}, Landroidx/compose/foundation/gestures/g5;->z(F)F

    .line 8
    move-result p2

    .line 9
    invoke-virtual {v0, p2}, Landroidx/compose/foundation/gestures/g5;->J(F)J

    .line 12
    move-result-wide v1

    .line 13
    sget-object p2, Landroidx/compose/ui/input/nestedscroll/g;->b:Landroidx/compose/ui/input/nestedscroll/g$a;

    .line 15
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-static {}, Landroidx/compose/ui/input/nestedscroll/g;->e()I

    .line 21
    move-result p2

    .line 22
    invoke-interface {p1, v1, v2, p2}, Landroidx/compose/foundation/gestures/m3;->a(JI)J

    .line 25
    move-result-wide p1

    .line 26
    invoke-virtual {v0, p1, p2}, Landroidx/compose/foundation/gestures/g5;->A(J)J

    .line 29
    move-result-wide p1

    .line 30
    invoke-virtual {v0, p1, p2}, Landroidx/compose/foundation/gestures/g5;->I(J)F

    .line 33
    move-result p1

    .line 34
    return p1
.end method

.method private final w(Landroidx/compose/foundation/gestures/g5;Landroidx/compose/foundation/gestures/q5$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/g5;",
            "Landroidx/compose/foundation/gestures/q5$a;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p3, Landroidx/compose/foundation/gestures/q5$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Landroidx/compose/foundation/gestures/q5$b;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/gestures/q5$b;->c:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/gestures/q5$b;->c:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/gestures/q5$b;

    .line 22
    invoke-direct {v0, p0, p3}, Landroidx/compose/foundation/gestures/q5$b;-><init>(Landroidx/compose/foundation/gestures/q5;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p3, v0, Landroidx/compose/foundation/gestures/q5$b;->a:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/gestures/q5$b;->c:I

    .line 31
    const/4 v3, 0x2

    .line 32
    const/4 v4, 0x1

    .line 33
    if-eqz v2, :cond_3

    .line 35
    if-eq v2, v4, :cond_2

    .line 37
    if-ne v2, v3, :cond_1

    .line 39
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 42
    goto :goto_3

    .line 43
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 45
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 47
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 50
    throw p1

    .line 51
    :cond_2
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 54
    goto :goto_1

    .line 55
    :cond_3
    invoke-static {p3}, Landroidx/compose/foundation/gestures/i3;->a(Ljava/lang/Object;)Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 58
    move-result-object p3

    .line 59
    iput-object p2, p3, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 61
    invoke-direct {p0, p2}, Landroidx/compose/foundation/gestures/q5;->A(Landroidx/compose/foundation/gestures/q5$a;)V

    .line 64
    iget-object p2, p0, Landroidx/compose/foundation/gestures/q5;->g:Lkotlinx/coroutines/channels/p;

    .line 66
    invoke-direct {p0, p2}, Landroidx/compose/foundation/gestures/q5;->y(Lkotlinx/coroutines/channels/p;)Landroidx/compose/foundation/gestures/q5$a;

    .line 69
    move-result-object p2

    .line 70
    if-eqz p2, :cond_4

    .line 72
    invoke-direct {p0, p2}, Landroidx/compose/foundation/gestures/q5;->A(Landroidx/compose/foundation/gestures/q5$a;)V

    .line 75
    iget-object v2, p3, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 77
    check-cast v2, Landroidx/compose/foundation/gestures/q5$a;

    .line 79
    invoke-virtual {v2, p2}, Landroidx/compose/foundation/gestures/q5$a;->d(Landroidx/compose/foundation/gestures/q5$a;)Landroidx/compose/foundation/gestures/q5$a;

    .line 82
    move-result-object p2

    .line 83
    iput-object p2, p3, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 85
    :cond_4
    new-instance p2, Landroidx/compose/foundation/gestures/q5$c;

    .line 87
    const/4 v2, 0x0

    .line 88
    invoke-direct {p2, p0, p1, p3, v2}, Landroidx/compose/foundation/gestures/q5$c;-><init>(Landroidx/compose/foundation/gestures/q5;Landroidx/compose/foundation/gestures/g5;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/coroutines/Continuation;)V

    .line 91
    iput v4, v0, Landroidx/compose/foundation/gestures/q5$b;->c:I

    .line 93
    invoke-virtual {p0, p2, v0}, Landroidx/compose/foundation/gestures/n3;->m(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 96
    move-result-object p1

    .line 97
    if-ne p1, v1, :cond_5

    .line 99
    goto :goto_2

    .line 100
    :cond_5
    :goto_1
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/n3;->c()Lkotlin/jvm/functions/Function2;

    .line 103
    move-result-object p1

    .line 104
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/n3;->e()Landroidx/compose/foundation/gestures/a1;

    .line 107
    move-result-object p2

    .line 108
    invoke-virtual {p2}, Landroidx/compose/foundation/gestures/a1;->b()J

    .line 111
    move-result-wide p2

    .line 112
    invoke-static {p2, p3}, Landroidx/compose/ui/unit/d0;->b(J)Landroidx/compose/ui/unit/d0;

    .line 115
    move-result-object p2

    .line 116
    iput v3, v0, Landroidx/compose/foundation/gestures/q5$b;->c:I

    .line 118
    invoke-interface {p1, p2, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 121
    move-result-object p1

    .line 122
    if-ne p1, v1, :cond_6

    .line 124
    :goto_2
    return-object v1

    .line 125
    :cond_6
    :goto_3
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 127
    return-object p1
.end method

.method private final x(Landroidx/compose/ui/input/pointer/s;)Z
    .locals 20

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    sget-boolean v1, Landroidx/compose/foundation/k2;->k:Z

    .line 5
    const/4 v2, 0x0

    .line 6
    if-nez v1, :cond_0

    .line 8
    return v2

    .line 9
    :cond_0
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 12
    move-result-object v1

    .line 13
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->L2(Ljava/util/List;)Ljava/lang/Object;

    .line 16
    move-result-object v1

    .line 17
    check-cast v1, Landroidx/compose/ui/input/pointer/f0;

    .line 19
    const/4 v3, 0x1

    .line 20
    if-eqz v1, :cond_8

    .line 22
    invoke-virtual {v1}, Landroidx/compose/ui/input/pointer/f0;->t()Ljava/util/List;

    .line 25
    move-result-object v4

    .line 26
    move-object v5, v4

    .line 27
    check-cast v5, Ljava/util/Collection;

    .line 29
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 32
    move-result v5

    .line 33
    move v6, v2

    .line 34
    move v7, v6

    .line 35
    :goto_0
    const-wide v8, -0x7fffffff80000000L    # -1.0609978955E-314

    .line 40
    if-ge v6, v5, :cond_4

    .line 42
    invoke-interface {v4, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 45
    move-result-object v10

    .line 46
    check-cast v10, Landroidx/compose/ui/input/pointer/e;

    .line 48
    invoke-virtual {v10}, Landroidx/compose/ui/input/pointer/e;->b()J

    .line 51
    move-result-wide v11

    .line 52
    xor-long v14, v11, v8

    .line 54
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/n3;->d()Landroidx/compose/foundation/gestures/g5;

    .line 57
    move-result-object v8

    .line 58
    invoke-direct {v0, v8, v14, v15}, Landroidx/compose/foundation/gestures/q5;->u(Landroidx/compose/foundation/gestures/g5;J)Z

    .line 61
    move-result v8

    .line 62
    if-eqz v8, :cond_3

    .line 64
    iget-object v8, v0, Landroidx/compose/foundation/gestures/q5;->g:Lkotlinx/coroutines/channels/p;

    .line 66
    new-instance v13, Landroidx/compose/foundation/gestures/q5$a;

    .line 68
    invoke-virtual {v10}, Landroidx/compose/ui/input/pointer/e;->e()J

    .line 71
    move-result-wide v16

    .line 72
    const/16 v18, 0x0

    .line 74
    const/16 v19, 0x0

    .line 76
    invoke-direct/range {v13 .. v19}, Landroidx/compose/foundation/gestures/q5$a;-><init>(JJZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 79
    invoke-interface {v8, v13}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    move-result-object v8

    .line 83
    instance-of v8, v8, Lkotlinx/coroutines/channels/t$c;

    .line 85
    if-eqz v8, :cond_2

    .line 87
    if-eqz v7, :cond_1

    .line 89
    goto :goto_1

    .line 90
    :cond_1
    move v7, v2

    .line 91
    goto :goto_2

    .line 92
    :cond_2
    :goto_1
    move v7, v3

    .line 93
    :cond_3
    :goto_2
    add-int/lit8 v6, v6, 0x1

    .line 95
    goto :goto_0

    .line 96
    :cond_4
    invoke-virtual {v1}, Landroidx/compose/ui/input/pointer/f0;->w()J

    .line 99
    move-result-wide v4

    .line 100
    xor-long v11, v4, v8

    .line 102
    invoke-virtual/range {p1 .. p1}, Landroidx/compose/ui/input/pointer/s;->j()I

    .line 105
    move-result v4

    .line 106
    sget-object v5, Landroidx/compose/ui/input/pointer/w;->b:Landroidx/compose/ui/input/pointer/w$a;

    .line 108
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 111
    invoke-static {}, Landroidx/compose/ui/input/pointer/w;->d()I

    .line 114
    move-result v5

    .line 115
    if-ne v4, v5, :cond_5

    .line 117
    move v15, v3

    .line 118
    goto :goto_3

    .line 119
    :cond_5
    move v15, v2

    .line 120
    :goto_3
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/n3;->d()Landroidx/compose/foundation/gestures/g5;

    .line 123
    move-result-object v4

    .line 124
    invoke-direct {v0, v4, v11, v12}, Landroidx/compose/foundation/gestures/q5;->u(Landroidx/compose/foundation/gestures/g5;J)Z

    .line 127
    move-result v4

    .line 128
    if-nez v4, :cond_6

    .line 130
    if-eqz v15, :cond_9

    .line 132
    :cond_6
    iget-object v4, v0, Landroidx/compose/foundation/gestures/q5;->g:Lkotlinx/coroutines/channels/p;

    .line 134
    new-instance v10, Landroidx/compose/foundation/gestures/q5$a;

    .line 136
    invoke-virtual {v1}, Landroidx/compose/ui/input/pointer/f0;->H()J

    .line 139
    move-result-wide v13

    .line 140
    const/16 v16, 0x0

    .line 142
    invoke-direct/range {v10 .. v16}, Landroidx/compose/foundation/gestures/q5$a;-><init>(JJZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 145
    invoke-interface {v4, v10}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 148
    move-result-object v1

    .line 149
    instance-of v1, v1, Lkotlinx/coroutines/channels/t$c;

    .line 151
    if-eqz v1, :cond_7

    .line 153
    if-eqz v7, :cond_8

    .line 155
    :cond_7
    move v7, v3

    .line 156
    goto :goto_4

    .line 157
    :cond_8
    move v7, v2

    .line 158
    :cond_9
    :goto_4
    if-nez v7, :cond_b

    .line 160
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/n3;->g()Z

    .line 163
    move-result v1

    .line 164
    if-eqz v1, :cond_a

    .line 166
    goto :goto_5

    .line 167
    :cond_a
    return v2

    .line 168
    :cond_b
    :goto_5
    return v3
.end method

.method private final y(Lkotlinx/coroutines/channels/p;)Landroidx/compose/foundation/gestures/q5$a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/channels/p<",
            "Landroidx/compose/foundation/gestures/q5$a;",
            ">;)",
            "Landroidx/compose/foundation/gestures/q5$a;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/p5;

    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/foundation/gestures/p5;-><init>(Lkotlinx/coroutines/channels/p;)V

    .line 6
    invoke-static {v0}, Landroidx/compose/foundation/gestures/p3;->b(Lkotlin/jvm/functions/Function0;)Lkotlin/sequences/Sequence;

    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Lkotlin/sequences/SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1;

    .line 12
    invoke-virtual {p1}, Lkotlin/sequences/SequencesKt__SequenceBuilderKt$sequence$$inlined$Sequence$1;->iterator()Ljava/util/Iterator;

    .line 15
    move-result-object p1

    .line 16
    const/4 v0, 0x0

    .line 17
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_1

    .line 23
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Landroidx/compose/foundation/gestures/q5$a;

    .line 29
    if-nez v0, :cond_0

    .line 31
    move-object v0, v1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/gestures/q5$a;->d(Landroidx/compose/foundation/gestures/q5$a;)Landroidx/compose/foundation/gestures/q5$a;

    .line 36
    move-result-object v0

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    return-object v0
.end method

.method private static final z(Lkotlinx/coroutines/channels/p;)Landroidx/compose/foundation/gestures/q5$a;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Lkotlinx/coroutines/channels/l0;->B()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Lkotlinx/coroutines/channels/t;->h(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object p0

    .line 9
    check-cast p0, Landroidx/compose/foundation/gestures/q5$a;

    .line 11
    return-object p0
.end method


# virtual methods
.method public h(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V
    .locals 2
    .param p1    # Landroidx/compose/ui/input/pointer/s;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/input/pointer/u;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-boolean p3, Landroidx/compose/foundation/k2;->k:Z

    .line 3
    if-eqz p3, :cond_5

    .line 5
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->j()I

    .line 8
    move-result p3

    .line 9
    sget-object p4, Landroidx/compose/ui/input/pointer/w;->b:Landroidx/compose/ui/input/pointer/w$a;

    .line 11
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    invoke-static {}, Landroidx/compose/ui/input/pointer/w;->f()I

    .line 17
    move-result v0

    .line 18
    if-ne p3, v0, :cond_0

    .line 20
    goto :goto_0

    .line 21
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->j()I

    .line 24
    move-result p3

    .line 25
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    invoke-static {}, Landroidx/compose/ui/input/pointer/w;->e()I

    .line 31
    move-result v0

    .line 32
    if-ne p3, v0, :cond_1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->j()I

    .line 38
    move-result p3

    .line 39
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 42
    invoke-static {}, Landroidx/compose/ui/input/pointer/w;->d()I

    .line 45
    move-result p4

    .line 46
    if-ne p3, p4, :cond_5

    .line 48
    :goto_0
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 51
    move-result-object p3

    .line 52
    move-object p4, p3

    .line 53
    check-cast p4, Ljava/util/Collection;

    .line 55
    invoke-interface {p4}, Ljava/util/Collection;->size()I

    .line 58
    move-result p4

    .line 59
    const/4 v0, 0x0

    .line 60
    :goto_1
    if-ge v0, p4, :cond_3

    .line 62
    invoke-interface {p3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 65
    move-result-object v1

    .line 66
    check-cast v1, Landroidx/compose/ui/input/pointer/f0;

    .line 68
    invoke-virtual {v1}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 71
    move-result v1

    .line 72
    if-eqz v1, :cond_2

    .line 74
    return-void

    .line 75
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 77
    goto :goto_1

    .line 78
    :cond_3
    sget-object p3, Landroidx/compose/ui/input/pointer/u;->Initial:Landroidx/compose/ui/input/pointer/u;

    .line 80
    if-ne p2, p3, :cond_4

    .line 82
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/n3;->g()Z

    .line 85
    move-result p3

    .line 86
    if-eqz p3, :cond_4

    .line 88
    invoke-direct {p0, p1}, Landroidx/compose/foundation/gestures/q5;->x(Landroidx/compose/ui/input/pointer/s;)Z

    .line 91
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/gestures/n3;->a(Landroidx/compose/ui/input/pointer/s;)V

    .line 94
    :cond_4
    sget-object p3, Landroidx/compose/ui/input/pointer/u;->Main:Landroidx/compose/ui/input/pointer/u;

    .line 96
    if-ne p2, p3, :cond_5

    .line 98
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/n3;->g()Z

    .line 101
    move-result p2

    .line 102
    if-nez p2, :cond_5

    .line 104
    invoke-direct {p0, p1}, Landroidx/compose/foundation/gestures/q5;->x(Landroidx/compose/ui/input/pointer/s;)Z

    .line 107
    move-result p2

    .line 108
    if-eqz p2, :cond_5

    .line 110
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/gestures/n3;->a(Landroidx/compose/ui/input/pointer/s;)V

    .line 113
    :cond_5
    return-void
.end method

.method public k(Lkotlinx/coroutines/r0;)V
    .locals 7
    .param p1    # Lkotlinx/coroutines/r0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/q5;->h:Lkotlinx/coroutines/m2;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v4, Landroidx/compose/foundation/gestures/q5$d;

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-direct {v4, p0, v0}, Landroidx/compose/foundation/gestures/q5$d;-><init>(Landroidx/compose/foundation/gestures/q5;Lkotlin/coroutines/Continuation;)V

    .line 11
    const/4 v5, 0x3

    .line 12
    const/4 v6, 0x0

    .line 13
    const/4 v2, 0x0

    .line 14
    const/4 v3, 0x0

    .line 15
    move-object v1, p1

    .line 16
    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Landroidx/compose/foundation/gestures/q5;->h:Lkotlinx/coroutines/m2;

    .line 22
    :cond_0
    return-void
.end method
