.class final Landroidx/compose/animation/core/j1$b;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "InfiniteTransition.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/core/j1;->n(Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Lkotlinx/coroutines/r0;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nInfiniteTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransition$run$1$1\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,345:1\n424#2,8:346\n424#2,8:354\n*S KotlinDebug\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransition$run$1$1\n*L\n179#1:346,8\n184#1:354,8\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Lkotlinx/coroutines/r0;",
        "",
        "<anonymous>",
        "(Lkotlinx/coroutines/r0;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.animation.core.InfiniteTransition$run$1$1"
    f = "InfiniteTransition.kt"
    i = {
        0x0,
        0x0,
        0x1,
        0x1
    }
    l = {
        0xac,
        0xc1
    }
    m = "invokeSuspend"
    n = {
        "$this$LaunchedEffect",
        "durationScale",
        "$this$LaunchedEffect",
        "durationScale"
    }
    s = {
        "L$0",
        "L$1",
        "L$0",
        "L$1"
    }
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nInfiniteTransition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransition$run$1$1\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,345:1\n424#2,8:346\n424#2,8:354\n*S KotlinDebug\n*F\n+ 1 InfiniteTransition.kt\nandroidx/compose/animation/core/InfiniteTransition$run$1$1\n*L\n179#1:346,8\n184#1:354,8\n*E\n"
    }
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:I

.field private synthetic c:Ljava/lang/Object;

.field final synthetic d:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Long;",
            ">;>;"
        }
    .end annotation
.end field

.field final synthetic e:Landroidx/compose/animation/core/j1;


# direct methods
.method constructor <init>(Landroidx/compose/runtime/e5;Landroidx/compose/animation/core/j1;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/compose/runtime/d9<",
            "Ljava/lang/Long;",
            ">;>;",
            "Landroidx/compose/animation/core/j1;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/animation/core/j1$b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/core/j1$b;->d:Landroidx/compose/runtime/e5;

    .line 3
    iput-object p2, p0, Landroidx/compose/animation/core/j1$b;->e:Landroidx/compose/animation/core/j1;

    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    return-void
.end method

.method public static synthetic j(Landroidx/compose/runtime/e5;Landroidx/compose/animation/core/j1;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlinx/coroutines/r0;J)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static/range {p0 .. p5}, Landroidx/compose/animation/core/j1$b;->q(Landroidx/compose/runtime/e5;Landroidx/compose/animation/core/j1;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlinx/coroutines/r0;J)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic l(Lkotlinx/coroutines/r0;)F
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/animation/core/j1$b;->z(Lkotlinx/coroutines/r0;)F

    .line 4
    move-result p0

    .line 5
    return p0
.end method

.method private static final q(Landroidx/compose/runtime/e5;Landroidx/compose/animation/core/j1;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlinx/coroutines/r0;J)Lkotlin/Unit;
    .locals 6

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    check-cast p0, Landroidx/compose/runtime/d9;

    .line 7
    if-eqz p0, :cond_0

    .line 9
    invoke-interface {p0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 12
    move-result-object p0

    .line 13
    check-cast p0, Ljava/lang/Number;

    .line 15
    invoke-virtual {p0}, Ljava/lang/Number;->longValue()J

    .line 18
    move-result-wide v0

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    move-wide v0, p4

    .line 21
    :goto_0
    invoke-static {p1}, Landroidx/compose/animation/core/j1;->b(Landroidx/compose/animation/core/j1;)J

    .line 24
    move-result-wide v2

    .line 25
    const-wide/high16 v4, -0x8000000000000000L

    .line 27
    cmp-long p0, v2, v4

    .line 29
    const/4 v2, 0x0

    .line 30
    if-eqz p0, :cond_1

    .line 32
    iget p0, p2, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 34
    invoke-interface {p3}, Lkotlinx/coroutines/r0;->getCoroutineContext()Lkotlin/coroutines/CoroutineContext;

    .line 37
    move-result-object v3

    .line 38
    invoke-static {v3}, Landroidx/compose/animation/core/h3;->J(Lkotlin/coroutines/CoroutineContext;)F

    .line 41
    move-result v3

    .line 42
    cmpg-float p0, p0, v3

    .line 44
    if-nez p0, :cond_1

    .line 46
    goto :goto_2

    .line 47
    :cond_1
    invoke-static {p1, p4, p5}, Landroidx/compose/animation/core/j1;->f(Landroidx/compose/animation/core/j1;J)V

    .line 50
    invoke-static {p1}, Landroidx/compose/animation/core/j1;->c(Landroidx/compose/animation/core/j1;)Landroidx/compose/runtime/collection/d;

    .line 53
    move-result-object p0

    .line 54
    iget-object p4, p0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 56
    invoke-virtual {p0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 59
    move-result p0

    .line 60
    move p5, v2

    .line 61
    :goto_1
    if-ge p5, p0, :cond_2

    .line 63
    aget-object v3, p4, p5

    .line 65
    check-cast v3, Landroidx/compose/animation/core/j1$a;

    .line 67
    invoke-virtual {v3}, Landroidx/compose/animation/core/j1$a;->a0()V

    .line 70
    add-int/lit8 p5, p5, 0x1

    .line 72
    goto :goto_1

    .line 73
    :cond_2
    invoke-interface {p3}, Lkotlinx/coroutines/r0;->getCoroutineContext()Lkotlin/coroutines/CoroutineContext;

    .line 76
    move-result-object p0

    .line 77
    invoke-static {p0}, Landroidx/compose/animation/core/h3;->J(Lkotlin/coroutines/CoroutineContext;)F

    .line 80
    move-result p0

    .line 81
    iput p0, p2, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 83
    :goto_2
    iget p0, p2, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 85
    const/4 p3, 0x0

    .line 86
    cmpg-float p0, p0, p3

    .line 88
    if-nez p0, :cond_3

    .line 90
    invoke-static {p1}, Landroidx/compose/animation/core/j1;->c(Landroidx/compose/animation/core/j1;)Landroidx/compose/runtime/collection/d;

    .line 93
    move-result-object p0

    .line 94
    iget-object p1, p0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 96
    invoke-virtual {p0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 99
    move-result p0

    .line 100
    :goto_3
    if-ge v2, p0, :cond_4

    .line 102
    aget-object p2, p1, v2

    .line 104
    check-cast p2, Landroidx/compose/animation/core/j1$a;

    .line 106
    invoke-virtual {p2}, Landroidx/compose/animation/core/j1$a;->g0()V

    .line 109
    add-int/lit8 v2, v2, 0x1

    .line 111
    goto :goto_3

    .line 112
    :cond_3
    invoke-static {p1}, Landroidx/compose/animation/core/j1;->b(Landroidx/compose/animation/core/j1;)J

    .line 115
    move-result-wide p3

    .line 116
    sub-long/2addr v0, p3

    .line 117
    long-to-float p0, v0

    .line 118
    iget p2, p2, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 120
    div-float/2addr p0, p2

    .line 121
    float-to-long p2, p0

    .line 122
    invoke-static {p1, p2, p3}, Landroidx/compose/animation/core/j1;->d(Landroidx/compose/animation/core/j1;J)V

    .line 125
    :cond_4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 127
    return-object p0
.end method

.method private static final z(Lkotlinx/coroutines/r0;)F
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0}, Lkotlinx/coroutines/r0;->getCoroutineContext()Lkotlin/coroutines/CoroutineContext;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Landroidx/compose/animation/core/h3;->J(Lkotlin/coroutines/CoroutineContext;)F

    .line 8
    move-result p0

    .line 9
    return p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/core/j1$b;

    .line 3
    iget-object v1, p0, Landroidx/compose/animation/core/j1$b;->d:Landroidx/compose/runtime/e5;

    .line 5
    iget-object v2, p0, Landroidx/compose/animation/core/j1$b;->e:Landroidx/compose/animation/core/j1;

    .line 7
    invoke-direct {v0, v1, v2, p2}, Landroidx/compose/animation/core/j1$b;-><init>(Landroidx/compose/runtime/e5;Landroidx/compose/animation/core/j1;Lkotlin/coroutines/Continuation;)V

    .line 10
    iput-object p1, v0, Landroidx/compose/animation/core/j1$b;->c:Ljava/lang/Object;

    .line 12
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlinx/coroutines/r0;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/animation/core/j1$b;->n(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/animation/core/j1$b;->b:I

    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x2

    .line 7
    if-eqz v1, :cond_2

    .line 9
    if-eq v1, v2, :cond_1

    .line 11
    if-ne v1, v3, :cond_0

    .line 13
    iget-object v1, p0, Landroidx/compose/animation/core/j1$b;->a:Ljava/lang/Object;

    .line 15
    check-cast v1, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 17
    iget-object v4, p0, Landroidx/compose/animation/core/j1$b;->c:Ljava/lang/Object;

    .line 19
    check-cast v4, Lkotlinx/coroutines/r0;

    .line 21
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 24
    move-object p1, v4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 28
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 30
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    throw p1

    .line 34
    :cond_1
    iget-object v1, p0, Landroidx/compose/animation/core/j1$b;->a:Ljava/lang/Object;

    .line 36
    check-cast v1, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 38
    iget-object v4, p0, Landroidx/compose/animation/core/j1$b;->c:Ljava/lang/Object;

    .line 40
    check-cast v4, Lkotlinx/coroutines/r0;

    .line 42
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 45
    move-object p1, v4

    .line 46
    goto :goto_1

    .line 47
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 50
    iget-object p1, p0, Landroidx/compose/animation/core/j1$b;->c:Ljava/lang/Object;

    .line 52
    check-cast p1, Lkotlinx/coroutines/r0;

    .line 54
    new-instance v1, Lkotlin/jvm/internal/Ref$FloatRef;

    .line 56
    invoke-direct {v1}, Lkotlin/jvm/internal/Ref$FloatRef;-><init>()V

    .line 59
    const/high16 v4, 0x3f800000    # 1.0f

    .line 61
    iput v4, v1, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 63
    :cond_3
    :goto_0
    iget-object v4, p0, Landroidx/compose/animation/core/j1$b;->d:Landroidx/compose/runtime/e5;

    .line 65
    iget-object v5, p0, Landroidx/compose/animation/core/j1$b;->e:Landroidx/compose/animation/core/j1;

    .line 67
    new-instance v6, Landroidx/compose/animation/core/k1;

    .line 69
    invoke-direct {v6, v4, v5, v1, p1}, Landroidx/compose/animation/core/k1;-><init>(Landroidx/compose/runtime/e5;Landroidx/compose/animation/core/j1;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlinx/coroutines/r0;)V

    .line 72
    iput-object p1, p0, Landroidx/compose/animation/core/j1$b;->c:Ljava/lang/Object;

    .line 74
    iput-object v1, p0, Landroidx/compose/animation/core/j1$b;->a:Ljava/lang/Object;

    .line 76
    iput v2, p0, Landroidx/compose/animation/core/j1$b;->b:I

    .line 78
    invoke-static {v6, p0}, Landroidx/compose/animation/core/g1;->c(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 81
    move-result-object v4

    .line 82
    if-ne v4, v0, :cond_4

    .line 84
    goto :goto_2

    .line 85
    :cond_4
    :goto_1
    iget v4, v1, Lkotlin/jvm/internal/Ref$FloatRef;->a:F

    .line 87
    const/4 v5, 0x0

    .line 88
    cmpg-float v4, v4, v5

    .line 90
    if-nez v4, :cond_3

    .line 92
    new-instance v4, Landroidx/compose/animation/core/l1;

    .line 94
    invoke-direct {v4, p1}, Landroidx/compose/animation/core/l1;-><init>(Lkotlinx/coroutines/r0;)V

    .line 97
    invoke-static {v4}, Landroidx/compose/runtime/t8;->z(Lkotlin/jvm/functions/Function0;)Lkotlinx/coroutines/flow/i;

    .line 100
    move-result-object v4

    .line 101
    new-instance v5, Landroidx/compose/animation/core/j1$b$a;

    .line 103
    const/4 v6, 0x0

    .line 104
    invoke-direct {v5, v3, v6}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 107
    iput-object p1, p0, Landroidx/compose/animation/core/j1$b;->c:Ljava/lang/Object;

    .line 109
    iput-object v1, p0, Landroidx/compose/animation/core/j1$b;->a:Ljava/lang/Object;

    .line 111
    iput v3, p0, Landroidx/compose/animation/core/j1$b;->b:I

    .line 113
    invoke-static {v4, v5, p0}, Lkotlinx/coroutines/flow/k;->v0(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 116
    move-result-object v4

    .line 117
    if-ne v4, v0, :cond_3

    .line 119
    :goto_2
    return-object v0
.end method

.method public final n(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/r0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/animation/core/j1$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/animation/core/j1$b;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/animation/core/j1$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
