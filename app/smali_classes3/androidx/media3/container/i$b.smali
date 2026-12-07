.class public final Landroidx/media3/container/i$b;
.super Ljava/lang/Object;
.source "ObuParser.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/media3/container/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# static fields
.field private static final b:I = 0x4

.field private static final c:I = 0x0

.field private static final d:I = 0x2

.field private static final e:I = 0x3


# instance fields
.field private final a:Z


# direct methods
.method private constructor <init>(Landroidx/media3/container/i$e;Landroidx/media3/container/i$d;)V
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroidx/media3/container/i$c;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iget v0, p2, Landroidx/media3/container/i$d;->a:I

    .line 6
    const/4 v1, 0x6

    .line 7
    const/4 v2, 0x0

    .line 8
    const/4 v3, 0x3

    .line 9
    const/4 v4, 0x1

    .line 10
    if-eq v0, v1, :cond_1

    .line 12
    if-ne v0, v3, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    move v0, v2

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    :goto_0
    move v0, v4

    .line 18
    :goto_1
    invoke-static {v0}, Lcom/google/common/base/j0;->d(Z)V

    .line 21
    iget-object v0, p2, Landroidx/media3/container/i$d;->b:Ljava/nio/ByteBuffer;

    .line 23
    invoke-virtual {v0}, Ljava/nio/Buffer;->remaining()I

    .line 26
    move-result v0

    .line 27
    const/4 v1, 0x4

    .line 28
    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    .line 31
    move-result v0

    .line 32
    new-array v1, v0, [B

    .line 34
    iget-object p2, p2, Landroidx/media3/container/i$d;->b:Ljava/nio/ByteBuffer;

    .line 36
    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->asReadOnlyBuffer()Ljava/nio/ByteBuffer;

    .line 39
    move-result-object p2

    .line 40
    invoke-virtual {p2, v1}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    .line 43
    new-instance p2, Landroidx/media3/common/util/r0;

    .line 45
    invoke-direct {p2, v1, v0}, Landroidx/media3/common/util/r0;-><init>([BI)V

    .line 48
    iget-boolean v0, p1, Landroidx/media3/container/i$e;->a:Z

    .line 50
    invoke-static {v0}, Landroidx/media3/container/i;->b(Z)V

    .line 53
    invoke-virtual {p2}, Landroidx/media3/common/util/r0;->g()Z

    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_2

    .line 59
    iput-boolean v2, p0, Landroidx/media3/container/i$b;->a:Z

    .line 61
    return-void

    .line 62
    :cond_2
    const/4 v0, 0x2

    .line 63
    invoke-virtual {p2, v0}, Landroidx/media3/common/util/r0;->h(I)I

    .line 66
    move-result v1

    .line 67
    invoke-virtual {p2}, Landroidx/media3/common/util/r0;->g()Z

    .line 70
    move-result v5

    .line 71
    iget-boolean v6, p1, Landroidx/media3/container/i$e;->b:Z

    .line 73
    invoke-static {v6}, Landroidx/media3/container/i;->b(Z)V

    .line 76
    if-nez v5, :cond_3

    .line 78
    iput-boolean v4, p0, Landroidx/media3/container/i$b;->a:Z

    .line 80
    return-void

    .line 81
    :cond_3
    if-eq v1, v3, :cond_5

    .line 83
    if-nez v1, :cond_4

    .line 85
    goto :goto_2

    .line 86
    :cond_4
    invoke-virtual {p2}, Landroidx/media3/common/util/r0;->g()Z

    .line 89
    move-result v5

    .line 90
    goto :goto_3

    .line 91
    :cond_5
    :goto_2
    move v5, v4

    .line 92
    :goto_3
    invoke-virtual {p2}, Landroidx/media3/common/util/r0;->r()V

    .line 95
    iget-boolean v6, p1, Landroidx/media3/container/i$e;->d:Z

    .line 97
    xor-int/2addr v6, v4

    .line 98
    invoke-static {v6}, Landroidx/media3/container/i;->b(Z)V

    .line 101
    invoke-virtual {p2}, Landroidx/media3/common/util/r0;->g()Z

    .line 104
    move-result v6

    .line 105
    if-eqz v6, :cond_6

    .line 107
    iget-boolean v6, p1, Landroidx/media3/container/i$e;->e:Z

    .line 109
    xor-int/2addr v6, v4

    .line 110
    invoke-static {v6}, Landroidx/media3/container/i;->b(Z)V

    .line 113
    invoke-virtual {p2}, Landroidx/media3/common/util/r0;->r()V

    .line 116
    :cond_6
    iget-boolean v6, p1, Landroidx/media3/container/i$e;->c:Z

    .line 118
    invoke-static {v6}, Landroidx/media3/container/i;->b(Z)V

    .line 121
    if-eq v1, v3, :cond_7

    .line 123
    invoke-virtual {p2}, Landroidx/media3/common/util/r0;->r()V

    .line 126
    :cond_7
    iget p1, p1, Landroidx/media3/container/i$e;->f:I

    .line 128
    invoke-virtual {p2, p1}, Landroidx/media3/common/util/r0;->s(I)V

    .line 131
    if-eq v1, v0, :cond_8

    .line 133
    if-eqz v1, :cond_8

    .line 135
    if-nez v5, :cond_8

    .line 137
    invoke-virtual {p2, v3}, Landroidx/media3/common/util/r0;->s(I)V

    .line 140
    :cond_8
    if-eq v1, v3, :cond_a

    .line 142
    if-nez v1, :cond_9

    .line 144
    goto :goto_4

    .line 145
    :cond_9
    const/16 p1, 0x8

    .line 147
    invoke-virtual {p2, p1}, Landroidx/media3/common/util/r0;->h(I)I

    .line 150
    move-result p1

    .line 151
    goto :goto_5

    .line 152
    :cond_a
    :goto_4
    const/16 p1, 0xff

    .line 154
    :goto_5
    if-eqz p1, :cond_b

    .line 156
    move v2, v4

    .line 157
    :cond_b
    iput-boolean v2, p0, Landroidx/media3/container/i$b;->a:Z

    .line 159
    return-void
.end method

.method public static b(Landroidx/media3/container/i$e;Landroidx/media3/container/i$d;)Landroidx/media3/container/i$b;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .prologue
    .line 1
    :try_start_0
    new-instance v0, Landroidx/media3/container/i$b;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/media3/container/i$b;-><init>(Landroidx/media3/container/i$e;Landroidx/media3/container/i$d;)V
    :try_end_0
    .catch Landroidx/media3/container/i$c; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    return-object v0

    .line 7
    :catch_0
    const/4 p0, 0x0

    .line 8
    return-object p0
.end method


# virtual methods
.method public a()Z
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/media3/container/i$b;->a:Z

    .line 3
    return v0
.end method
