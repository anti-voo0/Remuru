.class public final Landroidx/compose/material3/vb0$a;
.super Ljava/lang/Object;
.source "WideNavigationRailState.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/material3/vb0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\'\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0008\u0012\u0004\u0012\u00020\t0\u00072\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0004\u0008\n\u0010\u000bR\u0014\u0010\u000c\u001a\u00020\u00058\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00058\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\r\u00a8\u0006\u000f"
    }
    d2 = {
        "Landroidx/compose/material3/vb0$a;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/animation/core/n;",
        "",
        "animationSpec",
        "Landroidx/compose/runtime/saveable/d0;",
        "Landroidx/compose/material3/rb0;",
        "Landroidx/compose/material3/yb0;",
        "c",
        "(Landroidx/compose/animation/core/n;)Landroidx/compose/runtime/saveable/d0;",
        "Collapsed",
        "F",
        "Expanded",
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


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/material3/rb0;)Landroidx/compose/material3/yb0;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/material3/rb0;->c()Landroidx/compose/material3/yb0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static b(Landroidx/compose/animation/core/n;Landroidx/compose/material3/yb0;)Landroidx/compose/material3/rb0;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/vb0;

    .line 3
    invoke-direct {v0, p1, p0}, Landroidx/compose/material3/vb0;-><init>(Landroidx/compose/material3/yb0;Landroidx/compose/animation/core/n;)V

    .line 6
    return-object v0
.end method

.method private static final d(Landroidx/compose/runtime/saveable/h0;Landroidx/compose/material3/rb0;)Landroidx/compose/material3/yb0;
    .locals 0

    .prologue
    .line 1
    invoke-interface {p1}, Landroidx/compose/material3/rb0;->c()Landroidx/compose/material3/yb0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final e(Landroidx/compose/animation/core/n;Landroidx/compose/material3/yb0;)Landroidx/compose/material3/rb0;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/vb0;

    .line 3
    invoke-direct {v0, p1, p0}, Landroidx/compose/material3/vb0;-><init>(Landroidx/compose/material3/yb0;Landroidx/compose/animation/core/n;)V

    .line 6
    return-object v0
.end method


# virtual methods
.method public final c(Landroidx/compose/animation/core/n;)Landroidx/compose/runtime/saveable/d0;
    .locals 2
    .param p1    # Landroidx/compose/animation/core/n;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/animation/core/n<",
            "Ljava/lang/Float;",
            ">;)",
            "Landroidx/compose/runtime/saveable/d0<",
            "Landroidx/compose/material3/rb0;",
            "Landroidx/compose/material3/yb0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/tb0;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v1, Landroidx/compose/material3/ub0;

    .line 8
    invoke-direct {v1, p1}, Landroidx/compose/material3/ub0;-><init>(Landroidx/compose/animation/core/n;)V

    .line 11
    invoke-static {v0, v1}, Landroidx/compose/runtime/saveable/g0;->e(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;)Landroidx/compose/runtime/saveable/d0;

    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
