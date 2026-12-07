.class public final Landroidx/compose/animation/core/c0;
.super Ljava/lang/Object;
.source "ArcSpline.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0010\u0006\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0018\n\u0002\u0010\u0007\n\u0002\u0008\u0005\n\u0002\u0010\u0014\n\u0002\u0008\u0004\u001a\u0018\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0080\u0008\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\"\u0014\u0010\u0007\u001a\u00020\u00048\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0006\"\u0014\u0010\u0008\u001a\u00020\u00048\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u0002\u0010\u0006\"\u0014\u0010\n\u001a\u00020\u00048\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u0006\"\u0014\u0010\u000c\u001a\u00020\u00048\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u0006\"\u0014\u0010\u000e\u001a\u00020\u00048\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u0006\"\u0014\u0010\u0010\u001a\u00020\u00048\u0000X\u0080T\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0006\"\u0014\u0010\u0012\u001a\u00020\u00048\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0006\"\u0014\u0010\u0014\u001a\u00020\u00048\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0006\"\u0014\u0010\u0016\u001a\u00020\u00048\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0006\"\u0014\u0010\u0018\u001a\u00020\u00048\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0006\"\u0014\u0010\u001a\u001a\u00020\u00048\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u0006\"\u0014\u0010\u001c\u001a\u00020\u00048\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u0006\"\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001f\"\u0014\u0010\"\u001a\u00020\u001d8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008!\u0010\u001f\"\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008$\u0010%\u00a8\u0006\'"
    }
    d2 = {
        "",
        "value",
        "b",
        "(D)D",
        "",
        "a",
        "I",
        "ArcSplineArcStartLinear",
        "ArcSplineArcStartVertical",
        "c",
        "ArcSplineArcStartHorizontal",
        "d",
        "ArcSplineArcStartFlip",
        "e",
        "ArcSplineArcBelow",
        "f",
        "ArcSplineArcAbove",
        "g",
        "StartVertical",
        "h",
        "StartHorizontal",
        "i",
        "StartLinear",
        "j",
        "DownArc",
        "k",
        "UpArc",
        "l",
        "LutSize",
        "",
        "m",
        "F",
        "Epsilon",
        "n",
        "HalfPi",
        "",
        "o",
        "[F",
        "OurPercentCache",
        "animation-core"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final a:I = 0x0

.field public static final b:I = 0x1

.field public static final c:I = 0x2

.field public static final d:I = 0x3

.field public static final e:I = 0x4

.field public static final f:I = 0x5

.field private static final g:I = 0x1

.field private static final h:I = 0x2

.field private static final i:I = 0x3

.field private static final j:I = 0x4

.field private static final k:I = 0x5

.field private static final l:I = 0x65

.field private static final m:F = 0.001f

.field private static final n:F = 1.5707964f

.field private static final o:[F
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0x5b

    .line 3
    new-array v0, v0, [F

    .line 5
    sput-object v0, Landroidx/compose/animation/core/c0;->o:[F

    .line 7
    return-void
.end method

.method public static final synthetic a()[F
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/core/c0;->o:[F

    .line 3
    return-object v0
.end method

.method public static final b(D)D
    .locals 2

    .prologue
    .line 1
    const-wide v0, 0x3f91df46a2529d39L    # 0.017453292519943295

    .line 6
    mul-double/2addr p0, v0

    .line 7
    return-wide p0
.end method
