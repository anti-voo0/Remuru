.class public final synthetic Landroidx/media3/common/util/t1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/media3/common/util/x1;

.field public final synthetic b:Z

.field public final synthetic c:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/common/util/x1;ZZ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/common/util/t1;->a:Landroidx/media3/common/util/x1;

    .line 6
    iput-boolean p2, p0, Landroidx/media3/common/util/t1;->b:Z

    .line 8
    iput-boolean p3, p0, Landroidx/media3/common/util/t1;->c:Z

    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/util/t1;->a:Landroidx/media3/common/util/x1;

    .line 3
    iget-boolean v1, p0, Landroidx/media3/common/util/t1;->b:Z

    .line 5
    iget-boolean v2, p0, Landroidx/media3/common/util/t1;->c:Z

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/x1;->c(Landroidx/media3/common/util/x1;ZZ)V

    .line 10
    return-void
.end method
