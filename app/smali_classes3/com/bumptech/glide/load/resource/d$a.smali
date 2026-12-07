.class Lcom/bumptech/glide/load/resource/d$a;
.super Ljava/lang/Object;
.source "ImageDecoderResourceDecoder.java"

# interfaces
.implements Landroid/graphics/ImageDecoder$OnHeaderDecodedListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/bumptech/glide/load/resource/d;->d(Landroid/graphics/ImageDecoder$Source;IILcom/bumptech/glide/load/i;)Lcom/bumptech/glide/load/engine/u;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:I

.field final synthetic b:I

.field final synthetic c:Z

.field final synthetic d:Lcom/bumptech/glide/load/b;

.field final synthetic e:Lcom/bumptech/glide/load/resource/bitmap/o;

.field final synthetic f:Lcom/bumptech/glide/load/j;

.field final synthetic g:Lcom/bumptech/glide/load/resource/d;


# direct methods
.method constructor <init>(Lcom/bumptech/glide/load/resource/d;IIZLcom/bumptech/glide/load/b;Lcom/bumptech/glide/load/resource/bitmap/o;Lcom/bumptech/glide/load/j;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/load/resource/d$a;->g:Lcom/bumptech/glide/load/resource/d;

    .line 3
    iput p2, p0, Lcom/bumptech/glide/load/resource/d$a;->a:I

    .line 5
    iput p3, p0, Lcom/bumptech/glide/load/resource/d$a;->b:I

    .line 7
    iput-boolean p4, p0, Lcom/bumptech/glide/load/resource/d$a;->c:Z

    .line 9
    iput-object p5, p0, Lcom/bumptech/glide/load/resource/d$a;->d:Lcom/bumptech/glide/load/b;

    .line 11
    iput-object p6, p0, Lcom/bumptech/glide/load/resource/d$a;->e:Lcom/bumptech/glide/load/resource/bitmap/o;

    .line 13
    iput-object p7, p0, Lcom/bumptech/glide/load/resource/d$a;->f:Lcom/bumptech/glide/load/j;

    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 18
    return-void
.end method


# virtual methods
.method public onHeaderDecoded(Landroid/graphics/ImageDecoder;Landroid/graphics/ImageDecoder$ImageInfo;Landroid/graphics/ImageDecoder$Source;)V
    .locals 5
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "Override"
        }
    .end annotation

    .prologue
    .line 1
    iget-object p3, p0, Lcom/bumptech/glide/load/resource/d$a;->g:Lcom/bumptech/glide/load/resource/d;

    .line 3
    iget-object p3, p3, Lcom/bumptech/glide/load/resource/d;->a:Lcom/bumptech/glide/load/resource/bitmap/v;

    .line 5
    iget v0, p0, Lcom/bumptech/glide/load/resource/d$a;->a:I

    .line 7
    iget v1, p0, Lcom/bumptech/glide/load/resource/d$a;->b:I

    .line 9
    iget-boolean v2, p0, Lcom/bumptech/glide/load/resource/d$a;->c:Z

    .line 11
    const/4 v3, 0x0

    .line 12
    invoke-virtual {p3, v0, v1, v2, v3}, Lcom/bumptech/glide/load/resource/bitmap/v;->c(IIZZ)Z

    .line 15
    move-result p3

    .line 16
    if-eqz p3, :cond_0

    .line 18
    const/4 p3, 0x3

    .line 19
    invoke-static {p1, p3}, Lcoil3/decode/y;->a(Landroid/graphics/ImageDecoder;I)V

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    const/4 p3, 0x1

    .line 24
    invoke-static {p1, p3}, Lcoil3/decode/y;->a(Landroid/graphics/ImageDecoder;I)V

    .line 27
    :goto_0
    iget-object p3, p0, Lcom/bumptech/glide/load/resource/d$a;->d:Lcom/bumptech/glide/load/b;

    .line 29
    sget-object v0, Lcom/bumptech/glide/load/b;->PREFER_RGB_565:Lcom/bumptech/glide/load/b;

    .line 31
    if-ne p3, v0, :cond_1

    .line 33
    invoke-static {p1, v3}, Lcoil3/decode/z;->a(Landroid/graphics/ImageDecoder;I)V

    .line 36
    :cond_1
    new-instance p3, Lcom/bumptech/glide/load/resource/d$a$a;

    .line 38
    invoke-direct {p3, p0}, Lcom/bumptech/glide/load/resource/d$a$a;-><init>(Lcom/bumptech/glide/load/resource/d$a;)V

    .line 41
    invoke-static {p1, p3}, Lcom/bumptech/glide/load/resource/b;->a(Landroid/graphics/ImageDecoder;Landroid/graphics/ImageDecoder$OnPartialImageListener;)V

    .line 44
    invoke-static {p2}, Lcoil3/decode/d0;->a(Landroid/graphics/ImageDecoder$ImageInfo;)Landroid/util/Size;

    .line 47
    move-result-object p3

    .line 48
    iget v0, p0, Lcom/bumptech/glide/load/resource/d$a;->a:I

    .line 50
    const/high16 v1, -0x80000000

    .line 52
    if-ne v0, v1, :cond_2

    .line 54
    invoke-virtual {p3}, Landroid/util/Size;->getWidth()I

    .line 57
    move-result v0

    .line 58
    :cond_2
    iget v2, p0, Lcom/bumptech/glide/load/resource/d$a;->b:I

    .line 60
    if-ne v2, v1, :cond_3

    .line 62
    invoke-virtual {p3}, Landroid/util/Size;->getHeight()I

    .line 65
    move-result v2

    .line 66
    :cond_3
    iget-object v1, p0, Lcom/bumptech/glide/load/resource/d$a;->e:Lcom/bumptech/glide/load/resource/bitmap/o;

    .line 68
    invoke-virtual {p3}, Landroid/util/Size;->getWidth()I

    .line 71
    move-result v3

    .line 72
    invoke-virtual {p3}, Landroid/util/Size;->getHeight()I

    .line 75
    move-result v4

    .line 76
    invoke-virtual {v1, v3, v4, v0, v2}, Lcom/bumptech/glide/load/resource/bitmap/o;->b(IIII)F

    .line 79
    move-result v0

    .line 80
    invoke-virtual {p3}, Landroid/util/Size;->getWidth()I

    .line 83
    move-result v1

    .line 84
    int-to-float v1, v1

    .line 85
    mul-float/2addr v1, v0

    .line 86
    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    .line 89
    move-result v1

    .line 90
    invoke-virtual {p3}, Landroid/util/Size;->getHeight()I

    .line 93
    move-result v2

    .line 94
    int-to-float v2, v2

    .line 95
    mul-float/2addr v0, v2

    .line 96
    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    .line 99
    move-result v0

    .line 100
    const-string v2, "ImageDecoder"

    .line 102
    const/4 v3, 0x2

    .line 103
    invoke-static {v2, v3}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    .line 106
    move-result v2

    .line 107
    if-eqz v2, :cond_4

    .line 109
    invoke-virtual {p3}, Landroid/util/Size;->getWidth()I

    .line 112
    invoke-virtual {p3}, Landroid/util/Size;->getHeight()I

    .line 115
    :cond_4
    invoke-static {p1, v1, v0}, Lcoil3/decode/e0;->a(Landroid/graphics/ImageDecoder;II)V

    .line 118
    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 120
    const/16 v0, 0x1c

    .line 122
    if-lt p3, v0, :cond_6

    .line 124
    iget-object p3, p0, Lcom/bumptech/glide/load/resource/d$a;->f:Lcom/bumptech/glide/load/j;

    .line 126
    sget-object v0, Lcom/bumptech/glide/load/j;->DISPLAY_P3:Lcom/bumptech/glide/load/j;

    .line 128
    if-ne p3, v0, :cond_5

    .line 130
    invoke-static {p2}, Lcom/bumptech/glide/load/resource/c;->a(Landroid/graphics/ImageDecoder$ImageInfo;)Landroid/graphics/ColorSpace;

    .line 133
    move-result-object p3

    .line 134
    if-eqz p3, :cond_5

    .line 136
    invoke-static {p2}, Lcom/bumptech/glide/load/resource/c;->a(Landroid/graphics/ImageDecoder$ImageInfo;)Landroid/graphics/ColorSpace;

    .line 139
    move-result-object p2

    .line 140
    invoke-virtual {p2}, Landroid/graphics/ColorSpace;->isWideGamut()Z

    .line 143
    move-result p2

    .line 144
    if-eqz p2, :cond_5

    .line 146
    sget-object p2, Landroid/graphics/ColorSpace$Named;->DISPLAY_P3:Landroid/graphics/ColorSpace$Named;

    .line 148
    goto :goto_1

    .line 149
    :cond_5
    sget-object p2, Landroid/graphics/ColorSpace$Named;->SRGB:Landroid/graphics/ColorSpace$Named;

    .line 151
    :goto_1
    invoke-static {p2}, Landroid/graphics/ColorSpace;->get(Landroid/graphics/ColorSpace$Named;)Landroid/graphics/ColorSpace;

    .line 154
    move-result-object p2

    .line 155
    invoke-static {p1, p2}, Lcoil3/decode/a0;->a(Landroid/graphics/ImageDecoder;Landroid/graphics/ColorSpace;)V

    .line 158
    return-void

    .line 159
    :cond_6
    sget-object p2, Landroid/graphics/ColorSpace$Named;->SRGB:Landroid/graphics/ColorSpace$Named;

    .line 161
    invoke-static {p2}, Landroid/graphics/ColorSpace;->get(Landroid/graphics/ColorSpace$Named;)Landroid/graphics/ColorSpace;

    .line 164
    move-result-object p2

    .line 165
    invoke-static {p1, p2}, Lcoil3/decode/a0;->a(Landroid/graphics/ImageDecoder;Landroid/graphics/ColorSpace;)V

    .line 168
    return-void
.end method
