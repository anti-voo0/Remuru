.class final Landroidx/compose/foundation/text/selection/s4$k;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "TextFieldSelectionManager.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/text/selection/s4;->i1()Lkotlinx/coroutines/m2;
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

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTextFieldSelectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionManager.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager$showSelectionToolbarViaTextToolbar$1\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,1496:1\n614#2,7:1497\n*S KotlinDebug\n*F\n+ 1 TextFieldSelectionManager.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager$showSelectionToolbarViaTextToolbar$1\n*L\n1088#1:1497,7\n*E\n"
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
    c = "androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbarViaTextToolbar$1"
    f = "TextFieldSelectionManager.kt"
    i = {}
    l = {
        0x43b
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTextFieldSelectionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextFieldSelectionManager.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager$showSelectionToolbarViaTextToolbar$1\n+ 2 Snapshot.kt\nandroidx/compose/runtime/snapshots/Snapshot$Companion\n*L\n1#1,1496:1\n614#2,7:1497\n*S KotlinDebug\n*F\n+ 1 TextFieldSelectionManager.kt\nandroidx/compose/foundation/text/selection/TextFieldSelectionManager$showSelectionToolbarViaTextToolbar$1\n*L\n1088#1:1497,7\n*E\n"
    }
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/foundation/text/selection/s4;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/text/selection/s4;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/selection/s4;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/text/selection/s4$k;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/selection/s4$k;->b:Landroidx/compose/foundation/text/selection/s4;

    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    return-void
.end method

.method private static final B(Landroidx/compose/foundation/text/selection/s4;)Lkotlin/Unit;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->T()Lkotlinx/coroutines/r0;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    sget-object v2, Lkotlinx/coroutines/t0;->UNDISPATCHED:Lkotlinx/coroutines/t0;

    .line 9
    new-instance v3, Landroidx/compose/foundation/text/selection/s4$k$a;

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v3, p0, v1}, Landroidx/compose/foundation/text/selection/s4$k$a;-><init>(Landroidx/compose/foundation/text/selection/s4;Lkotlin/coroutines/Continuation;)V

    .line 15
    const/4 v4, 0x1

    .line 16
    const/4 v5, 0x0

    .line 17
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 20
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->y0()V

    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method private static final C(Landroidx/compose/foundation/text/selection/s4;)Lkotlin/Unit;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->T()Lkotlinx/coroutines/r0;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    sget-object v2, Lkotlinx/coroutines/t0;->UNDISPATCHED:Lkotlinx/coroutines/t0;

    .line 9
    new-instance v3, Landroidx/compose/foundation/text/selection/s4$k$b;

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v3, p0, v1}, Landroidx/compose/foundation/text/selection/s4$k$b;-><init>(Landroidx/compose/foundation/text/selection/s4;Lkotlin/coroutines/Continuation;)V

    .line 15
    const/4 v4, 0x1

    .line 16
    const/4 v5, 0x0

    .line 17
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 20
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->y0()V

    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method private static final D(Landroidx/compose/foundation/text/selection/s4;)Lkotlin/Unit;
    .locals 6

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->T()Lkotlinx/coroutines/r0;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    sget-object v2, Lkotlinx/coroutines/t0;->UNDISPATCHED:Lkotlinx/coroutines/t0;

    .line 9
    new-instance v3, Landroidx/compose/foundation/text/selection/s4$k$c;

    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v3, p0, v1}, Landroidx/compose/foundation/text/selection/s4$k$c;-><init>(Landroidx/compose/foundation/text/selection/s4;Lkotlin/coroutines/Continuation;)V

    .line 15
    const/4 v4, 0x1

    .line 16
    const/4 v5, 0x0

    .line 17
    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 20
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->y0()V

    .line 23
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 25
    return-object p0
.end method

.method private static final E(Landroidx/compose/foundation/text/selection/s4;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->I0()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final F(Landroidx/compose/foundation/text/selection/s4;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static synthetic j(Landroidx/compose/foundation/text/selection/s4;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/selection/s4$k;->B(Landroidx/compose/foundation/text/selection/s4;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic l(Landroidx/compose/foundation/text/selection/s4;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/selection/s4$k;->D(Landroidx/compose/foundation/text/selection/s4;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic n(Landroidx/compose/foundation/text/selection/s4;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/selection/s4$k;->C(Landroidx/compose/foundation/text/selection/s4;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static q(Landroidx/compose/foundation/text/selection/s4;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->v()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method public static z(Landroidx/compose/foundation/text/selection/s4;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/foundation/text/selection/s4;->I0()V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method


# virtual methods
.method public final A(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/selection/s4$k;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/text/selection/s4$k;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/text/selection/s4$k;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 1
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
    new-instance p1, Landroidx/compose/foundation/text/selection/s4$k;

    .line 3
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$k;->b:Landroidx/compose/foundation/text/selection/s4;

    .line 5
    invoke-direct {p1, v0, p2}, Landroidx/compose/foundation/text/selection/s4$k;-><init>(Landroidx/compose/foundation/text/selection/s4;Lkotlin/coroutines/Continuation;)V

    .line 8
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lkotlinx/coroutines/r0;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/text/selection/s4$k;->A(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/compose/foundation/text/selection/s4$k;->a:I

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
    iget-object p1, p0, Landroidx/compose/foundation/text/selection/s4$k;->b:Landroidx/compose/foundation/text/selection/s4;

    .line 27
    iput v2, p0, Landroidx/compose/foundation/text/selection/s4$k;->a:I

    .line 29
    invoke-virtual {p1, p0}, Landroidx/compose/foundation/text/selection/s4;->j1(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 32
    move-result-object p1

    .line 33
    if-ne p1, v0, :cond_2

    .line 35
    return-object v0

    .line 36
    :cond_2
    :goto_0
    sget-object p1, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 38
    iget-object v0, p0, Landroidx/compose/foundation/text/selection/s4$k;->b:Landroidx/compose/foundation/text/selection/s4;

    .line 40
    invoke-virtual {p1}, Landroidx/compose/runtime/snapshots/m$a;->g()Landroidx/compose/runtime/snapshots/m;

    .line 43
    move-result-object v1

    .line 44
    const/4 v2, 0x0

    .line 45
    if-eqz v1, :cond_3

    .line 47
    invoke-virtual {v1}, Landroidx/compose/runtime/snapshots/m;->l()Lkotlin/jvm/functions/Function1;

    .line 50
    move-result-object v3

    .line 51
    goto :goto_1

    .line 52
    :cond_3
    move-object v3, v2

    .line 53
    :goto_1
    invoke-virtual {p1, v1}, Landroidx/compose/runtime/snapshots/m$a;->m(Landroidx/compose/runtime/snapshots/m;)Landroidx/compose/runtime/snapshots/m;

    .line 56
    move-result-object v4

    .line 57
    :try_start_0
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->x()Z

    .line 60
    move-result v5

    .line 61
    if-eqz v5, :cond_4

    .line 63
    new-instance v5, Landroidx/compose/foundation/text/selection/t4;

    .line 65
    invoke-direct {v5, v0}, Landroidx/compose/foundation/text/selection/t4;-><init>(Landroidx/compose/foundation/text/selection/s4;)V

    .line 68
    move-object v7, v5

    .line 69
    goto :goto_2

    .line 70
    :catchall_0
    move-exception v0

    .line 71
    goto :goto_6

    .line 72
    :cond_4
    move-object v7, v2

    .line 73
    :goto_2
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->y()Z

    .line 76
    move-result v5

    .line 77
    if-eqz v5, :cond_5

    .line 79
    new-instance v5, Landroidx/compose/foundation/text/selection/u4;

    .line 81
    invoke-direct {v5, v0}, Landroidx/compose/foundation/text/selection/u4;-><init>(Landroidx/compose/foundation/text/selection/s4;)V

    .line 84
    move-object v9, v5

    .line 85
    goto :goto_3

    .line 86
    :cond_5
    move-object v9, v2

    .line 87
    :goto_3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->z()Z

    .line 90
    move-result v5

    .line 91
    if-eqz v5, :cond_6

    .line 93
    new-instance v5, Landroidx/compose/foundation/text/selection/v4;

    .line 95
    invoke-direct {v5, v0}, Landroidx/compose/foundation/text/selection/v4;-><init>(Landroidx/compose/foundation/text/selection/s4;)V

    .line 98
    move-object v8, v5

    .line 99
    goto :goto_4

    .line 100
    :cond_6
    move-object v8, v2

    .line 101
    :goto_4
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->A()Z

    .line 104
    move-result v5

    .line 105
    if-eqz v5, :cond_7

    .line 107
    new-instance v5, Landroidx/compose/foundation/text/selection/w4;

    .line 109
    invoke-direct {v5, v0}, Landroidx/compose/foundation/text/selection/w4;-><init>(Landroidx/compose/foundation/text/selection/s4;)V

    .line 112
    move-object v10, v5

    .line 113
    goto :goto_5

    .line 114
    :cond_7
    move-object v10, v2

    .line 115
    :goto_5
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->w()Z

    .line 118
    move-result v5

    .line 119
    if-eqz v5, :cond_8

    .line 121
    new-instance v2, Landroidx/compose/foundation/text/selection/x4;

    .line 123
    invoke-direct {v2, v0}, Landroidx/compose/foundation/text/selection/x4;-><init>(Landroidx/compose/foundation/text/selection/s4;)V

    .line 126
    :cond_8
    move-object v11, v2

    .line 127
    invoke-virtual {v0}, Landroidx/compose/foundation/text/selection/s4;->m0()Landroidx/compose/ui/platform/b5;

    .line 130
    move-result-object v5

    .line 131
    if-eqz v5, :cond_9

    .line 133
    invoke-static {v0}, Landroidx/compose/foundation/text/selection/s4;->e(Landroidx/compose/foundation/text/selection/s4;)Lo0/j;

    .line 136
    move-result-object v6

    .line 137
    invoke-interface/range {v5 .. v11}, Landroidx/compose/ui/platform/b5;->d(Lo0/j;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V

    .line 140
    :cond_9
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 142
    invoke-virtual {p1, v1, v4, v3}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 145
    return-object v0

    .line 146
    :goto_6
    invoke-virtual {p1, v1, v4, v3}, Landroidx/compose/runtime/snapshots/m$a;->z(Landroidx/compose/runtime/snapshots/m;Landroidx/compose/runtime/snapshots/m;Lkotlin/jvm/functions/Function1;)V

    .line 149
    throw v0
.end method
