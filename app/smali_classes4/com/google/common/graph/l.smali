.class public final synthetic Lcom/google/common/graph/l;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/google/common/base/s0;


# instance fields
.field public final synthetic a:Lcom/google/common/graph/t;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/google/common/graph/t;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/common/graph/l;->a:Lcom/google/common/graph/t;

    .line 6
    iput-object p2, p0, Lcom/google/common/graph/l;->b:Ljava/lang/Object;

    .line 8
    return-void
.end method


# virtual methods
.method public final get()Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/graph/l;->a:Lcom/google/common/graph/t;

    .line 3
    iget-object v1, p0, Lcom/google/common/graph/l;->b:Ljava/lang/Object;

    .line 5
    invoke-static {v0, v1}, Lcom/google/common/graph/t;->N(Lcom/google/common/graph/t;Ljava/lang/Object;)Ljava/lang/Boolean;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method
