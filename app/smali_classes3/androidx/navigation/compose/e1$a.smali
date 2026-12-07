.class final Landroidx/navigation/compose/e1$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "NavHost.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/navigation/compose/e1;->G(Landroidx/navigation/t2;Landroidx/navigation/g2;Landroidx/compose/ui/g0;Landroidx/compose/ui/e;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/h0;II)V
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
        "Landroidx/navigation/compose/internal/BackEventCompat;",
        "backEvent",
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
    c = "androidx.navigation.compose.NavHostKt$NavHost$25$1"
    f = "NavHost.kt"
    i = {
        0x1
    }
    l = {
        0x20c,
        0x216
    }
    m = "invokeSuspend"
    n = {
        "currentBackStackEntry"
    }
    s = {
        "L$0"
    }
.end annotation


# instance fields
.field a:I

.field synthetic b:Ljava/lang/Object;

.field final synthetic c:Landroidx/navigation/compose/e;

.field final synthetic d:Landroidx/compose/runtime/d9;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/d9<",
            "Ljava/util/List<",
            "Landroidx/navigation/p0;",
            ">;>;"
        }
    .end annotation
.end field

.field final synthetic e:Landroidx/compose/runtime/b5;

.field final synthetic f:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/navigation/compose/e;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/b5;Landroidx/compose/runtime/e5;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/navigation/compose/e;",
            "Landroidx/compose/runtime/d9<",
            "+",
            "Ljava/util/List<",
            "Landroidx/navigation/p0;",
            ">;>;",
            "Landroidx/compose/runtime/b5;",
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/navigation/compose/e1$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/navigation/compose/e1$a;->c:Landroidx/navigation/compose/e;

    .line 3
    iput-object p2, p0, Landroidx/navigation/compose/e1$a;->d:Landroidx/compose/runtime/d9;

    .line 5
    iput-object p3, p0, Landroidx/navigation/compose/e1$a;->e:Landroidx/compose/runtime/b5;

    .line 7
    iput-object p4, p0, Landroidx/navigation/compose/e1$a;->f:Landroidx/compose/runtime/e5;

    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    return-void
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
    new-instance v0, Landroidx/navigation/compose/e1$a;

    .line 3
    iget-object v1, p0, Landroidx/navigation/compose/e1$a;->c:Landroidx/navigation/compose/e;

    .line 5
    iget-object v2, p0, Landroidx/navigation/compose/e1$a;->d:Landroidx/compose/runtime/d9;

    .line 7
    iget-object v3, p0, Landroidx/navigation/compose/e1$a;->e:Landroidx/compose/runtime/b5;

    .line 9
    iget-object v4, p0, Landroidx/navigation/compose/e1$a;->f:Landroidx/compose/runtime/e5;

    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/navigation/compose/e1$a;-><init>(Landroidx/navigation/compose/e;Landroidx/compose/runtime/d9;Landroidx/compose/runtime/b5;Landroidx/compose/runtime/e5;Lkotlin/coroutines/Continuation;)V

    .line 15
    iput-object p1, v0, Landroidx/navigation/compose/e1$a;->b:Ljava/lang/Object;

    .line 17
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
    invoke-virtual {p0, p1, p2}, Landroidx/navigation/compose/e1$a;->j(Lkotlinx/coroutines/flow/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/navigation/compose/e1$a;->a:I

    .line 5
    const/4 v2, 0x1

    .line 6
    const/4 v3, 0x0

    .line 7
    const/4 v4, 0x2

    .line 8
    if-eqz v1, :cond_2

    .line 10
    if-eq v1, v2, :cond_1

    .line 12
    if-ne v1, v4, :cond_0

    .line 14
    iget-object v0, p0, Landroidx/navigation/compose/e1$a;->b:Ljava/lang/Object;

    .line 16
    check-cast v0, Landroidx/navigation/p0;

    .line 18
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 21
    goto/16 :goto_2

    .line 23
    :catchall_0
    move-exception p1

    .line 24
    goto/16 :goto_3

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
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 37
    goto :goto_0

    .line 38
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 41
    iget-object p1, p0, Landroidx/navigation/compose/e1$a;->b:Ljava/lang/Object;

    .line 43
    check-cast p1, Lkotlinx/coroutines/flow/i;

    .line 45
    iget-object v1, p0, Landroidx/navigation/compose/e1$a;->d:Landroidx/compose/runtime/d9;

    .line 47
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 50
    move-result-object v1

    .line 51
    check-cast v1, Ljava/util/List;

    .line 53
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 56
    move-result v1

    .line 57
    if-ge v1, v4, :cond_4

    .line 59
    sget-object v1, Landroidx/navigation/compose/e1$a$a;->a:Landroidx/navigation/compose/e1$a$a;

    .line 61
    iput v2, p0, Landroidx/navigation/compose/e1$a;->a:I

    .line 63
    invoke-interface {p1, v1, p0}, Lkotlinx/coroutines/flow/i;->collect(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 66
    move-result-object p1

    .line 67
    if-ne p1, v0, :cond_3

    .line 69
    goto :goto_1

    .line 70
    :cond_3
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 72
    return-object p1

    .line 73
    :cond_4
    iget-object v1, p0, Landroidx/navigation/compose/e1$a;->e:Landroidx/compose/runtime/b5;

    .line 75
    const/4 v2, 0x0

    .line 76
    invoke-interface {v1, v2}, Landroidx/compose/runtime/b5;->A(F)V

    .line 79
    iget-object v1, p0, Landroidx/navigation/compose/e1$a;->d:Landroidx/compose/runtime/d9;

    .line 81
    invoke-interface {v1}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 84
    move-result-object v1

    .line 85
    check-cast v1, Ljava/util/List;

    .line 87
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->u3(Ljava/util/List;)Ljava/lang/Object;

    .line 90
    move-result-object v1

    .line 91
    check-cast v1, Landroidx/navigation/p0;

    .line 93
    iget-object v2, p0, Landroidx/navigation/compose/e1$a;->c:Landroidx/navigation/compose/e;

    .line 95
    invoke-virtual {v2, v1}, Landroidx/navigation/compose/e;->v(Landroidx/navigation/p0;)V

    .line 98
    iget-object v2, p0, Landroidx/navigation/compose/e1$a;->d:Landroidx/compose/runtime/d9;

    .line 100
    invoke-interface {v2}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 103
    move-result-object v2

    .line 104
    check-cast v2, Ljava/util/List;

    .line 106
    iget-object v5, p0, Landroidx/navigation/compose/e1$a;->d:Landroidx/compose/runtime/d9;

    .line 108
    invoke-interface {v5}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 111
    move-result-object v5

    .line 112
    check-cast v5, Ljava/util/List;

    .line 114
    invoke-interface {v5}, Ljava/util/List;->size()I

    .line 117
    move-result v5

    .line 118
    sub-int/2addr v5, v4

    .line 119
    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 122
    move-result-object v2

    .line 123
    check-cast v2, Landroidx/navigation/p0;

    .line 125
    iget-object v5, p0, Landroidx/navigation/compose/e1$a;->c:Landroidx/navigation/compose/e;

    .line 127
    invoke-virtual {v5, v2}, Landroidx/navigation/compose/e;->v(Landroidx/navigation/p0;)V

    .line 130
    :try_start_1
    new-instance v2, Landroidx/navigation/compose/e1$a$b;

    .line 132
    iget-object v5, p0, Landroidx/navigation/compose/e1$a;->f:Landroidx/compose/runtime/e5;

    .line 134
    iget-object v6, p0, Landroidx/navigation/compose/e1$a;->e:Landroidx/compose/runtime/b5;

    .line 136
    invoke-direct {v2, v5, v6}, Landroidx/navigation/compose/e1$a$b;-><init>(Landroidx/compose/runtime/e5;Landroidx/compose/runtime/b5;)V

    .line 139
    iput-object v1, p0, Landroidx/navigation/compose/e1$a;->b:Ljava/lang/Object;

    .line 141
    iput v4, p0, Landroidx/navigation/compose/e1$a;->a:I

    .line 143
    invoke-interface {p1, v2, p0}, Lkotlinx/coroutines/flow/i;->collect(Lkotlinx/coroutines/flow/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 146
    move-result-object p1

    .line 147
    if-ne p1, v0, :cond_5

    .line 149
    :goto_1
    return-object v0

    .line 150
    :cond_5
    move-object v0, v1

    .line 151
    :goto_2
    iget-object p1, p0, Landroidx/navigation/compose/e1$a;->c:Landroidx/navigation/compose/e;

    .line 153
    invoke-virtual {p1, v0, v3}, Landroidx/navigation/compose/e;->o(Landroidx/navigation/p0;Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 156
    iget-object p1, p0, Landroidx/navigation/compose/e1$a;->f:Landroidx/compose/runtime/e5;

    .line 158
    invoke-static {p1, v3}, Landroidx/navigation/compose/e1;->B0(Landroidx/compose/runtime/e5;Z)V

    .line 161
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 163
    return-object p1

    .line 164
    :goto_3
    iget-object v0, p0, Landroidx/navigation/compose/e1$a;->f:Landroidx/compose/runtime/e5;

    .line 166
    invoke-static {v0, v3}, Landroidx/navigation/compose/e1;->B0(Landroidx/compose/runtime/e5;Z)V

    .line 169
    throw p1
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
    invoke-virtual {p0, p1, p2}, Landroidx/navigation/compose/e1$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/navigation/compose/e1$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/navigation/compose/e1$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
