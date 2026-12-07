.class final Landroidx/compose/foundation/text/selection/s4$h;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "TextFieldSelectionManager.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/selection/s4;->E0(Landroidx/compose/ui/text/t4;)V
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
    c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$maybeSuggestSelection$1"
    f = "TextFieldSelectionManager.kt"
    i = {}
    l = {
        0x23b
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/foundation/text/selection/b0;

.field final synthetic c:Ljava/lang/String;

.field final synthetic d:J

.field final synthetic e:Landroidx/compose/ui/text/t4;

.field final synthetic f:Landroidx/compose/foundation/text/selection/s4;

.field final synthetic g:Landroidx/compose/ui/text/input/m0;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/selection/b0;Ljava/lang/String;JLandroidx/compose/ui/text/t4;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/m0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/selection/b0;",
            "Ljava/lang/String;",
            "J",
            "Landroidx/compose/ui/text/t4;",
            "Landroidx/compose/foundation/text/selection/s4;",
            "Landroidx/compose/ui/text/input/m0;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/text/selection/s4$h;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4$h;->b:Landroidx/compose/foundation/text/selection/b0;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/text/selection/s4$h;->c:Ljava/lang/String;

    .line 5
    iput-wide p3, p0, Landroidx/compose/foundation/text/selection/s4$h;->d:J

    .line 7
    iput-object p5, p0, Landroidx/compose/foundation/text/selection/s4$h;->e:Landroidx/compose/ui/text/t4;

    .line 9
    iput-object p6, p0, Landroidx/compose/foundation/text/selection/s4$h;->f:Landroidx/compose/foundation/text/selection/s4;

    .line 11
    iput-object p7, p0, Landroidx/compose/foundation/text/selection/s4$h;->g:Landroidx/compose/ui/text/input/m0;

    .line 13
    const/4 p1, 0x2

    .line 14
    invoke-direct {p0, p1, p8}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 17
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
    new-instance v0, Landroidx/compose/foundation/text/selection/s4$h;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/s4$h;->b:Landroidx/compose/foundation/text/selection/b0;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/text/selection/s4$h;->c:Ljava/lang/String;

    .line 7
    iget-wide v3, p0, Landroidx/compose/foundation/text/selection/s4$h;->d:J

    .line 9
    iget-object v5, p0, Landroidx/compose/foundation/text/selection/s4$h;->e:Landroidx/compose/ui/text/t4;

    .line 11
    iget-object v6, p0, Landroidx/compose/foundation/text/selection/s4$h;->f:Landroidx/compose/foundation/text/selection/s4;

    .line 13
    iget-object v7, p0, Landroidx/compose/foundation/text/selection/s4$h;->g:Landroidx/compose/ui/text/input/m0;

    .line 15
    move-object v8, p2

    .line 16
    invoke-direct/range {v0 .. v8}, Landroidx/compose/foundation/text/selection/s4$h;-><init>(Landroidx/compose/foundation/text/selection/b0;Ljava/lang/String;JLandroidx/compose/ui/text/t4;Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/input/m0;Lkotlin/coroutines/Continuation;)V

    .line 19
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/selection/s4$h;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/selection/s4$h;->a:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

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
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 25
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$h;->b:Landroidx/compose/foundation/text/selection/b0;

    .line 27
    iget-object v1, p0, Landroidx/compose/foundation/text/selection/s4$h;->c:Ljava/lang/String;

    .line 29
    iget-wide v3, p0, Landroidx/compose/foundation/text/selection/s4$h;->d:J

    .line 31
    iput v2, p0, Landroidx/compose/foundation/text/selection/s4$h;->a:I

    .line 33
    invoke-interface {p1, v1, v3, v4, p0}, Landroidx/compose/foundation/text/selection/b0;->c(Ljava/lang/CharSequence;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 36
    move-result-object p1

    .line 37
    if-ne p1, v0, :cond_2

    .line 39
    return-object v0

    .line 40
    :cond_2
    :goto_0
    check-cast p1, Landroidx/compose/ui/text/t4;

    .line 42
    if-eqz p1, :cond_4

    .line 44
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$h;->g:Landroidx/compose/ui/text/input/m0;

    .line 46
    invoke-virtual {p1}, Landroidx/compose/ui/text/t4;->r()J

    .line 49
    move-result-wide v1

    .line 50
    const/16 p1, 0x20

    .line 52
    shr-long v3, v1, p1

    .line 54
    long-to-int p1, v3

    .line 55
    invoke-interface {v0, p1}, Landroidx/compose/ui/text/input/m0;->a(I)I

    .line 58
    move-result p1

    .line 59
    const-wide v3, 0xffffffffL

    .line 64
    and-long/2addr v1, v3

    .line 65
    long-to-int v1, v1

    .line 66
    invoke-interface {v0, v1}, Landroidx/compose/ui/text/input/m0;->a(I)I

    .line 69
    move-result v0

    .line 70
    invoke-static {p1, v0}, Landroidx/compose/ui/text/u4;->b(II)J

    .line 73
    move-result-wide v0

    .line 74
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$h;->e:Landroidx/compose/ui/text/t4;

    .line 76
    invoke-static {v0, v1, p1}, Landroidx/compose/ui/text/t4;->f(JLjava/lang/Object;)Z

    .line 79
    move-result p1

    .line 80
    if-nez p1, :cond_3

    .line 82
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$h;->f:Landroidx/compose/foundation/text/selection/s4;

    .line 84
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 87
    move-result-object p1

    .line 88
    invoke-virtual {p1}, Landroidx/compose/ui/text/input/y0;->m()Ljava/lang/String;

    .line 91
    move-result-object p1

    .line 92
    iget-object v2, p0, Landroidx/compose/foundation/text/selection/s4$h;->c:Ljava/lang/String;

    .line 94
    invoke-static {p1, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 97
    move-result p1

    .line 98
    if-eqz p1, :cond_3

    .line 100
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$h;->g:Landroidx/compose/ui/text/input/m0;

    .line 102
    iget-object v2, p0, Landroidx/compose/foundation/text/selection/s4$h;->f:Landroidx/compose/foundation/text/selection/s4;

    .line 104
    invoke-virtual {v2}, Landroidx/compose/foundation/text/selection/s4;->h0()Landroidx/compose/ui/text/input/m0;

    .line 107
    move-result-object v2

    .line 108
    if-ne p1, v2, :cond_3

    .line 110
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$h;->f:Landroidx/compose/foundation/text/selection/s4;

    .line 112
    invoke-virtual {p1}, Landroidx/compose/foundation/text/selection/s4;->i0()Lkotlin/jvm/functions/Function1;

    .line 115
    move-result-object p1

    .line 116
    iget-object v2, p0, Landroidx/compose/foundation/text/selection/s4$h;->f:Landroidx/compose/foundation/text/selection/s4;

    .line 118
    invoke-virtual {v2}, Landroidx/compose/foundation/text/selection/s4;->v0()Landroidx/compose/ui/text/input/y0;

    .line 121
    move-result-object v3

    .line 122
    invoke-virtual {v3}, Landroidx/compose/ui/text/input/y0;->j()Landroidx/compose/ui/text/f;

    .line 125
    move-result-object v3

    .line 126
    invoke-static {v2, v3, v0, v1}, Landroidx/compose/foundation/text/selection/s4;->d(Landroidx/compose/foundation/text/selection/s4;Landroidx/compose/ui/text/f;J)Landroidx/compose/ui/text/input/y0;

    .line 129
    move-result-object v2

    .line 130
    invoke-interface {p1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$h;->f:Landroidx/compose/foundation/text/selection/s4;

    .line 135
    invoke-static {v0, v1}, Landroidx/compose/ui/text/t4;->b(J)Landroidx/compose/ui/text/t4;

    .line 138
    move-result-object v0

    .line 139
    invoke-virtual {p1, v0}, Landroidx/compose/foundation/text/selection/s4;->V0(Landroidx/compose/ui/text/t4;)V

    .line 142
    :cond_3
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 144
    return-object p1

    .line 145
    :cond_4
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 147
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/selection/s4$h;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/text/selection/s4$h;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/selection/s4$h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
