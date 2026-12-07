.class public interface abstract Landroidx/compose/foundation/layout/h1;
.super Ljava/lang/Object;
.source "ContextualFlowLayout.kt"

# interfaces
.implements Landroidx/compose/foundation/layout/s0;


# annotations
.annotation runtime Landroidx/compose/foundation/layout/f7;
.end annotation

.annotation build Landroidx/compose/foundation/layout/o2;
.end annotation

.annotation build Landroidx/compose/runtime/a9;
.end annotation

.annotation runtime Lkotlin/Deprecated;
    message = "ContextualFlowLayouts are no longer maintained"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008g\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\u00020\u0002*\u00020\u00022\u0008\u0008\u0003\u0010\u0004\u001a\u00020\u0003H\'\u00a2\u0006\u0004\u0008\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0008\u0010\tR\u0014\u0010\u000c\u001a\u00020\u00078&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000b\u0010\tR\u0014\u0010\u0010\u001a\u00020\r8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\u00020\r8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0011\u0010\u000f\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006\u0013\u00c0\u0006\u0001"
    }
    d2 = {
        "Landroidx/compose/foundation/layout/h1;",
        "Landroidx/compose/foundation/layout/s0;",
        "Landroidx/compose/ui/g0;",
        "",
        "fraction",
        "f",
        "(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;",
        "",
        "b",
        "()I",
        "lineIndex",
        "e",
        "indexInLine",
        "Landroidx/compose/ui/unit/i;",
        "k",
        "()F",
        "maxWidth",
        "m",
        "maxHeightInLine",
        "foundation-layout"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static synthetic j(Landroidx/compose/foundation/layout/h1;Landroidx/compose/ui/g0;FILjava/lang/Object;)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    if-nez p4, :cond_1

    .line 3
    and-int/lit8 p3, p3, 0x1

    .line 5
    if-eqz p3, :cond_0

    .line 7
    const/high16 p2, 0x3f800000    # 1.0f

    .line 9
    :cond_0
    invoke-interface {p0, p1, p2}, Landroidx/compose/foundation/layout/h1;->f(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;

    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 16
    const-string p1, "Super calls with default arguments not supported in this target, function: fillMaxColumnWidth"

    .line 18
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 21
    throw p0
.end method


# virtual methods
.method public abstract b()I
.end method

.method public abstract e()I
.end method

.method public abstract f(Landroidx/compose/ui/g0;F)Landroidx/compose/ui/g0;
    .param p1    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
            to = 1.0
        .end annotation
    .end param
    .annotation build Landroidx/compose/foundation/layout/o2;
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract k()F
.end method

.method public abstract m()F
.end method
