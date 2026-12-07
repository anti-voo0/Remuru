.class public Landroidx/core/util/k0;
.super Ljava/lang/Object;
.source "TypedValueCompat.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/core/util/k0$a;,
        Landroidx/core/util/k0$b;
    }
.end annotation


# static fields
.field private static final a:F = 0.013888889f

.field private static final b:F = 0.03937008f


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static a(IFLandroid/util/DisplayMetrics;)F
    .locals 2

    .prologue
    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 3
    const/16 v1, 0x22

    .line 5
    if-lt v0, v1, :cond_0

    .line 7
    invoke-static {p0, p1, p2}, Landroidx/core/util/k0$a;->a(IFLandroid/util/DisplayMetrics;)F

    .line 10
    move-result p0

    .line 11
    return p0

    .line 12
    :cond_0
    if-eqz p0, :cond_b

    .line 14
    const/4 v0, 0x1

    .line 15
    const/4 v1, 0x0

    .line 16
    if-eq p0, v0, :cond_9

    .line 18
    const/4 v0, 0x2

    .line 19
    if-eq p0, v0, :cond_7

    .line 21
    const/4 v0, 0x3

    .line 22
    if-eq p0, v0, :cond_5

    .line 24
    const/4 v0, 0x4

    .line 25
    if-eq p0, v0, :cond_3

    .line 27
    const/4 v0, 0x5

    .line 28
    if-ne p0, v0, :cond_2

    .line 30
    iget p0, p2, Landroid/util/DisplayMetrics;->xdpi:F

    .line 32
    cmpl-float p2, p0, v1

    .line 34
    if-nez p2, :cond_1

    .line 36
    return v1

    .line 37
    :cond_1
    div-float/2addr p1, p0

    .line 38
    const p0, 0x3d214285

    .line 41
    :goto_0
    div-float/2addr p1, p0

    .line 42
    return p1

    .line 43
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 45
    const-string p2, "Invalid unitToConvertTo "

    .line 47
    invoke-static {p2, p0}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 50
    move-result-object p0

    .line 51
    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 54
    throw p1

    .line 55
    :cond_3
    iget p0, p2, Landroid/util/DisplayMetrics;->xdpi:F

    .line 57
    cmpl-float p2, p0, v1

    .line 59
    if-nez p2, :cond_4

    .line 61
    return v1

    .line 62
    :cond_4
    div-float/2addr p1, p0

    .line 63
    return p1

    .line 64
    :cond_5
    iget p0, p2, Landroid/util/DisplayMetrics;->xdpi:F

    .line 66
    cmpl-float p2, p0, v1

    .line 68
    if-nez p2, :cond_6

    .line 70
    return v1

    .line 71
    :cond_6
    div-float/2addr p1, p0

    .line 72
    const p0, 0x3c638e39

    .line 75
    goto :goto_0

    .line 76
    :cond_7
    iget p0, p2, Landroid/util/DisplayMetrics;->scaledDensity:F

    .line 78
    cmpl-float p2, p0, v1

    .line 80
    if-nez p2, :cond_8

    .line 82
    return v1

    .line 83
    :cond_8
    div-float/2addr p1, p0

    .line 84
    return p1

    .line 85
    :cond_9
    iget p0, p2, Landroid/util/DisplayMetrics;->density:F

    .line 87
    cmpl-float p2, p0, v1

    .line 89
    if-nez p2, :cond_a

    .line 91
    return v1

    .line 92
    :cond_a
    div-float/2addr p1, p0

    .line 93
    :cond_b
    return p1
.end method

.method public static b(FLandroid/util/DisplayMetrics;)F
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0, p0, p1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 5
    move-result p0

    .line 6
    return p0
.end method

.method public static c(I)I
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .prologue
    .line 1
    and-int/lit8 p0, p0, 0xf

    .line 3
    return p0
.end method

.method public static d(FLandroid/util/DisplayMetrics;)F
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-static {v0, p0, p1}, Landroidx/core/util/k0;->a(IFLandroid/util/DisplayMetrics;)F

    .line 5
    move-result p0

    .line 6
    return p0
.end method

.method public static e(FLandroid/util/DisplayMetrics;)F
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-static {v0, p0, p1}, Landroidx/core/util/k0;->a(IFLandroid/util/DisplayMetrics;)F

    .line 5
    move-result p0

    .line 6
    return p0
.end method

.method public static f(FLandroid/util/DisplayMetrics;)F
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    invoke-static {v0, p0, p1}, Landroid/util/TypedValue;->applyDimension(IFLandroid/util/DisplayMetrics;)F

    .line 5
    move-result p0

    .line 6
    return p0
.end method
