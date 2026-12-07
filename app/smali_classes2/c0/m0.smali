.class public final Lc0/m0;
.super Ljava/lang/Object;
.source "FabMediumTokens.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFabMediumTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FabMediumTokens.kt\nandroidx/compose/material3/tokens/FabMediumTokens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,30:1\n118#2:31\n118#2:32\n118#2:33\n*S KotlinDebug\n*F\n+ 1 FabMediumTokens.kt\nandroidx/compose/material3/tokens/FabMediumTokens\n*L\n24#1:31\n27#1:32\n28#1:33\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u00c1\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008R\u0017\u0010\u000b\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u0006\u001a\u0004\u0008\u0005\u0010\u0008R\u0017\u0010\r\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\u0006\u001a\u0004\u0008\n\u0010\u0008\u00a8\u0006\u000e"
    }
    d2 = {
        "Lc0/m0;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/ui/unit/i;",
        "b",
        "F",
        "a",
        "()F",
        "ContainerHeight",
        "c",
        "ContainerWidth",
        "d",
        "IconSize",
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
        "SMAP\nFabMediumTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FabMediumTokens.kt\nandroidx/compose/material3/tokens/FabMediumTokens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,30:1\n118#2:31\n118#2:32\n118#2:33\n*S KotlinDebug\n*F\n+ 1 FabMediumTokens.kt\nandroidx/compose/material3/tokens/FabMediumTokens\n*L\n24#1:31\n27#1:32\n28#1:33\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Lc0/m0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:F

.field private static final c:F

.field private static final d:F

.field public static final e:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lc0/m0;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lc0/m0;->a:Lc0/m0;

    .line 8
    const-wide/high16 v0, 0x4054000000000000L    # 80.0

    .line 10
    double-to-float v0, v0

    .line 11
    sput v0, Lc0/m0;->b:F

    .line 13
    sput v0, Lc0/m0;->c:F

    .line 15
    const-wide/high16 v0, 0x403c000000000000L    # 28.0

    .line 17
    double-to-float v0, v0

    .line 18
    sput v0, Lc0/m0;->d:F

    .line 20
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final a()F
    .locals 1

    .prologue
    .line 1
    sget v0, Lc0/m0;->b:F

    .line 3
    return v0
.end method

.method public final b()F
    .locals 1

    .prologue
    .line 1
    sget v0, Lc0/m0;->c:F

    .line 3
    return v0
.end method

.method public final c()F
    .locals 1

    .prologue
    .line 1
    sget v0, Lc0/m0;->d:F

    .line 3
    return v0
.end method
