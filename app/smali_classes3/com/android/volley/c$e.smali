.class Lcom/android/volley/c$e;
.super Lcom/android/volley/p;
.source "AsyncRequestQueue.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/android/volley/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "e"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/android/volley/p<",
        "TT;>;"
    }
.end annotation


# instance fields
.field b:Lcom/android/volley/e$a;

.field c:J

.field final synthetic d:Lcom/android/volley/c;


# direct methods
.method constructor <init>(Lcom/android/volley/c;Lcom/android/volley/n;Lcom/android/volley/e$a;J)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/android/volley/n<",
            "TT;>;",
            "Lcom/android/volley/e$a;",
            "J)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/android/volley/c$e;->d:Lcom/android/volley/c;

    .line 3
    invoke-direct {p0, p2}, Lcom/android/volley/p;-><init>(Lcom/android/volley/n;)V

    .line 6
    iput-object p3, p0, Lcom/android/volley/c$e;->b:Lcom/android/volley/e$a;

    .line 8
    iput-wide p4, p0, Lcom/android/volley/c$e;->c:J

    .line 10
    return-void
.end method


# virtual methods
.method public run()V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Lcom/android/volley/p;->a:Lcom/android/volley/n;

    .line 3
    const-string v1, "cache-hit"

    .line 5
    invoke-virtual {v0, v1}, Lcom/android/volley/n;->addMarker(Ljava/lang/String;)V

    .line 8
    iget-object v0, p0, Lcom/android/volley/p;->a:Lcom/android/volley/n;

    .line 10
    new-instance v1, Lcom/android/volley/l;

    .line 12
    iget-object v2, p0, Lcom/android/volley/c$e;->b:Lcom/android/volley/e$a;

    .line 14
    iget-object v3, v2, Lcom/android/volley/e$a;->a:[B

    .line 16
    iget-object v7, v2, Lcom/android/volley/e$a;->h:Ljava/util/List;

    .line 18
    const/16 v2, 0xc8

    .line 20
    const/4 v4, 0x0

    .line 21
    const-wide/16 v5, 0x0

    .line 23
    invoke-direct/range {v1 .. v7}, Lcom/android/volley/l;-><init>(I[BZJLjava/util/List;)V

    .line 26
    invoke-virtual {v0, v1}, Lcom/android/volley/n;->parseNetworkResponse(Lcom/android/volley/l;)Lcom/android/volley/q;

    .line 29
    move-result-object v0

    .line 30
    iget-object v1, p0, Lcom/android/volley/p;->a:Lcom/android/volley/n;

    .line 32
    const-string v2, "cache-hit-parsed"

    .line 34
    invoke-virtual {v1, v2}, Lcom/android/volley/n;->addMarker(Ljava/lang/String;)V

    .line 37
    iget-object v1, p0, Lcom/android/volley/c$e;->b:Lcom/android/volley/e$a;

    .line 39
    iget-wide v2, p0, Lcom/android/volley/c$e;->c:J

    .line 41
    invoke-virtual {v1, v2, v3}, Lcom/android/volley/e$a;->d(J)Z

    .line 44
    move-result v1

    .line 45
    if-nez v1, :cond_0

    .line 47
    iget-object v1, p0, Lcom/android/volley/c$e;->d:Lcom/android/volley/c;

    .line 49
    invoke-virtual {v1}, Lcom/android/volley/o;->i()Lcom/android/volley/r;

    .line 52
    move-result-object v1

    .line 53
    iget-object v2, p0, Lcom/android/volley/p;->a:Lcom/android/volley/n;

    .line 55
    invoke-interface {v1, v2, v0}, Lcom/android/volley/r;->a(Lcom/android/volley/n;Lcom/android/volley/q;)V

    .line 58
    return-void

    .line 59
    :cond_0
    iget-object v1, p0, Lcom/android/volley/p;->a:Lcom/android/volley/n;

    .line 61
    const-string v2, "cache-hit-refresh-needed"

    .line 63
    invoke-virtual {v1, v2}, Lcom/android/volley/n;->addMarker(Ljava/lang/String;)V

    .line 66
    iget-object v1, p0, Lcom/android/volley/p;->a:Lcom/android/volley/n;

    .line 68
    iget-object v2, p0, Lcom/android/volley/c$e;->b:Lcom/android/volley/e$a;

    .line 70
    invoke-virtual {v1, v2}, Lcom/android/volley/n;->setCacheEntry(Lcom/android/volley/e$a;)Lcom/android/volley/n;

    .line 73
    const/4 v1, 0x1

    .line 74
    iput-boolean v1, v0, Lcom/android/volley/q;->d:Z

    .line 76
    iget-object v1, p0, Lcom/android/volley/c$e;->d:Lcom/android/volley/c;

    .line 78
    invoke-static {v1}, Lcom/android/volley/c;->u(Lcom/android/volley/c;)Lcom/android/volley/u;

    .line 81
    move-result-object v1

    .line 82
    iget-object v2, p0, Lcom/android/volley/p;->a:Lcom/android/volley/n;

    .line 84
    invoke-virtual {v1, v2}, Lcom/android/volley/u;->c(Lcom/android/volley/n;)Z

    .line 87
    move-result v1

    .line 88
    if-nez v1, :cond_1

    .line 90
    iget-object v1, p0, Lcom/android/volley/c$e;->d:Lcom/android/volley/c;

    .line 92
    invoke-virtual {v1}, Lcom/android/volley/o;->i()Lcom/android/volley/r;

    .line 95
    move-result-object v1

    .line 96
    iget-object v2, p0, Lcom/android/volley/p;->a:Lcom/android/volley/n;

    .line 98
    new-instance v3, Lcom/android/volley/c$e$a;

    .line 100
    invoke-direct {v3, p0}, Lcom/android/volley/c$e$a;-><init>(Lcom/android/volley/c$e;)V

    .line 103
    invoke-interface {v1, v2, v0, v3}, Lcom/android/volley/r;->b(Lcom/android/volley/n;Lcom/android/volley/q;Ljava/lang/Runnable;)V

    .line 106
    return-void

    .line 107
    :cond_1
    iget-object v1, p0, Lcom/android/volley/c$e;->d:Lcom/android/volley/c;

    .line 109
    invoke-virtual {v1}, Lcom/android/volley/o;->i()Lcom/android/volley/r;

    .line 112
    move-result-object v1

    .line 113
    iget-object v2, p0, Lcom/android/volley/p;->a:Lcom/android/volley/n;

    .line 115
    invoke-interface {v1, v2, v0}, Lcom/android/volley/r;->a(Lcom/android/volley/n;Lcom/android/volley/q;)V

    .line 118
    return-void
.end method
