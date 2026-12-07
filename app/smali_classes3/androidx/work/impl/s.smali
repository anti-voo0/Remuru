.class public final synthetic Landroidx/work/impl/s;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/work/impl/t;

.field public final synthetic b:Lcom/google/common/util/concurrent/t1;

.field public final synthetic c:Landroidx/work/impl/k1;


# direct methods
.method public synthetic constructor <init>(Landroidx/work/impl/t;Lcom/google/common/util/concurrent/t1;Landroidx/work/impl/k1;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/work/impl/s;->a:Landroidx/work/impl/t;

    .line 6
    iput-object p2, p0, Landroidx/work/impl/s;->b:Lcom/google/common/util/concurrent/t1;

    .line 8
    iput-object p3, p0, Landroidx/work/impl/s;->c:Landroidx/work/impl/k1;

    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/work/impl/s;->a:Landroidx/work/impl/t;

    .line 3
    iget-object v1, p0, Landroidx/work/impl/s;->b:Lcom/google/common/util/concurrent/t1;

    .line 5
    iget-object v2, p0, Landroidx/work/impl/s;->c:Landroidx/work/impl/k1;

    .line 7
    invoke-static {v0, v1, v2}, Landroidx/work/impl/t;->d(Landroidx/work/impl/t;Lcom/google/common/util/concurrent/t1;Landroidx/work/impl/k1;)V

    .line 10
    return-void
.end method
