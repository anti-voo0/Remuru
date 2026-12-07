.class public final synthetic Landroidx/camera/core/j1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/concurrent/futures/d$c;


# instance fields
.field public final synthetic a:Landroidx/camera/core/k1;

.field public final synthetic b:Ljava/util/concurrent/Executor;

.field public final synthetic c:Landroidx/camera/core/c2;

.field public final synthetic d:Landroid/graphics/Matrix;

.field public final synthetic e:Landroidx/camera/core/c2;

.field public final synthetic f:Landroid/graphics/Rect;

.field public final synthetic g:Landroidx/camera/core/h1$a;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/core/k1;Ljava/util/concurrent/Executor;Landroidx/camera/core/c2;Landroid/graphics/Matrix;Landroidx/camera/core/c2;Landroid/graphics/Rect;Landroidx/camera/core/h1$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/core/j1;->a:Landroidx/camera/core/k1;

    .line 6
    iput-object p2, p0, Landroidx/camera/core/j1;->b:Ljava/util/concurrent/Executor;

    .line 8
    iput-object p3, p0, Landroidx/camera/core/j1;->c:Landroidx/camera/core/c2;

    .line 10
    iput-object p4, p0, Landroidx/camera/core/j1;->d:Landroid/graphics/Matrix;

    .line 12
    iput-object p5, p0, Landroidx/camera/core/j1;->e:Landroidx/camera/core/c2;

    .line 14
    iput-object p6, p0, Landroidx/camera/core/j1;->f:Landroid/graphics/Rect;

    .line 16
    iput-object p7, p0, Landroidx/camera/core/j1;->g:Landroidx/camera/core/h1$a;

    .line 18
    return-void
.end method


# virtual methods
.method public final a(Landroidx/concurrent/futures/d$a;)Ljava/lang/Object;
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/j1;->a:Landroidx/camera/core/k1;

    .line 3
    iget-object v1, p0, Landroidx/camera/core/j1;->b:Ljava/util/concurrent/Executor;

    .line 5
    iget-object v2, p0, Landroidx/camera/core/j1;->c:Landroidx/camera/core/c2;

    .line 7
    iget-object v3, p0, Landroidx/camera/core/j1;->d:Landroid/graphics/Matrix;

    .line 9
    iget-object v4, p0, Landroidx/camera/core/j1;->e:Landroidx/camera/core/c2;

    .line 11
    iget-object v5, p0, Landroidx/camera/core/j1;->f:Landroid/graphics/Rect;

    .line 13
    iget-object v6, p0, Landroidx/camera/core/j1;->g:Landroidx/camera/core/h1$a;

    .line 15
    move-object v7, p1

    .line 16
    invoke-static/range {v0 .. v7}, Landroidx/camera/core/k1;->c(Landroidx/camera/core/k1;Ljava/util/concurrent/Executor;Landroidx/camera/core/c2;Landroid/graphics/Matrix;Landroidx/camera/core/c2;Landroid/graphics/Rect;Landroidx/camera/core/h1$a;Landroidx/concurrent/futures/d$a;)Ljava/lang/Object;

    .line 19
    const-string p1, "analyzeImage"

    .line 21
    return-object p1
.end method
