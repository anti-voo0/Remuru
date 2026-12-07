.class public final Landroidx/compose/ui/graphics/painter/b;
.super Ljava/lang/Object;
.source "BitmapPainter.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBitmapPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BitmapPainter.kt\nandroidx/compose/ui/graphics/painter/BitmapPainterKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,155:1\n1#2:156\n30#3:157\n80#4:158\n*S KotlinDebug\n*F\n+ 1 BitmapPainter.kt\nandroidx/compose/ui/graphics/painter/BitmapPainterKt\n*L\n49#1:157\n49#1:158\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a3\u0010\t\u001a\u00020\u00082\u0006\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\n\u00a8\u0006\u000b"
    }
    d2 = {
        "Landroidx/compose/ui/graphics/l3;",
        "image",
        "Landroidx/compose/ui/unit/r;",
        "srcOffset",
        "Landroidx/compose/ui/unit/v;",
        "srcSize",
        "Landroidx/compose/ui/graphics/c3;",
        "filterQuality",
        "Landroidx/compose/ui/graphics/painter/a;",
        "a",
        "(Landroidx/compose/ui/graphics/l3;JJI)Landroidx/compose/ui/graphics/painter/a;",
        "ui-graphics"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nBitmapPainter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BitmapPainter.kt\nandroidx/compose/ui/graphics/painter/BitmapPainterKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 IntSize.kt\nandroidx/compose/ui/unit/IntSizeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,155:1\n1#2:156\n30#3:157\n80#4:158\n*S KotlinDebug\n*F\n+ 1 BitmapPainter.kt\nandroidx/compose/ui/graphics/painter/BitmapPainterKt\n*L\n49#1:157\n49#1:158\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/compose/ui/graphics/l3;JJI)Landroidx/compose/ui/graphics/painter/a;
    .locals 7
    .param p0    # Landroidx/compose/ui/graphics/l3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/painter/a;

    .line 3
    const/4 v6, 0x0

    .line 4
    move-object v1, p0

    .line 5
    move-wide v2, p1

    .line 6
    move-wide v4, p3

    .line 7
    invoke-direct/range {v0 .. v6}, Landroidx/compose/ui/graphics/painter/a;-><init>(Landroidx/compose/ui/graphics/l3;JJLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 10
    invoke-virtual {v0, p5}, Landroidx/compose/ui/graphics/painter/a;->n(I)V

    .line 13
    return-object v0
.end method

.method public static b(Landroidx/compose/ui/graphics/l3;JJIILjava/lang/Object;)Landroidx/compose/ui/graphics/painter/a;
    .locals 6

    .prologue
    .line 1
    and-int/lit8 p7, p6, 0x2

    .line 3
    if-eqz p7, :cond_0

    .line 5
    sget-object p1, Landroidx/compose/ui/unit/r;->b:Landroidx/compose/ui/unit/r$a;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/unit/r;->b()J

    .line 13
    move-result-wide p1

    .line 14
    :cond_0
    move-wide v1, p1

    .line 15
    and-int/lit8 p1, p6, 0x4

    .line 17
    if-eqz p1, :cond_1

    .line 19
    invoke-interface {p0}, Landroidx/compose/ui/graphics/l3;->getWidth()I

    .line 22
    move-result p1

    .line 23
    invoke-interface {p0}, Landroidx/compose/ui/graphics/l3;->getHeight()I

    .line 26
    move-result p2

    .line 27
    int-to-long p3, p1

    .line 28
    const/16 p1, 0x20

    .line 30
    shl-long/2addr p3, p1

    .line 31
    int-to-long p1, p2

    .line 32
    const-wide v3, 0xffffffffL

    .line 37
    and-long/2addr p1, v3

    .line 38
    or-long/2addr p3, p1

    .line 39
    :cond_1
    move-wide v3, p3

    .line 40
    and-int/lit8 p1, p6, 0x8

    .line 42
    if-eqz p1, :cond_2

    .line 44
    sget-object p1, Landroidx/compose/ui/graphics/c3;->b:Landroidx/compose/ui/graphics/c3$a;

    .line 46
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 49
    invoke-static {}, Landroidx/compose/ui/graphics/c3;->b()I

    .line 52
    move-result p5

    .line 53
    :cond_2
    move-object v0, p0

    .line 54
    move v5, p5

    .line 55
    invoke-static/range {v0 .. v5}, Landroidx/compose/ui/graphics/painter/b;->a(Landroidx/compose/ui/graphics/l3;JJI)Landroidx/compose/ui/graphics/painter/a;

    .line 58
    move-result-object p0

    .line 59
    return-object p0
.end method
