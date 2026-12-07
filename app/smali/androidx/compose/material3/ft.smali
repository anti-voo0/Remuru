.class public final Landroidx/compose/material3/ft;
.super Ljava/lang/Object;
.source "Ripple.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0005\u0010\u0006\u001a\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\n"
    }
    d2 = {
        "Landroidx/compose/material3/ft;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/material/ripple/l;",
        "b",
        "Landroidx/compose/material/ripple/l;",
        "a",
        "()Landroidx/compose/material/ripple/l;",
        "RippleAlpha",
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


# static fields
.field public static final a:Landroidx/compose/material3/ft;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Landroidx/compose/material/ripple/l;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final c:I


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/ft;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/material3/ft;->a:Landroidx/compose/material3/ft;

    .line 8
    new-instance v0, Landroidx/compose/material/ripple/l;

    .line 10
    const v1, 0x3e23d70a    # 0.16f

    .line 13
    const v2, 0x3da3d70a    # 0.08f

    .line 16
    const v3, 0x3dcccccd    # 0.1f

    .line 19
    invoke-direct {v0, v1, v3, v2, v3}, Landroidx/compose/material/ripple/l;-><init>(FFFF)V

    .line 22
    sput-object v0, Landroidx/compose/material3/ft;->b:Landroidx/compose/material/ripple/l;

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
.method public final a()Landroidx/compose/material/ripple/l;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/material3/ft;->b:Landroidx/compose/material/ripple/l;

    .line 3
    return-object v0
.end method
