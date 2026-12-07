.class final Landroidx/paging/l1$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "LivePagedList.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/paging/l1;->G(Z)V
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
    c = "androidx.paging.LivePagedList$invalidate$1"
    f = "LivePagedList.kt"
    i = {
        0x0,
        0x1,
        0x1
    }
    l = {
        0x56,
        0x5b
    }
    m = "invokeSuspend"
    n = {
        "pagingSource",
        "pagingSource",
        "lastKey"
    }
    s = {
        "L$0",
        "L$0",
        "L$1"
    }
    v = 0x1
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:Ljava/lang/Object;

.field c:I

.field final synthetic d:Landroidx/paging/l1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/paging/l1<",
            "TKey;TValue;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Landroidx/paging/l1;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/l1<",
            "TKey;TValue;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/l1$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/paging/l1$a;->d:Landroidx/paging/l1;

    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 7
    return-void
.end method


# virtual methods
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
    new-instance p1, Landroidx/paging/l1$a;

    .line 3
    iget-object v0, p0, Landroidx/paging/l1$a;->d:Landroidx/paging/l1;

    .line 5
    invoke-direct {p1, v0, p2}, Landroidx/paging/l1$a;-><init>(Landroidx/paging/l1;Lkotlin/coroutines/Continuation;)V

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
    invoke-virtual {p0, p1, p2}, Landroidx/paging/l1$a;->j(Lkotlinx/coroutines/r0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/paging/l1$a;->c:I

    .line 5
    const/4 v2, 0x0

    .line 6
    const/4 v3, 0x2

    .line 7
    const/4 v4, 0x1

    .line 8
    if-eqz v1, :cond_2

    .line 10
    if-eq v1, v4, :cond_1

    .line 12
    if-ne v1, v3, :cond_0

    .line 14
    iget-object v0, p0, Landroidx/paging/l1$a;->b:Ljava/lang/Object;

    .line 16
    iget-object v1, p0, Landroidx/paging/l1$a;->a:Ljava/lang/Object;

    .line 18
    check-cast v1, Landroidx/paging/w3;

    .line 20
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 23
    move-object v11, v0

    .line 24
    :goto_0
    move-object v4, v1

    .line 25
    goto/16 :goto_3

    .line 27
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 29
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 31
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 34
    throw p1

    .line 35
    :cond_1
    iget-object v1, p0, Landroidx/paging/l1$a;->a:Ljava/lang/Object;

    .line 37
    check-cast v1, Landroidx/paging/w3;

    .line 39
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 42
    goto :goto_1

    .line 43
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 46
    iget-object p1, p0, Landroidx/paging/l1$a;->d:Landroidx/paging/l1;

    .line 48
    invoke-static {p1}, Landroidx/paging/l1;->y(Landroidx/paging/l1;)Landroidx/paging/r2;

    .line 51
    move-result-object p1

    .line 52
    invoke-virtual {p1}, Landroidx/paging/r2;->X()Landroidx/paging/w3;

    .line 55
    move-result-object p1

    .line 56
    iget-object v1, p0, Landroidx/paging/l1$a;->d:Landroidx/paging/l1;

    .line 58
    invoke-static {v1}, Landroidx/paging/l1;->v(Landroidx/paging/l1;)Lkotlin/jvm/functions/Function0;

    .line 61
    move-result-object v1

    .line 62
    invoke-virtual {p1, v1}, Landroidx/paging/w3;->l(Lkotlin/jvm/functions/Function0;)V

    .line 65
    iget-object p1, p0, Landroidx/paging/l1$a;->d:Landroidx/paging/l1;

    .line 67
    invoke-static {p1}, Landroidx/paging/l1;->B(Landroidx/paging/l1;)Lkotlin/jvm/functions/Function0;

    .line 70
    move-result-object p1

    .line 71
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 74
    move-result-object p1

    .line 75
    check-cast p1, Landroidx/paging/w3;

    .line 77
    iget-object v1, p0, Landroidx/paging/l1$a;->d:Landroidx/paging/l1;

    .line 79
    invoke-static {v1}, Landroidx/paging/l1;->v(Landroidx/paging/l1;)Lkotlin/jvm/functions/Function0;

    .line 82
    move-result-object v1

    .line 83
    invoke-virtual {p1, v1}, Landroidx/paging/w3;->k(Lkotlin/jvm/functions/Function0;)V

    .line 86
    instance-of v1, p1, Landroidx/paging/i1;

    .line 88
    if-eqz v1, :cond_3

    .line 90
    move-object v1, p1

    .line 91
    check-cast v1, Landroidx/paging/i1;

    .line 93
    iget-object v5, p0, Landroidx/paging/l1$a;->d:Landroidx/paging/l1;

    .line 95
    invoke-static {v5}, Landroidx/paging/l1;->w(Landroidx/paging/l1;)Landroidx/paging/r2$e;

    .line 98
    move-result-object v5

    .line 99
    iget v5, v5, Landroidx/paging/r2$e;->a:I

    .line 101
    invoke-virtual {v1, v5}, Landroidx/paging/i1;->a(I)V

    .line 104
    :cond_3
    iget-object v1, p0, Landroidx/paging/l1$a;->d:Landroidx/paging/l1;

    .line 106
    invoke-static {v1}, Landroidx/paging/l1;->A(Landroidx/paging/l1;)Lkotlinx/coroutines/m0;

    .line 109
    move-result-object v1

    .line 110
    new-instance v5, Landroidx/paging/l1$a$a;

    .line 112
    iget-object v6, p0, Landroidx/paging/l1$a;->d:Landroidx/paging/l1;

    .line 114
    invoke-direct {v5, v6, v2}, Landroidx/paging/l1$a$a;-><init>(Landroidx/paging/l1;Lkotlin/coroutines/Continuation;)V

    .line 117
    iput-object p1, p0, Landroidx/paging/l1$a;->a:Ljava/lang/Object;

    .line 119
    iput v4, p0, Landroidx/paging/l1$a;->c:I

    .line 121
    invoke-static {v1, v5, p0}, Lkotlinx/coroutines/i;->h(Lkotlin/coroutines/CoroutineContext;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 124
    move-result-object v1

    .line 125
    if-ne v1, v0, :cond_4

    .line 127
    goto :goto_2

    .line 128
    :cond_4
    move-object v1, p1

    .line 129
    :goto_1
    iget-object p1, p0, Landroidx/paging/l1$a;->d:Landroidx/paging/l1;

    .line 131
    invoke-static {p1}, Landroidx/paging/l1;->y(Landroidx/paging/l1;)Landroidx/paging/r2;

    .line 134
    move-result-object p1

    .line 135
    invoke-virtual {p1}, Landroidx/paging/r2;->S()Ljava/lang/Object;

    .line 138
    move-result-object p1

    .line 139
    iget-object v4, p0, Landroidx/paging/l1$a;->d:Landroidx/paging/l1;

    .line 141
    invoke-static {v4}, Landroidx/paging/l1;->w(Landroidx/paging/l1;)Landroidx/paging/r2$e;

    .line 144
    move-result-object v4

    .line 145
    invoke-static {v4, p1}, Landroidx/paging/z2;->c(Landroidx/paging/r2$e;Ljava/lang/Object;)Landroidx/paging/w3$a;

    .line 148
    move-result-object v4

    .line 149
    iput-object v1, p0, Landroidx/paging/l1$a;->a:Ljava/lang/Object;

    .line 151
    iput-object p1, p0, Landroidx/paging/l1$a;->b:Ljava/lang/Object;

    .line 153
    iput v3, p0, Landroidx/paging/l1$a;->c:I

    .line 155
    invoke-virtual {v1, v4, p0}, Landroidx/paging/w3;->j(Landroidx/paging/w3$a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 158
    move-result-object v3

    .line 159
    if-ne v3, v0, :cond_5

    .line 161
    :goto_2
    return-object v0

    .line 162
    :cond_5
    move-object v11, p1

    .line 163
    move-object p1, v3

    .line 164
    goto/16 :goto_0

    .line 166
    :goto_3
    check-cast p1, Landroidx/paging/w3$b;

    .line 168
    instance-of v0, p1, Landroidx/paging/w3$b$b;

    .line 170
    if-eqz v0, :cond_6

    .line 172
    iget-object p1, p0, Landroidx/paging/l1$a;->d:Landroidx/paging/l1;

    .line 174
    invoke-static {p1}, Landroidx/paging/l1;->y(Landroidx/paging/l1;)Landroidx/paging/r2;

    .line 177
    move-result-object p1

    .line 178
    sget-object v0, Landroidx/paging/r1;->REFRESH:Landroidx/paging/r1;

    .line 180
    new-instance v1, Landroidx/paging/o1$c;

    .line 182
    const/4 v3, 0x0

    .line 183
    invoke-direct {v1, v3, v2}, Landroidx/paging/o1;-><init>(ZLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 186
    invoke-virtual {p1, v0, v1}, Landroidx/paging/r2;->y0(Landroidx/paging/r1;Landroidx/paging/o1;)V

    .line 189
    invoke-virtual {v4}, Landroidx/paging/w3;->h()V

    .line 192
    goto :goto_4

    .line 193
    :cond_6
    instance-of v0, p1, Landroidx/paging/w3$b$a;

    .line 195
    if-eqz v0, :cond_7

    .line 197
    iget-object v0, p0, Landroidx/paging/l1$a;->d:Landroidx/paging/l1;

    .line 199
    invoke-static {v0}, Landroidx/paging/l1;->y(Landroidx/paging/l1;)Landroidx/paging/r2;

    .line 202
    move-result-object v0

    .line 203
    sget-object v1, Landroidx/paging/r1;->REFRESH:Landroidx/paging/r1;

    .line 205
    new-instance v2, Landroidx/paging/o1$a;

    .line 207
    check-cast p1, Landroidx/paging/w3$b$a;

    .line 209
    invoke-virtual {p1}, Landroidx/paging/w3$b$a;->i()Ljava/lang/Throwable;

    .line 212
    move-result-object p1

    .line 213
    invoke-direct {v2, p1}, Landroidx/paging/o1$a;-><init>(Ljava/lang/Throwable;)V

    .line 216
    invoke-virtual {v0, v1, v2}, Landroidx/paging/r2;->y0(Landroidx/paging/r1;Landroidx/paging/o1;)V

    .line 219
    goto :goto_4

    .line 220
    :cond_7
    instance-of v0, p1, Landroidx/paging/w3$b$c;

    .line 222
    if-eqz v0, :cond_8

    .line 224
    sget-object v3, Landroidx/paging/r2;->j:Landroidx/paging/r2$d;

    .line 226
    move-object v5, p1

    .line 227
    check-cast v5, Landroidx/paging/w3$b$c;

    .line 229
    iget-object p1, p0, Landroidx/paging/l1$a;->d:Landroidx/paging/l1;

    .line 231
    invoke-static {p1}, Landroidx/paging/l1;->x(Landroidx/paging/l1;)Lkotlinx/coroutines/r0;

    .line 234
    move-result-object v6

    .line 235
    iget-object p1, p0, Landroidx/paging/l1$a;->d:Landroidx/paging/l1;

    .line 237
    invoke-static {p1}, Landroidx/paging/l1;->A(Landroidx/paging/l1;)Lkotlinx/coroutines/m0;

    .line 240
    move-result-object v7

    .line 241
    iget-object p1, p0, Landroidx/paging/l1$a;->d:Landroidx/paging/l1;

    .line 243
    invoke-static {p1}, Landroidx/paging/l1;->z(Landroidx/paging/l1;)Lkotlinx/coroutines/m0;

    .line 246
    move-result-object v8

    .line 247
    iget-object p1, p0, Landroidx/paging/l1$a;->d:Landroidx/paging/l1;

    .line 249
    invoke-static {p1}, Landroidx/paging/l1;->u(Landroidx/paging/l1;)Landroidx/paging/r2$a;

    .line 252
    move-result-object v9

    .line 253
    iget-object p1, p0, Landroidx/paging/l1$a;->d:Landroidx/paging/l1;

    .line 255
    invoke-static {p1}, Landroidx/paging/l1;->w(Landroidx/paging/l1;)Landroidx/paging/r2$e;

    .line 258
    move-result-object v10

    .line 259
    invoke-virtual/range {v3 .. v11}, Landroidx/paging/r2$d;->a(Landroidx/paging/w3;Landroidx/paging/w3$b$c;Lkotlinx/coroutines/r0;Lkotlinx/coroutines/m0;Lkotlinx/coroutines/m0;Landroidx/paging/r2$a;Landroidx/paging/r2$e;Ljava/lang/Object;)Landroidx/paging/r2;

    .line 262
    move-result-object p1

    .line 263
    iget-object v0, p0, Landroidx/paging/l1$a;->d:Landroidx/paging/l1;

    .line 265
    invoke-static {v0}, Landroidx/paging/l1;->y(Landroidx/paging/l1;)Landroidx/paging/r2;

    .line 268
    move-result-object v1

    .line 269
    invoke-static {v0, v1, p1}, Landroidx/paging/l1;->C(Landroidx/paging/l1;Landroidx/paging/r2;Landroidx/paging/r2;)V

    .line 272
    iget-object v0, p0, Landroidx/paging/l1$a;->d:Landroidx/paging/l1;

    .line 274
    invoke-static {v0, p1}, Landroidx/paging/l1;->E(Landroidx/paging/l1;Landroidx/paging/r2;)V

    .line 277
    iget-object v0, p0, Landroidx/paging/l1$a;->d:Landroidx/paging/l1;

    .line 279
    invoke-static {v0, p1}, Landroidx/paging/l1;->D(Landroidx/paging/l1;Landroidx/paging/r2;)V

    .line 282
    :goto_4
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 284
    return-object p1

    .line 285
    :cond_8
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 287
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 290
    throw p1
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
    invoke-virtual {p0, p1, p2}, Landroidx/paging/l1$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/paging/l1$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/paging/l1$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
