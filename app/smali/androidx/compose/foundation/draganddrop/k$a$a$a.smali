.class final Landroidx/compose/foundation/draganddrop/k$a$a$a;
.super Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;
.source "AndroidDragAndDropSource.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/draganddrop/k$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    c = "androidx.compose.foundation.draganddrop.DragAndDropSourceDefaults$DefaultStartDetector$1$1$1"
    f = "AndroidDragAndDropSource.android.kt"
    i = {
        0x0
    }
    l = {
        0x30,
        0x32,
        0x3e
    }
    m = "invokeSuspend"
    n = {
        "$this$awaitEachGesture"
    }
    s = {
        "L$0"
    }
    v = 0x1
.end annotation


# instance fields
.field b:I

.field private synthetic c:Ljava/lang/Object;

.field final synthetic d:Lkotlinx/coroutines/r0;

.field final synthetic e:Landroidx/compose/foundation/gestures/w3;

.field final synthetic f:Landroidx/compose/foundation/draganddrop/t;


# direct methods
.method constructor <init>(Lkotlinx/coroutines/r0;Landroidx/compose/foundation/gestures/w3;Landroidx/compose/foundation/draganddrop/t;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/r0;",
            "Landroidx/compose/foundation/gestures/w3;",
            "Landroidx/compose/foundation/draganddrop/t;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/draganddrop/k$a$a$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/draganddrop/k$a$a$a;->d:Lkotlinx/coroutines/r0;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/draganddrop/k$a$a$a;->e:Landroidx/compose/foundation/gestures/w3;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/draganddrop/k$a$a$a;->f:Landroidx/compose/foundation/draganddrop/t;

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    return-void
.end method

.method public static A(Landroidx/compose/ui/input/pointer/f0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method private static final C()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method

.method private static final D(Landroidx/compose/foundation/draganddrop/t;Landroidx/compose/ui/input/pointer/f0;Landroidx/compose/ui/input/pointer/f0;Lo0/g;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 4
    move-result-wide p1

    .line 5
    invoke-interface {p0, p1, p2}, Landroidx/compose/foundation/draganddrop/t;->J(J)V

    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    return-object p0
.end method

.method private static final E(Landroidx/compose/ui/input/pointer/f0;Lo0/g;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method private static final F()Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object v0
.end method

.method private static final U(Landroidx/compose/ui/input/pointer/f0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method private static final V(Landroidx/compose/foundation/draganddrop/t;Lo0/g;)Lkotlin/Unit;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Lo0/g;->B()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-interface {p0, v0, v1}, Landroidx/compose/foundation/draganddrop/t;->J(J)V

    .line 8
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 10
    return-object p0
.end method

.method public static j()Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object v0
.end method

.method public static synthetic l(Landroidx/compose/foundation/draganddrop/t;Lo0/g;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/draganddrop/k$a$a$a;->V(Landroidx/compose/foundation/draganddrop/t;Lo0/g;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic n(Landroidx/compose/foundation/draganddrop/t;Landroidx/compose/ui/input/pointer/f0;Landroidx/compose/ui/input/pointer/f0;Lo0/g;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/foundation/draganddrop/k$a$a$a;->D(Landroidx/compose/foundation/draganddrop/t;Landroidx/compose/ui/input/pointer/f0;Landroidx/compose/ui/input/pointer/f0;Lo0/g;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static q(Landroidx/compose/ui/input/pointer/f0;Lo0/g;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object p0
.end method

.method public static synthetic z()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    return v0
.end method


# virtual methods
.method public final B(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/draganddrop/k$a$a$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/draganddrop/k$a$a$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/draganddrop/k$a$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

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
    new-instance v0, Landroidx/compose/foundation/draganddrop/k$a$a$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/draganddrop/k$a$a$a;->d:Lkotlinx/coroutines/r0;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/draganddrop/k$a$a$a;->e:Landroidx/compose/foundation/gestures/w3;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/draganddrop/k$a$a$a;->f:Landroidx/compose/foundation/draganddrop/t;

    .line 9
    invoke-direct {v0, v1, v2, v3, p2}, Landroidx/compose/foundation/draganddrop/k$a$a$a;-><init>(Lkotlinx/coroutines/r0;Landroidx/compose/foundation/gestures/w3;Landroidx/compose/foundation/draganddrop/t;Lkotlin/coroutines/Continuation;)V

    .line 12
    iput-object p1, v0, Landroidx/compose/foundation/draganddrop/k$a$a$a;->c:Ljava/lang/Object;

    .line 14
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/draganddrop/k$a$a$a;->B(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 14

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/draganddrop/k$a$a$a;->b:I

    .line 5
    const/4 v2, 0x2

    .line 6
    const/4 v3, 0x1

    .line 7
    const/4 v4, 0x3

    .line 8
    if-eqz v1, :cond_4

    .line 10
    if-eq v1, v3, :cond_2

    .line 12
    if-eq v1, v2, :cond_1

    .line 14
    if-ne v1, v4, :cond_0

    .line 16
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 19
    goto/16 :goto_2

    .line 21
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 23
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 25
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 28
    throw p1

    .line 29
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 32
    move-object v12, p0

    .line 33
    goto/16 :goto_2

    .line 35
    :cond_2
    iget-object v1, p0, Landroidx/compose/foundation/draganddrop/k$a$a$a;->c:Ljava/lang/Object;

    .line 37
    check-cast v1, Landroidx/compose/ui/input/pointer/c;

    .line 39
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 42
    :cond_3
    move-object v5, v1

    .line 43
    goto :goto_0

    .line 44
    :cond_4
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 47
    iget-object p1, p0, Landroidx/compose/foundation/draganddrop/k$a$a$a;->c:Ljava/lang/Object;

    .line 49
    move-object v1, p1

    .line 50
    check-cast v1, Landroidx/compose/ui/input/pointer/c;

    .line 52
    sget-object p1, Landroidx/compose/ui/input/pointer/u;->Initial:Landroidx/compose/ui/input/pointer/u;

    .line 54
    iput-object v1, p0, Landroidx/compose/foundation/draganddrop/k$a$a$a;->c:Ljava/lang/Object;

    .line 56
    iput v3, p0, Landroidx/compose/foundation/draganddrop/k$a$a$a;->b:I

    .line 58
    const/4 v3, 0x0

    .line 59
    invoke-static {v1, v3, p1, p0}, Landroidx/compose/foundation/gestures/j5;->d(Landroidx/compose/ui/input/pointer/c;ZLandroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 62
    move-result-object p1

    .line 63
    if-ne p1, v0, :cond_3

    .line 65
    goto :goto_1

    .line 66
    :goto_0
    move-object v6, p1

    .line 67
    check-cast v6, Landroidx/compose/ui/input/pointer/f0;

    .line 69
    invoke-virtual {v6}, Landroidx/compose/ui/input/pointer/f0;->G()I

    .line 72
    move-result p1

    .line 73
    sget-object v1, Landroidx/compose/ui/input/pointer/t0;->b:Landroidx/compose/ui/input/pointer/t0$a;

    .line 75
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 78
    invoke-static {}, Landroidx/compose/ui/input/pointer/t0;->b()I

    .line 81
    move-result v1

    .line 82
    const/4 v3, 0x0

    .line 83
    if-ne p1, v1, :cond_5

    .line 85
    new-instance v7, Landroidx/activity/compose/q0;

    .line 87
    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    .line 90
    iget-object p1, p0, Landroidx/compose/foundation/draganddrop/k$a$a$a;->f:Landroidx/compose/foundation/draganddrop/t;

    .line 92
    new-instance v9, Landroidx/compose/foundation/draganddrop/f;

    .line 94
    invoke-direct {v9, p1}, Landroidx/compose/foundation/draganddrop/f;-><init>(Landroidx/compose/foundation/draganddrop/t;)V

    .line 97
    new-instance v10, Landroidx/compose/foundation/draganddrop/g;

    .line 99
    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    .line 102
    new-instance v11, Landroidx/compose/foundation/draganddrop/h;

    .line 104
    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    .line 107
    new-instance v12, Landroidx/compose/foundation/draganddrop/i;

    .line 109
    invoke-direct {v12}, Ljava/lang/Object;-><init>()V

    .line 112
    iput-object v3, p0, Landroidx/compose/foundation/draganddrop/k$a$a$a;->c:Ljava/lang/Object;

    .line 114
    iput v2, p0, Landroidx/compose/foundation/draganddrop/k$a$a$a;->b:I

    .line 116
    const/4 v8, 0x0

    .line 117
    move-object v13, p0

    .line 118
    invoke-static/range {v5 .. v13}, Landroidx/compose/foundation/gestures/x1;->s0(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/f0;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/gestures/u3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 121
    move-result-object p1

    .line 122
    move-object v12, v13

    .line 123
    if-ne p1, v0, :cond_6

    .line 125
    goto :goto_1

    .line 126
    :cond_5
    move-object v12, p0

    .line 127
    iget-object v6, v12, Landroidx/compose/foundation/draganddrop/k$a$a$a;->d:Lkotlinx/coroutines/r0;

    .line 129
    iget-object v7, v12, Landroidx/compose/foundation/draganddrop/k$a$a$a;->e:Landroidx/compose/foundation/gestures/w3;

    .line 131
    iget-object p1, v12, Landroidx/compose/foundation/draganddrop/k$a$a$a;->f:Landroidx/compose/foundation/draganddrop/t;

    .line 133
    new-instance v9, Landroidx/compose/foundation/draganddrop/j;

    .line 135
    invoke-direct {v9, p1}, Landroidx/compose/foundation/draganddrop/j;-><init>(Landroidx/compose/foundation/draganddrop/t;)V

    .line 138
    new-instance v10, Landroidx/compose/foundation/draganddrop/k$a$a$a$a;

    .line 140
    invoke-direct {v10, v4, v3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 143
    iput-object v3, v12, Landroidx/compose/foundation/draganddrop/k$a$a$a;->c:Ljava/lang/Object;

    .line 145
    iput v4, v12, Landroidx/compose/foundation/draganddrop/k$a$a$a;->b:I

    .line 147
    const/4 v8, 0x0

    .line 148
    const/4 v11, 0x0

    .line 149
    invoke-static/range {v5 .. v12}, Landroidx/compose/foundation/gestures/j5;->t(Landroidx/compose/ui/input/pointer/c;Lkotlinx/coroutines/r0;Landroidx/compose/foundation/gestures/w3;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 152
    move-result-object p1

    .line 153
    if-ne p1, v0, :cond_6

    .line 155
    :goto_1
    return-object v0

    .line 156
    :cond_6
    :goto_2
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 158
    return-object p1
.end method
