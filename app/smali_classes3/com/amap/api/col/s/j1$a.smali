.class final Lcom/amap/api/col/s/j1$a;
.super Ljava/lang/Object;
.source "ErrorLogManager.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/amap/api/col/s/j1;->f(Landroid/content/Context;Lcom/amap/api/col/s/x2;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroid/content/Context;

.field final synthetic b:Ljava/lang/String;

.field final synthetic c:Lcom/amap/api/col/s/x2;


# direct methods
.method constructor <init>(Landroid/content/Context;Ljava/lang/String;Lcom/amap/api/col/s/x2;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lcom/amap/api/col/s/j1$a;->a:Landroid/content/Context;

    .line 3
    iput-object p2, p0, Lcom/amap/api/col/s/j1$a;->b:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Lcom/amap/api/col/s/j1$a;->c:Lcom/amap/api/col/s/x2;

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 18

    .prologue
    .line 1
    move-object/from16 v1, p0

    .line 3
    :try_start_0
    const-class v2, Lcom/amap/api/col/s/j1;

    .line 5
    monitor-enter v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 6
    :try_start_1
    invoke-static {}, Lcom/amap/api/col/s/j1;->c()Ljava/lang/ref/WeakReference;

    .line 9
    move-result-object v0

    .line 10
    invoke-static {v0}, Lcom/amap/api/col/s/k2;->a(Ljava/lang/ref/WeakReference;)Lcom/amap/api/col/s/e2;

    .line 13
    move-result-object v4

    .line 14
    iget-object v3, v1, Lcom/amap/api/col/s/j1$a;->a:Landroid/content/Context;

    .line 16
    iget-object v5, v1, Lcom/amap/api/col/s/j1$a;->b:Ljava/lang/String;

    .line 18
    const-string v8, "1"

    .line 20
    const/16 v6, 0x3e8

    .line 22
    const v7, 0x3e8000

    .line 25
    invoke-static/range {v3 .. v8}, Lcom/amap/api/col/s/k2;->c(Landroid/content/Context;Lcom/amap/api/col/s/e2;Ljava/lang/String;IILjava/lang/String;)V

    .line 28
    iget-object v0, v1, Lcom/amap/api/col/s/j1$a;->c:Lcom/amap/api/col/s/x2;

    .line 30
    iput-object v0, v4, Lcom/amap/api/col/s/e2;->f:Lcom/amap/api/col/s/x2;

    .line 32
    iget-object v0, v4, Lcom/amap/api/col/s/e2;->g:Lcom/amap/api/col/s/r2;

    .line 34
    if-nez v0, :cond_0

    .line 36
    new-instance v0, Lcom/amap/api/col/s/o2;

    .line 38
    new-instance v5, Lcom/amap/api/col/s/n2;

    .line 40
    iget-object v6, v1, Lcom/amap/api/col/s/j1$a;->a:Landroid/content/Context;

    .line 42
    new-instance v7, Lcom/amap/api/col/s/s2;

    .line 44
    invoke-direct {v7}, Lcom/amap/api/col/s/r2;-><init>()V

    .line 47
    new-instance v8, Lcom/amap/api/col/s/o1;

    .line 49
    new-instance v3, Lcom/amap/api/col/s/q1;

    .line 51
    new-instance v9, Lcom/amap/api/col/s/r1;

    .line 53
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 56
    invoke-direct {v3, v9}, Lcom/amap/api/col/s/p1;-><init>(Lcom/amap/api/col/s/p1;)V

    .line 59
    invoke-direct {v8, v3}, Lcom/amap/api/col/s/p1;-><init>(Lcom/amap/api/col/s/p1;)V

    .line 62
    const-string v9, "QImtleSI6IiVzIiwicGxhdGZvcm0iOiJhbmRyb2lkIiwiZGl1IjoiJXMiLCJhZGl1IjoiJXMiLCJwa2ciOiIlcyIsIm1vZGVsIjoiJXMiLCJhcHBuYW1lIjoiJXMiLCJhcHB2ZXJzaW9uIjoiJXMiLCJzeXN2ZXJzaW9uIjoiJXMi"

    .line 64
    invoke-static {v6}, Lcom/amap/api/col/s/k0;->i(Landroid/content/Context;)Ljava/lang/String;

    .line 67
    move-result-object v10

    .line 68
    iget-object v3, v1, Lcom/amap/api/col/s/j1$a;->a:Landroid/content/Context;

    .line 70
    invoke-static {v3}, Lcom/amap/api/col/s/o0;->V(Landroid/content/Context;)Ljava/lang/String;

    .line 73
    move-result-object v11

    .line 74
    iget-object v3, v1, Lcom/amap/api/col/s/j1$a;->a:Landroid/content/Context;

    .line 76
    invoke-static {v3}, Lcom/amap/api/col/s/o0;->U(Landroid/content/Context;)Ljava/lang/String;

    .line 79
    move-result-object v12

    .line 80
    iget-object v3, v1, Lcom/amap/api/col/s/j1$a;->a:Landroid/content/Context;

    .line 82
    invoke-static {v3}, Lcom/amap/api/col/s/k0;->f(Landroid/content/Context;)Ljava/lang/String;

    .line 85
    move-result-object v13

    .line 86
    sget-object v14, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 88
    iget-object v3, v1, Lcom/amap/api/col/s/j1$a;->a:Landroid/content/Context;

    .line 90
    invoke-static {v3}, Lcom/amap/api/col/s/k0;->d(Landroid/content/Context;)Ljava/lang/String;

    .line 93
    move-result-object v15

    .line 94
    iget-object v3, v1, Lcom/amap/api/col/s/j1$a;->a:Landroid/content/Context;

    .line 96
    invoke-static {v3}, Lcom/amap/api/col/s/k0;->g(Landroid/content/Context;)Ljava/lang/String;

    .line 99
    move-result-object v16

    .line 100
    sget-object v17, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    .line 102
    filled-new-array/range {v10 .. v17}, [Ljava/lang/Object;

    .line 105
    move-result-object v10

    .line 106
    invoke-direct/range {v5 .. v10}, Lcom/amap/api/col/s/n2;-><init>(Landroid/content/Context;Lcom/amap/api/col/s/r2;Lcom/amap/api/col/s/p1;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 109
    invoke-direct {v0, v5}, Lcom/amap/api/col/s/o2;-><init>(Lcom/amap/api/col/s/r2;)V

    .line 112
    iput-object v0, v4, Lcom/amap/api/col/s/e2;->g:Lcom/amap/api/col/s/r2;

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
    iput v0, v4, Lcom/amap/api/col/s/e2;->h:I

    .line 122
    invoke-static {v4}, Lcom/amap/api/col/s/f2;->a(Lcom/amap/api/col/s/e2;)I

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
    invoke-static {v0, v2, v3}, Lcom/amap/api/col/s/i1;->o(Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;)V

    .line 137
    return-void
.end method
