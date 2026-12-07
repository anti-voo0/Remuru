.class final Lcom/google/crypto/tink/shaded/protobuf/z$c;
.super Lcom/google/crypto/tink/shaded/protobuf/z;
.source "CodedInputStream.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/crypto/tink/shaded/protobuf/z;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "c"
.end annotation


# instance fields
.field private final i:Ljava/lang/Iterable;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Iterable<",
            "Ljava/nio/ByteBuffer;",
            ">;"
        }
    .end annotation
.end field

.field private final j:Ljava/util/Iterator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Iterator<",
            "Ljava/nio/ByteBuffer;",
            ">;"
        }
    .end annotation
.end field

.field private k:Ljava/nio/ByteBuffer;

.field private final l:Z

.field private m:Z

.field private n:I

.field private o:I

.field private p:I

.field private q:I

.field private r:I

.field private s:I

.field private t:J

.field private u:J

.field private v:J

.field private w:J


# direct methods
.method private constructor <init>(Ljava/lang/Iterable;IZ)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "inputBufs",
            "size",
            "immutableFlag"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "Ljava/nio/ByteBuffer;",
            ">;IZ)V"
        }
    .end annotation

    .prologue
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/z;-><init>(Lcom/google/crypto/tink/shaded/protobuf/z$a;)V

    const v0, 0x7fffffff

    .line 3
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->p:I

    .line 4
    iput p2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->n:I

    .line 5
    iput-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->i:Ljava/lang/Iterable;

    .line 6
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    iput-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->j:Ljava/util/Iterator;

    .line 7
    iput-boolean p3, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->l:Z

    const/4 p1, 0x0

    .line 8
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->r:I

    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->s:I

    if-nez p2, :cond_0

    .line 9
    sget-object p1, Lcom/google/crypto/tink/shaded/protobuf/r1;->f:Ljava/nio/ByteBuffer;

    iput-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->k:Ljava/nio/ByteBuffer;

    const-wide/16 p1, 0x0

    .line 10
    iput-wide p1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 11
    iput-wide p1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->u:J

    .line 12
    iput-wide p1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->w:J

    .line 13
    iput-wide p1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->v:J

    return-void

    .line 14
    :cond_0
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->u0()V

    return-void
.end method

.method synthetic constructor <init>(Ljava/lang/Iterable;IZLcom/google/crypto/tink/shaded/protobuf/z$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/google/crypto/tink/shaded/protobuf/z$c;-><init>(Ljava/lang/Iterable;IZ)V

    return-void
.end method

.method private n0()J
    .locals 4

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->w:J

    .line 3
    iget-wide v2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 5
    sub-long/2addr v0, v2

    .line 6
    return-wide v0
.end method

.method private o0()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->j:Ljava/util/Iterator;

    .line 3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->u0()V

    .line 12
    return-void

    .line 13
    :cond_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->n()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 16
    move-result-object v0

    .line 17
    throw v0
.end method

.method private p0([BII)V
    .locals 9
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x10
        }
        names = {
            "bytes",
            "offset",
            "length"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    if-ltz p3, :cond_1

    .line 3
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->r0()I

    .line 6
    move-result v0

    .line 7
    if-gt p3, v0, :cond_1

    .line 9
    move v0, p3

    .line 10
    :goto_0
    if-lez v0, :cond_2

    .line 12
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->n0()J

    .line 15
    move-result-wide v1

    .line 16
    const-wide/16 v3, 0x0

    .line 18
    cmp-long v1, v1, v3

    .line 20
    if-nez v1, :cond_0

    .line 22
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->o0()V

    .line 25
    :cond_0
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->n0()J

    .line 28
    move-result-wide v1

    .line 29
    long-to-int v1, v1

    .line 30
    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    .line 33
    move-result v1

    .line 34
    iget-wide v2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 36
    sub-int v4, p3, v0

    .line 38
    add-int/2addr v4, p2

    .line 39
    int-to-long v5, v4

    .line 40
    int-to-long v7, v1

    .line 41
    move-object v4, p1

    .line 42
    invoke-static/range {v2 .. v8}, Lcom/google/crypto/tink/shaded/protobuf/s4;->p(J[BJJ)V

    .line 45
    sub-int/2addr v0, v1

    .line 46
    iget-wide v1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 48
    add-long/2addr v1, v7

    .line 49
    iput-wide v1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    if-gtz p3, :cond_4

    .line 54
    if-nez p3, :cond_3

    .line 56
    :cond_2
    return-void

    .line 57
    :cond_3
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->h()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 60
    move-result-object p1

    .line 61
    throw p1

    .line 62
    :cond_4
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->n()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 65
    move-result-object p1

    .line 66
    throw p1
.end method

.method private q0()V
    .locals 3

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->n:I

    .line 3
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->o:I

    .line 5
    add-int/2addr v0, v1

    .line 6
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->n:I

    .line 8
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->s:I

    .line 10
    sub-int v1, v0, v1

    .line 12
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->p:I

    .line 14
    if-le v1, v2, :cond_0

    .line 16
    sub-int/2addr v1, v2

    .line 17
    iput v1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->o:I

    .line 19
    sub-int/2addr v0, v1

    .line 20
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->n:I

    .line 22
    return-void

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->o:I

    .line 26
    return-void
.end method

.method private r0()I
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->n:I

    .line 3
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->r:I

    .line 5
    sub-int/2addr v0, v1

    .line 6
    int-to-long v0, v0

    .line 7
    iget-wide v2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 9
    sub-long/2addr v0, v2

    .line 10
    iget-wide v2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->u:J

    .line 12
    add-long/2addr v0, v2

    .line 13
    long-to-int v0, v0

    .line 14
    return v0
.end method

.method private s0()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    const/16 v1, 0xa

    .line 4
    if-ge v0, v1, :cond_1

    .line 6
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->K()B

    .line 9
    move-result v1

    .line 10
    if-ltz v1, :cond_0

    .line 12
    return-void

    .line 13
    :cond_0
    add-int/lit8 v0, v0, 0x1

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->g()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 19
    move-result-object v0

    .line 20
    throw v0
.end method

.method private t0(II)Ljava/nio/ByteBuffer;
    .locals 3
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "begin",
            "end"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->k:Ljava/nio/ByteBuffer;

    .line 3
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    .line 6
    move-result v0

    .line 7
    iget-object v1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->k:Ljava/nio/ByteBuffer;

    .line 9
    invoke-virtual {v1}, Ljava/nio/Buffer;->limit()I

    .line 12
    move-result v1

    .line 13
    iget-object v2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->k:Ljava/nio/ByteBuffer;

    .line 15
    :try_start_0
    invoke-virtual {v2, p1}, Ljava/nio/Buffer;->position(I)Ljava/nio/Buffer;

    .line 18
    invoke-virtual {v2, p2}, Ljava/nio/Buffer;->limit(I)Ljava/nio/Buffer;

    .line 21
    iget-object p1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->k:Ljava/nio/ByteBuffer;

    .line 23
    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->slice()Ljava/nio/ByteBuffer;

    .line 26
    move-result-object p1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 27
    invoke-virtual {v2, v0}, Ljava/nio/Buffer;->position(I)Ljava/nio/Buffer;

    .line 30
    invoke-virtual {v2, v1}, Ljava/nio/Buffer;->limit(I)Ljava/nio/Buffer;

    .line 33
    return-object p1

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    goto :goto_0

    .line 36
    :catch_0
    :try_start_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->n()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 39
    move-result-object p1

    .line 40
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 41
    :goto_0
    invoke-virtual {v2, v0}, Ljava/nio/Buffer;->position(I)Ljava/nio/Buffer;

    .line 44
    invoke-virtual {v2, v1}, Ljava/nio/Buffer;->limit(I)Ljava/nio/Buffer;

    .line 47
    throw p1
.end method

.method private u0()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->j:Ljava/util/Iterator;

    .line 3
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/nio/ByteBuffer;

    .line 9
    iput-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->k:Ljava/nio/ByteBuffer;

    .line 11
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->r:I

    .line 13
    iget-wide v2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 15
    iget-wide v4, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->u:J

    .line 17
    sub-long/2addr v2, v4

    .line 18
    long-to-int v2, v2

    .line 19
    add-int/2addr v1, v2

    .line 20
    iput v1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->r:I

    .line 22
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    .line 25
    move-result v0

    .line 26
    int-to-long v0, v0

    .line 27
    iput-wide v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 29
    iput-wide v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->u:J

    .line 31
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->k:Ljava/nio/ByteBuffer;

    .line 33
    invoke-virtual {v0}, Ljava/nio/Buffer;->limit()I

    .line 36
    move-result v0

    .line 37
    int-to-long v0, v0

    .line 38
    iput-wide v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->w:J

    .line 40
    iget-object v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->k:Ljava/nio/ByteBuffer;

    .line 42
    invoke-static {v0}, Lcom/google/crypto/tink/shaded/protobuf/s4;->k(Ljava/nio/ByteBuffer;)J

    .line 45
    move-result-wide v0

    .line 46
    iput-wide v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->v:J

    .line 48
    iget-wide v2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 50
    add-long/2addr v2, v0

    .line 51
    iput-wide v2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 53
    iget-wide v2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->u:J

    .line 55
    add-long/2addr v2, v0

    .line 56
    iput-wide v2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->u:J

    .line 58
    iget-wide v2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->w:J

    .line 60
    add-long/2addr v2, v0

    .line 61
    iput-wide v2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->w:J

    .line 63
    return-void
.end method


# virtual methods
.method public A()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->O()I

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public B()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->M()I

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public C()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->N()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public D()F
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->M()I

    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public E(ILcom/google/crypto/tink/shaded/protobuf/f3;Lcom/google/crypto/tink/shaded/protobuf/u0;)Lcom/google/crypto/tink/shaded/protobuf/o2;
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10,
            0x10
        }
        names = {
            "fieldNumber",
            "parser",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/google/crypto/tink/shaded/protobuf/o2;",
            ">(I",
            "Lcom/google/crypto/tink/shaded/protobuf/f3<",
            "TT;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z;->b()V

    .line 4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z;->a:I

    .line 6
    add-int/lit8 v0, v0, 0x1

    .line 8
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z;->a:I

    .line 10
    invoke-interface {p2, p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/f3;->u(Lcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;

    .line 13
    move-result-object p2

    .line 14
    check-cast p2, Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 16
    shl-int/lit8 p1, p1, 0x3

    .line 18
    or-int/lit8 p1, p1, 0x4

    .line 20
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->a(I)V

    .line 23
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/z;->a:I

    .line 25
    add-int/lit8 p1, p1, -0x1

    .line 27
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/z;->a:I

    .line 29
    return-object p2
.end method

.method public F(ILcom/google/crypto/tink/shaded/protobuf/o2$a;Lcom/google/crypto/tink/shaded/protobuf/u0;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10,
            0x10
        }
        names = {
            "fieldNumber",
            "builder",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z;->b()V

    .line 4
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z;->a:I

    .line 6
    add-int/lit8 v0, v0, 0x1

    .line 8
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z;->a:I

    .line 10
    invoke-interface {p2, p0, p3}, Lcom/google/crypto/tink/shaded/protobuf/o2$a;->r7(Lcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/u0;)Lcom/google/crypto/tink/shaded/protobuf/o2$a;

    .line 13
    shl-int/lit8 p1, p1, 0x3

    .line 15
    or-int/lit8 p1, p1, 0x4

    .line 17
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->a(I)V

    .line 20
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/z;->a:I

    .line 22
    add-int/lit8 p1, p1, -0x1

    .line 24
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/z;->a:I

    .line 26
    return-void
.end method

.method public G()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->O()I

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public H()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->R()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public I(Lcom/google/crypto/tink/shaded/protobuf/f3;Lcom/google/crypto/tink/shaded/protobuf/u0;)Lcom/google/crypto/tink/shaded/protobuf/o2;
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10
        }
        names = {
            "parser",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T::",
            "Lcom/google/crypto/tink/shaded/protobuf/o2;",
            ">(",
            "Lcom/google/crypto/tink/shaded/protobuf/f3<",
            "TT;>;",
            "Lcom/google/crypto/tink/shaded/protobuf/u0;",
            ")TT;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->O()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z;->b()V

    .line 8
    invoke-virtual {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->u(I)I

    .line 11
    move-result v0

    .line 12
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/z;->a:I

    .line 14
    add-int/lit8 v1, v1, 0x1

    .line 16
    iput v1, p0, Lcom/google/crypto/tink/shaded/protobuf/z;->a:I

    .line 18
    invoke-interface {p1, p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/f3;->u(Lcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/u0;)Ljava/lang/Object;

    .line 21
    move-result-object p1

    .line 22
    check-cast p1, Lcom/google/crypto/tink/shaded/protobuf/o2;

    .line 24
    const/4 p2, 0x0

    .line 25
    invoke-virtual {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->a(I)V

    .line 28
    iget p2, p0, Lcom/google/crypto/tink/shaded/protobuf/z;->a:I

    .line 30
    add-int/lit8 p2, p2, -0x1

    .line 32
    iput p2, p0, Lcom/google/crypto/tink/shaded/protobuf/z;->a:I

    .line 34
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->g()I

    .line 37
    move-result p2

    .line 38
    if-nez p2, :cond_0

    .line 40
    invoke-virtual {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t(I)V

    .line 43
    return-object p1

    .line 44
    :cond_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->n()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 47
    move-result-object p1

    .line 48
    throw p1
.end method

.method public J(Lcom/google/crypto/tink/shaded/protobuf/o2$a;Lcom/google/crypto/tink/shaded/protobuf/u0;)V
    .locals 2
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10
        }
        names = {
            "builder",
            "extensionRegistry"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->O()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z;->b()V

    .line 8
    invoke-virtual {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->u(I)I

    .line 11
    move-result v0

    .line 12
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/z;->a:I

    .line 14
    add-int/lit8 v1, v1, 0x1

    .line 16
    iput v1, p0, Lcom/google/crypto/tink/shaded/protobuf/z;->a:I

    .line 18
    invoke-interface {p1, p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/o2$a;->r7(Lcom/google/crypto/tink/shaded/protobuf/z;Lcom/google/crypto/tink/shaded/protobuf/u0;)Lcom/google/crypto/tink/shaded/protobuf/o2$a;

    .line 21
    const/4 p1, 0x0

    .line 22
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->a(I)V

    .line 25
    iget p1, p0, Lcom/google/crypto/tink/shaded/protobuf/z;->a:I

    .line 27
    add-int/lit8 p1, p1, -0x1

    .line 29
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/z;->a:I

    .line 31
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->g()I

    .line 34
    move-result p1

    .line 35
    if-nez p1, :cond_0

    .line 37
    invoke-virtual {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t(I)V

    .line 40
    return-void

    .line 41
    :cond_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->n()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 44
    move-result-object p1

    .line 45
    throw p1
.end method

.method public K()B
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->n0()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    cmp-long v0, v0, v2

    .line 9
    if-nez v0, :cond_0

    .line 11
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->o0()V

    .line 14
    :cond_0
    iget-wide v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 16
    const-wide/16 v2, 0x1

    .line 18
    add-long/2addr v2, v0

    .line 19
    iput-wide v2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 21
    invoke-static {v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 24
    move-result v0

    .line 25
    return v0
.end method

.method public L(I)[B
    .locals 7
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "length"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    if-ltz p1, :cond_0

    .line 3
    int-to-long v5, p1

    .line 4
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->n0()J

    .line 7
    move-result-wide v0

    .line 8
    cmp-long v0, v5, v0

    .line 10
    if-gtz v0, :cond_0

    .line 12
    new-array v2, p1, [B

    .line 14
    iget-wide v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 16
    const-wide/16 v3, 0x0

    .line 18
    invoke-static/range {v0 .. v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->p(J[BJJ)V

    .line 21
    iget-wide v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 23
    add-long/2addr v0, v5

    .line 24
    iput-wide v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 26
    return-object v2

    .line 27
    :cond_0
    if-ltz p1, :cond_1

    .line 29
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->r0()I

    .line 32
    move-result v0

    .line 33
    if-gt p1, v0, :cond_1

    .line 35
    new-array v0, p1, [B

    .line 37
    const/4 v1, 0x0

    .line 38
    invoke-direct {p0, v0, v1, p1}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->p0([BII)V

    .line 41
    return-object v0

    .line 42
    :cond_1
    if-gtz p1, :cond_3

    .line 44
    if-nez p1, :cond_2

    .line 46
    sget-object p1, Lcom/google/crypto/tink/shaded/protobuf/r1;->e:[B

    .line 48
    return-object p1

    .line 49
    :cond_2
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->h()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 52
    move-result-object p1

    .line 53
    throw p1

    .line 54
    :cond_3
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->n()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 57
    move-result-object p1

    .line 58
    throw p1
.end method

.method public M()I
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->n0()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x4

    .line 7
    cmp-long v0, v0, v2

    .line 9
    if-ltz v0, :cond_0

    .line 11
    iget-wide v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 13
    add-long/2addr v2, v0

    .line 14
    iput-wide v2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 16
    invoke-static {v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 19
    move-result v2

    .line 20
    and-int/lit16 v2, v2, 0xff

    .line 22
    const-wide/16 v3, 0x1

    .line 24
    add-long/2addr v3, v0

    .line 25
    invoke-static {v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 28
    move-result v3

    .line 29
    and-int/lit16 v3, v3, 0xff

    .line 31
    shl-int/lit8 v3, v3, 0x8

    .line 33
    or-int/2addr v2, v3

    .line 34
    const-wide/16 v3, 0x2

    .line 36
    add-long/2addr v3, v0

    .line 37
    invoke-static {v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 40
    move-result v3

    .line 41
    and-int/lit16 v3, v3, 0xff

    .line 43
    shl-int/lit8 v3, v3, 0x10

    .line 45
    or-int/2addr v2, v3

    .line 46
    const-wide/16 v3, 0x3

    .line 48
    add-long/2addr v0, v3

    .line 49
    invoke-static {v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 52
    move-result v0

    .line 53
    and-int/lit16 v0, v0, 0xff

    .line 55
    shl-int/lit8 v0, v0, 0x18

    .line 57
    or-int/2addr v0, v2

    .line 58
    return v0

    .line 59
    :cond_0
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->K()B

    .line 62
    move-result v0

    .line 63
    and-int/lit16 v0, v0, 0xff

    .line 65
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->K()B

    .line 68
    move-result v1

    .line 69
    and-int/lit16 v1, v1, 0xff

    .line 71
    shl-int/lit8 v1, v1, 0x8

    .line 73
    or-int/2addr v0, v1

    .line 74
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->K()B

    .line 77
    move-result v1

    .line 78
    and-int/lit16 v1, v1, 0xff

    .line 80
    shl-int/lit8 v1, v1, 0x10

    .line 82
    or-int/2addr v0, v1

    .line 83
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->K()B

    .line 86
    move-result v1

    .line 87
    and-int/lit16 v1, v1, 0xff

    .line 89
    shl-int/lit8 v1, v1, 0x18

    .line 91
    or-int/2addr v0, v1

    .line 92
    return v0
.end method

.method public N()J
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    invoke-direct {v0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->n0()J

    .line 6
    move-result-wide v1

    .line 7
    const-wide/16 v3, 0x8

    .line 9
    cmp-long v1, v1, v3

    .line 11
    const/16 v5, 0x30

    .line 13
    const/16 v6, 0x28

    .line 15
    const/16 v7, 0x20

    .line 17
    const/16 v8, 0x18

    .line 19
    const/16 v9, 0x10

    .line 21
    const/16 v10, 0x8

    .line 23
    const-wide/16 v11, 0xff

    .line 25
    if-ltz v1, :cond_0

    .line 27
    iget-wide v13, v0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 29
    add-long/2addr v3, v13

    .line 30
    iput-wide v3, v0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 32
    invoke-static {v13, v14}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 35
    move-result v1

    .line 36
    int-to-long v3, v1

    .line 37
    and-long/2addr v3, v11

    .line 38
    const-wide/16 v15, 0x1

    .line 40
    add-long/2addr v15, v13

    .line 41
    invoke-static/range {v15 .. v16}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 44
    move-result v1

    .line 45
    move-wide/from16 v16, v3

    .line 47
    const/16 v15, 0x38

    .line 49
    int-to-long v2, v1

    .line 50
    and-long v1, v2, v11

    .line 52
    shl-long/2addr v1, v10

    .line 53
    or-long v1, v16, v1

    .line 55
    const-wide/16 v3, 0x2

    .line 57
    add-long/2addr v3, v13

    .line 58
    invoke-static {v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 61
    move-result v3

    .line 62
    int-to-long v3, v3

    .line 63
    and-long/2addr v3, v11

    .line 64
    shl-long/2addr v3, v9

    .line 65
    or-long/2addr v1, v3

    .line 66
    const-wide/16 v3, 0x3

    .line 68
    add-long/2addr v3, v13

    .line 69
    invoke-static {v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 72
    move-result v3

    .line 73
    int-to-long v3, v3

    .line 74
    and-long/2addr v3, v11

    .line 75
    shl-long/2addr v3, v8

    .line 76
    or-long/2addr v1, v3

    .line 77
    const-wide/16 v3, 0x4

    .line 79
    add-long/2addr v3, v13

    .line 80
    invoke-static {v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 83
    move-result v3

    .line 84
    int-to-long v3, v3

    .line 85
    and-long/2addr v3, v11

    .line 86
    shl-long/2addr v3, v7

    .line 87
    or-long/2addr v1, v3

    .line 88
    const-wide/16 v3, 0x5

    .line 90
    add-long/2addr v3, v13

    .line 91
    invoke-static {v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 94
    move-result v3

    .line 95
    int-to-long v3, v3

    .line 96
    and-long/2addr v3, v11

    .line 97
    shl-long/2addr v3, v6

    .line 98
    or-long/2addr v1, v3

    .line 99
    const-wide/16 v3, 0x6

    .line 101
    add-long/2addr v3, v13

    .line 102
    invoke-static {v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 105
    move-result v3

    .line 106
    int-to-long v3, v3

    .line 107
    and-long/2addr v3, v11

    .line 108
    shl-long/2addr v3, v5

    .line 109
    or-long/2addr v1, v3

    .line 110
    const-wide/16 v3, 0x7

    .line 112
    add-long/2addr v13, v3

    .line 113
    invoke-static {v13, v14}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 116
    move-result v3

    .line 117
    :goto_0
    int-to-long v3, v3

    .line 118
    and-long/2addr v3, v11

    .line 119
    shl-long/2addr v3, v15

    .line 120
    or-long/2addr v1, v3

    .line 121
    return-wide v1

    .line 122
    :cond_0
    const/16 v15, 0x38

    .line 124
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->K()B

    .line 127
    move-result v1

    .line 128
    int-to-long v1, v1

    .line 129
    and-long/2addr v1, v11

    .line 130
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->K()B

    .line 133
    move-result v3

    .line 134
    int-to-long v3, v3

    .line 135
    and-long/2addr v3, v11

    .line 136
    shl-long/2addr v3, v10

    .line 137
    or-long/2addr v1, v3

    .line 138
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->K()B

    .line 141
    move-result v3

    .line 142
    int-to-long v3, v3

    .line 143
    and-long/2addr v3, v11

    .line 144
    shl-long/2addr v3, v9

    .line 145
    or-long/2addr v1, v3

    .line 146
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->K()B

    .line 149
    move-result v3

    .line 150
    int-to-long v3, v3

    .line 151
    and-long/2addr v3, v11

    .line 152
    shl-long/2addr v3, v8

    .line 153
    or-long/2addr v1, v3

    .line 154
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->K()B

    .line 157
    move-result v3

    .line 158
    int-to-long v3, v3

    .line 159
    and-long/2addr v3, v11

    .line 160
    shl-long/2addr v3, v7

    .line 161
    or-long/2addr v1, v3

    .line 162
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->K()B

    .line 165
    move-result v3

    .line 166
    int-to-long v3, v3

    .line 167
    and-long/2addr v3, v11

    .line 168
    shl-long/2addr v3, v6

    .line 169
    or-long/2addr v1, v3

    .line 170
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->K()B

    .line 173
    move-result v3

    .line 174
    int-to-long v3, v3

    .line 175
    and-long/2addr v3, v11

    .line 176
    shl-long/2addr v3, v5

    .line 177
    or-long/2addr v1, v3

    .line 178
    invoke-virtual {v0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->K()B

    .line 181
    move-result v3

    .line 182
    goto :goto_0
.end method

.method public O()I
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 3
    iget-wide v2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->w:J

    .line 5
    cmp-long v2, v2, v0

    .line 7
    if-nez v2, :cond_0

    .line 9
    goto/16 :goto_2

    .line 11
    :cond_0
    const-wide/16 v2, 0x1

    .line 13
    add-long v4, v0, v2

    .line 15
    invoke-static {v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 18
    move-result v6

    .line 19
    if-ltz v6, :cond_1

    .line 21
    iget-wide v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 23
    add-long/2addr v0, v2

    .line 24
    iput-wide v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 26
    return v6

    .line 27
    :cond_1
    iget-wide v2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->w:J

    .line 29
    iget-wide v7, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 31
    sub-long/2addr v2, v7

    .line 32
    const-wide/16 v7, 0xa

    .line 34
    cmp-long v2, v2, v7

    .line 36
    if-gez v2, :cond_2

    .line 38
    goto/16 :goto_2

    .line 40
    :cond_2
    const-wide/16 v2, 0x2

    .line 42
    add-long/2addr v2, v0

    .line 43
    invoke-static {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 46
    move-result v4

    .line 47
    shl-int/lit8 v4, v4, 0x7

    .line 49
    xor-int/2addr v4, v6

    .line 50
    if-gez v4, :cond_3

    .line 52
    xor-int/lit8 v0, v4, -0x80

    .line 54
    goto/16 :goto_3

    .line 56
    :cond_3
    const-wide/16 v5, 0x3

    .line 58
    add-long/2addr v5, v0

    .line 59
    invoke-static {v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 62
    move-result v2

    .line 63
    shl-int/lit8 v2, v2, 0xe

    .line 65
    xor-int/2addr v2, v4

    .line 66
    if-ltz v2, :cond_4

    .line 68
    xor-int/lit16 v0, v2, 0x3f80

    .line 70
    :goto_0
    move-wide v2, v5

    .line 71
    goto :goto_3

    .line 72
    :cond_4
    const-wide/16 v3, 0x4

    .line 74
    add-long/2addr v3, v0

    .line 75
    invoke-static {v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 78
    move-result v5

    .line 79
    shl-int/lit8 v5, v5, 0x15

    .line 81
    xor-int/2addr v2, v5

    .line 82
    if-gez v2, :cond_5

    .line 84
    const v0, -0x1fc080

    .line 87
    xor-int/2addr v0, v2

    .line 88
    :goto_1
    move-wide v2, v3

    .line 89
    goto :goto_3

    .line 90
    :cond_5
    const-wide/16 v5, 0x5

    .line 92
    add-long/2addr v5, v0

    .line 93
    invoke-static {v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 96
    move-result v3

    .line 97
    shl-int/lit8 v4, v3, 0x1c

    .line 99
    xor-int/2addr v2, v4

    .line 100
    const v4, 0xfe03f80

    .line 103
    xor-int/2addr v2, v4

    .line 104
    if-gez v3, :cond_7

    .line 106
    const-wide/16 v3, 0x6

    .line 108
    add-long/2addr v3, v0

    .line 109
    invoke-static {v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 112
    move-result v5

    .line 113
    if-gez v5, :cond_8

    .line 115
    const-wide/16 v5, 0x7

    .line 117
    add-long/2addr v5, v0

    .line 118
    invoke-static {v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 121
    move-result v3

    .line 122
    if-gez v3, :cond_7

    .line 124
    const-wide/16 v3, 0x8

    .line 126
    add-long/2addr v3, v0

    .line 127
    invoke-static {v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 130
    move-result v5

    .line 131
    if-gez v5, :cond_8

    .line 133
    const-wide/16 v5, 0x9

    .line 135
    add-long/2addr v5, v0

    .line 136
    invoke-static {v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 139
    move-result v3

    .line 140
    if-gez v3, :cond_7

    .line 142
    add-long/2addr v0, v7

    .line 143
    invoke-static {v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 146
    move-result v3

    .line 147
    if-gez v3, :cond_6

    .line 149
    :goto_2
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->S()J

    .line 152
    move-result-wide v0

    .line 153
    long-to-int v0, v0

    .line 154
    return v0

    .line 155
    :cond_6
    move-wide v9, v0

    .line 156
    move v0, v2

    .line 157
    move-wide v2, v9

    .line 158
    goto :goto_3

    .line 159
    :cond_7
    move v0, v2

    .line 160
    goto :goto_0

    .line 161
    :cond_8
    move v0, v2

    .line 162
    goto :goto_1

    .line 163
    :goto_3
    iput-wide v2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 165
    return v0
.end method

.method public R()J
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 3
    iget-wide v2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->w:J

    .line 5
    cmp-long v2, v2, v0

    .line 7
    if-nez v2, :cond_0

    .line 9
    goto/16 :goto_3

    .line 11
    :cond_0
    const-wide/16 v2, 0x1

    .line 13
    add-long v4, v0, v2

    .line 15
    invoke-static {v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 18
    move-result v6

    .line 19
    if-ltz v6, :cond_1

    .line 21
    iget-wide v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 23
    add-long/2addr v0, v2

    .line 24
    iput-wide v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 26
    int-to-long v0, v6

    .line 27
    return-wide v0

    .line 28
    :cond_1
    iget-wide v2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->w:J

    .line 30
    iget-wide v7, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 32
    sub-long/2addr v2, v7

    .line 33
    const-wide/16 v7, 0xa

    .line 35
    cmp-long v2, v2, v7

    .line 37
    if-gez v2, :cond_2

    .line 39
    goto/16 :goto_3

    .line 41
    :cond_2
    const-wide/16 v2, 0x2

    .line 43
    add-long/2addr v2, v0

    .line 44
    invoke-static {v4, v5}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 47
    move-result v4

    .line 48
    shl-int/lit8 v4, v4, 0x7

    .line 50
    xor-int/2addr v4, v6

    .line 51
    if-gez v4, :cond_3

    .line 53
    xor-int/lit8 v0, v4, -0x80

    .line 55
    int-to-long v0, v0

    .line 56
    goto/16 :goto_4

    .line 58
    :cond_3
    const-wide/16 v5, 0x3

    .line 60
    add-long/2addr v5, v0

    .line 61
    invoke-static {v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 64
    move-result v2

    .line 65
    shl-int/lit8 v2, v2, 0xe

    .line 67
    xor-int/2addr v2, v4

    .line 68
    if-ltz v2, :cond_4

    .line 70
    xor-int/lit16 v0, v2, 0x3f80

    .line 72
    int-to-long v0, v0

    .line 73
    move-wide v2, v5

    .line 74
    goto/16 :goto_4

    .line 76
    :cond_4
    const-wide/16 v3, 0x4

    .line 78
    add-long/2addr v3, v0

    .line 79
    invoke-static {v5, v6}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 82
    move-result v5

    .line 83
    shl-int/lit8 v5, v5, 0x15

    .line 85
    xor-int/2addr v2, v5

    .line 86
    if-gez v2, :cond_5

    .line 88
    const v0, -0x1fc080

    .line 91
    xor-int/2addr v0, v2

    .line 92
    int-to-long v0, v0

    .line 93
    move-wide v2, v3

    .line 94
    goto/16 :goto_4

    .line 96
    :cond_5
    int-to-long v5, v2

    .line 97
    const-wide/16 v9, 0x5

    .line 99
    add-long/2addr v9, v0

    .line 100
    invoke-static {v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 103
    move-result v2

    .line 104
    int-to-long v2, v2

    .line 105
    const/16 v4, 0x1c

    .line 107
    shl-long/2addr v2, v4

    .line 108
    xor-long/2addr v2, v5

    .line 109
    const-wide/16 v4, 0x0

    .line 111
    cmp-long v6, v2, v4

    .line 113
    if-ltz v6, :cond_6

    .line 115
    const-wide/32 v0, 0xfe03f80

    .line 118
    :goto_0
    xor-long/2addr v0, v2

    .line 119
    :goto_1
    move-wide v2, v9

    .line 120
    goto/16 :goto_4

    .line 122
    :cond_6
    const-wide/16 v11, 0x6

    .line 124
    add-long/2addr v11, v0

    .line 125
    invoke-static {v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 128
    move-result v6

    .line 129
    int-to-long v9, v6

    .line 130
    const/16 v6, 0x23

    .line 132
    shl-long/2addr v9, v6

    .line 133
    xor-long/2addr v2, v9

    .line 134
    cmp-long v6, v2, v4

    .line 136
    if-gez v6, :cond_7

    .line 138
    const-wide v0, -0x7f01fc080L

    .line 143
    :goto_2
    xor-long/2addr v0, v2

    .line 144
    move-wide v2, v11

    .line 145
    goto :goto_4

    .line 146
    :cond_7
    const-wide/16 v9, 0x7

    .line 148
    add-long/2addr v9, v0

    .line 149
    invoke-static {v11, v12}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 152
    move-result v6

    .line 153
    int-to-long v11, v6

    .line 154
    const/16 v6, 0x2a

    .line 156
    shl-long/2addr v11, v6

    .line 157
    xor-long/2addr v2, v11

    .line 158
    cmp-long v6, v2, v4

    .line 160
    if-ltz v6, :cond_8

    .line 162
    const-wide v0, 0x3f80fe03f80L

    .line 167
    goto :goto_0

    .line 168
    :cond_8
    const-wide/16 v11, 0x8

    .line 170
    add-long/2addr v11, v0

    .line 171
    invoke-static {v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 174
    move-result v6

    .line 175
    int-to-long v9, v6

    .line 176
    const/16 v6, 0x31

    .line 178
    shl-long/2addr v9, v6

    .line 179
    xor-long/2addr v2, v9

    .line 180
    cmp-long v6, v2, v4

    .line 182
    if-gez v6, :cond_9

    .line 184
    const-wide v0, -0x1fc07f01fc080L

    .line 189
    goto :goto_2

    .line 190
    :cond_9
    const-wide/16 v9, 0x9

    .line 192
    add-long/2addr v9, v0

    .line 193
    invoke-static {v11, v12}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 196
    move-result v6

    .line 197
    int-to-long v11, v6

    .line 198
    const/16 v6, 0x38

    .line 200
    shl-long/2addr v11, v6

    .line 201
    xor-long/2addr v2, v11

    .line 202
    const-wide v11, 0xfe03f80fe03f80L

    .line 207
    xor-long/2addr v2, v11

    .line 208
    cmp-long v6, v2, v4

    .line 210
    if-gez v6, :cond_b

    .line 212
    add-long/2addr v0, v7

    .line 213
    invoke-static {v9, v10}, Lcom/google/crypto/tink/shaded/protobuf/s4;->A(J)B

    .line 216
    move-result v6

    .line 217
    int-to-long v6, v6

    .line 218
    cmp-long v4, v6, v4

    .line 220
    if-gez v4, :cond_a

    .line 222
    :goto_3
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->S()J

    .line 225
    move-result-wide v0

    .line 226
    return-wide v0

    .line 227
    :cond_a
    move-wide v13, v2

    .line 228
    move-wide v2, v0

    .line 229
    move-wide v0, v13

    .line 230
    goto :goto_4

    .line 231
    :cond_b
    move-wide v0, v2

    .line 232
    goto :goto_1

    .line 233
    :goto_4
    iput-wide v2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 235
    return-wide v0
.end method

.method S()J
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    :goto_0
    const/16 v3, 0x40

    .line 6
    if-ge v2, v3, :cond_1

    .line 8
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->K()B

    .line 11
    move-result v3

    .line 12
    and-int/lit8 v4, v3, 0x7f

    .line 14
    int-to-long v4, v4

    .line 15
    shl-long/2addr v4, v2

    .line 16
    or-long/2addr v0, v4

    .line 17
    and-int/lit16 v3, v3, 0x80

    .line 19
    if-nez v3, :cond_0

    .line 21
    return-wide v0

    .line 22
    :cond_0
    add-int/lit8 v2, v2, 0x7

    .line 24
    goto :goto_0

    .line 25
    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->g()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 28
    move-result-object v0

    .line 29
    throw v0
.end method

.method public T()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->M()I

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public U()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->N()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public V()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->O()I

    .line 4
    move-result v0

    .line 5
    invoke-static {v0}, Lcom/google/crypto/tink/shaded/protobuf/z;->c(I)I

    .line 8
    move-result v0

    .line 9
    return v0
.end method

.method public W()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->R()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Lcom/google/crypto/tink/shaded/protobuf/z;->d(J)J

    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method

.method public X()Ljava/lang/String;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->O()I

    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_0

    .line 7
    int-to-long v6, v0

    .line 8
    iget-wide v1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->w:J

    .line 10
    move-wide v3, v1

    .line 11
    iget-wide v1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 13
    sub-long/2addr v3, v1

    .line 14
    cmp-long v3, v6, v3

    .line 16
    if-gtz v3, :cond_0

    .line 18
    new-array v3, v0, [B

    .line 20
    const-wide/16 v4, 0x0

    .line 22
    invoke-static/range {v1 .. v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->p(J[BJJ)V

    .line 25
    new-instance v0, Ljava/lang/String;

    .line 27
    sget-object v1, Lcom/google/crypto/tink/shaded/protobuf/r1;->b:Ljava/nio/charset/Charset;

    .line 29
    invoke-direct {v0, v3, v1}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 32
    iget-wide v1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 34
    add-long/2addr v1, v6

    .line 35
    iput-wide v1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 37
    return-object v0

    .line 38
    :cond_0
    if-lez v0, :cond_1

    .line 40
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->r0()I

    .line 43
    move-result v1

    .line 44
    if-gt v0, v1, :cond_1

    .line 46
    new-array v1, v0, [B

    .line 48
    const/4 v2, 0x0

    .line 49
    invoke-direct {p0, v1, v2, v0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->p0([BII)V

    .line 52
    new-instance v0, Ljava/lang/String;

    .line 54
    sget-object v2, Lcom/google/crypto/tink/shaded/protobuf/r1;->b:Ljava/nio/charset/Charset;

    .line 56
    invoke-direct {v0, v1, v2}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    .line 59
    return-object v0

    .line 60
    :cond_1
    if-nez v0, :cond_2

    .line 62
    const-string v0, ""

    .line 64
    return-object v0

    .line 65
    :cond_2
    if-gez v0, :cond_3

    .line 67
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->h()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 70
    move-result-object v0

    .line 71
    throw v0

    .line 72
    :cond_3
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->n()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 75
    move-result-object v0

    .line 76
    throw v0
.end method

.method public Y()Ljava/lang/String;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->O()I

    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_0

    .line 7
    int-to-long v1, v0

    .line 8
    iget-wide v3, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->w:J

    .line 10
    iget-wide v5, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 12
    sub-long/2addr v3, v5

    .line 13
    cmp-long v3, v1, v3

    .line 15
    if-gtz v3, :cond_0

    .line 17
    iget-wide v3, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->u:J

    .line 19
    sub-long/2addr v5, v3

    .line 20
    long-to-int v3, v5

    .line 21
    iget-object v4, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->k:Ljava/nio/ByteBuffer;

    .line 23
    invoke-static {v4, v3, v0}, Lcom/google/crypto/tink/shaded/protobuf/t4;->g(Ljava/nio/ByteBuffer;II)Ljava/lang/String;

    .line 26
    move-result-object v0

    .line 27
    iget-wide v3, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 29
    add-long/2addr v3, v1

    .line 30
    iput-wide v3, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 32
    return-object v0

    .line 33
    :cond_0
    if-ltz v0, :cond_1

    .line 35
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->r0()I

    .line 38
    move-result v1

    .line 39
    if-gt v0, v1, :cond_1

    .line 41
    new-array v1, v0, [B

    .line 43
    const/4 v2, 0x0

    .line 44
    invoke-direct {p0, v1, v2, v0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->p0([BII)V

    .line 47
    invoke-static {v1, v2, v0}, Lcom/google/crypto/tink/shaded/protobuf/t4;->h([BII)Ljava/lang/String;

    .line 50
    move-result-object v0

    .line 51
    return-object v0

    .line 52
    :cond_1
    if-nez v0, :cond_2

    .line 54
    const-string v0, ""

    .line 56
    return-object v0

    .line 57
    :cond_2
    if-gtz v0, :cond_3

    .line 59
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->h()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 62
    move-result-object v0

    .line 63
    throw v0

    .line 64
    :cond_3
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->n()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 67
    move-result-object v0

    .line 68
    throw v0
.end method

.method public Z()I
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->j()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const/4 v0, 0x0

    .line 8
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->q:I

    .line 10
    return v0

    .line 11
    :cond_0
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->O()I

    .line 14
    move-result v0

    .line 15
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->q:I

    .line 17
    ushr-int/lit8 v1, v0, 0x3

    .line 19
    if-eqz v1, :cond_1

    .line 21
    return v0

    .line 22
    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->d()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 25
    move-result-object v0

    .line 26
    throw v0
.end method

.method public a(I)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "value"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->q:I

    .line 3
    if-ne v0, p1, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->c()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 9
    move-result-object p1

    .line 10
    throw p1
.end method

.method public a0()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->O()I

    .line 4
    move-result v0

    .line 5
    return v0
.end method

.method public b0()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->R()J

    .line 4
    move-result-wide v0

    .line 5
    return-wide v0
.end method

.method public c0(ILcom/google/crypto/tink/shaded/protobuf/o2$a;)V
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10
        }
        names = {
            "fieldNumber",
            "builder"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/u0;->d()Lcom/google/crypto/tink/shaded/protobuf/u0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {p0, p1, p2, v0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->F(ILcom/google/crypto/tink/shaded/protobuf/o2$a;Lcom/google/crypto/tink/shaded/protobuf/u0;)V

    .line 8
    return-void
.end method

.method public d0()V
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->r:I

    .line 3
    int-to-long v0, v0

    .line 4
    iget-wide v2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 6
    add-long/2addr v0, v2

    .line 7
    iget-wide v2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->u:J

    .line 9
    sub-long/2addr v0, v2

    .line 10
    long-to-int v0, v0

    .line 11
    iput v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->s:I

    .line 13
    return-void
.end method

.method public f(Z)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "enabled"
        }
    .end annotation

    .prologue
    .line 1
    iput-boolean p1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->m:Z

    .line 3
    return-void
.end method

.method public g()I
    .locals 2

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->p:I

    .line 3
    const v1, 0x7fffffff

    .line 6
    if-ne v0, v1, :cond_0

    .line 8
    const/4 v0, -0x1

    .line 9
    return v0

    .line 10
    :cond_0
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->i()I

    .line 13
    move-result v1

    .line 14
    sub-int/2addr v0, v1

    .line 15
    return v0
.end method

.method public h()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->q:I

    .line 3
    return v0
.end method

.method public h0(I)Z
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "tag"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p1, 0x7

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_5

    .line 6
    if-eq v0, v1, :cond_4

    .line 8
    const/4 v2, 0x2

    .line 9
    if-eq v0, v2, :cond_3

    .line 11
    const/4 v2, 0x4

    .line 12
    const/4 v3, 0x3

    .line 13
    if-eq v0, v3, :cond_2

    .line 15
    if-eq v0, v2, :cond_1

    .line 17
    const/4 p1, 0x5

    .line 18
    if-ne v0, p1, :cond_0

    .line 20
    invoke-virtual {p0, v2}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->l0(I)V

    .line 23
    return v1

    .line 24
    :cond_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 27
    move-result-object p1

    .line 28
    throw p1

    .line 29
    :cond_1
    const/4 p1, 0x0

    .line 30
    return p1

    .line 31
    :cond_2
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z;->j0()V

    .line 34
    ushr-int/2addr p1, v3

    .line 35
    shl-int/2addr p1, v3

    .line 36
    or-int/2addr p1, v2

    .line 37
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->a(I)V

    .line 40
    return v1

    .line 41
    :cond_3
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->O()I

    .line 44
    move-result p1

    .line 45
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->l0(I)V

    .line 48
    return v1

    .line 49
    :cond_4
    const/16 p1, 0x8

    .line 51
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->l0(I)V

    .line 54
    return v1

    .line 55
    :cond_5
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->s0()V

    .line 58
    return v1
.end method

.method public i()I
    .locals 4

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->r:I

    .line 3
    iget v1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->s:I

    .line 5
    sub-int/2addr v0, v1

    .line 6
    int-to-long v0, v0

    .line 7
    iget-wide v2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 9
    add-long/2addr v0, v2

    .line 10
    iget-wide v2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->u:J

    .line 12
    sub-long/2addr v0, v2

    .line 13
    long-to-int v0, v0

    .line 14
    return v0
.end method

.method public i0(ILcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;)Z
    .locals 4
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10,
            0x10
        }
        names = {
            "tag",
            "output"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    and-int/lit8 v0, p1, 0x7

    .line 3
    const/4 v1, 0x1

    .line 4
    if-eqz v0, :cond_5

    .line 6
    if-eq v0, v1, :cond_4

    .line 8
    const/4 v2, 0x2

    .line 9
    if-eq v0, v2, :cond_3

    .line 11
    const/4 v2, 0x4

    .line 12
    const/4 v3, 0x3

    .line 13
    if-eq v0, v3, :cond_2

    .line 15
    if-eq v0, v2, :cond_1

    .line 17
    const/4 v2, 0x5

    .line 18
    if-ne v0, v2, :cond_0

    .line 20
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->M()I

    .line 23
    move-result v0

    .line 24
    invoke-virtual {p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->h2(I)V

    .line 27
    invoke-virtual {p2, v0}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->C1(I)V

    .line 30
    return v1

    .line 31
    :cond_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->f()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException$InvalidWireTypeException;

    .line 34
    move-result-object p1

    .line 35
    throw p1

    .line 36
    :cond_1
    const/4 p1, 0x0

    .line 37
    return p1

    .line 38
    :cond_2
    invoke-virtual {p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->h2(I)V

    .line 41
    invoke-virtual {p0, p2}, Lcom/google/crypto/tink/shaded/protobuf/z;->k0(Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;)V

    .line 44
    ushr-int/2addr p1, v3

    .line 45
    shl-int/2addr p1, v3

    .line 46
    or-int/2addr p1, v2

    .line 47
    invoke-virtual {p0, p1}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->a(I)V

    .line 50
    invoke-virtual {p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->h2(I)V

    .line 53
    return v1

    .line 54
    :cond_3
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->y()Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->h2(I)V

    .line 61
    invoke-virtual {p2, v0}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->z1(Lcom/google/crypto/tink/shaded/protobuf/u;)V

    .line 64
    return v1

    .line 65
    :cond_4
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->N()J

    .line 68
    move-result-wide v2

    .line 69
    invoke-virtual {p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->h2(I)V

    .line 72
    invoke-virtual {p2, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->D1(J)V

    .line 75
    return v1

    .line 76
    :cond_5
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->R()J

    .line 79
    move-result-wide v2

    .line 80
    invoke-virtual {p2, p1}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->h2(I)V

    .line 83
    invoke-virtual {p2, v2, v3}, Lcom/google/crypto/tink/shaded/protobuf/CodedOutputStream;->i2(J)V

    .line 86
    return v1
.end method

.method public j()Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->r:I

    .line 3
    int-to-long v0, v0

    .line 4
    iget-wide v2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 6
    add-long/2addr v0, v2

    .line 7
    iget-wide v2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->u:J

    .line 9
    sub-long/2addr v0, v2

    .line 10
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->n:I

    .line 12
    int-to-long v2, v2

    .line 13
    cmp-long v0, v0, v2

    .line 15
    if-nez v0, :cond_0

    .line 17
    const/4 v0, 0x1

    .line 18
    return v0

    .line 19
    :cond_0
    const/4 v0, 0x0

    .line 20
    return v0
.end method

.method public l0(I)V
    .locals 6
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "length"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    if-ltz p1, :cond_2

    .line 3
    int-to-long v0, p1

    .line 4
    iget v2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->n:I

    .line 6
    iget v3, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->r:I

    .line 8
    sub-int/2addr v2, v3

    .line 9
    int-to-long v2, v2

    .line 10
    iget-wide v4, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 12
    sub-long/2addr v2, v4

    .line 13
    iget-wide v4, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->u:J

    .line 15
    add-long/2addr v2, v4

    .line 16
    cmp-long v0, v0, v2

    .line 18
    if-gtz v0, :cond_2

    .line 20
    :goto_0
    if-lez p1, :cond_1

    .line 22
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->n0()J

    .line 25
    move-result-wide v0

    .line 26
    const-wide/16 v2, 0x0

    .line 28
    cmp-long v0, v0, v2

    .line 30
    if-nez v0, :cond_0

    .line 32
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->o0()V

    .line 35
    :cond_0
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->n0()J

    .line 38
    move-result-wide v0

    .line 39
    long-to-int v0, v0

    .line 40
    invoke-static {p1, v0}, Ljava/lang/Math;->min(II)I

    .line 43
    move-result v0

    .line 44
    sub-int/2addr p1, v0

    .line 45
    iget-wide v1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 47
    int-to-long v3, v0

    .line 48
    add-long/2addr v1, v3

    .line 49
    iput-wide v1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 51
    goto :goto_0

    .line 52
    :cond_1
    return-void

    .line 53
    :cond_2
    if-gez p1, :cond_3

    .line 55
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->h()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 58
    move-result-object p1

    .line 59
    throw p1

    .line 60
    :cond_3
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->n()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 63
    move-result-object p1

    .line 64
    throw p1
.end method

.method public t(I)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x10
        }
        names = {
            "oldLimit"
        }
    .end annotation

    .prologue
    .line 1
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->p:I

    .line 3
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->q0()V

    .line 6
    return-void
.end method

.method public u(I)I
    .locals 1
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "byteLimit"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .prologue
    .line 1
    if-ltz p1, :cond_1

    .line 3
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->i()I

    .line 6
    move-result v0

    .line 7
    add-int/2addr p1, v0

    .line 8
    iget v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->p:I

    .line 10
    if-gt p1, v0, :cond_0

    .line 12
    iput p1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->p:I

    .line 14
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->q0()V

    .line 17
    return v0

    .line 18
    :cond_0
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->n()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 21
    move-result-object p1

    .line 22
    throw p1

    .line 23
    :cond_1
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->h()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 26
    move-result-object p1

    .line 27
    throw p1
.end method

.method public v()Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->R()J

    .line 4
    move-result-wide v0

    .line 5
    const-wide/16 v2, 0x0

    .line 7
    cmp-long v0, v0, v2

    .line 9
    if-eqz v0, :cond_0

    .line 11
    const/4 v0, 0x1

    .line 12
    return v0

    .line 13
    :cond_0
    const/4 v0, 0x0

    .line 14
    return v0
.end method

.method public w()[B
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->O()I

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p0, v0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->L(I)[B

    .line 8
    move-result-object v0

    .line 9
    return-object v0
.end method

.method public x()Ljava/nio/ByteBuffer;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->O()I

    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_1

    .line 7
    int-to-long v6, v0

    .line 8
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->n0()J

    .line 11
    move-result-wide v1

    .line 12
    cmp-long v1, v6, v1

    .line 14
    if-gtz v1, :cond_1

    .line 16
    iget-boolean v1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->l:Z

    .line 18
    if-nez v1, :cond_0

    .line 20
    iget-boolean v1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->m:Z

    .line 22
    if-eqz v1, :cond_0

    .line 24
    iget-wide v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 26
    add-long/2addr v0, v6

    .line 27
    iput-wide v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 29
    iget-wide v2, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->v:J

    .line 31
    sub-long v4, v0, v2

    .line 33
    sub-long/2addr v4, v6

    .line 34
    long-to-int v4, v4

    .line 35
    sub-long/2addr v0, v2

    .line 36
    long-to-int v0, v0

    .line 37
    invoke-direct {p0, v4, v0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t0(II)Ljava/nio/ByteBuffer;

    .line 40
    move-result-object v0

    .line 41
    return-object v0

    .line 42
    :cond_0
    new-array v3, v0, [B

    .line 44
    iget-wide v1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 46
    const-wide/16 v4, 0x0

    .line 48
    invoke-static/range {v1 .. v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->p(J[BJJ)V

    .line 51
    iget-wide v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 53
    add-long/2addr v0, v6

    .line 54
    iput-wide v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 56
    invoke-static {v3}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 59
    move-result-object v0

    .line 60
    return-object v0

    .line 61
    :cond_1
    if-lez v0, :cond_2

    .line 63
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->r0()I

    .line 66
    move-result v1

    .line 67
    if-gt v0, v1, :cond_2

    .line 69
    new-array v1, v0, [B

    .line 71
    const/4 v2, 0x0

    .line 72
    invoke-direct {p0, v1, v2, v0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->p0([BII)V

    .line 75
    invoke-static {v1}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    .line 78
    move-result-object v0

    .line 79
    return-object v0

    .line 80
    :cond_2
    if-nez v0, :cond_3

    .line 82
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/r1;->f:Ljava/nio/ByteBuffer;

    .line 84
    return-object v0

    .line 85
    :cond_3
    if-gez v0, :cond_4

    .line 87
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->h()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 90
    move-result-object v0

    .line 91
    throw v0

    .line 92
    :cond_4
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->n()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 95
    move-result-object v0

    .line 96
    throw v0
.end method

.method public y()Lcom/google/crypto/tink/shaded/protobuf/u;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->O()I

    .line 4
    move-result v0

    .line 5
    if-lez v0, :cond_1

    .line 7
    int-to-long v6, v0

    .line 8
    iget-wide v1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->w:J

    .line 10
    move-wide v3, v1

    .line 11
    iget-wide v1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 13
    sub-long/2addr v3, v1

    .line 14
    cmp-long v3, v6, v3

    .line 16
    if-gtz v3, :cond_1

    .line 18
    iget-boolean v3, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->l:Z

    .line 20
    if-eqz v3, :cond_0

    .line 22
    iget-boolean v3, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->m:Z

    .line 24
    if-eqz v3, :cond_0

    .line 26
    iget-wide v3, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->v:J

    .line 28
    sub-long/2addr v1, v3

    .line 29
    long-to-int v1, v1

    .line 30
    add-int/2addr v0, v1

    .line 31
    invoke-direct {p0, v1, v0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t0(II)Ljava/nio/ByteBuffer;

    .line 34
    move-result-object v0

    .line 35
    invoke-static {v0}, Lcom/google/crypto/tink/shaded/protobuf/u;->E0(Ljava/nio/ByteBuffer;)Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 38
    move-result-object v0

    .line 39
    iget-wide v1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 41
    add-long/2addr v1, v6

    .line 42
    iput-wide v1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 44
    return-object v0

    .line 45
    :cond_0
    new-array v3, v0, [B

    .line 47
    const-wide/16 v4, 0x0

    .line 49
    invoke-static/range {v1 .. v7}, Lcom/google/crypto/tink/shaded/protobuf/s4;->p(J[BJJ)V

    .line 52
    iget-wide v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 54
    add-long/2addr v0, v6

    .line 55
    iput-wide v0, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 57
    invoke-static {v3}, Lcom/google/crypto/tink/shaded/protobuf/u;->F0([B)Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 60
    move-result-object v0

    .line 61
    return-object v0

    .line 62
    :cond_1
    if-lez v0, :cond_5

    .line 64
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->r0()I

    .line 67
    move-result v1

    .line 68
    if-gt v0, v1, :cond_5

    .line 70
    iget-boolean v1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->l:Z

    .line 72
    if-eqz v1, :cond_4

    .line 74
    iget-boolean v1, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->m:Z

    .line 76
    if-eqz v1, :cond_4

    .line 78
    new-instance v1, Ljava/util/ArrayList;

    .line 80
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 83
    :goto_0
    if-lez v0, :cond_3

    .line 85
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->n0()J

    .line 88
    move-result-wide v2

    .line 89
    const-wide/16 v4, 0x0

    .line 91
    cmp-long v2, v2, v4

    .line 93
    if-nez v2, :cond_2

    .line 95
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->o0()V

    .line 98
    :cond_2
    invoke-direct {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->n0()J

    .line 101
    move-result-wide v2

    .line 102
    long-to-int v2, v2

    .line 103
    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    .line 106
    move-result v2

    .line 107
    iget-wide v3, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 109
    iget-wide v5, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->v:J

    .line 111
    sub-long/2addr v3, v5

    .line 112
    long-to-int v3, v3

    .line 113
    add-int v4, v3, v2

    .line 115
    invoke-direct {p0, v3, v4}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t0(II)Ljava/nio/ByteBuffer;

    .line 118
    move-result-object v3

    .line 119
    invoke-static {v3}, Lcom/google/crypto/tink/shaded/protobuf/u;->E0(Ljava/nio/ByteBuffer;)Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 122
    move-result-object v3

    .line 123
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 126
    sub-int/2addr v0, v2

    .line 127
    iget-wide v3, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 129
    int-to-long v5, v2

    .line 130
    add-long/2addr v3, v5

    .line 131
    iput-wide v3, p0, Lcom/google/crypto/tink/shaded/protobuf/z$c;->t:J

    .line 133
    goto :goto_0

    .line 134
    :cond_3
    invoke-static {v1}, Lcom/google/crypto/tink/shaded/protobuf/u;->n(Ljava/lang/Iterable;)Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 137
    move-result-object v0

    .line 138
    return-object v0

    .line 139
    :cond_4
    new-array v1, v0, [B

    .line 141
    const/4 v2, 0x0

    .line 142
    invoke-direct {p0, v1, v2, v0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->p0([BII)V

    .line 145
    invoke-static {v1}, Lcom/google/crypto/tink/shaded/protobuf/u;->F0([B)Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 148
    move-result-object v0

    .line 149
    return-object v0

    .line 150
    :cond_5
    if-nez v0, :cond_6

    .line 152
    sget-object v0, Lcom/google/crypto/tink/shaded/protobuf/u;->f:Lcom/google/crypto/tink/shaded/protobuf/u;

    .line 154
    return-object v0

    .line 155
    :cond_6
    if-gez v0, :cond_7

    .line 157
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->h()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 160
    move-result-object v0

    .line 161
    throw v0

    .line 162
    :cond_7
    invoke-static {}, Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;->n()Lcom/google/crypto/tink/shaded/protobuf/InvalidProtocolBufferException;

    .line 165
    move-result-object v0

    .line 166
    throw v0
.end method

.method public z()D
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/google/crypto/tink/shaded/protobuf/z$c;->N()J

    .line 4
    move-result-wide v0

    .line 5
    invoke-static {v0, v1}, Ljava/lang/Double;->longBitsToDouble(J)D

    .line 8
    move-result-wide v0

    .line 9
    return-wide v0
.end method
