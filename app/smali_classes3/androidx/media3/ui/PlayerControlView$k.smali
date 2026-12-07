.class final Landroidx/media3/ui/PlayerControlView$k;
.super Ljava/lang/Object;
.source "PlayerControlView.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/ui/PlayerControlView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "k"
.end annotation


# instance fields
.field public final a:Landroidx/media3/common/x4$a;

.field public final b:I

.field public final c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroidx/media3/common/x4;IILjava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p1}, Landroidx/media3/common/x4;->c()Lcom/google/common/collect/k6;

    .line 7
    move-result-object p1

    .line 8
    invoke-interface {p1, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Landroidx/media3/common/x4$a;

    .line 14
    iput-object p1, p0, Landroidx/media3/ui/PlayerControlView$k;->a:Landroidx/media3/common/x4$a;

    .line 16
    iput p3, p0, Landroidx/media3/ui/PlayerControlView$k;->b:I

    .line 18
    iput-object p4, p0, Landroidx/media3/ui/PlayerControlView$k;->c:Ljava/lang/String;

    .line 20
    return-void
.end method


# virtual methods
.method public a()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/ui/PlayerControlView$k;->a:Landroidx/media3/common/x4$a;

    .line 3
    iget v1, p0, Landroidx/media3/ui/PlayerControlView$k;->b:I

    .line 5
    invoke-virtual {v0, v1}, Landroidx/media3/common/x4$a;->l(I)Z

    .line 8
    move-result v0

    .line 9
    return v0
.end method
