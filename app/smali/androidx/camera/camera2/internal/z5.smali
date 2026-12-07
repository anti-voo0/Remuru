.class public Landroidx/camera/camera2/internal/z5;
.super Ljava/lang/Object;
.source "TemplateTypeUtil.java"


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static a(Landroidx/camera/core/impl/t3$b;I)I
    .locals 2
    .param p0    # Landroidx/camera/core/impl/t3$b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/s0;
        markerClass = {
            Landroidx/camera/core/u0;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/camera/camera2/internal/z5$a;->a:[I

    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result p0

    .line 7
    aget p0, v0, p0

    .line 9
    const/4 v0, 0x1

    .line 10
    const/4 v1, 0x2

    .line 11
    if-eq p0, v0, :cond_1

    .line 13
    if-eq p0, v1, :cond_0

    .line 15
    return v0

    .line 16
    :cond_0
    const/4 p0, 0x3

    .line 17
    return p0

    .line 18
    :cond_1
    if-ne p1, v1, :cond_2

    .line 20
    const/4 p0, 0x5

    .line 21
    return p0

    .line 22
    :cond_2
    return v1
.end method

.method public static b(Landroidx/camera/core/impl/t3$b;I)I
    .locals 2
    .param p0    # Landroidx/camera/core/impl/t3$b;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/s0;
        markerClass = {
            Landroidx/camera/core/u0;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/camera/camera2/internal/z5$a;->a:[I

    .line 3
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 6
    move-result p0

    .line 7
    aget p0, v0, p0

    .line 9
    const/4 v0, 0x2

    .line 10
    const/4 v1, 0x1

    .line 11
    if-eq p0, v1, :cond_1

    .line 13
    if-eq p0, v0, :cond_0

    .line 15
    return v1

    .line 16
    :cond_0
    const/4 p0, 0x3

    .line 17
    return p0

    .line 18
    :cond_1
    if-ne p1, v0, :cond_2

    .line 20
    const/4 p0, 0x5

    .line 21
    return p0

    .line 22
    :cond_2
    return v1
.end method
