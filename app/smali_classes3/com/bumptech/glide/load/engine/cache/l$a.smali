.class public final Lcom/bumptech/glide/load/engine/cache/l$a;
.super Ljava/lang/Object;
.source "MemorySizeCalculator.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/bumptech/glide/load/engine/cache/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field static final i:I = 0x2
    .annotation build Landroidx/annotation/m1;
    .end annotation
.end field

.field static final j:I

.field static final k:F = 0.4f

.field static final l:F = 0.33f

.field static final m:I = 0x400000


# instance fields
.field final a:Landroid/content/Context;

.field b:Landroid/app/ActivityManager;

.field c:Lcom/bumptech/glide/load/engine/cache/l$c;

.field d:F

.field e:F

.field f:F

.field g:F

.field h:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    sput v0, Lcom/bumptech/glide/load/engine/cache/l$a;->j:I

    .line 4
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/high16 v0, 0x40000000    # 2.0f

    .line 6
    iput v0, p0, Lcom/bumptech/glide/load/engine/cache/l$a;->d:F

    .line 8
    sget v0, Lcom/bumptech/glide/load/engine/cache/l$a;->j:I

    .line 10
    int-to-float v0, v0

    .line 11
    iput v0, p0, Lcom/bumptech/glide/load/engine/cache/l$a;->e:F

    .line 13
    const v0, 0x3ecccccd    # 0.4f

    .line 16
    iput v0, p0, Lcom/bumptech/glide/load/engine/cache/l$a;->f:F

    .line 18
    const v0, 0x3ea8f5c3    # 0.33f

    .line 21
    iput v0, p0, Lcom/bumptech/glide/load/engine/cache/l$a;->g:F

    .line 23
    const/high16 v0, 0x400000

    .line 25
    iput v0, p0, Lcom/bumptech/glide/load/engine/cache/l$a;->h:I

    .line 27
    iput-object p1, p0, Lcom/bumptech/glide/load/engine/cache/l$a;->a:Landroid/content/Context;

    .line 29
    const-string v0, "activity"

    .line 31
    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    .line 34
    move-result-object v0

    .line 35
    check-cast v0, Landroid/app/ActivityManager;

    .line 37
    iput-object v0, p0, Lcom/bumptech/glide/load/engine/cache/l$a;->b:Landroid/app/ActivityManager;

    .line 39
    new-instance v0, Lcom/bumptech/glide/load/engine/cache/l$b;

    .line 41
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    .line 48
    move-result-object p1

    .line 49
    invoke-direct {v0, p1}, Lcom/bumptech/glide/load/engine/cache/l$b;-><init>(Landroid/util/DisplayMetrics;)V

    .line 52
    iput-object v0, p0, Lcom/bumptech/glide/load/engine/cache/l$a;->c:Lcom/bumptech/glide/load/engine/cache/l$c;

    .line 54
    iget-object p1, p0, Lcom/bumptech/glide/load/engine/cache/l$a;->b:Landroid/app/ActivityManager;

    .line 56
    invoke-virtual {p1}, Landroid/app/ActivityManager;->isLowRamDevice()Z

    .line 59
    move-result p1

    .line 60
    if-eqz p1, :cond_0

    .line 62
    const/4 p1, 0x0

    .line 63
    iput p1, p0, Lcom/bumptech/glide/load/engine/cache/l$a;->e:F

    .line 65
    :cond_0
    return-void
.end method


# virtual methods
.method public a()Lcom/bumptech/glide/load/engine/cache/l;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Lcom/bumptech/glide/load/engine/cache/l;

    .line 3
    invoke-direct {v0, p0}, Lcom/bumptech/glide/load/engine/cache/l;-><init>(Lcom/bumptech/glide/load/engine/cache/l$a;)V

    .line 6
    return-object v0
.end method

.method b(Landroid/app/ActivityManager;)Lcom/bumptech/glide/load/engine/cache/l$a;
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/load/engine/cache/l$a;->b:Landroid/app/ActivityManager;

    .line 3
    return-object p0
.end method

.method public c(I)Lcom/bumptech/glide/load/engine/cache/l$a;
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/bumptech/glide/load/engine/cache/l$a;->h:I

    .line 3
    return-object p0
.end method

.method public d(F)Lcom/bumptech/glide/load/engine/cache/l$a;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v0, p1, v0

    .line 4
    if-ltz v0, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    const-string v1, "Bitmap pool screens must be greater than or equal to 0"

    .line 11
    invoke-static {v0, v1}, Lcom/bumptech/glide/util/k;->a(ZLjava/lang/String;)V

    .line 14
    iput p1, p0, Lcom/bumptech/glide/load/engine/cache/l$a;->e:F

    .line 16
    return-object p0
.end method

.method public e(F)Lcom/bumptech/glide/load/engine/cache/l$a;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v0, p1, v0

    .line 4
    if-ltz v0, :cond_0

    .line 6
    const/high16 v0, 0x3f800000    # 1.0f

    .line 8
    cmpg-float v0, p1, v0

    .line 10
    if-gtz v0, :cond_0

    .line 12
    const/4 v0, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    const-string v1, "Low memory max size multiplier must be between 0 and 1"

    .line 17
    invoke-static {v0, v1}, Lcom/bumptech/glide/util/k;->a(ZLjava/lang/String;)V

    .line 20
    iput p1, p0, Lcom/bumptech/glide/load/engine/cache/l$a;->g:F

    .line 22
    return-object p0
.end method

.method public f(F)Lcom/bumptech/glide/load/engine/cache/l$a;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v0, p1, v0

    .line 4
    if-ltz v0, :cond_0

    .line 6
    const/high16 v0, 0x3f800000    # 1.0f

    .line 8
    cmpg-float v0, p1, v0

    .line 10
    if-gtz v0, :cond_0

    .line 12
    const/4 v0, 0x1

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    :goto_0
    const-string v1, "Size multiplier must be between 0 and 1"

    .line 17
    invoke-static {v0, v1}, Lcom/bumptech/glide/util/k;->a(ZLjava/lang/String;)V

    .line 20
    iput p1, p0, Lcom/bumptech/glide/load/engine/cache/l$a;->f:F

    .line 22
    return-object p0
.end method

.method public g(F)Lcom/bumptech/glide/load/engine/cache/l$a;
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    cmpl-float v0, p1, v0

    .line 4
    if-ltz v0, :cond_0

    .line 6
    const/4 v0, 0x1

    .line 7
    goto :goto_0

    .line 8
    :cond_0
    const/4 v0, 0x0

    .line 9
    :goto_0
    const-string v1, "Memory cache screens must be greater than or equal to 0"

    .line 11
    invoke-static {v0, v1}, Lcom/bumptech/glide/util/k;->a(ZLjava/lang/String;)V

    .line 14
    iput p1, p0, Lcom/bumptech/glide/load/engine/cache/l$a;->d:F

    .line 16
    return-object p0
.end method

.method h(Lcom/bumptech/glide/load/engine/cache/l$c;)Lcom/bumptech/glide/load/engine/cache/l$a;
    .locals 0
    .annotation build Landroidx/annotation/m1;
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/bumptech/glide/load/engine/cache/l$a;->c:Lcom/bumptech/glide/load/engine/cache/l$c;

    .line 3
    return-object p0
.end method
