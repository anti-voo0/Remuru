.class final Lcom/nostra13/universalimageloader/core/b;
.super Ljava/lang/Object;
.source "DisplayBitmapTask.java"

# interfaces
.implements Ljava/lang/Runnable;


# static fields
.field private static final i:Ljava/lang/String;

.field private static final j:Ljava/lang/String;

.field private static final k:Ljava/lang/String;


# instance fields
.field private final a:Landroid/graphics/Bitmap;

.field private final b:Ljava/lang/String;

.field private final c:Lcom/nostra13/universalimageloader/core/imageaware/a;

.field private final d:Ljava/lang/String;

.field private final e:Lcom/nostra13/universalimageloader/core/display/a;

.field private final f:Le8/a;

.field private final g:Lcom/nostra13/universalimageloader/core/f;

.field private final h:Lcom/nostra13/universalimageloader/core/assist/f;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "Display image in ImageAware (loaded from %1$s) [%2$s]"

    sput-object v0, Lcom/nostra13/universalimageloader/core/b;->i:Ljava/lang/String;

    const-string v0, "ImageAware is reused for another image. Task is cancelled. [%s]"

    sput-object v0, Lcom/nostra13/universalimageloader/core/b;->j:Ljava/lang/String;

    const-string v0, "ImageAware was collected by GC. Task is cancelled. [%s]"

    sput-object v0, Lcom/nostra13/universalimageloader/core/b;->k:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/graphics/Bitmap;Lcom/nostra13/universalimageloader/core/g;Lcom/nostra13/universalimageloader/core/f;Lcom/nostra13/universalimageloader/core/assist/f;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/nostra13/universalimageloader/core/b;->a:Landroid/graphics/Bitmap;

    .line 6
    iget-object p1, p2, Lcom/nostra13/universalimageloader/core/g;->a:Ljava/lang/String;

    .line 8
    iput-object p1, p0, Lcom/nostra13/universalimageloader/core/b;->b:Ljava/lang/String;

    .line 10
    iget-object p1, p2, Lcom/nostra13/universalimageloader/core/g;->c:Lcom/nostra13/universalimageloader/core/imageaware/a;

    .line 12
    iput-object p1, p0, Lcom/nostra13/universalimageloader/core/b;->c:Lcom/nostra13/universalimageloader/core/imageaware/a;

    .line 14
    iget-object p1, p2, Lcom/nostra13/universalimageloader/core/g;->b:Ljava/lang/String;

    .line 16
    iput-object p1, p0, Lcom/nostra13/universalimageloader/core/b;->d:Ljava/lang/String;

    .line 18
    iget-object p1, p2, Lcom/nostra13/universalimageloader/core/g;->e:Lcom/nostra13/universalimageloader/core/c;

    .line 20
    invoke-virtual {p1}, Lcom/nostra13/universalimageloader/core/c;->w()Lcom/nostra13/universalimageloader/core/display/a;

    .line 23
    move-result-object p1

    .line 24
    iput-object p1, p0, Lcom/nostra13/universalimageloader/core/b;->e:Lcom/nostra13/universalimageloader/core/display/a;

    .line 26
    iget-object p1, p2, Lcom/nostra13/universalimageloader/core/g;->f:Le8/a;

    .line 28
    iput-object p1, p0, Lcom/nostra13/universalimageloader/core/b;->f:Le8/a;

    .line 30
    iput-object p3, p0, Lcom/nostra13/universalimageloader/core/b;->g:Lcom/nostra13/universalimageloader/core/f;

    .line 32
    iput-object p4, p0, Lcom/nostra13/universalimageloader/core/b;->h:Lcom/nostra13/universalimageloader/core/assist/f;

    .line 34
    return-void
.end method

.method private a()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/nostra13/universalimageloader/core/b;->g:Lcom/nostra13/universalimageloader/core/f;

    .line 3
    iget-object v1, p0, Lcom/nostra13/universalimageloader/core/b;->c:Lcom/nostra13/universalimageloader/core/imageaware/a;

    .line 5
    invoke-virtual {v0, v1}, Lcom/nostra13/universalimageloader/core/f;->h(Lcom/nostra13/universalimageloader/core/imageaware/a;)Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    iget-object v1, p0, Lcom/nostra13/universalimageloader/core/b;->d:Ljava/lang/String;

    .line 11
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 14
    move-result v0

    .line 15
    xor-int/lit8 v0, v0, 0x1

    .line 17
    return v0
.end method


# virtual methods
.method public run()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/nostra13/universalimageloader/core/b;->c:Lcom/nostra13/universalimageloader/core/imageaware/a;

    .line 3
    invoke-interface {v0}, Lcom/nostra13/universalimageloader/core/imageaware/a;->e()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Lcom/nostra13/universalimageloader/core/b;->d:Ljava/lang/String;

    .line 11
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    const-string v1, "ImageAware was collected by GC. Task is cancelled. [%s]"

    .line 17
    invoke-static {v1, v0}, Lcom/nostra13/universalimageloader/utils/d;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 20
    iget-object v0, p0, Lcom/nostra13/universalimageloader/core/b;->f:Le8/a;

    .line 22
    iget-object v1, p0, Lcom/nostra13/universalimageloader/core/b;->c:Lcom/nostra13/universalimageloader/core/imageaware/a;

    .line 24
    invoke-interface {v1}, Lcom/nostra13/universalimageloader/core/imageaware/a;->c()Landroid/view/View;

    .line 27
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 30
    return-void

    .line 31
    :cond_0
    invoke-direct {p0}, Lcom/nostra13/universalimageloader/core/b;->a()Z

    .line 34
    move-result v0

    .line 35
    if-eqz v0, :cond_1

    .line 37
    iget-object v0, p0, Lcom/nostra13/universalimageloader/core/b;->d:Ljava/lang/String;

    .line 39
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 42
    move-result-object v0

    .line 43
    const-string v1, "ImageAware is reused for another image. Task is cancelled. [%s]"

    .line 45
    invoke-static {v1, v0}, Lcom/nostra13/universalimageloader/utils/d;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 48
    iget-object v0, p0, Lcom/nostra13/universalimageloader/core/b;->f:Le8/a;

    .line 50
    iget-object v1, p0, Lcom/nostra13/universalimageloader/core/b;->c:Lcom/nostra13/universalimageloader/core/imageaware/a;

    .line 52
    invoke-interface {v1}, Lcom/nostra13/universalimageloader/core/imageaware/a;->c()Landroid/view/View;

    .line 55
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 58
    return-void

    .line 59
    :cond_1
    iget-object v0, p0, Lcom/nostra13/universalimageloader/core/b;->h:Lcom/nostra13/universalimageloader/core/assist/f;

    .line 61
    iget-object v1, p0, Lcom/nostra13/universalimageloader/core/b;->d:Ljava/lang/String;

    .line 63
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 66
    move-result-object v0

    .line 67
    const-string v1, "Display image in ImageAware (loaded from %1$s) [%2$s]"

    .line 69
    invoke-static {v1, v0}, Lcom/nostra13/universalimageloader/utils/d;->a(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 72
    iget-object v0, p0, Lcom/nostra13/universalimageloader/core/b;->e:Lcom/nostra13/universalimageloader/core/display/a;

    .line 74
    iget-object v1, p0, Lcom/nostra13/universalimageloader/core/b;->a:Landroid/graphics/Bitmap;

    .line 76
    iget-object v2, p0, Lcom/nostra13/universalimageloader/core/b;->c:Lcom/nostra13/universalimageloader/core/imageaware/a;

    .line 78
    iget-object v3, p0, Lcom/nostra13/universalimageloader/core/b;->h:Lcom/nostra13/universalimageloader/core/assist/f;

    .line 80
    invoke-interface {v0, v1, v2, v3}, Lcom/nostra13/universalimageloader/core/display/a;->a(Landroid/graphics/Bitmap;Lcom/nostra13/universalimageloader/core/imageaware/a;Lcom/nostra13/universalimageloader/core/assist/f;)V

    .line 83
    iget-object v0, p0, Lcom/nostra13/universalimageloader/core/b;->g:Lcom/nostra13/universalimageloader/core/f;

    .line 85
    iget-object v1, p0, Lcom/nostra13/universalimageloader/core/b;->c:Lcom/nostra13/universalimageloader/core/imageaware/a;

    .line 87
    invoke-virtual {v0, v1}, Lcom/nostra13/universalimageloader/core/f;->d(Lcom/nostra13/universalimageloader/core/imageaware/a;)V

    .line 90
    iget-object v0, p0, Lcom/nostra13/universalimageloader/core/b;->f:Le8/a;

    .line 92
    iget-object v1, p0, Lcom/nostra13/universalimageloader/core/b;->b:Ljava/lang/String;

    .line 94
    iget-object v2, p0, Lcom/nostra13/universalimageloader/core/b;->c:Lcom/nostra13/universalimageloader/core/imageaware/a;

    .line 96
    invoke-interface {v2}, Lcom/nostra13/universalimageloader/core/imageaware/a;->c()Landroid/view/View;

    .line 99
    move-result-object v2

    .line 100
    iget-object v3, p0, Lcom/nostra13/universalimageloader/core/b;->a:Landroid/graphics/Bitmap;

    .line 102
    invoke-interface {v0, v1, v2, v3}, Le8/a;->c(Ljava/lang/String;Landroid/view/View;Landroid/graphics/Bitmap;)V

    .line 105
    return-void
.end method
