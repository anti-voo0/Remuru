.class final Lcom/loc/ax$1;
.super Lcom/loc/cu;
.source "ErrorLogManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/loc/ax;->a(Landroid/content/Context;Lcom/loc/cq;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroid/content/Context;

.field final synthetic b:Ljava/lang/String;

.field final synthetic c:Lcom/loc/cq;


# direct methods
.method constructor <init>(Landroid/content/Context;Ljava/lang/String;Lcom/loc/cq;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/loc/ax$1;->a:Landroid/content/Context;

    .line 3
    iput-object p2, p0, Lcom/loc/ax$1;->b:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Lcom/loc/ax$1;->c:Lcom/loc/cq;

    .line 7
    invoke-direct {p0}, Lcom/loc/cu;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 18

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    :try_start_0
    const-class v2, Lcom/loc/ax;

    .line 5
    monitor-enter v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 6
    :try_start_1
    invoke-static {}, Lcom/loc/ax;->a()Ljava/lang/ref/WeakReference;

    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0}, Lcom/loc/cd;->a(Ljava/lang/ref/WeakReference;)Lcom/loc/bx;

    .line 13
    move-result-object v4

    .line 14
    iget-object v3, v1, Lcom/loc/ax$1;->a:Landroid/content/Context;

    .line 16
    iget-object v5, v1, Lcom/loc/ax$1;->b:Ljava/lang/String;

    .line 18
    const-string v8, "1"

    .line 20
    const/16 v6, 0x3e8

    .line 22
    const v7, 0x3e8000

    .line 25
    invoke-static/range {v3 .. v8}, Lcom/loc/cd;->a(Landroid/content/Context;Lcom/loc/bx;Ljava/lang/String;IILjava/lang/String;)V

    .line 28
    iget-object v0, v1, Lcom/loc/ax$1;->c:Lcom/loc/cq;

    .line 30
    iput-object v0, v4, Lcom/loc/bx;->f:Lcom/loc/cq;

    .line 32
    iget-object v0, v4, Lcom/loc/bx;->g:Lcom/loc/ck;

    .line 34
    if-nez v0, :cond_0

    .line 36
    new-instance v0, Lcom/loc/ch;

    .line 38
    new-instance v5, Lcom/loc/cg;

    .line 40
    iget-object v6, v1, Lcom/loc/ax$1;->a:Landroid/content/Context;

    .line 42
    new-instance v7, Lcom/loc/cl;

    .line 44
    invoke-direct {v7}, Lcom/loc/cl;-><init>()V

    .line 47
    new-instance v8, Lcom/loc/bh;

    .line 49
    new-instance v3, Lcom/loc/bj;

    .line 51
    new-instance v9, Lcom/loc/bk;

    .line 53
    invoke-direct {v9}, Lcom/loc/bk;-><init>()V

    .line 56
    invoke-direct {v3, v9}, Lcom/loc/bj;-><init>(Lcom/loc/bi;)V

    .line 59
    invoke-direct {v8, v3}, Lcom/loc/bh;-><init>(Lcom/loc/bi;)V

    .line 62
    const-string v9, "QImtleSI6IiVzIiwicGxhdGZvcm0iOiJhbmRyb2lkIiwiZGl1IjoiJXMiLCJhZGl1IjoiJXMiLCJwa2ciOiIlcyIsIm1vZGVsIjoiJXMiLCJhcHBuYW1lIjoiJXMiLCJhcHB2ZXJzaW9uIjoiJXMiLCJzeXN2ZXJzaW9uIjoiJXMi"

    .line 64
    iget-object v3, v1, Lcom/loc/ax$1;->a:Landroid/content/Context;

    .line 66
    invoke-static {v3}, Lcom/loc/m;->f(Landroid/content/Context;)Ljava/lang/String;

    .line 69
    move-result-object v10

    .line 70
    invoke-static {}, Lcom/loc/p;->k()Ljava/lang/String;

    .line 73
    move-result-object v11

    .line 74
    iget-object v3, v1, Lcom/loc/ax$1;->a:Landroid/content/Context;

    .line 76
    invoke-static {v3}, Lcom/loc/p;->p(Landroid/content/Context;)Ljava/lang/String;

    .line 79
    move-result-object v12

    .line 80
    iget-object v3, v1, Lcom/loc/ax$1;->a:Landroid/content/Context;

    .line 82
    invoke-static {v3}, Lcom/loc/m;->c(Landroid/content/Context;)Ljava/lang/String;

    .line 85
    move-result-object v13

    .line 86
    sget-object v14, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 88
    iget-object v3, v1, Lcom/loc/ax$1;->a:Landroid/content/Context;

    .line 90
    invoke-static {v3}, Lcom/loc/m;->b(Landroid/content/Context;)Ljava/lang/String;

    .line 93
    move-result-object v15

    .line 94
    iget-object v3, v1, Lcom/loc/ax$1;->a:Landroid/content/Context;

    .line 96
    invoke-static {v3}, Lcom/loc/m;->d(Landroid/content/Context;)Ljava/lang/String;

    .line 99
    move-result-object v16

    .line 100
    sget-object v17, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    .line 102
    filled-new-array/range {v10 .. v17}, [Ljava/lang/Object;

    .line 105
    move-result-object v10

    .line 106
    invoke-direct/range {v5 .. v10}, Lcom/loc/cg;-><init>(Landroid/content/Context;Lcom/loc/ck;Lcom/loc/bi;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 109
    invoke-direct {v0, v5}, Lcom/loc/ch;-><init>(Lcom/loc/ck;)V

    .line 112
    iput-object v0, v4, Lcom/loc/bx;->g:Lcom/loc/ck;

    .line 114
    goto :goto_0

    .line 115
    :catchall_0
    move-exception v0

    .line 116
    goto :goto_1

    .line 117
    :cond_0
    :goto_0
    const v0, 0x36ee80

    .line 120
    iput v0, v4, Lcom/loc/bx;->h:I

    .line 122
    invoke-static {v4}, Lcom/loc/by;->a(Lcom/loc/bx;)I

    .line 125
    monitor-exit v2

    .line 126
    return-void

    .line 127
    :goto_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 128
    :try_start_2
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 129
    :catchall_1
    move-exception v0

    .line 130
    const-string v2, "lg"

    .line 132
    const-string v3, "pul"

    .line 134
    invoke-static {v0, v2, v3}, Lcom/loc/aw;->b(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 137
    return-void
.end method
