.class public final Landroidx/media3/exoplayer/image/b$d;
.super Ljava/lang/Object;
.source "ExternallyLoadedImageDecoder.java"

# interfaces
.implements Landroidx/media3/exoplayer/image/c$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/image/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# instance fields
.field private final b:Landroidx/media3/exoplayer/image/b$b;


# direct methods
.method public constructor <init>(Landroidx/media3/exoplayer/image/b$b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/exoplayer/image/b$d;->b:Landroidx/media3/exoplayer/image/b$b;

    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/common/m0;)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 3
    const-string v1, "application/x-image-uri"

    .line 5
    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x0

    .line 10
    if-eqz v0, :cond_0

    .line 12
    const/4 p1, 0x4

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    iget-object p1, p1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 16
    invoke-static {p1}, Landroidx/media3/common/h1;->t(Ljava/lang/String;)Z

    .line 19
    move-result p1

    .line 20
    if-eqz p1, :cond_1

    .line 22
    const/4 p1, 0x1

    .line 23
    goto :goto_0

    .line 24
    :cond_1
    move p1, v1

    .line 25
    :goto_0
    invoke-static {p1, v1, v1, v1}, Landroidx/media3/exoplayer/i5;->l(IIII)I

    .line 28
    move-result p1

    .line 29
    return p1
.end method

.method public bridge synthetic b()Landroidx/media3/exoplayer/image/c;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/image/b$d;->c()Landroidx/media3/exoplayer/image/b;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public c()Landroidx/media3/exoplayer/image/b;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/image/b;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/image/b$d;->b:Landroidx/media3/exoplayer/image/b$b;

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Landroidx/media3/exoplayer/image/b;-><init>(Landroidx/media3/exoplayer/image/b$b;Landroidx/media3/exoplayer/image/b$a;)V

    .line 9
    return-object v0
.end method
