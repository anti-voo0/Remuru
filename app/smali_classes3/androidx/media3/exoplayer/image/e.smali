.class public abstract Landroidx/media3/exoplayer/image/e;
.super Landroidx/media3/decoder/e;
.source "ImageOutputBuffer.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# instance fields
.field public e:Landroid/graphics/Bitmap;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/media3/decoder/e;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public f()V
    .locals 1
    .annotation build Landroidx/annotation/i;
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/exoplayer/image/e;->e:Landroid/graphics/Bitmap;

    .line 4
    invoke-super {p0}, Landroidx/media3/decoder/e;->f()V

    .line 7
    return-void
.end method
