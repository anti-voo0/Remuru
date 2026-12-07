.class public final Landroidx/constraintlayout/compose/d1;
.super Ljava/lang/Object;
.source "MotionLayout.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0007\u0008\u0007\u0018\u00002\u00020\u0001B\t\u0008\u0000\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J0\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ0\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\r\u0010\u000cR\u0016\u0010\u000f\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\r\u0010\u000eR\u0016\u0010\u0010\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000e\u0082\u0002\u0007\n\u0005\u0008\u00a1\u001e0\u0001\u00a8\u0006\u0011"
    }
    d2 = {
        "Landroidx/constraintlayout/compose/d1;",
        "",
        "<init>",
        "()V",
        "Landroidx/compose/ui/unit/c;",
        "oldConstraints",
        "newConstraints",
        "",
        "skipCount",
        "threshold",
        "",
        "b",
        "(JJII)Z",
        "a",
        "I",
        "widthRateCount",
        "heightRateCount",
        "constraintlayout-compose_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final c:I = 0x8


# instance fields
.field private a:I

.field private b:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public final a(JJII)Z
    .locals 2

    .prologue
    .line 1
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->l(J)Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 8
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/c;->l(J)Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 14
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 17
    move-result p3

    .line 18
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->o(J)I

    .line 21
    move-result p1

    .line 22
    sub-int/2addr p3, p1

    .line 23
    invoke-static {p3}, Ljava/lang/Math;->abs(I)I

    .line 26
    move-result p1

    .line 27
    const/4 p2, 0x1

    .line 28
    if-lt p1, p6, :cond_0

    .line 30
    iput v1, p0, Landroidx/constraintlayout/compose/d1;->b:I

    .line 32
    return p2

    .line 33
    :cond_0
    if-eqz p1, :cond_2

    .line 35
    iget p1, p0, Landroidx/constraintlayout/compose/d1;->b:I

    .line 37
    add-int/2addr p1, p2

    .line 38
    iput p1, p0, Landroidx/constraintlayout/compose/d1;->b:I

    .line 40
    if-le p1, p5, :cond_2

    .line 42
    iput v1, p0, Landroidx/constraintlayout/compose/d1;->b:I

    .line 44
    return p2

    .line 45
    :cond_1
    iput v1, p0, Landroidx/constraintlayout/compose/d1;->b:I

    .line 47
    :cond_2
    return v1
.end method

.method public final b(JJII)Z
    .locals 2

    .prologue
    .line 1
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->n(J)Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_1

    .line 8
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/c;->n(J)Z

    .line 11
    move-result v0

    .line 12
    if-eqz v0, :cond_1

    .line 14
    invoke-static {p3, p4}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 17
    move-result p3

    .line 18
    invoke-static {p1, p2}, Landroidx/compose/ui/unit/c;->p(J)I

    .line 21
    move-result p1

    .line 22
    sub-int/2addr p3, p1

    .line 23
    invoke-static {p3}, Ljava/lang/Math;->abs(I)I

    .line 26
    move-result p1

    .line 27
    const/4 p2, 0x1

    .line 28
    if-lt p1, p6, :cond_0

    .line 30
    iput v1, p0, Landroidx/constraintlayout/compose/d1;->a:I

    .line 32
    return p2

    .line 33
    :cond_0
    if-eqz p1, :cond_2

    .line 35
    iget p1, p0, Landroidx/constraintlayout/compose/d1;->a:I

    .line 37
    add-int/2addr p1, p2

    .line 38
    iput p1, p0, Landroidx/constraintlayout/compose/d1;->a:I

    .line 40
    if-le p1, p5, :cond_2

    .line 42
    iput v1, p0, Landroidx/constraintlayout/compose/d1;->a:I

    .line 44
    return p2

    .line 45
    :cond_1
    iput v1, p0, Landroidx/constraintlayout/compose/d1;->a:I

    .line 47
    :cond_2
    return v1
.end method
