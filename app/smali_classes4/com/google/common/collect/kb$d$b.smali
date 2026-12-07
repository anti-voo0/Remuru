.class Lcom/google/common/collect/kb$d$b;
.super Lcom/google/common/collect/c;
.source "TreeRangeSet.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/common/collect/kb$d;->b()Ljava/util/Iterator;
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
.field c:Lcom/google/common/collect/t3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/collect/t3<",
            "TC;>;"
        }
    .end annotation
.end field

.field final synthetic d:Lcom/google/common/collect/t3;

.field final synthetic e:Lcom/google/common/collect/b9;

.field final synthetic f:Lcom/google/common/collect/kb$d;


# direct methods
.method constructor <init>(Lcom/google/common/collect/kb$d;Lcom/google/common/collect/t3;Lcom/google/common/collect/b9;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010,
            0x1010
        }
        names = {
            "this$0",
            "val$firstComplementRangeUpperBound",
            "val$positiveItr"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p2, p0, Lcom/google/common/collect/kb$d$b;->d:Lcom/google/common/collect/t3;

    .line 3
    iput-object p3, p0, Lcom/google/common/collect/kb$d$b;->e:Lcom/google/common/collect/b9;

    .line 5
    iput-object p1, p0, Lcom/google/common/collect/kb$d$b;->f:Lcom/google/common/collect/kb$d;

    .line 7
    invoke-direct {p0}, Lcom/google/common/collect/c;-><init>()V

    .line 10
    iput-object p2, p0, Lcom/google/common/collect/kb$d$b;->c:Lcom/google/common/collect/t3;

    .line 12
    return-void
.end method


# virtual methods
.method protected bridge synthetic a()Ljava/lang/Object;
    .locals 1
    .annotation runtime Ltb/a;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/common/collect/kb$d$b;->d()Ljava/util/Map$Entry;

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
    iget-object v0, p0, Lcom/google/common/collect/kb$d$b;->c:Lcom/google/common/collect/t3;

    .line 3
    invoke-static {}, Lcom/google/common/collect/t3$d;->q()Lcom/google/common/collect/t3$d;

    .line 6
    move-result-object v1

    .line 7
    const/4 v2, 0x0

    .line 8
    if-ne v0, v1, :cond_0

    .line 10
    invoke-virtual {p0}, Lcom/google/common/collect/c;->b()Ljava/lang/Object;

    .line 13
    return-object v2

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/google/common/collect/kb$d$b;->e:Lcom/google/common/collect/b9;

    .line 16
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 19
    move-result v0

    .line 20
    if-eqz v0, :cond_1

    .line 22
    iget-object v0, p0, Lcom/google/common/collect/kb$d$b;->e:Lcom/google/common/collect/b9;

    .line 24
    invoke-interface {v0}, Lcom/google/common/collect/b9;->next()Ljava/lang/Object;

    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Lcom/google/common/collect/e9;

    .line 30
    iget-object v1, v0, Lcom/google/common/collect/e9;->b:Lcom/google/common/collect/t3;

    .line 32
    iget-object v3, p0, Lcom/google/common/collect/kb$d$b;->c:Lcom/google/common/collect/t3;

    .line 34
    invoke-static {v1, v3}, Lcom/google/common/collect/e9;->k(Lcom/google/common/collect/t3;Lcom/google/common/collect/t3;)Lcom/google/common/collect/e9;

    .line 37
    move-result-object v1

    .line 38
    iget-object v0, v0, Lcom/google/common/collect/e9;->a:Lcom/google/common/collect/t3;

    .line 40
    iput-object v0, p0, Lcom/google/common/collect/kb$d$b;->c:Lcom/google/common/collect/t3;

    .line 42
    iget-object v0, p0, Lcom/google/common/collect/kb$d$b;->f:Lcom/google/common/collect/kb$d;

    .line 44
    invoke-static {v0}, Lcom/google/common/collect/kb$d;->c(Lcom/google/common/collect/kb$d;)Lcom/google/common/collect/e9;

    .line 47
    move-result-object v0

    .line 48
    iget-object v0, v0, Lcom/google/common/collect/e9;->a:Lcom/google/common/collect/t3;

    .line 50
    iget-object v3, v1, Lcom/google/common/collect/e9;->a:Lcom/google/common/collect/t3;

    .line 52
    invoke-virtual {v0, v3}, Lcom/google/common/collect/t3;->k(Ljava/lang/Comparable;)Z

    .line 55
    move-result v0

    .line 56
    if-eqz v0, :cond_2

    .line 58
    iget-object v0, v1, Lcom/google/common/collect/e9;->a:Lcom/google/common/collect/t3;

    .line 60
    new-instance v2, Lcom/google/common/collect/h6;

    .line 62
    invoke-direct {v2, v0, v1}, Lcom/google/common/collect/h6;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 65
    return-object v2

    .line 66
    :cond_1
    iget-object v0, p0, Lcom/google/common/collect/kb$d$b;->f:Lcom/google/common/collect/kb$d;

    .line 68
    invoke-static {v0}, Lcom/google/common/collect/kb$d;->c(Lcom/google/common/collect/kb$d;)Lcom/google/common/collect/e9;

    .line 71
    move-result-object v0

    .line 72
    iget-object v0, v0, Lcom/google/common/collect/e9;->a:Lcom/google/common/collect/t3;

    .line 74
    invoke-static {}, Lcom/google/common/collect/t3$d;->q()Lcom/google/common/collect/t3$d;

    .line 77
    move-result-object v1

    .line 78
    invoke-virtual {v0, v1}, Lcom/google/common/collect/t3;->k(Ljava/lang/Comparable;)Z

    .line 81
    move-result v0

    .line 82
    if-eqz v0, :cond_2

    .line 84
    invoke-static {}, Lcom/google/common/collect/t3$d;->q()Lcom/google/common/collect/t3$d;

    .line 87
    move-result-object v0

    .line 88
    iget-object v1, p0, Lcom/google/common/collect/kb$d$b;->c:Lcom/google/common/collect/t3;

    .line 90
    invoke-static {v0, v1}, Lcom/google/common/collect/e9;->k(Lcom/google/common/collect/t3;Lcom/google/common/collect/t3;)Lcom/google/common/collect/e9;

    .line 93
    move-result-object v0

    .line 94
    invoke-static {}, Lcom/google/common/collect/t3$d;->q()Lcom/google/common/collect/t3$d;

    .line 97
    move-result-object v1

    .line 98
    iput-object v1, p0, Lcom/google/common/collect/kb$d$b;->c:Lcom/google/common/collect/t3;

    .line 100
    invoke-static {}, Lcom/google/common/collect/t3$d;->q()Lcom/google/common/collect/t3$d;

    .line 103
    move-result-object v1

    .line 104
    new-instance v2, Lcom/google/common/collect/h6;

    .line 106
    invoke-direct {v2, v1, v0}, Lcom/google/common/collect/h6;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 109
    return-object v2

    .line 110
    :cond_2
    invoke-virtual {p0}, Lcom/google/common/collect/c;->b()Ljava/lang/Object;

    .line 113
    return-object v2
.end method
