.class public final Landroidx/compose/animation/core/v0;
.super Ljava/lang/Object;
.source "Easing.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0010\u0007\n\u0002\u0008\u0003\"\u0017\u0010\u0005\u001a\u00020\u00008\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0001\u0010\u0002\u001a\u0004\u0008\u0003\u0010\u0004\"\u0017\u0010\u0008\u001a\u00020\u00008\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0006\u0010\u0002\u001a\u0004\u0008\u0007\u0010\u0004\"\u0017\u0010\n\u001a\u00020\u00008\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\u0002\u001a\u0004\u0008\t\u0010\u0004\"\u0017\u0010\u000c\u001a\u00020\u00008\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0003\u0010\u0002\u001a\u0004\u0008\u000b\u0010\u0004\"\u0014\u0010\u000f\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000e\u00a8\u0006\u0010"
    }
    d2 = {
        "Landroidx/compose/animation/core/l0;",
        "a",
        "Landroidx/compose/animation/core/l0;",
        "d",
        "()Landroidx/compose/animation/core/l0;",
        "FastOutSlowInEasing",
        "b",
        "f",
        "LinearOutSlowInEasing",
        "c",
        "FastOutLinearInEasing",
        "e",
        "LinearEasing",
        "",
        "F",
        "OneUlpAt1",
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
.field private static final a:Landroidx/compose/animation/core/l0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Landroidx/compose/animation/core/l0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:Landroidx/compose/animation/core/l0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final d:Landroidx/compose/animation/core/l0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final e:F = 1.1920929E-7f


# direct methods
.method static constructor <clinit>()V
    .locals 5

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/core/e0;

    .line 3
    const v1, 0x3ecccccd    # 0.4f

    .line 6
    const/4 v2, 0x0

    .line 7
    const v3, 0x3e4ccccd    # 0.2f

    .line 10
    const/high16 v4, 0x3f800000    # 1.0f

    .line 12
    invoke-direct {v0, v1, v2, v3, v4}, Landroidx/compose/animation/core/e0;-><init>(FFFF)V

    .line 15
    sput-object v0, Landroidx/compose/animation/core/v0;->a:Landroidx/compose/animation/core/l0;

    .line 17
    new-instance v0, Landroidx/compose/animation/core/e0;

    .line 19
    invoke-direct {v0, v2, v2, v3, v4}, Landroidx/compose/animation/core/e0;-><init>(FFFF)V

    .line 22
    sput-object v0, Landroidx/compose/animation/core/v0;->b:Landroidx/compose/animation/core/l0;

    .line 24
    new-instance v0, Landroidx/compose/animation/core/e0;

    .line 26
    invoke-direct {v0, v1, v2, v4, v4}, Landroidx/compose/animation/core/e0;-><init>(FFFF)V

    .line 29
    sput-object v0, Landroidx/compose/animation/core/v0;->c:Landroidx/compose/animation/core/l0;

    .line 31
    new-instance v0, Landroidx/compose/animation/core/u0;

    .line 33
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 36
    sput-object v0, Landroidx/compose/animation/core/v0;->d:Landroidx/compose/animation/core/l0;

    .line 38
    return-void
.end method

.method public static a(F)F
    .locals 0

    .prologue
    .line 1
    return p0
.end method

.method private static final b(F)F
    .locals 0

    .prologue
    .line 1
    return p0
.end method

.method public static final c()Landroidx/compose/animation/core/l0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/core/v0;->c:Landroidx/compose/animation/core/l0;

    .line 3
    return-object v0
.end method

.method public static final d()Landroidx/compose/animation/core/l0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/core/v0;->a:Landroidx/compose/animation/core/l0;

    .line 3
    return-object v0
.end method

.method public static final e()Landroidx/compose/animation/core/l0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/core/v0;->d:Landroidx/compose/animation/core/l0;

    .line 3
    return-object v0
.end method

.method public static final f()Landroidx/compose/animation/core/l0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/core/v0;->b:Landroidx/compose/animation/core/l0;

    .line 3
    return-object v0
.end method
