.class abstract Landroidx/core/text/e0$d;
.super Ljava/lang/Object;
.source "TextDirectionHeuristicsCompat.java"

# interfaces
.implements Landroidx/core/text/d0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/core/text/e0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x40a
    name = "d"
.end annotation


# instance fields
.field private final a:Landroidx/core/text/e0$c;


# direct methods
.method constructor <init>(Landroidx/core/text/e0$c;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/core/text/e0$d;->a:Landroidx/core/text/e0$c;

    .line 6
    return-void
.end method

.method private d(Ljava/lang/CharSequence;II)Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/core/text/e0$d;->a:Landroidx/core/text/e0$c;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Landroidx/core/text/e0$c;->a(Ljava/lang/CharSequence;II)I

    .line 6
    move-result p1

    .line 7
    const/4 p2, 0x1

    .line 8
    if-eqz p1, :cond_1

    .line 10
    if-eq p1, p2, :cond_0

    .line 12
    invoke-virtual {p0}, Landroidx/core/text/e0$d;->c()Z

    .line 15
    move-result p1

    .line 16
    return p1

    .line 17
    :cond_0
    const/4 p1, 0x0

    .line 18
    return p1

    .line 19
    :cond_1
    return p2
.end method


# virtual methods
.method public a(Ljava/lang/CharSequence;II)Z
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_1

    .line 3
    if-ltz p2, :cond_1

    .line 5
    if-ltz p3, :cond_1

    .line 7
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    .line 10
    move-result v0

    .line 11
    sub-int/2addr v0, p3

    .line 12
    if-lt v0, p2, :cond_1

    .line 14
    iget-object v0, p0, Landroidx/core/text/e0$d;->a:Landroidx/core/text/e0$c;

    .line 16
    if-nez v0, :cond_0

    .line 18
    invoke-virtual {p0}, Landroidx/core/text/e0$d;->c()Z

    .line 21
    move-result p1

    .line 22
    return p1

    .line 23
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Landroidx/core/text/e0$d;->d(Ljava/lang/CharSequence;II)Z

    .line 26
    move-result p1

    .line 27
    return p1

    .line 28
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 30
    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    .line 33
    throw p1
.end method

.method public b([CII)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Ljava/nio/CharBuffer;->wrap([C)Ljava/nio/CharBuffer;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1, p2, p3}, Landroidx/core/text/e0$d;->a(Ljava/lang/CharSequence;II)Z

    .line 8
    move-result p1

    .line 9
    return p1
.end method

.method protected abstract c()Z
.end method
