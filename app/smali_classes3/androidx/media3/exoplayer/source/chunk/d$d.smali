.class public interface abstract Landroidx/media3/exoplayer/source/chunk/d$d;
.super Ljava/lang/Object;
.source "BundledChunkExtractor.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/chunk/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "d"
.end annotation


# static fields
.field public static final a:Landroidx/media3/exoplayer/source/chunk/d$d;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/source/chunk/e;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/media3/exoplayer/source/chunk/d$d;->a:Landroidx/media3/exoplayer/source/chunk/d$d;

    .line 8
    return-void
.end method

.method public static synthetic b(Landroidx/media3/common/m0;Landroidx/media3/common/m0;)Landroidx/media3/common/m0;
    .locals 0

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p0, p1}, Landroidx/media3/common/m0;->m(Landroidx/media3/common/m0;)Landroidx/media3/common/m0;

    .line 6
    move-result-object p0

    .line 7
    :cond_0
    return-object p0
.end method


# virtual methods
.method public abstract a(Landroidx/media3/common/m0;Landroidx/media3/common/m0;)Landroidx/media3/common/m0;
    .param p2    # Landroidx/media3/common/m0;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
.end method
