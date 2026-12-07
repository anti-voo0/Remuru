.class final Lcoil3/network/m$e;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "NetworkFetcher.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcoil3/network/m;->a(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Lcoil3/network/q;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Lcoil3/fetch/o;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lcoil3/network/q;",
        "response",
        "Lcoil3/fetch/o;",
        "<anonymous>",
        "(Lcoil3/network/q;)Lcoil3/fetch/o;"
    }
    k = 0x3
    mv = {
        0x2,
        0x0,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "coil3.network.NetworkFetcher$fetch$fetchResult$1"
    f = "NetworkFetcher.kt"
    i = {
        0x0,
        0x1
    }
    l = {
        0x4c,
        0x57
    }
    m = "invokeSuspend"
    n = {
        "response",
        "response"
    }
    s = {
        "L$0",
        "L$0"
    }
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:I

.field synthetic c:Ljava/lang/Object;

.field final synthetic d:Lkotlin/jvm/internal/Ref$ObjectRef;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Lcoil3/disk/a$c;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Lcoil3/network/m;

.field final synthetic f:Lkotlin/jvm/internal/Ref$ObjectRef;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Lcoil3/network/q;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic g:Lcoil3/network/o;


# direct methods
.method constructor <init>(Lkotlin/jvm/internal/Ref$ObjectRef;Lcoil3/network/m;Lkotlin/jvm/internal/Ref$ObjectRef;Lcoil3/network/o;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Lcoil3/disk/a$c;",
            ">;",
            "Lcoil3/network/m;",
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Lcoil3/network/q;",
            ">;",
            "Lcoil3/network/o;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcoil3/network/m$e;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcoil3/network/m$e;->d:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3
    iput-object p2, p0, Lcoil3/network/m$e;->e:Lcoil3/network/m;

    .line 5
    iput-object p3, p0, Lcoil3/network/m$e;->f:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 7
    iput-object p4, p0, Lcoil3/network/m$e;->g:Lcoil3/network/o;

    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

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
    new-instance v0, Lcoil3/network/m$e;

    .line 3
    iget-object v1, p0, Lcoil3/network/m$e;->d:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 5
    iget-object v2, p0, Lcoil3/network/m$e;->e:Lcoil3/network/m;

    .line 7
    iget-object v3, p0, Lcoil3/network/m$e;->f:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 9
    iget-object v4, p0, Lcoil3/network/m$e;->g:Lcoil3/network/o;

    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Lcoil3/network/m$e;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Lcoil3/network/m;Lkotlin/jvm/internal/Ref$ObjectRef;Lcoil3/network/o;Lkotlin/coroutines/Continuation;)V

    .line 15
    iput-object p1, v0, Lcoil3/network/m$e;->c:Ljava/lang/Object;

    .line 17
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lcoil3/network/q;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Lcoil3/network/m$e;->j(Lcoil3/network/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Lcoil3/network/m$e;->b:I

    .line 5
    const-string v2, "Content-Type"

    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x1

    .line 9
    const/4 v5, 0x0

    .line 10
    if-eqz v1, :cond_2

    .line 12
    if-eq v1, v4, :cond_1

    .line 14
    if-ne v1, v3, :cond_0

    .line 16
    iget-object v0, p0, Lcoil3/network/m$e;->c:Ljava/lang/Object;

    .line 18
    check-cast v0, Lcoil3/network/q;

    .line 20
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 23
    move-object v11, p0

    .line 24
    goto/16 :goto_2

    .line 26
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 28
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 30
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    throw p1

    .line 34
    :cond_1
    iget-object v1, p0, Lcoil3/network/m$e;->a:Ljava/lang/Object;

    .line 36
    check-cast v1, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 38
    iget-object v4, p0, Lcoil3/network/m$e;->c:Ljava/lang/Object;

    .line 40
    check-cast v4, Lcoil3/network/q;

    .line 42
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 45
    move-object v11, p0

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 50
    iget-object p1, p0, Lcoil3/network/m$e;->c:Ljava/lang/Object;

    .line 52
    move-object v10, p1

    .line 53
    check-cast v10, Lcoil3/network/q;

    .line 55
    iget-object v1, p0, Lcoil3/network/m$e;->d:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 57
    iget-object v6, p0, Lcoil3/network/m$e;->e:Lcoil3/network/m;

    .line 59
    iget-object p1, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 61
    move-object v7, p1

    .line 62
    check-cast v7, Lcoil3/disk/a$c;

    .line 64
    iget-object p1, p0, Lcoil3/network/m$e;->f:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 66
    iget-object p1, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 68
    move-object v8, p1

    .line 69
    check-cast v8, Lcoil3/network/q;

    .line 71
    iget-object v9, p0, Lcoil3/network/m$e;->g:Lcoil3/network/o;

    .line 73
    iput-object v10, p0, Lcoil3/network/m$e;->c:Ljava/lang/Object;

    .line 75
    iput-object v1, p0, Lcoil3/network/m$e;->a:Ljava/lang/Object;

    .line 77
    iput v4, p0, Lcoil3/network/m$e;->b:I

    .line 79
    move-object v11, p0

    .line 80
    invoke-static/range {v6 .. v11}, Lcoil3/network/m;->h(Lcoil3/network/m;Lcoil3/disk/a$c;Lcoil3/network/q;Lcoil3/network/o;Lcoil3/network/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 83
    move-result-object p1

    .line 84
    if-ne p1, v0, :cond_3

    .line 86
    goto :goto_1

    .line 87
    :cond_3
    move-object v4, v10

    .line 88
    :goto_0
    iput-object p1, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 90
    iget-object p1, v11, Lcoil3/network/m$e;->d:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 92
    iget-object p1, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 94
    if-eqz p1, :cond_5

    .line 96
    iget-object v0, v11, Lcoil3/network/m$e;->f:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 98
    iget-object v1, v11, Lcoil3/network/m$e;->e:Lcoil3/network/m;

    .line 100
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 103
    check-cast p1, Lcoil3/disk/a$c;

    .line 105
    invoke-static {v1, p1}, Lcoil3/network/m;->g(Lcoil3/network/m;Lcoil3/disk/a$c;)Lcoil3/network/q;

    .line 108
    move-result-object p1

    .line 109
    iput-object p1, v0, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 111
    new-instance p1, Lcoil3/fetch/o;

    .line 113
    iget-object v0, v11, Lcoil3/network/m$e;->e:Lcoil3/network/m;

    .line 115
    iget-object v1, v11, Lcoil3/network/m$e;->d:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 117
    iget-object v1, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 119
    invoke-static {v1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 122
    check-cast v1, Lcoil3/disk/a$c;

    .line 124
    invoke-static {v0, v1}, Lcoil3/network/m;->d(Lcoil3/network/m;Lcoil3/disk/a$c;)Lcoil3/decode/u;

    .line 127
    move-result-object v0

    .line 128
    iget-object v1, v11, Lcoil3/network/m$e;->e:Lcoil3/network/m;

    .line 130
    invoke-static {v1}, Lcoil3/network/m;->c(Lcoil3/network/m;)Ljava/lang/String;

    .line 133
    move-result-object v3

    .line 134
    iget-object v4, v11, Lcoil3/network/m$e;->f:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 136
    iget-object v4, v4, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 138
    check-cast v4, Lcoil3/network/q;

    .line 140
    if-eqz v4, :cond_4

    .line 142
    invoke-virtual {v4}, Lcoil3/network/q;->f()Lcoil3/network/n;

    .line 145
    move-result-object v4

    .line 146
    if-eqz v4, :cond_4

    .line 148
    invoke-virtual {v4, v2}, Lcoil3/network/n;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 151
    move-result-object v5

    .line 152
    :cond_4
    invoke-virtual {v1, v3, v5}, Lcoil3/network/m;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 155
    move-result-object v1

    .line 156
    sget-object v2, Lcoil3/decode/h;->NETWORK:Lcoil3/decode/h;

    .line 158
    invoke-direct {p1, v0, v1, v2}, Lcoil3/fetch/o;-><init>(Lcoil3/decode/u;Ljava/lang/String;Lcoil3/decode/h;)V

    .line 161
    return-object p1

    .line 162
    :cond_5
    invoke-static {v4}, Lcoil3/network/internal/e;->f(Lcoil3/network/q;)Lcoil3/network/r;

    .line 165
    move-result-object p1

    .line 166
    iput-object v4, v11, Lcoil3/network/m$e;->c:Ljava/lang/Object;

    .line 168
    iput-object v5, v11, Lcoil3/network/m$e;->a:Ljava/lang/Object;

    .line 170
    iput v3, v11, Lcoil3/network/m$e;->b:I

    .line 172
    invoke-static {p1, p0}, Lcoil3/network/internal/e;->e(Lcoil3/network/r;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 175
    move-result-object p1

    .line 176
    if-ne p1, v0, :cond_6

    .line 178
    :goto_1
    return-object v0

    .line 179
    :cond_6
    move-object v0, v4

    .line 180
    :goto_2
    check-cast p1, Lokio/l;

    .line 182
    invoke-virtual {p1}, Lokio/l;->size()J

    .line 185
    move-result-wide v3

    .line 186
    const-wide/16 v6, 0x0

    .line 188
    cmp-long v1, v3, v6

    .line 190
    if-lez v1, :cond_7

    .line 192
    new-instance v1, Lcoil3/fetch/o;

    .line 194
    iget-object v3, v11, Lcoil3/network/m$e;->e:Lcoil3/network/m;

    .line 196
    invoke-static {v3, p1}, Lcoil3/network/m;->e(Lcoil3/network/m;Lokio/l;)Lcoil3/decode/u;

    .line 199
    move-result-object p1

    .line 200
    iget-object v3, v11, Lcoil3/network/m$e;->e:Lcoil3/network/m;

    .line 202
    invoke-static {v3}, Lcoil3/network/m;->c(Lcoil3/network/m;)Ljava/lang/String;

    .line 205
    move-result-object v4

    .line 206
    invoke-virtual {v0}, Lcoil3/network/q;->f()Lcoil3/network/n;

    .line 209
    move-result-object v0

    .line 210
    invoke-virtual {v0, v2}, Lcoil3/network/n;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 213
    move-result-object v0

    .line 214
    invoke-virtual {v3, v4, v0}, Lcoil3/network/m;->l(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 217
    move-result-object v0

    .line 218
    sget-object v2, Lcoil3/decode/h;->NETWORK:Lcoil3/decode/h;

    .line 220
    invoke-direct {v1, p1, v0, v2}, Lcoil3/fetch/o;-><init>(Lcoil3/decode/u;Ljava/lang/String;Lcoil3/decode/h;)V

    .line 223
    return-object v1

    .line 224
    :cond_7
    return-object v5
.end method

.method public final j(Lcoil3/network/q;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcoil3/network/q;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lcoil3/fetch/o;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Lcoil3/network/m$e;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lcoil3/network/m$e;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Lcoil3/network/m$e;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
