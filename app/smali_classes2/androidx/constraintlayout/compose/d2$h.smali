.class final Landroidx/constraintlayout/compose/d2$h;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "MotionLayout.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/constraintlayout/compose/d2;->f(Landroidx/constraintlayout/compose/i2;Ljava/lang/String;Landroidx/compose/animation/core/n;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function0;IILandroidx/compose/runtime/e5;Landroidx/compose/ui/node/h2;Landroidx/constraintlayout/compose/c1;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;III)V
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
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Lkotlinx/coroutines/r0;",
        "",
        "<anonymous>",
        "(Lkotlinx/coroutines/r0;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.constraintlayout.compose.MotionLayoutKt$MotionLayoutCore$3$1"
    f = "MotionLayout.kt"
    i = {}
    l = {
        0x1db,
        0x1e5
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:I

.field final synthetic c:Lkotlinx/coroutines/channels/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/channels/p<",
            "Landroidx/constraintlayout/compose/a0;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic d:Landroidx/compose/animation/core/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/c<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Landroidx/compose/animation/core/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic f:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic g:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic h:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Landroidx/constraintlayout/compose/a0;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic i:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Landroidx/constraintlayout/compose/a0;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lkotlinx/coroutines/channels/p;Landroidx/compose/animation/core/c;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/e5;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/channels/p<",
            "Landroidx/constraintlayout/compose/a0;",
            ">;",
            "Landroidx/compose/animation/core/c<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/runtime/e5<",
            "Ljava/lang/Boolean;",
            ">;",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/constraintlayout/compose/a0;",
            ">;",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/constraintlayout/compose/a0;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/constraintlayout/compose/d2$h;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/d2$h;->c:Lkotlinx/coroutines/channels/p;

    .line 3
    iput-object p2, p0, Landroidx/constraintlayout/compose/d2$h;->d:Landroidx/compose/animation/core/c;

    .line 5
    iput-object p3, p0, Landroidx/constraintlayout/compose/d2$h;->e:Landroidx/compose/animation/core/n;

    .line 7
    iput-object p4, p0, Landroidx/constraintlayout/compose/d2$h;->f:Lkotlin/jvm/functions/Function0;

    .line 9
    iput-object p5, p0, Landroidx/constraintlayout/compose/d2$h;->g:Landroidx/compose/runtime/e5;

    .line 11
    iput-object p6, p0, Landroidx/constraintlayout/compose/d2$h;->h:Landroidx/compose/runtime/e5;

    .line 13
    iput-object p7, p0, Landroidx/constraintlayout/compose/d2$h;->i:Landroidx/compose/runtime/e5;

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
    new-instance v0, Landroidx/constraintlayout/compose/d2$h;

    .line 3
    iget-object v1, p0, Landroidx/constraintlayout/compose/d2$h;->c:Lkotlinx/coroutines/channels/p;

    .line 5
    iget-object v2, p0, Landroidx/constraintlayout/compose/d2$h;->d:Landroidx/compose/animation/core/c;

    .line 7
    iget-object v3, p0, Landroidx/constraintlayout/compose/d2$h;->e:Landroidx/compose/animation/core/n;

    .line 9
    iget-object v4, p0, Landroidx/constraintlayout/compose/d2$h;->f:Lkotlin/jvm/functions/Function0;

    .line 11
    iget-object v5, p0, Landroidx/constraintlayout/compose/d2$h;->g:Landroidx/compose/runtime/e5;

    .line 13
    iget-object v6, p0, Landroidx/constraintlayout/compose/d2$h;->h:Landroidx/compose/runtime/e5;

    .line 15
    iget-object v7, p0, Landroidx/constraintlayout/compose/d2$h;->i:Landroidx/compose/runtime/e5;

    .line 17
    move-object v8, p2

    .line 18
    invoke-direct/range {v0 .. v8}, Landroidx/constraintlayout/compose/d2$h;-><init>(Lkotlinx/coroutines/channels/p;Landroidx/compose/animation/core/c;Landroidx/compose/animation/core/n;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/e5;Lkotlin/coroutines/Continuation;)V

    .line 21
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
    invoke-virtual {p0, p1, p2}, Landroidx/constraintlayout/compose/d2$h;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    sget-object v8, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v0, p0, Landroidx/constraintlayout/compose/d2$h;->b:I

    .line 5
    const/4 v9, 0x2

    .line 6
    const/4 v10, 0x1

    .line 7
    if-eqz v0, :cond_3

    .line 9
    if-eq v0, v10, :cond_1

    .line 11
    if-ne v0, v9, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/constraintlayout/compose/d2$h;->a:Ljava/lang/Object;

    .line 15
    check-cast v0, Lkotlinx/coroutines/channels/r;

    .line 17
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 20
    goto/16 :goto_7

    .line 22
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 24
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 26
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    throw v0

    .line 30
    :cond_1
    iget-object v0, p0, Landroidx/constraintlayout/compose/d2$h;->a:Ljava/lang/Object;

    .line 32
    check-cast v0, Lkotlinx/coroutines/channels/r;

    .line 34
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 37
    move-object v1, p1

    .line 38
    :cond_2
    move-object v11, v0

    .line 39
    goto :goto_1

    .line 40
    :cond_3
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 43
    iget-object v0, p0, Landroidx/constraintlayout/compose/d2$h;->c:Lkotlinx/coroutines/channels/p;

    .line 45
    invoke-interface {v0}, Lkotlinx/coroutines/channels/l0;->iterator()Lkotlinx/coroutines/channels/r;

    .line 48
    move-result-object v0

    .line 49
    :cond_4
    :goto_0
    iput-object v0, p0, Landroidx/constraintlayout/compose/d2$h;->a:Ljava/lang/Object;

    .line 51
    iput v10, p0, Landroidx/constraintlayout/compose/d2$h;->b:I

    .line 53
    invoke-interface {v0, p0}, Lkotlinx/coroutines/channels/r;->c(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 56
    move-result-object v1

    .line 57
    if-ne v1, v8, :cond_2

    .line 59
    goto/16 :goto_6

    .line 61
    :goto_1
    check-cast v1, Ljava/lang/Boolean;

    .line 63
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_b

    .line 69
    invoke-interface {v11}, Lkotlinx/coroutines/channels/r;->next()Ljava/lang/Object;

    .line 72
    move-result-object v0

    .line 73
    check-cast v0, Landroidx/constraintlayout/compose/a0;

    .line 75
    iget-object v1, p0, Landroidx/constraintlayout/compose/d2$h;->c:Lkotlinx/coroutines/channels/p;

    .line 77
    invoke-interface {v1}, Lkotlinx/coroutines/channels/l0;->B()Ljava/lang/Object;

    .line 80
    move-result-object v1

    .line 81
    invoke-static {v1}, Lkotlinx/coroutines/channels/t;->h(Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    move-result-object v1

    .line 85
    check-cast v1, Landroidx/constraintlayout/compose/a0;

    .line 87
    if-nez v1, :cond_5

    .line 89
    goto :goto_2

    .line 90
    :cond_5
    move-object v0, v1

    .line 91
    :goto_2
    iget-object v1, p0, Landroidx/constraintlayout/compose/d2$h;->g:Landroidx/compose/runtime/e5;

    .line 93
    invoke-static {v1}, Landroidx/constraintlayout/compose/d2;->r(Landroidx/compose/runtime/e5;)Z

    .line 96
    move-result v1

    .line 97
    if-eqz v1, :cond_6

    .line 99
    const/high16 v1, 0x3f800000    # 1.0f

    .line 101
    goto :goto_3

    .line 102
    :cond_6
    const/4 v1, 0x0

    .line 103
    :goto_3
    iget-object v2, p0, Landroidx/constraintlayout/compose/d2$h;->g:Landroidx/compose/runtime/e5;

    .line 105
    invoke-static {v2}, Landroidx/constraintlayout/compose/d2;->r(Landroidx/compose/runtime/e5;)Z

    .line 108
    move-result v2

    .line 109
    if-eqz v2, :cond_7

    .line 111
    iget-object v2, p0, Landroidx/constraintlayout/compose/d2$h;->h:Landroidx/compose/runtime/e5;

    .line 113
    invoke-interface {v2}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 116
    move-result-object v2

    .line 117
    check-cast v2, Landroidx/constraintlayout/compose/a0;

    .line 119
    goto :goto_4

    .line 120
    :cond_7
    iget-object v2, p0, Landroidx/constraintlayout/compose/d2$h;->i:Landroidx/compose/runtime/e5;

    .line 122
    invoke-interface {v2}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 125
    move-result-object v2

    .line 126
    check-cast v2, Landroidx/constraintlayout/compose/a0;

    .line 128
    :goto_4
    invoke-static {v0, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 131
    move-result v2

    .line 132
    if-nez v2, :cond_a

    .line 134
    iget-object v2, p0, Landroidx/constraintlayout/compose/d2$h;->g:Landroidx/compose/runtime/e5;

    .line 136
    invoke-static {v2}, Landroidx/constraintlayout/compose/d2;->r(Landroidx/compose/runtime/e5;)Z

    .line 139
    move-result v2

    .line 140
    if-eqz v2, :cond_8

    .line 142
    iget-object v2, p0, Landroidx/constraintlayout/compose/d2$h;->i:Landroidx/compose/runtime/e5;

    .line 144
    invoke-interface {v2, v0}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 147
    goto :goto_5

    .line 148
    :cond_8
    iget-object v2, p0, Landroidx/constraintlayout/compose/d2$h;->h:Landroidx/compose/runtime/e5;

    .line 150
    invoke-interface {v2, v0}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 153
    :goto_5
    iget-object v0, p0, Landroidx/constraintlayout/compose/d2$h;->d:Landroidx/compose/animation/core/c;

    .line 155
    new-instance v2, Ljava/lang/Float;

    .line 157
    invoke-direct {v2, v1}, Ljava/lang/Float;-><init>(F)V

    .line 160
    move-object v1, v2

    .line 161
    iget-object v2, p0, Landroidx/constraintlayout/compose/d2$h;->e:Landroidx/compose/animation/core/n;

    .line 163
    iput-object v11, p0, Landroidx/constraintlayout/compose/d2$h;->a:Ljava/lang/Object;

    .line 165
    iput v9, p0, Landroidx/constraintlayout/compose/d2$h;->b:I

    .line 167
    const/16 v6, 0xc

    .line 169
    const/4 v7, 0x0

    .line 170
    const/4 v3, 0x0

    .line 171
    const/4 v4, 0x0

    .line 172
    move-object v5, p0

    .line 173
    invoke-static/range {v0 .. v7}, Landroidx/compose/animation/core/c;->i(Landroidx/compose/animation/core/c;Ljava/lang/Object;Landroidx/compose/animation/core/n;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 176
    move-result-object v0

    .line 177
    if-ne v0, v8, :cond_9

    .line 179
    :goto_6
    return-object v8

    .line 180
    :cond_9
    move-object v0, v11

    .line 181
    :goto_7
    iget-object v1, p0, Landroidx/constraintlayout/compose/d2$h;->g:Landroidx/compose/runtime/e5;

    .line 183
    invoke-static {v1}, Landroidx/constraintlayout/compose/d2;->r(Landroidx/compose/runtime/e5;)Z

    .line 186
    move-result v2

    .line 187
    xor-int/2addr v2, v10

    .line 188
    invoke-static {v1, v2}, Landroidx/constraintlayout/compose/d2;->s(Landroidx/compose/runtime/e5;Z)V

    .line 191
    iget-object v1, p0, Landroidx/constraintlayout/compose/d2$h;->f:Lkotlin/jvm/functions/Function0;

    .line 193
    if-eqz v1, :cond_4

    .line 195
    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 198
    goto/16 :goto_0

    .line 200
    :cond_a
    move-object v0, v11

    .line 201
    goto/16 :goto_0

    .line 203
    :cond_b
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 205
    return-object v0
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
    invoke-virtual {p0, p1, p2}, Landroidx/constraintlayout/compose/d2$h;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/constraintlayout/compose/d2$h;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/compose/d2$h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
