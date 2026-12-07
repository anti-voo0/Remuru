.class final Landroidx/compose/foundation/gestures/j5$f$a;
.super Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;
.source "TapGestureDetector.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/j5$f;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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
    value = "SMAP\nTapGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TapGestureDetector.kt\nandroidx/compose/foundation/gestures/TapGestureDetectorKt$detectTapAndPress$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,521:1\n1#2:522\n*E\n"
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
    c = "androidx.compose.foundation.gestures.TapGestureDetectorKt$detectTapAndPress$2$1"
    f = "TapGestureDetector.kt"
    i = {
        0x0,
        0x0,
        0x1
    }
    l = {
        0x115,
        0x11b
    }
    m = "invokeSuspend"
    n = {
        "$this$awaitEachGesture",
        "resetJob",
        "resetJob"
    }
    s = {
        "L$0",
        "L$1",
        "L$0"
    }
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTapGestureDetector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TapGestureDetector.kt\nandroidx/compose/foundation/gestures/TapGestureDetectorKt$detectTapAndPress$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,521:1\n1#2:522\n*E\n"
    }
.end annotation


# instance fields
.field b:Ljava/lang/Object;

.field c:I

.field private synthetic d:Ljava/lang/Object;

.field final synthetic e:Lkotlinx/coroutines/r0;

.field final synthetic f:Lkotlin/jvm/functions/Function3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function3<",
            "Landroidx/compose/foundation/gestures/v3;",
            "Lo0/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/Object;",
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

.field final synthetic h:Landroidx/compose/foundation/gestures/w3;


# direct methods
.method constructor <init>(Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/gestures/w3;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/r0;",
            "Lkotlin/jvm/functions/Function3<",
            "-",
            "Landroidx/compose/foundation/gestures/v3;",
            "-",
            "Lo0/g;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Lo0/g;",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/foundation/gestures/w3;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/j5$f$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/j5$f$a;->e:Lkotlinx/coroutines/r0;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/gestures/j5$f$a;->f:Lkotlin/jvm/functions/Function3;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/gestures/j5$f$a;->g:Lkotlin/jvm/functions/Function1;

    .line 7
    iput-object p4, p0, Landroidx/compose/foundation/gestures/j5$f$a;->h:Landroidx/compose/foundation/gestures/w3;

    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lkotlin/coroutines/jvm/internal/RestrictedSuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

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
    new-instance v0, Landroidx/compose/foundation/gestures/j5$f$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/j5$f$a;->e:Lkotlinx/coroutines/r0;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/gestures/j5$f$a;->f:Lkotlin/jvm/functions/Function3;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/gestures/j5$f$a;->g:Lkotlin/jvm/functions/Function1;

    .line 9
    iget-object v4, p0, Landroidx/compose/foundation/gestures/j5$f$a;->h:Landroidx/compose/foundation/gestures/w3;

    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/compose/foundation/gestures/j5$f$a;-><init>(Lkotlinx/coroutines/r0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Landroidx/compose/foundation/gestures/w3;Lkotlin/coroutines/Continuation;)V

    .line 15
    iput-object p1, v0, Landroidx/compose/foundation/gestures/j5$f$a;->d:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/j5$f$a;->j(Landroidx/compose/ui/input/pointer/c;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 16

    .prologue
    .line 1
    move-object/from16 v3, p0

    .line 3
    sget-object v6, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 5
    iget v0, v3, Landroidx/compose/foundation/gestures/j5$f$a;->c:I

    .line 7
    const/4 v7, 0x2

    .line 8
    const/4 v8, 0x1

    .line 9
    const/4 v9, 0x0

    .line 10
    if-eqz v0, :cond_2

    .line 12
    if-eq v0, v8, :cond_1

    .line 14
    if-ne v0, v7, :cond_0

    .line 16
    iget-object v0, v3, Landroidx/compose/foundation/gestures/j5$f$a;->d:Ljava/lang/Object;

    .line 18
    check-cast v0, Lkotlinx/coroutines/m2;

    .line 20
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 23
    move-object v11, v0

    .line 24
    move-object/from16 v0, p1

    .line 26
    goto :goto_2

    .line 27
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 29
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 31
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 34
    throw v0

    .line 35
    :cond_1
    iget-object v0, v3, Landroidx/compose/foundation/gestures/j5$f$a;->b:Ljava/lang/Object;

    .line 37
    check-cast v0, Lkotlinx/coroutines/m2;

    .line 39
    iget-object v1, v3, Landroidx/compose/foundation/gestures/j5$f$a;->d:Ljava/lang/Object;

    .line 41
    check-cast v1, Landroidx/compose/ui/input/pointer/c;

    .line 43
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 46
    move-object v11, v0

    .line 47
    move-object v0, v1

    .line 48
    move-object/from16 v1, p1

    .line 50
    goto :goto_0

    .line 51
    :cond_2
    invoke-static/range {p1 .. p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 54
    iget-object v0, v3, Landroidx/compose/foundation/gestures/j5$f$a;->d:Ljava/lang/Object;

    .line 56
    check-cast v0, Landroidx/compose/ui/input/pointer/c;

    .line 58
    iget-object v10, v3, Landroidx/compose/foundation/gestures/j5$f$a;->e:Lkotlinx/coroutines/r0;

    .line 60
    sget-object v12, Lkotlinx/coroutines/t0;->UNDISPATCHED:Lkotlinx/coroutines/t0;

    .line 62
    new-instance v13, Landroidx/compose/foundation/gestures/j5$f$a$d;

    .line 64
    iget-object v1, v3, Landroidx/compose/foundation/gestures/j5$f$a;->h:Landroidx/compose/foundation/gestures/w3;

    .line 66
    invoke-direct {v13, v1, v9}, Landroidx/compose/foundation/gestures/j5$f$a$d;-><init>(Landroidx/compose/foundation/gestures/w3;Lkotlin/coroutines/Continuation;)V

    .line 69
    const/4 v14, 0x1

    .line 70
    const/4 v15, 0x0

    .line 71
    const/4 v11, 0x0

    .line 72
    invoke-static/range {v10 .. v15}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 75
    move-result-object v10

    .line 76
    iput-object v0, v3, Landroidx/compose/foundation/gestures/j5$f$a;->d:Ljava/lang/Object;

    .line 78
    iput-object v10, v3, Landroidx/compose/foundation/gestures/j5$f$a;->b:Ljava/lang/Object;

    .line 80
    iput v8, v3, Landroidx/compose/foundation/gestures/j5$f$a;->c:I

    .line 82
    const/4 v1, 0x0

    .line 83
    const/4 v2, 0x0

    .line 84
    const/4 v4, 0x3

    .line 85
    const/4 v5, 0x0

    .line 86
    invoke-static/range {v0 .. v5}, Landroidx/compose/foundation/gestures/j5;->f(Landroidx/compose/ui/input/pointer/c;ZLandroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 89
    move-result-object v1

    .line 90
    if-ne v1, v6, :cond_3

    .line 92
    goto :goto_1

    .line 93
    :cond_3
    move-object v11, v10

    .line 94
    :goto_0
    check-cast v1, Landroidx/compose/ui/input/pointer/f0;

    .line 96
    invoke-virtual {v1}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 99
    iget-object v2, v3, Landroidx/compose/foundation/gestures/j5$f$a;->f:Lkotlin/jvm/functions/Function3;

    .line 101
    invoke-static {}, Landroidx/compose/foundation/gestures/j5;->c()Lkotlin/jvm/functions/Function3;

    .line 104
    move-result-object v4

    .line 105
    if-eq v2, v4, :cond_4

    .line 107
    iget-object v10, v3, Landroidx/compose/foundation/gestures/j5$f$a;->e:Lkotlinx/coroutines/r0;

    .line 109
    new-instance v13, Landroidx/compose/foundation/gestures/j5$f$a$a;

    .line 111
    iget-object v2, v3, Landroidx/compose/foundation/gestures/j5$f$a;->f:Lkotlin/jvm/functions/Function3;

    .line 113
    iget-object v4, v3, Landroidx/compose/foundation/gestures/j5$f$a;->h:Landroidx/compose/foundation/gestures/w3;

    .line 115
    invoke-direct {v13, v2, v4, v1, v9}, Landroidx/compose/foundation/gestures/j5$f$a$a;-><init>(Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/gestures/w3;Landroidx/compose/ui/input/pointer/f0;Lkotlin/coroutines/Continuation;)V

    .line 118
    const/4 v14, 0x2

    .line 119
    const/4 v15, 0x0

    .line 120
    const/4 v12, 0x0

    .line 121
    invoke-static/range {v10 .. v15}, Landroidx/compose/foundation/gestures/j5;->s(Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m2;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 124
    :cond_4
    iput-object v11, v3, Landroidx/compose/foundation/gestures/j5$f$a;->d:Ljava/lang/Object;

    .line 126
    iput-object v9, v3, Landroidx/compose/foundation/gestures/j5$f$a;->b:Ljava/lang/Object;

    .line 128
    iput v7, v3, Landroidx/compose/foundation/gestures/j5$f$a;->c:I

    .line 130
    invoke-static {v0, v9, v3, v8, v9}, Landroidx/compose/foundation/gestures/j5;->y(Landroidx/compose/ui/input/pointer/c;Landroidx/compose/ui/input/pointer/u;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 133
    move-result-object v0

    .line 134
    if-ne v0, v6, :cond_5

    .line 136
    :goto_1
    return-object v6

    .line 137
    :cond_5
    :goto_2
    check-cast v0, Landroidx/compose/ui/input/pointer/f0;

    .line 139
    if-nez v0, :cond_6

    .line 141
    iget-object v10, v3, Landroidx/compose/foundation/gestures/j5$f$a;->e:Lkotlinx/coroutines/r0;

    .line 143
    new-instance v13, Landroidx/compose/foundation/gestures/j5$f$a$b;

    .line 145
    iget-object v0, v3, Landroidx/compose/foundation/gestures/j5$f$a;->h:Landroidx/compose/foundation/gestures/w3;

    .line 147
    invoke-direct {v13, v0, v9}, Landroidx/compose/foundation/gestures/j5$f$a$b;-><init>(Landroidx/compose/foundation/gestures/w3;Lkotlin/coroutines/Continuation;)V

    .line 150
    const/4 v14, 0x2

    .line 151
    const/4 v15, 0x0

    .line 152
    const/4 v12, 0x0

    .line 153
    invoke-static/range {v10 .. v15}, Landroidx/compose/foundation/gestures/j5;->s(Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m2;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 156
    goto :goto_3

    .line 157
    :cond_6
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/f0;->a()V

    .line 160
    iget-object v10, v3, Landroidx/compose/foundation/gestures/j5$f$a;->e:Lkotlinx/coroutines/r0;

    .line 162
    new-instance v13, Landroidx/compose/foundation/gestures/j5$f$a$c;

    .line 164
    iget-object v1, v3, Landroidx/compose/foundation/gestures/j5$f$a;->h:Landroidx/compose/foundation/gestures/w3;

    .line 166
    invoke-direct {v13, v1, v9}, Landroidx/compose/foundation/gestures/j5$f$a$c;-><init>(Landroidx/compose/foundation/gestures/w3;Lkotlin/coroutines/Continuation;)V

    .line 169
    const/4 v14, 0x2

    .line 170
    const/4 v15, 0x0

    .line 171
    const/4 v12, 0x0

    .line 172
    invoke-static/range {v10 .. v15}, Landroidx/compose/foundation/gestures/j5;->s(Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m2;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 175
    iget-object v1, v3, Landroidx/compose/foundation/gestures/j5$f$a;->g:Lkotlin/jvm/functions/Function1;

    .line 177
    if-eqz v1, :cond_7

    .line 179
    invoke-virtual {v0}, Landroidx/compose/ui/input/pointer/f0;->x()J

    .line 182
    move-result-wide v4

    .line 183
    invoke-static {v4, v5}, Lo0/g;->d(J)Lo0/g;

    .line 186
    move-result-object v0

    .line 187
    invoke-interface {v1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 190
    :cond_7
    :goto_3
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 192
    return-object v0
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/j5$f$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/gestures/j5$f$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/gestures/j5$f$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
