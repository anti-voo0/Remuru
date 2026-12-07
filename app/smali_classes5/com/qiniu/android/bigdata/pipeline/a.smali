.class public final Lcom/qiniu/android/bigdata/pipeline/a;
.super Ljava/lang/Object;
.source "Pipeline.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/qiniu/android/bigdata/pipeline/a$b;
    }
.end annotation


# static fields
.field private static final c:Ljava/lang/String;

.field private static final d:Ljava/lang/String;


# instance fields
.field private final a:Lh8/a;

.field private final b:Lcom/qiniu/android/bigdata/client/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "Authorization"

    sput-object v0, Lcom/qiniu/android/bigdata/pipeline/a;->c:Ljava/lang/String;

    const-string v0, "text/plain"

    sput-object v0, Lcom/qiniu/android/bigdata/pipeline/a;->d:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lh8/a;)V
    .locals 6

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-static {p1}, Lh8/a;->b(Lh8/a;)Lh8/a;

    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lcom/qiniu/android/bigdata/pipeline/a;->a:Lh8/a;

    .line 10
    new-instance v0, Lcom/qiniu/android/bigdata/client/a;

    .line 12
    iget-object v1, p1, Lh8/a;->b:Lcom/qiniu/android/http/d;

    .line 14
    iget v2, p1, Lh8/a;->c:I

    .line 16
    iget v3, p1, Lh8/a;->d:I

    .line 18
    const/4 v4, 0x0

    .line 19
    const/4 v5, 0x0

    .line 20
    invoke-direct/range {v0 .. v5}, Lcom/qiniu/android/bigdata/client/a;-><init>(Lcom/qiniu/android/http/d;IILcom/qiniu/android/http/f;Lcom/qiniu/android/http/dns/b;)V

    .line 23
    iput-object v0, p0, Lcom/qiniu/android/bigdata/pipeline/a;->b:Lcom/qiniu/android/bigdata/client/a;

    .line 25
    return-void
.end method

.method private g(Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/lang/String;Lcom/qiniu/android/bigdata/pipeline/a$b;)V
    .locals 14

    .prologue
    .line 1
    move-object/from16 v0, p4

    .line 3
    if-eqz v0, :cond_2

    .line 5
    invoke-static/range {p3 .. p3}, Lcom/qiniu/android/utils/w;->c(Ljava/lang/String;)Z

    .line 8
    move-result v1

    .line 9
    if-nez v1, :cond_1

    .line 11
    invoke-static {p1}, Lcom/qiniu/android/utils/w;->c(Ljava/lang/String;)Z

    .line 14
    move-result v1

    .line 15
    if-nez v1, :cond_0

    .line 17
    invoke-virtual/range {p2 .. p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Ljava/lang/String;->getBytes()[B

    .line 24
    move-result-object v4

    .line 25
    new-instance v7, Lcom/qiniu/android/utils/v;

    .line 27
    invoke-direct {v7}, Lcom/qiniu/android/utils/v;-><init>()V

    .line 30
    const-string v1, "Authorization"

    .line 32
    move-object/from16 v2, p3

    .line 34
    invoke-virtual {v7, v1, v2}, Lcom/qiniu/android/utils/v;->e(Ljava/lang/String;Ljava/lang/Object;)Lcom/qiniu/android/utils/v;

    .line 37
    const-string v1, "Content-Type"

    .line 39
    const-string v2, "text/plain"

    .line 41
    invoke-virtual {v7, v1, v2}, Lcom/qiniu/android/utils/v;->e(Ljava/lang/String;Ljava/lang/Object;)Lcom/qiniu/android/utils/v;

    .line 44
    iget-object v2, p0, Lcom/qiniu/android/bigdata/pipeline/a;->b:Lcom/qiniu/android/bigdata/client/a;

    .line 46
    invoke-direct/range {p0 .. p1}, Lcom/qiniu/android/bigdata/pipeline/a;->h(Ljava/lang/String;)Ljava/lang/String;

    .line 49
    move-result-object v3

    .line 50
    array-length p1, v4

    .line 51
    int-to-long v9, p1

    .line 52
    new-instance v12, Lcom/qiniu/android/bigdata/pipeline/a$a;

    .line 54
    invoke-direct {v12, p0, v0}, Lcom/qiniu/android/bigdata/pipeline/a$a;-><init>(Lcom/qiniu/android/bigdata/pipeline/a;Lcom/qiniu/android/bigdata/pipeline/a$b;)V

    .line 57
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 60
    array-length v6, v4

    .line 61
    const/4 v5, 0x0

    .line 62
    const/4 v8, 0x0

    .line 63
    const/4 v11, 0x0

    .line 64
    const/4 v13, 0x0

    .line 65
    invoke-virtual/range {v2 .. v13}, Lcom/qiniu/android/bigdata/client/a;->e(Ljava/lang/String;[BIILcom/qiniu/android/utils/v;Lcom/qiniu/android/storage/t;JLcom/qiniu/android/http/c;Lcom/qiniu/android/bigdata/client/c;Lcom/qiniu/android/http/CancellationHandler;)V

    .line 68
    return-void

    .line 69
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 71
    const-string v0, "no repo"

    .line 73
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 76
    throw p1

    .line 77
    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 79
    const-string v0, "no token"

    .line 81
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 84
    throw p1

    .line 85
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 87
    const-string v0, "no CompletionHandler"

    .line 89
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 92
    throw p1
.end method

.method private h(Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    iget-object v1, p0, Lcom/qiniu/android/bigdata/pipeline/a;->a:Lh8/a;

    .line 8
    iget-object v1, v1, Lh8/a;->a:Ljava/lang/String;

    .line 10
    const-string v2, "/v2/repos/"

    .line 12
    const-string v3, "/data"

    .line 14
    invoke-static {v0, v1, v2, p1, v3}, Landroidx/fragment/app/c;->a(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method


# virtual methods
.method public a(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/String;Lcom/qiniu/android/bigdata/pipeline/a$b;)V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    invoke-static {p2, v0}, Lcom/qiniu/android/bigdata/pipeline/b;->b(Ljava/lang/Object;Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 9
    invoke-direct {p0, p1, v0, p3, p4}, Lcom/qiniu/android/bigdata/pipeline/a;->g(Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/lang/String;Lcom/qiniu/android/bigdata/pipeline/a$b;)V

    .line 12
    return-void
.end method

.method public b(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Lcom/qiniu/android/bigdata/pipeline/a$b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "TV;>;",
            "Ljava/lang/String;",
            "Lcom/qiniu/android/bigdata/pipeline/a$b;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    invoke-static {p2, v0}, Lcom/qiniu/android/bigdata/pipeline/b;->c(Ljava/util/Map;Ljava/lang/StringBuilder;)Ljava/lang/StringBuilder;

    .line 9
    invoke-direct {p0, p1, v0, p3, p4}, Lcom/qiniu/android/bigdata/pipeline/a;->g(Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/lang/String;Lcom/qiniu/android/bigdata/pipeline/a$b;)V

    .line 12
    return-void
.end method

.method public c(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/qiniu/android/bigdata/pipeline/a$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "TV;>;>;",
            "Ljava/lang/String;",
            "Lcom/qiniu/android/bigdata/pipeline/a$b;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p2}, Lcom/qiniu/android/bigdata/pipeline/b;->d(Ljava/util/List;)Ljava/lang/StringBuilder;

    .line 4
    move-result-object p2

    .line 5
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/qiniu/android/bigdata/pipeline/a;->g(Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/lang/String;Lcom/qiniu/android/bigdata/pipeline/a$b;)V

    .line 8
    return-void
.end method

.method public d(Ljava/lang/String;[Ljava/util/Map;Ljava/lang/String;Lcom/qiniu/android/bigdata/pipeline/a$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "[",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "TV;>;",
            "Ljava/lang/String;",
            "Lcom/qiniu/android/bigdata/pipeline/a$b;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p2}, Lcom/qiniu/android/bigdata/pipeline/b;->f([Ljava/util/Map;)Ljava/lang/StringBuilder;

    .line 4
    move-result-object p2

    .line 5
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/qiniu/android/bigdata/pipeline/a;->g(Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/lang/String;Lcom/qiniu/android/bigdata/pipeline/a$b;)V

    .line 8
    return-void
.end method

.method public e(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/qiniu/android/bigdata/pipeline/a$b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "TV;>;",
            "Ljava/lang/String;",
            "Lcom/qiniu/android/bigdata/pipeline/a$b;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {p2}, Lcom/qiniu/android/bigdata/pipeline/b;->g(Ljava/util/List;)Ljava/lang/StringBuilder;

    .line 4
    move-result-object p2

    .line 5
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/qiniu/android/bigdata/pipeline/a;->g(Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/lang/String;Lcom/qiniu/android/bigdata/pipeline/a$b;)V

    .line 8
    return-void
.end method

.method public f(Ljava/lang/String;[Ljava/lang/Object;Ljava/lang/String;Lcom/qiniu/android/bigdata/pipeline/a$b;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p2}, Lcom/qiniu/android/bigdata/pipeline/b;->e([Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 4
    move-result-object p2

    .line 5
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/qiniu/android/bigdata/pipeline/a;->g(Ljava/lang/String;Ljava/lang/StringBuilder;Ljava/lang/String;Lcom/qiniu/android/bigdata/pipeline/a$b;)V

    .line 8
    return-void
.end method
