.class public final synthetic Landroidx/graphics/shapes/a;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/graphics/shapes/i;


# instance fields
.field public final synthetic a:Landroidx/graphics/shapes/d;

.field public final synthetic b:Landroidx/graphics/shapes/b;

.field public final synthetic c:F

.field public final synthetic d:F


# direct methods
.method public synthetic constructor <init>(Landroidx/graphics/shapes/d;Landroidx/graphics/shapes/b;FF)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/graphics/shapes/a;->a:Landroidx/graphics/shapes/d;

    .line 6
    iput-object p2, p0, Landroidx/graphics/shapes/a;->b:Landroidx/graphics/shapes/b;

    .line 8
    iput p3, p0, Landroidx/graphics/shapes/a;->c:F

    .line 10
    iput p4, p0, Landroidx/graphics/shapes/a;->d:F

    .line 12
    return-void
.end method


# virtual methods
.method public final a(F)F
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/graphics/shapes/a;->a:Landroidx/graphics/shapes/d;

    .line 3
    iget-object v1, p0, Landroidx/graphics/shapes/a;->b:Landroidx/graphics/shapes/b;

    .line 5
    iget v2, p0, Landroidx/graphics/shapes/a;->c:F

    .line 7
    iget v3, p0, Landroidx/graphics/shapes/a;->d:F

    .line 9
    invoke-static {v0, v1, v2, v3, p1}, Landroidx/graphics/shapes/b;->c(Landroidx/graphics/shapes/d;Landroidx/graphics/shapes/b;FFF)F

    .line 12
    move-result p1

    .line 13
    return p1
.end method
