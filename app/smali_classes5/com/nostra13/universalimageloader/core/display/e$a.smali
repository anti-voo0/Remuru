.class public Lcom/nostra13/universalimageloader/core/display/e$a;
.super Lcom/nostra13/universalimageloader/core/display/d$a;
.source "RoundedVignetteBitmapDisplayer.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/nostra13/universalimageloader/core/display/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xc
    name = "a"
.end annotation


# direct methods
.method constructor <init>(Landroid/graphics/Bitmap;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/nostra13/universalimageloader/core/display/d$a;-><init>(Landroid/graphics/Bitmap;II)V

    .line 4
    return-void
.end method


# virtual methods
.method protected onBoundsChange(Landroid/graphics/Rect;)V
    .locals 9

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/nostra13/universalimageloader/core/display/d$a;->onBoundsChange(Landroid/graphics/Rect;)V

    .line 4
    new-instance v0, Landroid/graphics/RadialGradient;

    .line 6
    iget-object p1, p0, Lcom/nostra13/universalimageloader/core/display/d$a;->c:Landroid/graphics/RectF;

    .line 8
    invoke-virtual {p1}, Landroid/graphics/RectF;->centerX()F

    .line 11
    move-result v1

    .line 12
    iget-object p1, p0, Lcom/nostra13/universalimageloader/core/display/d$a;->c:Landroid/graphics/RectF;

    .line 14
    invoke-virtual {p1}, Landroid/graphics/RectF;->centerY()F

    .line 17
    move-result p1

    .line 18
    const/high16 v7, 0x3f800000    # 1.0f

    .line 20
    mul-float/2addr p1, v7

    .line 21
    const v8, 0x3f333333    # 0.7f

    .line 24
    div-float v2, p1, v8

    .line 26
    iget-object p1, p0, Lcom/nostra13/universalimageloader/core/display/d$a;->c:Landroid/graphics/RectF;

    .line 28
    invoke-virtual {p1}, Landroid/graphics/RectF;->centerX()F

    .line 31
    move-result p1

    .line 32
    const v3, 0x3fa66666    # 1.3f

    .line 35
    mul-float/2addr v3, p1

    .line 36
    const/4 p1, 0x0

    .line 37
    const/high16 v4, 0x7f000000

    .line 39
    filled-new-array {p1, p1, v4}, [I

    .line 42
    move-result-object v4

    .line 43
    const/4 p1, 0x3

    .line 44
    new-array v5, p1, [F

    .line 46
    fill-array-data v5, :array_0

    .line 49
    sget-object v6, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    .line 51
    invoke-direct/range {v0 .. v6}, Landroid/graphics/RadialGradient;-><init>(FFF[I[FLandroid/graphics/Shader$TileMode;)V

    .line 54
    new-instance p1, Landroid/graphics/Matrix;

    .line 56
    invoke-direct {p1}, Landroid/graphics/Matrix;-><init>()V

    .line 59
    invoke-virtual {p1, v7, v8}, Landroid/graphics/Matrix;->setScale(FF)V

    .line 62
    invoke-virtual {v0, p1}, Landroid/graphics/Shader;->setLocalMatrix(Landroid/graphics/Matrix;)V

    .line 65
    iget-object p1, p0, Lcom/nostra13/universalimageloader/core/display/d$a;->f:Landroid/graphics/Paint;

    .line 67
    new-instance v1, Landroid/graphics/ComposeShader;

    .line 69
    iget-object v2, p0, Lcom/nostra13/universalimageloader/core/display/d$a;->e:Landroid/graphics/BitmapShader;

    .line 71
    sget-object v3, Landroid/graphics/PorterDuff$Mode;->SRC_OVER:Landroid/graphics/PorterDuff$Mode;

    .line 73
    invoke-direct {v1, v2, v0, v3}, Landroid/graphics/ComposeShader;-><init>(Landroid/graphics/Shader;Landroid/graphics/Shader;Landroid/graphics/PorterDuff$Mode;)V

    .line 76
    invoke-virtual {p1, v1}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    .line 79
    return-void

    .line 46
    nop

    :array_0
    .array-data 4
        0x0
        0x3f333333    # 0.7f
        0x3f800000    # 1.0f
    .end array-data
.end method
