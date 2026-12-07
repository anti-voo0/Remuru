.class public final Landroidx/compose/material3/n90;
.super Ljava/lang/Object;
.source "Tooltip.kt"

# interfaces
.implements Landroidx/compose/material3/l90;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0001\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J4\u0010\u000f\u001a\u00020\t*\u00020\t2\u001f\u0010\u000e\u001a\u001b\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u000c0\n\u00a2\u0006\u0002\u0008\rH\u0017\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0003*\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0019\u001a\u0004\u0008\u001a\u0010\u0015\u00a8\u0006\u001b"
    }
    d2 = {
        "Landroidx/compose/material3/n90;",
        "Landroidx/compose/material3/l90;",
        "Lkotlin/Function0;",
        "Landroidx/compose/ui/layout/j0;",
        "getAnchorBounds",
        "Landroidx/compose/ui/window/v;",
        "positionProvider",
        "<init>",
        "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/v;)V",
        "Landroidx/compose/ui/g0;",
        "Lkotlin/Function2;",
        "Landroidx/compose/ui/draw/k;",
        "Landroidx/compose/ui/draw/r;",
        "Lkotlin/ExtensionFunctionType;",
        "draw",
        "b",
        "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/g0;",
        "Landroidx/compose/ui/layout/h1;",
        "c",
        "(Landroidx/compose/ui/layout/h1;)Landroidx/compose/ui/layout/j0;",
        "a",
        "()Landroidx/compose/ui/window/v;",
        "Lkotlin/jvm/functions/Function0;",
        "f",
        "()Lkotlin/jvm/functions/Function0;",
        "Landroidx/compose/ui/window/v;",
        "g",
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
.field public static final c:I


# instance fields
.field private final a:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/ui/layout/j0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/ui/window/v;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/v;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/window/v;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/compose/ui/layout/j0;",
            ">;",
            "Landroidx/compose/ui/window/v;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/material3/n90;->a:Lkotlin/jvm/functions/Function0;

    .line 6
    iput-object p2, p0, Landroidx/compose/material3/n90;->b:Landroidx/compose/ui/window/v;

    .line 8
    return-void
.end method

.method public static synthetic d(Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/n90;Landroidx/compose/ui/draw/k;)Landroidx/compose/ui/draw/r;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Landroidx/compose/material3/n90;->e(Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/n90;Landroidx/compose/ui/draw/k;)Landroidx/compose/ui/draw/r;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final e(Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/n90;Landroidx/compose/ui/draw/k;)Landroidx/compose/ui/draw/r;
    .locals 0

    .prologue
    .line 1
    iget-object p1, p1, Landroidx/compose/material3/n90;->a:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    invoke-interface {p0, p2, p1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    move-result-object p0

    .line 11
    check-cast p0, Landroidx/compose/ui/draw/r;

    .line 13
    return-object p0
.end method


# virtual methods
.method public a()Landroidx/compose/ui/window/v;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/n90;->b:Landroidx/compose/ui/window/v;

    .line 3
    return-object v0
.end method

.method public synthetic b(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;)Landroidx/compose/ui/g0;
    .locals 1
    .annotation runtime Lkotlin/Deprecated;
        level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
        message = "Maintained for binary compatibility"
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/m90;

    .line 3
    invoke-direct {v0, p2, p0}, Landroidx/compose/material3/m90;-><init>(Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/n90;)V

    .line 6
    invoke-static {p1, v0}, Landroidx/compose/ui/draw/q;->c(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/g0;

    .line 9
    move-result-object p1

    .line 10
    return-object p1
.end method

.method public c(Landroidx/compose/ui/layout/h1;)Landroidx/compose/ui/layout/j0;
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/material3/n90;->a:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    move-result-object p1

    .line 7
    check-cast p1, Landroidx/compose/ui/layout/j0;

    .line 9
    return-object p1
.end method

.method public final f()Lkotlin/jvm/functions/Function0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function0<",
            "Landroidx/compose/ui/layout/j0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/n90;->a:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object v0
.end method

.method public final g()Landroidx/compose/ui/window/v;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/material3/n90;->b:Landroidx/compose/ui/window/v;

    .line 3
    return-object v0
.end method
