.class public final Landroidx/compose/material3/v80$a;
.super Ljava/lang/Object;
.source "Tooltip.kt"

# interfaces
.implements Landroidx/compose/ui/window/v;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/material3/v80;->m(FLandroidx/compose/runtime/h0;II)Landroidx/compose/ui/window/v;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipDefaults$rememberPlainTooltipPositionProvider$1$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1654:1\n54#2:1655\n59#2:1657\n85#3:1656\n90#3:1658\n80#3:1660\n32#4:1659\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipDefaults$rememberPlainTooltipPositionProvider$1$1\n*L\n719#1:1655\n724#1:1657\n719#1:1656\n724#1:1658\n726#1:1660\n726#1:1659\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J/\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000b\u00a8\u0006\u000c"
    }
    d2 = {
        "androidx/compose/material3/v80$a",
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
        "SMAP\nTooltip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipDefaults$rememberPlainTooltipPositionProvider$1$1\n+ 2 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 4 IntOffset.kt\nandroidx/compose/ui/unit/IntOffsetKt\n*L\n1#1,1654:1\n54#2:1655\n59#2:1657\n85#3:1656\n90#3:1658\n80#3:1660\n32#4:1659\n*S KotlinDebug\n*F\n+ 1 Tooltip.kt\nandroidx/compose/material3/TooltipDefaults$rememberPlainTooltipPositionProvider$1$1\n*L\n719#1:1655\n724#1:1657\n719#1:1656\n724#1:1658\n726#1:1660\n726#1:1659\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic a:I


# direct methods
.method constructor <init>(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/material3/v80$a;->a:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroidx/compose/ui/unit/t;JLandroidx/compose/ui/unit/x;J)J
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->t()I

    .line 4
    move-result p2

    .line 5
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->G()I

    .line 8
    move-result p3

    .line 9
    const/16 p4, 0x20

    .line 11
    shr-long v0, p5, p4

    .line 13
    long-to-int v0, v0

    .line 14
    const/4 v1, 0x2

    .line 15
    invoke-static {p3, v0, v1, p2}, Landroidx/appcompat/widget/a;->a(IIII)I

    .line 18
    move-result p2

    .line 19
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->B()I

    .line 22
    move-result p3

    .line 23
    const-wide v0, 0xffffffffL

    .line 28
    and-long/2addr p5, v0

    .line 29
    long-to-int p5, p5

    .line 30
    sub-int/2addr p3, p5

    .line 31
    iget p5, p0, Landroidx/compose/material3/v80$a;->a:I

    .line 33
    sub-int/2addr p3, p5

    .line 34
    if-gez p3, :cond_0

    .line 36
    invoke-virtual {p1}, Landroidx/compose/ui/unit/t;->j()I

    .line 39
    move-result p1

    .line 40
    iget p3, p0, Landroidx/compose/material3/v80$a;->a:I

    .line 42
    add-int/2addr p3, p1

    .line 43
    :cond_0
    int-to-long p1, p2

    .line 44
    shl-long/2addr p1, p4

    .line 45
    int-to-long p3, p3

    .line 46
    and-long/2addr p3, v0

    .line 47
    or-long/2addr p1, p3

    .line 48
    return-wide p1
.end method
