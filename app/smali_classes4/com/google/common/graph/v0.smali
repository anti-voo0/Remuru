.class public final synthetic Lcom/google/common/graph/v0;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Lcom/google/common/base/t;


# instance fields
.field public final synthetic a:Lcom/google/common/graph/i1;

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lcom/google/common/graph/i1;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/common/graph/v0;->a:Lcom/google/common/graph/i1;

    .line 6
    iput-object p2, p0, Lcom/google/common/graph/v0;->b:Ljava/lang/Object;

    .line 8
    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/graph/v0;->a:Lcom/google/common/graph/i1;

    .line 3
    iget-object v1, p0, Lcom/google/common/graph/v0;->b:Ljava/lang/Object;

    .line 5
    invoke-static {v0, v1, p1}, Lcom/google/common/graph/x0;->g0(Lcom/google/common/graph/i1;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
