.class public interface abstract Landroidx/media3/common/v0;
.super Ljava/lang/Object;
.source "GlObjectsProvider.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# virtual methods
.method public abstract a(Landroid/opengl/EGLDisplay;Ljava/lang/Object;IZ)Landroid/opengl/EGLSurface;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/util/GlUtil$GlException;
        }
    .end annotation
.end method

.method public abstract b(III)Landroidx/media3/common/w0;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/util/GlUtil$GlException;
        }
    .end annotation
.end method

.method public abstract c(Landroid/opengl/EGLContext;Landroid/opengl/EGLDisplay;)Landroid/opengl/EGLSurface;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/util/GlUtil$GlException;
        }
    .end annotation
.end method

.method public abstract d(Landroid/opengl/EGLDisplay;I[I)Landroid/opengl/EGLContext;
    .param p2    # I
        .annotation build Landroidx/annotation/g0;
            from = 0x2L
            to = 0x3L
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/util/GlUtil$GlException;
        }
    .end annotation
.end method

.method public abstract e(Landroid/opengl/EGLDisplay;)V
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/common/util/GlUtil$GlException;
        }
    .end annotation
.end method
