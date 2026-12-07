.class public final Landroidx/compose/animation/a2;
.super Ljava/lang/Object;
.source "SharedTransitionScope.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/animation/a2$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u00c7\u0002\u0018\u00002\u00020\u0001:\u0001\nB\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\u000b"
    }
    d2 = {
        "Landroidx/compose/animation/a2;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/animation/y;",
        "b",
        "Landroidx/compose/animation/y;",
        "c",
        "()Landroidx/compose/animation/y;",
        "BoundsTransform",
        "a",
        "animation"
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
.field public static final a:Landroidx/compose/animation/a2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Landroidx/compose/animation/y;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final c:I = 0x8


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/animation/a2;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/animation/a2;->a:Landroidx/compose/animation/a2;

    .line 8
    new-instance v0, Landroidx/compose/animation/z1;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    sput-object v0, Landroidx/compose/animation/a2;->b:Landroidx/compose/animation/y;

    .line 15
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

.method public static a(Lo0/j;Lo0/j;)Landroidx/compose/animation/core/z0;
    .locals 0

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/animation/d2;->e()Landroidx/compose/animation/core/s2;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final b(Lo0/j;Lo0/j;)Landroidx/compose/animation/core/z0;
    .locals 0

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/animation/d2;->e()Landroidx/compose/animation/core/s2;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method


# virtual methods
.method public final c()Landroidx/compose/animation/y;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/a2;->b:Landroidx/compose/animation/y;

    .line 3
    return-object v0
.end method
