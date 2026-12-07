.class Landroidx/core/view/o3$g;
.super Ljava/lang/Object;
.source "WindowInsetsCompat.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/view/o3;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "g"
.end annotation


# instance fields
.field private final a:Landroidx/core/view/o3;

.field b:[Landroidx/core/graphics/m;


# direct methods
.method constructor <init>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/core/view/o3;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Landroidx/core/view/o3;-><init>(Landroidx/core/view/o3;)V

    invoke-direct {p0, v0}, Landroidx/core/view/o3$g;-><init>(Landroidx/core/view/o3;)V

    return-void
.end method

.method constructor <init>(Landroidx/core/view/o3;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Landroidx/core/view/o3$g;->a:Landroidx/core/view/o3;

    return-void
.end method


# virtual methods
.method protected final a()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3$g;->b:[Landroidx/core/graphics/m;

    .line 3
    if-eqz v0, :cond_4

    .line 5
    const/4 v1, 0x0

    .line 6
    aget-object v1, v0, v1

    .line 8
    const/4 v2, 0x1

    .line 9
    aget-object v0, v0, v2

    .line 11
    if-nez v0, :cond_0

    .line 13
    iget-object v0, p0, Landroidx/core/view/o3$g;->a:Landroidx/core/view/o3;

    .line 15
    const/4 v3, 0x2

    .line 16
    invoke-virtual {v0, v3}, Landroidx/core/view/o3;->f(I)Landroidx/core/graphics/m;

    .line 19
    move-result-object v0

    .line 20
    :cond_0
    if-nez v1, :cond_1

    .line 22
    iget-object v1, p0, Landroidx/core/view/o3$g;->a:Landroidx/core/view/o3;

    .line 24
    invoke-virtual {v1, v2}, Landroidx/core/view/o3;->f(I)Landroidx/core/graphics/m;

    .line 27
    move-result-object v1

    .line 28
    :cond_1
    invoke-static {v1, v0}, Landroidx/core/graphics/m;->b(Landroidx/core/graphics/m;Landroidx/core/graphics/m;)Landroidx/core/graphics/m;

    .line 31
    move-result-object v0

    .line 32
    invoke-virtual {p0, v0}, Landroidx/core/view/o3$g;->i(Landroidx/core/graphics/m;)V

    .line 35
    iget-object v0, p0, Landroidx/core/view/o3$g;->b:[Landroidx/core/graphics/m;

    .line 37
    const/16 v1, 0x10

    .line 39
    invoke-static {v1}, Landroidx/core/view/o3$p;->e(I)I

    .line 42
    move-result v1

    .line 43
    aget-object v0, v0, v1

    .line 45
    if-eqz v0, :cond_2

    .line 47
    invoke-virtual {p0, v0}, Landroidx/core/view/o3$g;->h(Landroidx/core/graphics/m;)V

    .line 50
    :cond_2
    iget-object v0, p0, Landroidx/core/view/o3$g;->b:[Landroidx/core/graphics/m;

    .line 52
    const/16 v1, 0x20

    .line 54
    invoke-static {v1}, Landroidx/core/view/o3$p;->e(I)I

    .line 57
    move-result v1

    .line 58
    aget-object v0, v0, v1

    .line 60
    if-eqz v0, :cond_3

    .line 62
    invoke-virtual {p0, v0}, Landroidx/core/view/o3$g;->f(Landroidx/core/graphics/m;)V

    .line 65
    :cond_3
    iget-object v0, p0, Landroidx/core/view/o3$g;->b:[Landroidx/core/graphics/m;

    .line 67
    const/16 v1, 0x40

    .line 69
    invoke-static {v1}, Landroidx/core/view/o3$p;->e(I)I

    .line 72
    move-result v1

    .line 73
    aget-object v0, v0, v1

    .line 75
    if-eqz v0, :cond_4

    .line 77
    invoke-virtual {p0, v0}, Landroidx/core/view/o3$g;->j(Landroidx/core/graphics/m;)V

    .line 80
    :cond_4
    return-void
.end method

.method b()Landroidx/core/view/o3;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/core/view/o3$g;->a()V

    .line 4
    iget-object v0, p0, Landroidx/core/view/o3$g;->a:Landroidx/core/view/o3;

    .line 6
    return-object v0
.end method

.method c(Landroidx/core/view/z;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method d(ILandroidx/core/graphics/m;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/view/o3$g;->b:[Landroidx/core/graphics/m;

    .line 3
    if-nez v0, :cond_0

    .line 5
    const/16 v0, 0xa

    .line 7
    new-array v0, v0, [Landroidx/core/graphics/m;

    .line 9
    iput-object v0, p0, Landroidx/core/view/o3$g;->b:[Landroidx/core/graphics/m;

    .line 11
    :cond_0
    const/4 v0, 0x1

    .line 12
    :goto_0
    const/16 v1, 0x200

    .line 14
    if-gt v0, v1, :cond_2

    .line 16
    and-int v1, p1, v0

    .line 18
    if-nez v1, :cond_1

    .line 20
    goto :goto_1

    .line 21
    :cond_1
    iget-object v1, p0, Landroidx/core/view/o3$g;->b:[Landroidx/core/graphics/m;

    .line 23
    invoke-static {v0}, Landroidx/core/view/o3$p;->e(I)I

    .line 26
    move-result v2

    .line 27
    aput-object p2, v1, v2

    .line 29
    :goto_1
    shl-int/lit8 v0, v0, 0x1

    .line 31
    goto :goto_0

    .line 32
    :cond_2
    return-void
.end method

.method e(ILandroidx/core/graphics/m;)V
    .locals 0

    .prologue
    .line 1
    const/16 p2, 0x8

    .line 3
    if-eq p1, p2, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 8
    const-string p2, "Ignoring visibility inset not available for IME"

    .line 10
    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 13
    throw p1
.end method

.method f(Landroidx/core/graphics/m;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method g(Landroidx/core/graphics/m;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method h(Landroidx/core/graphics/m;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method i(Landroidx/core/graphics/m;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method j(Landroidx/core/graphics/m;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method k(IZ)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method
