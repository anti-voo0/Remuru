.class public final Landroidx/compose/foundation/gestures/f4;
.super Ljava/lang/Object;
.source "Scrollable2D.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0006\u001aI\u0010\u000b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\n\u0008\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u00072\n\u0008\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u001a\u001c\u0010\u0010\u001a\u00020\u000e*\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@\u00a2\u0006\u0004\u0008\u0010\u0010\u0011\"\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014\"\u0018\u0010\u001a\u001a\u00020\u0017*\u00020\u00168BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0018\u0010\u0019\"\u0018\u0010\u001c\u001a\u00020\u0017*\u00020\u00168BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001b\u0010\u0019\u00a8\u0006\u001d"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "Landroidx/compose/foundation/gestures/l4;",
        "state",
        "",
        "enabled",
        "Landroidx/compose/foundation/f5;",
        "overscrollEffect",
        "Landroidx/compose/foundation/gestures/y2;",
        "flingBehavior",
        "Landroidx/compose/foundation/interaction/j;",
        "interactionSource",
        "g",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/l4;ZLandroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;Landroidx/compose/foundation/interaction/j;)Landroidx/compose/ui/g0;",
        "Landroidx/compose/foundation/gestures/i5;",
        "Lo0/g;",
        "offset",
        "i",
        "(Landroidx/compose/foundation/gestures/i5;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/foundation/gestures/x3;",
        "a",
        "Landroidx/compose/foundation/gestures/x3;",
        "NoOpScrollScope",
        "Landroidx/compose/ui/unit/d0;",
        "",
        "f",
        "(J)F",
        "magnitude",
        "e",
        "angle",
        "foundation"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final a:Landroidx/compose/foundation/gestures/x3;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/f4$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/foundation/gestures/f4;->a:Landroidx/compose/foundation/gestures/x3;

    .line 8
    return-void
.end method

.method public static final synthetic a(J)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/gestures/f4;->e(J)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic b(J)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/gestures/f4;->f(J)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method public static final synthetic c()Landroidx/compose/foundation/gestures/x3;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/gestures/f4;->a:Landroidx/compose/foundation/gestures/x3;

    .line 3
    return-object v0
.end method

.method public static final synthetic d(Landroidx/compose/foundation/gestures/i5;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/gestures/f4;->i(Landroidx/compose/foundation/gestures/i5;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final e(J)F
    .locals 2

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/unit/d0;->l(J)F

    .line 4
    move-result v0

    .line 5
    invoke-static {p0, p1}, Landroidx/compose/ui/unit/d0;->n(J)F

    .line 8
    move-result p0

    .line 9
    float-to-double p0, p0

    .line 10
    float-to-double v0, v0

    .line 11
    invoke-static {p0, p1, v0, v1}, Ljava/lang/Math;->atan2(DD)D

    .line 14
    move-result-wide p0

    .line 15
    double-to-float p0, p0

    .line 16
    return p0
.end method

.method private static final f(J)F
    .locals 4

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/ui/unit/d0;->l(J)F

    .line 4
    move-result v0

    .line 5
    float-to-double v0, v0

    .line 6
    const/4 v2, 0x2

    .line 7
    int-to-double v2, v2

    .line 8
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->pow(DD)D

    .line 11
    move-result-wide v0

    .line 12
    double-to-float v0, v0

    .line 13
    invoke-static {p0, p1}, Landroidx/compose/ui/unit/d0;->n(J)F

    .line 16
    move-result p0

    .line 17
    float-to-double p0, p0

    .line 18
    invoke-static {p0, p1, v2, v3}, Ljava/lang/Math;->pow(DD)D

    .line 21
    move-result-wide p0

    .line 22
    double-to-float p0, p0

    .line 23
    add-float/2addr v0, p0

    .line 24
    float-to-double p0, v0

    .line 25
    invoke-static {p0, p1}, Ljava/lang/Math;->sqrt(D)D

    .line 28
    move-result-wide p0

    .line 29
    double-to-float p0, p0

    .line 30
    return p0
.end method

.method public static final g(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/l4;ZLandroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;Landroidx/compose/foundation/interaction/j;)Landroidx/compose/ui/g0;
    .locals 6
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/gestures/l4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/f5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/foundation/gestures/y2;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/foundation/interaction/j;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/gestures/e4;

    .line 3
    move-object v1, p1

    .line 4
    move v3, p2

    .line 5
    move-object v2, p3

    .line 6
    move-object v4, p4

    .line 7
    move-object v5, p5

    .line 8
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/gestures/e4;-><init>(Landroidx/compose/foundation/gestures/l4;Landroidx/compose/foundation/f5;ZLandroidx/compose/foundation/gestures/y2;Landroidx/compose/foundation/interaction/j;)V

    .line 11
    invoke-interface {p0, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public static synthetic h(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/l4;ZLandroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;Landroidx/compose/foundation/interaction/j;ILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x2

    .line 3
    if-eqz p7, :cond_0

    .line 5
    const/4 p2, 0x1

    .line 6
    :cond_0
    move v2, p2

    .line 7
    and-int/lit8 p2, p6, 0x4

    .line 9
    const/4 p7, 0x0

    .line 10
    if-eqz p2, :cond_1

    .line 12
    move-object v3, p7

    .line 13
    goto :goto_0

    .line 14
    :cond_1
    move-object v3, p3

    .line 15
    :goto_0
    and-int/lit8 p2, p6, 0x8

    .line 17
    if-eqz p2, :cond_2

    .line 19
    move-object v4, p7

    .line 20
    goto :goto_1

    .line 21
    :cond_2
    move-object v4, p4

    .line 22
    :goto_1
    and-int/lit8 p2, p6, 0x10

    .line 24
    if-eqz p2, :cond_3

    .line 26
    move-object v5, p7

    .line 27
    :goto_2
    move-object v0, p0

    .line 28
    move-object v1, p1

    .line 29
    goto :goto_3

    .line 30
    :cond_3
    move-object v5, p5

    .line 31
    goto :goto_2

    .line 32
    :goto_3
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/gestures/f4;->g(Landroidx/compose/ui/g0;Landroidx/compose/foundation/gestures/l4;ZLandroidx/compose/foundation/f5;Landroidx/compose/foundation/gestures/y2;Landroidx/compose/foundation/interaction/j;)Landroidx/compose/ui/g0;

    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method private static final i(Landroidx/compose/foundation/gestures/i5;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/i5;",
            "J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lo0/g;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p3, Landroidx/compose/foundation/gestures/f4$b;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p3

    .line 6
    check-cast v0, Landroidx/compose/foundation/gestures/f4$b;

    .line 8
    iget v1, v0, Landroidx/compose/foundation/gestures/f4$b;->c:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/compose/foundation/gestures/f4$b;->c:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/compose/foundation/gestures/f4$b;

    .line 22
    invoke-direct {v0, p3}, Lkotlin/coroutines/jvm/internal/ContinuationImpl;-><init>(Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p3, v0, Landroidx/compose/foundation/gestures/f4$b;->b:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/compose/foundation/gestures/f4$b;->c:I

    .line 31
    const/4 v3, 0x1

    .line 32
    if-eqz v2, :cond_2

    .line 34
    if-ne v2, v3, :cond_1

    .line 36
    iget-object p0, v0, Landroidx/compose/foundation/gestures/f4$b;->a:Ljava/lang/Object;

    .line 38
    check-cast p0, Lkotlin/jvm/internal/Ref$LongRef;

    .line 40
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 43
    goto :goto_1

    .line 44
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 46
    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 48
    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 51
    throw p0

    .line 52
    :cond_2
    invoke-static {p3}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 55
    new-instance p3, Lkotlin/jvm/internal/Ref$LongRef;

    .line 57
    invoke-direct {p3}, Lkotlin/jvm/internal/Ref$LongRef;-><init>()V

    .line 60
    sget-object v2, Lo0/g;->b:Lo0/g$a;

    .line 62
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    invoke-static {}, Lo0/g;->c()J

    .line 68
    move-result-wide v4

    .line 69
    iput-wide v4, p3, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 71
    sget-object v2, Landroidx/compose/foundation/z4;->Default:Landroidx/compose/foundation/z4;

    .line 73
    new-instance v4, Landroidx/compose/foundation/gestures/f4$c;

    .line 75
    const/4 v5, 0x0

    .line 76
    invoke-direct {v4, p1, p2, p3, v5}, Landroidx/compose/foundation/gestures/f4$c;-><init>(JLkotlin/jvm/internal/Ref$LongRef;Lkotlin/coroutines/Continuation;)V

    .line 79
    iput-object p3, v0, Landroidx/compose/foundation/gestures/f4$b;->a:Ljava/lang/Object;

    .line 81
    iput v3, v0, Landroidx/compose/foundation/gestures/f4$b;->c:I

    .line 83
    invoke-virtual {p0, v2, v4, v0}, Landroidx/compose/foundation/gestures/i5;->A(Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 86
    move-result-object p0

    .line 87
    if-ne p0, v1, :cond_3

    .line 89
    return-object v1

    .line 90
    :cond_3
    move-object p0, p3

    .line 91
    :goto_1
    iget-wide p0, p0, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 93
    invoke-static {p0, p1}, Lo0/g;->d(J)Lo0/g;

    .line 96
    move-result-object p0

    .line 97
    return-object p0
.end method
