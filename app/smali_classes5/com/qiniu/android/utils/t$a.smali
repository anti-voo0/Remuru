.class Lcom/qiniu/android/utils/t$a;
.super Ljava/lang/Object;
.source "SingleFlight.java"

# interfaces
.implements Lcom/qiniu/android/utils/t$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/qiniu/android/utils/t;->b(Ljava/lang/String;Lcom/qiniu/android/utils/t$b;Lcom/qiniu/android/utils/t$c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/qiniu/android/utils/t$c<",
        "TT;>;"
    }
.end annotation


# instance fields
.field final synthetic a:Lcom/qiniu/android/utils/t$d;

.field final synthetic b:Ljava/lang/String;

.field final synthetic c:Lcom/qiniu/android/utils/t;


# direct methods
.method constructor <init>(Lcom/qiniu/android/utils/t;Lcom/qiniu/android/utils/t$d;Ljava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/qiniu/android/utils/t$a;->c:Lcom/qiniu/android/utils/t;

    .line 3
    iput-object p2, p0, Lcom/qiniu/android/utils/t$a;->a:Lcom/qiniu/android/utils/t$d;

    .line 5
    iput-object p3, p0, Lcom/qiniu/android/utils/t$a;->b:Ljava/lang/String;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public h(Ljava/lang/Object;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/utils/t$a;->a:Lcom/qiniu/android/utils/t$d;

    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object v1, p0, Lcom/qiniu/android/utils/t$a;->a:Lcom/qiniu/android/utils/t$d;

    .line 6
    invoke-static {v1}, Lcom/qiniu/android/utils/t$d;->b(Lcom/qiniu/android/utils/t$d;)Z

    .line 9
    move-result v1

    .line 10
    if-eqz v1, :cond_0

    .line 12
    monitor-exit v0

    .line 13
    return-void

    .line 14
    :catchall_0
    move-exception p1

    .line 15
    goto :goto_2

    .line 16
    :cond_0
    iget-object v1, p0, Lcom/qiniu/android/utils/t$a;->a:Lcom/qiniu/android/utils/t$d;

    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-static {v1, v2}, Lcom/qiniu/android/utils/t$d;->f(Lcom/qiniu/android/utils/t$d;Z)V

    .line 22
    iget-object v1, p0, Lcom/qiniu/android/utils/t$a;->a:Lcom/qiniu/android/utils/t$d;

    .line 24
    invoke-static {v1, p1}, Lcom/qiniu/android/utils/t$d;->g(Lcom/qiniu/android/utils/t$d;Ljava/lang/Object;)V

    .line 27
    new-instance p1, Ljava/util/ArrayList;

    .line 29
    iget-object v1, p0, Lcom/qiniu/android/utils/t$a;->a:Lcom/qiniu/android/utils/t$d;

    .line 31
    invoke-static {v1}, Lcom/qiniu/android/utils/t$d;->c(Lcom/qiniu/android/utils/t$d;)Ljava/util/List;

    .line 34
    move-result-object v1

    .line 35
    invoke-direct {p1, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 38
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 39
    iget-object v0, p0, Lcom/qiniu/android/utils/t$a;->b:Ljava/lang/String;

    .line 41
    if-eqz v0, :cond_1

    .line 43
    monitor-enter p0

    .line 44
    :try_start_1
    iget-object v0, p0, Lcom/qiniu/android/utils/t$a;->c:Lcom/qiniu/android/utils/t;

    .line 46
    invoke-static {v0}, Lcom/qiniu/android/utils/t;->a(Lcom/qiniu/android/utils/t;)Ljava/util/Map;

    .line 49
    move-result-object v0

    .line 50
    iget-object v1, p0, Lcom/qiniu/android/utils/t$a;->b:Ljava/lang/String;

    .line 52
    invoke-interface {v0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    monitor-exit p0

    .line 56
    goto :goto_0

    .line 57
    :catchall_1
    move-exception p1

    .line 58
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 59
    throw p1

    .line 60
    :cond_1
    :goto_0
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    .line 63
    move-result v0

    .line 64
    const/4 v1, 0x0

    .line 65
    :cond_2
    :goto_1
    if-ge v1, v0, :cond_3

    .line 67
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 70
    move-result-object v2

    .line 71
    add-int/lit8 v1, v1, 0x1

    .line 73
    check-cast v2, Lcom/qiniu/android/utils/t$e;

    .line 75
    if-eqz v2, :cond_2

    .line 77
    invoke-static {v2}, Lcom/qiniu/android/utils/t$e;->a(Lcom/qiniu/android/utils/t$e;)Lcom/qiniu/android/utils/t$c;

    .line 80
    move-result-object v3

    .line 81
    if-eqz v3, :cond_2

    .line 83
    invoke-static {v2}, Lcom/qiniu/android/utils/t$e;->a(Lcom/qiniu/android/utils/t$e;)Lcom/qiniu/android/utils/t$c;

    .line 86
    move-result-object v2

    .line 87
    iget-object v3, p0, Lcom/qiniu/android/utils/t$a;->a:Lcom/qiniu/android/utils/t$d;

    .line 89
    invoke-static {v3}, Lcom/qiniu/android/utils/t$d;->d(Lcom/qiniu/android/utils/t$d;)Ljava/lang/Object;

    .line 92
    move-result-object v3

    .line 93
    invoke-interface {v2, v3}, Lcom/qiniu/android/utils/t$c;->h(Ljava/lang/Object;)V

    .line 96
    goto :goto_1

    .line 97
    :cond_3
    return-void

    .line 98
    :goto_2
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 99
    throw p1
.end method
