.class public final synthetic Landroidx/media3/common/util/m1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lcom/google/common/util/concurrent/t1;

.field public final synthetic b:Lcom/google/common/util/concurrent/m2;

.field public final synthetic c:Lcom/google/common/util/concurrent/x;


# direct methods
.method public synthetic constructor <init>(Lcom/google/common/util/concurrent/t1;Lcom/google/common/util/concurrent/m2;Lcom/google/common/util/concurrent/x;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/common/util/m1;->a:Lcom/google/common/util/concurrent/t1;

    .line 6
    iput-object p2, p0, Landroidx/media3/common/util/m1;->b:Lcom/google/common/util/concurrent/m2;

    .line 8
    iput-object p3, p0, Landroidx/media3/common/util/m1;->c:Lcom/google/common/util/concurrent/x;

    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/util/m1;->a:Lcom/google/common/util/concurrent/t1;

    .line 3
    iget-object v1, p0, Landroidx/media3/common/util/m1;->b:Lcom/google/common/util/concurrent/m2;

    .line 5
    iget-object v2, p0, Landroidx/media3/common/util/m1;->c:Lcom/google/common/util/concurrent/x;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/r1;->c(Lcom/google/common/util/concurrent/t1;Lcom/google/common/util/concurrent/m2;Lcom/google/common/util/concurrent/x;)V

    .line 10
    return-void
.end method
