.class public final Landroidx/compose/foundation/shape/o$a;
.super Ljava/lang/Object;
.source "RoundedCornerShape.kt"

# interfaces
.implements Landroidx/compose/foundation/shape/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/foundation/shape/o;->l(Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;F)Landroidx/compose/foundation/shape/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "androidx/compose/foundation/shape/o$a",
        "Landroidx/compose/foundation/shape/f;",
        "Lo0/n;",
        "shapeSize",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "",
        "a",
        "(JLandroidx/compose/ui/unit/e;)F",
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


# instance fields
.field final synthetic a:Landroidx/compose/foundation/shape/f;

.field final synthetic b:Landroidx/compose/foundation/shape/f;

.field final synthetic c:F


# direct methods
.method constructor <init>(Landroidx/compose/foundation/shape/f;Landroidx/compose/foundation/shape/f;F)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/shape/o$a;->a:Landroidx/compose/foundation/shape/f;

    .line 3
    iput-object p2, p0, Landroidx/compose/foundation/shape/o$a;->b:Landroidx/compose/foundation/shape/f;

    .line 5
    iput p3, p0, Landroidx/compose/foundation/shape/o$a;->c:F

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public a(JLandroidx/compose/ui/unit/e;)F
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/shape/o$a;->a:Landroidx/compose/foundation/shape/f;

    .line 3
    invoke-interface {v0, p1, p2, p3}, Landroidx/compose/foundation/shape/f;->a(JLandroidx/compose/ui/unit/e;)F

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Landroidx/compose/foundation/shape/o$a;->b:Landroidx/compose/foundation/shape/f;

    .line 9
    invoke-interface {v1, p1, p2, p3}, Landroidx/compose/foundation/shape/f;->a(JLandroidx/compose/ui/unit/e;)F

    .line 12
    move-result p1

    .line 13
    iget p2, p0, Landroidx/compose/foundation/shape/o$a;->c:F

    .line 15
    invoke-static {v0, p1, p2}, Landroidx/compose/ui/util/f;->r(FFF)F

    .line 18
    move-result p1

    .line 19
    return p1
.end method
