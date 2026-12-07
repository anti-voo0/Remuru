.class public final Landroidx/compose/foundation/text/selection/e2;
.super Ljava/lang/Object;
.source "SelectionHelpers.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a\u001b\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Landroidx/compose/ui/text/m4;",
        "",
        "offset",
        "Landroidx/compose/ui/text/style/k;",
        "a",
        "(Landroidx/compose/ui/text/m4;I)Landroidx/compose/ui/text/style/k;",
        "",
        "b",
        "(Landroidx/compose/ui/text/m4;I)Z",
        "foundation"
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
.method public static final a(Landroidx/compose/ui/text/m4;I)Landroidx/compose/ui/text/style/k;
    .locals 1
    .param p0    # Landroidx/compose/ui/text/m4;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/text/selection/e2;->b(Landroidx/compose/ui/text/m4;I)Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p0, p1}, Landroidx/compose/ui/text/m4;->z(I)Landroidx/compose/ui/text/style/k;

    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/compose/ui/text/m4;->c(I)Landroidx/compose/ui/text/style/k;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method private static final b(Landroidx/compose/ui/text/m4;I)Z
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/text/l4;->n()Landroidx/compose/ui/text/f;

    .line 8
    move-result-object v0

    .line 9
    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    .line 12
    move-result v0

    .line 13
    const/4 v1, 0x1

    .line 14
    if-nez v0, :cond_0

    .line 16
    goto :goto_0

    .line 17
    :cond_0
    invoke-virtual {p0, p1}, Landroidx/compose/ui/text/m4;->r(I)I

    .line 20
    move-result v0

    .line 21
    if-eqz p1, :cond_1

    .line 23
    add-int/lit8 v2, p1, -0x1

    .line 25
    invoke-virtual {p0, v2}, Landroidx/compose/ui/text/m4;->r(I)I

    .line 28
    move-result v2

    .line 29
    if-eq v0, v2, :cond_2

    .line 31
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/ui/text/m4;->l()Landroidx/compose/ui/text/l4;

    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v2}, Landroidx/compose/ui/text/l4;->n()Landroidx/compose/ui/text/f;

    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v2}, Landroidx/compose/ui/text/f;->length()I

    .line 42
    move-result v2

    .line 43
    if-eq p1, v2, :cond_3

    .line 45
    add-int/2addr p1, v1

    .line 46
    invoke-virtual {p0, p1}, Landroidx/compose/ui/text/m4;->r(I)I

    .line 49
    move-result p0

    .line 50
    if-eq v0, p0, :cond_2

    .line 52
    goto :goto_0

    .line 53
    :cond_2
    const/4 p0, 0x0

    .line 54
    return p0

    .line 55
    :cond_3
    :goto_0
    return v1
.end method
