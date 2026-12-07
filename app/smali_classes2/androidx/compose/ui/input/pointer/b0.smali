.class public final Landroidx/compose/ui/input/pointer/b0;
.super Ljava/lang/Object;
.source "PointerIcon.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u001a%\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003H\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u001a/\u0010\t\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00032\n\u0008\u0002\u0010\u0008\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "Landroidx/compose/ui/input/pointer/a0;",
        "icon",
        "",
        "overrideDescendants",
        "a",
        "(Landroidx/compose/ui/g0;Landroidx/compose/ui/input/pointer/a0;Z)Landroidx/compose/ui/g0;",
        "Landroidx/compose/ui/node/s;",
        "touchBoundsExpansion",
        "c",
        "(Landroidx/compose/ui/g0;Landroidx/compose/ui/input/pointer/a0;ZLandroidx/compose/ui/node/s;)Landroidx/compose/ui/g0;",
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


# direct methods
.method public static final a(Landroidx/compose/ui/g0;Landroidx/compose/ui/input/pointer/a0;Z)Landroidx/compose/ui/g0;
    .locals 1
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/input/pointer/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/input/pointer/y;

    .line 3
    invoke-direct {v0, p1, p2}, Landroidx/compose/ui/input/pointer/y;-><init>(Landroidx/compose/ui/input/pointer/a0;Z)V

    .line 6
    invoke-interface {p0, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static synthetic b(Landroidx/compose/ui/g0;Landroidx/compose/ui/input/pointer/a0;ZILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x2

    .line 3
    if-eqz p3, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/input/pointer/b0;->a(Landroidx/compose/ui/g0;Landroidx/compose/ui/input/pointer/a0;Z)Landroidx/compose/ui/g0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static final c(Landroidx/compose/ui/g0;Landroidx/compose/ui/input/pointer/a0;ZLandroidx/compose/ui/node/s;)Landroidx/compose/ui/g0;
    .locals 1
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/input/pointer/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/node/s;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/input/pointer/x0;

    .line 3
    invoke-direct {v0, p1, p2, p3}, Landroidx/compose/ui/input/pointer/x0;-><init>(Landroidx/compose/ui/input/pointer/a0;ZLandroidx/compose/ui/node/s;)V

    .line 6
    invoke-interface {p0, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/ui/g0;Landroidx/compose/ui/input/pointer/a0;ZLandroidx/compose/ui/node/s;ILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x2

    .line 3
    if-eqz p5, :cond_0

    .line 5
    const/4 p2, 0x0

    .line 6
    :cond_0
    and-int/lit8 p4, p4, 0x4

    .line 8
    if-eqz p4, :cond_1

    .line 10
    const/4 p3, 0x0

    .line 11
    :cond_1
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/ui/input/pointer/b0;->c(Landroidx/compose/ui/g0;Landroidx/compose/ui/input/pointer/a0;ZLandroidx/compose/ui/node/s;)Landroidx/compose/ui/g0;

    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method
