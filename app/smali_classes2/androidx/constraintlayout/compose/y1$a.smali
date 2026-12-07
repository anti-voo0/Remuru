.class final Landroidx/constraintlayout/compose/y1$a;
.super Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;
.source "MotionDragHandler.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/constraintlayout/compose/y1;->b(Landroidx/compose/ui/input/pointer/n0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroidx/compose/ui/input/pointer/c;",
        "",
        "<anonymous>",
        "(Landroidx/compose/ui/input/pointer/c;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.constraintlayout.compose.MotionDragHandlerKt$detectDragGesturesWhenNeeded$2"
    f = "MotionDragHandler.kt"
    i = {
        0x0,
        0x1,
        0x1,
        0x1
    }
    l = {
        0xa6,
        0xae,
        0xb7
    }
    m = "invokeSuspend"
    n = {
        "$this$awaitEachGesture",
        "$this$awaitEachGesture",
        "down",
        "overSlop"
    }
    s = {
        "L$0",
        "L$0",
        "L$1",
        "L$2"
    }
.end annotation


# instance fields
.field b:Ljava/lang/Object;

.field c:Ljava/lang/Object;

.field d:I

.field private synthetic e:Ljava/lang/Object;

.field final synthetic f:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lo0/g;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic g:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Lo0/g;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic h:Lkotlin/jvm/functions/Function2;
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

.field final synthetic i:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic j:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lo0/g;",
            "Ljava/lang/Boolean;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lo0/g;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/ui/input/pointer/f0;",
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
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/constraintlayout/compose/y1$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/compose/y1$a;->f:Lkotlin/jvm/functions/Function1;

    .line 3
    iput-object p2, p0, Landroidx/constraintlayout/compose/y1$a;->g:Lkotlin/jvm/functions/Function1;

    .line 5
    iput-object p3, p0, Landroidx/constraintlayout/compose/y1$a;->h:Lkotlin/jvm/functions/Function2;

    .line 7
    iput-object p4, p0, Landroidx/constraintlayout/compose/y1$a;->i:Lkotlin/jvm/functions/Function0;

    .line 9
    iput-object p5, p0, Landroidx/constraintlayout/compose/y1$a;->j:Lkotlin/jvm/functions/Function0;

    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p6}, Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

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
    new-instance v0, Landroidx/constraintlayout/compose/y1$a;

    .line 3
    iget-object v1, p0, Landroidx/constraintlayout/compose/y1$a;->f:Lkotlin/jvm/functions/Function1;

    .line 5
    iget-object v2, p0, Landroidx/constraintlayout/compose/y1$a;->g:Lkotlin/jvm/functions/Function1;

    .line 7
    iget-object v3, p0, Landroidx/constraintlayout/compose/y1$a;->h:Lkotlin/jvm/functions/Function2;

    .line 9
    iget-object v4, p0, Landroidx/constraintlayout/compose/y1$a;->i:Lkotlin/jvm/functions/Function0;

    .line 11
    iget-object v5, p0, Landroidx/constraintlayout/compose/y1$a;->j:Lkotlin/jvm/functions/Function0;

    .line 13
    move-object v6, p2

    .line 14
    invoke-direct/range {v0 .. v6}, Landroidx/constraintlayout/compose/y1$a;-><init>(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)V

    .line 17
    iput-object p1, v0, Landroidx/constraintlayout/compose/y1$a;->e:Ljava/lang/Object;

    .line 19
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
    invoke-virtual {p0, p1, p2}, Landroidx/constraintlayout/compose/y1$a;->j(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/constraintlayout/compose/y1$a;->d:I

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
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 19
    move-object v8, p0

    .line 20
    goto/16 :goto_3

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
    iget-object v1, p0, Landroidx/constraintlayout/compose/y1$a;->c:Ljava/lang/Object;

    .line 32
    check-cast v1, Lkotlin/jvm/internal/Ref$LongRef;

    .line 34
    iget-object v4, p0, Landroidx/constraintlayout/compose/y1$a;->b:Ljava/lang/Object;

    .line 36
    check-cast v4, Landroidx/compose/ui/input/pointer/f0;

    .line 38
    iget-object v5, p0, Landroidx/constraintlayout/compose/y1$a;->e:Ljava/lang/Object;

    .line 40
    check-cast v5, Landroidx/compose/ui/input/pointer/c;

    .line 42
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 45
    move-object v8, p0

    .line 46
    goto/16 :goto_1

    .line 48
    :cond_2
    iget-object v1, p0, Landroidx/constraintlayout/compose/y1$a;->e:Ljava/lang/Object;

    .line 50
    check-cast v1, Landroidx/compose/ui/input/pointer/c;

    .line 52
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 55
    move-object v8, p0

    .line 56
    goto :goto_0

    .line 57
    :cond_3
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 60
    iget-object p1, p0, Landroidx/constraintlayout/compose/y1$a;->e:Ljava/lang/Object;

    .line 62
    move-object v5, p1

    .line 63
    check-cast v5, Landroidx/compose/ui/input/pointer/c;

    .line 65
    iput-object v5, p0, Landroidx/constraintlayout/compose/y1$a;->e:Ljava/lang/Object;

    .line 67
    iput v4, p0, Landroidx/constraintlayout/compose/y1$a;->d:I

    .line 69
    const/4 v6, 0x1

    .line 70
    const/4 v7, 0x0

    .line 71
    const/4 v9, 0x2

    .line 72
    const/4 v10, 0x0

    .line 73
    move-object v8, p0

    .line 74
    invoke-static/range {v5 .. v10}, Landroidx/compose/foundation/gestures/j5;->f(Landroidx/compose/ui/input/pointer/c;ZLandroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 77
    move-result-object p1

    .line 78
    if-ne p1, v0, :cond_4

    .line 80
    goto/16 :goto_2

    .line 82
    :cond_4
    move-object v1, v5

    .line 83
    :goto_0
    check-cast p1, Landroidx/compose/ui/input/pointer/f0;

    .line 85
    iget-object v4, v8, Landroidx/constraintlayout/compose/y1$a;->f:Lkotlin/jvm/functions/Function1;

    .line 87
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 90
    move-result-wide v5

    .line 91
    invoke-static {v5, v6}, Lo0/g;->d(J)Lo0/g;

    .line 94
    move-result-object v5

    .line 95
    invoke-interface {v4, v5}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 98
    move-result-object v4

    .line 99
    check-cast v4, Ljava/lang/Boolean;

    .line 101
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    .line 104
    move-result v4

    .line 105
    if-nez v4, :cond_5

    .line 107
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 109
    return-object p1

    .line 110
    :cond_5
    new-instance v4, Lkotlin/jvm/internal/Ref$LongRef;

    .line 112
    invoke-direct {v4}, Lkotlin/jvm/internal/Ref$LongRef;-><init>()V

    .line 115
    sget-object v5, Lo0/g;->b:Lo0/g$a;

    .line 117
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 120
    invoke-static {}, Lo0/g;->c()J

    .line 123
    move-result-wide v5

    .line 124
    iput-wide v5, v4, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 126
    move-object v5, v1

    .line 127
    move-object v1, v4

    .line 128
    move-object v4, p1

    .line 129
    :cond_6
    invoke-virtual {v4}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 132
    move-result-wide v6

    .line 133
    new-instance p1, Landroidx/constraintlayout/compose/y1$a$a;

    .line 135
    invoke-direct {p1, v1}, Landroidx/constraintlayout/compose/y1$a$a;-><init>(Lkotlin/jvm/internal/Ref$LongRef;)V

    .line 138
    iput-object v5, v8, Landroidx/constraintlayout/compose/y1$a;->e:Ljava/lang/Object;

    .line 140
    iput-object v4, v8, Landroidx/constraintlayout/compose/y1$a;->b:Ljava/lang/Object;

    .line 142
    iput-object v1, v8, Landroidx/constraintlayout/compose/y1$a;->c:Ljava/lang/Object;

    .line 144
    iput v3, v8, Landroidx/constraintlayout/compose/y1$a;->d:I

    .line 146
    invoke-static {v5, v6, v7, p1, p0}, Landroidx/compose/foundation/gestures/x1;->F(Landroidx/compose/ui/input/pointer/c;JLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 149
    move-result-object p1

    .line 150
    if-ne p1, v0, :cond_7

    .line 152
    goto :goto_2

    .line 153
    :cond_7
    :goto_1
    check-cast p1, Landroidx/compose/ui/input/pointer/f0;

    .line 155
    if-eqz p1, :cond_8

    .line 157
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->J()Z

    .line 160
    move-result v6

    .line 161
    if-eqz v6, :cond_6

    .line 163
    :cond_8
    if-eqz p1, :cond_b

    .line 165
    iget-object v3, v8, Landroidx/constraintlayout/compose/y1$a;->g:Lkotlin/jvm/functions/Function1;

    .line 167
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 170
    move-result-wide v6

    .line 171
    invoke-static {v6, v7}, Lo0/g;->d(J)Lo0/g;

    .line 174
    move-result-object v4

    .line 175
    invoke-interface {v3, v4}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 178
    iget-object v3, v8, Landroidx/constraintlayout/compose/y1$a;->h:Lkotlin/jvm/functions/Function2;

    .line 180
    iget-wide v6, v1, Lkotlin/jvm/internal/Ref$LongRef;->a:J

    .line 182
    invoke-static {v6, v7}, Lo0/g;->d(J)Lo0/g;

    .line 185
    move-result-object v1

    .line 186
    invoke-interface {v3, p1, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 189
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->u()J

    .line 192
    move-result-wide v3

    .line 193
    new-instance p1, Landroidx/constraintlayout/compose/y1$a$b;

    .line 195
    iget-object v1, v8, Landroidx/constraintlayout/compose/y1$a;->h:Lkotlin/jvm/functions/Function2;

    .line 197
    invoke-direct {p1, v1}, Landroidx/constraintlayout/compose/y1$a$b;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 200
    const/4 v1, 0x0

    .line 201
    iput-object v1, v8, Landroidx/constraintlayout/compose/y1$a;->e:Ljava/lang/Object;

    .line 203
    iput-object v1, v8, Landroidx/constraintlayout/compose/y1$a;->b:Ljava/lang/Object;

    .line 205
    iput-object v1, v8, Landroidx/constraintlayout/compose/y1$a;->c:Ljava/lang/Object;

    .line 207
    iput v2, v8, Landroidx/constraintlayout/compose/y1$a;->d:I

    .line 209
    invoke-static {v5, v3, v4, p1, p0}, Landroidx/compose/foundation/gestures/x1;->o0(Landroidx/compose/ui/input/pointer/c;JLkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 212
    move-result-object p1

    .line 213
    if-ne p1, v0, :cond_9

    .line 215
    :goto_2
    return-object v0

    .line 216
    :cond_9
    :goto_3
    check-cast p1, Ljava/lang/Boolean;

    .line 218
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 221
    move-result p1

    .line 222
    if-nez p1, :cond_a

    .line 224
    iget-object p1, v8, Landroidx/constraintlayout/compose/y1$a;->i:Lkotlin/jvm/functions/Function0;

    .line 226
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 229
    goto :goto_4

    .line 230
    :cond_a
    iget-object p1, v8, Landroidx/constraintlayout/compose/y1$a;->j:Lkotlin/jvm/functions/Function0;

    .line 232
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 235
    :cond_b
    :goto_4
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 237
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
    invoke-virtual {p0, p1, p2}, Landroidx/constraintlayout/compose/y1$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/constraintlayout/compose/y1$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/constraintlayout/compose/y1$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
