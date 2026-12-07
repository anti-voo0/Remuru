.class Lcom/qiniu/android/http/request/b$b;
.super Ljava/lang/Object;
.source "HttpSingleRequest.java"

# interfaces
.implements Lcom/qiniu/android/http/request/c$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/qiniu/android/http/request/b;->q(Lcom/qiniu/android/http/request/f;Lcom/qiniu/android/http/request/e;ZLi8/c;Li8/b;Lcom/qiniu/android/http/request/b$d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Li8/a;

.field final synthetic b:Li8/b;

.field final synthetic c:Lcom/qiniu/android/http/request/b;


# direct methods
.method constructor <init>(Lcom/qiniu/android/http/request/b;Li8/a;Li8/b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/qiniu/android/http/request/b$b;->c:Lcom/qiniu/android/http/request/b;

    .line 3
    iput-object p2, p0, Lcom/qiniu/android/http/request/b$b;->a:Li8/a;

    .line 5
    iput-object p3, p0, Lcom/qiniu/android/http/request/b$b;->b:Li8/b;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public a(JJ)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/http/request/b$b;->a:Li8/a;

    .line 3
    invoke-interface {v0}, Li8/a;->a()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object p1, p0, Lcom/qiniu/android/http/request/b$b;->c:Lcom/qiniu/android/http/request/b;

    .line 11
    invoke-static {p1}, Lcom/qiniu/android/http/request/b;->f(Lcom/qiniu/android/http/request/b;)Lcom/qiniu/android/http/request/i;

    .line 14
    move-result-object p1

    .line 15
    const/4 p2, 0x1

    .line 16
    invoke-virtual {p1, p2}, Lcom/qiniu/android/http/request/i;->g(Z)V

    .line 19
    iget-object p1, p0, Lcom/qiniu/android/http/request/b$b;->c:Lcom/qiniu/android/http/request/b;

    .line 21
    invoke-static {p1}, Lcom/qiniu/android/http/request/b;->a(Lcom/qiniu/android/http/request/b;)Lcom/qiniu/android/http/request/c;

    .line 24
    move-result-object p1

    .line 25
    if-eqz p1, :cond_1

    .line 27
    iget-object p1, p0, Lcom/qiniu/android/http/request/b$b;->c:Lcom/qiniu/android/http/request/b;

    .line 29
    invoke-static {p1}, Lcom/qiniu/android/http/request/b;->a(Lcom/qiniu/android/http/request/b;)Lcom/qiniu/android/http/request/c;

    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1}, Lcom/qiniu/android/http/request/c;->a()V

    .line 36
    return-void

    .line 37
    :cond_0
    iget-object v0, p0, Lcom/qiniu/android/http/request/b$b;->b:Li8/b;

    .line 39
    if-eqz v0, :cond_1

    .line 41
    invoke-interface {v0, p1, p2, p3, p4}, Li8/b;->a(JJ)V

    .line 44
    :cond_1
    return-void
.end method
