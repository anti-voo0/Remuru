.class final Landroidx/room/u1$k$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "RoomDatabase.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/room/u1$k;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Landroidx/room/v2;",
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
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Landroidx/room/v2;",
        "connection",
        "",
        "<anonymous>",
        "(Landroidx/room/v2;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.room.RoomDatabase$performClear$1$1"
    f = "RoomDatabase.android.kt"
    i = {
        0x0,
        0x1,
        0x2,
        0x3,
        0x4
    }
    l = {
        0x214,
        0x215,
        0x217,
        0x21d,
        0x21e,
        0x21f
    }
    m = "invokeSuspend"
    n = {
        "connection",
        "connection",
        "connection",
        "connection",
        "connection"
    }
    s = {
        "L$0",
        "L$0",
        "L$0",
        "L$0",
        "L$0"
    }
.end annotation


# instance fields
.field a:I

.field synthetic b:Ljava/lang/Object;

.field final synthetic c:Landroidx/room/u1;

.field final synthetic d:Z

.field final synthetic e:[Ljava/lang/String;


# direct methods
.method constructor <init>(Landroidx/room/u1;Z[Ljava/lang/String;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/room/u1;",
            "Z[",
            "Ljava/lang/String;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/room/u1$k$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/room/u1$k$a;->c:Landroidx/room/u1;

    .line 3
    iput-boolean p2, p0, Landroidx/room/u1$k$a;->d:Z

    .line 5
    iput-object p3, p0, Landroidx/room/u1$k$a;->e:[Ljava/lang/String;

    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 11
    return-void
.end method


# virtual methods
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
    new-instance v0, Landroidx/room/u1$k$a;

    .line 3
    iget-object v1, p0, Landroidx/room/u1$k$a;->c:Landroidx/room/u1;

    .line 5
    iget-boolean v2, p0, Landroidx/room/u1$k$a;->d:Z

    .line 7
    iget-object v3, p0, Landroidx/room/u1$k$a;->e:[Ljava/lang/String;

    .line 9
    invoke-direct {v0, v1, v2, v3, p2}, Landroidx/room/u1$k$a;-><init>(Landroidx/room/u1;Z[Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 12
    iput-object p1, v0, Landroidx/room/u1$k$a;->b:Ljava/lang/Object;

    .line 14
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
    invoke-virtual {p0, p1, p2}, Landroidx/room/u1$k$a;->j(Landroidx/room/v2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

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
    iget v1, p0, Landroidx/room/u1$k$a;->a:I

    .line 5
    const/4 v2, 0x0

    .line 6
    packed-switch v1, :pswitch_data_0

    .line 9
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 11
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 13
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 16
    throw p1

    .line 17
    :pswitch_0
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 20
    goto/16 :goto_6

    .line 22
    :pswitch_1
    iget-object v1, p0, Landroidx/room/u1$k$a;->b:Ljava/lang/Object;

    .line 24
    check-cast v1, Landroidx/room/v2;

    .line 26
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 29
    goto/16 :goto_4

    .line 31
    :pswitch_2
    iget-object v1, p0, Landroidx/room/u1$k$a;->b:Ljava/lang/Object;

    .line 33
    check-cast v1, Landroidx/room/v2;

    .line 35
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 38
    goto/16 :goto_3

    .line 40
    :pswitch_3
    iget-object v1, p0, Landroidx/room/u1$k$a;->b:Ljava/lang/Object;

    .line 42
    check-cast v1, Landroidx/room/v2;

    .line 44
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 47
    goto :goto_2

    .line 48
    :pswitch_4
    iget-object v1, p0, Landroidx/room/u1$k$a;->b:Ljava/lang/Object;

    .line 50
    check-cast v1, Landroidx/room/v2;

    .line 52
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 55
    goto :goto_1

    .line 56
    :pswitch_5
    iget-object v1, p0, Landroidx/room/u1$k$a;->b:Ljava/lang/Object;

    .line 58
    check-cast v1, Landroidx/room/v2;

    .line 60
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 63
    goto :goto_0

    .line 64
    :pswitch_6
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 67
    iget-object p1, p0, Landroidx/room/u1$k$a;->b:Ljava/lang/Object;

    .line 69
    check-cast p1, Landroidx/room/v2;

    .line 71
    iput-object p1, p0, Landroidx/room/u1$k$a;->b:Ljava/lang/Object;

    .line 73
    const/4 v1, 0x1

    .line 74
    iput v1, p0, Landroidx/room/u1$k$a;->a:I

    .line 76
    invoke-interface {p1, p0}, Landroidx/room/v2;->e(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 79
    move-result-object v1

    .line 80
    if-ne v1, v0, :cond_0

    .line 82
    goto :goto_5

    .line 83
    :cond_0
    move-object v6, v1

    .line 84
    move-object v1, p1

    .line 85
    move-object p1, v6

    .line 86
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    .line 88
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 91
    move-result p1

    .line 92
    if-nez p1, :cond_1

    .line 94
    iget-object p1, p0, Landroidx/room/u1$k$a;->c:Landroidx/room/u1;

    .line 96
    invoke-virtual {p1}, Landroidx/room/u1;->y()Landroidx/room/s0;

    .line 99
    move-result-object p1

    .line 100
    iput-object v1, p0, Landroidx/room/u1$k$a;->b:Ljava/lang/Object;

    .line 102
    const/4 v3, 0x2

    .line 103
    iput v3, p0, Landroidx/room/u1$k$a;->a:I

    .line 105
    invoke-virtual {p1, p0}, Landroidx/room/s0;->L(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 108
    move-result-object p1

    .line 109
    if-ne p1, v0, :cond_1

    .line 111
    goto :goto_5

    .line 112
    :cond_1
    :goto_1
    sget-object p1, Landroidx/room/v2$a;->IMMEDIATE:Landroidx/room/v2$a;

    .line 114
    new-instance v3, Landroidx/room/u1$k$a$a;

    .line 116
    iget-boolean v4, p0, Landroidx/room/u1$k$a;->d:Z

    .line 118
    iget-object v5, p0, Landroidx/room/u1$k$a;->e:[Ljava/lang/String;

    .line 120
    invoke-direct {v3, v4, v5, v2}, Landroidx/room/u1$k$a$a;-><init>(Z[Ljava/lang/String;Lkotlin/coroutines/Continuation;)V

    .line 123
    iput-object v1, p0, Landroidx/room/u1$k$a;->b:Ljava/lang/Object;

    .line 125
    const/4 v4, 0x3

    .line 126
    iput v4, p0, Landroidx/room/u1$k$a;->a:I

    .line 128
    invoke-interface {v1, p1, v3, p0}, Landroidx/room/v2;->d(Landroidx/room/v2$a;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 131
    move-result-object p1

    .line 132
    if-ne p1, v0, :cond_2

    .line 134
    goto :goto_5

    .line 135
    :cond_2
    :goto_2
    iput-object v1, p0, Landroidx/room/u1$k$a;->b:Ljava/lang/Object;

    .line 137
    const/4 p1, 0x4

    .line 138
    iput p1, p0, Landroidx/room/u1$k$a;->a:I

    .line 140
    invoke-interface {v1, p0}, Landroidx/room/v2;->e(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 143
    move-result-object p1

    .line 144
    if-ne p1, v0, :cond_3

    .line 146
    goto :goto_5

    .line 147
    :cond_3
    :goto_3
    check-cast p1, Ljava/lang/Boolean;

    .line 149
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 152
    move-result p1

    .line 153
    if-nez p1, :cond_6

    .line 155
    iput-object v1, p0, Landroidx/room/u1$k$a;->b:Ljava/lang/Object;

    .line 157
    const/4 p1, 0x5

    .line 158
    iput p1, p0, Landroidx/room/u1$k$a;->a:I

    .line 160
    const-string p1, "PRAGMA wal_checkpoint(FULL)"

    .line 162
    invoke-static {v1, p1, p0}, Landroidx/room/x2;->d(Landroidx/room/b1;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 165
    move-result-object p1

    .line 166
    if-ne p1, v0, :cond_4

    .line 168
    goto :goto_5

    .line 169
    :cond_4
    :goto_4
    iput-object v2, p0, Landroidx/room/u1$k$a;->b:Ljava/lang/Object;

    .line 171
    const/4 p1, 0x6

    .line 172
    iput p1, p0, Landroidx/room/u1$k$a;->a:I

    .line 174
    const-string p1, "VACUUM"

    .line 176
    invoke-static {v1, p1, p0}, Landroidx/room/x2;->d(Landroidx/room/b1;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 179
    move-result-object p1

    .line 180
    if-ne p1, v0, :cond_5

    .line 182
    :goto_5
    return-object v0

    .line 183
    :cond_5
    :goto_6
    iget-object p1, p0, Landroidx/room/u1$k$a;->c:Landroidx/room/u1;

    .line 185
    invoke-virtual {p1}, Landroidx/room/u1;->y()Landroidx/room/s0;

    .line 188
    move-result-object p1

    .line 189
    invoke-virtual {p1}, Landroidx/room/s0;->E()V

    .line 192
    :cond_6
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 194
    return-object p1

    .line 6
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final j(Landroidx/room/v2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/room/v2;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2}, Landroidx/room/u1$k$a;->create(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Lkotlin/coroutines/Continuation;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Landroidx/room/u1$k$a;

    .line 7
    sget-object p2, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 9
    invoke-virtual {p1, p2}, Landroidx/room/u1$k$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    move-result-object p1

    .line 13
    return-object p1
.end method
