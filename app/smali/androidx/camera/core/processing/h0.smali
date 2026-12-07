.class public final synthetic Landroidx/camera/core/processing/h0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/camera/core/processing/n0;

.field public final synthetic b:I

.field public final synthetic c:I


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/core/processing/n0;II)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/core/processing/h0;->a:Landroidx/camera/core/processing/n0;

    .line 6
    iput p2, p0, Landroidx/camera/core/processing/h0;->b:I

    .line 8
    iput p3, p0, Landroidx/camera/core/processing/h0;->c:I

    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/processing/h0;->a:Landroidx/camera/core/processing/n0;

    .line 3
    iget v1, p0, Landroidx/camera/core/processing/h0;->b:I

    .line 5
    iget v2, p0, Landroidx/camera/core/processing/h0;->c:I

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/camera/core/processing/n0;->c(Landroidx/camera/core/processing/n0;II)V

    .line 10
    return-void
.end method
