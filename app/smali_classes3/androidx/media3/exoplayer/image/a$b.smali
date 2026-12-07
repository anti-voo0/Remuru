.class public final Landroidx/media3/exoplayer/image/a$b;
.super Ljava/lang/Object;
.source "BitmapFactoryImageDecoder.java"

# interfaces
.implements Landroidx/media3/exoplayer/image/c$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/exoplayer/image/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final b:Landroid/content/Context;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private c:I


# direct methods
.method public constructor <init>()V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/media3/exoplayer/image/a$b;->b:Landroid/content/Context;

    const/4 v0, -0x1

    .line 3
    iput v0, p0, Landroidx/media3/exoplayer/image/a$b;->c:I

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .prologue
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 6
    iput-object p1, p0, Landroidx/media3/exoplayer/image/a$b;->b:Landroid/content/Context;

    const/4 p1, -0x1

    .line 7
    iput p1, p0, Landroidx/media3/exoplayer/image/a$b;->c:I

    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/common/m0;)I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_2

    .line 6
    invoke-static {v0}, Landroidx/media3/common/h1;->t(Ljava/lang/String;)Z

    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    iget-object p1, p1, Landroidx/media3/common/m0;->p:Ljava/lang/String;

    .line 15
    invoke-static {p1}, Landroidx/media3/common/util/r1;->n1(Ljava/lang/String;)Z

    .line 18
    move-result p1

    .line 19
    if-eqz p1, :cond_1

    .line 21
    const/4 p1, 0x4

    .line 22
    invoke-static {p1, v1, v1, v1}, Landroidx/media3/exoplayer/i5;->l(IIII)I

    .line 25
    move-result p1

    .line 26
    return p1

    .line 27
    :cond_1
    const/4 p1, 0x1

    .line 28
    invoke-static {p1, v1, v1, v1}, Landroidx/media3/exoplayer/i5;->l(IIII)I

    .line 31
    move-result p1

    .line 32
    return p1

    .line 33
    :cond_2
    :goto_0
    invoke-static {v1, v1, v1, v1}, Landroidx/media3/exoplayer/i5;->l(IIII)I

    .line 36
    move-result p1

    .line 37
    return p1
.end method

.method public bridge synthetic b()Landroidx/media3/exoplayer/image/c;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/media3/exoplayer/image/a$b;->c()Landroidx/media3/exoplayer/image/a;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public c()Landroidx/media3/exoplayer/image/a;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/exoplayer/image/a;

    .line 3
    iget-object v1, p0, Landroidx/media3/exoplayer/image/a$b;->b:Landroid/content/Context;

    .line 5
    iget v2, p0, Landroidx/media3/exoplayer/image/a$b;->c:I

    .line 7
    const/4 v3, 0x0

    .line 8
    invoke-direct {v0, v1, v2, v3}, Landroidx/media3/exoplayer/image/a;-><init>(Landroid/content/Context;ILandroidx/media3/exoplayer/image/a$a;)V

    .line 11
    return-object v0
.end method

.method public d(I)Landroidx/media3/exoplayer/image/a$b;
    .locals 1
    .annotation build Ly5/a;
    .end annotation

    .prologue
    .line 1
    const/4 v0, -0x1

    .line 2
    if-eq p1, v0, :cond_1

    .line 4
    if-lez p1, :cond_0

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    goto :goto_1

    .line 9
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 10
    :goto_1
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 13
    iput p1, p0, Landroidx/media3/exoplayer/image/a$b;->c:I

    .line 15
    return-object p0
.end method
