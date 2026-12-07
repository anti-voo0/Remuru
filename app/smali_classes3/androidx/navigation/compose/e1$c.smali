.class final Landroidx/navigation/compose/e1$c;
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
        0x0,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.navigation.compose.NavHostKt$NavHost$29$1"
    f = "NavHost.kt"
    i = {}
    l = {
        0x27c,
        0x283
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Landroidx/compose/animation/core/l2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/l2<",
            "Landroidx/navigation/p0;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic d:Landroidx/navigation/p0;

.field final synthetic e:Landroidx/compose/animation/core/n3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/n3<",
            "Landroidx/navigation/p0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/animation/core/l2;Landroidx/navigation/p0;Landroidx/compose/animation/core/n3;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/l2<",
            "Landroidx/navigation/p0;",
            ">;",
            "Landroidx/navigation/p0;",
            "Landroidx/compose/animation/core/n3<",
            "Landroidx/navigation/p0;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/navigation/compose/e1$c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/navigation/compose/e1$c;->c:Landroidx/compose/animation/core/l2;

    .line 3
    iput-object p2, p0, Landroidx/navigation/compose/e1$c;->d:Landroidx/navigation/p0;

    .line 5
    iput-object p3, p0, Landroidx/navigation/compose/e1$c;->e:Landroidx/compose/animation/core/n3;

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    return-void
.end method

.method public static synthetic j(Lkotlinx/coroutines/r0;Landroidx/compose/animation/core/l2;Landroidx/navigation/p0;FF)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/navigation/compose/e1$c;->n(Lkotlinx/coroutines/r0;Landroidx/compose/animation/core/l2;Landroidx/navigation/p0;FF)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final n(Lkotlinx/coroutines/r0;Landroidx/compose/animation/core/l2;Landroidx/navigation/p0;FF)Lkotlin/Unit;
    .locals 6

    .prologue
    .line 1
    new-instance v3, Landroidx/navigation/compose/e1$c$a;

    .line 3
    const/4 p4, 0x0

    .line 4
    invoke-direct {v3, p3, p1, p2, p4}, Landroidx/navigation/compose/e1$c$a;-><init>(FLandroidx/compose/animation/core/l2;Landroidx/navigation/p0;Lkotlin/coroutines/Continuation;)V

    .line 7
    const/4 v4, 0x3

    .line 8
    const/4 v5, 0x0

    .line 9
    const/4 v1, 0x0

    .line 10
    const/4 v2, 0x0

    .line 11
    move-object v0, p0

    .line 12
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 4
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
    new-instance v0, Landroidx/navigation/compose/e1$c;

    .line 3
    iget-object v1, p0, Landroidx/navigation/compose/e1$c;->c:Landroidx/compose/animation/core/l2;

    .line 5
    iget-object v2, p0, Landroidx/navigation/compose/e1$c;->d:Landroidx/navigation/p0;

    .line 7
    iget-object v3, p0, Landroidx/navigation/compose/e1$c;->e:Landroidx/compose/animation/core/n3;

    .line 9
    invoke-direct {v0, v1, v2, v3, p2}, Landroidx/navigation/compose/e1$c;-><init>(Landroidx/compose/animation/core/l2;Landroidx/navigation/p0;Landroidx/compose/animation/core/n3;Lkotlin/coroutines/Continuation;)V

    .line 12
    iput-object p1, v0, Landroidx/navigation/compose/e1$c;->b:Ljava/lang/Object;

    .line 14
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
    invoke-virtual {p0, p1, p2}, Landroidx/navigation/compose/e1$c;->l(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/navigation/compose/e1$c;->a:I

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
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 16
    goto/16 :goto_1

    .line 18
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 20
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 22
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 25
    throw p1

    .line 26
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 29
    move-object v6, p0

    .line 30
    goto :goto_1

    .line 31
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 34
    iget-object p1, p0, Landroidx/navigation/compose/e1$c;->b:Ljava/lang/Object;

    .line 36
    check-cast p1, Lkotlinx/coroutines/r0;

    .line 38
    iget-object v1, p0, Landroidx/navigation/compose/e1$c;->c:Landroidx/compose/animation/core/l2;

    .line 40
    invoke-virtual {v1}, Landroidx/compose/animation/core/l2;->a()Ljava/lang/Object;

    .line 43
    move-result-object v1

    .line 44
    iget-object v4, p0, Landroidx/navigation/compose/e1$c;->d:Landroidx/navigation/p0;

    .line 46
    invoke-static {v1, v4}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_3

    .line 52
    iget-object v4, p0, Landroidx/navigation/compose/e1$c;->c:Landroidx/compose/animation/core/l2;

    .line 54
    iget-object v5, p0, Landroidx/navigation/compose/e1$c;->d:Landroidx/navigation/p0;

    .line 56
    iput v3, p0, Landroidx/navigation/compose/e1$c;->a:I

    .line 58
    const/4 v8, 0x2

    .line 59
    const/4 v9, 0x0

    .line 60
    const/4 v6, 0x0

    .line 61
    move-object v7, p0

    .line 62
    invoke-static/range {v4 .. v9}, Landroidx/compose/animation/core/l2;->E(Landroidx/compose/animation/core/l2;Ljava/lang/Object;Landroidx/compose/animation/core/z0;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 65
    move-result-object p1

    .line 66
    move-object v6, v7

    .line 67
    if-ne p1, v0, :cond_4

    .line 69
    goto :goto_0

    .line 70
    :cond_3
    move-object v6, p0

    .line 71
    iget-object v1, v6, Landroidx/navigation/compose/e1$c;->e:Landroidx/compose/animation/core/n3;

    .line 73
    invoke-virtual {v1}, Landroidx/compose/animation/core/n3;->z()J

    .line 76
    move-result-wide v3

    .line 77
    const v1, 0xf4240

    .line 80
    int-to-long v7, v1

    .line 81
    div-long/2addr v3, v7

    .line 82
    iget-object v1, v6, Landroidx/navigation/compose/e1$c;->c:Landroidx/compose/animation/core/l2;

    .line 84
    invoke-virtual {v1}, Landroidx/compose/animation/core/l2;->L()F

    .line 87
    move-result v1

    .line 88
    iget-object v5, v6, Landroidx/navigation/compose/e1$c;->c:Landroidx/compose/animation/core/l2;

    .line 90
    invoke-virtual {v5}, Landroidx/compose/animation/core/l2;->L()F

    .line 93
    move-result v5

    .line 94
    long-to-float v3, v3

    .line 95
    mul-float/2addr v5, v3

    .line 96
    float-to-int v3, v5

    .line 97
    const/4 v4, 0x6

    .line 98
    const/4 v5, 0x0

    .line 99
    const/4 v7, 0x0

    .line 100
    invoke-static {v3, v7, v5, v4, v5}, Landroidx/compose/animation/core/o;->t(IILandroidx/compose/animation/core/l0;ILjava/lang/Object;)Landroidx/compose/animation/core/a4;

    .line 103
    move-result-object v4

    .line 104
    iget-object v3, v6, Landroidx/navigation/compose/e1$c;->c:Landroidx/compose/animation/core/l2;

    .line 106
    iget-object v5, v6, Landroidx/navigation/compose/e1$c;->d:Landroidx/navigation/p0;

    .line 108
    move-object v7, v5

    .line 109
    new-instance v5, Landroidx/navigation/compose/f1;

    .line 111
    invoke-direct {v5, p1, v3, v7}, Landroidx/navigation/compose/f1;-><init>(Lkotlinx/coroutines/r0;Landroidx/compose/animation/core/l2;Landroidx/navigation/p0;)V

    .line 114
    iput v2, v6, Landroidx/navigation/compose/e1$c;->a:I

    .line 116
    const/4 v7, 0x4

    .line 117
    const/4 v8, 0x0

    .line 118
    const/4 v2, 0x0

    .line 119
    const/4 v3, 0x0

    .line 120
    invoke-static/range {v1 .. v8}, Landroidx/compose/animation/core/h3;->o(FFFLandroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 123
    move-result-object p1

    .line 124
    if-ne p1, v0, :cond_4

    .line 126
    :goto_0
    return-object v0

    .line 127
    :cond_4
    :goto_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 129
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
    invoke-virtual {p0, p1, p2}, Landroidx/navigation/compose/e1$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/navigation/compose/e1$c;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/navigation/compose/e1$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
