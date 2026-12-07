.class final Landroidx/compose/foundation/gestures/q5$c;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "TrackpadScrollingLogic.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/q5;->w(Landroidx/compose/foundation/gestures/g5;Landroidx/compose/foundation/gestures/q5$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/foundation/gestures/m3;",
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
        "Landroidx/compose/foundation/gestures/m3;",
        "",
        "<anonymous>",
        "(Landroidx/compose/foundation/gestures/m3;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.foundation.gestures.TrackpadScrollingLogic$dispatchTrackpadScroll$3"
    f = "TrackpadScrollingLogic.kt"
    i = {
        0x0
    }
    l = {
        0xb2
    }
    m = "invokeSuspend"
    n = {
        "$this$userScroll"
    }
    s = {
        "L$0"
    }
    v = 0x1
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:I

.field private synthetic c:Ljava/lang/Object;

.field final synthetic d:Landroidx/compose/foundation/gestures/q5;

.field final synthetic e:Landroidx/compose/foundation/gestures/g5;

.field final synthetic f:Lkotlin/jvm/internal/Ref$ObjectRef;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Landroidx/compose/foundation/gestures/q5$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/compose/foundation/gestures/q5;Landroidx/compose/foundation/gestures/g5;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/q5;",
            "Landroidx/compose/foundation/gestures/g5;",
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Landroidx/compose/foundation/gestures/q5$a;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/q5$c;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/q5$c;->d:Landroidx/compose/foundation/gestures/q5;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/gestures/q5$c;->e:Landroidx/compose/foundation/gestures/g5;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/gestures/q5$c;->f:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    return-void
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
    new-instance v0, Landroidx/compose/foundation/gestures/q5$c;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/q5$c;->d:Landroidx/compose/foundation/gestures/q5;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/gestures/q5$c;->e:Landroidx/compose/foundation/gestures/g5;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/gestures/q5$c;->f:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 9
    invoke-direct {v0, v1, v2, v3, p2}, Landroidx/compose/foundation/gestures/q5$c;-><init>(Landroidx/compose/foundation/gestures/q5;Landroidx/compose/foundation/gestures/g5;Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/coroutines/Continuation;)V

    .line 12
    iput-object p1, v0, Landroidx/compose/foundation/gestures/q5$c;->c:Ljava/lang/Object;

    .line 14
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/foundation/gestures/m3;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/q5$c;->j(Landroidx/compose/foundation/gestures/m3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/compose/foundation/gestures/q5$c;->b:I

    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 8
    if-ne v1, v2, :cond_0

    .line 10
    iget-object v1, p0, Landroidx/compose/foundation/gestures/q5$c;->a:Ljava/lang/Object;

    .line 12
    check-cast v1, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 14
    iget-object v3, p0, Landroidx/compose/foundation/gestures/q5$c;->c:Ljava/lang/Object;

    .line 16
    check-cast v3, Landroidx/compose/foundation/gestures/m3;

    .line 18
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 21
    goto :goto_1

    .line 22
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 24
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 26
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    throw p1

    .line 30
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 33
    iget-object p1, p0, Landroidx/compose/foundation/gestures/q5$c;->c:Ljava/lang/Object;

    .line 35
    check-cast p1, Landroidx/compose/foundation/gestures/m3;

    .line 37
    iget-object v1, p0, Landroidx/compose/foundation/gestures/q5$c;->d:Landroidx/compose/foundation/gestures/q5;

    .line 39
    iget-object v3, p0, Landroidx/compose/foundation/gestures/q5$c;->e:Landroidx/compose/foundation/gestures/g5;

    .line 41
    iget-object v4, p0, Landroidx/compose/foundation/gestures/q5$c;->f:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 43
    iget-object v4, v4, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 45
    check-cast v4, Landroidx/compose/foundation/gestures/q5$a;

    .line 47
    invoke-virtual {v4}, Landroidx/compose/foundation/gestures/q5$a;->b()J

    .line 50
    move-result-wide v4

    .line 51
    invoke-virtual {v3, v4, v5}, Landroidx/compose/foundation/gestures/g5;->A(J)J

    .line 54
    move-result-wide v4

    .line 55
    invoke-virtual {v3, v4, v5}, Landroidx/compose/foundation/gestures/g5;->K(J)F

    .line 58
    move-result v3

    .line 59
    invoke-static {v1, p1, v3}, Landroidx/compose/foundation/gestures/q5;->o(Landroidx/compose/foundation/gestures/q5;Landroidx/compose/foundation/gestures/m3;F)F

    .line 62
    move-object v3, p1

    .line 63
    :goto_0
    iget-object p1, p0, Landroidx/compose/foundation/gestures/q5$c;->f:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 65
    iget-object p1, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 67
    check-cast p1, Landroidx/compose/foundation/gestures/q5$a;

    .line 69
    invoke-virtual {p1}, Landroidx/compose/foundation/gestures/q5$a;->c()Z

    .line 72
    move-result p1

    .line 73
    if-nez p1, :cond_4

    .line 75
    iget-object v1, p0, Landroidx/compose/foundation/gestures/q5$c;->f:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 77
    iget-object p1, p0, Landroidx/compose/foundation/gestures/q5$c;->d:Landroidx/compose/foundation/gestures/q5;

    .line 79
    invoke-static {p1}, Landroidx/compose/foundation/gestures/q5;->q(Landroidx/compose/foundation/gestures/q5;)Lkotlinx/coroutines/channels/p;

    .line 82
    move-result-object p1

    .line 83
    iput-object v3, p0, Landroidx/compose/foundation/gestures/q5$c;->c:Ljava/lang/Object;

    .line 85
    iput-object v1, p0, Landroidx/compose/foundation/gestures/q5$c;->a:Ljava/lang/Object;

    .line 87
    iput v2, p0, Landroidx/compose/foundation/gestures/q5$c;->b:I

    .line 89
    invoke-static {p1, p0}, Landroidx/compose/foundation/gestures/p3;->a(Lkotlinx/coroutines/channels/p;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 92
    move-result-object p1

    .line 93
    if-ne p1, v0, :cond_2

    .line 95
    return-object v0

    .line 96
    :cond_2
    :goto_1
    iput-object p1, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 98
    iget-object p1, p0, Landroidx/compose/foundation/gestures/q5$c;->d:Landroidx/compose/foundation/gestures/q5;

    .line 100
    iget-object v1, p0, Landroidx/compose/foundation/gestures/q5$c;->f:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 102
    iget-object v1, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 104
    check-cast v1, Landroidx/compose/foundation/gestures/q5$a;

    .line 106
    invoke-static {p1, v1}, Landroidx/compose/foundation/gestures/q5;->t(Landroidx/compose/foundation/gestures/q5;Landroidx/compose/foundation/gestures/q5$a;)V

    .line 109
    iget-object p1, p0, Landroidx/compose/foundation/gestures/q5$c;->d:Landroidx/compose/foundation/gestures/q5;

    .line 111
    invoke-static {p1}, Landroidx/compose/foundation/gestures/q5;->q(Landroidx/compose/foundation/gestures/q5;)Lkotlinx/coroutines/channels/p;

    .line 114
    move-result-object v1

    .line 115
    invoke-static {p1, v1}, Landroidx/compose/foundation/gestures/q5;->s(Landroidx/compose/foundation/gestures/q5;Lkotlinx/coroutines/channels/p;)Landroidx/compose/foundation/gestures/q5$a;

    .line 118
    move-result-object p1

    .line 119
    if-eqz p1, :cond_3

    .line 121
    iget-object v1, p0, Landroidx/compose/foundation/gestures/q5$c;->d:Landroidx/compose/foundation/gestures/q5;

    .line 123
    iget-object v4, p0, Landroidx/compose/foundation/gestures/q5$c;->f:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 125
    invoke-static {v1, p1}, Landroidx/compose/foundation/gestures/q5;->t(Landroidx/compose/foundation/gestures/q5;Landroidx/compose/foundation/gestures/q5$a;)V

    .line 128
    iget-object v1, v4, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 130
    check-cast v1, Landroidx/compose/foundation/gestures/q5$a;

    .line 132
    invoke-virtual {v1, p1}, Landroidx/compose/foundation/gestures/q5$a;->d(Landroidx/compose/foundation/gestures/q5$a;)Landroidx/compose/foundation/gestures/q5$a;

    .line 135
    move-result-object p1

    .line 136
    iput-object p1, v4, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 138
    :cond_3
    iget-object p1, p0, Landroidx/compose/foundation/gestures/q5$c;->d:Landroidx/compose/foundation/gestures/q5;

    .line 140
    iget-object v1, p0, Landroidx/compose/foundation/gestures/q5$c;->e:Landroidx/compose/foundation/gestures/g5;

    .line 142
    iget-object v4, p0, Landroidx/compose/foundation/gestures/q5$c;->f:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 144
    iget-object v4, v4, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 146
    check-cast v4, Landroidx/compose/foundation/gestures/q5$a;

    .line 148
    invoke-virtual {v4}, Landroidx/compose/foundation/gestures/q5$a;->b()J

    .line 151
    move-result-wide v4

    .line 152
    invoke-virtual {v1, v4, v5}, Landroidx/compose/foundation/gestures/g5;->A(J)J

    .line 155
    move-result-wide v4

    .line 156
    invoke-virtual {v1, v4, v5}, Landroidx/compose/foundation/gestures/g5;->K(J)F

    .line 159
    move-result v1

    .line 160
    invoke-static {p1, v3, v1}, Landroidx/compose/foundation/gestures/q5;->o(Landroidx/compose/foundation/gestures/q5;Landroidx/compose/foundation/gestures/m3;F)F

    .line 163
    goto :goto_0

    .line 164
    :cond_4
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 166
    return-object p1
.end method

.method public final j(Landroidx/compose/foundation/gestures/m3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/m3;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/q5$c;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/gestures/q5$c;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/gestures/q5$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
