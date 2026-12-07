.class public final Landroidx/compose/animation/h;
.super Ljava/lang/Object;
.source "AnimateBoundsModifier.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0007\u001a7\u0010\u0008\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\t\"\u0014\u0010\u000c\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000b\u00a8\u0006\r"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "Landroidx/compose/ui/layout/b1;",
        "lookaheadScope",
        "modifier",
        "Landroidx/compose/animation/y;",
        "boundsTransform",
        "",
        "animateMotionFrameOfReference",
        "c",
        "(Landroidx/compose/ui/g0;Landroidx/compose/ui/layout/b1;Landroidx/compose/ui/g0;Landroidx/compose/animation/y;Z)Landroidx/compose/ui/g0;",
        "a",
        "Landroidx/compose/animation/y;",
        "DefaultBoundsTransform",
        "animation"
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
.field private static final a:Landroidx/compose/animation/y;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/g;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/animation/h;->a:Landroidx/compose/animation/y;

    .line 8
    return-void
.end method

.method public static synthetic a(Lo0/j;Lo0/j;)Landroidx/compose/animation/core/z0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/animation/h;->b(Lo0/j;Lo0/j;)Landroidx/compose/animation/core/z0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final b(Lo0/j;Lo0/j;)Landroidx/compose/animation/core/z0;
    .locals 2

    .prologue
    .line 1
    sget-object p0, Lo0/j;->e:Lo0/j$a;

    .line 3
    invoke-static {p0}, Landroidx/compose/animation/core/l5;->h(Lo0/j$a;)Lo0/j;

    .line 6
    move-result-object p0

    .line 7
    new-instance p1, Landroidx/compose/animation/core/s2;

    .line 9
    const/high16 v0, 0x3f800000    # 1.0f

    .line 11
    const/high16 v1, 0x43c80000    # 400.0f

    .line 13
    invoke-direct {p1, v0, v1, p0}, Landroidx/compose/animation/core/s2;-><init>(FFLjava/lang/Object;)V

    .line 16
    return-object p1
.end method

.method public static final c(Landroidx/compose/ui/g0;Landroidx/compose/ui/layout/b1;Landroidx/compose/ui/g0;Landroidx/compose/animation/y;Z)Landroidx/compose/ui/g0;
    .locals 2
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/ui/layout/b1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/animation/y;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/u;

    .line 3
    sget-object v1, Landroidx/compose/animation/h$a;->b:Landroidx/compose/animation/h$a;

    .line 5
    invoke-direct {v0, p1, p3, v1, p4}, Landroidx/compose/animation/u;-><init>(Landroidx/compose/ui/layout/b1;Landroidx/compose/animation/y;Lkotlin/jvm/functions/Function2;Z)V

    .line 8
    invoke-interface {p0, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 11
    move-result-object p0

    .line 12
    invoke-interface {p0, p2}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 15
    move-result-object p0

    .line 16
    new-instance p2, Landroidx/compose/animation/u;

    .line 18
    sget-object v0, Landroidx/compose/animation/h$b;->b:Landroidx/compose/animation/h$b;

    .line 20
    invoke-direct {p2, p1, p3, v0, p4}, Landroidx/compose/animation/u;-><init>(Landroidx/compose/ui/layout/b1;Landroidx/compose/animation/y;Lkotlin/jvm/functions/Function2;Z)V

    .line 23
    invoke-interface {p0, p2}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 26
    move-result-object p0

    .line 27
    return-object p0
.end method

.method public static synthetic d(Landroidx/compose/ui/g0;Landroidx/compose/ui/layout/b1;Landroidx/compose/ui/g0;Landroidx/compose/animation/y;ZILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p6, p5, 0x2

    .line 3
    if-eqz p6, :cond_0

    .line 5
    sget-object p2, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 7
    :cond_0
    and-int/lit8 p6, p5, 0x4

    .line 9
    if-eqz p6, :cond_1

    .line 11
    sget-object p3, Landroidx/compose/animation/h;->a:Landroidx/compose/animation/y;

    .line 13
    :cond_1
    and-int/lit8 p5, p5, 0x8

    .line 15
    if-eqz p5, :cond_2

    .line 17
    const/4 p4, 0x0

    .line 18
    :cond_2
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/animation/h;->c(Landroidx/compose/ui/g0;Landroidx/compose/ui/layout/b1;Landroidx/compose/ui/g0;Landroidx/compose/animation/y;Z)Landroidx/compose/ui/g0;

    .line 21
    move-result-object p0

    .line 22
    return-object p0
.end method
