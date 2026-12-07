.class public final Landroidx/compose/material/jh;
.super Ljava/lang/Object;
.source "Ripple.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000>\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u001a-\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u0004H\u0007\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u001a+\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\t2\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002H\u0007\u00a2\u0006\u0004\u0008\n\u0010\u000b\"\u001f\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u000c8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011\"\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0014\u0010\u0015\"\u0014\u0010\u0018\u001a\u00020\u00138\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0015\"\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u001b\"\u0014\u0010\u001e\u001a\u00020\u00198\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010\u001b\"\u0014\u0010\u001f\u001a\u00020\u00198\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u001b\u00a8\u0006 "
    }
    d2 = {
        "",
        "bounded",
        "Landroidx/compose/ui/unit/i;",
        "radius",
        "Landroidx/compose/ui/graphics/h2;",
        "color",
        "Landroidx/compose/foundation/e4;",
        "g",
        "(ZFJ)Landroidx/compose/foundation/e4;",
        "Landroidx/compose/ui/graphics/o2;",
        "i",
        "(Landroidx/compose/ui/graphics/o2;ZF)Landroidx/compose/foundation/e4;",
        "Landroidx/compose/runtime/g6;",
        "Landroidx/compose/material/gh;",
        "a",
        "Landroidx/compose/runtime/g6;",
        "f",
        "()Landroidx/compose/runtime/g6;",
        "LocalRippleConfiguration",
        "Landroidx/compose/material/kh;",
        "b",
        "Landroidx/compose/material/kh;",
        "DefaultBoundedRipple",
        "c",
        "DefaultUnboundedRipple",
        "Landroidx/compose/material/ripple/l;",
        "d",
        "Landroidx/compose/material/ripple/l;",
        "LightThemeHighContrastRippleAlpha",
        "e",
        "LightThemeLowContrastRippleAlpha",
        "DarkThemeRippleAlpha",
        "material"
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
.field private static final a:Landroidx/compose/runtime/g6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/material/gh;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Landroidx/compose/material/kh;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:Landroidx/compose/material/kh;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final d:Landroidx/compose/material/ripple/l;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final e:Landroidx/compose/material/ripple/l;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final f:Landroidx/compose/material/ripple/l;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 14

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/ih;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const/4 v1, 0x1

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-static {v2, v0, v1, v2}, Landroidx/compose/runtime/y0;->l(Landroidx/compose/runtime/r8;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Landroidx/compose/runtime/g6;

    .line 11
    move-result-object v0

    .line 12
    sput-object v0, Landroidx/compose/material/jh;->a:Landroidx/compose/runtime/g6;

    .line 14
    new-instance v1, Landroidx/compose/material/kh;

    .line 16
    sget-object v0, Landroidx/compose/ui/unit/i;->b:Landroidx/compose/ui/unit/i$a;

    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    invoke-static {}, Landroidx/compose/ui/unit/i;->c()F

    .line 24
    move-result v3

    .line 25
    sget-object v7, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 27
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 33
    move-result-wide v4

    .line 34
    const/4 v6, 0x0

    .line 35
    const/4 v2, 0x1

    .line 36
    invoke-direct/range {v1 .. v6}, Landroidx/compose/material/kh;-><init>(ZFJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 39
    sput-object v1, Landroidx/compose/material/jh;->b:Landroidx/compose/material/kh;

    .line 41
    new-instance v8, Landroidx/compose/material/kh;

    .line 43
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 46
    invoke-static {}, Landroidx/compose/ui/unit/i;->c()F

    .line 49
    move-result v10

    .line 50
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 53
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 56
    move-result-wide v11

    .line 57
    const/4 v13, 0x0

    .line 58
    const/4 v9, 0x0

    .line 59
    invoke-direct/range {v8 .. v13}, Landroidx/compose/material/kh;-><init>(ZFJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 62
    sput-object v8, Landroidx/compose/material/jh;->c:Landroidx/compose/material/kh;

    .line 64
    new-instance v0, Landroidx/compose/material/ripple/l;

    .line 66
    const v1, 0x3e23d70a    # 0.16f

    .line 69
    const v2, 0x3e75c28f    # 0.24f

    .line 72
    const v3, 0x3da3d70a    # 0.08f

    .line 75
    invoke-direct {v0, v1, v2, v3, v2}, Landroidx/compose/material/ripple/l;-><init>(FFFF)V

    .line 78
    sput-object v0, Landroidx/compose/material/jh;->d:Landroidx/compose/material/ripple/l;

    .line 80
    new-instance v0, Landroidx/compose/material/ripple/l;

    .line 82
    const v1, 0x3df5c28f    # 0.12f

    .line 85
    const v2, 0x3d23d70a    # 0.04f

    .line 88
    invoke-direct {v0, v3, v1, v2, v1}, Landroidx/compose/material/ripple/l;-><init>(FFFF)V

    .line 91
    sput-object v0, Landroidx/compose/material/jh;->e:Landroidx/compose/material/ripple/l;

    .line 93
    new-instance v0, Landroidx/compose/material/ripple/l;

    .line 95
    const v4, 0x3dcccccd    # 0.1f

    .line 98
    invoke-direct {v0, v3, v1, v2, v4}, Landroidx/compose/material/ripple/l;-><init>(FFFF)V

    .line 101
    sput-object v0, Landroidx/compose/material/jh;->f:Landroidx/compose/material/ripple/l;

    .line 103
    return-void
.end method

.method public static synthetic a()Landroidx/compose/material/gh;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/material/jh;->b()Landroidx/compose/material/gh;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method private static final b()Landroidx/compose/material/gh;
    .locals 6

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/gh;

    .line 3
    const/4 v4, 0x3

    .line 4
    const/4 v5, 0x0

    .line 5
    const-wide/16 v1, 0x0

    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material/gh;-><init>(JLandroidx/compose/material/ripple/l;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 11
    return-object v0
.end method

.method public static final synthetic c()Landroidx/compose/material/ripple/l;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material/jh;->f:Landroidx/compose/material/ripple/l;

    .line 3
    return-object v0
.end method

.method public static final synthetic d()Landroidx/compose/material/ripple/l;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material/jh;->d:Landroidx/compose/material/ripple/l;

    .line 3
    return-object v0
.end method

.method public static final synthetic e()Landroidx/compose/material/ripple/l;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material/jh;->e:Landroidx/compose/material/ripple/l;

    .line 3
    return-object v0
.end method

.method public static final f()Landroidx/compose/runtime/g6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/material/gh;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material/jh;->a:Landroidx/compose/runtime/g6;

    .line 3
    return-object v0
.end method

.method public static final g(ZFJ)Landroidx/compose/foundation/e4;
    .locals 6
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/unit/i;->b:Landroidx/compose/ui/unit/i$a;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    invoke-static {}, Landroidx/compose/ui/unit/i;->c()F

    .line 9
    move-result v0

    .line 10
    invoke-static {p1, v0}, Landroidx/compose/ui/unit/i;->l(FF)Z

    .line 13
    move-result v0

    .line 14
    if-eqz v0, :cond_1

    .line 16
    sget-object v0, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 21
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 24
    move-result-wide v0

    .line 25
    invoke-static {p2, p3, v0, v1}, Lkotlin/ULong;->o(JJ)Z

    .line 28
    move-result v0

    .line 29
    if-eqz v0, :cond_1

    .line 31
    if-eqz p0, :cond_0

    .line 33
    sget-object p0, Landroidx/compose/material/jh;->b:Landroidx/compose/material/kh;

    .line 35
    return-object p0

    .line 36
    :cond_0
    sget-object p0, Landroidx/compose/material/jh;->c:Landroidx/compose/material/kh;

    .line 38
    return-object p0

    .line 39
    :cond_1
    new-instance v0, Landroidx/compose/material/kh;

    .line 41
    const/4 v5, 0x0

    .line 42
    move v1, p0

    .line 43
    move v2, p1

    .line 44
    move-wide v3, p2

    .line 45
    invoke-direct/range {v0 .. v5}, Landroidx/compose/material/kh;-><init>(ZFJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 48
    return-object v0
.end method

.method public static h(ZFJILjava/lang/Object;)Landroidx/compose/foundation/e4;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    if-eqz p5, :cond_0

    .line 5
    const/4 p0, 0x1

    .line 6
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 8
    if-eqz p5, :cond_1

    .line 10
    sget-object p1, Landroidx/compose/ui/unit/i;->b:Landroidx/compose/ui/unit/i$a;

    .line 12
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    invoke-static {}, Landroidx/compose/ui/unit/i;->c()F

    .line 18
    move-result p1

    .line 19
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 21
    if-eqz p4, :cond_2

    .line 23
    sget-object p2, Landroidx/compose/ui/graphics/h2;->b:Landroidx/compose/ui/graphics/h2$a;

    .line 25
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 28
    invoke-static {}, Landroidx/compose/ui/graphics/h2;->k()J

    .line 31
    move-result-wide p2

    .line 32
    :cond_2
    invoke-static {p0, p1, p2, p3}, Landroidx/compose/material/jh;->g(ZFJ)Landroidx/compose/foundation/e4;

    .line 35
    move-result-object p0

    .line 36
    return-object p0
.end method

.method public static final i(Landroidx/compose/ui/graphics/o2;ZF)Landroidx/compose/foundation/e4;
    .locals 2
    .param p0    # Landroidx/compose/ui/graphics/o2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material/kh;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p1, p2, p0, v1}, Landroidx/compose/material/kh;-><init>(ZFLandroidx/compose/ui/graphics/o2;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 7
    return-object v0
.end method

.method public static j(Landroidx/compose/ui/graphics/o2;ZFILjava/lang/Object;)Landroidx/compose/foundation/e4;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p4, p3, 0x2

    .line 3
    if-eqz p4, :cond_0

    .line 5
    const/4 p1, 0x1

    .line 6
    :cond_0
    and-int/lit8 p3, p3, 0x4

    .line 8
    if-eqz p3, :cond_1

    .line 10
    sget-object p2, Landroidx/compose/ui/unit/i;->b:Landroidx/compose/ui/unit/i$a;

    .line 12
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 15
    invoke-static {}, Landroidx/compose/ui/unit/i;->c()F

    .line 18
    move-result p2

    .line 19
    :cond_1
    invoke-static {p0, p1, p2}, Landroidx/compose/material/jh;->i(Landroidx/compose/ui/graphics/o2;ZF)Landroidx/compose/foundation/e4;

    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method
