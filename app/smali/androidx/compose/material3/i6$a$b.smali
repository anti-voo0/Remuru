.class final Landroidx/compose/material3/i6$a$b;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "TimePicker.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/i6$a;->invoke(Landroidx/compose/ui/input/pointer/n0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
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
    value = "SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode$pointerInputDragNode$1$2$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,2144:1\n65#2:2145\n69#2:2148\n60#3:2146\n70#3:2149\n22#4:2147\n22#4:2150\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode$pointerInputDragNode$1$2$1\n*L\n1537#1:2145\n1538#1:2148\n1537#1:2146\n1538#1:2149\n1537#1:2147\n1538#1:2150\n*E\n"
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
    c = "androidx.compose.material3.ClockDialNode$pointerInputDragNode$1$2$1"
    f = "TimePicker.kt"
    i = {}
    l = {
        0x603
    }
    m = "invokeSuspend"
    n = {}
    s = {}
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTimePicker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode$pointerInputDragNode$1$2$1\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/Offset\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 InlineClassHelper.jvm.kt\nandroidx/compose/ui/util/InlineClassHelper_jvmKt\n*L\n1#1,2144:1\n65#2:2145\n69#2:2148\n60#3:2146\n70#3:2149\n22#4:2147\n22#4:2150\n*S KotlinDebug\n*F\n+ 1 TimePicker.kt\nandroidx/compose/material3/ClockDialNode$pointerInputDragNode$1$2$1\n*L\n1537#1:2145\n1538#1:2148\n1537#1:2146\n1538#1:2149\n1537#1:2147\n1538#1:2150\n*E\n"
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
            "Landroidx/compose/material3/i6$a$b;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/material3/i6$a$b;->b:Landroidx/compose/material3/i6;

    .line 3
    iput-object p2, p0, Landroidx/compose/material3/i6$a$b;->c:Lo0/g;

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
    new-instance p1, Landroidx/compose/material3/i6$a$b;

    .line 3
    iget-object v0, p0, Landroidx/compose/material3/i6$a$b;->b:Landroidx/compose/material3/i6;

    .line 5
    iget-object v1, p0, Landroidx/compose/material3/i6$a$b;->c:Lo0/g;

    .line 7
    invoke-direct {p1, v0, v1, p2}, Landroidx/compose/material3/i6$a$b;-><init>(Landroidx/compose/material3/i6;Lo0/g;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/i6$a$b;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .prologue
    .line 1
    sget-object v7, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v0, p0, Landroidx/compose/material3/i6$a$b;->a:I

    .line 5
    const/4 v1, 0x1

    .line 6
    if-eqz v0, :cond_1

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 13
    goto/16 :goto_0

    .line 15
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 17
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 22
    throw v0

    .line 23
    :cond_1
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 26
    iget-object v0, p0, Landroidx/compose/material3/i6$a$b;->b:Landroidx/compose/material3/i6;

    .line 28
    invoke-static {v0}, Landroidx/compose/material3/i6;->vc(Landroidx/compose/material3/i6;)F

    .line 31
    move-result v2

    .line 32
    iget-object v3, p0, Landroidx/compose/material3/i6$a$b;->c:Lo0/g;

    .line 34
    invoke-virtual {v3}, Lo0/g;->B()J

    .line 37
    move-result-wide v5

    .line 38
    const/16 v3, 0x20

    .line 40
    shr-long/2addr v5, v3

    .line 41
    long-to-int v5, v5

    .line 42
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 45
    move-result v5

    .line 46
    add-float/2addr v5, v2

    .line 47
    invoke-static {v0, v5}, Landroidx/compose/material3/i6;->yc(Landroidx/compose/material3/i6;F)V

    .line 50
    iget-object v0, p0, Landroidx/compose/material3/i6$a$b;->b:Landroidx/compose/material3/i6;

    .line 52
    invoke-static {v0}, Landroidx/compose/material3/i6;->wc(Landroidx/compose/material3/i6;)F

    .line 55
    move-result v2

    .line 56
    iget-object v5, p0, Landroidx/compose/material3/i6$a$b;->c:Lo0/g;

    .line 58
    invoke-virtual {v5}, Lo0/g;->B()J

    .line 61
    move-result-wide v5

    .line 62
    const-wide v8, 0xffffffffL

    .line 67
    and-long/2addr v5, v8

    .line 68
    long-to-int v5, v5

    .line 69
    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 72
    move-result v5

    .line 73
    add-float/2addr v5, v2

    .line 74
    invoke-static {v0, v5}, Landroidx/compose/material3/i6;->zc(Landroidx/compose/material3/i6;F)V

    .line 77
    iget-object v0, p0, Landroidx/compose/material3/i6$a$b;->b:Landroidx/compose/material3/i6;

    .line 79
    invoke-static {v0}, Landroidx/compose/material3/i6;->xc(Landroidx/compose/material3/i6;)Landroidx/compose/material3/k;

    .line 82
    move-result-object v0

    .line 83
    iget-object v2, p0, Landroidx/compose/material3/i6$a$b;->b:Landroidx/compose/material3/i6;

    .line 85
    invoke-static {v2}, Landroidx/compose/material3/i6;->wc(Landroidx/compose/material3/i6;)F

    .line 88
    move-result v2

    .line 89
    iget-object v5, p0, Landroidx/compose/material3/i6$a$b;->b:Landroidx/compose/material3/i6;

    .line 91
    invoke-static {v5}, Landroidx/compose/material3/i6;->tc(Landroidx/compose/material3/i6;)J

    .line 94
    move-result-wide v5

    .line 95
    and-long/2addr v5, v8

    .line 96
    long-to-int v5, v5

    .line 97
    int-to-float v5, v5

    .line 98
    sub-float/2addr v2, v5

    .line 99
    iget-object v5, p0, Landroidx/compose/material3/i6$a$b;->b:Landroidx/compose/material3/i6;

    .line 101
    invoke-static {v5}, Landroidx/compose/material3/i6;->vc(Landroidx/compose/material3/i6;)F

    .line 104
    move-result v5

    .line 105
    iget-object v6, p0, Landroidx/compose/material3/i6$a$b;->b:Landroidx/compose/material3/i6;

    .line 107
    invoke-static {v6}, Landroidx/compose/material3/i6;->tc(Landroidx/compose/material3/i6;)J

    .line 110
    move-result-wide v8

    .line 111
    shr-long/2addr v8, v3

    .line 112
    long-to-int v3, v8

    .line 113
    int-to-float v3, v3

    .line 114
    sub-float/2addr v5, v3

    .line 115
    invoke-static {v2, v5}, Landroidx/compose/material3/t70;->q1(FF)F

    .line 118
    move-result v2

    .line 119
    iget-object v3, p0, Landroidx/compose/material3/i6$a$b;->b:Landroidx/compose/material3/i6;

    .line 121
    invoke-static {v3}, Landroidx/compose/material3/i6;->rc(Landroidx/compose/material3/i6;)Landroidx/compose/animation/core/n;

    .line 124
    move-result-object v3

    .line 125
    iput v1, p0, Landroidx/compose/material3/i6$a$b;->a:I

    .line 127
    move v1, v2

    .line 128
    move-object v2, v3

    .line 129
    const/4 v3, 0x0

    .line 130
    const/4 v5, 0x4

    .line 131
    const/4 v6, 0x0

    .line 132
    move-object v4, p0

    .line 133
    invoke-static/range {v0 .. v6}, Landroidx/compose/material3/k;->D(Landroidx/compose/material3/k;FLandroidx/compose/animation/core/n;ZLkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 136
    move-result-object v0

    .line 137
    if-ne v0, v7, :cond_2

    .line 139
    return-object v7

    .line 140
    :cond_2
    :goto_0
    iget-object v0, p0, Landroidx/compose/material3/i6$a$b;->b:Landroidx/compose/material3/i6;

    .line 142
    invoke-static {v0}, Landroidx/compose/material3/i6;->xc(Landroidx/compose/material3/i6;)Landroidx/compose/material3/k;

    .line 145
    move-result-object v5

    .line 146
    iget-object v0, p0, Landroidx/compose/material3/i6$a$b;->b:Landroidx/compose/material3/i6;

    .line 148
    invoke-static {v0}, Landroidx/compose/material3/i6;->vc(Landroidx/compose/material3/i6;)F

    .line 151
    move-result v6

    .line 152
    iget-object v0, p0, Landroidx/compose/material3/i6$a$b;->b:Landroidx/compose/material3/i6;

    .line 154
    invoke-static {v0}, Landroidx/compose/material3/i6;->wc(Landroidx/compose/material3/i6;)F

    .line 157
    move-result v7

    .line 158
    iget-object v0, p0, Landroidx/compose/material3/i6$a$b;->b:Landroidx/compose/material3/i6;

    .line 160
    invoke-static {v0}, Landroidx/compose/material3/i6;->uc(Landroidx/compose/material3/i6;)F

    .line 163
    move-result v8

    .line 164
    iget-object v0, p0, Landroidx/compose/material3/i6$a$b;->b:Landroidx/compose/material3/i6;

    .line 166
    invoke-static {v0}, Landroidx/compose/material3/i6;->tc(Landroidx/compose/material3/i6;)J

    .line 169
    move-result-wide v9

    .line 170
    invoke-static/range {v5 .. v10}, Landroidx/compose/material3/t70;->B1(Landroidx/compose/material3/i80;FFFJ)V

    .line 173
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 175
    return-object v0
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
    invoke-virtual {p0, p1, p2}, Landroidx/compose/material3/i6$a$b;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/compose/material3/i6$a$b;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/compose/material3/i6$a$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
