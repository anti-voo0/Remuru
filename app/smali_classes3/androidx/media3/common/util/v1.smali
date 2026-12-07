.class public final synthetic Landroidx/media3/common/util/v1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/media3/common/util/x1;

.field public final synthetic b:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final synthetic c:Z

.field public final synthetic d:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/common/util/x1;Ljava/util/concurrent/atomic/AtomicBoolean;ZZ)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/common/util/v1;->a:Landroidx/media3/common/util/x1;

    .line 6
    iput-object p2, p0, Landroidx/media3/common/util/v1;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 8
    iput-boolean p3, p0, Landroidx/media3/common/util/v1;->c:Z

    .line 10
    iput-boolean p4, p0, Landroidx/media3/common/util/v1;->d:Z

    .line 12
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/util/v1;->a:Landroidx/media3/common/util/x1;

    .line 3
    iget-object v1, p0, Landroidx/media3/common/util/v1;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    .line 5
    iget-boolean v2, p0, Landroidx/media3/common/util/v1;->c:Z

    .line 7
    iget-boolean v3, p0, Landroidx/media3/common/util/v1;->d:Z

    .line 9
    invoke-static {v0, v1, v2, v3}, Landroidx/media3/common/util/x1;->a(Landroidx/media3/common/util/x1;Ljava/util/concurrent/atomic/AtomicBoolean;ZZ)V

    .line 12
    return-void
.end method
