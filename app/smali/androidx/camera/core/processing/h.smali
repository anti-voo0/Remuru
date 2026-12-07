.class public final synthetic Landroidx/camera/core/processing/h;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/concurrent/futures/d$c;


# instance fields
.field public final synthetic a:Landroidx/camera/core/processing/s;

.field public final synthetic b:I

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/core/processing/s;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/core/processing/h;->a:Landroidx/camera/core/processing/s;

    .line 6
    iput p2, p0, Landroidx/camera/core/processing/h;->b:I

    .line 8
    iput p3, p0, Landroidx/camera/core/processing/h;->c:I

    .line 10
    return-void
.end method


# virtual methods
.method public final a(Landroidx/concurrent/futures/d$a;)Ljava/lang/Object;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/processing/h;->a:Landroidx/camera/core/processing/s;

    .line 3
    iget v1, p0, Landroidx/camera/core/processing/h;->b:I

    .line 5
    iget v2, p0, Landroidx/camera/core/processing/h;->c:I

    .line 7
    invoke-static {v0, v1, v2, p1}, Landroidx/camera/core/processing/s;->h(Landroidx/camera/core/processing/s;IILandroidx/concurrent/futures/d$a;)Ljava/lang/Object;

    .line 10
    const-string p1, "DefaultSurfaceProcessor#snapshot"

    .line 12
    return-object p1
.end method
