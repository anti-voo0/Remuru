.class public interface abstract Landroidx/media3/exoplayer/source/chunk/o;
.super Ljava/lang/Object;
.source "MediaChunkIterator.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation


# static fields
.field public static final a:Landroidx/media3/exoplayer/source/chunk/o;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/chunk/o$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/media3/exoplayer/source/chunk/o;->a:Landroidx/media3/exoplayer/source/chunk/o;

    .line 8
    return-void
.end method


# virtual methods
.method public abstract a()J
.end method

.method public abstract b()Z
.end method

.method public abstract c()J
.end method

.method public abstract d()Landroidx/media3/datasource/v;
.end method

.method public abstract next()Z
.end method

.method public abstract reset()V
.end method
