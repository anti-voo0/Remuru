.class public final Landroidx/paging/k$d$a;
.super Ljava/lang/Object;
.source "Emitters.kt"

# interfaces
.implements Lkotlinx/coroutines/flow/j;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/paging/k$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lkotlinx/coroutines/flow/j;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$transform$1$1\n+ 2 AsyncPagingDataDiffer.kt\nandroidx/paging/AsyncPagingDataDiffer\n*L\n1#1,38:1\n519#2,6:39\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$transform$1$1\n+ 2 AsyncPagingDataDiffer.kt\nandroidx/paging/AsyncPagingDataDiffer\n*L\n1#1,38:1\n519#2,6:39\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:Lkotlinx/coroutines/flow/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/j<",
            "Landroidx/paging/t;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic b:Landroidx/paging/k;


# direct methods
.method public constructor <init>(Lkotlinx/coroutines/flow/j;Landroidx/paging/k;)V
    .locals 0

    .prologue
    .line 1
    iput-object p2, p0, Landroidx/paging/k$d$a;->b:Landroidx/paging/k;

    .line 3
    iput-object p1, p0, Landroidx/paging/k$d$a;->a:Lkotlinx/coroutines/flow/j;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public final emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    instance-of v0, p2, Landroidx/paging/k$d$a$a;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    move-object v0, p2

    .line 6
    check-cast v0, Landroidx/paging/k$d$a$a;

    .line 8
    iget v1, v0, Landroidx/paging/k$d$a$a;->b:I

    .line 10
    const/high16 v2, -0x80000000

    .line 12
    and-int v3, v1, v2

    .line 14
    if-eqz v3, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, v0, Landroidx/paging/k$d$a$a;->b:I

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    new-instance v0, Landroidx/paging/k$d$a$a;

    .line 22
    invoke-direct {v0, p0, p2}, Landroidx/paging/k$d$a$a;-><init>(Landroidx/paging/k$d$a;Lkotlin/coroutines/Continuation;)V

    .line 25
    :goto_0
    iget-object p2, v0, Landroidx/paging/k$d$a$a;->a:Ljava/lang/Object;

    .line 27
    sget-object v1, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 29
    iget v2, v0, Landroidx/paging/k$d$a$a;->b:I

    .line 31
    const/4 v3, 0x3

    .line 32
    const/4 v4, 0x1

    .line 33
    const/4 v5, 0x0

    .line 34
    const/4 v6, 0x2

    .line 35
    if-eqz v2, :cond_4

    .line 37
    if-eq v2, v4, :cond_3

    .line 39
    if-eq v2, v6, :cond_2

    .line 41
    if-ne v2, v3, :cond_1

    .line 43
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 46
    goto/16 :goto_4

    .line 48
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 50
    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 52
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 55
    throw p1

    .line 56
    :cond_2
    iget-object p1, v0, Landroidx/paging/k$d$a$a;->e:Ljava/lang/Object;

    .line 58
    check-cast p1, Lkotlinx/coroutines/flow/j;

    .line 60
    iget-object v2, v0, Landroidx/paging/k$d$a$a;->d:Ljava/lang/Object;

    .line 62
    check-cast v2, Landroidx/paging/t;

    .line 64
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 67
    goto :goto_2

    .line 68
    :cond_3
    iget-object p1, v0, Landroidx/paging/k$d$a$a;->e:Ljava/lang/Object;

    .line 70
    check-cast p1, Lkotlinx/coroutines/flow/j;

    .line 72
    iget-object v2, v0, Landroidx/paging/k$d$a$a;->d:Ljava/lang/Object;

    .line 74
    check-cast v2, Landroidx/paging/t;

    .line 76
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 79
    goto :goto_1

    .line 80
    :cond_4
    invoke-static {p2}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 83
    iget-object p2, p0, Landroidx/paging/k$d$a;->a:Lkotlinx/coroutines/flow/j;

    .line 85
    check-cast p1, Landroidx/paging/t;

    .line 87
    iget-object v2, p0, Landroidx/paging/k$d$a;->b:Landroidx/paging/k;

    .line 89
    invoke-virtual {v2}, Landroidx/paging/k;->o()Lkotlinx/coroutines/flow/i0;

    .line 92
    move-result-object v2

    .line 93
    invoke-interface {v2}, Lkotlinx/coroutines/flow/i0;->getValue()Ljava/lang/Object;

    .line 96
    move-result-object v2

    .line 97
    check-cast v2, Ljava/lang/Boolean;

    .line 99
    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    .line 102
    move-result v2

    .line 103
    if-eqz v2, :cond_7

    .line 105
    iput-object p1, v0, Landroidx/paging/k$d$a$a;->d:Ljava/lang/Object;

    .line 107
    iput-object p2, v0, Landroidx/paging/k$d$a$a;->e:Ljava/lang/Object;

    .line 109
    iput v4, v0, Landroidx/paging/k$d$a$a;->b:I

    .line 111
    invoke-static {v0}, Lkotlinx/coroutines/c4;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 114
    move-result-object v2

    .line 115
    if-ne v2, v1, :cond_5

    .line 117
    goto :goto_3

    .line 118
    :cond_5
    move-object v2, p1

    .line 119
    move-object p1, p2

    .line 120
    :goto_1
    iget-object p2, p0, Landroidx/paging/k$d$a;->b:Landroidx/paging/k;

    .line 122
    invoke-virtual {p2}, Landroidx/paging/k;->o()Lkotlinx/coroutines/flow/i0;

    .line 125
    move-result-object p2

    .line 126
    new-instance v4, Landroidx/paging/k$b;

    .line 128
    invoke-direct {v4, v6, v5}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 131
    iput-object v2, v0, Landroidx/paging/k$d$a$a;->d:Ljava/lang/Object;

    .line 133
    iput-object p1, v0, Landroidx/paging/k$d$a$a;->e:Ljava/lang/Object;

    .line 135
    iput v6, v0, Landroidx/paging/k$d$a$a;->b:I

    .line 137
    invoke-static {p2, v4, v0}, Lkotlinx/coroutines/flow/k;->x0(Lkotlinx/coroutines/flow/i;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 140
    move-result-object p2

    .line 141
    if-ne p2, v1, :cond_6

    .line 143
    goto :goto_3

    .line 144
    :cond_6
    :goto_2
    move-object p2, p1

    .line 145
    move-object p1, v2

    .line 146
    :cond_7
    iput-object v5, v0, Landroidx/paging/k$d$a$a;->d:Ljava/lang/Object;

    .line 148
    iput-object v5, v0, Landroidx/paging/k$d$a$a;->e:Ljava/lang/Object;

    .line 150
    iput v3, v0, Landroidx/paging/k$d$a$a;->b:I

    .line 152
    invoke-interface {p2, p1, v0}, Lkotlinx/coroutines/flow/j;->emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 155
    move-result-object p1

    .line 156
    if-ne p1, v1, :cond_8

    .line 158
    :goto_3
    return-object v1

    .line 159
    :cond_8
    :goto_4
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 161
    return-object p1
.end method
