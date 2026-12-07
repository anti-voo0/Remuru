.class public final Landroidx/paging/y1;
.super Ljava/lang/Object;
.source "MutableCombinedLoadStateCollection.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u001a\'\u0010\u0004\u001a\u00020\u0000*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0001H\u0000\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a1\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00062\u0008\u0010\n\u001a\u0004\u0018\u00010\u0006H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "Landroidx/paging/t;",
        "Landroidx/paging/q1;",
        "newSource",
        "newRemote",
        "b",
        "(Landroidx/paging/t;Landroidx/paging/q1;Landroidx/paging/q1;)Landroidx/paging/t;",
        "Landroidx/paging/o1;",
        "previousState",
        "sourceRefreshState",
        "sourceState",
        "remoteState",
        "a",
        "(Landroidx/paging/o1;Landroidx/paging/o1;Landroidx/paging/o1;Landroidx/paging/o1;)Landroidx/paging/o1;",
        "paging-common"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private static final a(Landroidx/paging/o1;Landroidx/paging/o1;Landroidx/paging/o1;Landroidx/paging/o1;)Landroidx/paging/o1;
    .locals 0

    .prologue
    .line 1
    if-nez p3, :cond_0

    .line 3
    return-object p2

    .line 4
    :cond_0
    instance-of p2, p0, Landroidx/paging/o1$b;

    .line 6
    if-eqz p2, :cond_3

    .line 8
    instance-of p1, p1, Landroidx/paging/o1$c;

    .line 10
    if-eqz p1, :cond_1

    .line 12
    instance-of p1, p3, Landroidx/paging/o1$c;

    .line 14
    if-eqz p1, :cond_1

    .line 16
    return-object p3

    .line 17
    :cond_1
    instance-of p1, p3, Landroidx/paging/o1$a;

    .line 19
    if-eqz p1, :cond_2

    .line 21
    return-object p3

    .line 22
    :cond_2
    return-object p0

    .line 23
    :cond_3
    return-object p3
.end method

.method public static final b(Landroidx/paging/t;Landroidx/paging/q1;Landroidx/paging/q1;)Landroidx/paging/t;
    .locals 11
    .param p0    # Landroidx/paging/t;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Landroidx/paging/q1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/paging/q1;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "newSource"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    if-eqz p0, :cond_0

    .line 8
    invoke-virtual {p0}, Landroidx/paging/t;->e()Landroidx/paging/o1;

    .line 11
    move-result-object v0

    .line 12
    if-nez v0, :cond_1

    .line 14
    :cond_0
    sget-object v0, Landroidx/paging/o1$c;->b:Landroidx/paging/o1$c$a;

    .line 16
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 19
    invoke-static {}, Landroidx/paging/o1$c;->c()Landroidx/paging/o1$c;

    .line 22
    move-result-object v0

    .line 23
    :cond_1
    invoke-virtual {p1}, Landroidx/paging/q1;->k()Landroidx/paging/o1;

    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {p1}, Landroidx/paging/q1;->k()Landroidx/paging/o1;

    .line 30
    move-result-object v2

    .line 31
    const/4 v3, 0x0

    .line 32
    if-eqz p2, :cond_2

    .line 34
    invoke-virtual {p2}, Landroidx/paging/q1;->k()Landroidx/paging/o1;

    .line 37
    move-result-object v4

    .line 38
    goto :goto_0

    .line 39
    :cond_2
    move-object v4, v3

    .line 40
    :goto_0
    invoke-static {v0, v1, v2, v4}, Landroidx/paging/y1;->a(Landroidx/paging/o1;Landroidx/paging/o1;Landroidx/paging/o1;Landroidx/paging/o1;)Landroidx/paging/o1;

    .line 43
    move-result-object v6

    .line 44
    if-eqz p0, :cond_3

    .line 46
    invoke-virtual {p0}, Landroidx/paging/t;->d()Landroidx/paging/o1;

    .line 49
    move-result-object v0

    .line 50
    if-nez v0, :cond_4

    .line 52
    :cond_3
    sget-object v0, Landroidx/paging/o1$c;->b:Landroidx/paging/o1$c$a;

    .line 54
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    invoke-static {}, Landroidx/paging/o1$c;->c()Landroidx/paging/o1$c;

    .line 60
    move-result-object v0

    .line 61
    :cond_4
    invoke-virtual {p1}, Landroidx/paging/q1;->k()Landroidx/paging/o1;

    .line 64
    move-result-object v1

    .line 65
    invoke-virtual {p1}, Landroidx/paging/q1;->j()Landroidx/paging/o1;

    .line 68
    move-result-object v2

    .line 69
    if-eqz p2, :cond_5

    .line 71
    invoke-virtual {p2}, Landroidx/paging/q1;->j()Landroidx/paging/o1;

    .line 74
    move-result-object v4

    .line 75
    goto :goto_1

    .line 76
    :cond_5
    move-object v4, v3

    .line 77
    :goto_1
    invoke-static {v0, v1, v2, v4}, Landroidx/paging/y1;->a(Landroidx/paging/o1;Landroidx/paging/o1;Landroidx/paging/o1;Landroidx/paging/o1;)Landroidx/paging/o1;

    .line 80
    move-result-object v7

    .line 81
    if-eqz p0, :cond_6

    .line 83
    invoke-virtual {p0}, Landroidx/paging/t;->b()Landroidx/paging/o1;

    .line 86
    move-result-object p0

    .line 87
    if-nez p0, :cond_7

    .line 89
    :cond_6
    sget-object p0, Landroidx/paging/o1$c;->b:Landroidx/paging/o1$c$a;

    .line 91
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 94
    invoke-static {}, Landroidx/paging/o1$c;->c()Landroidx/paging/o1$c;

    .line 97
    move-result-object p0

    .line 98
    :cond_7
    invoke-virtual {p1}, Landroidx/paging/q1;->k()Landroidx/paging/o1;

    .line 101
    move-result-object v0

    .line 102
    invoke-virtual {p1}, Landroidx/paging/q1;->i()Landroidx/paging/o1;

    .line 105
    move-result-object v1

    .line 106
    if-eqz p2, :cond_8

    .line 108
    invoke-virtual {p2}, Landroidx/paging/q1;->i()Landroidx/paging/o1;

    .line 111
    move-result-object v3

    .line 112
    :cond_8
    invoke-static {p0, v0, v1, v3}, Landroidx/paging/y1;->a(Landroidx/paging/o1;Landroidx/paging/o1;Landroidx/paging/o1;Landroidx/paging/o1;)Landroidx/paging/o1;

    .line 115
    move-result-object v8

    .line 116
    new-instance v5, Landroidx/paging/t;

    .line 118
    move-object v9, p1

    .line 119
    move-object v10, p2

    .line 120
    invoke-direct/range {v5 .. v10}, Landroidx/paging/t;-><init>(Landroidx/paging/o1;Landroidx/paging/o1;Landroidx/paging/o1;Landroidx/paging/q1;Landroidx/paging/q1;)V

    .line 123
    return-object v5
.end method
