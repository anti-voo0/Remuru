.class final Landroidx/compose/foundation/gestures/n0$c$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "ContentInViewNode.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/gestures/n0$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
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

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nContentInViewNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNode$launchAnimation$2$1\n+ 2 BringIntoViewRequestPriorityQueue.kt\nandroidx/compose/foundation/gestures/BringIntoViewRequestPriorityQueue\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,499:1\n120#2:500\n121#2,2:502\n124#2,4:505\n519#3:501\n44#3:504\n*S KotlinDebug\n*F\n+ 1 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNode$launchAnimation$2$1\n*L\n268#1:500\n268#1:502,2\n268#1:505,4\n268#1:501\n268#1:504\n*E\n"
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
    c = "androidx.compose.foundation.gestures.ContentInViewNode$launchAnimation$2$1"
    f = "ContentInViewNode.kt"
    i = {}
    l = {
        0xdb
    }
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nContentInViewNode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNode$launchAnimation$2$1\n+ 2 BringIntoViewRequestPriorityQueue.kt\nandroidx/compose/foundation/gestures/BringIntoViewRequestPriorityQueue\n+ 3 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,499:1\n120#2:500\n121#2,2:502\n124#2,4:505\n519#3:501\n44#3:504\n*S KotlinDebug\n*F\n+ 1 ContentInViewNode.kt\nandroidx/compose/foundation/gestures/ContentInViewNode$launchAnimation$2$1\n*L\n268#1:500\n268#1:502,2\n268#1:505,4\n268#1:501\n268#1:504\n*E\n"
    }
.end annotation


# instance fields
.field a:I

.field private synthetic b:Ljava/lang/Object;

.field final synthetic c:Landroidx/compose/foundation/gestures/m6;

.field final synthetic d:Landroidx/compose/foundation/gestures/n0;

.field final synthetic e:Landroidx/compose/foundation/gestures/k0;

.field final synthetic f:J

.field final synthetic g:Lkotlinx/coroutines/m2;


# direct methods
.method constructor <init>(Landroidx/compose/foundation/gestures/m6;Landroidx/compose/foundation/gestures/n0;Landroidx/compose/foundation/gestures/k0;JLkotlinx/coroutines/m2;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/gestures/m6;",
            "Landroidx/compose/foundation/gestures/n0;",
            "Landroidx/compose/foundation/gestures/k0;",
            "J",
            "Lkotlinx/coroutines/m2;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/foundation/gestures/n0$c$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/gestures/n0$c$a;->c:Landroidx/compose/foundation/gestures/m6;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/gestures/n0$c$a;->d:Landroidx/compose/foundation/gestures/n0;

    .line 5
    iput-object p3, p0, Landroidx/compose/foundation/gestures/n0$c$a;->e:Landroidx/compose/foundation/gestures/k0;

    .line 7
    iput-wide p4, p0, Landroidx/compose/foundation/gestures/n0$c$a;->f:J

    .line 9
    iput-object p6, p0, Landroidx/compose/foundation/gestures/n0$c$a;->g:Lkotlinx/coroutines/m2;

    .line 11
    const/4 p1, 0x2

    .line 12
    invoke-direct {p0, p1, p7}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 15
    return-void
.end method

.method public static synthetic j(Landroidx/compose/foundation/gestures/n0;Landroidx/compose/foundation/gestures/m6;Landroidx/compose/foundation/gestures/k0;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/foundation/gestures/n0$c$a;->z(Landroidx/compose/foundation/gestures/n0;Landroidx/compose/foundation/gestures/m6;Landroidx/compose/foundation/gestures/k0;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic l(Landroidx/compose/foundation/gestures/n0;Landroidx/compose/foundation/gestures/m6;Lkotlinx/coroutines/m2;Landroidx/compose/foundation/gestures/m3;F)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/n0$c$a;->q(Landroidx/compose/foundation/gestures/n0;Landroidx/compose/foundation/gestures/m6;Lkotlinx/coroutines/m2;Landroidx/compose/foundation/gestures/m3;F)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final q(Landroidx/compose/foundation/gestures/n0;Landroidx/compose/foundation/gestures/m6;Lkotlinx/coroutines/m2;Landroidx/compose/foundation/gestures/m3;F)Lkotlin/Unit;
    .locals 3

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/gestures/n0;->jc(Landroidx/compose/foundation/gestures/n0;)Z

    .line 4
    move-result p1

    .line 5
    if-eqz p1, :cond_0

    .line 7
    const/high16 p1, 0x3f800000    # 1.0f

    .line 9
    goto :goto_0

    .line 10
    :cond_0
    const/high16 p1, -0x40800000    # -1.0f

    .line 12
    :goto_0
    mul-float v0, p1, p4

    .line 14
    invoke-static {p0}, Landroidx/compose/foundation/gestures/n0;->kc(Landroidx/compose/foundation/gestures/n0;)Landroidx/compose/foundation/gestures/g5;

    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0, v0}, Landroidx/compose/foundation/gestures/g5;->J(F)J

    .line 21
    move-result-wide v0

    .line 22
    invoke-virtual {p0, v0, v1}, Landroidx/compose/foundation/gestures/g5;->A(J)J

    .line 25
    move-result-wide v0

    .line 26
    sget-object v2, Landroidx/compose/ui/input/nestedscroll/g;->b:Landroidx/compose/ui/input/nestedscroll/g$a;

    .line 28
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 31
    invoke-static {}, Landroidx/compose/ui/input/nestedscroll/g;->e()I

    .line 34
    move-result v2

    .line 35
    invoke-interface {p3, v0, v1, v2}, Landroidx/compose/foundation/gestures/m3;->b(JI)J

    .line 38
    move-result-wide v0

    .line 39
    invoke-virtual {p0, v0, v1}, Landroidx/compose/foundation/gestures/g5;->A(J)J

    .line 42
    move-result-wide v0

    .line 43
    invoke-virtual {p0, v0, v1}, Landroidx/compose/foundation/gestures/g5;->I(J)F

    .line 46
    move-result p0

    .line 47
    mul-float/2addr p0, p1

    .line 48
    invoke-static {p0}, Ljava/lang/Math;->abs(F)F

    .line 51
    move-result p1

    .line 52
    invoke-static {p4}, Ljava/lang/Math;->abs(F)F

    .line 55
    move-result p3

    .line 56
    cmpg-float p1, p1, p3

    .line 58
    if-gez p1, :cond_1

    .line 60
    new-instance p1, Ljava/lang/StringBuilder;

    .line 62
    const-string p3, "Scroll animation cancelled because scroll was not consumed ("

    .line 64
    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 67
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 70
    const-string p0, " < "

    .line 72
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    .line 78
    const/16 p0, 0x29

    .line 80
    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 83
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 86
    move-result-object p0

    .line 87
    const/4 p1, 0x2

    .line 88
    const/4 p3, 0x0

    .line 89
    invoke-static {p2, p0, p3, p1, p3}, Lkotlinx/coroutines/o2;->j(Lkotlinx/coroutines/m2;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    .line 92
    :cond_1
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 94
    return-object p0
.end method

.method private static final z(Landroidx/compose/foundation/gestures/n0;Landroidx/compose/foundation/gestures/m6;Landroidx/compose/foundation/gestures/k0;)Lkotlin/Unit;
    .locals 11

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/gestures/n0;->hc(Landroidx/compose/foundation/gestures/n0;)Landroidx/compose/foundation/gestures/j0;

    .line 4
    move-result-object v0

    .line 5
    :goto_0
    invoke-static {v0}, Landroidx/compose/foundation/gestures/j0;->b(Landroidx/compose/foundation/gestures/j0;)Landroidx/compose/runtime/collection/d;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Landroidx/compose/runtime/collection/d;->J()I

    .line 12
    move-result v1

    .line 13
    const/4 v2, 0x1

    .line 14
    if-eqz v1, :cond_1

    .line 16
    invoke-static {v0}, Landroidx/compose/foundation/gestures/j0;->b(Landroidx/compose/foundation/gestures/j0;)Landroidx/compose/runtime/collection/d;

    .line 19
    move-result-object v1

    .line 20
    invoke-virtual {v1}, Landroidx/compose/runtime/collection/d;->Q()Ljava/lang/Object;

    .line 23
    move-result-object v1

    .line 24
    check-cast v1, Landroidx/compose/foundation/gestures/n0$a;

    .line 26
    invoke-virtual {v1}, Landroidx/compose/foundation/gestures/n0$a;->b()Lkotlin/jvm/functions/Function0;

    .line 29
    move-result-object v1

    .line 30
    invoke-interface {v1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 33
    move-result-object v1

    .line 34
    move-object v4, v1

    .line 35
    check-cast v4, Lo0/j;

    .line 37
    if-nez v4, :cond_0

    .line 39
    move-object v3, p0

    .line 40
    move p0, v2

    .line 41
    goto :goto_1

    .line 42
    :cond_0
    const/4 v9, 0x3

    .line 43
    const/4 v10, 0x0

    .line 44
    const-wide/16 v5, 0x0

    .line 46
    const-wide/16 v7, 0x0

    .line 48
    move-object v3, p0

    .line 49
    invoke-static/range {v3 .. v10}, Landroidx/compose/foundation/gestures/n0;->xc(Landroidx/compose/foundation/gestures/n0;Lo0/j;JJILjava/lang/Object;)Z

    .line 52
    move-result p0

    .line 53
    :goto_1
    if-eqz p0, :cond_2

    .line 55
    invoke-static {v0}, Landroidx/compose/foundation/gestures/j0;->b(Landroidx/compose/foundation/gestures/j0;)Landroidx/compose/runtime/collection/d;

    .line 58
    move-result-object p0

    .line 59
    invoke-static {v0}, Landroidx/compose/foundation/gestures/j0;->b(Landroidx/compose/foundation/gestures/j0;)Landroidx/compose/runtime/collection/d;

    .line 62
    move-result-object v1

    .line 63
    invoke-virtual {v1}, Landroidx/compose/runtime/collection/d;->J()I

    .line 66
    move-result v1

    .line 67
    sub-int/2addr v1, v2

    .line 68
    invoke-virtual {p0, v1}, Landroidx/compose/runtime/collection/d;->g0(I)Ljava/lang/Object;

    .line 71
    move-result-object p0

    .line 72
    check-cast p0, Landroidx/compose/foundation/gestures/n0$a;

    .line 74
    invoke-virtual {p0}, Landroidx/compose/foundation/gestures/n0$a;->a()Lkotlinx/coroutines/n;

    .line 77
    move-result-object p0

    .line 78
    sget-object v1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 80
    sget-object v2, Lkotlin/Result;->b:Lkotlin/Result$Companion;

    .line 82
    invoke-interface {p0, v1}, Lkotlin/coroutines/Continuation;->resumeWith(Ljava/lang/Object;)V

    .line 85
    move-object p0, v3

    .line 86
    goto :goto_0

    .line 87
    :cond_1
    move-object v3, p0

    .line 88
    :cond_2
    invoke-static {v3}, Landroidx/compose/foundation/gestures/n0;->lc(Landroidx/compose/foundation/gestures/n0;)Z

    .line 91
    move-result p0

    .line 92
    if-eqz p0, :cond_4

    .line 94
    invoke-static {v3}, Landroidx/compose/foundation/gestures/n0;->ic(Landroidx/compose/foundation/gestures/n0;)Lkotlin/jvm/functions/Function0;

    .line 97
    move-result-object p0

    .line 98
    invoke-interface {p0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 101
    move-result-object p0

    .line 102
    move-object v4, p0

    .line 103
    check-cast v4, Lo0/j;

    .line 105
    const/4 p0, 0x0

    .line 106
    if-eqz v4, :cond_3

    .line 108
    const/4 v9, 0x3

    .line 109
    const/4 v10, 0x0

    .line 110
    const-wide/16 v5, 0x0

    .line 112
    const-wide/16 v7, 0x0

    .line 114
    invoke-static/range {v3 .. v10}, Landroidx/compose/foundation/gestures/n0;->xc(Landroidx/compose/foundation/gestures/n0;Lo0/j;JJILjava/lang/Object;)Z

    .line 117
    move-result v0

    .line 118
    if-ne v0, v2, :cond_3

    .line 120
    goto :goto_2

    .line 121
    :cond_3
    move v2, p0

    .line 122
    :goto_2
    if-eqz v2, :cond_4

    .line 124
    invoke-static {v3, p0}, Landroidx/compose/foundation/gestures/n0;->oc(Landroidx/compose/foundation/gestures/n0;Z)V

    .line 127
    :cond_4
    sget-object p0, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 129
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 132
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    .line 135
    move-result-wide v0

    .line 136
    invoke-static {v3, p2, v0, v1}, Landroidx/compose/foundation/gestures/n0;->gc(Landroidx/compose/foundation/gestures/n0;Landroidx/compose/foundation/gestures/k0;J)F

    .line 139
    move-result p0

    .line 140
    invoke-virtual {p1, p0}, Landroidx/compose/foundation/gestures/m6;->h(F)V

    .line 143
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 145
    return-object p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;
    .locals 8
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
    new-instance v0, Landroidx/compose/foundation/gestures/n0$c$a;

    .line 3
    iget-object v1, p0, Landroidx/compose/foundation/gestures/n0$c$a;->c:Landroidx/compose/foundation/gestures/m6;

    .line 5
    iget-object v2, p0, Landroidx/compose/foundation/gestures/n0$c$a;->d:Landroidx/compose/foundation/gestures/n0;

    .line 7
    iget-object v3, p0, Landroidx/compose/foundation/gestures/n0$c$a;->e:Landroidx/compose/foundation/gestures/k0;

    .line 9
    iget-wide v4, p0, Landroidx/compose/foundation/gestures/n0$c$a;->f:J

    .line 11
    iget-object v6, p0, Landroidx/compose/foundation/gestures/n0$c$a;->g:Lkotlinx/coroutines/m2;

    .line 13
    move-object v7, p2

    .line 14
    invoke-direct/range {v0 .. v7}, Landroidx/compose/foundation/gestures/n0$c$a;-><init>(Landroidx/compose/foundation/gestures/m6;Landroidx/compose/foundation/gestures/n0;Landroidx/compose/foundation/gestures/k0;JLkotlinx/coroutines/m2;Lkotlin/coroutines/Continuation;)V

    .line 17
    iput-object p1, v0, Landroidx/compose/foundation/gestures/n0$c$a;->b:Ljava/lang/Object;

    .line 19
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/n0$c$a;->n(Landroidx/compose/foundation/gestures/m3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/compose/foundation/gestures/n0$c$a;->a:I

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
    iget-object p1, p0, Landroidx/compose/foundation/gestures/n0$c$a;->b:Ljava/lang/Object;

    .line 27
    check-cast p1, Landroidx/compose/foundation/gestures/m3;

    .line 29
    iget-object v1, p0, Landroidx/compose/foundation/gestures/n0$c$a;->c:Landroidx/compose/foundation/gestures/m6;

    .line 31
    iget-object v3, p0, Landroidx/compose/foundation/gestures/n0$c$a;->d:Landroidx/compose/foundation/gestures/n0;

    .line 33
    iget-object v4, p0, Landroidx/compose/foundation/gestures/n0$c$a;->e:Landroidx/compose/foundation/gestures/k0;

    .line 35
    iget-wide v5, p0, Landroidx/compose/foundation/gestures/n0$c$a;->f:J

    .line 37
    invoke-static {v3, v4, v5, v6}, Landroidx/compose/foundation/gestures/n0;->gc(Landroidx/compose/foundation/gestures/n0;Landroidx/compose/foundation/gestures/k0;J)F

    .line 40
    move-result v3

    .line 41
    invoke-virtual {v1, v3}, Landroidx/compose/foundation/gestures/m6;->h(F)V

    .line 44
    iget-object v1, p0, Landroidx/compose/foundation/gestures/n0$c$a;->c:Landroidx/compose/foundation/gestures/m6;

    .line 46
    iget-object v3, p0, Landroidx/compose/foundation/gestures/n0$c$a;->d:Landroidx/compose/foundation/gestures/n0;

    .line 48
    iget-object v4, p0, Landroidx/compose/foundation/gestures/n0$c$a;->g:Lkotlinx/coroutines/m2;

    .line 50
    new-instance v5, Landroidx/compose/foundation/gestures/o0;

    .line 52
    invoke-direct {v5, v3, v1, v4, p1}, Landroidx/compose/foundation/gestures/o0;-><init>(Landroidx/compose/foundation/gestures/n0;Landroidx/compose/foundation/gestures/m6;Lkotlinx/coroutines/m2;Landroidx/compose/foundation/gestures/m3;)V

    .line 55
    iget-object p1, p0, Landroidx/compose/foundation/gestures/n0$c$a;->e:Landroidx/compose/foundation/gestures/k0;

    .line 57
    new-instance v4, Landroidx/compose/foundation/gestures/p0;

    .line 59
    invoke-direct {v4, v3, v1, p1}, Landroidx/compose/foundation/gestures/p0;-><init>(Landroidx/compose/foundation/gestures/n0;Landroidx/compose/foundation/gestures/m6;Landroidx/compose/foundation/gestures/k0;)V

    .line 62
    iput v2, p0, Landroidx/compose/foundation/gestures/n0$c$a;->a:I

    .line 64
    invoke-virtual {v1, v5, v4, p0}, Landroidx/compose/foundation/gestures/m6;->d(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 67
    move-result-object p1

    .line 68
    if-ne p1, v0, :cond_2

    .line 70
    return-object v0

    .line 71
    :cond_2
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 73
    return-object p1
.end method

.method public final n(Landroidx/compose/foundation/gestures/m3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/foundation/gestures/n0$c$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/foundation/gestures/n0$c$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/foundation/gestures/n0$c$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
