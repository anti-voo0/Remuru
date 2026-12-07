.class public interface abstract Landroidx/media3/exoplayer/mediacodec/u$b;
.super Ljava/lang/Object;
.source "MediaCodecAdapter.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/mediacodec/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "b"
.end annotation


# static fields
.field public static final a:Landroidx/media3/exoplayer/mediacodec/u$b;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/mediacodec/m;

    .line 3
    invoke-direct {v0}, Landroidx/media3/exoplayer/mediacodec/m;-><init>()V

    .line 6
    sput-object v0, Landroidx/media3/exoplayer/mediacodec/u$b;->a:Landroidx/media3/exoplayer/mediacodec/u$b;

    .line 8
    return-void
.end method

.method public static b(Landroid/content/Context;)Landroidx/media3/exoplayer/mediacodec/u$b;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/mediacodec/m;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, v1, v1}, Landroidx/media3/exoplayer/mediacodec/m;-><init>(Landroid/content/Context;Lcom/google/common/base/s0;Lcom/google/common/base/s0;)V

    .line 7
    return-object v0
.end method


# virtual methods
.method public abstract a(Landroidx/media3/exoplayer/mediacodec/u$a;)Landroidx/media3/exoplayer/mediacodec/u;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation
.end method
