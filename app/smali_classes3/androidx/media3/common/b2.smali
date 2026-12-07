.class public final synthetic Landroidx/media3/common/b2;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/google/common/base/s0;


# instance fields
.field public final synthetic a:Landroidx/media3/common/g4$h;

.field public final synthetic b:Z


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/common/g4$h;Z)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/common/b2;->a:Landroidx/media3/common/g4$h;

    .line 6
    iput-boolean p2, p0, Landroidx/media3/common/b2;->b:Z

    .line 8
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/b2;->a:Landroidx/media3/common/g4$h;

    .line 3
    iget-boolean v1, p0, Landroidx/media3/common/b2;->b:Z

    .line 5
    invoke-static {v0, v1}, Landroidx/media3/common/g4;->Q3(Landroidx/media3/common/g4$h;Z)Landroidx/media3/common/g4$h;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
