.class public final Lc0/j;
.super Ljava/lang/Object;
.source "BottomAppBarTokens.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBottomAppBarTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomAppBarTokens.kt\nandroidx/compose/material3/tokens/BottomAppBarTokens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,29:1\n118#2:30\n*S KotlinDebug\n*F\n+ 1 BottomAppBarTokens.kt\nandroidx/compose/material3/tokens/BottomAppBarTokens\n*L\n26#1:30\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u00c1\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008R\u0017\u0010\u000e\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u000c\u001a\u0004\u0008\u0005\u0010\rR\u0017\u0010\u0010\u001a\u00020\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u000c\u001a\u0004\u0008\u000b\u0010\rR\u0017\u0010\u0015\u001a\u00020\u00118\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u000f\u0010\u0014\u00a8\u0006\u0016"
    }
    d2 = {
        "Lc0/j;",
        "",
        "<init>",
        "()V",
        "Lc0/u;",
        "b",
        "Lc0/u;",
        "a",
        "()Lc0/u;",
        "ContainerColor",
        "Landroidx/compose/ui/unit/i;",
        "c",
        "F",
        "()F",
        "ContainerElevation",
        "d",
        "ContainerHeight",
        "Lc0/j2;",
        "e",
        "Lc0/j2;",
        "()Lc0/j2;",
        "ContainerShape",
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
        "SMAP\nBottomAppBarTokens.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BottomAppBarTokens.kt\nandroidx/compose/material3/tokens/BottomAppBarTokens\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,29:1\n118#2:30\n*S KotlinDebug\n*F\n+ 1 BottomAppBarTokens.kt\nandroidx/compose/material3/tokens/BottomAppBarTokens\n*L\n26#1:30\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Lc0/j;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Lc0/u;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:F

.field private static final d:F

.field private static final e:Lc0/j2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final f:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lc0/j;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Lc0/j;->a:Lc0/j;

    .line 8
    sget-object v0, Lc0/u;->SurfaceContainer:Lc0/u;

    .line 10
    sput-object v0, Lc0/j;->b:Lc0/u;

    .line 12
    sget-object v0, Lc0/e0;->a:Lc0/e0;

    .line 14
    invoke-virtual {v0}, Lc0/e0;->c()F

    .line 17
    move-result v0

    .line 18
    sput v0, Lc0/j;->c:F

    .line 20
    const-wide/high16 v0, 0x4054000000000000L    # 80.0

    .line 22
    double-to-float v0, v0

    .line 23
    sput v0, Lc0/j;->d:F

    .line 25
    sget-object v0, Lc0/j2;->CornerNone:Lc0/j2;

    .line 27
    sput-object v0, Lc0/j;->e:Lc0/j2;

    .line 29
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
.method public final a()Lc0/u;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lc0/j;->b:Lc0/u;

    .line 3
    return-object v0
.end method

.method public final b()F
    .locals 1

    .prologue
    .line 1
    sget v0, Lc0/j;->c:F

    .line 3
    return v0
.end method

.method public final c()F
    .locals 1

    .prologue
    .line 1
    sget v0, Lc0/j;->d:F

    .line 3
    return v0
.end method

.method public final d()Lc0/j2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lc0/j;->e:Lc0/j2;

    .line 3
    return-object v0
.end method
