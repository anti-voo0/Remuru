.class public final synthetic Landroidx/camera/camera2/internal/i0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/camera/camera2/internal/x0;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Landroidx/camera/core/impl/z2;

.field public final synthetic d:Landroidx/camera/core/impl/s3;

.field public final synthetic e:Landroidx/camera/core/impl/f3;

.field public final synthetic f:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/camera2/internal/x0;Ljava/lang/String;Landroidx/camera/core/impl/z2;Landroidx/camera/core/impl/s3;Landroidx/camera/core/impl/f3;Ljava/util/List;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/camera2/internal/i0;->a:Landroidx/camera/camera2/internal/x0;

    .line 6
    iput-object p2, p0, Landroidx/camera/camera2/internal/i0;->b:Ljava/lang/String;

    .line 8
    iput-object p3, p0, Landroidx/camera/camera2/internal/i0;->c:Landroidx/camera/core/impl/z2;

    .line 10
    iput-object p4, p0, Landroidx/camera/camera2/internal/i0;->d:Landroidx/camera/core/impl/s3;

    .line 12
    iput-object p5, p0, Landroidx/camera/camera2/internal/i0;->e:Landroidx/camera/core/impl/f3;

    .line 14
    iput-object p6, p0, Landroidx/camera/camera2/internal/i0;->f:Ljava/util/List;

    .line 16
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/camera2/internal/i0;->a:Landroidx/camera/camera2/internal/x0;

    .line 3
    iget-object v1, p0, Landroidx/camera/camera2/internal/i0;->b:Ljava/lang/String;

    .line 5
    iget-object v2, p0, Landroidx/camera/camera2/internal/i0;->c:Landroidx/camera/core/impl/z2;

    .line 7
    iget-object v3, p0, Landroidx/camera/camera2/internal/i0;->d:Landroidx/camera/core/impl/s3;

    .line 9
    iget-object v4, p0, Landroidx/camera/camera2/internal/i0;->e:Landroidx/camera/core/impl/f3;

    .line 11
    iget-object v5, p0, Landroidx/camera/camera2/internal/i0;->f:Ljava/util/List;

    .line 13
    invoke-static/range {v0 .. v5}, Landroidx/camera/camera2/internal/x0;->K(Landroidx/camera/camera2/internal/x0;Ljava/lang/String;Landroidx/camera/core/impl/z2;Landroidx/camera/core/impl/s3;Landroidx/camera/core/impl/f3;Ljava/util/List;)V

    .line 16
    return-void
.end method
