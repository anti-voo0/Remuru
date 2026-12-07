.class public final Landroidx/compose/ui/graphics/shadow/n;
.super Ljava/lang/Object;
.source "Shadow.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0003\u001a\'\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0005\u001a+\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0008\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0001\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/shadow/l;",
        "a",
        "b",
        "",
        "t",
        "(Landroidx/compose/ui/graphics/shadow/l;Landroidx/compose/ui/graphics/shadow/l;F)Landroidx/compose/ui/graphics/shadow/l;",
        "ui-graphics"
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
.method public static final a(Landroidx/compose/ui/graphics/shadow/l;Landroidx/compose/ui/graphics/shadow/l;F)Landroidx/compose/ui/graphics/shadow/l;
    .locals 0
    .param p0    # Landroidx/compose/ui/graphics/shadow/l;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/graphics/shadow/l;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    if-nez p0, :cond_0

    .line 3
    if-nez p1, :cond_0

    .line 5
    const/4 p0, 0x0

    .line 6
    return-object p0

    .line 7
    :cond_0
    if-nez p0, :cond_1

    .line 9
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 12
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/shadow/l;->i()Landroidx/compose/ui/graphics/shadow/l;

    .line 15
    move-result-object p0

    .line 16
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/graphics/shadow/n;->b(Landroidx/compose/ui/graphics/shadow/l;Landroidx/compose/ui/graphics/shadow/l;F)Landroidx/compose/ui/graphics/shadow/l;

    .line 19
    move-result-object p0

    .line 20
    return-object p0

    .line 21
    :cond_1
    if-nez p1, :cond_2

    .line 23
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/shadow/l;->i()Landroidx/compose/ui/graphics/shadow/l;

    .line 26
    move-result-object p1

    .line 27
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/graphics/shadow/n;->b(Landroidx/compose/ui/graphics/shadow/l;Landroidx/compose/ui/graphics/shadow/l;F)Landroidx/compose/ui/graphics/shadow/l;

    .line 30
    move-result-object p0

    .line 31
    return-object p0

    .line 32
    :cond_2
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/graphics/shadow/n;->b(Landroidx/compose/ui/graphics/shadow/l;Landroidx/compose/ui/graphics/shadow/l;F)Landroidx/compose/ui/graphics/shadow/l;

    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method public static final b(Landroidx/compose/ui/graphics/shadow/l;Landroidx/compose/ui/graphics/shadow/l;F)Landroidx/compose/ui/graphics/shadow/l;
    .locals 11
    .param p0    # Landroidx/compose/ui/graphics/shadow/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/graphics/shadow/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/shadow/l;

    .line 3
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/shadow/l;->g()F

    .line 6
    move-result v1

    .line 7
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/shadow/l;->g()F

    .line 10
    move-result v2

    .line 11
    invoke-static {v1, v2, p2}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 14
    move-result v1

    .line 15
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/shadow/l;->h()F

    .line 18
    move-result v2

    .line 19
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/shadow/l;->h()F

    .line 22
    move-result v3

    .line 23
    invoke-static {v2, v3, p2}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 26
    move-result v2

    .line 27
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/shadow/l;->f()J

    .line 30
    move-result-wide v3

    .line 31
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/shadow/l;->f()J

    .line 34
    move-result-wide v5

    .line 35
    invoke-static {v3, v4, v5, v6, p2}, Landroidx/compose/ui/unit/j;->J(JJF)J

    .line 38
    move-result-wide v3

    .line 39
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/shadow/l;->e()J

    .line 42
    move-result-wide v5

    .line 43
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/shadow/l;->e()J

    .line 46
    move-result-wide v7

    .line 47
    invoke-static {v5, v6, v7, v8, p2}, Landroidx/compose/ui/graphics/j2;->q(JJF)J

    .line 50
    move-result-wide v5

    .line 51
    sget-object v7, Landroidx/compose/ui/graphics/p3;->a:Landroidx/compose/ui/graphics/p3$a;

    .line 53
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/shadow/l;->d()Landroidx/compose/ui/graphics/x1;

    .line 56
    move-result-object v8

    .line 57
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/shadow/l;->d()Landroidx/compose/ui/graphics/x1;

    .line 60
    move-result-object v9

    .line 61
    invoke-virtual {v7, v8, v9, p2}, Landroidx/compose/ui/graphics/p3$a;->a(Ljava/lang/Object;Ljava/lang/Object;F)Ljava/lang/Object;

    .line 64
    move-result-object v7

    .line 65
    instance-of v8, v7, Landroidx/compose/ui/graphics/x1;

    .line 67
    if-eqz v8, :cond_0

    .line 69
    check-cast v7, Landroidx/compose/ui/graphics/x1;

    .line 71
    goto :goto_0

    .line 72
    :cond_0
    const/4 v7, 0x0

    .line 73
    :goto_0
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/shadow/l;->b()F

    .line 76
    move-result v8

    .line 77
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/shadow/l;->b()F

    .line 80
    move-result v9

    .line 81
    invoke-static {v8, v9, p2}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 84
    move-result v8

    .line 85
    const/high16 v9, 0x3f000000    # 0.5f

    .line 87
    cmpg-float p2, p2, v9

    .line 89
    if-gez p2, :cond_1

    .line 91
    invoke-virtual {p0}, Landroidx/compose/ui/graphics/shadow/l;->c()I

    .line 94
    move-result p0

    .line 95
    :goto_1
    move v9, p0

    .line 96
    goto :goto_2

    .line 97
    :cond_1
    invoke-virtual {p1}, Landroidx/compose/ui/graphics/shadow/l;->c()I

    .line 100
    move-result p0

    .line 101
    goto :goto_1

    .line 102
    :goto_2
    const/4 v10, 0x0

    .line 103
    invoke-direct/range {v0 .. v10}, Landroidx/compose/ui/graphics/shadow/l;-><init>(FFJJLandroidx/compose/ui/graphics/x1;FILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 106
    return-object v0
.end method
