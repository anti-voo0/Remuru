.class public final Landroidx/compose/ui/semantics/v;
.super Ljava/lang/Object;
.source "SemanticsInfo.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSemanticsInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsInfo.kt\nandroidx/compose/ui/semantics/SemanticsInfoKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,104:1\n1#2:105\n80#3:106\n*S KotlinDebug\n*F\n+ 1 SemanticsInfo.kt\nandroidx/compose/ui/semantics/SemanticsInfoKt\n*L\n88#1:106\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u0015\u0010\u0001\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0001\u0010\u0002\u001a\u0015\u0010\u0003\u001a\u0004\u0018\u00010\u0000*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0002\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Landroidx/compose/ui/semantics/u;",
        "c",
        "(Landroidx/compose/ui/semantics/u;)Landroidx/compose/ui/semantics/u;",
        "a",
        "Landroidx/compose/ui/semantics/s;",
        "b",
        "(Landroidx/compose/ui/semantics/u;)Landroidx/compose/ui/semantics/s;",
        "ui"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSemanticsInfo.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsInfo.kt\nandroidx/compose/ui/semantics/SemanticsInfoKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 ObjectList.kt\nandroidx/collection/ObjectList\n*L\n1#1,104:1\n1#2:105\n80#3:106\n*S KotlinDebug\n*F\n+ 1 SemanticsInfo.kt\nandroidx/compose/ui/semantics/SemanticsInfoKt\n*L\n88#1:106\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/compose/ui/semantics/u;)Landroidx/compose/ui/semantics/u;
    .locals 3
    .param p0    # Landroidx/compose/ui/semantics/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/semantics/u;->Y()Landroidx/compose/ui/semantics/u;

    .line 4
    move-result-object p0

    .line 5
    :goto_0
    if-eqz p0, :cond_1

    .line 7
    move-object v0, p0

    .line 8
    check-cast v0, Landroidx/compose/ui/node/l0;

    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->x0()Landroidx/compose/ui/semantics/s;

    .line 13
    move-result-object v1

    .line 14
    if-eqz v1, :cond_0

    .line 16
    invoke-virtual {v1}, Landroidx/compose/ui/semantics/s;->t()Z

    .line 19
    move-result v1

    .line 20
    const/4 v2, 0x1

    .line 21
    if-ne v1, v2, :cond_0

    .line 23
    return-object p0

    .line 24
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 27
    move-result-object p0

    .line 28
    goto :goto_0

    .line 29
    :cond_1
    const/4 p0, 0x0

    .line 30
    return-object p0
.end method

.method public static final b(Landroidx/compose/ui/semantics/u;)Landroidx/compose/ui/semantics/s;
    .locals 4
    .param p0    # Landroidx/compose/ui/semantics/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/semantics/u;->x0()Landroidx/compose/ui/semantics/s;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_3

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/s;->t()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_3

    .line 13
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/s;->s()Z

    .line 16
    move-result v1

    .line 17
    if-eqz v1, :cond_0

    .line 19
    goto :goto_1

    .line 20
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/ui/semantics/s;->j()Landroidx/compose/ui/semantics/s;

    .line 23
    move-result-object v0

    .line 24
    new-instance v1, Landroidx/collection/n2;

    .line 26
    invoke-interface {p0}, Landroidx/compose/ui/semantics/u;->y0()Ljava/util/List;

    .line 29
    move-result-object v2

    .line 30
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 33
    move-result v2

    .line 34
    const/4 v3, 0x0

    .line 35
    invoke-direct {v1, v2, v3}, Landroidx/collection/z2;-><init>(ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 38
    invoke-interface {p0}, Landroidx/compose/ui/semantics/u;->y0()Ljava/util/List;

    .line 41
    move-result-object p0

    .line 42
    invoke-virtual {v1, p0}, Landroidx/collection/n2;->h0(Ljava/util/List;)Z

    .line 45
    :cond_1
    :goto_0
    invoke-virtual {v1}, Landroidx/collection/z2;->I()Z

    .line 48
    move-result p0

    .line 49
    if-eqz p0, :cond_3

    .line 51
    iget p0, v1, Landroidx/collection/z2;->b:I

    .line 53
    add-int/lit8 p0, p0, -0x1

    .line 55
    invoke-virtual {v1, p0}, Landroidx/collection/n2;->J0(I)Ljava/lang/Object;

    .line 58
    move-result-object p0

    .line 59
    check-cast p0, Landroidx/compose/ui/semantics/u;

    .line 61
    invoke-interface {p0}, Landroidx/compose/ui/semantics/u;->x0()Landroidx/compose/ui/semantics/s;

    .line 64
    move-result-object v2

    .line 65
    if-eqz v2, :cond_1

    .line 67
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/s;->t()Z

    .line 70
    move-result v3

    .line 71
    if-eqz v3, :cond_2

    .line 73
    goto :goto_0

    .line 74
    :cond_2
    invoke-virtual {v0, v2}, Landroidx/compose/ui/semantics/s;->w(Landroidx/compose/ui/semantics/s;)V

    .line 77
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/s;->s()Z

    .line 80
    move-result v2

    .line 81
    if-nez v2, :cond_1

    .line 83
    invoke-interface {p0}, Landroidx/compose/ui/semantics/u;->y0()Ljava/util/List;

    .line 86
    move-result-object p0

    .line 87
    invoke-virtual {v1, p0}, Landroidx/collection/n2;->h0(Ljava/util/List;)Z

    .line 90
    goto :goto_0

    .line 91
    :cond_3
    :goto_1
    return-object v0
.end method

.method public static final c(Landroidx/compose/ui/semantics/u;)Landroidx/compose/ui/semantics/u;
    .locals 2
    .param p0    # Landroidx/compose/ui/semantics/u;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Landroidx/compose/ui/semantics/u;->Y()Landroidx/compose/ui/semantics/u;

    .line 4
    move-result-object p0

    .line 5
    :goto_0
    if-eqz p0, :cond_1

    .line 7
    move-object v0, p0

    .line 8
    check-cast v0, Landroidx/compose/ui/node/l0;

    .line 10
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->x0()Landroidx/compose/ui/semantics/s;

    .line 13
    move-result-object v1

    .line 14
    if-eqz v1, :cond_0

    .line 16
    return-object p0

    .line 17
    :cond_0
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->L0()Landroidx/compose/ui/node/l0;

    .line 20
    move-result-object p0

    .line 21
    goto :goto_0

    .line 22
    :cond_1
    const/4 p0, 0x0

    .line 23
    return-object p0
.end method
