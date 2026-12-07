.class final Landroidx/compose/foundation/text/a6$b;
.super Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;
.source "LongPressTextDragObserver.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/a6;->m(Landroidx/compose/ui/input/pointer/n0;Landroidx/compose/foundation/text/r6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/compose/ui/input/pointer/c;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lkotlin/Unit;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLongPressTextDragObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongPressTextDragObserver.kt\nandroidx/compose/foundation/text/LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,96:1\n103#2:97\n35#2,5:98\n104#2:103\n*S KotlinDebug\n*F\n+ 1 LongPressTextDragObserver.kt\nandroidx/compose/foundation/text/LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2\n*L\n82#1:97\n82#1:98,5\n82#1:103\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroidx/compose/ui/input/pointer/c;",
        "",
        "<anonymous>",
        "(Landroidx/compose/ui/input/pointer/c;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.foundation.text.LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2"
    f = "LongPressTextDragObserver.kt"
    i = {
        0x0,
        0x1,
        0x1
    }
    l = {
        0x4d,
        0x51
    }
    m = "invokeSuspend"
    n = {
        "$this$awaitEachGesture",
        "$this$awaitEachGesture",
        "down"
    }
    s = {
        "L$0",
        "L$0",
        "L$1"
    }
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nLongPressTextDragObserver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LongPressTextDragObserver.kt\nandroidx/compose/foundation/text/LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,96:1\n103#2:97\n35#2,5:98\n104#2:103\n*S KotlinDebug\n*F\n+ 1 LongPressTextDragObserver.kt\nandroidx/compose/foundation/text/LongPressTextDragObserverKt$detectPreDragGesturesWithObserver$2\n*L\n82#1:97\n82#1:98,5\n82#1:103\n*E\n"
    }
.end annotation


# instance fields
.field b:Ljava/lang/Object;

.field c:I

.field private synthetic d:Ljava/lang/Object;

.field final synthetic e:Landroidx/compose/foundation/text/r6;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/r6;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/r6;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/text/a6$b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/a6$b;->e:Landroidx/compose/foundation/text/r6;

    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 2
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
    new-instance v0, Landroidx/compose/foundation/text/a6$b;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/text/a6$b;->e:Landroidx/compose/foundation/text/r6;

    .line 5
    invoke-direct {v0, v1, p2}, Landroidx/compose/foundation/text/a6$b;-><init>(Landroidx/compose/foundation/text/r6;Lkotlin/coroutines/Continuation;)V

    .line 8
    iput-object p1, v0, Landroidx/compose/foundation/text/a6$b;->d:Ljava/lang/Object;

    .line 10
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/ui/input/pointer/c;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/a6$b;->j(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/text/a6$b;->c:I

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
    iget-object v1, p0, Landroidx/compose/foundation/text/a6$b;->b:Ljava/lang/Object;

    .line 15
    check-cast v1, Landroidx/compose/ui/input/pointer/f0;

    .line 17
    iget-object v4, p0, Landroidx/compose/foundation/text/a6$b;->d:Ljava/lang/Object;

    .line 19
    check-cast v4, Landroidx/compose/ui/input/pointer/c;

    .line 21
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 24
    move-object v7, p0

    .line 25
    goto :goto_3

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
    iget-object v1, p0, Landroidx/compose/foundation/text/a6$b;->d:Ljava/lang/Object;

    .line 36
    check-cast v1, Landroidx/compose/ui/input/pointer/c;

    .line 38
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 41
    move-object v7, p0

    .line 42
    goto :goto_0

    .line 43
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 46
    iget-object p1, p0, Landroidx/compose/foundation/text/a6$b;->d:Ljava/lang/Object;

    .line 48
    move-object v4, p1

    .line 49
    check-cast v4, Landroidx/compose/ui/input/pointer/c;

    .line 51
    iput-object v4, p0, Landroidx/compose/foundation/text/a6$b;->d:Ljava/lang/Object;

    .line 53
    iput v3, p0, Landroidx/compose/foundation/text/a6$b;->c:I

    .line 55
    const/4 v5, 0x0

    .line 56
    const/4 v6, 0x0

    .line 57
    const/4 v8, 0x2

    .line 58
    const/4 v9, 0x0

    .line 59
    move-object v7, p0

    .line 60
    invoke-static/range {v4 .. v9}, Landroidx/compose/foundation/gestures/j5;->f(Landroidx/compose/ui/input/pointer/c;ZLandroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 63
    move-result-object p1

    .line 64
    if-ne p1, v0, :cond_3

    .line 66
    goto :goto_2

    .line 67
    :cond_3
    move-object v1, v4

    .line 68
    :goto_0
    check-cast p1, Landroidx/compose/ui/input/pointer/f0;

    .line 70
    iget-object v4, v7, Landroidx/compose/foundation/text/a6$b;->e:Landroidx/compose/foundation/text/r6;

    .line 72
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 75
    move-result-wide v5

    .line 76
    invoke-interface {v4, v5, v6}, Landroidx/compose/foundation/text/r6;->a(J)V

    .line 79
    move-object v4, v1

    .line 80
    move-object v1, p1

    .line 81
    :goto_1
    iput-object v4, v7, Landroidx/compose/foundation/text/a6$b;->d:Ljava/lang/Object;

    .line 83
    iput-object v1, v7, Landroidx/compose/foundation/text/a6$b;->b:Ljava/lang/Object;

    .line 85
    iput v2, v7, Landroidx/compose/foundation/text/a6$b;->c:I

    .line 87
    const/4 p1, 0x0

    .line 88
    invoke-static {v4, p1, p0, v3, p1}, Landroidx/compose/ui/input/pointer/c;->x1(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 91
    move-result-object p1

    .line 92
    if-ne p1, v0, :cond_4

    .line 94
    :goto_2
    return-object v0

    .line 95
    :cond_4
    :goto_3
    check-cast p1, Landroidx/compose/ui/input/pointer/s;

    .line 97
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 100
    move-result-object p1

    .line 101
    move-object v5, p1

    .line 102
    check-cast v5, Ljava/util/Collection;

    .line 104
    invoke-interface {v5}, Ljava/util/Collection;->size()I

    .line 107
    move-result v5

    .line 108
    const/4 v6, 0x0

    .line 109
    :goto_4
    if-ge v6, v5, :cond_6

    .line 111
    invoke-interface {p1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 114
    move-result-object v8

    .line 115
    check-cast v8, Landroidx/compose/ui/input/pointer/f0;

    .line 117
    invoke-virtual {v8}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 120
    move-result-wide v9

    .line 121
    invoke-virtual {v1}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 124
    move-result-wide v11

    .line 125
    invoke-static {v9, v10, v11, v12}, Landroidx/compose/ui/input/pointer/e0;->d(JJ)Z

    .line 128
    move-result v9

    .line 129
    if-eqz v9, :cond_5

    .line 131
    invoke-virtual {v8}, Landroidx/compose/ui/input/pointer/f0;->z()Z

    .line 134
    move-result v8

    .line 135
    if-eqz v8, :cond_5

    .line 137
    goto :goto_1

    .line 138
    :cond_5
    add-int/lit8 v6, v6, 0x1

    .line 140
    goto :goto_4

    .line 141
    :cond_6
    iget-object p1, v7, Landroidx/compose/foundation/text/a6$b;->e:Landroidx/compose/foundation/text/r6;

    .line 143
    invoke-interface {p1}, Landroidx/compose/foundation/text/r6;->d()V

    .line 146
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 148
    return-object p1
.end method

.method public final j(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/input/pointer/c;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/a6$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/text/a6$b;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/a6$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
