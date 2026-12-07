.class final Landroidx/compose/material3/g4$b;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "Card.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/g4;->e(ZLandroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;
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
    c = "androidx.compose.material3.CardElevation$animateElevation$2$1"
    f = "Card.kt"
    i = {}
    l = {
        0x2d7,
        0x2e1
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/animation/core/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/c<",
            "Landroidx/compose/ui/unit/i;",
            "Landroidx/compose/animation/core/r;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic c:F

.field final synthetic d:Z

.field final synthetic e:Landroidx/compose/material3/g4;

.field final synthetic f:Landroidx/compose/foundation/interaction/g;


# direct methods
.method constructor <init>(Landroidx/compose/animation/core/c;FZLandroidx/compose/material3/g4;Landroidx/compose/foundation/interaction/g;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/c<",
            "Landroidx/compose/ui/unit/i;",
            "Landroidx/compose/animation/core/r;",
            ">;FZ",
            "Landroidx/compose/material3/g4;",
            "Landroidx/compose/foundation/interaction/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/material3/g4$b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/g4$b;->b:Landroidx/compose/animation/core/c;

    .line 3
    iput p2, p0, Landroidx/compose/material3/g4$b;->c:F

    .line 5
    iput-boolean p3, p0, Landroidx/compose/material3/g4$b;->d:Z

    .line 7
    iput-object p4, p0, Landroidx/compose/material3/g4$b;->e:Landroidx/compose/material3/g4;

    .line 9
    iput-object p5, p0, Landroidx/compose/material3/g4$b;->f:Landroidx/compose/foundation/interaction/g;

    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 7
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
    new-instance v0, Landroidx/compose/material3/g4$b;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/g4$b;->b:Landroidx/compose/animation/core/c;

    .line 5
    iget v2, p0, Landroidx/compose/material3/g4$b;->c:F

    .line 7
    iget-boolean v3, p0, Landroidx/compose/material3/g4$b;->d:Z

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/g4$b;->e:Landroidx/compose/material3/g4;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/g4$b;->f:Landroidx/compose/foundation/interaction/g;

    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Landroidx/compose/material3/g4$b;-><init>(Landroidx/compose/animation/core/c;FZLandroidx/compose/material3/g4;Landroidx/compose/foundation/interaction/g;Lkotlin/coroutines/Continuation;)V

    .line 17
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/g4$b;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/material3/g4$b;->a:I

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
    goto :goto_0

    .line 14
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 16
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 18
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    throw p1

    .line 22
    :cond_1
    :goto_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 25
    goto/16 :goto_3

    .line 27
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 30
    iget-object p1, p0, Landroidx/compose/material3/g4$b;->b:Landroidx/compose/animation/core/c;

    .line 32
    invoke-virtual {p1}, Landroidx/compose/animation/core/c;->s()Ljava/lang/Object;

    .line 35
    move-result-object p1

    .line 36
    check-cast p1, Landroidx/compose/ui/unit/i;

    .line 38
    invoke-virtual {p1}, Landroidx/compose/ui/unit/i;->u()F

    .line 41
    move-result p1

    .line 42
    iget v1, p0, Landroidx/compose/material3/g4$b;->c:F

    .line 44
    invoke-static {p1, v1}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 47
    move-result p1

    .line 48
    if-nez p1, :cond_8

    .line 50
    iget-boolean p1, p0, Landroidx/compose/material3/g4$b;->d:Z

    .line 52
    if-nez p1, :cond_3

    .line 54
    iget-object p1, p0, Landroidx/compose/material3/g4$b;->b:Landroidx/compose/animation/core/c;

    .line 56
    iget v1, p0, Landroidx/compose/material3/g4$b;->c:F

    .line 58
    invoke-static {v1}, Landroidx/compose/ui/unit/i;->d(F)Landroidx/compose/ui/unit/i;

    .line 61
    move-result-object v1

    .line 62
    iput v3, p0, Landroidx/compose/material3/g4$b;->a:I

    .line 64
    invoke-virtual {p1, v1, p0}, Landroidx/compose/animation/core/c;->C(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 67
    move-result-object p1

    .line 68
    if-ne p1, v0, :cond_8

    .line 70
    goto :goto_2

    .line 71
    :cond_3
    iget-object p1, p0, Landroidx/compose/material3/g4$b;->b:Landroidx/compose/animation/core/c;

    .line 73
    invoke-virtual {p1}, Landroidx/compose/animation/core/c;->s()Ljava/lang/Object;

    .line 76
    move-result-object p1

    .line 77
    check-cast p1, Landroidx/compose/ui/unit/i;

    .line 79
    invoke-virtual {p1}, Landroidx/compose/ui/unit/i;->u()F

    .line 82
    move-result p1

    .line 83
    iget-object v1, p0, Landroidx/compose/material3/g4$b;->e:Landroidx/compose/material3/g4;

    .line 85
    invoke-static {v1}, Landroidx/compose/material3/g4;->d(Landroidx/compose/material3/g4;)F

    .line 88
    move-result v1

    .line 89
    invoke-static {p1, v1}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 92
    move-result v1

    .line 93
    const/4 v3, 0x0

    .line 94
    if-eqz v1, :cond_4

    .line 96
    new-instance p1, Landroidx/compose/foundation/interaction/l$b;

    .line 98
    sget-object v1, Lo0/g;->b:Lo0/g$a;

    .line 100
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 103
    invoke-static {}, Lo0/g;->c()J

    .line 106
    move-result-wide v4

    .line 107
    invoke-direct {p1, v4, v5, v3}, Landroidx/compose/foundation/interaction/l$b;-><init>(JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 110
    move-object v3, p1

    .line 111
    goto :goto_1

    .line 112
    :cond_4
    iget-object v1, p0, Landroidx/compose/material3/g4$b;->e:Landroidx/compose/material3/g4;

    .line 114
    invoke-static {v1}, Landroidx/compose/material3/g4;->c(Landroidx/compose/material3/g4;)F

    .line 117
    move-result v1

    .line 118
    invoke-static {p1, v1}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 121
    move-result v1

    .line 122
    if-eqz v1, :cond_5

    .line 124
    new-instance v3, Landroidx/compose/foundation/interaction/e$a;

    .line 126
    invoke-direct {v3}, Landroidx/compose/foundation/interaction/e$a;-><init>()V

    .line 129
    goto :goto_1

    .line 130
    :cond_5
    iget-object v1, p0, Landroidx/compose/material3/g4$b;->e:Landroidx/compose/material3/g4;

    .line 132
    invoke-static {v1}, Landroidx/compose/material3/g4;->b(Landroidx/compose/material3/g4;)F

    .line 135
    move-result v1

    .line 136
    invoke-static {p1, v1}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 139
    move-result v1

    .line 140
    if-eqz v1, :cond_6

    .line 142
    new-instance v3, Landroidx/compose/foundation/interaction/c$a;

    .line 144
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 147
    goto :goto_1

    .line 148
    :cond_6
    iget-object v1, p0, Landroidx/compose/material3/g4$b;->e:Landroidx/compose/material3/g4;

    .line 150
    invoke-static {v1}, Landroidx/compose/material3/g4;->a(Landroidx/compose/material3/g4;)F

    .line 153
    move-result v1

    .line 154
    invoke-static {p1, v1}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 157
    move-result p1

    .line 158
    if-eqz p1, :cond_7

    .line 160
    new-instance v3, Landroidx/compose/foundation/interaction/a$b;

    .line 162
    invoke-direct {v3}, Landroidx/compose/foundation/interaction/a$b;-><init>()V

    .line 165
    :cond_7
    :goto_1
    iget-object p1, p0, Landroidx/compose/material3/g4$b;->b:Landroidx/compose/animation/core/c;

    .line 167
    iget v1, p0, Landroidx/compose/material3/g4$b;->c:F

    .line 169
    iget-object v4, p0, Landroidx/compose/material3/g4$b;->f:Landroidx/compose/foundation/interaction/g;

    .line 171
    iput v2, p0, Landroidx/compose/material3/g4$b;->a:I

    .line 173
    invoke-static {p1, v1, v3, v4, p0}, Landroidx/compose/material3/internal/n2;->d(Landroidx/compose/animation/core/c;FLandroidx/compose/foundation/interaction/g;Landroidx/compose/foundation/interaction/g;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 176
    move-result-object p1

    .line 177
    if-ne p1, v0, :cond_8

    .line 179
    :goto_2
    return-object v0

    .line 180
    :cond_8
    :goto_3
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 182
    return-object p1
.end method

.method public final j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/g4$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/material3/g4$b;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/material3/g4$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
