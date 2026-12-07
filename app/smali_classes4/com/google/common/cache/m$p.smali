.class Lcom/google/common/cache/m$p;
.super Lcom/google/common/cache/i;
.source "LocalCache.java"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/common/cache/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "p"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/google/common/cache/i<",
        "TK;TV;>;",
        "Ljava/io/Serializable;"
    }
.end annotation


# static fields
.field private static final n:J = 0x1L


# instance fields
.field final a:Lcom/google/common/cache/m$t;

.field final b:Lcom/google/common/cache/m$t;

.field final c:Lcom/google/common/base/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/base/m<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field final d:Lcom/google/common/base/m;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/base/m<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field final e:J

.field final f:J

.field final g:J

.field final h:Lcom/google/common/cache/b0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/cache/b0<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field final i:I

.field final j:Lcom/google/common/cache/v;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/cache/v<",
            "-TK;-TV;>;"
        }
    .end annotation
.end field

.field final k:Lcom/google/common/base/w0;
    .annotation runtime Ltb/a;
    .end annotation
.end field

.field final l:Lcom/google/common/cache/CacheLoader;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/cache/CacheLoader<",
            "-TK;TV;>;"
        }
    .end annotation
.end field

.field transient m:Lcom/google/common/cache/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/cache/c<",
            "TK;TV;>;"
        }
    .end annotation

    .annotation runtime Ltb/a;
    .end annotation
.end field


# direct methods
.method private constructor <init>(Lcom/google/common/cache/m$t;Lcom/google/common/cache/m$t;Lcom/google/common/base/m;Lcom/google/common/base/m;JJJLcom/google/common/cache/b0;ILcom/google/common/cache/v;Lcom/google/common/base/w0;Lcom/google/common/cache/CacheLoader;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "keyStrength",
            "valueStrength",
            "keyEquivalence",
            "valueEquivalence",
            "expireAfterWriteNanos",
            "expireAfterAccessNanos",
            "maxWeight",
            "weigher",
            "concurrencyLevel",
            "removalListener",
            "ticker",
            "loader"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/cache/m$t;",
            "Lcom/google/common/cache/m$t;",
            "Lcom/google/common/base/m<",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/google/common/base/m<",
            "Ljava/lang/Object;",
            ">;JJJ",
            "Lcom/google/common/cache/b0<",
            "TK;TV;>;I",
            "Lcom/google/common/cache/v<",
            "-TK;-TV;>;",
            "Lcom/google/common/base/w0;",
            "Lcom/google/common/cache/CacheLoader<",
            "-TK;TV;>;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/google/common/cache/m$p;->a:Lcom/google/common/cache/m$t;

    .line 3
    iput-object p2, p0, Lcom/google/common/cache/m$p;->b:Lcom/google/common/cache/m$t;

    .line 4
    iput-object p3, p0, Lcom/google/common/cache/m$p;->c:Lcom/google/common/base/m;

    .line 5
    iput-object p4, p0, Lcom/google/common/cache/m$p;->d:Lcom/google/common/base/m;

    .line 6
    iput-wide p5, p0, Lcom/google/common/cache/m$p;->e:J

    .line 7
    iput-wide p7, p0, Lcom/google/common/cache/m$p;->f:J

    .line 8
    iput-wide p9, p0, Lcom/google/common/cache/m$p;->g:J

    .line 9
    iput-object p11, p0, Lcom/google/common/cache/m$p;->h:Lcom/google/common/cache/b0;

    .line 10
    iput p12, p0, Lcom/google/common/cache/m$p;->i:I

    .line 11
    iput-object p13, p0, Lcom/google/common/cache/m$p;->j:Lcom/google/common/cache/v;

    .line 12
    invoke-static {}, Lcom/google/common/base/w0;->b()Lcom/google/common/base/w0;

    move-result-object p1

    if-eq p14, p1, :cond_1

    sget-object p1, Lcom/google/common/cache/d;->x:Lcom/google/common/base/w0;

    if-ne p14, p1, :cond_0

    goto :goto_0

    :cond_0
    move-object v0, p14

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x0

    move-object v0, p1

    :goto_1
    iput-object v0, p0, Lcom/google/common/cache/m$p;->k:Lcom/google/common/base/w0;

    move-object/from16 p1, p15

    .line 13
    iput-object p1, p0, Lcom/google/common/cache/m$p;->l:Lcom/google/common/cache/CacheLoader;

    return-void
.end method

.method constructor <init>(Lcom/google/common/cache/m;)V
    .locals 16
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "cache"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/common/cache/m<",
            "TK;TV;>;)V"
        }
    .end annotation

    .prologue
    move-object/from16 v0, p1

    .line 14
    iget-object v1, v0, Lcom/google/common/cache/m;->g:Lcom/google/common/cache/m$t;

    iget-object v2, v0, Lcom/google/common/cache/m;->h:Lcom/google/common/cache/m$t;

    iget-object v3, v0, Lcom/google/common/cache/m;->e:Lcom/google/common/base/m;

    iget-object v4, v0, Lcom/google/common/cache/m;->f:Lcom/google/common/base/m;

    iget-wide v5, v0, Lcom/google/common/cache/m;->l:J

    iget-wide v7, v0, Lcom/google/common/cache/m;->k:J

    iget-wide v9, v0, Lcom/google/common/cache/m;->i:J

    iget-object v11, v0, Lcom/google/common/cache/m;->j:Lcom/google/common/cache/b0;

    iget v12, v0, Lcom/google/common/cache/m;->d:I

    iget-object v13, v0, Lcom/google/common/cache/m;->o:Lcom/google/common/cache/v;

    iget-object v14, v0, Lcom/google/common/cache/m;->p:Lcom/google/common/base/w0;

    iget-object v15, v0, Lcom/google/common/cache/m;->s:Lcom/google/common/cache/CacheLoader;

    move-object/from16 v0, p0

    invoke-direct/range {v0 .. v15}, Lcom/google/common/cache/m$p;-><init>(Lcom/google/common/cache/m$t;Lcom/google/common/cache/m$t;Lcom/google/common/base/m;Lcom/google/common/base/m;JJJLcom/google/common/cache/b0;ILcom/google/common/cache/v;Lcom/google/common/base/w0;Lcom/google/common/cache/CacheLoader;)V

    return-void
.end method

.method private Q4(Ljava/io/ObjectInputStream;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "in"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Ljava/lang/ClassNotFoundException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/io/ObjectInputStream;->defaultReadObject()V

    .line 4
    invoke-virtual {p0}, Lcom/google/common/cache/m$p;->S4()Lcom/google/common/cache/d;

    .line 7
    move-result-object p1

    .line 8
    invoke-virtual {p1}, Lcom/google/common/cache/d;->a()Lcom/google/common/cache/c;

    .line 11
    move-result-object p1

    .line 12
    iput-object p1, p0, Lcom/google/common/cache/m$p;->m:Lcom/google/common/cache/c;

    .line 14
    return-void
.end method

.method private R4()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/cache/m$p;->m:Lcom/google/common/cache/c;

    .line 3
    return-object v0
.end method


# virtual methods
.method protected bridge synthetic O4()Ljava/lang/Object;
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/common/cache/m$p;->P4()Lcom/google/common/cache/c;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method protected P4()Lcom/google/common/cache/c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/cache/c<",
            "TK;TV;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/common/cache/m$p;->m:Lcom/google/common/cache/c;

    .line 3
    return-object v0
.end method

.method S4()Lcom/google/common/cache/d;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/google/common/cache/d<",
            "TK;TV;>;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/common/cache/d;->F()Lcom/google/common/cache/d;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/google/common/cache/m$p;->a:Lcom/google/common/cache/m$t;

    .line 7
    invoke-virtual {v0, v1}, Lcom/google/common/cache/d;->K(Lcom/google/common/cache/m$t;)Lcom/google/common/cache/d;

    .line 10
    iget-object v1, p0, Lcom/google/common/cache/m$p;->b:Lcom/google/common/cache/m$t;

    .line 12
    invoke-virtual {v0, v1}, Lcom/google/common/cache/d;->L(Lcom/google/common/cache/m$t;)Lcom/google/common/cache/d;

    .line 15
    iget-object v1, p0, Lcom/google/common/cache/m$p;->c:Lcom/google/common/base/m;

    .line 17
    invoke-virtual {v0, v1}, Lcom/google/common/cache/d;->B(Lcom/google/common/base/m;)Lcom/google/common/cache/d;

    .line 20
    iget-object v1, p0, Lcom/google/common/cache/m$p;->d:Lcom/google/common/base/m;

    .line 22
    invoke-virtual {v0, v1}, Lcom/google/common/cache/d;->P(Lcom/google/common/base/m;)Lcom/google/common/cache/d;

    .line 25
    iget v1, p0, Lcom/google/common/cache/m$p;->i:I

    .line 27
    invoke-virtual {v0, v1}, Lcom/google/common/cache/d;->e(I)Lcom/google/common/cache/d;

    .line 30
    iget-object v1, p0, Lcom/google/common/cache/m$p;->j:Lcom/google/common/cache/v;

    .line 32
    invoke-virtual {v0, v1}, Lcom/google/common/cache/d;->J(Lcom/google/common/cache/v;)Lcom/google/common/cache/d;

    .line 35
    const/4 v1, 0x0

    .line 36
    iput-boolean v1, v0, Lcom/google/common/cache/d;->a:Z

    .line 38
    iget-wide v1, p0, Lcom/google/common/cache/m$p;->e:J

    .line 40
    const-wide/16 v3, 0x0

    .line 42
    cmp-long v5, v1, v3

    .line 44
    if-lez v5, :cond_0

    .line 46
    sget-object v5, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 48
    invoke-virtual {v0, v1, v2, v5}, Lcom/google/common/cache/d;->h(JLjava/util/concurrent/TimeUnit;)Lcom/google/common/cache/d;

    .line 51
    :cond_0
    iget-wide v1, p0, Lcom/google/common/cache/m$p;->f:J

    .line 53
    cmp-long v3, v1, v3

    .line 55
    if-lez v3, :cond_1

    .line 57
    sget-object v3, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 59
    invoke-virtual {v0, v1, v2, v3}, Lcom/google/common/cache/d;->f(JLjava/util/concurrent/TimeUnit;)Lcom/google/common/cache/d;

    .line 62
    :cond_1
    iget-object v1, p0, Lcom/google/common/cache/m$p;->h:Lcom/google/common/cache/b0;

    .line 64
    sget-object v2, Lcom/google/common/cache/d$f;->INSTANCE:Lcom/google/common/cache/d$f;

    .line 66
    const-wide/16 v3, -0x1

    .line 68
    if-eq v1, v2, :cond_2

    .line 70
    invoke-virtual {v0, v1}, Lcom/google/common/cache/d;->S(Lcom/google/common/cache/b0;)Lcom/google/common/cache/d;

    .line 73
    iget-wide v1, p0, Lcom/google/common/cache/m$p;->g:J

    .line 75
    cmp-long v3, v1, v3

    .line 77
    if-eqz v3, :cond_3

    .line 79
    invoke-virtual {v0, v1, v2}, Lcom/google/common/cache/d;->E(J)Lcom/google/common/cache/d;

    .line 82
    goto :goto_0

    .line 83
    :cond_2
    iget-wide v1, p0, Lcom/google/common/cache/m$p;->g:J

    .line 85
    cmp-long v3, v1, v3

    .line 87
    if-eqz v3, :cond_3

    .line 89
    invoke-virtual {v0, v1, v2}, Lcom/google/common/cache/d;->D(J)Lcom/google/common/cache/d;

    .line 92
    :cond_3
    :goto_0
    iget-object v1, p0, Lcom/google/common/cache/m$p;->k:Lcom/google/common/base/w0;

    .line 94
    if-eqz v1, :cond_4

    .line 96
    invoke-virtual {v0, v1}, Lcom/google/common/cache/d;->N(Lcom/google/common/base/w0;)Lcom/google/common/cache/d;

    .line 99
    :cond_4
    return-object v0
.end method
