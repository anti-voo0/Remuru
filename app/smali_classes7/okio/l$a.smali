.class public final Lokio/l$a;
.super Ljava/lang/Object;
.source "Buffer.kt"

# interfaces
.implements Ljava/io/Closeable;
.implements Ljava/lang/AutoCloseable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lokio/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Buffer.kt\nokio/Buffer$UnsafeCursor\n+ 2 Buffer.kt\nokio/internal/-Buffer\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,643:1\n1567#2:644\n1568#2:646\n1572#2:647\n1573#2,68:649\n1644#2:717\n1645#2,32:719\n1677#2,18:752\n1698#2:770\n1699#2,18:772\n1721#2:790\n1723#2,7:792\n1#3:645\n1#3:648\n1#3:718\n1#3:771\n1#3:791\n86#4:751\n*S KotlinDebug\n*F\n+ 1 Buffer.kt\nokio/Buffer$UnsafeCursor\n*L\n630#1:644\n630#1:646\n632#1:647\n632#1:649,68\n634#1:717\n634#1:719,32\n634#1:752,18\n636#1:770\n636#1:772,18\n639#1:790\n639#1:792,7\n630#1:645\n632#1:648\n634#1:718\n636#1:771\n639#1:791\n634#1:751\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\t\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0010\u0012\n\u0002\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0015\u0010\u000c\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0003R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00138\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0018R$\u0010\u001f\u001a\u0004\u0018\u00010\u001a8\u0000@\u0000X\u0080\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0005\u0010\u001b\u001a\u0004\u0008\u0017\u0010\u001c\"\u0004\u0008\u001d\u0010\u001eR\u0016\u0010\u0008\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000c\u0010 R\u0018\u0010#\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\"R\u0016\u0010%\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001d\u0010$R\u0016\u0010\'\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0006\n\u0004\u0008&\u0010$\u00a8\u0006("
    }
    d2 = {
        "Lokio/l$a;",
        "Ljava/io/Closeable;",
        "<init>",
        "()V",
        "",
        "c",
        "()I",
        "",
        "offset",
        "e",
        "(J)I",
        "newSize",
        "d",
        "(J)J",
        "minByteCount",
        "a",
        "(I)J",
        "",
        "close",
        "Lokio/l;",
        "Lokio/l;",
        "buffer",
        "",
        "b",
        "Z",
        "readWrite",
        "Lokio/x0;",
        "Lokio/x0;",
        "()Lokio/x0;",
        "f",
        "(Lokio/x0;)V",
        "segment",
        "J",
        "",
        "[B",
        "data",
        "I",
        "start",
        "g",
        "end",
        "okio"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nBuffer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Buffer.kt\nokio/Buffer$UnsafeCursor\n+ 2 Buffer.kt\nokio/internal/-Buffer\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Util.kt\nokio/-SegmentedByteString\n*L\n1#1,643:1\n1567#2:644\n1568#2:646\n1572#2:647\n1573#2,68:649\n1644#2:717\n1645#2,32:719\n1677#2,18:752\n1698#2:770\n1699#2,18:772\n1721#2:790\n1723#2,7:792\n1#3:645\n1#3:648\n1#3:718\n1#3:771\n1#3:791\n86#4:751\n*S KotlinDebug\n*F\n+ 1 Buffer.kt\nokio/Buffer$UnsafeCursor\n*L\n630#1:644\n630#1:646\n632#1:647\n632#1:649,68\n634#1:717\n634#1:719,32\n634#1:752,18\n636#1:770\n636#1:772,18\n639#1:790\n639#1:792,7\n630#1:645\n632#1:648\n634#1:718\n636#1:771\n639#1:791\n634#1:751\n*E\n"
    }
.end annotation


# instance fields
.field public a:Lokio/l;
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field public b:Z
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation
.end field

.field private c:Lokio/x0;
    .annotation build Lqd/m;
    .end annotation
.end field

.field public d:J
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation
.end field

.field public e:[B
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field public f:I
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation
.end field

.field public g:I
    .annotation build Lkotlin/jvm/JvmField;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const-wide/16 v0, -0x1

    .line 6
    iput-wide v0, p0, Lokio/l$a;->d:J

    .line 8
    const/4 v0, -0x1

    .line 9
    iput v0, p0, Lokio/l$a;->f:I

    .line 11
    iput v0, p0, Lokio/l$a;->g:I

    .line 13
    return-void
.end method


# virtual methods
.method public final a(I)J
    .locals 9

    .prologue
    .line 1
    if-lez p1, :cond_3

    .line 3
    const/16 v0, 0x2000

    .line 5
    if-gt p1, v0, :cond_2

    .line 7
    iget-object v1, p0, Lokio/l$a;->a:Lokio/l;

    .line 9
    if-eqz v1, :cond_1

    .line 11
    iget-boolean v2, p0, Lokio/l$a;->b:Z

    .line 13
    if-eqz v2, :cond_0

    .line 15
    invoke-virtual {v1}, Lokio/l;->size()J

    .line 18
    move-result-wide v2

    .line 19
    invoke-virtual {v1, p1}, Lokio/l;->g0(I)Lokio/x0;

    .line 22
    move-result-object p1

    .line 23
    iget v4, p1, Lokio/x0;->c:I

    .line 25
    rsub-int v4, v4, 0x2000

    .line 27
    iput v0, p1, Lokio/x0;->c:I

    .line 29
    int-to-long v5, v4

    .line 30
    add-long v7, v2, v5

    .line 32
    invoke-virtual {v1, v7, v8}, Lokio/l;->a0(J)V

    .line 35
    iput-object p1, p0, Lokio/l$a;->c:Lokio/x0;

    .line 37
    iput-wide v2, p0, Lokio/l$a;->d:J

    .line 39
    iget-object p1, p1, Lokio/x0;->a:[B

    .line 41
    iput-object p1, p0, Lokio/l$a;->e:[B

    .line 43
    rsub-int p1, v4, 0x2000

    .line 45
    iput p1, p0, Lokio/l$a;->f:I

    .line 47
    iput v0, p0, Lokio/l$a;->g:I

    .line 49
    return-wide v5

    .line 50
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 52
    const-string v0, "expandBuffer() only permitted for read/write buffers"

    .line 54
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 57
    throw p1

    .line 58
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 60
    const-string v0, "not attached to a buffer"

    .line 62
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 65
    throw p1

    .line 66
    :cond_2
    const-string v0, "minByteCount > Segment.SIZE: "

    .line 68
    invoke-static {v0, p1}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 71
    move-result-object p1

    .line 72
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 74
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 77
    move-result-object p1

    .line 78
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 81
    throw v0

    .line 82
    :cond_3
    const-string v0, "minByteCount <= 0: "

    .line 84
    invoke-static {v0, p1}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 87
    move-result-object p1

    .line 88
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 90
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 93
    move-result-object p1

    .line 94
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 97
    throw v0
.end method

.method public final b()Lokio/x0;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lokio/l$a;->c:Lokio/x0;

    .line 3
    return-object v0
.end method

.method public final c()I
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Lokio/l$a;->d:J

    .line 3
    iget-object v2, p0, Lokio/l$a;->a:Lokio/l;

    .line 5
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 8
    invoke-virtual {v2}, Lokio/l;->size()J

    .line 11
    move-result-wide v2

    .line 12
    cmp-long v0, v0, v2

    .line 14
    if-eqz v0, :cond_1

    .line 16
    iget-wide v0, p0, Lokio/l$a;->d:J

    .line 18
    const-wide/16 v2, -0x1

    .line 20
    cmp-long v2, v0, v2

    .line 22
    if-nez v2, :cond_0

    .line 24
    const-wide/16 v0, 0x0

    .line 26
    :goto_0
    invoke-virtual {p0, v0, v1}, Lokio/l$a;->e(J)I

    .line 29
    move-result v0

    .line 30
    return v0

    .line 31
    :cond_0
    iget v2, p0, Lokio/l$a;->g:I

    .line 33
    iget v3, p0, Lokio/l$a;->f:I

    .line 35
    sub-int/2addr v2, v3

    .line 36
    int-to-long v2, v2

    .line 37
    add-long/2addr v0, v2

    .line 38
    goto :goto_0

    .line 39
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 41
    const-string v1, "no more bytes"

    .line 43
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 46
    throw v0
.end method

.method public close()V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lokio/l$a;->a:Lokio/l;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Lokio/l$a;->a:Lokio/l;

    .line 8
    iput-object v0, p0, Lokio/l$a;->c:Lokio/x0;

    .line 10
    const-wide/16 v1, -0x1

    .line 12
    iput-wide v1, p0, Lokio/l$a;->d:J

    .line 14
    iput-object v0, p0, Lokio/l$a;->e:[B

    .line 16
    const/4 v0, -0x1

    .line 17
    iput v0, p0, Lokio/l$a;->f:I

    .line 19
    iput v0, p0, Lokio/l$a;->g:I

    .line 21
    return-void

    .line 22
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 24
    const-string v1, "not attached to a buffer"

    .line 26
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    throw v0
.end method

.method public final d(J)J
    .locals 14

    .prologue
    .line 1
    move-wide v0, p1

    .line 2
    iget-object v2, p0, Lokio/l$a;->a:Lokio/l;

    .line 4
    if-eqz v2, :cond_7

    .line 6
    iget-boolean v3, p0, Lokio/l$a;->b:Z

    .line 8
    if-eqz v3, :cond_6

    .line 10
    invoke-virtual {v2}, Lokio/l;->size()J

    .line 13
    move-result-wide v3

    .line 14
    cmp-long v5, v0, v3

    .line 16
    const-wide/16 v6, 0x0

    .line 18
    if-gtz v5, :cond_3

    .line 20
    cmp-long v5, v0, v6

    .line 22
    if-ltz v5, :cond_2

    .line 24
    sub-long v8, v3, v0

    .line 26
    :goto_0
    cmp-long v5, v8, v6

    .line 28
    if-lez v5, :cond_1

    .line 30
    iget-object v5, v2, Lokio/l;->a:Lokio/x0;

    .line 32
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 35
    iget-object v5, v5, Lokio/x0;->g:Lokio/x0;

    .line 37
    invoke-static {v5}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 40
    iget v10, v5, Lokio/x0;->c:I

    .line 42
    iget v11, v5, Lokio/x0;->b:I

    .line 44
    sub-int v11, v10, v11

    .line 46
    int-to-long v11, v11

    .line 47
    cmp-long v13, v11, v8

    .line 49
    if-gtz v13, :cond_0

    .line 51
    invoke-virtual {v5}, Lokio/x0;->b()Lokio/x0;

    .line 54
    move-result-object v10

    .line 55
    iput-object v10, v2, Lokio/l;->a:Lokio/x0;

    .line 57
    invoke-static {v5}, Lokio/y0;->d(Lokio/x0;)V

    .line 60
    sub-long/2addr v8, v11

    .line 61
    goto :goto_0

    .line 62
    :cond_0
    long-to-int v6, v8

    .line 63
    sub-int/2addr v10, v6

    .line 64
    iput v10, v5, Lokio/x0;->c:I

    .line 66
    :cond_1
    const/4 v5, 0x0

    .line 67
    iput-object v5, p0, Lokio/l$a;->c:Lokio/x0;

    .line 69
    iput-wide v0, p0, Lokio/l$a;->d:J

    .line 71
    iput-object v5, p0, Lokio/l$a;->e:[B

    .line 73
    const/4 v5, -0x1

    .line 74
    iput v5, p0, Lokio/l$a;->f:I

    .line 76
    iput v5, p0, Lokio/l$a;->g:I

    .line 78
    goto :goto_2

    .line 79
    :cond_2
    const-string v2, "newSize < 0: "

    .line 81
    invoke-static {v2, v0, v1}, Landroidx/camera/camera2/internal/u;->a(Ljava/lang/String;J)Ljava/lang/String;

    .line 84
    move-result-object v0

    .line 85
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 87
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 90
    move-result-object v0

    .line 91
    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 94
    throw v1

    .line 95
    :cond_3
    if-lez v5, :cond_5

    .line 97
    sub-long v8, v0, v3

    .line 99
    const/4 v5, 0x1

    .line 100
    move v10, v5

    .line 101
    :goto_1
    cmp-long v11, v8, v6

    .line 103
    if-lez v11, :cond_5

    .line 105
    invoke-virtual {v2, v5}, Lokio/l;->g0(I)Lokio/x0;

    .line 108
    move-result-object v11

    .line 109
    iget v12, v11, Lokio/x0;->c:I

    .line 111
    rsub-int v12, v12, 0x2000

    .line 113
    int-to-long v12, v12

    .line 114
    invoke-static {v8, v9, v12, v13}, Ljava/lang/Math;->min(JJ)J

    .line 117
    move-result-wide v12

    .line 118
    long-to-int v12, v12

    .line 119
    iget v13, v11, Lokio/x0;->c:I

    .line 121
    add-int/2addr v13, v12

    .line 122
    iput v13, v11, Lokio/x0;->c:I

    .line 124
    int-to-long v5, v12

    .line 125
    sub-long/2addr v8, v5

    .line 126
    if-eqz v10, :cond_4

    .line 128
    iput-object v11, p0, Lokio/l$a;->c:Lokio/x0;

    .line 130
    iput-wide v3, p0, Lokio/l$a;->d:J

    .line 132
    iget-object v5, v11, Lokio/x0;->a:[B

    .line 134
    iput-object v5, p0, Lokio/l$a;->e:[B

    .line 136
    sub-int v5, v13, v12

    .line 138
    iput v5, p0, Lokio/l$a;->f:I

    .line 140
    iput v13, p0, Lokio/l$a;->g:I

    .line 142
    const/4 v10, 0x0

    .line 143
    :cond_4
    const/4 v5, 0x1

    .line 144
    const-wide/16 v6, 0x0

    .line 146
    goto :goto_1

    .line 147
    :cond_5
    :goto_2
    invoke-virtual {v2, v0, v1}, Lokio/l;->a0(J)V

    .line 150
    return-wide v3

    .line 151
    :cond_6
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 153
    const-string v1, "resizeBuffer() only permitted for read/write buffers"

    .line 155
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 158
    throw v0

    .line 159
    :cond_7
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 161
    const-string v1, "not attached to a buffer"

    .line 163
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 166
    throw v0
.end method

.method public final e(J)I
    .locals 11

    .prologue
    .line 1
    iget-object v0, p0, Lokio/l$a;->a:Lokio/l;

    .line 3
    if-eqz v0, :cond_a

    .line 5
    const-wide/16 v1, -0x1

    .line 7
    cmp-long v1, p1, v1

    .line 9
    if-ltz v1, :cond_9

    .line 11
    invoke-virtual {v0}, Lokio/l;->size()J

    .line 14
    move-result-wide v2

    .line 15
    cmp-long v2, p1, v2

    .line 17
    if-gtz v2, :cond_9

    .line 19
    if-eqz v1, :cond_8

    .line 21
    invoke-virtual {v0}, Lokio/l;->size()J

    .line 24
    move-result-wide v1

    .line 25
    cmp-long v1, p1, v1

    .line 27
    if-nez v1, :cond_0

    .line 29
    goto/16 :goto_3

    .line 31
    :cond_0
    invoke-virtual {v0}, Lokio/l;->size()J

    .line 34
    move-result-wide v1

    .line 35
    iget-object v3, v0, Lokio/l;->a:Lokio/x0;

    .line 37
    iget-object v4, p0, Lokio/l$a;->c:Lokio/x0;

    .line 39
    const-wide/16 v5, 0x0

    .line 41
    if-eqz v4, :cond_2

    .line 43
    iget-wide v7, p0, Lokio/l$a;->d:J

    .line 45
    iget v9, p0, Lokio/l$a;->f:I

    .line 47
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 50
    iget v4, v4, Lokio/x0;->b:I

    .line 52
    sub-int/2addr v9, v4

    .line 53
    int-to-long v9, v9

    .line 54
    sub-long/2addr v7, v9

    .line 55
    cmp-long v4, v7, p1

    .line 57
    if-lez v4, :cond_1

    .line 59
    iget-object v1, p0, Lokio/l$a;->c:Lokio/x0;

    .line 61
    move-object v4, v3

    .line 62
    move-object v3, v1

    .line 63
    move-wide v1, v7

    .line 64
    goto :goto_0

    .line 65
    :cond_1
    iget-object v4, p0, Lokio/l$a;->c:Lokio/x0;

    .line 67
    move-wide v5, v7

    .line 68
    goto :goto_0

    .line 69
    :cond_2
    move-object v4, v3

    .line 70
    :goto_0
    sub-long v7, v1, p1

    .line 72
    sub-long v9, p1, v5

    .line 74
    cmp-long v7, v7, v9

    .line 76
    if-lez v7, :cond_3

    .line 78
    :goto_1
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 81
    iget v1, v4, Lokio/x0;->c:I

    .line 83
    iget v2, v4, Lokio/x0;->b:I

    .line 85
    sub-int v3, v1, v2

    .line 87
    int-to-long v7, v3

    .line 88
    add-long/2addr v7, v5

    .line 89
    cmp-long v3, p1, v7

    .line 91
    if-ltz v3, :cond_5

    .line 93
    sub-int/2addr v1, v2

    .line 94
    int-to-long v1, v1

    .line 95
    add-long/2addr v5, v1

    .line 96
    iget-object v4, v4, Lokio/x0;->f:Lokio/x0;

    .line 98
    goto :goto_1

    .line 99
    :cond_3
    :goto_2
    cmp-long v4, v1, p1

    .line 101
    if-lez v4, :cond_4

    .line 103
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 106
    iget-object v3, v3, Lokio/x0;->g:Lokio/x0;

    .line 108
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 111
    iget v4, v3, Lokio/x0;->c:I

    .line 113
    iget v5, v3, Lokio/x0;->b:I

    .line 115
    sub-int/2addr v4, v5

    .line 116
    int-to-long v4, v4

    .line 117
    sub-long/2addr v1, v4

    .line 118
    goto :goto_2

    .line 119
    :cond_4
    move-wide v5, v1

    .line 120
    move-object v4, v3

    .line 121
    :cond_5
    iget-boolean v1, p0, Lokio/l$a;->b:Z

    .line 123
    if-eqz v1, :cond_7

    .line 125
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 128
    iget-boolean v1, v4, Lokio/x0;->d:Z

    .line 130
    if-eqz v1, :cond_7

    .line 132
    invoke-virtual {v4}, Lokio/x0;->f()Lokio/x0;

    .line 135
    move-result-object v1

    .line 136
    iget-object v2, v0, Lokio/l;->a:Lokio/x0;

    .line 138
    if-ne v2, v4, :cond_6

    .line 140
    iput-object v1, v0, Lokio/l;->a:Lokio/x0;

    .line 142
    :cond_6
    invoke-virtual {v4, v1}, Lokio/x0;->c(Lokio/x0;)Lokio/x0;

    .line 145
    iget-object v0, v1, Lokio/x0;->g:Lokio/x0;

    .line 147
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 150
    invoke-virtual {v0}, Lokio/x0;->b()Lokio/x0;

    .line 153
    move-object v4, v1

    .line 154
    :cond_7
    iput-object v4, p0, Lokio/l$a;->c:Lokio/x0;

    .line 156
    iput-wide p1, p0, Lokio/l$a;->d:J

    .line 158
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 161
    iget-object v0, v4, Lokio/x0;->a:[B

    .line 163
    iput-object v0, p0, Lokio/l$a;->e:[B

    .line 165
    iget v0, v4, Lokio/x0;->b:I

    .line 167
    sub-long/2addr p1, v5

    .line 168
    long-to-int p1, p1

    .line 169
    add-int/2addr v0, p1

    .line 170
    iput v0, p0, Lokio/l$a;->f:I

    .line 172
    iget p1, v4, Lokio/x0;->c:I

    .line 174
    iput p1, p0, Lokio/l$a;->g:I

    .line 176
    sub-int/2addr p1, v0

    .line 177
    return p1

    .line 178
    :cond_8
    :goto_3
    const/4 v0, 0x0

    .line 179
    iput-object v0, p0, Lokio/l$a;->c:Lokio/x0;

    .line 181
    iput-wide p1, p0, Lokio/l$a;->d:J

    .line 183
    iput-object v0, p0, Lokio/l$a;->e:[B

    .line 185
    const/4 p1, -0x1

    .line 186
    iput p1, p0, Lokio/l$a;->f:I

    .line 188
    iput p1, p0, Lokio/l$a;->g:I

    .line 190
    return p1

    .line 191
    :cond_9
    new-instance v1, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 193
    const-string v2, "offset="

    .line 195
    const-string v3, " > size="

    .line 197
    invoke-static {v2, p1, p2, v3}, Landroidx/compose/runtime/snapshots/p0;->a(Ljava/lang/String;JLjava/lang/String;)Ljava/lang/StringBuilder;

    .line 200
    move-result-object p1

    .line 201
    invoke-virtual {v0}, Lokio/l;->size()J

    .line 204
    move-result-wide v2

    .line 205
    invoke-virtual {p1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 208
    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 211
    move-result-object p1

    .line 212
    invoke-direct {v1, p1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    .line 215
    throw v1

    .line 216
    :cond_a
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 218
    const-string p2, "not attached to a buffer"

    .line 220
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 223
    throw p1
.end method

.method public final f(Lokio/x0;)V
    .locals 0
    .param p1    # Lokio/x0;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lokio/l$a;->c:Lokio/x0;

    .line 3
    return-void
.end method
