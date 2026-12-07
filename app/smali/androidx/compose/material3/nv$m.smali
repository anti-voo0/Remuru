.class final Landroidx/compose/material3/nv$m;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "SearchBar.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/nv;->b0(Lkotlin/jvm/functions/Function2;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/g0;Landroidx/compose/ui/graphics/j5;Landroidx/compose/material3/tt;FFLandroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V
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
    c = "androidx.compose.material3.SearchBarKt$SearchBar$3$1"
    f = "SearchBar.kt"
    i = {}
    l = {
        0x22f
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
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic c:Z

.field final synthetic d:Landroidx/compose/runtime/b5;

.field final synthetic e:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Landroidx/activity/m;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic f:Landroidx/compose/runtime/e5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/e5<",
            "Landroidx/activity/m;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/animation/core/c;ZLandroidx/compose/runtime/b5;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/e5;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/c<",
            "Ljava/lang/Float;",
            "Landroidx/compose/animation/core/r;",
            ">;Z",
            "Landroidx/compose/runtime/b5;",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/activity/m;",
            ">;",
            "Landroidx/compose/runtime/e5<",
            "Landroidx/activity/m;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/material3/nv$m;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/nv$m;->b:Landroidx/compose/animation/core/c;

    .line 3
    iput-boolean p2, p0, Landroidx/compose/material3/nv$m;->c:Z

    .line 5
    iput-object p3, p0, Landroidx/compose/material3/nv$m;->d:Landroidx/compose/runtime/b5;

    .line 7
    iput-object p4, p0, Landroidx/compose/material3/nv$m;->e:Landroidx/compose/runtime/e5;

    .line 9
    iput-object p5, p0, Landroidx/compose/material3/nv$m;->f:Landroidx/compose/runtime/e5;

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
    new-instance v0, Landroidx/compose/material3/nv$m;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/nv$m;->b:Landroidx/compose/animation/core/c;

    .line 5
    iget-boolean v2, p0, Landroidx/compose/material3/nv$m;->c:Z

    .line 7
    iget-object v3, p0, Landroidx/compose/material3/nv$m;->d:Landroidx/compose/runtime/b5;

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/nv$m;->e:Landroidx/compose/runtime/e5;

    .line 11
    iget-object v5, p0, Landroidx/compose/material3/nv$m;->f:Landroidx/compose/runtime/e5;

    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Landroidx/compose/material3/nv$m;-><init>(Landroidx/compose/animation/core/c;ZLandroidx/compose/runtime/b5;Landroidx/compose/runtime/e5;Landroidx/compose/runtime/e5;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/nv$m;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/material3/nv$m;->a:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 13
    goto :goto_2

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
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 25
    iget-object p1, p0, Landroidx/compose/material3/nv$m;->b:Landroidx/compose/animation/core/c;

    .line 27
    invoke-virtual {p1}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 30
    move-result-object p1

    .line 31
    check-cast p1, Ljava/lang/Number;

    .line 33
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 36
    move-result p1

    .line 37
    const/4 v1, 0x0

    .line 38
    cmpl-float p1, p1, v1

    .line 40
    const/high16 v3, 0x3f800000    # 1.0f

    .line 42
    if-lez p1, :cond_2

    .line 44
    iget-object p1, p0, Landroidx/compose/material3/nv$m;->b:Landroidx/compose/animation/core/c;

    .line 46
    invoke-virtual {p1}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 49
    move-result-object p1

    .line 50
    check-cast p1, Ljava/lang/Number;

    .line 52
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 55
    move-result p1

    .line 56
    cmpg-float p1, p1, v3

    .line 58
    if-gez p1, :cond_2

    .line 60
    invoke-static {}, Landroidx/compose/material3/nv;->B0()Landroidx/compose/animation/core/z0;

    .line 63
    move-result-object p1

    .line 64
    :goto_0
    move-object v6, p1

    .line 65
    goto :goto_1

    .line 66
    :cond_2
    iget-boolean p1, p0, Landroidx/compose/material3/nv$m;->c:Z

    .line 68
    if-eqz p1, :cond_3

    .line 70
    invoke-static {}, Landroidx/compose/material3/nv;->z0()Landroidx/compose/animation/core/z0;

    .line 73
    move-result-object p1

    .line 74
    goto :goto_0

    .line 75
    :cond_3
    invoke-static {}, Landroidx/compose/material3/nv;->A0()Landroidx/compose/animation/core/z0;

    .line 78
    move-result-object p1

    .line 79
    goto :goto_0

    .line 80
    :goto_1
    iget-boolean p1, p0, Landroidx/compose/material3/nv$m;->c:Z

    .line 82
    if-eqz p1, :cond_4

    .line 84
    move v1, v3

    .line 85
    :cond_4
    iget-object p1, p0, Landroidx/compose/material3/nv$m;->b:Landroidx/compose/animation/core/c;

    .line 87
    invoke-virtual {p1}, Landroidx/compose/animation/core/c;->v()Ljava/lang/Object;

    .line 90
    move-result-object p1

    .line 91
    check-cast p1, Ljava/lang/Number;

    .line 93
    invoke-virtual {p1}, Ljava/lang/Number;->floatValue()F

    .line 96
    move-result p1

    .line 97
    cmpg-float p1, p1, v1

    .line 99
    if-nez p1, :cond_5

    .line 101
    :goto_2
    move-object v9, p0

    .line 102
    goto :goto_3

    .line 103
    :cond_5
    iget-object v4, p0, Landroidx/compose/material3/nv$m;->b:Landroidx/compose/animation/core/c;

    .line 105
    new-instance v5, Ljava/lang/Float;

    .line 107
    invoke-direct {v5, v1}, Ljava/lang/Float;-><init>(F)V

    .line 110
    iput v2, p0, Landroidx/compose/material3/nv$m;->a:I

    .line 112
    const/16 v10, 0xc

    .line 114
    const/4 v11, 0x0

    .line 115
    const/4 v7, 0x0

    .line 116
    const/4 v8, 0x0

    .line 117
    move-object v9, p0

    .line 118
    invoke-static/range {v4 .. v11}, Landroidx/compose/animation/core/c;->i(Landroidx/compose/animation/core/c;Ljava/lang/Object;Landroidx/compose/animation/core/n;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 121
    move-result-object p1

    .line 122
    if-ne p1, v0, :cond_6

    .line 124
    return-object v0

    .line 125
    :cond_6
    :goto_3
    iget-boolean p1, v9, Landroidx/compose/material3/nv$m;->c:Z

    .line 127
    if-nez p1, :cond_7

    .line 129
    iget-object p1, v9, Landroidx/compose/material3/nv$m;->d:Landroidx/compose/runtime/b5;

    .line 131
    const/high16 v0, 0x7fc00000    # Float.NaN

    .line 133
    invoke-interface {p1, v0}, Landroidx/compose/runtime/b5;->A(F)V

    .line 136
    iget-object p1, v9, Landroidx/compose/material3/nv$m;->e:Landroidx/compose/runtime/e5;

    .line 138
    const/4 v0, 0x0

    .line 139
    invoke-interface {p1, v0}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 142
    iget-object p1, v9, Landroidx/compose/material3/nv$m;->f:Landroidx/compose/runtime/e5;

    .line 144
    invoke-interface {p1, v0}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 147
    :cond_7
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 149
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/nv$m;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/material3/nv$m;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/material3/nv$m;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
