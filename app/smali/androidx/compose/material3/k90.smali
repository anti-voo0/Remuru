.class final Landroidx/compose/material3/k90;
.super Ljava/lang/Object;
.source "Tooltip.kt"

# interfaces
.implements Landroidx/compose/ui/window/v;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipPositionProviderImpl\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1654:1\n54#2:1655\n59#2:1657\n54#2:1661\n54#2:1663\n59#2:1665\n54#2:1669\n54#2:1671\n54#2:1673\n59#2:1675\n54#2:1679\n54#2:1681\n54#2:1683\n59#2:1685\n59#2:1687\n85#3:1656\n90#3:1658\n80#3:1660\n85#3:1662\n85#3:1664\n90#3:1666\n80#3:1668\n85#3:1670\n85#3:1672\n85#3:1674\n90#3:1676\n80#3:1678\n85#3:1680\n85#3:1682\n85#3:1684\n90#3:1686\n90#3:1688\n80#3:1690\n32#4:1659\n32#4:1667\n32#4:1677\n32#4:1689\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipPositionProviderImpl\n*L\n1027#1:1655\n1036#1:1657\n1051#1:1661\n1054#1:1663\n1058#1:1665\n1071#1:1669\n1077#1:1671\n1080#1:1673\n1086#1:1675\n1100#1:1679\n1106#1:1681\n1109#1:1683\n1116#1:1685\n1117#1:1687\n1027#1:1656\n1036#1:1658\n1037#1:1660\n1051#1:1662\n1054#1:1664\n1058#1:1666\n1059#1:1668\n1071#1:1670\n1077#1:1672\n1080#1:1674\n1086#1:1676\n1088#1:1678\n1100#1:1680\n1106#1:1682\n1109#1:1684\n1116#1:1686\n1117#1:1688\n1119#1:1690\n1037#1:1659\n1059#1:1667\n1088#1:1677\n1119#1:1689\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0010\u0008\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000e\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J%\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J%\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0016\u0010\u0015J%\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0017\u0010\u0015J-\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J-\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u001a\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\u001b\u001a\u0004\u0008\u001c\u0010\u001dR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0016\u0010\u001b\u001a\u0004\u0008\u001e\u0010\u001d\u00a8\u0006\u001f"
    }
    d2 = {
        "Landroidx/compose/material3/k90;",
        "Landroidx/compose/ui/window/v;",
        "Landroidx/compose/material3/t80;",
        "type",
        "",
        "tooltipAnchorSpacing",
        "<init>",
        "(IILkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "Landroidx/compose/ui/unit/t;",
        "anchorBounds",
        "Landroidx/compose/ui/unit/v;",
        "windowSize",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "popupContentSize",
        "Landroidx/compose/ui/unit/r;",
        "a",
        "(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J",
        "g",
        "(Landroidx/compose/ui/unit/t;J)J",
        "h",
        "(Landroidx/compose/ui/unit/t;JJ)J",
        "b",
        "c",
        "i",
        "(Landroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/t;JJ)J",
        "d",
        "I",
        "f",
        "()I",
        "e",
        "material3"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipPositionProviderImpl\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1654:1\n54#2:1655\n59#2:1657\n54#2:1661\n54#2:1663\n59#2:1665\n54#2:1669\n54#2:1671\n54#2:1673\n59#2:1675\n54#2:1679\n54#2:1681\n54#2:1683\n59#2:1685\n59#2:1687\n85#3:1656\n90#3:1658\n80#3:1660\n85#3:1662\n85#3:1664\n90#3:1666\n80#3:1668\n85#3:1670\n85#3:1672\n85#3:1674\n90#3:1676\n80#3:1678\n85#3:1680\n85#3:1682\n85#3:1684\n90#3:1686\n90#3:1688\n80#3:1690\n32#4:1659\n32#4:1667\n32#4:1677\n32#4:1689\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipPositionProviderImpl\n*L\n1027#1:1655\n1036#1:1657\n1051#1:1661\n1054#1:1663\n1058#1:1665\n1071#1:1669\n1077#1:1671\n1080#1:1673\n1086#1:1675\n1100#1:1679\n1106#1:1681\n1109#1:1683\n1116#1:1685\n1117#1:1687\n1027#1:1656\n1036#1:1658\n1037#1:1660\n1051#1:1662\n1054#1:1664\n1058#1:1666\n1059#1:1668\n1071#1:1670\n1077#1:1672\n1080#1:1674\n1086#1:1676\n1088#1:1678\n1100#1:1680\n1106#1:1682\n1109#1:1684\n1116#1:1686\n1117#1:1688\n1119#1:1690\n1037#1:1659\n1059#1:1667\n1088#1:1677\n1119#1:1689\n*E\n"
    }
.end annotation


# instance fields
.field private final a:I

.field private final b:I


# direct methods
.method private constructor <init>(II)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Landroidx/compose/material3/k90;->a:I

    .line 4
    iput p2, p0, Landroidx/compose/material3/k90;->b:I

    return-void
.end method

.method public synthetic constructor <init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Landroidx/compose/material3/k90;-><init>(II)V

    return-void
.end method


# virtual methods
.method public a(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J
    .locals 9
    .param p1    # Landroidx/compose/ui/unit/t;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v7, p0, Landroidx/compose/material3/k90;->a:I

    .line 3
    sget-object v8, Landroidx/compose/material3/t80;->b:Landroidx/compose/material3/t80$a;

    .line 5
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 8
    invoke-static {}, Landroidx/compose/material3/t80;->d()I

    .line 11
    move-result v1

    .line 12
    if-ne v7, v1, :cond_0

    .line 14
    invoke-virtual {p0, p1, p5, p6}, Landroidx/compose/material3/k90;->g(Landroidx/compose/ui/unit/t;J)J

    .line 17
    move-result-wide v1

    .line 18
    return-wide v1

    .line 19
    :cond_0
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 22
    invoke-static {}, Landroidx/compose/material3/t80;->e()I

    .line 25
    move-result v4

    .line 26
    if-ne v7, v4, :cond_1

    .line 28
    move-object v0, p0

    .line 29
    move-object v1, p1

    .line 30
    move-wide v4, p2

    .line 31
    move-wide v2, p5

    .line 32
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/material3/k90;->h(Landroidx/compose/ui/unit/t;JJ)J

    .line 35
    move-result-wide v1

    .line 36
    return-wide v1

    .line 37
    :cond_1
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 40
    invoke-static {}, Landroidx/compose/material3/t80;->a()I

    .line 43
    move-result v0

    .line 44
    if-ne v7, v0, :cond_2

    .line 46
    move-object v0, p0

    .line 47
    move-object v1, p1

    .line 48
    move-wide v4, p2

    .line 49
    move-wide v2, p5

    .line 50
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/material3/k90;->b(Landroidx/compose/ui/unit/t;JJ)J

    .line 53
    move-result-wide v1

    .line 54
    return-wide v1

    .line 55
    :cond_2
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    invoke-static {}, Landroidx/compose/material3/t80;->b()I

    .line 61
    move-result v0

    .line 62
    if-ne v7, v0, :cond_3

    .line 64
    move-object v0, p0

    .line 65
    move-object v1, p1

    .line 66
    move-wide v4, p2

    .line 67
    move-wide v2, p5

    .line 68
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/material3/k90;->c(Landroidx/compose/ui/unit/t;JJ)J

    .line 71
    move-result-wide v1

    .line 72
    return-wide v1

    .line 73
    :cond_3
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 76
    invoke-static {}, Landroidx/compose/material3/t80;->f()I

    .line 79
    move-result v0

    .line 80
    if-ne v7, v0, :cond_4

    .line 82
    move-object v0, p0

    .line 83
    move-object v2, p1

    .line 84
    move-wide v5, p2

    .line 85
    move-object v1, p4

    .line 86
    move-wide v3, p5

    .line 87
    invoke-virtual/range {v0 .. v6}, Landroidx/compose/material3/k90;->i(Landroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/t;JJ)J

    .line 90
    move-result-wide v1

    .line 91
    return-wide v1

    .line 92
    :cond_4
    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 95
    invoke-static {}, Landroidx/compose/material3/t80;->c()I

    .line 98
    move-result v0

    .line 99
    if-ne v7, v0, :cond_5

    .line 101
    move-object v0, p0

    .line 102
    move-object v2, p1

    .line 103
    move-wide v5, p2

    .line 104
    move-object v1, p4

    .line 105
    move-wide v3, p5

    .line 106
    invoke-virtual/range {v0 .. v6}, Landroidx/compose/material3/k90;->d(Landroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/t;JJ)J

    .line 109
    move-result-wide v1

    .line 110
    return-wide v1

    .line 111
    :cond_5
    move-object v0, p0

    .line 112
    move-object v1, p1

    .line 113
    move-wide v4, p2

    .line 114
    move-wide v2, p5

    .line 115
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/material3/k90;->b(Landroidx/compose/ui/unit/t;JJ)J

    .line 118
    move-result-wide v1

    .line 119
    return-wide v1
.end method

.method public final b(Landroidx/compose/ui/unit/t;JJ)J
    .locals 5
    .param p1    # Landroidx/compose/ui/unit/t;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->t()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->G()I

    .line 8
    move-result v1

    .line 9
    const/16 v2, 0x20

    .line 11
    shr-long v3, p2, v2

    .line 13
    long-to-int v3, v3

    .line 14
    const/4 v4, 0x2

    .line 15
    invoke-static {v1, v3, v4, v0}, Landroidx/appcompat/widget/a;->a(IIII)I

    .line 18
    move-result v0

    .line 19
    if-gez v0, :cond_0

    .line 21
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->t()I

    .line 24
    move-result v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    add-int v1, v0, v3

    .line 28
    shr-long/2addr p4, v2

    .line 29
    long-to-int p4, p4

    .line 30
    if-le v1, p4, :cond_1

    .line 32
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->x()I

    .line 35
    move-result p4

    .line 36
    sub-int v0, p4, v3

    .line 38
    :cond_1
    :goto_0
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->B()I

    .line 41
    move-result p4

    .line 42
    const-wide v3, 0xffffffffL

    .line 47
    and-long/2addr p2, v3

    .line 48
    long-to-int p2, p2

    .line 49
    sub-int/2addr p4, p2

    .line 50
    iget p2, p0, Landroidx/compose/material3/k90;->b:I

    .line 52
    sub-int/2addr p4, p2

    .line 53
    if-gez p4, :cond_2

    .line 55
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->j()I

    .line 58
    move-result p1

    .line 59
    iget p2, p0, Landroidx/compose/material3/k90;->b:I

    .line 61
    add-int p4, p1, p2

    .line 63
    :cond_2
    int-to-long p1, v0

    .line 64
    shl-long/2addr p1, v2

    .line 65
    int-to-long p3, p4

    .line 66
    and-long/2addr p3, v3

    .line 67
    or-long/2addr p1, p3

    .line 68
    return-wide p1
.end method

.method public final c(Landroidx/compose/ui/unit/t;JJ)J
    .locals 6
    .param p1    # Landroidx/compose/ui/unit/t;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->t()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->G()I

    .line 8
    move-result v1

    .line 9
    const/16 v2, 0x20

    .line 11
    shr-long v3, p2, v2

    .line 13
    long-to-int v3, v3

    .line 14
    const/4 v4, 0x2

    .line 15
    invoke-static {v1, v3, v4, v0}, Landroidx/appcompat/widget/a;->a(IIII)I

    .line 18
    move-result v0

    .line 19
    if-gez v0, :cond_0

    .line 21
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->t()I

    .line 24
    move-result v0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    add-int v1, v0, v3

    .line 28
    shr-long v4, p4, v2

    .line 30
    long-to-int v4, v4

    .line 31
    if-le v1, v4, :cond_1

    .line 33
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->x()I

    .line 36
    move-result v0

    .line 37
    sub-int/2addr v0, v3

    .line 38
    :cond_1
    :goto_0
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->j()I

    .line 41
    move-result v1

    .line 42
    iget v3, p0, Landroidx/compose/material3/k90;->b:I

    .line 44
    add-int/2addr v1, v3

    .line 45
    const-wide v3, 0xffffffffL

    .line 50
    and-long/2addr p2, v3

    .line 51
    long-to-int p2, p2

    .line 52
    add-int p3, v1, p2

    .line 54
    and-long/2addr p4, v3

    .line 55
    long-to-int p4, p4

    .line 56
    if-le p3, p4, :cond_2

    .line 58
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->B()I

    .line 61
    move-result p1

    .line 62
    sub-int/2addr p1, p2

    .line 63
    iget p2, p0, Landroidx/compose/material3/k90;->b:I

    .line 65
    sub-int v1, p1, p2

    .line 67
    :cond_2
    int-to-long p1, v0

    .line 68
    shl-long/2addr p1, v2

    .line 69
    int-to-long p3, v1

    .line 70
    and-long/2addr p3, v3

    .line 71
    or-long/2addr p1, p3

    .line 72
    return-wide p1
.end method

.method public final d(Landroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/t;JJ)J
    .locals 1
    .param p1    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/unit/t;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 3
    if-ne p1, v0, :cond_0

    .line 5
    move-object p1, p0

    .line 6
    invoke-virtual/range {p1 .. p6}, Landroidx/compose/material3/k90;->h(Landroidx/compose/ui/unit/t;JJ)J

    .line 9
    move-result-wide p2

    .line 10
    return-wide p2

    .line 11
    :cond_0
    move-object p1, p0

    .line 12
    invoke-virtual {p0, p2, p3, p4}, Landroidx/compose/material3/k90;->g(Landroidx/compose/ui/unit/t;J)J

    .line 15
    move-result-wide p2

    .line 16
    return-wide p2
.end method

.method public final e()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/k90;->b:I

    .line 3
    return v0
.end method

.method public final f()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/material3/k90;->a:I

    .line 3
    return v0
.end method

.method public final g(Landroidx/compose/ui/unit/t;J)J
    .locals 4
    .param p1    # Landroidx/compose/ui/unit/t;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->t()I

    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x20

    .line 7
    shr-long v2, p2, v1

    .line 9
    long-to-int v2, v2

    .line 10
    iget v3, p0, Landroidx/compose/material3/k90;->b:I

    .line 12
    add-int/2addr v2, v3

    .line 13
    sub-int/2addr v0, v2

    .line 14
    if-gez v0, :cond_0

    .line 16
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->x()I

    .line 19
    move-result v0

    .line 20
    iget v2, p0, Landroidx/compose/material3/k90;->b:I

    .line 22
    add-int/2addr v0, v2

    .line 23
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->B()I

    .line 26
    move-result v2

    .line 27
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->j()I

    .line 30
    move-result p1

    .line 31
    add-int/2addr p1, v2

    .line 32
    const-wide v2, 0xffffffffL

    .line 37
    and-long/2addr p2, v2

    .line 38
    long-to-int p2, p2

    .line 39
    sub-int/2addr p1, p2

    .line 40
    div-int/lit8 p1, p1, 0x2

    .line 42
    int-to-long p2, v0

    .line 43
    shl-long/2addr p2, v1

    .line 44
    int-to-long v0, p1

    .line 45
    and-long/2addr v0, v2

    .line 46
    or-long p1, p2, v0

    .line 48
    return-wide p1
.end method

.method public final h(Landroidx/compose/ui/unit/t;JJ)J
    .locals 4
    .param p1    # Landroidx/compose/ui/unit/t;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->x()I

    .line 4
    move-result v0

    .line 5
    iget v1, p0, Landroidx/compose/material3/k90;->b:I

    .line 7
    add-int/2addr v0, v1

    .line 8
    const/16 v1, 0x20

    .line 10
    shr-long v2, p2, v1

    .line 12
    long-to-int v2, v2

    .line 13
    add-int v3, v0, v2

    .line 15
    shr-long/2addr p4, v1

    .line 16
    long-to-int p4, p4

    .line 17
    if-le v3, p4, :cond_0

    .line 19
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->t()I

    .line 22
    move-result p4

    .line 23
    iget p5, p0, Landroidx/compose/material3/k90;->b:I

    .line 25
    add-int/2addr v2, p5

    .line 26
    sub-int v0, p4, v2

    .line 28
    :cond_0
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->B()I

    .line 31
    move-result p4

    .line 32
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->j()I

    .line 35
    move-result p1

    .line 36
    add-int/2addr p1, p4

    .line 37
    const-wide p4, 0xffffffffL

    .line 42
    and-long/2addr p2, p4

    .line 43
    long-to-int p2, p2

    .line 44
    sub-int/2addr p1, p2

    .line 45
    div-int/lit8 p1, p1, 0x2

    .line 47
    int-to-long p2, v0

    .line 48
    shl-long/2addr p2, v1

    .line 49
    int-to-long v0, p1

    .line 50
    and-long/2addr p4, v0

    .line 51
    or-long p1, p2, p4

    .line 53
    return-wide p1
.end method

.method public final i(Landroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/t;JJ)J
    .locals 6
    .param p1    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/unit/t;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/unit/x;->Ltr:Landroidx/compose/ui/unit/x;

    .line 3
    if-ne p1, v0, :cond_0

    .line 5
    invoke-virtual {p0, p2, p3, p4}, Landroidx/compose/material3/k90;->g(Landroidx/compose/ui/unit/t;J)J

    .line 8
    move-result-wide p1

    .line 9
    return-wide p1

    .line 10
    :cond_0
    move-object v0, p0

    .line 11
    move-object v1, p2

    .line 12
    move-wide v2, p3

    .line 13
    move-wide v4, p5

    .line 14
    invoke-virtual/range {v0 .. v5}, Landroidx/compose/material3/k90;->h(Landroidx/compose/ui/unit/t;JJ)J

    .line 17
    move-result-wide p1

    .line 18
    return-wide p1
.end method
