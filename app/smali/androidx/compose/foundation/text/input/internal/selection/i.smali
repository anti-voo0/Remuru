.class public abstract Landroidx/compose/foundation/text/input/internal/selection/i;
.super Landroidx/compose/ui/node/m;
.source "TextFieldMagnifier.kt"

# interfaces
.implements Landroidx/compose/ui/layout/w1;
.implements Landroidx/compose/ui/node/t;
.implements Landroidx/compose/ui/node/k2;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008!\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH&\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0013\u0010\u0017\u001a\u00020\u000f*\u00020\u0016H\u0016\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u0013\u0010\u001a\u001a\u00020\u000f*\u00020\u0019H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001b\u00a8\u0006\u001c"
    }
    d2 = {
        "Landroidx/compose/foundation/text/input/internal/selection/i;",
        "Landroidx/compose/ui/node/m;",
        "Landroidx/compose/ui/layout/w1;",
        "Landroidx/compose/ui/node/t;",
        "Landroidx/compose/ui/node/k2;",
        "<init>",
        "()V",
        "Landroidx/compose/foundation/text/input/internal/n7;",
        "textFieldState",
        "Landroidx/compose/foundation/text/input/internal/selection/a0;",
        "textFieldSelectionState",
        "Landroidx/compose/foundation/text/input/internal/d7;",
        "textLayoutState",
        "",
        "visible",
        "",
        "rc",
        "(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/internal/d7;Z)V",
        "Landroidx/compose/ui/layout/j0;",
        "coordinates",
        "t0",
        "(Landroidx/compose/ui/layout/j0;)V",
        "Landroidx/compose/ui/graphics/drawscope/c;",
        "S",
        "(Landroidx/compose/ui/graphics/drawscope/c;)V",
        "Landroidx/compose/ui/semantics/k0;",
        "w0",
        "(Landroidx/compose/ui/semantics/k0;)V",
        "foundation"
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
.field public static final s:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/m;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public S(Landroidx/compose/ui/graphics/drawscope/c;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/graphics/drawscope/c;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method public abstract rc(Landroidx/compose/foundation/text/input/internal/n7;Landroidx/compose/foundation/text/input/internal/selection/a0;Landroidx/compose/foundation/text/input/internal/d7;Z)V
    .param p1    # Landroidx/compose/foundation/text/input/internal/n7;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/text/input/internal/selection/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/foundation/text/input/internal/d7;
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public t0(Landroidx/compose/ui/layout/j0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method public w0(Landroidx/compose/ui/semantics/k0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/semantics/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method
