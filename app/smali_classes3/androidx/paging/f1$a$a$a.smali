.class final Landroidx/paging/f1$a$a$a;
.super Lkotlin/coroutines/jvm/internal/SuspendLambda;
.source "ItemSnapshotListFlow.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function3;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/paging/f1$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/coroutines/jvm/internal/SuspendLambda;",
        "Lkotlin/jvm/functions/Function3<",
        "Landroidx/paging/m2<",
        "TT;>;",
        "Landroidx/paging/b2<",
        "TT;>;",
        "Lkotlin/coroutines/Continuation<",
        "-",
        "Landroidx/paging/m2<",
        "TT;>;>;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0006\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0002\"\u0008\u0008\u0000\u0010\u0001*\u00020\u00002\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00022\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0004H\n\u00a2\u0006\u0004\u0008\u0006\u0010\u0007"
    }
    d2 = {
        "",
        "T",
        "Landroidx/paging/m2;",
        "pageStore",
        "Landroidx/paging/b2;",
        "pageEvent",
        "<anonymous>",
        "(Landroidx/paging/m2;Landroidx/paging/b2;)Landroidx/paging/m2;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation runtime Lkotlin/coroutines/jvm/internal/DebugMetadata;
    c = "androidx.paging.ItemSnapshotListFlow$asItemSnapshotListFlow$2$1$1"
    f = "ItemSnapshotListFlow.kt"
    i = {}
    l = {}
    m = "invokeSuspend"
    n = {}
    s = {}
    v = 0x1
.end annotation


# instance fields
.field a:I

.field synthetic b:Ljava/lang/Object;

.field synthetic c:Ljava/lang/Object;

.field final synthetic d:Lkotlin/jvm/internal/Ref$ObjectRef;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Landroidx/paging/t;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/paging/t;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/internal/Ref$ObjectRef<",
            "Landroidx/paging/t;",
            ">;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/paging/t;",
            "Lkotlin/Unit;",
            ">;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/f1$a$a$a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/paging/f1$a$a$a;->d:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 3
    iput-object p2, p0, Landroidx/paging/f1$a$a$a;->e:Lkotlin/jvm/functions/Function1;

    .line 5
    const/4 p1, 0x3

    .line 6
    invoke-direct {p0, p1, p3}, Lkotlin/coroutines/jvm/internal/SuspendLambda;-><init>(ILkotlin/coroutines/Continuation;)V

    .line 9
    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    .prologue
    .line 1
    sget-object v0, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 3
    iget v0, p0, Landroidx/paging/f1$a$a$a;->a:I

    .line 5
    if-nez v0, :cond_7

    .line 7
    invoke-static {p1}, Lkotlin/ResultKt;->n(Ljava/lang/Object;)V

    .line 10
    iget-object p1, p0, Landroidx/paging/f1$a$a$a;->b:Ljava/lang/Object;

    .line 12
    check-cast p1, Landroidx/paging/m2;

    .line 14
    iget-object v0, p0, Landroidx/paging/f1$a$a$a;->c:Ljava/lang/Object;

    .line 16
    check-cast v0, Landroidx/paging/b2;

    .line 18
    instance-of v1, v0, Landroidx/paging/b2$c;

    .line 20
    if-eqz v1, :cond_2

    .line 22
    check-cast v0, Landroidx/paging/b2$c;

    .line 24
    invoke-virtual {v0}, Landroidx/paging/b2$c;->l()Landroidx/paging/q1;

    .line 27
    move-result-object v1

    .line 28
    invoke-virtual {v1}, Landroidx/paging/q1;->l()Z

    .line 31
    move-result v1

    .line 32
    if-nez v1, :cond_1

    .line 34
    invoke-virtual {v0}, Landroidx/paging/b2$c;->k()Landroidx/paging/q1;

    .line 37
    move-result-object v1

    .line 38
    if-eqz v1, :cond_0

    .line 40
    invoke-virtual {v1}, Landroidx/paging/q1;->l()Z

    .line 43
    move-result v1

    .line 44
    const/4 v2, 0x1

    .line 45
    if-ne v1, v2, :cond_0

    .line 47
    goto :goto_0

    .line 48
    :cond_0
    return-object p1

    .line 49
    :cond_1
    :goto_0
    iget-object v1, p0, Landroidx/paging/f1$a$a$a;->d:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 51
    iget-object v2, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 53
    check-cast v2, Landroidx/paging/t;

    .line 55
    invoke-virtual {v0}, Landroidx/paging/b2$c;->l()Landroidx/paging/q1;

    .line 58
    move-result-object v3

    .line 59
    invoke-virtual {v0}, Landroidx/paging/b2$c;->k()Landroidx/paging/q1;

    .line 62
    move-result-object v0

    .line 63
    invoke-static {v2, v3, v0}, Landroidx/paging/y1;->b(Landroidx/paging/t;Landroidx/paging/q1;Landroidx/paging/q1;)Landroidx/paging/t;

    .line 66
    move-result-object v0

    .line 67
    iput-object v0, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 69
    iget-object v0, p0, Landroidx/paging/f1$a$a$a;->e:Lkotlin/jvm/functions/Function1;

    .line 71
    iget-object v1, p0, Landroidx/paging/f1$a$a$a;->d:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 73
    iget-object v1, v1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 75
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    return-object p1

    .line 79
    :cond_2
    instance-of v1, v0, Landroidx/paging/b2$d;

    .line 81
    if-eqz v1, :cond_3

    .line 83
    new-instance p1, Landroidx/paging/m2;

    .line 85
    new-instance v1, Landroidx/paging/h5;

    .line 87
    check-cast v0, Landroidx/paging/b2$d;

    .line 89
    invoke-virtual {v0}, Landroidx/paging/b2$d;->n()Ljava/util/List;

    .line 92
    move-result-object v2

    .line 93
    const/4 v3, 0x0

    .line 94
    invoke-direct {v1, v3, v2}, Landroidx/paging/h5;-><init>(ILjava/util/List;)V

    .line 97
    invoke-static {v1}, Lkotlin/collections/CollectionsKt;->l(Ljava/lang/Object;)Ljava/util/List;

    .line 100
    move-result-object v1

    .line 101
    invoke-virtual {v0}, Landroidx/paging/b2$d;->q()I

    .line 104
    move-result v2

    .line 105
    invoke-virtual {v0}, Landroidx/paging/b2$d;->p()I

    .line 108
    move-result v0

    .line 109
    invoke-direct {p1, v1, v2, v0}, Landroidx/paging/m2;-><init>(Ljava/util/List;II)V

    .line 112
    return-object p1

    .line 113
    :cond_3
    instance-of v1, v0, Landroidx/paging/b2$b;

    .line 115
    if-eqz v1, :cond_5

    .line 117
    move-object v1, v0

    .line 118
    check-cast v1, Landroidx/paging/b2$b;

    .line 120
    invoke-virtual {v1}, Landroidx/paging/b2$b;->o()Landroidx/paging/r1;

    .line 123
    move-result-object v2

    .line 124
    sget-object v3, Landroidx/paging/r1;->REFRESH:Landroidx/paging/r1;

    .line 126
    if-ne v2, v3, :cond_5

    .line 128
    if-nez p1, :cond_4

    .line 130
    new-instance p1, Landroidx/paging/m2;

    .line 132
    invoke-virtual {v1}, Landroidx/paging/b2$b;->q()Ljava/util/List;

    .line 135
    move-result-object v0

    .line 136
    invoke-virtual {v1}, Landroidx/paging/b2$b;->s()I

    .line 139
    move-result v2

    .line 140
    invoke-virtual {v1}, Landroidx/paging/b2$b;->r()I

    .line 143
    move-result v1

    .line 144
    invoke-direct {p1, v0, v2, v1}, Landroidx/paging/m2;-><init>(Ljava/util/List;II)V

    .line 147
    return-object p1

    .line 148
    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 150
    const-string v0, "PageStore should be null on REFRESH. This likely indicates an error in the library. Please file a bug in the Buganizer"

    .line 152
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 155
    throw p1

    .line 156
    :cond_5
    if-eqz p1, :cond_6

    .line 158
    invoke-virtual {p1, v0}, Landroidx/paging/m2;->p(Landroidx/paging/b2;)Landroidx/paging/m3;

    .line 161
    return-object p1

    .line 162
    :cond_6
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 164
    const-string v0, "PageStore should only be null on REFRESH. This likely indicates an error in the library. Please file a bug in the Buganizer"

    .line 166
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 169
    throw p1

    .line 170
    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 172
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 174
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 177
    throw p1
.end method

.method public final j(Landroidx/paging/m2;Landroidx/paging/b2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/paging/m2<",
            "TT;>;",
            "Landroidx/paging/b2<",
            "TT;>;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Landroidx/paging/m2<",
            "TT;>;>;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/paging/f1$a$a$a;

    .line 3
    iget-object v1, p0, Landroidx/paging/f1$a$a$a;->d:Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 5
    iget-object v2, p0, Landroidx/paging/f1$a$a$a;->e:Lkotlin/jvm/functions/Function1;

    .line 7
    invoke-direct {v0, v1, v2, p3}, Landroidx/paging/f1$a$a$a;-><init>(Lkotlin/jvm/internal/Ref$ObjectRef;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)V

    .line 10
    iput-object p1, v0, Landroidx/paging/f1$a$a$a;->b:Ljava/lang/Object;

    .line 12
    iput-object p2, v0, Landroidx/paging/f1$a$a$a;->c:Ljava/lang/Object;

    .line 14
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 16
    invoke-virtual {v0, p1}, Landroidx/paging/f1$a$a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public bridge synthetic r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/paging/m2;

    .line 3
    check-cast p2, Landroidx/paging/b2;

    .line 5
    check-cast p3, Lkotlin/coroutines/Continuation;

    .line 7
    invoke-virtual {p0, p1, p2, p3}, Landroidx/paging/f1$a$a$a;->j(Landroidx/paging/m2;Landroidx/paging/b2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
