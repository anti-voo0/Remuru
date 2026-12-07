.class public final Landroidx/compose/foundation/gestures/j3;
.super Landroidx/compose/foundation/gestures/n3;
.source "MouseWheelScrollingLogic.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/gestures/j3$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMouseWheelScrollingLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MouseWheelScrollingLogic.kt\nandroidx/compose/foundation/gestures/MouseWheelScrollingLogic\n+ 2 NonTouchScrollingLogic.kt\nandroidx/compose/foundation/gestures/NonTouchScrollingLogic\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,321:1\n46#2:322\n103#3:323\n35#3,5:324\n104#3:329\n1#4:330\n*S KotlinDebug\n*F\n+ 1 MouseWheelScrollingLogic.kt\nandroidx/compose/foundation/gestures/MouseWheelScrollingLogic\n*L\n57#1:322\n57#1:323\n57#1:324,5\n57#1:329\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00a0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u0007\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0001\u0018\u00002\u00020\u0001:\u0001HBR\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00121\u0010\u000e\u001a-\u0008\u0001\u0012\u0013\u0012\u00110\u0007\u00a2\u0006\u000c\u0008\u0008\u0012\u0008\u0008\t\u0012\u0004\u0008\u0008(\n\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u000c0\u000b\u0012\u0006\u0012\u0004\u0018\u00010\r0\u0006\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u001b\u0010\u001c\u001a\u0004\u0018\u00010\u001b*\u0008\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u001b\u0010 \u001a\u00020\u0017*\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008 \u0010!J\u0017\u0010\"\u001a\u00020\u000c2\u0006\u0010\u001f\u001a\u00020\u001bH\u0002\u00a2\u0006\u0004\u0008\"\u0010#J,\u0010\'\u001a\u00020\u000c*\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001b2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020$H\u0082@\u00a2\u0006\u0004\u0008\'\u0010(J[\u00103\u001a\u00020\u000c*\u00020)2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020+0*2\u0006\u0010-\u001a\u00020$2\u0006\u0010/\u001a\u00020.2!\u00102\u001a\u001d\u0012\u0013\u0012\u00110$\u00a2\u0006\u000c\u0008\u0008\u0012\u0008\u0008\t\u0012\u0004\u0008\u0008(1\u0012\u0004\u0012\u00020\u001700H\u0082@\u00a2\u0006\u0004\u00083\u00104J\u001b\u00106\u001a\u00020$*\u00020)2\u0006\u00105\u001a\u00020$H\u0002\u00a2\u0006\u0004\u00086\u00107J\'\u0010:\u001a\u00020\u000c2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u00109\u001a\u0002082\u0006\u0010\u0016\u001a\u00020\u0015H\u0016\u00a2\u0006\u0004\u0008:\u0010;J\u0017\u0010>\u001a\u00020\u000c2\u0006\u0010=\u001a\u00020<H\u0016\u00a2\u0006\u0004\u0008>\u0010?R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008@\u0010AR\u001a\u0010C\u001a\u0008\u0012\u0004\u0012\u00020\u001b0\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008:\u0010BR\u0018\u0010G\u001a\u0004\u0018\u00010D8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008E\u0010F\u00a8\u0006I"
    }
    d2 = {
        "Landroidx/compose/foundation/gestures/j3;",
        "Landroidx/compose/foundation/gestures/n3;",
        "Landroidx/compose/foundation/gestures/g5;",
        "scrollingLogic",
        "Landroidx/compose/foundation/gestures/y3;",
        "mouseWheelScrollConfig",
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
        "(Landroidx/compose/foundation/gestures/g5;Landroidx/compose/foundation/gestures/y3;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/unit/e;)V",
        "Landroidx/compose/ui/input/pointer/s;",
        "pointerEvent",
        "Landroidx/compose/ui/unit/v;",
        "bounds",
        "",
        "D",
        "(Landroidx/compose/ui/input/pointer/s;J)Z",
        "Lkotlinx/coroutines/channels/p;",
        "Landroidx/compose/foundation/gestures/j3$a;",
        "E",
        "(Lkotlinx/coroutines/channels/p;)Landroidx/compose/foundation/gestures/j3$a;",
        "Lo0/g;",
        "scrollDelta",
        "z",
        "(Landroidx/compose/foundation/gestures/g5;J)Z",
        "G",
        "(Landroidx/compose/foundation/gestures/j3$a;)V",
        "",
        "threshold",
        "speed",
        "B",
        "(Landroidx/compose/foundation/gestures/g5;Landroidx/compose/foundation/gestures/j3$a;FFLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/foundation/gestures/m3;",
        "Landroidx/compose/animation/core/p;",
        "Landroidx/compose/animation/core/r;",
        "animationState",
        "targetValue",
        "",
        "durationMillis",
        "Lkotlin/Function1;",
        "lastValue",
        "shouldCancelAnimation",
        "x",
        "(Landroidx/compose/foundation/gestures/m3;Landroidx/compose/animation/core/p;FILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "delta",
        "A",
        "(Landroidx/compose/foundation/gestures/m3;F)F",
        "Landroidx/compose/ui/input/pointer/u;",
        "pass",
        "h",
        "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V",
        "Lkotlinx/coroutines/r0;",
        "coroutineScope",
        "k",
        "(Lkotlinx/coroutines/r0;)V",
        "g",
        "Landroidx/compose/foundation/gestures/y3;",
        "Lkotlinx/coroutines/channels/p;",
        "channel",
        "Lkotlinx/coroutines/m2;",
        "i",
        "Lkotlinx/coroutines/m2;",
        "receivingMouseWheelEventsJob",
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
        "SMAP\nMouseWheelScrollingLogic.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MouseWheelScrollingLogic.kt\nandroidx/compose/foundation/gestures/MouseWheelScrollingLogic\n+ 2 NonTouchScrollingLogic.kt\nandroidx/compose/foundation/gestures/NonTouchScrollingLogic\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,321:1\n46#2:322\n103#3:323\n35#3,5:324\n104#3:329\n1#4:330\n*S KotlinDebug\n*F\n+ 1 MouseWheelScrollingLogic.kt\nandroidx/compose/foundation/gestures/MouseWheelScrollingLogic\n*L\n57#1:322\n57#1:323\n57#1:324,5\n57#1:329\n*E\n"
    }
.end annotation


# static fields
.field public static final j:I = 0x8


# instance fields
.field private final g:Landroidx/compose/foundation/gestures/y3;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Lkotlinx/coroutines/channels/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/channels/p<",
            "Landroidx/compose/foundation/gestures/j3$a;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private i:Lkotlinx/coroutines/m2;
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

.method public constructor <init>(Landroidx/compose/foundation/gestures/g5;Landroidx/compose/foundation/gestures/y3;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/unit/e;)V
    .locals 0
    .param p1    # Landroidx/compose/foundation/gestures/g5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/gestures/y3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/g5;",
            "Landroidx/compose/foundation/gestures/y3;",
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
    invoke-direct {p0, p1, p3, p4}, Landroidx/compose/foundation/gestures/n3;-><init>(Landroidx/compose/foundation/gestures/g5;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/unit/e;)V

    .line 4
    iput-object p2, p0, Landroidx/compose/foundation/gestures/j3;->g:Landroidx/compose/foundation/gestures/y3;

    .line 6
    const/4 p1, 0x0

    .line 7
    const/4 p2, 0x6

    .line 8
    const p3, 0x7fffffff

    .line 11
    invoke-static {p3, p1, p1, p2, p1}, Lkotlinx/coroutines/channels/s;->d(ILkotlinx/coroutines/channels/j;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lkotlinx/coroutines/channels/p;

    .line 14
    move-result-object p1

    .line 15
    iput-object p1, p0, Landroidx/compose/foundation/gestures/j3;->h:Lkotlinx/coroutines/channels/p;

    .line 17
    return-void
.end method

.method private final A(Landroidx/compose/foundation/gestures/m3;F)F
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
    invoke-interface {p1, v1, v2, p2}, Landroidx/compose/foundation/gestures/m3;->b(JI)J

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

.method private final B(Landroidx/compose/foundation/gestures/g5;Landroidx/compose/foundation/gestures/j3$a;FFLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 22
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/g5;",
            "Landroidx/compose/foundation/gestures/j3$a;",
            "FF",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v5, p0

    .line 3
    move-object/from16 v7, p1

    .line 5
    move-object/from16 v0, p2

    .line 7
    move-object/from16 v1, p5

    .line 9
    instance-of v2, v1, Landroidx/compose/foundation/gestures/j3$b;

    .line 11
    if-eqz v2, :cond_0

    .line 13
    move-object v2, v1

    .line 14
    check-cast v2, Landroidx/compose/foundation/gestures/j3$b;

    .line 16
    iget v3, v2, Landroidx/compose/foundation/gestures/j3$b;->f:I

    .line 18
    const/high16 v4, -0x80000000

    .line 20
    and-int v6, v3, v4

    .line 22
    if-eqz v6, :cond_0

    .line 24
    sub-int/2addr v3, v4

    .line 25
    iput v3, v2, Landroidx/compose/foundation/gestures/j3$b;->f:I

    .line 27
    :goto_0
    move-object v9, v2

    .line 28
    goto :goto_1

    .line 29
    :cond_0
    new-instance v2, Landroidx/compose/foundation/gestures/j3$b;

    .line 31
    invoke-direct {v2, v5, v1}, Landroidx/compose/foundation/gestures/j3$b;-><init>(Landroidx/compose/foundation/gestures/j3;Lkotlin/coroutines/Continuation;)V

    .line 34
    goto :goto_0

    .line 35
    :goto_1
    iget-object v1, v9, Landroidx/compose/foundation/gestures/j3$b;->d:Ljava/lang/Object;

    .line 37
    sget-object v10, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 39
    iget v2, v9, Landroidx/compose/foundation/gestures/j3$b;->f:I

    .line 41
    const/4 v11, 0x2

    .line 42
    const/4 v12, 0x1

    .line 43
    if-eqz v2, :cond_3

    .line 45
    if-eq v2, v12, :cond_2

    .line 47
    if-ne v2, v11, :cond_1

    .line 49
    invoke-static {v1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 52
    goto/16 :goto_4

    .line 54
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 56
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 58
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 61
    throw v0

    .line 62
    :cond_2
    iget v0, v9, Landroidx/compose/foundation/gestures/j3$b;->c:F

    .line 64
    iget-object v2, v9, Landroidx/compose/foundation/gestures/j3$b;->b:Ljava/lang/Object;

    .line 66
    check-cast v2, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 68
    iget-object v3, v9, Landroidx/compose/foundation/gestures/j3$b;->a:Ljava/lang/Object;

    .line 70
    check-cast v3, Landroidx/compose/foundation/gestures/g5;

    .line 72
    invoke-static {v1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 75
    goto/16 :goto_2

    .line 77
    :cond_3
    invoke-static {v1}, Landroidx/compose/foundation/gestures/i3;->a(Ljava/lang/Object;)Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 80
    move-result-object v3

    .line 81
    iput-object v0, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 83
    invoke-direct {v5, v0}, Landroidx/compose/foundation/gestures/j3;->G(Landroidx/compose/foundation/gestures/j3$a;)V

    .line 86
    iget-object v0, v5, Landroidx/compose/foundation/gestures/j3;->h:Lkotlinx/coroutines/channels/p;

    .line 88
    invoke-direct {v5, v0}, Landroidx/compose/foundation/gestures/j3;->E(Lkotlinx/coroutines/channels/p;)Landroidx/compose/foundation/gestures/j3$a;

    .line 91
    move-result-object v0

    .line 92
    if-eqz v0, :cond_4

    .line 94
    invoke-direct {v5, v0}, Landroidx/compose/foundation/gestures/j3;->G(Landroidx/compose/foundation/gestures/j3$a;)V

    .line 97
    iget-object v1, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 99
    check-cast v1, Landroidx/compose/foundation/gestures/j3$a;

    .line 101
    invoke-virtual {v1, v0}, Landroidx/compose/foundation/gestures/j3$a;->i(Landroidx/compose/foundation/gestures/j3$a;)Landroidx/compose/foundation/gestures/j3$a;

    .line 104
    move-result-object v0

    .line 105
    iput-object v0, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 107
    :cond_4
    new-instance v1, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 109
    invoke-direct {v1}, Lkotlin/jvm/internal/Ref$FloatRef;-><init>()V

    .line 112
    iget-object v0, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 114
    check-cast v0, Landroidx/compose/foundation/gestures/j3$a;

    .line 116
    invoke-virtual {v0}, Landroidx/compose/foundation/gestures/j3$a;->h()J

    .line 119
    move-result-wide v13

    .line 120
    invoke-virtual {v7, v13, v14}, Landroidx/compose/foundation/gestures/g5;->A(J)J

    .line 123
    move-result-wide v13

    .line 124
    invoke-virtual {v7, v13, v14}, Landroidx/compose/foundation/gestures/g5;->I(J)F

    .line 127
    move-result v0

    .line 128
    iput v0, v1, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 130
    invoke-static {v0}, Landroidx/compose/foundation/gestures/l3;->c(F)Z

    .line 133
    move-result v0

    .line 134
    if-eqz v0, :cond_5

    .line 136
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 138
    return-object v0

    .line 139
    :cond_5
    new-instance v2, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 141
    invoke-direct {v2}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    .line 144
    const/16 v20, 0x1e

    .line 146
    const/16 v21, 0x0

    .line 148
    const/4 v13, 0x0

    .line 149
    const/4 v14, 0x0

    .line 150
    const-wide/16 v15, 0x0

    .line 152
    const-wide/16 v17, 0x0

    .line 154
    const/16 v19, 0x0

    .line 156
    invoke-static/range {v13 .. v21}, Landroidx/compose/animation/core/q;->c(FFJJZILjava/lang/Object;)Landroidx/compose/animation/core/p;

    .line 159
    move-result-object v0

    .line 160
    iput-object v0, v2, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 162
    new-instance v0, Landroidx/compose/foundation/gestures/j3$c;

    .line 164
    const/4 v8, 0x0

    .line 165
    move/from16 v4, p3

    .line 167
    move/from16 v6, p4

    .line 169
    invoke-direct/range {v0 .. v8}, Landroidx/compose/foundation/gestures/j3$c;-><init>(Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;FLandroidx/compose/foundation/gestures/j3;FLandroidx/compose/foundation/gestures/g5;Lkotlin/coroutines/Continuation;)V

    .line 172
    iput-object v7, v9, Landroidx/compose/foundation/gestures/j3$b;->a:Ljava/lang/Object;

    .line 174
    iput-object v1, v9, Landroidx/compose/foundation/gestures/j3$b;->b:Ljava/lang/Object;

    .line 176
    iput v6, v9, Landroidx/compose/foundation/gestures/j3$b;->c:F

    .line 178
    iput v12, v9, Landroidx/compose/foundation/gestures/j3$b;->f:I

    .line 180
    invoke-virtual {v5, v0, v9}, Landroidx/compose/foundation/gestures/n3;->m(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 183
    move-result-object v0

    .line 184
    if-ne v0, v10, :cond_6

    .line 186
    goto :goto_3

    .line 187
    :cond_6
    move-object v2, v1

    .line 188
    move v0, v6

    .line 189
    move-object v3, v7

    .line 190
    :goto_2
    invoke-virtual {v5}, Landroidx/compose/foundation/gestures/n3;->e()Landroidx/compose/foundation/gestures/a1;

    .line 193
    move-result-object v1

    .line 194
    invoke-virtual {v1}, Landroidx/compose/foundation/gestures/a1;->b()J

    .line 197
    move-result-wide v6

    .line 198
    sget-object v1, Landroidx/compose/ui/unit/d0;->b:Landroidx/compose/ui/unit/d0$a;

    .line 200
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 203
    invoke-static {}, Landroidx/compose/ui/unit/d0;->a()J

    .line 206
    move-result-wide v12

    .line 207
    invoke-static {v6, v7, v12, v13}, Landroidx/compose/ui/unit/d0;->j(JJ)Z

    .line 210
    move-result v1

    .line 211
    if-eqz v1, :cond_7

    .line 213
    iget v1, v2, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 215
    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    .line 218
    move-result v1

    .line 219
    const/16 v4, 0x64

    .line 221
    int-to-float v4, v4

    .line 222
    div-float/2addr v1, v4

    .line 223
    invoke-static {v1, v0}, Ljava/lang/Math;->min(FF)F

    .line 226
    move-result v0

    .line 227
    iget v1, v2, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 229
    invoke-static {v1}, Ljava/lang/Math;->signum(F)F

    .line 232
    move-result v1

    .line 233
    invoke-virtual {v3, v1}, Landroidx/compose/foundation/gestures/g5;->z(F)F

    .line 236
    move-result v1

    .line 237
    mul-float/2addr v1, v0

    .line 238
    const/16 v0, 0x3e8

    .line 240
    int-to-float v0, v0

    .line 241
    mul-float/2addr v1, v0

    .line 242
    invoke-virtual {v3, v1}, Landroidx/compose/foundation/gestures/g5;->L(F)J

    .line 245
    move-result-wide v6

    .line 246
    :cond_7
    invoke-virtual {v5}, Landroidx/compose/foundation/gestures/n3;->c()Lkotlin/jvm/functions/Function2;

    .line 249
    move-result-object v0

    .line 250
    invoke-static {v6, v7}, Landroidx/compose/ui/unit/d0;->b(J)Landroidx/compose/ui/unit/d0;

    .line 253
    move-result-object v1

    .line 254
    const/4 v2, 0x0

    .line 255
    iput-object v2, v9, Landroidx/compose/foundation/gestures/j3$b;->a:Ljava/lang/Object;

    .line 257
    iput-object v2, v9, Landroidx/compose/foundation/gestures/j3$b;->b:Ljava/lang/Object;

    .line 259
    iput v11, v9, Landroidx/compose/foundation/gestures/j3$b;->f:I

    .line 261
    invoke-interface {v0, v1, v9}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 264
    move-result-object v0

    .line 265
    if-ne v0, v10, :cond_8

    .line 267
    :goto_3
    return-object v10

    .line 268
    :cond_8
    :goto_4
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 270
    return-object v0
.end method

.method private static final C(Landroidx/compose/foundation/gestures/j3;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/g5;Lkotlin/jvm/internal/Ref$ObjectRef;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 20
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/j3;",
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Landroidx/compose/foundation/gestures/j3$a;",
            ">;",
            "Lkotlin/jvm/internal/Ref$FloatRef;",
            "Landroidx/compose/foundation/gestures/g5;",
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Landroidx/compose/animation/core/p<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;>;J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-wide/from16 v1, p5

    .line 5
    move-object/from16 v3, p7

    .line 7
    instance-of v4, v3, Landroidx/compose/foundation/gestures/j3$d;

    .line 9
    if-eqz v4, :cond_0

    .line 11
    move-object v4, v3

    .line 12
    check-cast v4, Landroidx/compose/foundation/gestures/j3$d;

    .line 14
    iget v5, v4, Landroidx/compose/foundation/gestures/j3$d;->g:I

    .line 16
    const/high16 v6, -0x80000000

    .line 18
    and-int v7, v5, v6

    .line 20
    if-eqz v7, :cond_0

    .line 22
    sub-int/2addr v5, v6

    .line 23
    iput v5, v4, Landroidx/compose/foundation/gestures/j3$d;->g:I

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance v4, Landroidx/compose/foundation/gestures/j3$d;

    .line 28
    invoke-direct {v4, v3}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 31
    :goto_0
    iget-object v3, v4, Landroidx/compose/foundation/gestures/j3$d;->f:Ljava/lang/Object;

    .line 33
    sget-object v5, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 35
    iget v6, v4, Landroidx/compose/foundation/gestures/j3$d;->g:I

    .line 37
    const/4 v7, 0x1

    .line 38
    if-eqz v6, :cond_2

    .line 40
    if-ne v6, v7, :cond_1

    .line 42
    iget-object v0, v4, Landroidx/compose/foundation/gestures/j3$d;->e:Ljava/lang/Object;

    .line 44
    check-cast v0, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 46
    iget-object v1, v4, Landroidx/compose/foundation/gestures/j3$d;->d:Ljava/lang/Object;

    .line 48
    check-cast v1, Landroidx/compose/foundation/gestures/g5;

    .line 50
    iget-object v2, v4, Landroidx/compose/foundation/gestures/j3$d;->c:Ljava/lang/Object;

    .line 52
    check-cast v2, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 54
    iget-object v5, v4, Landroidx/compose/foundation/gestures/j3$d;->b:Ljava/lang/Object;

    .line 56
    check-cast v5, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 58
    iget-object v4, v4, Landroidx/compose/foundation/gestures/j3$d;->a:Ljava/lang/Object;

    .line 60
    check-cast v4, Landroidx/compose/foundation/gestures/j3;

    .line 62
    invoke-static {v3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 65
    move-object v10, v0

    .line 66
    move-object v9, v1

    .line 67
    move-object v8, v2

    .line 68
    move-object v0, v4

    .line 69
    goto :goto_1

    .line 70
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 72
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 74
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 77
    throw v0

    .line 78
    :cond_2
    invoke-static {v3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 81
    const-wide/16 v8, 0x0

    .line 83
    cmp-long v3, v1, v8

    .line 85
    if-gez v3, :cond_3

    .line 87
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 89
    return-object v0

    .line 90
    :cond_3
    new-instance v3, Landroidx/compose/foundation/gestures/j3$e;

    .line 92
    const/4 v6, 0x0

    .line 93
    invoke-direct {v3, v0, v6}, Landroidx/compose/foundation/gestures/j3$e;-><init>(Landroidx/compose/foundation/gestures/j3;Lkotlin/coroutines/Continuation;)V

    .line 96
    iput-object v0, v4, Landroidx/compose/foundation/gestures/j3$d;->a:Ljava/lang/Object;

    .line 98
    move-object/from16 v6, p1

    .line 100
    iput-object v6, v4, Landroidx/compose/foundation/gestures/j3$d;->b:Ljava/lang/Object;

    .line 102
    move-object/from16 v8, p2

    .line 104
    iput-object v8, v4, Landroidx/compose/foundation/gestures/j3$d;->c:Ljava/lang/Object;

    .line 106
    move-object/from16 v9, p3

    .line 108
    iput-object v9, v4, Landroidx/compose/foundation/gestures/j3$d;->d:Ljava/lang/Object;

    .line 110
    move-object/from16 v10, p4

    .line 112
    iput-object v10, v4, Landroidx/compose/foundation/gestures/j3$d;->e:Ljava/lang/Object;

    .line 114
    iput v7, v4, Landroidx/compose/foundation/gestures/j3$d;->g:I

    .line 116
    invoke-static {v1, v2, v3, v4}, Lkotlinx/coroutines/w3;->e(JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 119
    move-result-object v3

    .line 120
    if-ne v3, v5, :cond_4

    .line 122
    return-object v5

    .line 123
    :cond_4
    move-object v5, v6

    .line 124
    :goto_1
    check-cast v3, Landroidx/compose/foundation/gestures/j3$a;

    .line 126
    if-eqz v3, :cond_5

    .line 128
    iget-object v1, v5, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 130
    check-cast v1, Landroidx/compose/foundation/gestures/j3$a;

    .line 132
    invoke-virtual {v1}, Landroidx/compose/foundation/gestures/j3$a;->f()Z

    .line 135
    move-result v1

    .line 136
    const/4 v2, 0x3

    .line 137
    const/4 v4, 0x0

    .line 138
    const-wide/16 v11, 0x0

    .line 140
    const-wide/16 v13, 0x0

    .line 142
    move/from16 p5, v1

    .line 144
    move/from16 p6, v2

    .line 146
    move-object/from16 p0, v3

    .line 148
    move-object/from16 p7, v4

    .line 150
    move-wide/from16 p1, v11

    .line 152
    move-wide/from16 p3, v13

    .line 154
    invoke-static/range {p0 .. p7}, Landroidx/compose/foundation/gestures/j3$a;->e(Landroidx/compose/foundation/gestures/j3$a;JJZILjava/lang/Object;)Landroidx/compose/foundation/gestures/j3$a;

    .line 157
    move-result-object v1

    .line 158
    iput-object v1, v5, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 160
    invoke-virtual {v1}, Landroidx/compose/foundation/gestures/j3$a;->h()J

    .line 163
    move-result-wide v1

    .line 164
    invoke-virtual {v9, v1, v2}, Landroidx/compose/foundation/gestures/g5;->A(J)J

    .line 167
    move-result-wide v1

    .line 168
    invoke-virtual {v9, v1, v2}, Landroidx/compose/foundation/gestures/g5;->K(J)F

    .line 171
    move-result v1

    .line 172
    iput v1, v8, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 174
    const/16 v18, 0x1e

    .line 176
    const/16 v19, 0x0

    .line 178
    const/4 v11, 0x0

    .line 179
    const/4 v12, 0x0

    .line 180
    const-wide/16 v15, 0x0

    .line 182
    const/16 v17, 0x0

    .line 184
    invoke-static/range {v11 .. v19}, Landroidx/compose/animation/core/q;->c(FFJJZILjava/lang/Object;)Landroidx/compose/animation/core/p;

    .line 187
    move-result-object v1

    .line 188
    iput-object v1, v10, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 190
    invoke-direct {v0, v3}, Landroidx/compose/foundation/gestures/j3;->G(Landroidx/compose/foundation/gestures/j3$a;)V

    .line 193
    iget v0, v8, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 195
    invoke-static {v0}, Landroidx/compose/foundation/gestures/l3;->c(F)Z

    .line 198
    move-result v0

    .line 199
    xor-int/2addr v0, v7

    .line 200
    goto :goto_2

    .line 201
    :cond_5
    const/4 v0, 0x0

    .line 202
    :goto_2
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 205
    move-result-object v0

    .line 206
    return-object v0
.end method

.method private final D(Landroidx/compose/ui/input/pointer/s;J)Z
    .locals 9

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/gestures/j3;->g:Landroidx/compose/foundation/gestures/y3;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/n3;->b()Landroidx/compose/ui/unit/e;

    .line 6
    move-result-object v1

    .line 7
    invoke-interface {v0, v1, p1, p2, p3}, Landroidx/compose/foundation/gestures/y3;->c(Landroidx/compose/ui/unit/e;Landroidx/compose/ui/input/pointer/s;J)J

    .line 10
    move-result-wide v3

    .line 11
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/n3;->d()Landroidx/compose/foundation/gestures/g5;

    .line 14
    move-result-object p2

    .line 15
    invoke-direct {p0, p2, v3, v4}, Landroidx/compose/foundation/gestures/j3;->z(Landroidx/compose/foundation/gestures/g5;J)Z

    .line 18
    move-result p2

    .line 19
    if-eqz p2, :cond_0

    .line 21
    iget-object p2, p0, Landroidx/compose/foundation/gestures/j3;->h:Lkotlinx/coroutines/channels/p;

    .line 23
    new-instance v2, Landroidx/compose/foundation/gestures/j3$a;

    .line 25
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 28
    move-result-object p1

    .line 29
    invoke-static {p1}, Lkotlin/collections/CollectionsKt;->G2(Ljava/util/List;)Ljava/lang/Object;

    .line 32
    move-result-object p1

    .line 33
    check-cast p1, Landroidx/compose/ui/input/pointer/f0;

    .line 35
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->H()J

    .line 38
    move-result-wide v5

    .line 39
    iget-object p1, p0, Landroidx/compose/foundation/gestures/j3;->g:Landroidx/compose/foundation/gestures/y3;

    .line 41
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    iget-object p1, p0, Landroidx/compose/foundation/gestures/j3;->g:Landroidx/compose/foundation/gestures/y3;

    .line 46
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    const/4 v7, 0x0

    .line 50
    const/4 v8, 0x0

    .line 51
    invoke-direct/range {v2 .. v8}, Landroidx/compose/foundation/gestures/j3$a;-><init>(JJZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 54
    invoke-interface {p2, v2}, Lkotlinx/coroutines/channels/m0;->n(Ljava/lang/Object;)Ljava/lang/Object;

    .line 57
    move-result-object p1

    .line 58
    instance-of p1, p1, Lkotlinx/coroutines/channels/t$c;

    .line 60
    xor-int/lit8 p1, p1, 0x1

    .line 62
    return p1

    .line 63
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/n3;->g()Z

    .line 66
    move-result p1

    .line 67
    return p1
.end method

.method private final E(Lkotlinx/coroutines/channels/p;)Landroidx/compose/foundation/gestures/j3$a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/channels/p<",
            "Landroidx/compose/foundation/gestures/j3$a;",
            ">;)",
            "Landroidx/compose/foundation/gestures/j3$a;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/g3;

    .line 3
    invoke-direct {v0, p1}, Landroidx/compose/foundation/gestures/g3;-><init>(Lkotlinx/coroutines/channels/p;)V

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
    check-cast v1, Landroidx/compose/foundation/gestures/j3$a;

    .line 29
    if-nez v0, :cond_0

    .line 31
    move-object v0, v1

    .line 32
    goto :goto_0

    .line 33
    :cond_0
    invoke-virtual {v0, v1}, Landroidx/compose/foundation/gestures/j3$a;->i(Landroidx/compose/foundation/gestures/j3$a;)Landroidx/compose/foundation/gestures/j3$a;

    .line 36
    move-result-object v0

    .line 37
    goto :goto_0

    .line 38
    :cond_1
    return-object v0
.end method

.method private static final F(Lkotlinx/coroutines/channels/p;)Landroidx/compose/foundation/gestures/j3$a;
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
    check-cast p0, Landroidx/compose/foundation/gestures/j3$a;

    .line 11
    return-object p0
.end method

.method private final G(Landroidx/compose/foundation/gestures/j3$a;)V
    .locals 5

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/n3;->e()Landroidx/compose/foundation/gestures/a1;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/j3$a;->g()J

    .line 8
    move-result-wide v1

    .line 9
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/j3$a;->h()J

    .line 12
    move-result-wide v3

    .line 13
    invoke-virtual {v0, v1, v2, v3, v4}, Landroidx/compose/foundation/gestures/a1;->a(JJ)V

    .line 16
    return-void
.end method

.method public static synthetic n(Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/j3;Landroidx/compose/foundation/gestures/m3;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/m;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/j3;->y(Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/j3;Landroidx/compose/foundation/gestures/m3;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/m;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic o(Lkotlinx/coroutines/channels/p;)Landroidx/compose/foundation/gestures/j3$a;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/gestures/j3;->F(Lkotlinx/coroutines/channels/p;)Landroidx/compose/foundation/gestures/j3$a;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic p(Landroidx/compose/foundation/gestures/j3;Landroidx/compose/foundation/gestures/m3;Landroidx/compose/animation/core/p;FILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p6}, Landroidx/compose/foundation/gestures/j3;->x(Landroidx/compose/foundation/gestures/m3;Landroidx/compose/animation/core/p;FILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic q(Landroidx/compose/foundation/gestures/j3;Landroidx/compose/foundation/gestures/m3;F)F
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/foundation/gestures/j3;->A(Landroidx/compose/foundation/gestures/m3;F)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic r(Landroidx/compose/foundation/gestures/j3;Landroidx/compose/foundation/gestures/g5;Landroidx/compose/foundation/gestures/j3$a;FFLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct/range {p0 .. p5}, Landroidx/compose/foundation/gestures/j3;->B(Landroidx/compose/foundation/gestures/g5;Landroidx/compose/foundation/gestures/j3$a;FFLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic s(Landroidx/compose/foundation/gestures/j3;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/g5;Lkotlin/jvm/internal/Ref$ObjectRef;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p7}, Landroidx/compose/foundation/gestures/j3;->C(Landroidx/compose/foundation/gestures/j3;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/g5;Lkotlin/jvm/internal/Ref$ObjectRef;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic t(Landroidx/compose/foundation/gestures/j3;)Lkotlinx/coroutines/channels/p;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/foundation/gestures/j3;->h:Lkotlinx/coroutines/channels/p;

    .line 3
    return-object p0
.end method

.method public static final synthetic u(Landroidx/compose/foundation/gestures/j3;Lkotlinx/coroutines/m2;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/j3;->i:Lkotlinx/coroutines/m2;

    .line 3
    return-void
.end method

.method public static final synthetic v(Landroidx/compose/foundation/gestures/j3;Lkotlinx/coroutines/channels/p;)Landroidx/compose/foundation/gestures/j3$a;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/gestures/j3;->E(Lkotlinx/coroutines/channels/p;)Landroidx/compose/foundation/gestures/j3$a;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final synthetic w(Landroidx/compose/foundation/gestures/j3;Landroidx/compose/foundation/gestures/j3$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/gestures/j3;->G(Landroidx/compose/foundation/gestures/j3$a;)V

    .line 4
    return-void
.end method

.method private final x(Landroidx/compose/foundation/gestures/m3;Landroidx/compose/animation/core/p;FILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/m3;",
            "Landroidx/compose/animation/core/p<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;FI",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Ljava/lang/Float;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 3
    invoke-direct {v0}, Lkotlin/jvm/internal/Ref$FloatRef;-><init>()V

    .line 6
    invoke-virtual {p2}, Landroidx/compose/animation/core/p;->getValue()Ljava/lang/Object;

    .line 9
    move-result-object v1

    .line 10
    check-cast v1, Ljava/lang/Number;

    .line 12
    invoke-virtual {v1}, Ljava/lang/Number;->floatValue()F

    .line 15
    move-result v1

    .line 16
    iput v1, v0, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 18
    move-object v1, p1

    .line 19
    move-object p1, p2

    .line 20
    new-instance p2, Ljava/lang/Float;

    .line 22
    invoke-direct {p2, p3}, Ljava/lang/Float;-><init>(F)V

    .line 25
    invoke-static {}, Landroidx/compose/animation/core/v0;->e()Landroidx/compose/animation/core/l0;

    .line 28
    move-result-object p3

    .line 29
    const/4 v2, 0x0

    .line 30
    const/4 v3, 0x0

    .line 31
    const/4 v4, 0x2

    .line 32
    invoke-static {p4, v3, p3, v4, v2}, Landroidx/compose/animation/core/o;->t(IILandroidx/compose/animation/core/l0;ILjava/lang/Object;)Landroidx/compose/animation/core/a4;

    .line 35
    move-result-object p3

    .line 36
    move-object p4, p5

    .line 37
    new-instance p5, Landroidx/compose/foundation/gestures/h3;

    .line 39
    invoke-direct {p5, v0, p0, v1, p4}, Landroidx/compose/foundation/gestures/h3;-><init>(Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/j3;Landroidx/compose/foundation/gestures/m3;Lkotlin/jvm/functions/Function1;)V

    .line 42
    const/4 p4, 0x1

    .line 43
    invoke-static/range {p1 .. p6}, Landroidx/compose/animation/core/h3;->C(Landroidx/compose/animation/core/p;Ljava/lang/Object;Landroidx/compose/animation/core/n;ZLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 46
    move-result-object p1

    .line 47
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 49
    if-ne p1, p2, :cond_0

    .line 51
    return-object p1

    .line 52
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 54
    return-object p1
.end method

.method private static final y(Lkotlin/jvm/internal/Ref$FloatRef;Landroidx/compose/foundation/gestures/j3;Landroidx/compose/foundation/gestures/m3;Lkotlin/jvm/functions/Function1;Landroidx/compose/animation/core/m;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->g()Ljava/lang/Object;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/lang/Number;

    .line 7
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 10
    move-result v0

    .line 11
    iget v1, p0, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 13
    sub-float/2addr v0, v1

    .line 14
    invoke-static {v0}, Landroidx/compose/foundation/gestures/l3;->c(F)Z

    .line 17
    move-result v1

    .line 18
    if-nez v1, :cond_1

    .line 20
    invoke-direct {p1, p2, v0}, Landroidx/compose/foundation/gestures/j3;->A(Landroidx/compose/foundation/gestures/m3;F)F

    .line 23
    move-result p1

    .line 24
    sub-float p1, v0, p1

    .line 26
    invoke-static {p1}, Landroidx/compose/foundation/gestures/l3;->c(F)Z

    .line 29
    move-result p1

    .line 30
    if-nez p1, :cond_0

    .line 32
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->a()V

    .line 35
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 37
    return-object p0

    .line 38
    :cond_0
    iget p1, p0, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 40
    add-float/2addr p1, v0

    .line 41
    iput p1, p0, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 43
    :cond_1
    iget p0, p0, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 45
    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 48
    move-result-object p0

    .line 49
    invoke-interface {p3, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    move-result-object p0

    .line 53
    check-cast p0, Ljava/lang/Boolean;

    .line 55
    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 58
    move-result p0

    .line 59
    if-eqz p0, :cond_2

    .line 61
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->a()V

    .line 64
    :cond_2
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 66
    return-object p0
.end method

.method private final z(Landroidx/compose/foundation/gestures/g5;J)Z
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1, p2, p3}, Landroidx/compose/foundation/gestures/g5;->A(J)J

    .line 4
    move-result-wide p2

    .line 5
    invoke-virtual {p1, p2, p3}, Landroidx/compose/foundation/gestures/g5;->K(J)F

    .line 8
    move-result p2

    .line 9
    const/4 p3, 0x0

    .line 10
    cmpg-float v0, p2, p3

    .line 12
    if-nez v0, :cond_0

    .line 14
    const/4 p1, 0x0

    .line 15
    return p1

    .line 16
    :cond_0
    cmpl-float p2, p2, p3

    .line 18
    if-lez p2, :cond_1

    .line 20
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/g5;->t()Landroidx/compose/foundation/gestures/b5;

    .line 23
    move-result-object p1

    .line 24
    invoke-interface {p1}, Landroidx/compose/foundation/gestures/b5;->g()Z

    .line 27
    move-result p1

    .line 28
    return p1

    .line 29
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/g5;->t()Landroidx/compose/foundation/gestures/b5;

    .line 32
    move-result-object p1

    .line 33
    invoke-interface {p1}, Landroidx/compose/foundation/gestures/b5;->l()Z

    .line 36
    move-result p1

    .line 37
    return p1
.end method


# virtual methods
.method public h(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V
    .locals 4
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
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->j()I

    .line 4
    move-result v0

    .line 5
    sget-object v1, Landroidx/compose/ui/input/pointer/w;->b:Landroidx/compose/ui/input/pointer/w$a;

    .line 7
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/input/pointer/w;->l()I

    .line 13
    move-result v1

    .line 14
    if-ne v0, v1, :cond_3

    .line 16
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 19
    move-result-object v0

    .line 20
    move-object v1, v0

    .line 21
    check-cast v1, Ljava/util/Collection;

    .line 23
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 26
    move-result v1

    .line 27
    const/4 v2, 0x0

    .line 28
    :goto_0
    if-ge v2, v1, :cond_1

    .line 30
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 33
    move-result-object v3

    .line 34
    check-cast v3, Landroidx/compose/ui/input/pointer/f0;

    .line 36
    invoke-virtual {v3}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_0

    .line 42
    return-void

    .line 43
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 45
    goto :goto_0

    .line 46
    :cond_1
    sget-object v0, Landroidx/compose/ui/input/pointer/u;->Initial:Landroidx/compose/ui/input/pointer/u;

    .line 48
    if-ne p2, v0, :cond_2

    .line 50
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/n3;->g()Z

    .line 53
    move-result v0

    .line 54
    if-eqz v0, :cond_2

    .line 56
    invoke-direct {p0, p1, p3, p4}, Landroidx/compose/foundation/gestures/j3;->D(Landroidx/compose/ui/input/pointer/s;J)Z

    .line 59
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/gestures/n3;->a(Landroidx/compose/ui/input/pointer/s;)V

    .line 62
    :cond_2
    sget-object v0, Landroidx/compose/ui/input/pointer/u;->Main:Landroidx/compose/ui/input/pointer/u;

    .line 64
    if-ne p2, v0, :cond_3

    .line 66
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/n3;->g()Z

    .line 69
    move-result p2

    .line 70
    if-nez p2, :cond_3

    .line 72
    invoke-direct {p0, p1, p3, p4}, Landroidx/compose/foundation/gestures/j3;->D(Landroidx/compose/ui/input/pointer/s;J)Z

    .line 75
    move-result p2

    .line 76
    if-eqz p2, :cond_3

    .line 78
    invoke-virtual {p0, p1}, Landroidx/compose/foundation/gestures/n3;->a(Landroidx/compose/ui/input/pointer/s;)V

    .line 81
    :cond_3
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
    iget-object v0, p0, Landroidx/compose/foundation/gestures/j3;->i:Lkotlinx/coroutines/m2;

    .line 3
    if-nez v0, :cond_0

    .line 5
    new-instance v4, Landroidx/compose/foundation/gestures/j3$f;

    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-direct {v4, p0, v0}, Landroidx/compose/foundation/gestures/j3$f;-><init>(Landroidx/compose/foundation/gestures/j3;Lkotlin/coroutines/Continuation;)V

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
    iput-object p1, p0, Landroidx/compose/foundation/gestures/j3;->i:Lkotlinx/coroutines/m2;

    .line 22
    :cond_0
    return-void
.end method
