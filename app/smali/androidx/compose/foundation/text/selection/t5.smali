.class public final Landroidx/compose/foundation/text/selection/t5;
.super Landroidx/compose/foundation/text/selection/m;
.source "TextPreparedSelection.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroidx/compose/foundation/text/selection/m<",
        "Landroidx/compose/foundation/text/selection/t5;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\u0008\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0008\u0008\u0002\u0010\t\u001a\u00020\u0008\u0012\u0008\u0008\u0002\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "Landroidx/compose/foundation/text/selection/t5;",
        "Landroidx/compose/foundation/text/selection/m;",
        "Landroidx/compose/ui/text/f;",
        "originalText",
        "Landroidx/compose/ui/text/t4;",
        "originalSelection",
        "Landroidx/compose/ui/text/m4;",
        "layoutResult",
        "Landroidx/compose/ui/text/input/m0;",
        "offsetMapping",
        "Landroidx/compose/foundation/text/selection/u5;",
        "state",
        "<init>",
        "(Landroidx/compose/ui/text/f;JLandroidx/compose/ui/text/m4;Landroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/selection/u5;Lkotlin/jvm/internal/DefaultConstructorMarker;)V",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final k:I = 0x8


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private constructor <init>(Landroidx/compose/ui/text/f;JLandroidx/compose/ui/text/m4;Landroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/selection/u5;)V
    .locals 8

    .prologue
    const/4 v7, 0x0

    move-object v0, p0

    move-object v1, p1

    move-wide v2, p2

    move-object v4, p4

    move-object v5, p5

    move-object v6, p6

    .line 1
    invoke-direct/range {v0 .. v7}, Landroidx/compose/foundation/text/selection/m;-><init>(Landroidx/compose/ui/text/f;JLandroidx/compose/ui/text/m4;Landroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/selection/u5;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/text/f;JLandroidx/compose/ui/text/m4;Landroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/selection/u5;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 8

    .prologue
    and-int/lit8 v0, p7, 0x4

    if-eqz v0, :cond_0

    const/4 p4, 0x0

    :cond_0
    move-object v4, p4

    and-int/lit8 p4, p7, 0x8

    if-eqz p4, :cond_1

    .line 3
    sget-object p4, Landroidx/compose/ui/text/input/m0;->a:Landroidx/compose/ui/text/input/m0$a;

    invoke-virtual {p4}, Landroidx/compose/ui/text/input/m0$a;->a()Landroidx/compose/ui/text/input/m0;

    move-result-object p5

    :cond_1
    move-object v5, p5

    and-int/lit8 p4, p7, 0x10

    if-eqz p4, :cond_2

    .line 4
    new-instance p6, Landroidx/compose/foundation/text/selection/u5;

    invoke-direct {p6}, Landroidx/compose/foundation/text/selection/u5;-><init>()V

    :cond_2
    move-object v6, p6

    const/4 v7, 0x0

    move-object v0, p0

    move-object v1, p1

    move-wide v2, p2

    .line 5
    invoke-direct/range {v0 .. v7}, Landroidx/compose/foundation/text/selection/m;-><init>(Landroidx/compose/ui/text/f;JLandroidx/compose/ui/text/m4;Landroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/selection/u5;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/text/f;JLandroidx/compose/ui/text/m4;Landroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/selection/u5;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 8

    .prologue
    const/4 v7, 0x0

    move-object v0, p0

    move-object v1, p1

    move-wide v2, p2

    move-object v4, p4

    move-object v5, p5

    move-object v6, p6

    .line 2
    invoke-direct/range {v0 .. v7}, Landroidx/compose/foundation/text/selection/m;-><init>(Landroidx/compose/ui/text/f;JLandroidx/compose/ui/text/m4;Landroidx/compose/ui/text/input/m0;Landroidx/compose/foundation/text/selection/u5;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method
