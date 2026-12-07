.class final Landroidx/media3/common/p$d;
.super Ljava/lang/Object;
.source "BundleableByteArray.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/common/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "d"
.end annotation


# static fields
.field private static final b:I

.field private static final c:Ljava/lang/String;


# instance fields
.field private final a:Landroidx/media3/common/o;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    const-string v0, "bytes"

    sput-object v0, Landroidx/media3/common/p$d;->c:Ljava/lang/String;

    .line 1
    sget v0, Landroidx/media3/common/z;->r:I

    .line 3
    sput v0, Landroidx/media3/common/p$d;->b:I

    .line 5
    return-void
.end method

.method private constructor <init>([B)V
    .locals 7

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {}, Lcom/google/common/collect/k6;->s()Lcom/google/common/collect/k6$a;

    move-result-object v0

    .line 4
    array-length v1, p1

    sget v2, Landroidx/media3/common/p$d;->b:I

    invoke-static {v1, v2}, Landroidx/media3/common/util/r1;->q(II)I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    .line 5
    new-instance v3, Landroid/os/Bundle;

    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    .line 6
    sget v4, Landroidx/media3/common/p$d;->b:I

    mul-int v5, v2, v4

    add-int/2addr v4, v5

    .line 7
    array-length v6, p1

    invoke-static {v4, v6}, Ljava/lang/Math;->min(II)I

    move-result v4

    .line 8
    const-string v6, "bytes"

    invoke-static {p1, v5, v4}, Ljava/util/Arrays;->copyOfRange([BII)[B

    move-result-object v4

    invoke-virtual {v3, v6, v4}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    .line 9
    invoke-virtual {v0, v3}, Lcom/google/common/collect/k6$a;->j(Ljava/lang/Object;)Lcom/google/common/collect/k6$a;

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    .line 10
    :cond_0
    new-instance p1, Landroidx/media3/common/o;

    invoke-virtual {v0}, Lcom/google/common/collect/k6$a;->n()Lcom/google/common/collect/k6;

    move-result-object v0

    invoke-direct {p1, v0}, Landroidx/media3/common/o;-><init>(Ljava/util/List;)V

    iput-object p1, p0, Landroidx/media3/common/p$d;->a:Landroidx/media3/common/o;

    return-void
.end method

.method synthetic constructor <init>([BLandroidx/media3/common/p$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/common/p$d;-><init>([B)V

    return-void
.end method

.method static synthetic a(Landroidx/media3/common/p$d;Landroid/os/Bundle;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/media3/common/p$d;->d(Landroid/os/Bundle;)V

    .line 4
    return-void
.end method

.method static synthetic b(Landroid/os/Bundle;)[B
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/media3/common/p$d;->c(Landroid/os/Bundle;)[B

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static c(Landroid/os/Bundle;)[B
    .locals 9
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/media3/common/p;->c()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, v0}, Landroid/os/Bundle;->getBinder(Ljava/lang/String;)Landroid/os/IBinder;

    .line 8
    move-result-object p0

    .line 9
    const/4 v0, 0x0

    .line 10
    if-nez p0, :cond_0

    .line 12
    return-object v0

    .line 13
    :cond_0
    :try_start_0
    invoke-static {p0}, Landroidx/media3/common/o;->a(Landroid/os/IBinder;)Lcom/google/common/collect/k6;

    .line 16
    move-result-object p0
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->isEmpty()Z

    .line 20
    move-result v1

    .line 21
    if-eqz v1, :cond_1

    .line 23
    sget-object p0, Landroidx/media3/common/util/r1;->f:[B

    .line 25
    return-object p0

    .line 26
    :cond_1
    invoke-static {p0}, Lcom/google/common/collect/n7;->w(Ljava/lang/Iterable;)Ljava/lang/Object;

    .line 29
    move-result-object v1

    .line 30
    check-cast v1, Landroid/os/Bundle;

    .line 32
    const-string v2, "bytes"

    .line 34
    invoke-virtual {v1, v2}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    .line 37
    move-result-object v1

    .line 38
    if-nez v1, :cond_2

    .line 40
    return-object v0

    .line 41
    :cond_2
    invoke-virtual {p0}, Ljava/util/AbstractCollection;->size()I

    .line 44
    move-result v3

    .line 45
    add-int/lit8 v3, v3, -0x1

    .line 47
    sget v4, Landroidx/media3/common/p$d;->b:I

    .line 49
    mul-int v5, v3, v4

    .line 51
    array-length v6, v1

    .line 52
    add-int/2addr v5, v6

    .line 53
    new-array v5, v5, [B

    .line 55
    mul-int/2addr v4, v3

    .line 56
    array-length v6, v1

    .line 57
    const/4 v7, 0x0

    .line 58
    invoke-static {v1, v7, v5, v4, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 61
    move v1, v7

    .line 62
    :goto_0
    if-ge v1, v3, :cond_5

    .line 64
    invoke-interface {p0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 67
    move-result-object v4

    .line 68
    check-cast v4, Landroid/os/Bundle;

    .line 70
    invoke-virtual {v4, v2}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    .line 73
    move-result-object v4

    .line 74
    if-eqz v4, :cond_4

    .line 76
    array-length v6, v4

    .line 77
    sget v8, Landroidx/media3/common/p$d;->b:I

    .line 79
    if-eq v6, v8, :cond_3

    .line 81
    goto :goto_1

    .line 82
    :cond_3
    mul-int v6, v1, v8

    .line 84
    invoke-static {v4, v7, v5, v6, v8}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 87
    add-int/lit8 v1, v1, 0x1

    .line 89
    goto :goto_0

    .line 90
    :cond_4
    :goto_1
    return-object v0

    .line 91
    :cond_5
    return-object v5

    .line 92
    :catch_0
    move-exception p0

    .line 93
    const-string v1, "BundleableByteArray"

    .line 95
    const-string v2, "Failed to read byte array from bundle list retriever"

    .line 97
    invoke-static {v1, v2, p0}, Landroidx/media3/common/util/c0;->o(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 100
    return-object v0
.end method

.method private d(Landroid/os/Bundle;)V
    .locals 2

    .prologue
    .line 1
    invoke-static {}, Landroidx/media3/common/p;->c()Ljava/lang/String;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/media3/common/p$d;->a:Landroidx/media3/common/o;

    .line 7
    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->putBinder(Ljava/lang/String;Landroid/os/IBinder;)V

    .line 10
    return-void
.end method
