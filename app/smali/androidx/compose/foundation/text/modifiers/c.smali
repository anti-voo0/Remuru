.class public final Landroidx/compose/foundation/text/modifiers/c;
.super Ljava/lang/Object;
.source "LayoutUtils.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\t\u001a/\u0010\u0008\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008\u0008\u0010\t\u001a/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u001a\'\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\nH\u0000\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\"\u0018\u0010\u0012\u001a\u00020\u0002*\u00020\u00048@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0013"
    }
    d2 = {
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "",
        "softWrap",
        "Landroidx/compose/ui/text/style/z;",
        "overflow",
        "",
        "maxIntrinsicWidth",
        "a",
        "(JZIF)J",
        "",
        "c",
        "(JZIF)I",
        "maxLinesIn",
        "b",
        "(ZII)I",
        "d",
        "(I)Z",
        "isEllipsis",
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
.method public static final a(JZIF)J
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/unit/c;->b:Landroidx/compose/ui/unit/c$a;

    .line 3
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/modifiers/c;->c(JZIF)I

    .line 6
    move-result p2

    .line 7
    invoke-static {p0, p1}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 10
    move-result p0

    .line 11
    const/4 p1, 0x0

    .line 12
    invoke-virtual {v0, p1, p2, p1, p0}, Landroidx/compose/ui/unit/c$a;->b(IIII)J

    .line 15
    move-result-wide p0

    .line 16
    return-wide p0
.end method

.method public static final b(ZII)I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-nez p0, :cond_0

    .line 4
    invoke-static {p1}, Landroidx/compose/foundation/text/modifiers/c;->d(I)Z

    .line 7
    move-result p0

    .line 8
    if-eqz p0, :cond_0

    .line 10
    return v0

    .line 11
    :cond_0
    if-ge p2, v0, :cond_1

    .line 13
    return v0

    .line 14
    :cond_1
    return p2
.end method

.method public static final c(JZIF)I
    .locals 0

    .prologue
    .line 1
    if-nez p2, :cond_0

    .line 3
    invoke-static {p3}, Landroidx/compose/foundation/text/modifiers/c;->d(I)Z

    .line 6
    move-result p2

    .line 7
    if-eqz p2, :cond_1

    .line 9
    :cond_0
    invoke-static {p0, p1}, Landroidx/compose/ui/unit/c;->j(J)Z

    .line 12
    move-result p2

    .line 13
    if-eqz p2, :cond_1

    .line 15
    invoke-static {p0, p1}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 18
    move-result p2

    .line 19
    goto :goto_0

    .line 20
    :cond_1
    const p2, 0x7fffffff

    .line 23
    :goto_0
    invoke-static {p0, p1}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 26
    move-result p3

    .line 27
    if-ne p3, p2, :cond_2

    .line 29
    return p2

    .line 30
    :cond_2
    invoke-static {p4}, Landroidx/compose/foundation/text/q6;->a(F)I

    .line 33
    move-result p3

    .line 34
    invoke-static {p0, p1}, Landroidx/compose/ui/unit/c;->r(J)I

    .line 37
    move-result p0

    .line 38
    invoke-static {p3, p0, p2}, Lkotlin/ranges/RangesKt;->I(III)I

    .line 41
    move-result p0

    .line 42
    return p0
.end method

.method public static final d(I)Z
    .locals 2

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/text/style/z;->b:Landroidx/compose/ui/text/style/z$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/text/style/z;->b()I

    .line 9
    move-result v1

    .line 10
    if-ne p0, v1, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 16
    invoke-static {}, Landroidx/compose/ui/text/style/z;->d()I

    .line 19
    move-result v1

    .line 20
    if-ne p0, v1, :cond_1

    .line 22
    goto :goto_0

    .line 23
    :cond_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 26
    invoke-static {}, Landroidx/compose/ui/text/style/z;->c()I

    .line 29
    move-result v0

    .line 30
    if-ne p0, v0, :cond_2

    .line 32
    :goto_0
    const/4 p0, 0x1

    .line 33
    return p0

    .line 34
    :cond_2
    const/4 p0, 0x0

    .line 35
    return p0
.end method
