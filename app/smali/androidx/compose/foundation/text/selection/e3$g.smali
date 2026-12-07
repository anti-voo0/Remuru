.class final Landroidx/compose/foundation/text/selection/e3$g;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "SelectionManager.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/selection/e3;->j1()V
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
    c = "androidx.compose.foundation.text.selection.SelectionManager$suggestSelectionForLongPressOrDoubleClick$2"
    f = "SelectionManager.kt"
    i = {}
    l = {
        0x1c7
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/foundation/text/selection/e3;

.field final synthetic c:Lkotlin/jvm/internal/Ref$ObjectRef;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Ljava/lang/CharSequence;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic d:Lkotlin/jvm/internal/Ref$ObjectRef;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Landroidx/compose/ui/text/t4;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Lkotlin/jvm/internal/Ref$LongRef;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/selection/e3;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$LongRef;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/selection/e3;",
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Ljava/lang/CharSequence;",
            ">;",
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Landroidx/compose/ui/text/t4;",
            ">;",
            "Lkotlin/jvm/internal/Ref$LongRef;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/text/selection/e3$g;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/e3$g;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/selection/e3$g;->c:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/text/selection/e3$g;->d:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 7
    iput-object p4, p0, Landroidx/compose/foundation/text/selection/e3$g;->e:Lkotlin/jvm/internal/Ref$LongRef;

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
    new-instance v0, Landroidx/compose/foundation/text/selection/e3$g;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/e3$g;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/selection/e3$g;->c:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/text/selection/e3$g;->d:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/text/selection/e3$g;->e:Lkotlin/jvm/internal/Ref$LongRef;

    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/text/selection/e3$g;-><init>(Landroidx/compose/foundation/text/selection/e3;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/internal/Ref$LongRef;Lkotlin/coroutines/Continuation;)V

    .line 15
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/selection/e3$g;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/compose/foundation/text/selection/e3$g;->a:I

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x1

    .line 7
    if-eqz v1, :cond_1

    .line 9
    if-ne v1, v3, :cond_0

    .line 11
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 17
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    throw p1

    .line 23
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 26
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/e3$g;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 28
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/e3;->i0()Landroidx/compose/foundation/text/selection/b0;

    .line 31
    move-result-object p1

    .line 32
    if-eqz p1, :cond_3

    .line 34
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/e3$g;->c:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 36
    iget-object v1, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 38
    check-cast v1, Ljava/lang/CharSequence;

    .line 40
    iget-object v4, p0, Landroidx/compose/foundation/text/selection/e3$g;->d:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 42
    iget-object v4, v4, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 44
    check-cast v4, Landroidx/compose/ui/text/t4;

    .line 46
    invoke-virtual {v4}, Landroidx/compose/ui/text/t4;->r()J

    .line 49
    move-result-wide v4

    .line 50
    iput v3, p0, Landroidx/compose/foundation/text/selection/e3$g;->a:I

    .line 52
    invoke-interface {p1, v1, v4, v5, p0}, Landroidx/compose/foundation/text/selection/b0;->c(Ljava/lang/CharSequence;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 55
    move-result-object p1

    .line 56
    if-ne p1, v0, :cond_2

    .line 58
    return-object v0

    .line 59
    :cond_2
    :goto_0
    check-cast p1, Landroidx/compose/ui/text/t4;

    .line 61
    goto :goto_1

    .line 62
    :cond_3
    move-object p1, v2

    .line 63
    :goto_1
    if-eqz p1, :cond_5

    .line 65
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3$g;->d:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 67
    iget-object v0, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 69
    invoke-virtual {p1, v0}, Landroidx/compose/ui/text/t4;->equals(Ljava/lang/Object;)Z

    .line 72
    move-result v0

    .line 73
    if-nez v0, :cond_5

    .line 75
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3$g;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 77
    invoke-static {v0}, Landroidx/compose/foundation/text/selection/e3;->C(Landroidx/compose/foundation/text/selection/e3;)Landroidx/compose/foundation/text/selection/b4;

    .line 80
    move-result-object v0

    .line 81
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/b4;->y()Landroidx/collection/e1;

    .line 84
    move-result-object v0

    .line 85
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/e3$g;->e:Lkotlin/jvm/internal/Ref$LongRef;

    .line 87
    iget-wide v3, v1, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 89
    invoke-virtual {v0, v3, v4}, Landroidx/collection/e1;->n(J)Ljava/lang/Object;

    .line 92
    move-result-object v0

    .line 93
    check-cast v0, Landroidx/compose/foundation/text/selection/t0;

    .line 95
    if-eqz v0, :cond_5

    .line 97
    invoke-interface {v0}, Landroidx/compose/foundation/text/selection/t0;->b()Landroidx/compose/ui/text/f;

    .line 100
    move-result-object v1

    .line 101
    iget-object v3, p0, Landroidx/compose/foundation/text/selection/e3$g;->c:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 103
    iget-object v3, v3, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 105
    if-ne v1, v3, :cond_5

    .line 107
    invoke-interface {v0}, Landroidx/compose/foundation/text/selection/t0;->g()Landroidx/compose/ui/text/m4;

    .line 110
    move-result-object v0

    .line 111
    if-nez v0, :cond_4

    .line 113
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 115
    return-object p1

    .line 116
    :cond_4
    new-instance v3, Landroidx/compose/foundation/text/selection/w0;

    .line 118
    new-instance v4, Landroidx/compose/foundation/text/selection/w0$a;

    .line 120
    invoke-virtual {p1}, Landroidx/compose/ui/text/t4;->r()J

    .line 123
    move-result-wide v5

    .line 124
    const/16 v1, 0x20

    .line 126
    shr-long/2addr v5, v1

    .line 127
    long-to-int v5, v5

    .line 128
    invoke-static {v0, v5}, Landroidx/compose/foundation/text/selection/e2;->a(Landroidx/compose/ui/text/m4;I)Landroidx/compose/ui/text/style/k;

    .line 131
    move-result-object v5

    .line 132
    invoke-virtual {p1}, Landroidx/compose/ui/text/t4;->r()J

    .line 135
    move-result-wide v6

    .line 136
    shr-long/2addr v6, v1

    .line 137
    long-to-int v1, v6

    .line 138
    iget-object v6, p0, Landroidx/compose/foundation/text/selection/e3$g;->e:Lkotlin/jvm/internal/Ref$LongRef;

    .line 140
    iget-wide v6, v6, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 142
    invoke-direct {v4, v5, v1, v6, v7}, Landroidx/compose/foundation/text/selection/w0$a;-><init>(Landroidx/compose/ui/text/style/k;IJ)V

    .line 145
    new-instance v5, Landroidx/compose/foundation/text/selection/w0$a;

    .line 147
    invoke-virtual {p1}, Landroidx/compose/ui/text/t4;->r()J

    .line 150
    move-result-wide v6

    .line 151
    const-wide v8, 0xffffffffL

    .line 156
    and-long/2addr v6, v8

    .line 157
    long-to-int v1, v6

    .line 158
    invoke-static {v0, v1}, Landroidx/compose/foundation/text/selection/e2;->a(Landroidx/compose/ui/text/m4;I)Landroidx/compose/ui/text/style/k;

    .line 161
    move-result-object v0

    .line 162
    invoke-virtual {p1}, Landroidx/compose/ui/text/t4;->r()J

    .line 165
    move-result-wide v6

    .line 166
    and-long/2addr v6, v8

    .line 167
    long-to-int p1, v6

    .line 168
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/e3$g;->e:Lkotlin/jvm/internal/Ref$LongRef;

    .line 170
    iget-wide v6, v1, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 172
    invoke-direct {v5, v0, p1, v6, v7}, Landroidx/compose/foundation/text/selection/w0$a;-><init>(Landroidx/compose/ui/text/style/k;IJ)V

    .line 175
    const/4 v8, 0x0

    .line 176
    const/4 v6, 0x0

    .line 177
    const/4 v7, 0x4

    .line 178
    invoke-direct/range {v3 .. v8}, Landroidx/compose/foundation/text/selection/w0;-><init>(Landroidx/compose/foundation/text/selection/w0$a;Landroidx/compose/foundation/text/selection/w0$a;ZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 181
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/e3$g;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 183
    invoke-static {p1}, Landroidx/compose/foundation/text/selection/e3;->C(Landroidx/compose/foundation/text/selection/e3;)Landroidx/compose/foundation/text/selection/b4;

    .line 186
    move-result-object p1

    .line 187
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/e3$g;->e:Lkotlin/jvm/internal/Ref$LongRef;

    .line 189
    iget-wide v0, v0, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 191
    invoke-static {v0, v1, v3}, Landroidx/collection/f1;->k(JLjava/lang/Object;)Landroidx/collection/h2;

    .line 194
    move-result-object v0

    .line 195
    invoke-virtual {p1, v0}, Landroidx/compose/foundation/text/selection/b4;->J(Landroidx/collection/e1;)V

    .line 198
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/e3$g;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 200
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/e3;->h0()Lkotlin/jvm/functions/Function1;

    .line 203
    move-result-object p1

    .line 204
    invoke-interface {p1, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 207
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/e3$g;->b:Landroidx/compose/foundation/text/selection/e3;

    .line 209
    invoke-virtual {p1, v2}, Landroidx/compose/foundation/text/selection/e3;->a1(Landroidx/compose/foundation/text/selection/f2;)V

    .line 212
    :cond_5
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 214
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/selection/e3$g;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/text/selection/e3$g;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/selection/e3$g;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
