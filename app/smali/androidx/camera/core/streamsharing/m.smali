.class public final synthetic Landroidx/camera/core/streamsharing/m;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroidx/camera/core/impl/utils/futures/a;


# instance fields
.field public final synthetic a:Landroidx/camera/core/streamsharing/o;

.field public final synthetic b:Ljava/util/List;


# direct methods
.method public synthetic constructor <init>(Landroidx/camera/core/streamsharing/o;Ljava/util/List;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/camera/core/streamsharing/m;->a:Landroidx/camera/core/streamsharing/o;

    .line 6
    iput-object p2, p0, Landroidx/camera/core/streamsharing/m;->b:Ljava/util/List;

    .line 8
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Lcom/google/common/util/concurrent/t1;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/camera/core/streamsharing/m;->a:Landroidx/camera/core/streamsharing/o;

    .line 3
    iget-object v1, p0, Landroidx/camera/core/streamsharing/m;->b:Ljava/util/List;

    .line 5
    check-cast p1, Ljava/lang/Void;

    .line 7
    invoke-static {v0, v1, p1}, Landroidx/camera/core/streamsharing/o;->w(Landroidx/camera/core/streamsharing/o;Ljava/util/List;Ljava/lang/Void;)Lcom/google/common/util/concurrent/t1;

    .line 10
    move-result-object p1

    .line 11
    return-object p1
.end method
