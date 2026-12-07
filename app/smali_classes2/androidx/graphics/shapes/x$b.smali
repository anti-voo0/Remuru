.class final Landroidx/graphics/shapes/x$b;
.super Ljava/lang/Object;
.source "RoundedPolygon.kt"

# interfaces
.implements Landroidx/graphics/shapes/s;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/graphics/shapes/x;->k()Landroidx/graphics/shapes/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0014\n\u0002\u0010\u0007\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u00060\u0003j\u0002`\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "",
        "x",
        "y",
        "Landroidx/collection/t;",
        "Landroidx/graphics/shapes/TransformResult;",
        "<anonymous>",
        "(FF)Landroidx/collection/t;"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic a:F

.field final synthetic b:F

.field final synthetic c:F


# direct methods
.method constructor <init>(FFF)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/graphics/shapes/x$b;->a:F

    .line 3
    iput p2, p0, Landroidx/graphics/shapes/x$b;->b:F

    .line 5
    iput p3, p0, Landroidx/graphics/shapes/x$b;->c:F

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public final a(FF)J
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Landroidx/graphics/shapes/x$b;->a:F

    .line 3
    add-float/2addr p1, v0

    .line 4
    iget v0, p0, Landroidx/graphics/shapes/x$b;->b:F

    .line 6
    div-float/2addr p1, v0

    .line 7
    iget v1, p0, Landroidx/graphics/shapes/x$b;->c:F

    .line 9
    add-float/2addr p2, v1

    .line 10
    div-float/2addr p2, v0

    .line 11
    invoke-static {p1, p2}, Landroidx/collection/t;->d(FF)J

    .line 14
    move-result-wide p1

    .line 15
    return-wide p1
.end method
