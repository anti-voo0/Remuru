.class public final synthetic Landroidx/media3/common/util/d;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroidx/media3/common/util/g;

.field public final synthetic b:Lcom/google/common/base/t;


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/common/util/g;Lcom/google/common/base/t;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/common/util/d;->a:Landroidx/media3/common/util/g;

    .line 6
    iput-object p2, p0, Landroidx/media3/common/util/d;->b:Lcom/google/common/base/t;

    .line 8
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/util/d;->a:Landroidx/media3/common/util/g;

    .line 3
    iget-object v1, p0, Landroidx/media3/common/util/d;->b:Lcom/google/common/base/t;

    .line 5
    invoke-static {v0, v1}, Landroidx/media3/common/util/g;->a(Landroidx/media3/common/util/g;Lcom/google/common/base/t;)V

    .line 8
    return-void
.end method
