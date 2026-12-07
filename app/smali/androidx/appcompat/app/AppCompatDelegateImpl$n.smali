.class Landroidx/appcompat/app/AppCompatDelegateImpl$n;
.super Ljava/lang/Object;
.source "AppCompatDelegateImpl.java"


# annotations
.annotation build Landroidx/annotation/x0;
    value = 0x1a
.end annotation

.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/appcompat/app/AppCompatDelegateImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "n"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static a(Landroid/content/res/Configuration;Landroid/content/res/Configuration;Landroid/content/res/Configuration;)V
    .locals 3
    .param p0    # Landroid/content/res/Configuration;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroid/content/res/Configuration;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/content/res/Configuration;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param

    .prologue
    .line 1
    iget v0, p0, Landroid/content/res/Configuration;->colorMode:I

    .line 3
    and-int/lit8 v0, v0, 0x3

    .line 5
    iget v1, p1, Landroid/content/res/Configuration;->colorMode:I

    .line 7
    and-int/lit8 v2, v1, 0x3

    .line 9
    if-eq v0, v2, :cond_0

    .line 11
    iget v0, p2, Landroid/content/res/Configuration;->colorMode:I

    .line 13
    and-int/lit8 v1, v1, 0x3

    .line 15
    or-int/2addr v0, v1

    .line 16
    iput v0, p2, Landroid/content/res/Configuration;->colorMode:I

    .line 18
    :cond_0
    iget p0, p0, Landroid/content/res/Configuration;->colorMode:I

    .line 20
    and-int/lit8 p0, p0, 0xc

    .line 22
    iget p1, p1, Landroid/content/res/Configuration;->colorMode:I

    .line 24
    and-int/lit8 v0, p1, 0xc

    .line 26
    if-eq p0, v0, :cond_1

    .line 28
    iget p0, p2, Landroid/content/res/Configuration;->colorMode:I

    .line 30
    and-int/lit8 p1, p1, 0xc

    .line 32
    or-int/2addr p0, p1

    .line 33
    iput p0, p2, Landroid/content/res/Configuration;->colorMode:I

    .line 35
    :cond_1
    return-void
.end method
