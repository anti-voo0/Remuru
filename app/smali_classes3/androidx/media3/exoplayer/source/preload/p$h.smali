.class final Landroidx/media3/exoplayer/source/preload/p$h;
.super Ljava/lang/Object;
.source "DefaultPreloadManager.java"

# interfaces
.implements Landroidx/media3/exoplayer/source/preload/g1;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/source/preload/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "h"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Landroidx/media3/exoplayer/source/preload/g1<",
        "Ljava/lang/Integer;",
        ">;"
    }
.end annotation


# instance fields
.field private a:I

.field private b:Landroidx/media3/exoplayer/source/preload/g1$a;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, -0x1

    .line 5
    iput v0, p0, Landroidx/media3/exoplayer/source/preload/p$h;->a:I

    .line 7
    return-void
.end method


# virtual methods
.method public T0(Landroidx/media3/exoplayer/source/preload/g1$a;)V
    .locals 0
    .param p1    # Landroidx/media3/exoplayer/source/preload/g1$a;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/media3/exoplayer/source/preload/p$h;->b:Landroidx/media3/exoplayer/source/preload/g1$a;

    .line 3
    return-void
.end method

.method public a(Ljava/lang/Integer;Ljava/lang/Integer;)I
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 4
    move-result p1

    .line 5
    iget v0, p0, Landroidx/media3/exoplayer/source/preload/p$h;->a:I

    .line 7
    sub-int/2addr p1, v0

    .line 8
    invoke-static {p1}, Ljava/lang/Math;->abs(I)I

    .line 11
    move-result p1

    .line 12
    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    .line 15
    move-result p2

    .line 16
    iget v0, p0, Landroidx/media3/exoplayer/source/preload/p$h;->a:I

    .line 18
    sub-int/2addr p2, v0

    .line 19
    invoke-static {p2}, Ljava/lang/Math;->abs(I)I

    .line 22
    move-result p2

    .line 23
    invoke-static {p1, p2}, Ljava/lang/Integer;->compare(II)I

    .line 26
    move-result p1

    .line 27
    return p1
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x1000,
            0x1000
        }
        names = {
            null,
            null
        }
    .end annotation

    .prologue
    .line 1
    check-cast p1, Ljava/lang/Integer;

    .line 3
    check-cast p2, Ljava/lang/Integer;

    .line 5
    invoke-virtual {p0, p1, p2}, Landroidx/media3/exoplayer/source/preload/p$h;->a(Ljava/lang/Integer;Ljava/lang/Integer;)I

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method public d(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/media3/exoplayer/source/preload/p$h;->a:I

    .line 3
    if-eq p1, v0, :cond_0

    .line 5
    iput p1, p0, Landroidx/media3/exoplayer/source/preload/p$h;->a:I

    .line 7
    iget-object p1, p0, Landroidx/media3/exoplayer/source/preload/p$h;->b:Landroidx/media3/exoplayer/source/preload/g1$a;

    .line 9
    if-eqz p1, :cond_0

    .line 11
    invoke-interface {p1}, Landroidx/media3/exoplayer/source/preload/g1$a;->a()V

    .line 14
    :cond_0
    return-void
.end method
