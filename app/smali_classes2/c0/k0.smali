.class public final Lc0/k0;
.super Ljava/lang/Object;
.source "FabBaselineTokens.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFabBaselineTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FabBaselineTokens.kt\nandroidx/compose/material3/tokens/FabBaselineTokens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,29:1\n118#2:30\n118#2:31\n118#2:32\n*S KotlinDebug\n*F\n+ 1 FabBaselineTokens.kt\nandroidx/compose/material3/tokens/FabBaselineTokens\n*L\n24#1:30\n26#1:31\n27#1:32\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u00c1\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008R\u0017\u0010\u000e\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\u0005\u0010\rR\u0017\u0010\u0010\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0006\u001a\u0004\u0008\u000b\u0010\u0008R\u0017\u0010\u0012\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0006\u001a\u0004\u0008\u000f\u0010\u0008\u00a8\u0006\u0013"
    }
    d2 = {
        "Lc0/k0;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/ui/unit/i;",
        "b",
        "F",
        "a",
        "()F",
        "ContainerHeight",
        "Lc0/j2;",
        "c",
        "Lc0/j2;",
        "()Lc0/j2;",
        "ContainerShape",
        "d",
        "ContainerWidth",
        "e",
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
        "SMAP\nFabBaselineTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FabBaselineTokens.kt\nandroidx/compose/material3/tokens/FabBaselineTokens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,29:1\n118#2:30\n118#2:31\n118#2:32\n*S KotlinDebug\n*F\n+ 1 FabBaselineTokens.kt\nandroidx/compose/material3/tokens/FabBaselineTokens\n*L\n24#1:30\n26#1:31\n27#1:32\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Lc0/k0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:F

.field private static final c:Lc0/j2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final d:F

.field private static final e:F

.field public static final f:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lc0/k0;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lc0/k0;->a:Lc0/k0;

    .line 8
    const-wide/high16 v0, 0x404c000000000000L    # 56.0

    .line 10
    double-to-float v0, v0

    .line 11
    sput v0, Lc0/k0;->b:F

    .line 13
    sget-object v1, Lc0/j2;->CornerLarge:Lc0/j2;

    .line 15
    sput-object v1, Lc0/k0;->c:Lc0/j2;

    .line 17
    sput v0, Lc0/k0;->d:F

    .line 19
    const-wide/high16 v0, 0x4038000000000000L    # 24.0

    .line 21
    double-to-float v0, v0

    .line 22
    sput v0, Lc0/k0;->e:F

    .line 24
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
    sget v0, Lc0/k0;->b:F

    .line 3
    return v0
.end method

.method public final b()Lc0/j2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lc0/k0;->c:Lc0/j2;

    .line 3
    return-object v0
.end method

.method public final c()F
    .locals 1

    .prologue
    .line 1
    sget v0, Lc0/k0;->d:F

    .line 3
    return v0
.end method

.method public final d()F
    .locals 1

    .prologue
    .line 1
    sget v0, Lc0/k0;->e:F

    .line 3
    return v0
.end method
