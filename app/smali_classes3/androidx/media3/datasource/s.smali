.class public final Landroidx/media3/datasource/s;
.super Ljava/lang/Object;
.source "DataSourceBitmapLoader.java"

# interfaces
.implements Landroidx/media3/common/util/h;


# annotations
.annotation build Landroidx/media3/common/util/h1;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/media3/datasource/s$b;
    }
.end annotation


# static fields
.field public static final f:Lcom/google/common/base/s0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/common/base/s0<",
            "Lcom/google/common/util/concurrent/x1;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final a:Lcom/google/common/util/concurrent/x1;

.field private final b:Landroidx/media3/datasource/o$a;

.field private final c:Landroid/graphics/BitmapFactory$Options;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field private final d:I

.field private final e:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/media3/datasource/p;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    invoke-static {v0}, Lcom/google/common/base/t0;->b(Lcom/google/common/base/s0;)Lcom/google/common/base/s0;

    .line 9
    move-result-object v0

    .line 10
    sput-object v0, Landroidx/media3/datasource/s;->f:Lcom/google/common/base/s0;

    .line 12
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 2
    new-instance v0, Landroidx/media3/datasource/s$b;

    invoke-direct {v0, p1}, Landroidx/media3/datasource/s$b;-><init>(Landroid/content/Context;)V

    invoke-direct {p0, v0}, Landroidx/media3/datasource/s;-><init>(Landroidx/media3/datasource/s$b;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;I)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 3
    new-instance v0, Landroidx/media3/datasource/s$b;

    invoke-direct {v0, p1}, Landroidx/media3/datasource/s$b;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0, p2}, Landroidx/media3/datasource/s$b;->l(I)Landroidx/media3/datasource/s$b;

    invoke-direct {p0, v0}, Landroidx/media3/datasource/s;-><init>(Landroidx/media3/datasource/s$b;)V

    return-void
.end method

.method private constructor <init>(Landroidx/media3/datasource/s$b;)V
    .locals 2

    .prologue
    .line 12
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 13
    invoke-static {p1}, Landroidx/media3/datasource/s$b;->a(Landroidx/media3/datasource/s$b;)Landroidx/media3/datasource/o$a;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 14
    invoke-static {p1}, Landroidx/media3/datasource/s$b;->a(Landroidx/media3/datasource/s$b;)Landroidx/media3/datasource/o$a;

    move-result-object v0

    goto :goto_0

    .line 15
    :cond_0
    new-instance v0, Landroidx/media3/datasource/w$a;

    invoke-static {p1}, Landroidx/media3/datasource/s$b;->b(Landroidx/media3/datasource/s$b;)Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Landroidx/media3/datasource/w$a;-><init>(Landroid/content/Context;)V

    :goto_0
    iput-object v0, p0, Landroidx/media3/datasource/s;->b:Landroidx/media3/datasource/o$a;

    .line 16
    invoke-static {p1}, Landroidx/media3/datasource/s$b;->c(Landroidx/media3/datasource/s$b;)Lcom/google/common/util/concurrent/x1;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 17
    invoke-static {p1}, Landroidx/media3/datasource/s$b;->c(Landroidx/media3/datasource/s$b;)Lcom/google/common/util/concurrent/x1;

    move-result-object v0

    goto :goto_1

    .line 18
    :cond_1
    sget-object v0, Landroidx/media3/datasource/s;->f:Lcom/google/common/base/s0;

    invoke-interface {v0}, Lcom/google/common/base/s0;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/google/common/util/concurrent/x1;

    .line 19
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    :goto_1
    iput-object v0, p0, Landroidx/media3/datasource/s;->a:Lcom/google/common/util/concurrent/x1;

    .line 21
    invoke-static {p1}, Landroidx/media3/datasource/s$b;->d(Landroidx/media3/datasource/s$b;)Landroid/graphics/BitmapFactory$Options;

    move-result-object v0

    iput-object v0, p0, Landroidx/media3/datasource/s;->c:Landroid/graphics/BitmapFactory$Options;

    .line 22
    invoke-static {p1}, Landroidx/media3/datasource/s$b;->e(Landroidx/media3/datasource/s$b;)I

    move-result v0

    iput v0, p0, Landroidx/media3/datasource/s;->d:I

    .line 23
    invoke-static {p1}, Landroidx/media3/datasource/s$b;->f(Landroidx/media3/datasource/s$b;)Z

    move-result p1

    iput-boolean p1, p0, Landroidx/media3/datasource/s;->e:Z

    return-void
.end method

.method synthetic constructor <init>(Landroidx/media3/datasource/s$b;Landroidx/media3/datasource/s$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/datasource/s;-><init>(Landroidx/media3/datasource/s$b;)V

    return-void
.end method

.method public constructor <init>(Lcom/google/common/util/concurrent/x1;Landroidx/media3/datasource/o$a;)V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    const/4 v0, -0x1

    const/4 v1, 0x0

    .line 4
    invoke-direct {p0, p1, p2, v1, v0}, Landroidx/media3/datasource/s;-><init>(Lcom/google/common/util/concurrent/x1;Landroidx/media3/datasource/o$a;Landroid/graphics/BitmapFactory$Options;I)V

    return-void
.end method

.method public constructor <init>(Lcom/google/common/util/concurrent/x1;Landroidx/media3/datasource/o$a;Landroid/graphics/BitmapFactory$Options;)V
    .locals 1
    .param p3    # Landroid/graphics/BitmapFactory$Options;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    const/4 v0, -0x1

    .line 5
    invoke-direct {p0, p1, p2, p3, v0}, Landroidx/media3/datasource/s;-><init>(Lcom/google/common/util/concurrent/x1;Landroidx/media3/datasource/o$a;Landroid/graphics/BitmapFactory$Options;I)V

    return-void
.end method

.method public constructor <init>(Lcom/google/common/util/concurrent/x1;Landroidx/media3/datasource/o$a;Landroid/graphics/BitmapFactory$Options;I)V
    .locals 0
    .param p3    # Landroid/graphics/BitmapFactory$Options;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object p1, p0, Landroidx/media3/datasource/s;->a:Lcom/google/common/util/concurrent/x1;

    .line 8
    iput-object p2, p0, Landroidx/media3/datasource/s;->b:Landroidx/media3/datasource/o$a;

    .line 9
    iput-object p3, p0, Landroidx/media3/datasource/s;->c:Landroid/graphics/BitmapFactory$Options;

    .line 10
    iput p4, p0, Landroidx/media3/datasource/s;->d:I

    const/4 p1, 0x0

    .line 11
    iput-boolean p1, p0, Landroidx/media3/datasource/s;->e:Z

    return-void
.end method

.method public static synthetic e(Landroidx/media3/datasource/s;[B)Landroid/graphics/Bitmap;
    .locals 3

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/datasource/s;->e:Z

    .line 3
    array-length v1, p1

    .line 4
    iget-object v2, p0, Landroidx/media3/datasource/s;->c:Landroid/graphics/BitmapFactory$Options;

    .line 6
    iget p0, p0, Landroidx/media3/datasource/s;->d:I

    .line 8
    invoke-static {p1, v1, v2, p0}, Landroidx/media3/datasource/f;->a([BILandroid/graphics/BitmapFactory$Options;I)Landroid/graphics/Bitmap;

    .line 11
    move-result-object p0

    .line 12
    invoke-static {v0, p0}, Landroidx/media3/datasource/s;->i(ZLandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method

.method public static synthetic f()Lcom/google/common/util/concurrent/x1;
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {v0}, Lcom/google/common/util/concurrent/a2;->j(Ljava/util/concurrent/ExecutorService;)Lcom/google/common/util/concurrent/x1;

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public static synthetic g(Landroidx/media3/datasource/s;Landroid/net/Uri;)Landroid/graphics/Bitmap;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/s;->b:Landroidx/media3/datasource/o$a;

    .line 3
    invoke-interface {v0}, Landroidx/media3/datasource/o$a;->a()Landroidx/media3/datasource/o;

    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Landroidx/media3/datasource/s;->c:Landroid/graphics/BitmapFactory$Options;

    .line 9
    iget v2, p0, Landroidx/media3/datasource/s;->d:I

    .line 11
    iget-boolean p0, p0, Landroidx/media3/datasource/s;->e:Z

    .line 13
    invoke-static {v0, p1, v1, v2, p0}, Landroidx/media3/datasource/s;->h(Landroidx/media3/datasource/o;Landroid/net/Uri;Landroid/graphics/BitmapFactory$Options;IZ)Landroid/graphics/Bitmap;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method

.method private static h(Landroidx/media3/datasource/o;Landroid/net/Uri;Landroid/graphics/BitmapFactory$Options;IZ)Landroid/graphics/Bitmap;
    .locals 1
    .param p2    # Landroid/graphics/BitmapFactory$Options;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    new-instance v0, Landroidx/media3/datasource/v;

    .line 3
    invoke-direct {v0, p1}, Landroidx/media3/datasource/v;-><init>(Landroid/net/Uri;)V

    .line 6
    invoke-interface {p0, v0}, Landroidx/media3/datasource/o;->a(Landroidx/media3/datasource/v;)J

    .line 9
    invoke-static {p0}, Landroidx/media3/datasource/u;->c(Landroidx/media3/datasource/o;)[B

    .line 12
    move-result-object p1

    .line 13
    array-length v0, p1

    .line 14
    invoke-static {p1, v0, p2, p3}, Landroidx/media3/datasource/f;->a([BILandroid/graphics/BitmapFactory$Options;I)Landroid/graphics/Bitmap;

    .line 17
    move-result-object p1

    .line 18
    invoke-static {p4, p1}, Landroidx/media3/datasource/s;->i(ZLandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 21
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 22
    invoke-interface {p0}, Landroidx/media3/datasource/o;->close()V

    .line 25
    return-object p1

    .line 26
    :catchall_0
    move-exception p1

    .line 27
    invoke-interface {p0}, Landroidx/media3/datasource/o;->close()V

    .line 30
    throw p1
.end method

.method private static i(ZLandroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 0

    .prologue
    .line 1
    if-eqz p0, :cond_0

    .line 3
    invoke-static {p1}, Landroidx/media3/datasource/f;->b(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    .line 6
    move-result-object p0

    .line 7
    return-object p0

    .line 8
    :cond_0
    return-object p1
.end method


# virtual methods
.method public a([B)Lcom/google/common/util/concurrent/t1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([B)",
            "Lcom/google/common/util/concurrent/t1<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/s;->a:Lcom/google/common/util/concurrent/x1;

    .line 3
    new-instance v1, Landroidx/media3/datasource/q;

    .line 5
    invoke-direct {v1, p0, p1}, Landroidx/media3/datasource/q;-><init>(Landroidx/media3/datasource/s;[B)V

    .line 8
    invoke-interface {v0, v1}, Lcom/google/common/util/concurrent/x1;->submit(Ljava/util/concurrent/Callable;)Lcom/google/common/util/concurrent/t1;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public b(Ljava/lang/String;)Z
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/media3/common/util/r1;->n1(Ljava/lang/String;)Z

    .line 4
    move-result p1

    .line 5
    return p1
.end method

.method public d(Landroid/net/Uri;)Lcom/google/common/util/concurrent/t1;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            ")",
            "Lcom/google/common/util/concurrent/t1<",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/media3/datasource/s;->a:Lcom/google/common/util/concurrent/x1;

    .line 3
    new-instance v1, Landroidx/media3/datasource/r;

    .line 5
    invoke-direct {v1, p0, p1}, Landroidx/media3/datasource/r;-><init>(Landroidx/media3/datasource/s;Landroid/net/Uri;)V

    .line 8
    invoke-interface {v0, v1}, Lcom/google/common/util/concurrent/x1;->submit(Ljava/util/concurrent/Callable;)Lcom/google/common/util/concurrent/t1;

    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method
