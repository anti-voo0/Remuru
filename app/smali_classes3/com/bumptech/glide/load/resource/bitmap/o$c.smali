.class Lcom/bumptech/glide/load/resource/bitmap/o$c;
.super Lcom/bumptech/glide/load/resource/bitmap/o;
.source "DownsampleStrategy.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/bumptech/glide/load/resource/bitmap/o;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "c"
.end annotation


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/bumptech/glide/load/resource/bitmap/o;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public a(IIII)Lcom/bumptech/glide/load/resource/bitmap/o$g;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/bumptech/glide/load/resource/bitmap/o$c;->b(IIII)F

    .line 4
    move-result v0

    .line 5
    const/high16 v1, 0x3f800000    # 1.0f

    .line 7
    cmpl-float v0, v0, v1

    .line 9
    if-nez v0, :cond_0

    .line 11
    sget-object p1, Lcom/bumptech/glide/load/resource/bitmap/o$g;->QUALITY:Lcom/bumptech/glide/load/resource/bitmap/o$g;

    .line 13
    return-object p1

    .line 14
    :cond_0
    sget-object v0, Lcom/bumptech/glide/load/resource/bitmap/o;->c:Lcom/bumptech/glide/load/resource/bitmap/o;

    .line 16
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/bumptech/glide/load/resource/bitmap/o;->a(IIII)Lcom/bumptech/glide/load/resource/bitmap/o$g;

    .line 19
    move-result-object p1

    .line 20
    return-object p1
.end method

.method public b(IIII)F
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lcom/bumptech/glide/load/resource/bitmap/o;->c:Lcom/bumptech/glide/load/resource/bitmap/o;

    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/bumptech/glide/load/resource/bitmap/o;->b(IIII)F

    .line 6
    move-result p1

    .line 7
    const/high16 p2, 0x3f800000    # 1.0f

    .line 9
    invoke-static {p2, p1}, Ljava/lang/Math;->min(FF)F

    .line 12
    move-result p1

    .line 13
    return p1
.end method
