.class final Landroidx/compose/material3/i6$b$b;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "TimePicker.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/i6$b;->invoke(Landroidx/compose/ui/input/pointer/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    value = "SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode$pointerInputTapNode$1$2$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,2144:1\n65#2:2145\n69#2:2148\n60#3:2146\n70#3:2149\n22#4:2147\n22#4:2150\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode$pointerInputTapNode$1$2$1\n*L\n1510#1:2145\n1511#1:2148\n1510#1:2146\n1511#1:2149\n1510#1:2147\n1511#1:2150\n*E\n"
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
        0x0,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.compose.material3.ClockDialNode$pointerInputTapNode$1$2$1"
    f = "TimePicker.kt"
    i = {}
    l = {
        0x5e5
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode$pointerInputTapNode$1$2$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,2144:1\n65#2:2145\n69#2:2148\n60#3:2146\n70#3:2149\n22#4:2147\n22#4:2150\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode$pointerInputTapNode$1$2$1\n*L\n1510#1:2145\n1511#1:2148\n1510#1:2146\n1511#1:2149\n1510#1:2147\n1511#1:2150\n*E\n"
    }
.end annotation


# instance fields
.field a:I

.field final synthetic b:Landroidx/compose/material3/i6;

.field final synthetic c:Lo0/g;


# direct methods
.method constructor <init>(Landroidx/compose/material3/i6;Lo0/g;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/material3/i6;",
            "Lo0/g;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/compose/material3/i6$b$b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/i6$b$b;->b:Landroidx/compose/material3/i6;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/i6$b$b;->c:Lo0/g;

    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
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
    new-instance p1, Landroidx/compose/material3/i6$b$b;

    .line 3
    iget-object v0, p0, Landroidx/compose/material3/i6$b$b;->b:Landroidx/compose/material3/i6;

    .line 5
    iget-object v1, p0, Landroidx/compose/material3/i6$b$b;->c:Lo0/g;

    .line 7
    invoke-direct {p1, v0, v1, p2}, Landroidx/compose/material3/i6$b$b;-><init>(Landroidx/compose/material3/i6;Lo0/g;Lkotlin/coroutines/Continuation;)V

    .line 10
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/i6$b$b;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/compose/material3/i6$b$b;->a:I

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
    iget-object p1, p0, Landroidx/compose/material3/i6$b$b;->b:Landroidx/compose/material3/i6;

    .line 27
    invoke-static {p1}, Landroidx/compose/material3/i6;->xc(Landroidx/compose/material3/i6;)Landroidx/compose/material3/k;

    .line 30
    move-result-object v3

    .line 31
    iget-object p1, p0, Landroidx/compose/material3/i6$b$b;->c:Lo0/g;

    .line 33
    invoke-virtual {p1}, Lo0/g;->B()J

    .line 36
    move-result-wide v4

    .line 37
    const/16 p1, 0x20

    .line 39
    shr-long/2addr v4, p1

    .line 40
    long-to-int p1, v4

    .line 41
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 44
    move-result v4

    .line 45
    iget-object p1, p0, Landroidx/compose/material3/i6$b$b;->c:Lo0/g;

    .line 47
    invoke-virtual {p1}, Lo0/g;->B()J

    .line 50
    move-result-wide v5

    .line 51
    const-wide v7, 0xffffffffL

    .line 56
    and-long/2addr v5, v7

    .line 57
    long-to-int p1, v5

    .line 58
    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 61
    move-result v5

    .line 62
    iget-object p1, p0, Landroidx/compose/material3/i6$b$b;->b:Landroidx/compose/material3/i6;

    .line 64
    invoke-static {p1}, Landroidx/compose/material3/i6;->uc(Landroidx/compose/material3/i6;)F

    .line 67
    move-result v6

    .line 68
    iget-object p1, p0, Landroidx/compose/material3/i6$b$b;->b:Landroidx/compose/material3/i6;

    .line 70
    invoke-static {p1}, Landroidx/compose/material3/i6;->sc(Landroidx/compose/material3/i6;)Z

    .line 73
    move-result v7

    .line 74
    iget-object p1, p0, Landroidx/compose/material3/i6$b$b;->b:Landroidx/compose/material3/i6;

    .line 76
    invoke-static {p1}, Landroidx/compose/material3/i6;->tc(Landroidx/compose/material3/i6;)J

    .line 79
    move-result-wide v8

    .line 80
    iget-object p1, p0, Landroidx/compose/material3/i6$b$b;->b:Landroidx/compose/material3/i6;

    .line 82
    invoke-static {p1}, Landroidx/compose/material3/i6;->rc(Landroidx/compose/material3/i6;)Landroidx/compose/animation/core/n;

    .line 85
    move-result-object v10

    .line 86
    iput v2, p0, Landroidx/compose/material3/i6$b$b;->a:I

    .line 88
    move-object v11, p0

    .line 89
    invoke-static/range {v3 .. v11}, Landroidx/compose/material3/t70;->C1(Landroidx/compose/material3/k;FFFZJLandroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 92
    move-result-object p1

    .line 93
    if-ne p1, v0, :cond_2

    .line 95
    return-object v0

    .line 96
    :cond_2
    :goto_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 98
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/i6$b$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/material3/i6$b$b;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/material3/i6$b$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
