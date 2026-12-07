.class public final synthetic Landroidx/camera/core/i1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/camera/core/k1;

.field public final synthetic b:Landroidx/camera/core/c2;

.field public final synthetic c:Landroid/graphics/Matrix;

.field public final synthetic d:Landroidx/camera/core/c2;

.field public final synthetic e:Landroid/graphics/Rect;

.field public final synthetic f:Landroidx/camera/core/h1$a;

.field public final synthetic g:Landroidx/concurrent/futures/d$a;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/core/k1;Landroidx/camera/core/c2;Landroid/graphics/Matrix;Landroidx/camera/core/c2;Landroid/graphics/Rect;Landroidx/camera/core/h1$a;Landroidx/concurrent/futures/d$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/core/i1;->a:Landroidx/camera/core/k1;

    .line 6
    iput-object p2, p0, Landroidx/camera/core/i1;->b:Landroidx/camera/core/c2;

    .line 8
    iput-object p3, p0, Landroidx/camera/core/i1;->c:Landroid/graphics/Matrix;

    .line 10
    iput-object p4, p0, Landroidx/camera/core/i1;->d:Landroidx/camera/core/c2;

    .line 12
    iput-object p5, p0, Landroidx/camera/core/i1;->e:Landroid/graphics/Rect;

    .line 14
    iput-object p6, p0, Landroidx/camera/core/i1;->f:Landroidx/camera/core/h1$a;

    .line 16
    iput-object p7, p0, Landroidx/camera/core/i1;->g:Landroidx/concurrent/futures/d$a;

    .line 18
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/i1;->a:Landroidx/camera/core/k1;

    .line 3
    iget-object v1, p0, Landroidx/camera/core/i1;->b:Landroidx/camera/core/c2;

    .line 5
    iget-object v2, p0, Landroidx/camera/core/i1;->c:Landroid/graphics/Matrix;

    .line 7
    iget-object v3, p0, Landroidx/camera/core/i1;->d:Landroidx/camera/core/c2;

    .line 9
    iget-object v4, p0, Landroidx/camera/core/i1;->e:Landroid/graphics/Rect;

    .line 11
    iget-object v5, p0, Landroidx/camera/core/i1;->f:Landroidx/camera/core/h1$a;

    .line 13
    iget-object v6, p0, Landroidx/camera/core/i1;->g:Landroidx/concurrent/futures/d$a;

    .line 15
    invoke-static/range {v0 .. v6}, Landroidx/camera/core/k1;->b(Landroidx/camera/core/k1;Landroidx/camera/core/c2;Landroid/graphics/Matrix;Landroidx/camera/core/c2;Landroid/graphics/Rect;Landroidx/camera/core/h1$a;Landroidx/concurrent/futures/d$a;)V

    .line 18
    return-void
.end method
