.class public final Landroidx/media3/container/h$k;
.super Ljava/lang/Object;
.source "NalUnitUtil.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/container/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "k"
.end annotation


# instance fields
.field public final a:Landroidx/media3/container/h$b;

.field public final b:Lcom/google/common/collect/k6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/k6<",
            "Landroidx/media3/container/h$a;",
            ">;"
        }
    .end annotation
.end field

.field public final c:Landroidx/media3/container/h$d;

.field public final d:Landroidx/media3/container/h$f;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public final e:Landroidx/media3/container/h$j;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroidx/media3/container/h$b;Ljava/util/List;Landroidx/media3/container/h$d;Landroidx/media3/container/h$f;Landroidx/media3/container/h$j;)V
    .locals 0
    .param p2    # Ljava/util/List;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p4    # Landroidx/media3/container/h$f;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p5    # Landroidx/media3/container/h$j;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/media3/container/h$b;",
            "Ljava/util/List<",
            "Landroidx/media3/container/h$a;",
            ">;",
            "Landroidx/media3/container/h$d;",
            "Landroidx/media3/container/h$f;",
            "Landroidx/media3/container/h$j;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/media3/container/h$k;->a:Landroidx/media3/container/h$b;

    .line 6
    if-eqz p2, :cond_0

    .line 8
    invoke-static {p2}, Lcom/google/common/collect/k6;->z(Ljava/util/Collection;)Lcom/google/common/collect/k6;

    .line 11
    move-result-object p1

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    invoke-static {}, Lcom/google/common/collect/k6;->I()Lcom/google/common/collect/k6;

    .line 16
    move-result-object p1

    .line 17
    :goto_0
    iput-object p1, p0, Landroidx/media3/container/h$k;->b:Lcom/google/common/collect/k6;

    .line 19
    iput-object p3, p0, Landroidx/media3/container/h$k;->c:Landroidx/media3/container/h$d;

    .line 21
    iput-object p4, p0, Landroidx/media3/container/h$k;->d:Landroidx/media3/container/h$f;

    .line 23
    iput-object p5, p0, Landroidx/media3/container/h$k;->e:Landroidx/media3/container/h$j;

    .line 25
    return-void
.end method
