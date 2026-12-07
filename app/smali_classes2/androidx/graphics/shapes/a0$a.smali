.class final Landroidx/graphics/shapes/a0$a;
.super Ljava/lang/Object;
.source "Shapes.android.kt"

# interfaces
.implements Landroidx/graphics/shapes/s;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/graphics/shapes/a0;->g(Landroidx/graphics/shapes/x;Landroid/graphics/Matrix;)Landroidx/graphics/shapes/x;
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
        "a",
        "(FF)J"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic a:[F

.field final synthetic b:Landroid/graphics/Matrix;


# direct methods
.method constructor <init>([FLandroid/graphics/Matrix;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/graphics/shapes/a0$a;->a:[F

    .line 3
    iput-object p2, p0, Landroidx/graphics/shapes/a0$a;->b:Landroid/graphics/Matrix;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public final a(FF)J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/graphics/shapes/a0$a;->a:[F

    .line 3
    const/4 v1, 0x0

    .line 4
    aput p1, v0, v1

    .line 6
    const/4 p1, 0x1

    .line 7
    aput p2, v0, p1

    .line 9
    iget-object p2, p0, Landroidx/graphics/shapes/a0$a;->b:Landroid/graphics/Matrix;

    .line 11
    invoke-virtual {p2, v0}, Landroid/graphics/Matrix;->mapPoints([F)V

    .line 14
    iget-object p2, p0, Landroidx/graphics/shapes/a0$a;->a:[F

    .line 16
    aget v0, p2, v1

    .line 18
    aget p1, p2, p1

    .line 20
    invoke-static {v0, p1}, Landroidx/collection/t;->d(FF)J

    .line 23
    move-result-wide p1

    .line 24
    return-wide p1
.end method
