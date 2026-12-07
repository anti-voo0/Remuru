.class public interface abstract Landroidx/compose/foundation/gestures/u5;
.super Ljava/lang/Object;
.source "TransformableState.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/gestures/u5$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0006\u0008f\u0018\u00002\u00020\u0001J-\u0010\u0008\u001a\u00020\u00072\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u0008\u0010\tJ7\u0010\u000b\u001a\u00020\u00072\u0008\u0008\u0002\u0010\n\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00f8\u0001\u0000\u0082\u0002\u0006\n\u0004\u0008!0\u0001\u00a8\u0006\r\u00c0\u0006\u0003"
    }
    d2 = {
        "Landroidx/compose/foundation/gestures/u5;",
        "",
        "",
        "zoomChange",
        "Lo0/g;",
        "panChange",
        "rotationChange",
        "",
        "a",
        "(FJF)V",
        "centroid",
        "b",
        "(JFJF)V",
        "foundation"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static c(Landroidx/compose/foundation/gestures/u5;FJFILjava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    if-nez p6, :cond_3

    .line 3
    and-int/lit8 p6, p5, 0x1

    .line 5
    if-eqz p6, :cond_0

    .line 7
    const/high16 p1, 0x3f800000    # 1.0f

    .line 9
    :cond_0
    and-int/lit8 p6, p5, 0x2

    .line 11
    if-eqz p6, :cond_1

    .line 13
    sget-object p2, Lo0/g;->b:Lo0/g$a;

    .line 15
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    invoke-static {}, Lo0/g;->c()J

    .line 21
    move-result-wide p2

    .line 22
    :cond_1
    and-int/lit8 p5, p5, 0x4

    .line 24
    if-eqz p5, :cond_2

    .line 26
    const/4 p4, 0x0

    .line 27
    :cond_2
    invoke-interface {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/gestures/u5;->a(FJF)V

    .line 30
    return-void

    .line 31
    :cond_3
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 33
    const-string p1, "Super calls with default arguments not supported in this target, function: transformBy-d-4ec7I"

    .line 35
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 38
    throw p0
.end method

.method public static d(Landroidx/compose/foundation/gestures/u5;JFJFILjava/lang/Object;)V
    .locals 7

    .prologue
    .line 1
    if-nez p8, :cond_4

    .line 3
    and-int/lit8 p8, p7, 0x1

    .line 5
    if-eqz p8, :cond_0

    .line 7
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 12
    invoke-static {}, Lo0/g;->b()J

    .line 15
    move-result-wide p1

    .line 16
    :cond_0
    move-wide v1, p1

    .line 17
    and-int/lit8 p1, p7, 0x2

    .line 19
    if-eqz p1, :cond_1

    .line 21
    const/high16 p3, 0x3f800000    # 1.0f

    .line 23
    :cond_1
    move v3, p3

    .line 24
    and-int/lit8 p1, p7, 0x4

    .line 26
    if-eqz p1, :cond_2

    .line 28
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 30
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 33
    invoke-static {}, Lo0/g;->c()J

    .line 36
    move-result-wide p4

    .line 37
    :cond_2
    move-wide v4, p4

    .line 38
    and-int/lit8 p1, p7, 0x8

    .line 40
    if-eqz p1, :cond_3

    .line 42
    const/4 p6, 0x0

    .line 43
    :cond_3
    move-object v0, p0

    .line 44
    move v6, p6

    .line 45
    invoke-interface/range {v0 .. v6}, Landroidx/compose/foundation/gestures/u5;->b(JFJF)V

    .line 48
    return-void

    .line 49
    :cond_4
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 51
    const-string p1, "Super calls with default arguments not supported in this target, function: transformByWithCentroid-IEwrmTk"

    .line 53
    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 56
    throw p0
.end method

.method public static e(Landroidx/compose/foundation/gestures/u5;JFJF)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p3, p4, p5, p6}, Landroidx/compose/foundation/gestures/u5;->a(FJF)V

    .line 4
    return-void
.end method


# virtual methods
.method public abstract a(FJF)V
.end method

.method public b(JFJF)V
    .locals 0

    .prologue
    .line 1
    invoke-interface {p0, p3, p4, p5, p6}, Landroidx/compose/foundation/gestures/u5;->a(FJF)V

    .line 4
    return-void
.end method
