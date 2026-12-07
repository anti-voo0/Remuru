.class public final Landroidx/compose/ui/graphics/y4;
.super Ljava/lang/Object;
.source "RenderEffect.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRenderEffect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderEffect.kt\nandroidx/compose/ui/graphics/RenderEffectKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,78:1\n30#2:79\n53#3,3:80\n*S KotlinDebug\n*F\n+ 1 RenderEffect.kt\nandroidx/compose/ui/graphics/RenderEffectKt\n*L\n71#1:79\n71#1:80,3\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a)\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0003H\u0007\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001a\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0008\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u000b\u0010\u000c\u00a8\u0006\r"
    }
    d2 = {
        "",
        "radiusX",
        "radiusY",
        "Landroidx/compose/ui/graphics/q5;",
        "edgeTreatment",
        "Landroidx/compose/ui/graphics/w1;",
        "a",
        "(FFI)Landroidx/compose/ui/graphics/w1;",
        "offsetX",
        "offsetY",
        "Landroidx/compose/ui/graphics/x3;",
        "c",
        "(FF)Landroidx/compose/ui/graphics/x3;",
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
        "SMAP\nRenderEffect.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RenderEffect.kt\nandroidx/compose/ui/graphics/RenderEffectKt\n+ 2 Offset.kt\nandroidx/compose/ui/geometry/OffsetKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n*L\n1#1,78:1\n30#2:79\n53#3,3:80\n*S KotlinDebug\n*F\n+ 1 RenderEffect.kt\nandroidx/compose/ui/graphics/RenderEffectKt\n*L\n71#1:79\n71#1:80,3\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(FFI)Landroidx/compose/ui/graphics/w1;
    .locals 6
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/w1;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v5, 0x0

    .line 5
    move v2, p0

    .line 6
    move v3, p1

    .line 7
    move v4, p2

    .line 8
    invoke-direct/range {v0 .. v5}, Landroidx/compose/ui/graphics/w1;-><init>(Landroidx/compose/ui/graphics/x4;FFILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 11
    return-object v0
.end method

.method public static b(FFIILjava/lang/Object;)Landroidx/compose/ui/graphics/w1;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p3, p3, 0x4

    .line 3
    if-eqz p3, :cond_0

    .line 5
    sget-object p2, Landroidx/compose/ui/graphics/q5;->b:Landroidx/compose/ui/graphics/q5$a;

    .line 7
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 10
    invoke-static {}, Landroidx/compose/ui/graphics/q5;->a()I

    .line 13
    move-result p2

    .line 14
    :cond_0
    invoke-static {p0, p1, p2}, Landroidx/compose/ui/graphics/y4;->a(FFI)Landroidx/compose/ui/graphics/w1;

    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method public static final c(FF)Landroidx/compose/ui/graphics/x3;
    .locals 5
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/ui/graphics/x3;

    .line 3
    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 6
    move-result p0

    .line 7
    int-to-long v1, p0

    .line 8
    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    .line 11
    move-result p0

    .line 12
    int-to-long p0, p0

    .line 13
    const/16 v3, 0x20

    .line 15
    shl-long/2addr v1, v3

    .line 16
    const-wide v3, 0xffffffffL

    .line 21
    and-long/2addr p0, v3

    .line 22
    or-long/2addr p0, v1

    .line 23
    const/4 v1, 0x0

    .line 24
    invoke-direct {v0, v1, p0, p1, v1}, Landroidx/compose/ui/graphics/x3;-><init>(Landroidx/compose/ui/graphics/x4;JLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 27
    return-object v0
.end method
