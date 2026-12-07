.class public interface abstract Landroidx/compose/ui/graphics/l3;
.super Ljava/lang/Object;
.source "ImageBitmap.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/graphics/l3$a;,
        Landroidx/compose/ui/graphics/l3$b;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0010\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008f\u0018\u0000 \u000c2\u00020\u0001:\u0001\u000cJS\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0008\u001a\u00020\u00042\u0008\u0008\u0002\u0010\t\u001a\u00020\u00042\u0008\u0008\u0002\u0010\n\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH&\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00048&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0008\u001a\u00020\u00048&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0012\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001b8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001c\u0010\u0011\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006\u001e\u00c0\u0006\u0003"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/l3;",
        "",
        "",
        "buffer",
        "",
        "startX",
        "startY",
        "width",
        "height",
        "bufferOffset",
        "stride",
        "",
        "a",
        "([IIIIIII)V",
        "b",
        "()V",
        "getWidth",
        "()I",
        "getHeight",
        "Landroidx/compose/ui/graphics/colorspace/c;",
        "f",
        "()Landroidx/compose/ui/graphics/colorspace/c;",
        "colorSpace",
        "",
        "c",
        "()Z",
        "hasAlpha",
        "Landroidx/compose/ui/graphics/m3;",
        "d",
        "config",
        "ui-graphics"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final a:Landroidx/compose/ui/graphics/l3$a;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/ui/graphics/l3$a;->a:Landroidx/compose/ui/graphics/l3$a;

    .line 3
    sput-object v0, Landroidx/compose/ui/graphics/l3;->a:Landroidx/compose/ui/graphics/l3$a;

    .line 5
    return-void
.end method

.method public static synthetic e(Landroidx/compose/ui/graphics/l3;[IIIIIIIILjava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    if-nez p9, :cond_6

    .line 3
    and-int/lit8 p9, p8, 0x2

    .line 5
    const/4 v0, 0x0

    .line 6
    if-eqz p9, :cond_0

    .line 8
    move p2, v0

    .line 9
    :cond_0
    and-int/lit8 p9, p8, 0x4

    .line 11
    if-eqz p9, :cond_1

    .line 13
    move p3, v0

    .line 14
    :cond_1
    and-int/lit8 p9, p8, 0x8

    .line 16
    if-eqz p9, :cond_2

    .line 18
    invoke-interface {p0}, Landroidx/compose/ui/graphics/l3;->getWidth()I

    .line 21
    move-result p4

    .line 22
    :cond_2
    and-int/lit8 p9, p8, 0x10

    .line 24
    if-eqz p9, :cond_3

    .line 26
    invoke-interface {p0}, Landroidx/compose/ui/graphics/l3;->getHeight()I

    .line 29
    move-result p5

    .line 30
    :cond_3
    and-int/lit8 p9, p8, 0x20

    .line 32
    if-eqz p9, :cond_4

    .line 34
    move p6, v0

    .line 35
    :cond_4
    and-int/lit8 p8, p8, 0x40

    .line 37
    if-eqz p8, :cond_5

    .line 39
    move p7, p4

    .line 40
    :cond_5
    invoke-interface/range {p0 .. p7}, Landroidx/compose/ui/graphics/l3;->a([IIIIIII)V

    .line 43
    return-void

    .line 44
    :cond_6
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 46
    const-string p1, "Super calls with default arguments not supported in this target, function: readPixels"

    .line 48
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 51
    throw p0
.end method


# virtual methods
.method public abstract a([IIIIIII)V
    .param p1    # [I
        .annotation build Lqd/l;
        .end annotation
    .end param
.end method

.method public abstract b()V
.end method

.method public abstract c()Z
.end method

.method public abstract d()I
.end method

.method public abstract f()Landroidx/compose/ui/graphics/colorspace/c;
    .annotation build Lqd/l;
    .end annotation
.end method

.method public abstract getHeight()I
.end method

.method public abstract getWidth()I
.end method
