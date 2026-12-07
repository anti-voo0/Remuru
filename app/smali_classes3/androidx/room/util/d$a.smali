.class public final Landroidx/room/util/d$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "DBUtil.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/room/util/d;->c(Landroidx/room/u1;ZZLkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/room/v2;",
        "Lkotlin/coroutines/Continuation<",
        "-TR;>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nDBUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt$internalPerform$2\n*L\n1#1,171:1\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n"
    }
    d2 = {
        "R",
        "Landroidx/room/v2;",
        "transactor",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.room.util.DBUtil__DBUtilKt$internalPerform$2"
    f = "DBUtil.kt"
    i = {
        0x0,
        0x0,
        0x1,
        0x1,
        0x2,
        0x3
    }
    l = {
        0x38,
        0x39,
        0x3b,
        0x3c,
        0x41
    }
    m = "invokeSuspend"
    n = {
        "transactor",
        "type",
        "transactor",
        "type",
        "transactor",
        "result"
    }
    s = {
        "L$0",
        "L$1",
        "L$0",
        "L$1",
        "L$0",
        "L$0"
    }
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nDBUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DBUtil.kt\nandroidx/room/util/DBUtil__DBUtilKt$internalPerform$2\n*L\n1#1,171:1\n*E\n"
    }
.end annotation


# instance fields
.field a:Ljava/lang/Object;

.field b:I

.field synthetic c:Ljava/lang/Object;

.field final synthetic d:Z

.field final synthetic e:Z

.field final synthetic f:Landroidx/room/u1;

.field final synthetic g:Lkotlin/jvm/functions/Function2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function2<",
            "Landroidx/room/b1;",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(ZZLandroidx/room/u1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ",
            "Landroidx/room/u1;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/room/b1;",
            "-",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;+",
            "Ljava/lang/Object;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/room/util/d$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/room/util/d$a;->d:Z

    .line 3
    iput-boolean p2, p0, Landroidx/room/util/d$a;->e:Z

    .line 5
    iput-object p3, p0, Landroidx/room/util/d$a;->f:Landroidx/room/u1;

    .line 7
    iput-object p4, p0, Landroidx/room/util/d$a;->g:Lkotlin/jvm/functions/Function2;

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
    new-instance v0, Landroidx/room/util/d$a;

    .line 3
    iget-boolean v1, p0, Landroidx/room/util/d$a;->d:Z

    .line 5
    iget-boolean v2, p0, Landroidx/room/util/d$a;->e:Z

    .line 7
    iget-object v3, p0, Landroidx/room/util/d$a;->f:Landroidx/room/u1;

    .line 9
    iget-object v4, p0, Landroidx/room/util/d$a;->g:Lkotlin/jvm/functions/Function2;

    .line 11
    move-object v5, p2

    .line 12
    invoke-direct/range {v0 .. v5}, Landroidx/room/util/d$a;-><init>(ZZLandroidx/room/u1;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)V

    .line 15
    iput-object p1, v0, Landroidx/room/util/d$a;->c:Ljava/lang/Object;

    .line 17
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/room/v2;

    .line 3
    check-cast p2, Lkotlin/coroutines/Continuation;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/room/util/d$a;->j(Landroidx/room/v2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v1, p0, Landroidx/room/util/d$a;->b:I

    .line 5
    const/4 v2, 0x5

    .line 6
    const/4 v3, 0x4

    .line 7
    const/4 v4, 0x3

    .line 8
    const/4 v5, 0x2

    .line 9
    const/4 v6, 0x1

    .line 10
    if-eqz v1, :cond_5

    .line 12
    if-eq v1, v6, :cond_4

    .line 14
    if-eq v1, v5, :cond_3

    .line 16
    if-eq v1, v4, :cond_2

    .line 18
    if-eq v1, v3, :cond_1

    .line 20
    if-ne v1, v2, :cond_0

    .line 22
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 25
    return-object p1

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
    iget-object v0, p0, Landroidx/room/util/d$a;->c:Ljava/lang/Object;

    .line 36
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 39
    goto/16 :goto_5

    .line 41
    :cond_2
    iget-object v1, p0, Landroidx/room/util/d$a;->c:Ljava/lang/Object;

    .line 43
    check-cast v1, Landroidx/room/v2;

    .line 45
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 48
    goto/16 :goto_4

    .line 50
    :cond_3
    iget-object v1, p0, Landroidx/room/util/d$a;->a:Ljava/lang/Object;

    .line 52
    check-cast v1, Landroidx/room/v2$a;

    .line 54
    iget-object v2, p0, Landroidx/room/util/d$a;->c:Ljava/lang/Object;

    .line 56
    check-cast v2, Landroidx/room/v2;

    .line 58
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 61
    goto :goto_2

    .line 62
    :cond_4
    iget-object v1, p0, Landroidx/room/util/d$a;->a:Ljava/lang/Object;

    .line 64
    check-cast v1, Landroidx/room/v2$a;

    .line 66
    iget-object v2, p0, Landroidx/room/util/d$a;->c:Ljava/lang/Object;

    .line 68
    check-cast v2, Landroidx/room/v2;

    .line 70
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 73
    goto :goto_1

    .line 74
    :cond_5
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 77
    iget-object p1, p0, Landroidx/room/util/d$a;->c:Ljava/lang/Object;

    .line 79
    check-cast p1, Landroidx/room/v2;

    .line 81
    iget-boolean v1, p0, Landroidx/room/util/d$a;->d:Z

    .line 83
    if-eqz v1, :cond_e

    .line 85
    iget-boolean v1, p0, Landroidx/room/util/d$a;->e:Z

    .line 87
    if-eqz v1, :cond_6

    .line 89
    sget-object v2, Landroidx/room/v2$a;->DEFERRED:Landroidx/room/v2$a;

    .line 91
    goto :goto_0

    .line 92
    :cond_6
    sget-object v2, Landroidx/room/v2$a;->IMMEDIATE:Landroidx/room/v2$a;

    .line 94
    :goto_0
    if-nez v1, :cond_9

    .line 96
    iput-object p1, p0, Landroidx/room/util/d$a;->c:Ljava/lang/Object;

    .line 98
    iput-object v2, p0, Landroidx/room/util/d$a;->a:Ljava/lang/Object;

    .line 100
    iput v6, p0, Landroidx/room/util/d$a;->b:I

    .line 102
    invoke-interface {p1, p0}, Landroidx/room/v2;->e(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 105
    move-result-object v1

    .line 106
    if-ne v1, v0, :cond_7

    .line 108
    goto/16 :goto_6

    .line 110
    :cond_7
    move-object v7, v2

    .line 111
    move-object v2, p1

    .line 112
    move-object p1, v1

    .line 113
    move-object v1, v7

    .line 114
    :goto_1
    check-cast p1, Ljava/lang/Boolean;

    .line 116
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 119
    move-result p1

    .line 120
    if-nez p1, :cond_8

    .line 122
    iget-object p1, p0, Landroidx/room/util/d$a;->f:Landroidx/room/u1;

    .line 124
    invoke-virtual {p1}, Landroidx/room/u1;->y()Landroidx/room/s0;

    .line 127
    move-result-object p1

    .line 128
    iput-object v2, p0, Landroidx/room/util/d$a;->c:Ljava/lang/Object;

    .line 130
    iput-object v1, p0, Landroidx/room/util/d$a;->a:Ljava/lang/Object;

    .line 132
    iput v5, p0, Landroidx/room/util/d$a;->b:I

    .line 134
    invoke-virtual {p1, p0}, Landroidx/room/s0;->L(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 137
    move-result-object p1

    .line 138
    if-ne p1, v0, :cond_8

    .line 140
    goto :goto_6

    .line 141
    :cond_8
    :goto_2
    move-object v7, v2

    .line 142
    move-object v2, v1

    .line 143
    move-object v1, v7

    .line 144
    goto :goto_3

    .line 145
    :cond_9
    move-object v1, p1

    .line 146
    :goto_3
    new-instance p1, Landroidx/room/util/d$a$a;

    .line 148
    iget-object v5, p0, Landroidx/room/util/d$a;->g:Lkotlin/jvm/functions/Function2;

    .line 150
    const/4 v6, 0x0

    .line 151
    invoke-direct {p1, v5, v6}, Landroidx/room/util/d$a$a;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)V

    .line 154
    iput-object v1, p0, Landroidx/room/util/d$a;->c:Ljava/lang/Object;

    .line 156
    iput-object v6, p0, Landroidx/room/util/d$a;->a:Ljava/lang/Object;

    .line 158
    iput v4, p0, Landroidx/room/util/d$a;->b:I

    .line 160
    invoke-interface {v1, v2, p1, p0}, Landroidx/room/v2;->d(Landroidx/room/v2$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 163
    move-result-object p1

    .line 164
    if-ne p1, v0, :cond_a

    .line 166
    goto :goto_6

    .line 167
    :cond_a
    :goto_4
    iget-boolean v2, p0, Landroidx/room/util/d$a;->e:Z

    .line 169
    if-nez v2, :cond_d

    .line 171
    iput-object p1, p0, Landroidx/room/util/d$a;->c:Ljava/lang/Object;

    .line 173
    iput v3, p0, Landroidx/room/util/d$a;->b:I

    .line 175
    invoke-interface {v1, p0}, Landroidx/room/v2;->e(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 178
    move-result-object v1

    .line 179
    if-ne v1, v0, :cond_b

    .line 181
    goto :goto_6

    .line 182
    :cond_b
    move-object v0, p1

    .line 183
    move-object p1, v1

    .line 184
    :goto_5
    check-cast p1, Ljava/lang/Boolean;

    .line 186
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 189
    move-result p1

    .line 190
    if-nez p1, :cond_c

    .line 192
    iget-object p1, p0, Landroidx/room/util/d$a;->f:Landroidx/room/u1;

    .line 194
    invoke-virtual {p1}, Landroidx/room/u1;->y()Landroidx/room/s0;

    .line 197
    move-result-object p1

    .line 198
    invoke-virtual {p1}, Landroidx/room/s0;->E()V

    .line 201
    :cond_c
    return-object v0

    .line 202
    :cond_d
    return-object p1

    .line 203
    :cond_e
    iget-object v1, p0, Landroidx/room/util/d$a;->g:Lkotlin/jvm/functions/Function2;

    .line 205
    iput v2, p0, Landroidx/room/util/d$a;->b:I

    .line 207
    invoke-interface {v1, p1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 210
    move-result-object p1

    .line 211
    if-ne p1, v0, :cond_f

    .line 213
    :goto_6
    return-object v0

    .line 214
    :cond_f
    return-object p1
.end method

.method public final j(Landroidx/room/v2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/room/v2;",
            "Lkotlin/coroutines/Continuation<",
            "-TR;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/room/util/d$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/room/util/d$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/room/util/d$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method

.method public final l(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/room/util/d$a;->c:Ljava/lang/Object;

    .line 3
    check-cast p1, Landroidx/room/v2;

    .line 5
    iget-boolean v0, p0, Landroidx/room/util/d$a;->d:Z

    .line 7
    if-eqz v0, :cond_3

    .line 9
    iget-boolean v0, p0, Landroidx/room/util/d$a;->e:Z

    .line 11
    if-eqz v0, :cond_0

    .line 13
    sget-object v1, Landroidx/room/v2$a;->DEFERRED:Landroidx/room/v2$a;

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget-object v1, Landroidx/room/v2$a;->IMMEDIATE:Landroidx/room/v2$a;

    .line 18
    :goto_0
    if-nez v0, :cond_1

    .line 20
    invoke-interface {p1, p0}, Landroidx/room/v2;->e(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 23
    move-result-object v0

    .line 24
    check-cast v0, Ljava/lang/Boolean;

    .line 26
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_1

    .line 32
    iget-object v0, p0, Landroidx/room/util/d$a;->f:Landroidx/room/u1;

    .line 34
    invoke-virtual {v0}, Landroidx/room/u1;->y()Landroidx/room/s0;

    .line 37
    move-result-object v0

    .line 38
    invoke-virtual {v0, p0}, Landroidx/room/s0;->L(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 41
    :cond_1
    new-instance v0, Landroidx/room/util/d$a$a;

    .line 43
    iget-object v2, p0, Landroidx/room/util/d$a;->g:Lkotlin/jvm/functions/Function2;

    .line 45
    const/4 v3, 0x0

    .line 46
    invoke-direct {v0, v2, v3}, Landroidx/room/util/d$a$a;-><init>(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)V

    .line 49
    invoke-interface {p1, v1, v0, p0}, Landroidx/room/v2;->d(Landroidx/room/v2$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 52
    move-result-object v0

    .line 53
    iget-boolean v1, p0, Landroidx/room/util/d$a;->e:Z

    .line 55
    if-nez v1, :cond_2

    .line 57
    invoke-interface {p1, p0}, Landroidx/room/v2;->e(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 60
    move-result-object p1

    .line 61
    check-cast p1, Ljava/lang/Boolean;

    .line 63
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 66
    move-result p1

    .line 67
    if-nez p1, :cond_2

    .line 69
    iget-object p1, p0, Landroidx/room/util/d$a;->f:Landroidx/room/u1;

    .line 71
    invoke-virtual {p1}, Landroidx/room/u1;->y()Landroidx/room/s0;

    .line 74
    move-result-object p1

    .line 75
    invoke-virtual {p1}, Landroidx/room/s0;->E()V

    .line 78
    :cond_2
    return-object v0

    .line 79
    :cond_3
    iget-object v0, p0, Landroidx/room/util/d$a;->g:Lkotlin/jvm/functions/Function2;

    .line 81
    invoke-interface {v0, p1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 84
    move-result-object p1

    .line 85
    return-object p1
.end method
