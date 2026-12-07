.class public final Landroidx/compose/material3/v80$c;
.super Ljava/lang/Object;
.source "Tooltip.kt"

# interfaces
.implements Landroidx/compose/ui/window/v;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/v80;->p(FLandroidx/compose/runtime/h0;II)Landroidx/compose/ui/window/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipDefaults$rememberTooltipPositionProvider$1$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1654:1\n54#2:1655\n54#2:1657\n54#2:1659\n59#2:1661\n85#3:1656\n85#3:1658\n85#3:1660\n90#3:1662\n80#3:1664\n32#4:1663\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipDefaults$rememberTooltipPositionProvider$1$1\n*L\n815#1:1655\n821#1:1657\n824#1:1659\n830#1:1661\n815#1:1656\n821#1:1658\n824#1:1660\n830#1:1662\n832#1:1664\n832#1:1663\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J/\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "androidx/compose/material3/v80$c",
        "Landroidx/compose/ui/window/v;",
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
        "SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipDefaults$rememberTooltipPositionProvider$1$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1654:1\n54#2:1655\n54#2:1657\n54#2:1659\n59#2:1661\n85#3:1656\n85#3:1658\n85#3:1660\n90#3:1662\n80#3:1664\n32#4:1663\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipDefaults$rememberTooltipPositionProvider$1$1\n*L\n815#1:1655\n821#1:1657\n824#1:1659\n830#1:1661\n815#1:1656\n821#1:1658\n824#1:1660\n830#1:1662\n832#1:1664\n832#1:1663\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:I


# direct methods
.method constructor <init>(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/material3/v80$c;->a:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->t()I

    .line 4
    move-result p4

    .line 5
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->G()I

    .line 8
    move-result v0

    .line 9
    const/16 v1, 0x20

    .line 11
    shr-long v2, p5, v1

    .line 13
    long-to-int v2, v2

    .line 14
    const/4 v3, 0x2

    .line 15
    invoke-static {v0, v2, v3, p4}, Landroidx/appcompat/widget/a;->a(IIII)I

    .line 18
    move-result p4

    .line 19
    if-gez p4, :cond_0

    .line 21
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->t()I

    .line 24
    move-result p4

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    add-int v0, p4, v2

    .line 28
    shr-long/2addr p2, v1

    .line 29
    long-to-int p2, p2

    .line 30
    if-le v0, p2, :cond_1

    .line 32
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->x()I

    .line 35
    move-result p2

    .line 36
    sub-int p4, p2, v2

    .line 38
    :cond_1
    :goto_0
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->B()I

    .line 41
    move-result p2

    .line 42
    const-wide v2, 0xffffffffL

    .line 47
    and-long/2addr p5, v2

    .line 48
    long-to-int p3, p5

    .line 49
    sub-int/2addr p2, p3

    .line 50
    iget p3, p0, Landroidx/compose/material3/v80$c;->a:I

    .line 52
    sub-int/2addr p2, p3

    .line 53
    if-gez p2, :cond_2

    .line 55
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->j()I

    .line 58
    move-result p1

    .line 59
    iget p2, p0, Landroidx/compose/material3/v80$c;->a:I

    .line 61
    add-int/2addr p2, p1

    .line 62
    :cond_2
    int-to-long p3, p4

    .line 63
    shl-long/2addr p3, v1

    .line 64
    int-to-long p1, p2

    .line 65
    and-long/2addr p1, v2

    .line 66
    or-long/2addr p1, p3

    .line 67
    return-wide p1
.end method
