.class final Landroidx/compose/material3/po$d;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "NavigationDrawer.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/po;->S(Landroidx/compose/material3/he;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Lkotlinx/coroutines/flow/i<",
        "+",
        "Landroidx/activity/m;",
        ">;",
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
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0010\u0010\u0003\u001a\u000c\u0012\u0008\u0012\u00060\u0001j\u0002`\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "Lkotlinx/coroutines/flow/i;",
        "Landroidx/activity/m;",
        "Landroidx/compose/material3/internal/BackEventCompat;",
        "progress",
        "",
        "<anonymous>",
        "(Lkotlinx/coroutines/flow/i;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.material3.NavigationDrawerKt$DrawerPredictiveBackHandler$2$1"
    f = "NavigationDrawer.kt"
    i = {}
    l = {
        0x3bd,
        0x3d7,
        0x3d7,
        0x3d7
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field a:I

.field synthetic b:Ljava/lang/Object;

.field final synthetic c:Landroidx/compose/material3/be;

.field final synthetic d:Lkotlinx/coroutines/r0;

.field final synthetic e:Landroidx/compose/material3/he;

.field final synthetic f:Z

.field final synthetic g:Lkotlin/jvm/internal/Ref$FloatRef;

.field final synthetic h:Lkotlin/jvm/internal/Ref$FloatRef;

.field final synthetic i:Lkotlin/jvm/internal/Ref$FloatRef;


# direct methods
.method constructor <init>(Landroidx/compose/material3/be;Lkotlinx/coroutines/r0;Landroidx/compose/material3/he;ZLkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/be;",
            "Lkotlinx/coroutines/r0;",
            "Landroidx/compose/material3/he;",
            "Z",
            "Lkotlin/jvm/internal/Ref$FloatRef;",
            "Lkotlin/jvm/internal/Ref$FloatRef;",
            "Lkotlin/jvm/internal/Ref$FloatRef;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/material3/po$d;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/po$d;->c:Landroidx/compose/material3/be;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/po$d;->d:Lkotlinx/coroutines/r0;

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/po$d;->e:Landroidx/compose/material3/he;

    .line 7
    iput-boolean p4, p0, Landroidx/compose/material3/po$d;->f:Z

    .line 9
    iput-object p5, p0, Landroidx/compose/material3/po$d;->g:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 11
    iput-object p6, p0, Landroidx/compose/material3/po$d;->h:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 13
    iput-object p7, p0, Landroidx/compose/material3/po$d;->i:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 15
    const/4 p1, 0x2

    .line 16
    invoke-direct {p0, p1, p8}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 19
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 9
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
    new-instance v0, Landroidx/compose/material3/po$d;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/po$d;->c:Landroidx/compose/material3/be;

    .line 5
    iget-object v2, p0, Landroidx/compose/material3/po$d;->d:Lkotlinx/coroutines/r0;

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/po$d;->e:Landroidx/compose/material3/he;

    .line 9
    iget-boolean v4, p0, Landroidx/compose/material3/po$d;->f:Z

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/po$d;->g:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 13
    iget-object v6, p0, Landroidx/compose/material3/po$d;->h:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 15
    iget-object v7, p0, Landroidx/compose/material3/po$d;->i:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 17
    move-object v8, p2

    .line 18
    invoke-direct/range {v0 .. v8}, Landroidx/compose/material3/po$d;-><init>(Landroidx/compose/material3/be;Lkotlinx/coroutines/r0;Landroidx/compose/material3/he;ZLkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/coroutines/Continuation;)V

    .line 21
    iput-object p1, v0, Landroidx/compose/material3/po$d;->b:Ljava/lang/Object;

    .line 23
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlinx/coroutines/flow/i;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/po$d;->j(Lkotlinx/coroutines/flow/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v0, p0, Landroidx/compose/material3/po$d;->a:I

    .line 5
    const/4 v2, 0x4

    .line 6
    const/4 v3, 0x3

    .line 7
    const/4 v4, 0x2

    .line 8
    const/4 v5, 0x1

    .line 9
    const/4 v6, 0x0

    .line 10
    if-eqz v0, :cond_3

    .line 12
    if-eq v0, v5, :cond_2

    .line 14
    if-eq v0, v4, :cond_1

    .line 16
    if-eq v0, v3, :cond_1

    .line 18
    if-eq v0, v2, :cond_0

    .line 20
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 22
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    throw p1

    .line 28
    :cond_0
    iget-object v0, p0, Landroidx/compose/material3/po$d;->b:Ljava/lang/Object;

    .line 30
    check-cast v0, Ljava/lang/Throwable;

    .line 32
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 35
    goto/16 :goto_4

    .line 37
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 40
    goto/16 :goto_1

    .line 42
    :cond_2
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 45
    goto :goto_0

    .line 46
    :catchall_0
    move-exception v0

    .line 47
    move-object p1, v0

    .line 48
    goto :goto_2

    .line 49
    :cond_3
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 52
    iget-object p1, p0, Landroidx/compose/material3/po$d;->b:Ljava/lang/Object;

    .line 54
    check-cast p1, Lkotlinx/coroutines/flow/i;

    .line 56
    :try_start_1
    new-instance v7, Landroidx/compose/material3/po$d$a;

    .line 58
    iget-object v8, p0, Landroidx/compose/material3/po$d;->c:Landroidx/compose/material3/be;

    .line 60
    iget-boolean v9, p0, Landroidx/compose/material3/po$d;->f:Z

    .line 62
    iget-object v10, p0, Landroidx/compose/material3/po$d;->g:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 64
    iget-object v11, p0, Landroidx/compose/material3/po$d;->h:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 66
    iget-object v12, p0, Landroidx/compose/material3/po$d;->i:Lkotlin/jvm/internal/Ref$FloatRef;

    .line 68
    invoke-direct/range {v7 .. v12}, Landroidx/compose/material3/po$d$a;-><init>(Landroidx/compose/material3/be;ZLkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;Lkotlin/jvm/internal/Ref$FloatRef;)V

    .line 71
    iput v5, p0, Landroidx/compose/material3/po$d;->a:I

    .line 73
    invoke-interface {p1, v7, p0}, Lkotlinx/coroutines/flow/i;->collect(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 76
    move-result-object p1
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 77
    if-ne p1, v1, :cond_4

    .line 79
    goto :goto_3

    .line 80
    :cond_4
    :goto_0
    iget-object p1, p0, Landroidx/compose/material3/po$d;->c:Landroidx/compose/material3/be;

    .line 82
    invoke-virtual {p1}, Landroidx/compose/material3/be;->d()Z

    .line 85
    move-result p1

    .line 86
    if-eqz p1, :cond_5

    .line 88
    iget-object v7, p0, Landroidx/compose/material3/po$d;->d:Lkotlinx/coroutines/r0;

    .line 90
    new-instance v10, Landroidx/compose/material3/po$d$b;

    .line 92
    iget-object p1, p0, Landroidx/compose/material3/po$d;->c:Landroidx/compose/material3/be;

    .line 94
    invoke-direct {v10, p1, v6}, Landroidx/compose/material3/po$d$b;-><init>(Landroidx/compose/material3/be;Lkotlin/coroutines/Continuation;)V

    .line 97
    const/4 v11, 0x3

    .line 98
    const/4 v12, 0x0

    .line 99
    const/4 v8, 0x0

    .line 100
    const/4 v9, 0x0

    .line 101
    invoke-static/range {v7 .. v12}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 104
    :cond_5
    iget-object p1, p0, Landroidx/compose/material3/po$d;->e:Landroidx/compose/material3/he;

    .line 106
    iput v4, p0, Landroidx/compose/material3/po$d;->a:I

    .line 108
    invoke-virtual {p1, p0}, Landroidx/compose/material3/he;->k(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 111
    move-result-object p1

    .line 112
    if-ne p1, v1, :cond_7

    .line 114
    goto :goto_3

    .line 115
    :catch_0
    :try_start_2
    iget-object p1, p0, Landroidx/compose/material3/po$d;->c:Landroidx/compose/material3/be;

    .line 117
    invoke-virtual {p1}, Landroidx/compose/material3/be;->a()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 120
    iget-object p1, p0, Landroidx/compose/material3/po$d;->c:Landroidx/compose/material3/be;

    .line 122
    invoke-virtual {p1}, Landroidx/compose/material3/be;->d()Z

    .line 125
    move-result p1

    .line 126
    if-eqz p1, :cond_6

    .line 128
    iget-object v7, p0, Landroidx/compose/material3/po$d;->d:Lkotlinx/coroutines/r0;

    .line 130
    new-instance v10, Landroidx/compose/material3/po$d$b;

    .line 132
    iget-object p1, p0, Landroidx/compose/material3/po$d;->c:Landroidx/compose/material3/be;

    .line 134
    invoke-direct {v10, p1, v6}, Landroidx/compose/material3/po$d$b;-><init>(Landroidx/compose/material3/be;Lkotlin/coroutines/Continuation;)V

    .line 137
    const/4 v11, 0x3

    .line 138
    const/4 v12, 0x0

    .line 139
    const/4 v8, 0x0

    .line 140
    const/4 v9, 0x0

    .line 141
    invoke-static/range {v7 .. v12}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 144
    :cond_6
    iget-object p1, p0, Landroidx/compose/material3/po$d;->e:Landroidx/compose/material3/he;

    .line 146
    iput v3, p0, Landroidx/compose/material3/po$d;->a:I

    .line 148
    invoke-virtual {p1, p0}, Landroidx/compose/material3/he;->k(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 151
    move-result-object p1

    .line 152
    if-ne p1, v1, :cond_7

    .line 154
    goto :goto_3

    .line 155
    :cond_7
    :goto_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 157
    return-object p1

    .line 158
    :goto_2
    iget-object p1, p0, Landroidx/compose/material3/po$d;->c:Landroidx/compose/material3/be;

    .line 160
    invoke-virtual {p1}, Landroidx/compose/material3/be;->d()Z

    .line 163
    move-result p1

    .line 164
    if-eqz p1, :cond_8

    .line 166
    iget-object v7, p0, Landroidx/compose/material3/po$d;->d:Lkotlinx/coroutines/r0;

    .line 168
    new-instance v10, Landroidx/compose/material3/po$d$b;

    .line 170
    iget-object p1, p0, Landroidx/compose/material3/po$d;->c:Landroidx/compose/material3/be;

    .line 172
    invoke-direct {v10, p1, v6}, Landroidx/compose/material3/po$d$b;-><init>(Landroidx/compose/material3/be;Lkotlin/coroutines/Continuation;)V

    .line 175
    const/4 v11, 0x3

    .line 176
    const/4 v12, 0x0

    .line 177
    const/4 v8, 0x0

    .line 178
    const/4 v9, 0x0

    .line 179
    invoke-static/range {v7 .. v12}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 182
    :cond_8
    iget-object p1, p0, Landroidx/compose/material3/po$d;->e:Landroidx/compose/material3/he;

    .line 184
    iput-object v0, p0, Landroidx/compose/material3/po$d;->b:Ljava/lang/Object;

    .line 186
    iput v2, p0, Landroidx/compose/material3/po$d;->a:I

    .line 188
    invoke-virtual {p1, p0}, Landroidx/compose/material3/he;->k(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 191
    move-result-object p1

    .line 192
    if-ne p1, v1, :cond_9

    .line 194
    :goto_3
    return-object v1

    .line 195
    :cond_9
    :goto_4
    throw v0
.end method

.method public final j(Lkotlinx/coroutines/flow/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/flow/i<",
            "Landroidx/activity/m;",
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/po$d;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/material3/po$d;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/material3/po$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
