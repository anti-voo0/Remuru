.class public final Landroidx/compose/ui/graphics/e1;
.super Ljava/lang/Object;
.source "AndroidRenderEffect.android.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Landroid/graphics/RenderEffect;",
        "Landroidx/compose/ui/graphics/x4;",
        "a",
        "(Landroid/graphics/RenderEffect;)Landroidx/compose/ui/graphics/x4;",
        "ui-graphics"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final a(Landroid/graphics/RenderEffect;)Landroidx/compose/ui/graphics/x4;
    .locals 1
    .param p0    # Landroid/graphics/RenderEffect;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/d1;

    .line 3
    invoke-direct {v0, p0}, Landroidx/compose/ui/graphics/d1;-><init>(Landroid/graphics/RenderEffect;)V

    .line 6
    return-object v0
.end method
