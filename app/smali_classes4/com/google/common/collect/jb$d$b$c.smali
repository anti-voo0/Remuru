.class Lcom/google/common/collect/jb$d$b$c;
.super Lcom/google/common/collect/c;
.source "TreeRangeMap.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/common/collect/jb$d$b;->b()Ljava/util/Iterator;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/common/collect/c<",
        "Ljava/util/Map$Entry<",
        "Lcom/google/common/collect/e9<",
        "TK;>;TV;>;>;"
    }
.end annotation


# instance fields
.field final synthetic c:Ljava/util/Iterator;

.field final synthetic d:Lcom/google/common/collect/jb$d$b;


# direct methods
.method constructor <init>(Lcom/google/common/collect/jb$d$b;Ljava/util/Iterator;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x8010,
            0x1010
        }
        names = {
            "this$2",
            "val$backingItr"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p2, p0, Lcom/google/common/collect/jb$d$b$c;->c:Ljava/util/Iterator;

    .line 3
    iput-object p1, p0, Lcom/google/common/collect/jb$d$b$c;->d:Lcom/google/common/collect/jb$d$b;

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
    invoke-virtual {p0}, Lcom/google/common/collect/jb$d$b$c;->d()Ljava/util/Map$Entry;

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
            "Lcom/google/common/collect/e9<",
            "TK;>;TV;>;"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation

    .prologue
    .line 1
    :cond_0
    iget-object v0, p0, Lcom/google/common/collect/jb$d$b$c;->c:Ljava/util/Iterator;

    .line 3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    move-result v0

    .line 7
    const/4 v1, 0x0

    .line 8
    if-eqz v0, :cond_2

    .line 10
    iget-object v0, p0, Lcom/google/common/collect/jb$d$b$c;->c:Ljava/util/Iterator;

    .line 12
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 15
    move-result-object v0

    .line 16
    check-cast v0, Lcom/google/common/collect/jb$c;

    .line 18
    invoke-virtual {v0}, Lcom/google/common/collect/jb$c;->g()Lcom/google/common/collect/t3;

    .line 21
    move-result-object v2

    .line 22
    iget-object v3, p0, Lcom/google/common/collect/jb$d$b$c;->d:Lcom/google/common/collect/jb$d$b;

    .line 24
    iget-object v3, v3, Lcom/google/common/collect/jb$d$b;->a:Lcom/google/common/collect/jb$d;

    .line 26
    invoke-static {v3}, Lcom/google/common/collect/jb$d;->b(Lcom/google/common/collect/jb$d;)Lcom/google/common/collect/e9;

    .line 29
    move-result-object v3

    .line 30
    iget-object v3, v3, Lcom/google/common/collect/e9;->b:Lcom/google/common/collect/t3;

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
    invoke-virtual {v0}, Lcom/google/common/collect/jb$c;->h()Lcom/google/common/collect/t3;

    .line 45
    move-result-object v1

    .line 46
    iget-object v2, p0, Lcom/google/common/collect/jb$d$b$c;->d:Lcom/google/common/collect/jb$d$b;

    .line 48
    iget-object v2, v2, Lcom/google/common/collect/jb$d$b;->a:Lcom/google/common/collect/jb$d;

    .line 50
    invoke-static {v2}, Lcom/google/common/collect/jb$d;->b(Lcom/google/common/collect/jb$d;)Lcom/google/common/collect/e9;

    .line 53
    move-result-object v2

    .line 54
    iget-object v2, v2, Lcom/google/common/collect/e9;->a:Lcom/google/common/collect/t3;

    .line 56
    invoke-virtual {v1, v2}, Lcom/google/common/collect/t3;->f(Lcom/google/common/collect/t3;)I

    .line 59
    move-result v1

    .line 60
    if-lez v1, :cond_0

    .line 62
    invoke-virtual {v0}, Lcom/google/common/collect/jb$c;->d()Lcom/google/common/collect/e9;

    .line 65
    move-result-object v1

    .line 66
    iget-object v2, p0, Lcom/google/common/collect/jb$d$b$c;->d:Lcom/google/common/collect/jb$d$b;

    .line 68
    iget-object v2, v2, Lcom/google/common/collect/jb$d$b;->a:Lcom/google/common/collect/jb$d;

    .line 70
    invoke-static {v2}, Lcom/google/common/collect/jb$d;->b(Lcom/google/common/collect/jb$d;)Lcom/google/common/collect/e9;

    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {v1, v2}, Lcom/google/common/collect/e9;->s(Lcom/google/common/collect/e9;)Lcom/google/common/collect/e9;

    .line 77
    move-result-object v1

    .line 78
    invoke-virtual {v0}, Lcom/google/common/collect/jb$c;->getValue()Ljava/lang/Object;

    .line 81
    move-result-object v0

    .line 82
    new-instance v2, Lcom/google/common/collect/h6;

    .line 84
    invoke-direct {v2, v1, v0}, Lcom/google/common/collect/h6;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 87
    return-object v2

    .line 88
    :cond_2
    invoke-virtual {p0}, Lcom/google/common/collect/c;->b()Ljava/lang/Object;

    .line 91
    return-object v1
.end method
