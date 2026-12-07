.class public interface abstract Landroidx/compose/ui/graphics/shadow/m;
.super Ljava/lang/Object;
.source "ShadowContext.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\u0008v\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000e\u0082\u0001\u0001\u000f\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006\u0010\u00c0\u0006\u0001"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/shadow/m;",
        "",
        "Landroidx/compose/ui/graphics/j5;",
        "shape",
        "Landroidx/compose/ui/graphics/shadow/l;",
        "shadow",
        "Landroidx/compose/ui/graphics/shadow/h;",
        "e",
        "(Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/shadow/l;)Landroidx/compose/ui/graphics/shadow/h;",
        "Landroidx/compose/ui/graphics/shadow/e;",
        "c",
        "(Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/shadow/l;)Landroidx/compose/ui/graphics/shadow/e;",
        "",
        "a",
        "()V",
        "Landroidx/compose/ui/graphics/shadow/k;",
        "ui-graphics"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# virtual methods
.method public a()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public c(Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/shadow/l;)Landroidx/compose/ui/graphics/shadow/e;
    .locals 1
    .param p1    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/shadow/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/shadow/e;

    .line 3
    invoke-direct {v0, p1, p2}, Landroidx/compose/ui/graphics/shadow/e;-><init>(Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/shadow/l;)V

    .line 6
    return-object v0
.end method

.method public e(Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/shadow/l;)Landroidx/compose/ui/graphics/shadow/h;
    .locals 1
    .param p1    # Landroidx/compose/ui/graphics/j5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/graphics/shadow/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/shadow/h;

    .line 3
    invoke-direct {v0, p1, p2}, Landroidx/compose/ui/graphics/shadow/h;-><init>(Landroidx/compose/ui/graphics/j5;Landroidx/compose/ui/graphics/shadow/l;)V

    .line 6
    return-object v0
.end method
