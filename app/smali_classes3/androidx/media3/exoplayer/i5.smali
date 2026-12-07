.class public interface abstract Landroidx/media3/exoplayer/i5;
.super Ljava/lang/Object;
.source "RendererCapabilities.java"


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/exoplayer/i5$c;,
        Landroidx/media3/exoplayer/i5$b;,
        Landroidx/media3/exoplayer/i5$d;,
        Landroidx/media3/exoplayer/i5$e;,
        Landroidx/media3/exoplayer/i5$g;,
        Landroidx/media3/exoplayer/i5$a;,
        Landroidx/media3/exoplayer/i5$f;
    }
.end annotation


# static fields
.field public static final G0:I = 0x7

.field public static final H0:I = 0x18

.field public static final I0:I = 0x10

.field public static final J0:I = 0x8

.field public static final K0:I = 0x0

.field public static final L0:I = 0x20

.field public static final M0:I = 0x20

.field public static final N0:I = 0x0

.field public static final O0:I = 0x40

.field public static final P0:I = 0x40

.field public static final Q0:I = 0x0

.field public static final R0:I = 0x180

.field public static final S0:I = 0x100

.field public static final T0:I = 0x80

.field public static final U0:I = 0x0

.field public static final V0:I = 0xe00

.field public static final W0:I = 0x800

.field public static final X0:I = 0x400

.field public static final Y0:I = 0x200

.field public static final Z0:I


# direct methods
.method public static A(I)I
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .prologue
    .line 1
    and-int/lit8 p0, p0, 0x7

    .line 3
    return p0
.end method

.method public static C(I)I
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .prologue
    .line 1
    and-int/lit16 p0, p0, 0x180

    .line 3
    return p0
.end method

.method public static D(IZ)Z
    .locals 1

    .prologue
    .line 1
    and-int/lit8 p0, p0, 0x7

    .line 3
    const/4 v0, 0x4

    .line 4
    if-eq p0, v0, :cond_1

    .line 6
    if-eqz p1, :cond_0

    .line 8
    const/4 p1, 0x3

    .line 9
    if-ne p0, p1, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return p0

    .line 14
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 15
    return p0
.end method

.method public static H(IIIII)I
    .locals 6

    .prologue
    .line 1
    const/4 v5, 0x0

    .line 2
    move v0, p0

    .line 3
    move v1, p1

    .line 4
    move v2, p2

    .line 5
    move v3, p3

    .line 6
    move v4, p4

    .line 7
    invoke-static/range {v0 .. v5}, Landroidx/media3/exoplayer/i5;->t(IIIIII)I

    .line 10
    move-result p0

    .line 11
    return p0
.end method

.method public static I(I)I
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .prologue
    .line 1
    and-int/lit8 p0, p0, 0x20

    .line 3
    return p0
.end method

.method public static J(I)I
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {p0, v0, v0, v0}, Landroidx/media3/exoplayer/i5;->l(IIII)I

    .line 5
    move-result p0

    .line 6
    return p0
.end method

.method public static l(IIII)I
    .locals 6

    .prologue
    .line 1
    const/4 v3, 0x0

    .line 2
    const/16 v4, 0x80

    .line 4
    move v0, p0

    .line 5
    move v1, p1

    .line 6
    move v2, p2

    .line 7
    move v5, p3

    .line 8
    invoke-static/range {v0 .. v5}, Landroidx/media3/exoplayer/i5;->t(IIIIII)I

    .line 11
    move-result p0

    .line 12
    return p0
.end method

.method public static m(I)I
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .prologue
    .line 1
    and-int/lit8 p0, p0, 0x18

    .line 3
    return p0
.end method

.method public static q(I)I
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .prologue
    .line 1
    and-int/lit16 p0, p0, 0xe00

    .line 3
    return p0
.end method

.method public static t(IIIIII)I
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .prologue
    .line 1
    or-int/2addr p0, p1

    .line 2
    or-int/2addr p0, p2

    .line 3
    or-int/2addr p0, p3

    .line 4
    or-int/2addr p0, p4

    .line 5
    or-int/2addr p0, p5

    .line 6
    return p0
.end method

.method public static u(I)I
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "WrongConstant"
        }
    .end annotation

    .prologue
    .line 1
    and-int/lit8 p0, p0, 0x40

    .line 3
    return p0
.end method

.method public static w(III)I
    .locals 6

    .prologue
    .line 1
    const/16 v4, 0x80

    .line 3
    const/4 v5, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    move v0, p0

    .line 6
    move v1, p1

    .line 7
    move v2, p2

    .line 8
    invoke-static/range {v0 .. v5}, Landroidx/media3/exoplayer/i5;->t(IIIIII)I

    .line 11
    move-result p0

    .line 12
    return p0
.end method


# virtual methods
.method public B()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public Q(Landroidx/media3/exoplayer/i5$f;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public abstract S()I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation
.end method

.method public abstract a(Landroidx/media3/common/m0;)I
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/exoplayer/ExoPlaybackException;
        }
    .end annotation
.end method

.method public abstract getName()Ljava/lang/String;
.end method

.method public abstract h()I
.end method
