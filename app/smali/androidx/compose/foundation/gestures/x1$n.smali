.class final Landroidx/compose/foundation/gestures/x1$n;
.super Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;
.source "DragGestureDetector.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/x1;->X(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    value = "SMAP\nDragGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGesturesAfterLongPress$5\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,1156:1\n35#2,5:1157\n*S KotlinDebug\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGesturesAfterLongPress$5\n*L\n396#1:1157,5\n*E\n"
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
    c = "androidx.compose.foundation.gestures.DragGestureDetectorKt$detectDragGesturesAfterLongPress$5"
    f = "DragGestureDetector.kt"
    i = {
        0x0,
        0x1,
        0x2
    }
    l = {
        0x180,
        0x181,
        0x186
    }
    m = "invokeSuspend"
    n = {
        "$this$awaitEachGesture",
        "$this$awaitEachGesture",
        "$this$awaitEachGesture"
    }
    s = {
        "L$0",
        "L$0",
        "L$0"
    }
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nDragGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGesturesAfterLongPress$5\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,1156:1\n35#2,5:1157\n*S KotlinDebug\n*F\n+ 1 DragGestureDetector.kt\nandroidx/compose/foundation/gestures/DragGestureDetectorKt$detectDragGesturesAfterLongPress$5\n*L\n396#1:1157,5\n*E\n"
    }
.end annotation


# instance fields
.field b:I

.field private synthetic c:Ljava/lang/Object;

.field final synthetic d:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lo0/g;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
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

.field final synthetic g:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/compose/ui/input/pointer/f0;",
            "Lo0/g;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lo0/g;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/input/pointer/f0;",
            "-",
            "Lo0/g;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/x1$n;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/x1$n;->d:Lkotlin/jvm/functions/Function1;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/gestures/x1$n;->e:Lkotlin/jvm/functions/Function0;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/gestures/x1$n;->f:Lkotlin/jvm/functions/Function0;

    .line 7
    iput-object p4, p0, Landroidx/compose/foundation/gestures/x1$n;->g:Lkotlin/jvm/functions/Function2;

    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 13
    return-void
.end method

.method public static synthetic j(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/input/pointer/f0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/gestures/x1$n;->n(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/input/pointer/f0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final n(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/input/pointer/f0;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/ui/input/pointer/t;->k(Landroidx/compose/ui/input/pointer/f0;)J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Lo0/g;->d(J)Lo0/g;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {p0, p1, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 15
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 17
    return-object p0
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
    new-instance v0, Landroidx/compose/foundation/gestures/x1$n;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/x1$n;->d:Lkotlin/jvm/functions/Function1;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/gestures/x1$n;->e:Lkotlin/jvm/functions/Function0;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/gestures/x1$n;->f:Lkotlin/jvm/functions/Function0;

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/gestures/x1$n;->g:Lkotlin/jvm/functions/Function2;

    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/gestures/x1$n;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)V

    .line 15
    iput-object p1, v0, Landroidx/compose/foundation/gestures/x1$n;->c:Ljava/lang/Object;

    .line 17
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/x1$n;->l(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/gestures/x1$n;->b:I

    .line 5
    const/4 v2, 0x3

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    if-eqz v1, :cond_3

    .line 10
    if-eq v1, v4, :cond_2

    .line 12
    if-eq v1, v3, :cond_1

    .line 14
    if-ne v1, v2, :cond_0

    .line 16
    iget-object v0, p0, Landroidx/compose/foundation/gestures/x1$n;->c:Ljava/lang/Object;

    .line 18
    check-cast v0, Landroidx/compose/ui/input/pointer/c;

    .line 20
    :try_start_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_0

    .line 23
    move-object v8, p0

    .line 24
    goto/16 :goto_3

    .line 26
    :catch_0
    move-exception v0

    .line 27
    move-object p1, v0

    .line 28
    move-object v8, p0

    .line 29
    goto/16 :goto_8

    .line 31
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 33
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 35
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 38
    throw p1

    .line 39
    :cond_1
    iget-object v1, p0, Landroidx/compose/foundation/gestures/x1$n;->c:Ljava/lang/Object;

    .line 41
    check-cast v1, Landroidx/compose/ui/input/pointer/c;

    .line 43
    :try_start_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_0

    .line 46
    move-object v8, p0

    .line 47
    goto :goto_1

    .line 48
    :cond_2
    iget-object v1, p0, Landroidx/compose/foundation/gestures/x1$n;->c:Ljava/lang/Object;

    .line 50
    check-cast v1, Landroidx/compose/ui/input/pointer/c;

    .line 52
    :try_start_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0

    .line 55
    move-object v8, p0

    .line 56
    goto :goto_0

    .line 57
    :cond_3
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 60
    iget-object p1, p0, Landroidx/compose/foundation/gestures/x1$n;->c:Ljava/lang/Object;

    .line 62
    move-object v5, p1

    .line 63
    check-cast v5, Landroidx/compose/ui/input/pointer/c;

    .line 65
    :try_start_3
    iput-object v5, p0, Landroidx/compose/foundation/gestures/x1$n;->c:Ljava/lang/Object;

    .line 67
    iput v4, p0, Landroidx/compose/foundation/gestures/x1$n;->b:I
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_2

    .line 69
    const/4 v6, 0x0

    .line 70
    const/4 v7, 0x0

    .line 71
    const/4 v9, 0x2

    .line 72
    const/4 v10, 0x0

    .line 73
    move-object v8, p0

    .line 74
    :try_start_4
    invoke-static/range {v5 .. v10}, Landroidx/compose/foundation/gestures/j5;->f(Landroidx/compose/ui/input/pointer/c;ZLandroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 77
    move-result-object p1

    .line 78
    if-ne p1, v0, :cond_4

    .line 80
    goto :goto_2

    .line 81
    :cond_4
    move-object v1, v5

    .line 82
    :goto_0
    check-cast p1, Landroidx/compose/ui/input/pointer/f0;

    .line 84
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 87
    move-result-wide v4

    .line 88
    iput-object v1, v8, Landroidx/compose/foundation/gestures/x1$n;->c:Ljava/lang/Object;

    .line 90
    iput v3, v8, Landroidx/compose/foundation/gestures/x1$n;->b:I

    .line 92
    invoke-static {v1, v4, v5, p0}, Landroidx/compose/foundation/gestures/x1;->B(Landroidx/compose/ui/input/pointer/c;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 95
    move-result-object p1

    .line 96
    if-ne p1, v0, :cond_5

    .line 98
    goto :goto_2

    .line 99
    :cond_5
    :goto_1
    check-cast p1, Landroidx/compose/ui/input/pointer/f0;

    .line 101
    if-eqz p1, :cond_a

    .line 103
    iget-object v3, v8, Landroidx/compose/foundation/gestures/x1$n;->d:Lkotlin/jvm/functions/Function1;

    .line 105
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 108
    move-result-wide v4

    .line 109
    invoke-static {v4, v5}, Lo0/g;->d(J)Lo0/g;

    .line 112
    move-result-object v4

    .line 113
    invoke-interface {v3, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 116
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 119
    move-result-wide v3

    .line 120
    iget-object p1, v8, Landroidx/compose/foundation/gestures/x1$n;->g:Lkotlin/jvm/functions/Function2;

    .line 122
    new-instance v5, Landroidx/compose/foundation/gestures/y1;

    .line 124
    invoke-direct {v5, p1}, Landroidx/compose/foundation/gestures/y1;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 127
    iput-object v1, v8, Landroidx/compose/foundation/gestures/x1$n;->c:Ljava/lang/Object;

    .line 129
    iput v2, v8, Landroidx/compose/foundation/gestures/x1$n;->b:I

    .line 131
    invoke-static {v1, v3, v4, v5, p0}, Landroidx/compose/foundation/gestures/x1;->o0(Landroidx/compose/ui/input/pointer/c;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 134
    move-result-object p1

    .line 135
    if-ne p1, v0, :cond_6

    .line 137
    :goto_2
    return-object v0

    .line 138
    :cond_6
    move-object v0, v1

    .line 139
    :goto_3
    check-cast p1, Ljava/lang/Boolean;

    .line 141
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 144
    move-result p1

    .line 145
    if-eqz p1, :cond_9

    .line 147
    invoke-interface {v0}, Landroidx/compose/ui/input/pointer/c;->Z8()Landroidx/compose/ui/input/pointer/s;

    .line 150
    move-result-object p1

    .line 151
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/s;->e()Ljava/util/List;

    .line 154
    move-result-object p1

    .line 155
    move-object v0, p1

    .line 156
    check-cast v0, Ljava/util/Collection;

    .line 158
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 161
    move-result v0

    .line 162
    const/4 v1, 0x0

    .line 163
    :goto_4
    if-ge v1, v0, :cond_8

    .line 165
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 168
    move-result-object v2

    .line 169
    check-cast v2, Landroidx/compose/ui/input/pointer/f0;

    .line 171
    invoke-static {v2}, Landroidx/compose/ui/input/pointer/t;->d(Landroidx/compose/ui/input/pointer/f0;)Z

    .line 174
    move-result v3

    .line 175
    if-eqz v3, :cond_7

    .line 177
    invoke-virtual {v2}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 180
    goto :goto_6

    .line 181
    :catch_1
    move-exception v0

    .line 182
    :goto_5
    move-object p1, v0

    .line 183
    goto :goto_8

    .line 184
    :cond_7
    :goto_6
    add-int/lit8 v1, v1, 0x1

    .line 186
    goto :goto_4

    .line 187
    :cond_8
    iget-object p1, v8, Landroidx/compose/foundation/gestures/x1$n;->e:Lkotlin/jvm/functions/Function0;

    .line 189
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 192
    goto :goto_7

    .line 193
    :cond_9
    iget-object p1, v8, Landroidx/compose/foundation/gestures/x1$n;->f:Lkotlin/jvm/functions/Function0;

    .line 195
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;
    :try_end_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4 .. :try_end_4} :catch_1

    .line 198
    :cond_a
    :goto_7
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 200
    return-object p1

    .line 201
    :catch_2
    move-exception v0

    .line 202
    move-object v8, p0

    .line 203
    goto :goto_5

    .line 204
    :goto_8
    iget-object v0, v8, Landroidx/compose/foundation/gestures/x1$n;->f:Lkotlin/jvm/functions/Function0;

    .line 206
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 209
    throw p1
.end method

.method public final l(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/x1$n;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/gestures/x1$n;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/gestures/x1$n;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
