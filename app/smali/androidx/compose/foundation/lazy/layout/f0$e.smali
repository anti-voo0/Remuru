.class final Landroidx/compose/foundation/lazy/layout/f0$e;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "LazyLayoutItemAnimation.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/lazy/layout/f0;->o(JZ)V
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
    c = "androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation$animatePlacementDelta$1"
    f = "LazyLayoutItemAnimation.kt"
    i = {
        0x0
    }
    l = {
        0x8d,
        0x94
    }
    m = "invokeSuspend"
    n = {
        "finalSpec"
    }
    s = {
        "L$0"
    }
    v = 0x1
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:I

.field final synthetic c:Landroidx/compose/foundation/lazy/layout/f0;

.field final synthetic d:Landroidx/compose/animation/core/z0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/unit/r;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:J


# direct methods
.method constructor <init>(Landroidx/compose/foundation/lazy/layout/f0;Landroidx/compose/animation/core/z0;JLkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/lazy/layout/f0;",
            "Landroidx/compose/animation/core/z0<",
            "Landroidx/compose/ui/unit/r;",
            ">;J",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/lazy/layout/f0$e;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/lazy/layout/f0$e;->c:Landroidx/compose/foundation/lazy/layout/f0;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/lazy/layout/f0$e;->d:Landroidx/compose/animation/core/z0;

    .line 5
    iput-wide p3, p0, Landroidx/compose/foundation/lazy/layout/f0$e;->e:J

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p5}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    return-void
.end method

.method public static synthetic j(Landroidx/compose/foundation/lazy/layout/f0;JLandroidx/compose/animation/core/c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/lazy/layout/f0$e;->n(Landroidx/compose/foundation/lazy/layout/f0;JLandroidx/compose/animation/core/c;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final n(Landroidx/compose/foundation/lazy/layout/f0;JLandroidx/compose/animation/core/c;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p3}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 4
    move-result-object p3

    .line 5
    check-cast p3, Landroidx/compose/ui/unit/r;

    .line 7
    invoke-virtual {p3}, Landroidx/compose/ui/unit/r;->x()J

    .line 10
    move-result-wide v0

    .line 11
    invoke-static {v0, v1, p1, p2}, Landroidx/compose/ui/unit/r;->r(JJ)J

    .line 14
    move-result-wide p1

    .line 15
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/lazy/layout/f0;->k(Landroidx/compose/foundation/lazy/layout/f0;J)V

    .line 18
    invoke-static {p0}, Landroidx/compose/foundation/lazy/layout/f0;->d(Landroidx/compose/foundation/lazy/layout/f0;)Lkotlin/jvm/functions/Function0;

    .line 21
    move-result-object p0

    .line 22
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 25
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 27
    return-object p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, Landroidx/compose/foundation/lazy/layout/f0$e;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/f0$e;->c:Landroidx/compose/foundation/lazy/layout/f0;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/lazy/layout/f0$e;->d:Landroidx/compose/animation/core/z0;

    .line 7
    iget-wide v3, p0, Landroidx/compose/foundation/lazy/layout/f0$e;->e:J

    .line 9
    move-object v5, p2

    .line 10
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/lazy/layout/f0$e;-><init>(Landroidx/compose/foundation/lazy/layout/f0;Landroidx/compose/animation/core/z0;JLkotlin/coroutines/Continuation;)V

    .line 13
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/lazy/layout/f0$e;->l(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/lazy/layout/f0$e;->b:I

    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_2

    .line 9
    if-eq v1, v3, :cond_1

    .line 11
    if-ne v1, v2, :cond_0

    .line 13
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 16
    move-object v8, p0

    .line 17
    goto/16 :goto_4

    .line 19
    :catch_0
    move-object v8, p0

    .line 20
    goto/16 :goto_5

    .line 22
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 24
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 26
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    throw p1

    .line 30
    :cond_1
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/f0$e;->a:Ljava/lang/Object;

    .line 32
    check-cast v1, Landroidx/compose/animation/core/z0;

    .line 34
    :try_start_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    .line 37
    goto :goto_2

    .line 38
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 41
    :try_start_2
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/f0$e;->c:Landroidx/compose/foundation/lazy/layout/f0;

    .line 43
    invoke-static {p1}, Landroidx/compose/foundation/lazy/layout/f0;->e(Landroidx/compose/foundation/lazy/layout/f0;)Landroidx/compose/animation/core/c;

    .line 46
    move-result-object p1

    .line 47
    invoke-virtual {p1}, Landroidx/compose/animation/core/c;->y()Z

    .line 50
    move-result p1

    .line 51
    if-eqz p1, :cond_4

    .line 53
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/f0$e;->d:Landroidx/compose/animation/core/z0;

    .line 55
    instance-of v1, p1, Landroidx/compose/animation/core/s2;

    .line 57
    if-eqz v1, :cond_3

    .line 59
    check-cast p1, Landroidx/compose/animation/core/s2;

    .line 61
    goto :goto_0

    .line 62
    :cond_3
    invoke-static {}, Landroidx/compose/foundation/lazy/layout/j0;->a()Landroidx/compose/animation/core/s2;

    .line 65
    move-result-object p1

    .line 66
    :goto_0
    move-object v1, p1

    .line 67
    goto :goto_1

    .line 68
    :cond_4
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/f0$e;->d:Landroidx/compose/animation/core/z0;

    .line 70
    goto :goto_0

    .line 71
    :goto_1
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/f0$e;->c:Landroidx/compose/foundation/lazy/layout/f0;

    .line 73
    invoke-static {p1}, Landroidx/compose/foundation/lazy/layout/f0;->e(Landroidx/compose/foundation/lazy/layout/f0;)Landroidx/compose/animation/core/c;

    .line 76
    move-result-object p1

    .line 77
    invoke-virtual {p1}, Landroidx/compose/animation/core/c;->y()Z

    .line 80
    move-result p1

    .line 81
    if-nez p1, :cond_6

    .line 83
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/f0$e;->c:Landroidx/compose/foundation/lazy/layout/f0;

    .line 85
    invoke-static {p1}, Landroidx/compose/foundation/lazy/layout/f0;->e(Landroidx/compose/foundation/lazy/layout/f0;)Landroidx/compose/animation/core/c;

    .line 88
    move-result-object p1

    .line 89
    iget-wide v4, p0, Landroidx/compose/foundation/lazy/layout/f0$e;->e:J

    .line 91
    invoke-static {v4, v5}, Landroidx/compose/ui/unit/r;->c(J)Landroidx/compose/ui/unit/r;

    .line 94
    move-result-object v4

    .line 95
    iput-object v1, p0, Landroidx/compose/foundation/lazy/layout/f0$e;->a:Ljava/lang/Object;

    .line 97
    iput v3, p0, Landroidx/compose/foundation/lazy/layout/f0$e;->b:I

    .line 99
    invoke-virtual {p1, v4, p0}, Landroidx/compose/animation/core/c;->C(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 102
    move-result-object p1

    .line 103
    if-ne p1, v0, :cond_5

    .line 105
    move-object v8, p0

    .line 106
    goto :goto_3

    .line 107
    :cond_5
    :goto_2
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/f0$e;->c:Landroidx/compose/foundation/lazy/layout/f0;

    .line 109
    invoke-static {p1}, Landroidx/compose/foundation/lazy/layout/f0;->d(Landroidx/compose/foundation/lazy/layout/f0;)Lkotlin/jvm/functions/Function0;

    .line 112
    move-result-object p1

    .line 113
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 116
    :cond_6
    move-object v5, v1

    .line 117
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/f0$e;->c:Landroidx/compose/foundation/lazy/layout/f0;

    .line 119
    invoke-static {p1}, Landroidx/compose/foundation/lazy/layout/f0;->e(Landroidx/compose/foundation/lazy/layout/f0;)Landroidx/compose/animation/core/c;

    .line 122
    move-result-object p1

    .line 123
    invoke-virtual {p1}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 126
    move-result-object p1

    .line 127
    check-cast p1, Landroidx/compose/ui/unit/r;

    .line 129
    invoke-virtual {p1}, Landroidx/compose/ui/unit/r;->x()J

    .line 132
    move-result-wide v3

    .line 133
    iget-wide v6, p0, Landroidx/compose/foundation/lazy/layout/f0$e;->e:J

    .line 135
    invoke-static {v3, v4, v6, v7}, Landroidx/compose/ui/unit/r;->r(JJ)J

    .line 138
    move-result-wide v3

    .line 139
    iget-object p1, p0, Landroidx/compose/foundation/lazy/layout/f0$e;->c:Landroidx/compose/foundation/lazy/layout/f0;

    .line 141
    invoke-static {p1}, Landroidx/compose/foundation/lazy/layout/f0;->e(Landroidx/compose/foundation/lazy/layout/f0;)Landroidx/compose/animation/core/c;

    .line 144
    move-result-object p1

    .line 145
    move-wide v6, v3

    .line 146
    invoke-static {v6, v7}, Landroidx/compose/ui/unit/r;->c(J)Landroidx/compose/ui/unit/r;

    .line 149
    move-result-object v4

    .line 150
    iget-object v1, p0, Landroidx/compose/foundation/lazy/layout/f0$e;->c:Landroidx/compose/foundation/lazy/layout/f0;

    .line 152
    move-wide v8, v6

    .line 153
    new-instance v7, Landroidx/compose/foundation/lazy/layout/i0;

    .line 155
    invoke-direct {v7, v1, v8, v9}, Landroidx/compose/foundation/lazy/layout/i0;-><init>(Landroidx/compose/foundation/lazy/layout/f0;J)V

    .line 158
    const/4 v1, 0x0

    .line 159
    iput-object v1, p0, Landroidx/compose/foundation/lazy/layout/f0$e;->a:Ljava/lang/Object;

    .line 161
    iput v2, p0, Landroidx/compose/foundation/lazy/layout/f0$e;->b:I
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0

    .line 163
    const/4 v9, 0x4

    .line 164
    const/4 v10, 0x0

    .line 165
    const/4 v6, 0x0

    .line 166
    move-object v8, p0

    .line 167
    move-object v3, p1

    .line 168
    :try_start_3
    invoke-static/range {v3 .. v10}, Landroidx/compose/animation/core/c;->i(Landroidx/compose/animation/core/c;Ljava/lang/Object;Landroidx/compose/animation/core/n;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 171
    move-result-object p1

    .line 172
    if-ne p1, v0, :cond_7

    .line 174
    :goto_3
    return-object v0

    .line 175
    :cond_7
    :goto_4
    iget-object p1, v8, Landroidx/compose/foundation/lazy/layout/f0$e;->c:Landroidx/compose/foundation/lazy/layout/f0;

    .line 177
    const/4 v0, 0x0

    .line 178
    invoke-static {p1, v0}, Landroidx/compose/foundation/lazy/layout/f0;->j(Landroidx/compose/foundation/lazy/layout/f0;Z)V

    .line 181
    iget-object p1, v8, Landroidx/compose/foundation/lazy/layout/f0$e;->c:Landroidx/compose/foundation/lazy/layout/f0;

    .line 183
    invoke-static {p1, v0}, Landroidx/compose/foundation/lazy/layout/f0;->l(Landroidx/compose/foundation/lazy/layout/f0;Z)V
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_1

    .line 186
    :catch_1
    :goto_5
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 188
    return-object p1
.end method

.method public final l(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/lazy/layout/f0$e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/lazy/layout/f0$e;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/lazy/layout/f0$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
