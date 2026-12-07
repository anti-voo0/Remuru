.class public final synthetic Lcom/google/common/collect/v1;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Ljava/util/function/BiConsumer;


# instance fields
.field public final synthetic a:Ljava/util/function/Function;

.field public final synthetic b:Ljava/util/function/Function;


# direct methods
.method public synthetic constructor <init>(Ljava/util/function/Function;Ljava/util/function/Function;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/common/collect/v1;->a:Ljava/util/function/Function;

    .line 6
    iput-object p2, p0, Lcom/google/common/collect/v1;->b:Ljava/util/function/Function;

    .line 8
    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/collect/v1;->a:Ljava/util/function/Function;

    .line 3
    iget-object v1, p0, Lcom/google/common/collect/v1;->b:Ljava/util/function/Function;

    .line 5
    check-cast p1, Lcom/google/common/collect/m6$b;

    .line 7
    invoke-static {v0, v1, p1, p2}, Lcom/google/common/collect/y2;->w(Ljava/util/function/Function;Ljava/util/function/Function;Lcom/google/common/collect/m6$b;Ljava/lang/Object;)V

    .line 10
    return-void
.end method
