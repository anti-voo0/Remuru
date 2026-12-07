.class public Landroidx/camera/core/imagecapture/c0;
.super Ljava/lang/Object;
.source "JpegBytes2Image.java"

# interfaces
.implements Landroidx/camera/core/processing/a0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/camera/core/processing/a0<",
        "Landroidx/camera/core/processing/b0<",
        "[B>;",
        "Landroidx/camera/core/processing/b0<",
        "Landroidx/camera/core/c2;",
        ">;>;"
    }
.end annotation


# static fields
.field private static final a:I = 0x2


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public a(Landroidx/camera/core/processing/b0;)Landroidx/camera/core/processing/b0;
    .locals 8
    .param p1    # Landroidx/camera/core/processing/b0;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/camera/core/processing/b0<",
            "[B>;)",
            "Landroidx/camera/core/processing/b0<",
            "Landroidx/camera/core/c2;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/camera/core/ImageCaptureException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/camera/core/c3;

    .line 3
    invoke-virtual {p1}, Landroidx/camera/core/processing/b0;->h()Landroid/util/Size;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {v1}, Landroid/util/Size;->getWidth()I

    .line 10
    move-result v1

    .line 11
    invoke-virtual {p1}, Landroidx/camera/core/processing/b0;->h()Landroid/util/Size;

    .line 14
    move-result-object v2

    .line 15
    invoke-virtual {v2}, Landroid/util/Size;->getHeight()I

    .line 18
    move-result v2

    .line 19
    const/16 v3, 0x100

    .line 21
    const/4 v4, 0x2

    .line 22
    invoke-static {v1, v2, v3, v4}, Landroidx/camera/core/g2;->a(IIII)Landroidx/camera/core/impl/w1;

    .line 25
    move-result-object v1

    .line 26
    invoke-direct {v0, v1}, Landroidx/camera/core/c3;-><init>(Landroidx/camera/core/impl/w1;)V

    .line 29
    invoke-virtual {p1}, Landroidx/camera/core/processing/b0;->c()Ljava/lang/Object;

    .line 32
    move-result-object v1

    .line 33
    check-cast v1, [B

    .line 35
    invoke-static {v0, v1}, Landroidx/camera/core/ImageProcessingUtil;->e(Landroidx/camera/core/impl/w1;[B)Landroidx/camera/core/c2;

    .line 38
    move-result-object v2

    .line 39
    invoke-virtual {v0}, Landroidx/camera/core/c3;->l()V

    .line 42
    invoke-static {v2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 45
    invoke-virtual {p1}, Landroidx/camera/core/processing/b0;->d()Landroidx/camera/core/impl/utils/j;

    .line 48
    move-result-object v3

    .line 49
    invoke-static {v3}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    invoke-virtual {p1}, Landroidx/camera/core/processing/b0;->b()Landroid/graphics/Rect;

    .line 55
    move-result-object v4

    .line 56
    invoke-virtual {p1}, Landroidx/camera/core/processing/b0;->f()I

    .line 59
    move-result v5

    .line 60
    invoke-virtual {p1}, Landroidx/camera/core/processing/b0;->g()Landroid/graphics/Matrix;

    .line 63
    move-result-object v6

    .line 64
    invoke-virtual {p1}, Landroidx/camera/core/processing/b0;->a()Landroidx/camera/core/impl/v;

    .line 67
    move-result-object v7

    .line 68
    invoke-static/range {v2 .. v7}, Landroidx/camera/core/processing/b0;->k(Landroidx/camera/core/c2;Landroidx/camera/core/impl/utils/j;Landroid/graphics/Rect;ILandroid/graphics/Matrix;Landroidx/camera/core/impl/v;)Landroidx/camera/core/processing/b0;

    .line 71
    move-result-object p1

    .line 72
    return-object p1
.end method

.method public bridge synthetic apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000
        }
        names = {
            null
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/camera/core/ImageCaptureException;
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Landroidx/camera/core/processing/b0;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/camera/core/imagecapture/c0;->a(Landroidx/camera/core/processing/b0;)Landroidx/camera/core/processing/b0;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
