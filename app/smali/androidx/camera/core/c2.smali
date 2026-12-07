.class public interface abstract Landroidx/camera/core/c2;
.super Ljava/lang/Object;
.source "ImageProxy.java"

# interfaces
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/camera/core/c2$a;
    }
.end annotation


# virtual methods
.method public abstract b4()Landroid/graphics/Rect;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end method

.method public abstract close()V
.end method

.method public abstract getFormat()I
.end method

.method public abstract getHeight()I
.end method

.method public abstract getWidth()I
.end method

.method public abstract i0()Landroid/media/Image;
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation build Landroidx/camera/core/o0;
    .end annotation
.end method

.method public abstract l2()Landroidx/camera/core/y1;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end method

.method public n2()Landroid/graphics/Bitmap;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/camera/core/internal/utils/ImageUtil;->c(Landroidx/camera/core/c2;)Landroid/graphics/Bitmap;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public abstract r3(Landroid/graphics/Rect;)V
    .param p1    # Landroid/graphics/Rect;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
.end method

.method public abstract w1()[Landroidx/camera/core/c2$a;
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "ArrayReturn"
        }
    .end annotation

    .annotation build Landroidx/annotation/o0;
    .end annotation
.end method
