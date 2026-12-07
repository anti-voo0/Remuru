.class public final Landroidx/core/graphics/p;
.super Ljava/lang/Object;
.source "Paint.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\u001a\u001e\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0008\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0086\u0008\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Landroid/graphics/Paint;",
        "Landroidx/core/graphics/d;",
        "blendModeCompat",
        "",
        "a",
        "(Landroid/graphics/Paint;Landroidx/core/graphics/d;)Z",
        "core-ktx_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final a(Landroid/graphics/Paint;Landroidx/core/graphics/d;)Z
    .locals 0
    .param p0    # Landroid/graphics/Paint;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/core/graphics/d;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/core/graphics/o;->c(Landroid/graphics/Paint;Landroidx/core/graphics/d;)Z

    .line 4
    move-result p0

    .line 5
    return p0
.end method
