.class public final synthetic Landroidx/media3/common/p3;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/google/common/base/s0;


# instance fields
.field public final synthetic a:Landroidx/media3/common/g4;

.field public final synthetic b:Landroidx/media3/common/g4$h;

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Landroidx/media3/common/g4;Landroidx/media3/common/g4$h;III)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/common/p3;->a:Landroidx/media3/common/g4;

    .line 6
    iput-object p2, p0, Landroidx/media3/common/p3;->b:Landroidx/media3/common/g4$h;

    .line 8
    iput p3, p0, Landroidx/media3/common/p3;->c:I

    .line 10
    iput p4, p0, Landroidx/media3/common/p3;->d:I

    .line 12
    iput p5, p0, Landroidx/media3/common/p3;->e:I

    .line 14
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/common/p3;->a:Landroidx/media3/common/g4;

    .line 3
    iget-object v1, p0, Landroidx/media3/common/p3;->b:Landroidx/media3/common/g4$h;

    .line 5
    iget v2, p0, Landroidx/media3/common/p3;->c:I

    .line 7
    iget v3, p0, Landroidx/media3/common/p3;->d:I

    .line 9
    iget v4, p0, Landroidx/media3/common/p3;->e:I

    .line 11
    invoke-static {v0, v1, v2, v3, v4}, Landroidx/media3/common/g4;->z3(Landroidx/media3/common/g4;Landroidx/media3/common/g4$h;III)Landroidx/media3/common/g4$h;

    .line 14
    move-result-object v0

    .line 15
    return-object v0
.end method
