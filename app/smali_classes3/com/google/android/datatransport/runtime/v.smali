.class final Lcom/google/android/datatransport/runtime/v;
.super Ljava/lang/Object;
.source "TransportImpl.java"

# interfaces
.implements Lcom/google/android/datatransport/l;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/google/android/datatransport/l<",
        "TT;>;"
    }
.end annotation


# instance fields
.field private final a:Lcom/google/android/datatransport/runtime/s;

.field private final b:Ljava/lang/String;

.field private final c:Lcom/google/android/datatransport/e;

.field private final d:Lcom/google/android/datatransport/k;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/android/datatransport/k<",
            "TT;[B>;"
        }
    .end annotation
.end field

.field private final e:Lcom/google/android/datatransport/runtime/w;


# direct methods
.method constructor <init>(Lcom/google/android/datatransport/runtime/s;Ljava/lang/String;Lcom/google/android/datatransport/e;Lcom/google/android/datatransport/k;Lcom/google/android/datatransport/runtime/w;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/datatransport/runtime/s;",
            "Ljava/lang/String;",
            "Lcom/google/android/datatransport/e;",
            "Lcom/google/android/datatransport/k<",
            "TT;[B>;",
            "Lcom/google/android/datatransport/runtime/w;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/android/datatransport/runtime/v;->a:Lcom/google/android/datatransport/runtime/s;

    .line 6
    iput-object p2, p0, Lcom/google/android/datatransport/runtime/v;->b:Ljava/lang/String;

    .line 8
    iput-object p3, p0, Lcom/google/android/datatransport/runtime/v;->c:Lcom/google/android/datatransport/e;

    .line 10
    iput-object p4, p0, Lcom/google/android/datatransport/runtime/v;->d:Lcom/google/android/datatransport/k;

    .line 12
    iput-object p5, p0, Lcom/google/android/datatransport/runtime/v;->e:Lcom/google/android/datatransport/runtime/w;

    .line 14
    return-void
.end method

.method public static synthetic c(Ljava/lang/Exception;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method private static synthetic e(Ljava/lang/Exception;)V
    .locals 0

    .prologue
    .line 1
    return-void
.end method


# virtual methods
.method public a(Lcom/google/android/datatransport/f;Lcom/google/android/datatransport/n;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/datatransport/f<",
            "TT;>;",
            "Lcom/google/android/datatransport/n;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/datatransport/runtime/v;->e:Lcom/google/android/datatransport/runtime/w;

    .line 3
    new-instance v1, Lcom/google/android/datatransport/runtime/d$b;

    .line 5
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 8
    iget-object v2, p0, Lcom/google/android/datatransport/runtime/v;->a:Lcom/google/android/datatransport/runtime/s;

    .line 10
    invoke-virtual {v1, v2}, Lcom/google/android/datatransport/runtime/d$b;->f(Lcom/google/android/datatransport/runtime/s;)Lcom/google/android/datatransport/runtime/r$a;

    .line 13
    invoke-virtual {v1, p1}, Lcom/google/android/datatransport/runtime/d$b;->c(Lcom/google/android/datatransport/f;)Lcom/google/android/datatransport/runtime/r$a;

    .line 16
    iget-object p1, p0, Lcom/google/android/datatransport/runtime/v;->b:Ljava/lang/String;

    .line 18
    invoke-virtual {v1, p1}, Lcom/google/android/datatransport/runtime/d$b;->g(Ljava/lang/String;)Lcom/google/android/datatransport/runtime/r$a;

    .line 21
    iget-object p1, p0, Lcom/google/android/datatransport/runtime/v;->d:Lcom/google/android/datatransport/k;

    .line 23
    invoke-virtual {v1, p1}, Lcom/google/android/datatransport/runtime/d$b;->e(Lcom/google/android/datatransport/k;)Lcom/google/android/datatransport/runtime/r$a;

    .line 26
    iget-object p1, p0, Lcom/google/android/datatransport/runtime/v;->c:Lcom/google/android/datatransport/e;

    .line 28
    invoke-virtual {v1, p1}, Lcom/google/android/datatransport/runtime/d$b;->b(Lcom/google/android/datatransport/e;)Lcom/google/android/datatransport/runtime/r$a;

    .line 31
    invoke-virtual {v1}, Lcom/google/android/datatransport/runtime/d$b;->a()Lcom/google/android/datatransport/runtime/r;

    .line 34
    move-result-object p1

    .line 35
    invoke-interface {v0, p1, p2}, Lcom/google/android/datatransport/runtime/w;->a(Lcom/google/android/datatransport/runtime/r;Lcom/google/android/datatransport/n;)V

    .line 38
    return-void
.end method

.method public b(Lcom/google/android/datatransport/f;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/android/datatransport/f<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/android/datatransport/runtime/u;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-virtual {p0, p1, v0}, Lcom/google/android/datatransport/runtime/v;->a(Lcom/google/android/datatransport/f;Lcom/google/android/datatransport/n;)V

    .line 9
    return-void
.end method

.method d()Lcom/google/android/datatransport/runtime/s;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/android/datatransport/runtime/v;->a:Lcom/google/android/datatransport/runtime/s;

    .line 3
    return-object v0
.end method
