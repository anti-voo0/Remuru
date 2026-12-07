.class public final Landroidx/compose/ui/text/font/y0;
.super Ljava/lang/Object;
.source "FontWeight.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0004\u001a%\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "Landroidx/compose/ui/text/font/v0;",
        "start",
        "stop",
        "",
        "fraction",
        "a",
        "(Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/v0;F)Landroidx/compose/ui/text/font/v0;",
        "ui-text"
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
.method public static final a(Landroidx/compose/ui/text/font/v0;Landroidx/compose/ui/text/font/v0;F)Landroidx/compose/ui/text/font/v0;
    .locals 0
    .param p0    # Landroidx/compose/ui/text/font/v0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/text/font/v0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/text/font/v0;->u()I

    .line 4
    move-result p0

    .line 5
    invoke-virtual {p1}, Landroidx/compose/ui/text/font/v0;->u()I

    .line 8
    move-result p1

    .line 9
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/util/f;->s(IIF)I

    .line 12
    move-result p0

    .line 13
    const/4 p1, 0x1

    .line 14
    const/16 p2, 0x3e8

    .line 16
    invoke-static {p0, p1, p2}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 19
    move-result p0

    .line 20
    new-instance p1, Landroidx/compose/ui/text/font/v0;

    .line 22
    invoke-direct {p1, p0}, Landroidx/compose/ui/text/font/v0;-><init>(I)V

    .line 25
    return-object p1
.end method
