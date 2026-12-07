.class Lcom/google/common/collect/kb$g$b;
.super Lcom/google/common/collect/c;
.source "TreeRangeSet.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/common/collect/kb$g;->b()Ljava/util/Iterator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/common/collect/c<",
        "Ljava/util/Map$Entry<",
        "Lcom/google/common/collect/t3<",
        "TC;>;",
        "Lcom/google/common/collect/e9<",
        "TC;>;>;>;"
    }
.end annotation


# instance fields
.field final synthetic c:Ljava/util/Iterator;

.field final synthetic d:Lcom/google/common/collect/kb$g;


# direct methods
.method constructor <init>(Lcom/google/common/collect/kb$g;Ljava/util/Iterator;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010
        }
        names = {
            "this$0",
            "val$completeRangeItr"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p2, p0, Lcom/google/common/collect/kb$g$b;->c:Ljava/util/Iterator;

    .line 3
    iput-object p1, p0, Lcom/google/common/collect/kb$g$b;->d:Lcom/google/common/collect/kb$g;

    .line 5
    invoke-direct {p0}, Lcom/google/common/collect/c;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method protected bridge synthetic a()Ljava/lang/Object;
    .locals 1
    .annotation runtime Ltb/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/common/collect/kb$g$b;->d()Ljava/util/Map$Entry;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method protected d()Ljava/util/Map$Entry;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map$Entry<",
            "Lcom/google/common/collect/t3<",
            "TC;>;",
            "Lcom/google/common/collect/e9<",
            "TC;>;>;"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/collect/kb$g$b;->c:Ljava/util/Iterator;

    .line 3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-nez v0, :cond_0

    .line 10
    invoke-virtual {p0}, Lcom/google/common/collect/c;->b()Ljava/lang/Object;

    .line 13
    return-object v1

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/google/common/collect/kb$g$b;->c:Ljava/util/Iterator;

    .line 16
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 19
    move-result-object v0

    .line 20
    check-cast v0, Lcom/google/common/collect/e9;

    .line 22
    iget-object v2, p0, Lcom/google/common/collect/kb$g$b;->d:Lcom/google/common/collect/kb$g;

    .line 24
    invoke-static {v2}, Lcom/google/common/collect/kb$g;->c(Lcom/google/common/collect/kb$g;)Lcom/google/common/collect/e9;

    .line 27
    move-result-object v2

    .line 28
    iget-object v2, v2, Lcom/google/common/collect/e9;->a:Lcom/google/common/collect/t3;

    .line 30
    iget-object v3, v0, Lcom/google/common/collect/e9;->b:Lcom/google/common/collect/t3;

    .line 32
    invoke-virtual {v2, v3}, Lcom/google/common/collect/t3;->f(Lcom/google/common/collect/t3;)I

    .line 35
    move-result v2

    .line 36
    if-ltz v2, :cond_1

    .line 38
    invoke-virtual {p0}, Lcom/google/common/collect/c;->b()Ljava/lang/Object;

    .line 41
    return-object v1

    .line 42
    :cond_1
    iget-object v2, p0, Lcom/google/common/collect/kb$g$b;->d:Lcom/google/common/collect/kb$g;

    .line 44
    invoke-static {v2}, Lcom/google/common/collect/kb$g;->c(Lcom/google/common/collect/kb$g;)Lcom/google/common/collect/e9;

    .line 47
    move-result-object v2

    .line 48
    invoke-virtual {v0, v2}, Lcom/google/common/collect/e9;->s(Lcom/google/common/collect/e9;)Lcom/google/common/collect/e9;

    .line 51
    move-result-object v0

    .line 52
    iget-object v2, p0, Lcom/google/common/collect/kb$g$b;->d:Lcom/google/common/collect/kb$g;

    .line 54
    invoke-static {v2}, Lcom/google/common/collect/kb$g;->d(Lcom/google/common/collect/kb$g;)Lcom/google/common/collect/e9;

    .line 57
    move-result-object v2

    .line 58
    iget-object v3, v0, Lcom/google/common/collect/e9;->a:Lcom/google/common/collect/t3;

    .line 60
    invoke-virtual {v2, v3}, Lcom/google/common/collect/e9;->i(Ljava/lang/Comparable;)Z

    .line 63
    move-result v2

    .line 64
    if-eqz v2, :cond_2

    .line 66
    iget-object v1, v0, Lcom/google/common/collect/e9;->a:Lcom/google/common/collect/t3;

    .line 68
    new-instance v2, Lcom/google/common/collect/h6;

    .line 70
    invoke-direct {v2, v1, v0}, Lcom/google/common/collect/h6;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 73
    return-object v2

    .line 74
    :cond_2
    invoke-virtual {p0}, Lcom/google/common/collect/c;->b()Ljava/lang/Object;

    .line 77
    return-object v1
.end method
