.class Landroidx/recyclerview/widget/k0$a;
.super Ljava/lang/Object;
.source "ViewBoundsCheck.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/recyclerview/widget/k0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "a"
.end annotation


# instance fields
.field a:I

.field b:I

.field c:I

.field d:I

.field e:I


# direct methods
.method constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Landroidx/recyclerview/widget/k0$a;->a:I

    .line 7
    return-void
.end method


# virtual methods
.method a(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/k0$a;->a:I

    .line 3
    or-int/2addr p1, v0

    .line 4
    iput p1, p0, Landroidx/recyclerview/widget/k0$a;->a:I

    .line 6
    return-void
.end method

.method b()Z
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Landroidx/recyclerview/widget/k0$a;->a:I

    .line 3
    and-int/lit8 v1, v0, 0x7

    .line 5
    if-eqz v1, :cond_0

    .line 7
    iget v1, p0, Landroidx/recyclerview/widget/k0$a;->d:I

    .line 9
    iget v2, p0, Landroidx/recyclerview/widget/k0$a;->b:I

    .line 11
    invoke-virtual {p0, v1, v2}, Landroidx/recyclerview/widget/k0$a;->c(II)I

    .line 14
    move-result v1

    .line 15
    and-int/2addr v0, v1

    .line 16
    if-nez v0, :cond_0

    .line 18
    goto :goto_0

    .line 19
    :cond_0
    iget v0, p0, Landroidx/recyclerview/widget/k0$a;->a:I

    .line 21
    and-int/lit8 v1, v0, 0x70

    .line 23
    if-eqz v1, :cond_1

    .line 25
    iget v1, p0, Landroidx/recyclerview/widget/k0$a;->d:I

    .line 27
    iget v2, p0, Landroidx/recyclerview/widget/k0$a;->c:I

    .line 29
    invoke-virtual {p0, v1, v2}, Landroidx/recyclerview/widget/k0$a;->c(II)I

    .line 32
    move-result v1

    .line 33
    shl-int/lit8 v1, v1, 0x4

    .line 35
    and-int/2addr v0, v1

    .line 36
    if-nez v0, :cond_1

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    iget v0, p0, Landroidx/recyclerview/widget/k0$a;->a:I

    .line 41
    and-int/lit16 v1, v0, 0x700

    .line 43
    if-eqz v1, :cond_2

    .line 45
    iget v1, p0, Landroidx/recyclerview/widget/k0$a;->e:I

    .line 47
    iget v2, p0, Landroidx/recyclerview/widget/k0$a;->b:I

    .line 49
    invoke-virtual {p0, v1, v2}, Landroidx/recyclerview/widget/k0$a;->c(II)I

    .line 52
    move-result v1

    .line 53
    shl-int/lit8 v1, v1, 0x8

    .line 55
    and-int/2addr v0, v1

    .line 56
    if-nez v0, :cond_2

    .line 58
    goto :goto_0

    .line 59
    :cond_2
    iget v0, p0, Landroidx/recyclerview/widget/k0$a;->a:I

    .line 61
    and-int/lit16 v1, v0, 0x7000

    .line 63
    if-eqz v1, :cond_3

    .line 65
    iget v1, p0, Landroidx/recyclerview/widget/k0$a;->e:I

    .line 67
    iget v2, p0, Landroidx/recyclerview/widget/k0$a;->c:I

    .line 69
    invoke-virtual {p0, v1, v2}, Landroidx/recyclerview/widget/k0$a;->c(II)I

    .line 72
    move-result v1

    .line 73
    shl-int/lit8 v1, v1, 0xc

    .line 75
    and-int/2addr v0, v1

    .line 76
    if-nez v0, :cond_3

    .line 78
    :goto_0
    const/4 v0, 0x0

    .line 79
    return v0

    .line 80
    :cond_3
    const/4 v0, 0x1

    .line 81
    return v0
.end method

.method c(II)I
    .locals 0

    .prologue
    .line 1
    if-le p1, p2, :cond_0

    .line 3
    const/4 p1, 0x1

    .line 4
    return p1

    .line 5
    :cond_0
    if-ne p1, p2, :cond_1

    .line 7
    const/4 p1, 0x2

    .line 8
    return p1

    .line 9
    :cond_1
    const/4 p1, 0x4

    .line 10
    return p1
.end method

.method d()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput v0, p0, Landroidx/recyclerview/widget/k0$a;->a:I

    .line 4
    return-void
.end method

.method e(IIII)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/recyclerview/widget/k0$a;->b:I

    .line 3
    iput p2, p0, Landroidx/recyclerview/widget/k0$a;->c:I

    .line 5
    iput p3, p0, Landroidx/recyclerview/widget/k0$a;->d:I

    .line 7
    iput p4, p0, Landroidx/recyclerview/widget/k0$a;->e:I

    .line 9
    return-void
.end method
