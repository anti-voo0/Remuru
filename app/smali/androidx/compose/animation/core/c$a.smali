.class final Landroidx/compose/animation/core/c$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "Animatable.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/animation/core/c;->z(Landroidx/compose/animation/core/g;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Landroidx/compose/animation/core/l<",
        "TT;TV;>;>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003\"\u0004\u0008\u0000\u0010\u0000\"\u0008\u0008\u0001\u0010\u0002*\u00020\u0001H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "T",
        "Landroidx/compose/animation/core/v;",
        "V",
        "Landroidx/compose/animation/core/l;",
        "<anonymous>",
        "()Landroidx/compose/animation/core/l;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.animation.core.Animatable$runAnimation$2"
    f = "Animatable.kt"
    i = {
        0x0,
        0x0
    }
    l = {
        0x134
    }
    m = "invokeSuspend"
    n = {
        "endState",
        "clampingNeeded"
    }
    s = {
        "L$0",
        "L$1"
    }
    v = 0x1
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field c:I

.field final synthetic d:Landroidx/compose/animation/core/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/c<",
            "TT;TV;>;"
        }
    .end annotation
.end field

.field final synthetic e:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field final synthetic f:Landroidx/compose/animation/core/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/g<",
            "TT;TV;>;"
        }
    .end annotation
.end field

.field final synthetic g:J

.field final synthetic h:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/animation/core/c<",
            "TT;TV;>;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/animation/core/c;Ljava/lang/Object;Landroidx/compose/animation/core/g;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/c<",
            "TT;TV;>;TT;",
            "Landroidx/compose/animation/core/g<",
            "TT;TV;>;J",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/animation/core/c<",
            "TT;TV;>;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/animation/core/c$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/core/c$a;->d:Landroidx/compose/animation/core/c;

    .line 3
    iput-object p2, p0, Landroidx/compose/animation/core/c$a;->e:Ljava/lang/Object;

    .line 5
    iput-object p3, p0, Landroidx/compose/animation/core/c$a;->f:Landroidx/compose/animation/core/g;

    .line 7
    iput-wide p4, p0, Landroidx/compose/animation/core/c$a;->g:J

    .line 9
    iput-object p6, p0, Landroidx/compose/animation/core/c$a;->h:Lkotlin/jvm/functions/Function1;

    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1, p7}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
    return-void
.end method

.method public static synthetic j(Landroidx/compose/animation/core/c;Landroidx/compose/animation/core/p;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/Ref$BooleanRef;Landroidx/compose/animation/core/m;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/animation/core/c$a;->n(Landroidx/compose/animation/core/c;Landroidx/compose/animation/core/p;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/Ref$BooleanRef;Landroidx/compose/animation/core/m;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final n(Landroidx/compose/animation/core/c;Landroidx/compose/animation/core/p;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/Ref$BooleanRef;Landroidx/compose/animation/core/m;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/core/c;->n()Landroidx/compose/animation/core/p;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {p4, v0}, Landroidx/compose/animation/core/h3;->K(Landroidx/compose/animation/core/m;Landroidx/compose/animation/core/p;)V

    .line 8
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->g()Ljava/lang/Object;

    .line 11
    move-result-object v0

    .line 12
    invoke-static {p0, v0}, Landroidx/compose/animation/core/c;->a(Landroidx/compose/animation/core/c;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->g()Ljava/lang/Object;

    .line 19
    move-result-object v1

    .line 20
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_1

    .line 26
    invoke-virtual {p0}, Landroidx/compose/animation/core/c;->n()Landroidx/compose/animation/core/p;

    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v1, v0}, Landroidx/compose/animation/core/p;->b0(Ljava/lang/Object;)V

    .line 33
    invoke-virtual {p1, v0}, Landroidx/compose/animation/core/p;->b0(Ljava/lang/Object;)V

    .line 36
    if-eqz p2, :cond_0

    .line 38
    invoke-interface {p2, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    :cond_0
    invoke-virtual {p4}, Landroidx/compose/animation/core/m;->a()V

    .line 44
    const/4 p0, 0x1

    .line 45
    iput-boolean p0, p3, Lkotlin/jvm/internal/Ref$BooleanRef;->a:Z

    .line 47
    goto :goto_0

    .line 48
    :cond_1
    if-eqz p2, :cond_2

    .line 50
    invoke-interface {p2, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    :cond_2
    :goto_0
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 55
    return-object p0
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "*>;)",
            "Lkotlin/coroutines/Continuation<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/core/c$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/animation/core/c$a;->d:Landroidx/compose/animation/core/c;

    .line 5
    iget-object v2, p0, Landroidx/compose/animation/core/c$a;->e:Ljava/lang/Object;

    .line 7
    iget-object v3, p0, Landroidx/compose/animation/core/c$a;->f:Landroidx/compose/animation/core/g;

    .line 9
    iget-wide v4, p0, Landroidx/compose/animation/core/c$a;->g:J

    .line 11
    iget-object v6, p0, Landroidx/compose/animation/core/c$a;->h:Lkotlin/jvm/functions/Function1;

    .line 13
    move-object v7, p1

    .line 14
    invoke-direct/range {v0 .. v7}, Landroidx/compose/animation/core/c$a;-><init>(Landroidx/compose/animation/core/c;Ljava/lang/Object;Landroidx/compose/animation/core/g;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V

    .line 17
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/animation/core/c$a;->l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .prologue
    .line 1
    move-object/from16 v5, p0

    .line 3
    sget-object v6, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 5
    iget v0, v5, Landroidx/compose/animation/core/c$a;->c:I

    .line 7
    const/4 v1, 0x1

    .line 8
    if-eqz v0, :cond_1

    .line 10
    if-ne v0, v1, :cond_0

    .line 12
    iget-object v0, v5, Landroidx/compose/animation/core/c$a;->b:Ljava/lang/Object;

    .line 14
    check-cast v0, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 16
    iget-object v1, v5, Landroidx/compose/animation/core/c$a;->a:Ljava/lang/Object;

    .line 18
    check-cast v1, Landroidx/compose/animation/core/p;

    .line 20
    :try_start_0
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    goto/16 :goto_0

    .line 25
    :catch_0
    move-exception v0

    .line 26
    goto/16 :goto_2

    .line 28
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 30
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 32
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 35
    throw v0

    .line 36
    :cond_1
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 39
    :try_start_1
    iget-object v0, v5, Landroidx/compose/animation/core/c$a;->d:Landroidx/compose/animation/core/c;

    .line 41
    invoke-virtual {v0}, Landroidx/compose/animation/core/c;->n()Landroidx/compose/animation/core/p;

    .line 44
    move-result-object v0

    .line 45
    iget-object v2, v5, Landroidx/compose/animation/core/c$a;->d:Landroidx/compose/animation/core/c;

    .line 47
    invoke-virtual {v2}, Landroidx/compose/animation/core/c;->t()Landroidx/compose/animation/core/b4;

    .line 50
    move-result-object v2

    .line 51
    invoke-interface {v2}, Landroidx/compose/animation/core/b4;->a()Lkotlin/jvm/functions/Function1;

    .line 54
    move-result-object v2

    .line 55
    iget-object v3, v5, Landroidx/compose/animation/core/c$a;->e:Ljava/lang/Object;

    .line 57
    invoke-interface {v2, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    move-result-object v2

    .line 61
    check-cast v2, Landroidx/compose/animation/core/v;

    .line 63
    invoke-virtual {v0, v2}, Landroidx/compose/animation/core/p;->c0(Landroidx/compose/animation/core/v;)V

    .line 66
    iget-object v0, v5, Landroidx/compose/animation/core/c$a;->d:Landroidx/compose/animation/core/c;

    .line 68
    iget-object v2, v5, Landroidx/compose/animation/core/c$a;->f:Landroidx/compose/animation/core/g;

    .line 70
    invoke-interface {v2}, Landroidx/compose/animation/core/g;->c()Ljava/lang/Object;

    .line 73
    move-result-object v2

    .line 74
    invoke-static {v0, v2}, Landroidx/compose/animation/core/c;->e(Landroidx/compose/animation/core/c;Ljava/lang/Object;)V

    .line 77
    iget-object v0, v5, Landroidx/compose/animation/core/c$a;->d:Landroidx/compose/animation/core/c;

    .line 79
    invoke-static {v0, v1}, Landroidx/compose/animation/core/c;->d(Landroidx/compose/animation/core/c;Z)V

    .line 82
    iget-object v0, v5, Landroidx/compose/animation/core/c$a;->d:Landroidx/compose/animation/core/c;

    .line 84
    invoke-virtual {v0}, Landroidx/compose/animation/core/c;->n()Landroidx/compose/animation/core/p;

    .line 87
    move-result-object v7

    .line 88
    const-wide/high16 v12, -0x8000000000000000L

    .line 90
    const/4 v14, 0x0

    .line 91
    const/16 v15, 0x17

    .line 93
    const/16 v16, 0x0

    .line 95
    const/4 v8, 0x0

    .line 96
    const/4 v9, 0x0

    .line 97
    const-wide/16 v10, 0x0

    .line 99
    invoke-static/range {v7 .. v16}, Landroidx/compose/animation/core/q;->h(Landroidx/compose/animation/core/p;Ljava/lang/Object;Landroidx/compose/animation/core/v;JJZILjava/lang/Object;)Landroidx/compose/animation/core/p;

    .line 102
    move-result-object v0

    .line 103
    new-instance v7, Lkotlin/jvm/internal/Ref$BooleanRef;

    .line 105
    invoke-direct {v7}, Lkotlin/jvm/internal/Ref$BooleanRef;-><init>()V

    .line 108
    iget-object v2, v5, Landroidx/compose/animation/core/c$a;->f:Landroidx/compose/animation/core/g;

    .line 110
    move-object v4, v2

    .line 111
    iget-wide v2, v5, Landroidx/compose/animation/core/c$a;->g:J

    .line 113
    iget-object v8, v5, Landroidx/compose/animation/core/c$a;->d:Landroidx/compose/animation/core/c;

    .line 115
    iget-object v9, v5, Landroidx/compose/animation/core/c$a;->h:Lkotlin/jvm/functions/Function1;

    .line 117
    move-object v10, v4

    .line 118
    new-instance v4, Landroidx/compose/animation/core/b;

    .line 120
    invoke-direct {v4, v8, v0, v9, v7}, Landroidx/compose/animation/core/b;-><init>(Landroidx/compose/animation/core/c;Landroidx/compose/animation/core/p;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/internal/Ref$BooleanRef;)V

    .line 123
    iput-object v0, v5, Landroidx/compose/animation/core/c$a;->a:Ljava/lang/Object;

    .line 125
    iput-object v7, v5, Landroidx/compose/animation/core/c$a;->b:Ljava/lang/Object;

    .line 127
    iput v1, v5, Landroidx/compose/animation/core/c$a;->c:I

    .line 129
    move-object v1, v10

    .line 130
    invoke-static/range {v0 .. v5}, Landroidx/compose/animation/core/h3;->m(Landroidx/compose/animation/core/p;Landroidx/compose/animation/core/g;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 133
    move-result-object v1

    .line 134
    if-ne v1, v6, :cond_2

    .line 136
    return-object v6

    .line 137
    :cond_2
    move-object v1, v0

    .line 138
    move-object v0, v7

    .line 139
    :goto_0
    iget-boolean v0, v0, Lkotlin/jvm/internal/Ref$BooleanRef;->a:Z

    .line 141
    if-eqz v0, :cond_3

    .line 143
    sget-object v0, Landroidx/compose/animation/core/i;->BoundReached:Landroidx/compose/animation/core/i;

    .line 145
    goto :goto_1

    .line 146
    :cond_3
    sget-object v0, Landroidx/compose/animation/core/i;->Finished:Landroidx/compose/animation/core/i;

    .line 148
    :goto_1
    iget-object v2, v5, Landroidx/compose/animation/core/c$a;->d:Landroidx/compose/animation/core/c;

    .line 150
    invoke-static {v2}, Landroidx/compose/animation/core/c;->b(Landroidx/compose/animation/core/c;)V

    .line 153
    new-instance v2, Landroidx/compose/animation/core/l;

    .line 155
    invoke-direct {v2, v1, v0}, Landroidx/compose/animation/core/l;-><init>(Landroidx/compose/animation/core/p;Landroidx/compose/animation/core/i;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    .line 158
    return-object v2

    .line 159
    :goto_2
    iget-object v1, v5, Landroidx/compose/animation/core/c$a;->d:Landroidx/compose/animation/core/c;

    .line 161
    invoke-static {v1}, Landroidx/compose/animation/core/c;->b(Landroidx/compose/animation/core/c;)V

    .line 164
    throw v0
.end method

.method public final l(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/animation/core/l<",
            "TT;TV;>;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/animation/core/c$a;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/animation/core/c$a;

    .line 7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, v0}, Landroidx/compose/animation/core/c$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
