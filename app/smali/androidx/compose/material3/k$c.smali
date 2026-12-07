.class final Landroidx/compose/material3/k$c;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "TimePicker.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/k;->C(FLandroidx/compose/animation/core/n;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
        "Ljava/lang/Object;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0006\n\u0000\n\u0002\u0010\u0000\u0010\u0000\u001a\u00020\u0001H\n"
    }
    d2 = {
        "<anonymous>",
        ""
    }
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.material3.AnalogTimePickerState$rotateTo$2"
    f = "TimePicker.kt"
    i = {}
    l = {
        0x337,
        0x33a
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/material3/k;

.field final synthetic c:F

.field final synthetic d:Z

.field final synthetic e:Landroidx/compose/animation/core/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/material3/k;FZLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/k;",
            "FZ",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/material3/k$c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/k$c;->b:Landroidx/compose/material3/k;

    .line 3
    iput p2, p0, Landroidx/compose/material3/k$c;->c:F

    .line 5
    iput-boolean p3, p0, Landroidx/compose/material3/k$c;->d:Z

    .line 7
    iput-object p4, p0, Landroidx/compose/material3/k$c;->e:Landroidx/compose/animation/core/n;

    .line 9
    const/4 p1, 0x1

    .line 10
    invoke-direct {p0, p1, p5}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    return-void
.end method


# virtual methods
.method public final create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 6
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
    new-instance v0, Landroidx/compose/material3/k$c;

    .line 3
    iget-object v1, p0, Landroidx/compose/material3/k$c;->b:Landroidx/compose/material3/k;

    .line 5
    iget v2, p0, Landroidx/compose/material3/k$c;->c:F

    .line 7
    iget-boolean v3, p0, Landroidx/compose/material3/k$c;->d:Z

    .line 9
    iget-object v4, p0, Landroidx/compose/material3/k$c;->e:Landroidx/compose/animation/core/n;

    .line 11
    move-object v5, p1

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material3/k$c;-><init>(Landroidx/compose/material3/k;FZLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)V

    .line 15
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlin/coroutines/Continuation;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/material3/k$c;->j(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/material3/k$c;->a:I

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
    return-object p1

    .line 17
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 19
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 24
    throw p1

    .line 25
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 28
    goto/16 :goto_2

    .line 30
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 33
    iget-object p1, p0, Landroidx/compose/material3/k$c;->b:Landroidx/compose/material3/k;

    .line 35
    invoke-virtual {p1}, Landroidx/compose/material3/k;->e()I

    .line 38
    move-result p1

    .line 39
    sget-object v1, Landroidx/compose/material3/h80;->b:Landroidx/compose/material3/h80$a;

    .line 41
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 44
    invoke-static {}, Landroidx/compose/material3/h80;->a()I

    .line 47
    move-result v1

    .line 48
    if-ne p1, v1, :cond_4

    .line 50
    iget-object p1, p0, Landroidx/compose/material3/k$c;->b:Landroidx/compose/material3/k;

    .line 52
    iget v1, p0, Landroidx/compose/material3/k$c;->c:F

    .line 54
    invoke-static {p1, v1}, Landroidx/compose/material3/k;->p(Landroidx/compose/material3/k;F)I

    .line 57
    move-result v1

    .line 58
    const/16 v4, 0xc

    .line 60
    rem-int/2addr v1, v4

    .line 61
    int-to-float v1, v1

    .line 62
    const v5, 0x3f060a92

    .line 65
    mul-float/2addr v1, v5

    .line 66
    invoke-static {p1, v1}, Landroidx/compose/material3/k;->n(Landroidx/compose/material3/k;F)V

    .line 69
    iget-object p1, p0, Landroidx/compose/material3/k$c;->b:Landroidx/compose/material3/k;

    .line 71
    invoke-virtual {p1}, Landroidx/compose/material3/k;->w()Landroidx/compose/material3/i80;

    .line 74
    move-result-object p1

    .line 75
    iget-object v1, p0, Landroidx/compose/material3/k$c;->b:Landroidx/compose/material3/k;

    .line 77
    invoke-static {v1}, Landroidx/compose/material3/k;->k(Landroidx/compose/material3/k;)F

    .line 80
    move-result v5

    .line 81
    invoke-static {v1, v5}, Landroidx/compose/material3/k;->p(Landroidx/compose/material3/k;F)I

    .line 84
    move-result v1

    .line 85
    rem-int/2addr v1, v4

    .line 86
    iget-object v5, p0, Landroidx/compose/material3/k$c;->b:Landroidx/compose/material3/k;

    .line 88
    invoke-static {v5}, Landroidx/compose/material3/t70;->N1(Landroidx/compose/material3/i80;)Z

    .line 91
    move-result v5

    .line 92
    if-eqz v5, :cond_3

    .line 94
    goto :goto_0

    .line 95
    :cond_3
    const/4 v4, 0x0

    .line 96
    :goto_0
    add-int/2addr v1, v4

    .line 97
    invoke-interface {p1, v1}, Landroidx/compose/material3/i80;->f(I)V

    .line 100
    goto :goto_1

    .line 101
    :cond_4
    iget-object p1, p0, Landroidx/compose/material3/k$c;->b:Landroidx/compose/material3/k;

    .line 103
    iget v1, p0, Landroidx/compose/material3/k$c;->c:F

    .line 105
    invoke-static {p1, v1}, Landroidx/compose/material3/k;->q(Landroidx/compose/material3/k;F)I

    .line 108
    move-result v1

    .line 109
    int-to-float v1, v1

    .line 110
    const v4, 0x3dd67750

    .line 113
    mul-float/2addr v1, v4

    .line 114
    invoke-static {p1, v1}, Landroidx/compose/material3/k;->o(Landroidx/compose/material3/k;F)V

    .line 117
    iget-object p1, p0, Landroidx/compose/material3/k$c;->b:Landroidx/compose/material3/k;

    .line 119
    invoke-virtual {p1}, Landroidx/compose/material3/k;->w()Landroidx/compose/material3/i80;

    .line 122
    move-result-object p1

    .line 123
    iget-object v1, p0, Landroidx/compose/material3/k$c;->b:Landroidx/compose/material3/k;

    .line 125
    invoke-static {v1}, Landroidx/compose/material3/k;->l(Landroidx/compose/material3/k;)F

    .line 128
    move-result v4

    .line 129
    invoke-static {v1, v4}, Landroidx/compose/material3/k;->q(Landroidx/compose/material3/k;F)I

    .line 132
    move-result v1

    .line 133
    invoke-interface {p1, v1}, Landroidx/compose/material3/i80;->g(I)V

    .line 136
    :goto_1
    iget-boolean p1, p0, Landroidx/compose/material3/k$c;->d:Z

    .line 138
    if-nez p1, :cond_6

    .line 140
    iget-object p1, p0, Landroidx/compose/material3/k$c;->b:Landroidx/compose/material3/k;

    .line 142
    invoke-static {p1}, Landroidx/compose/material3/k;->j(Landroidx/compose/material3/k;)Landroidx/compose/animation/core/c;

    .line 145
    move-result-object p1

    .line 146
    iget-object v1, p0, Landroidx/compose/material3/k$c;->b:Landroidx/compose/material3/k;

    .line 148
    iget v2, p0, Landroidx/compose/material3/k$c;->c:F

    .line 150
    invoke-static {v1, v2}, Landroidx/compose/material3/k;->m(Landroidx/compose/material3/k;F)F

    .line 153
    move-result v1

    .line 154
    new-instance v2, Ljava/lang/Float;

    .line 156
    invoke-direct {v2, v1}, Ljava/lang/Float;-><init>(F)V

    .line 159
    iput v3, p0, Landroidx/compose/material3/k$c;->a:I

    .line 161
    invoke-virtual {p1, v2, p0}, Landroidx/compose/animation/core/c;->C(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 164
    move-result-object p1

    .line 165
    if-ne p1, v0, :cond_5

    .line 167
    goto :goto_3

    .line 168
    :cond_5
    :goto_2
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 170
    return-object p1

    .line 171
    :cond_6
    iget-object p1, p0, Landroidx/compose/material3/k$c;->b:Landroidx/compose/material3/k;

    .line 173
    iget v1, p0, Landroidx/compose/material3/k$c;->c:F

    .line 175
    invoke-static {p1, v1}, Landroidx/compose/material3/k;->m(Landroidx/compose/material3/k;F)F

    .line 178
    move-result v1

    .line 179
    invoke-static {p1, v1}, Landroidx/compose/material3/k;->a(Landroidx/compose/material3/k;F)F

    .line 182
    move-result p1

    .line 183
    iget-object v1, p0, Landroidx/compose/material3/k$c;->b:Landroidx/compose/material3/k;

    .line 185
    invoke-static {v1}, Landroidx/compose/material3/k;->j(Landroidx/compose/material3/k;)Landroidx/compose/animation/core/c;

    .line 188
    move-result-object v3

    .line 189
    new-instance v4, Ljava/lang/Float;

    .line 191
    invoke-direct {v4, p1}, Ljava/lang/Float;-><init>(F)V

    .line 194
    iget-object v5, p0, Landroidx/compose/material3/k$c;->e:Landroidx/compose/animation/core/n;

    .line 196
    iput v2, p0, Landroidx/compose/material3/k$c;->a:I

    .line 198
    const/4 v6, 0x0

    .line 199
    const/4 v7, 0x0

    .line 200
    const/16 v9, 0xc

    .line 202
    const/4 v10, 0x0

    .line 203
    move-object v8, p0

    .line 204
    invoke-static/range {v3 .. v10}, Landroidx/compose/animation/core/c;->i(Landroidx/compose/animation/core/c;Ljava/lang/Object;Landroidx/compose/animation/core/n;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 207
    move-result-object p1

    .line 208
    if-ne p1, v0, :cond_7

    .line 210
    :goto_3
    return-object v0

    .line 211
    :cond_7
    return-object p1
.end method

.method public final j(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/coroutines/Continuation<",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/compose/material3/k$c;->create(Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/material3/k$c;

    .line 7
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, v0}, Landroidx/compose/material3/k$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
