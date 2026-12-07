.class public final Landroidx/compose/foundation/text/modifiers/f;
.super Ljava/lang/Object;
.source "ModifierUtils.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "Landroidx/compose/ui/unit/c;",
        "",
        "softWrap",
        "Landroidx/compose/ui/text/style/z;",
        "overflow",
        "",
        "a",
        "(JZI)I",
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
.method public static final a(JZI)I
    .locals 0

    .prologue
    .line 1
    if-nez p2, :cond_0

    .line 3
    sget-object p2, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 5
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-static {}, Landroidx/compose/ui/text/style/z;->b()I

    .line 11
    move-result p2

    .line 12
    if-ne p3, p2, :cond_1

    .line 14
    :cond_0
    invoke-static {p0, p1}, Landroidx/compose/ui/unit/c;->j(J)Z

    .line 17
    move-result p2

    .line 18
    if-eqz p2, :cond_1

    .line 20
    invoke-static {p0, p1}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 23
    move-result p0

    .line 24
    return p0

    .line 25
    :cond_1
    const p0, 0x7fffffff

    .line 28
    return p0
.end method
