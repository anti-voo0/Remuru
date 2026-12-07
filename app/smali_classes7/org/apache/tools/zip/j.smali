.class public Lorg/apache/tools/zip/j;
.super Ljava/io/FilterOutputStream;
.source "ZipOutputStream.java"

# interfaces
.implements Ljava/lang/AutoCloseable;


# static fields
.field private static final r:[B

.field private static final s:[B

.field public static final t:I = 0x8

.field public static final u:I

.field protected static final v:Lorg/apache/tools/zip/i;

.field protected static final w:Lorg/apache/tools/zip/i;

.field protected static final x:Lorg/apache/tools/zip/i;

.field protected static final y:Lorg/apache/tools/zip/i;

.field private static final z:Lorg/apache/tools/zip/i;


# instance fields
.field private a:Lorg/apache/tools/zip/f;

.field private b:Ljava/lang/String;

.field private c:I

.field private d:Z

.field private e:I

.field private f:Ljava/util/Vector;

.field private g:Ljava/util/zip/CRC32;

.field private h:J

.field private i:J

.field private j:J

.field private k:Lorg/apache/tools/zip/i;

.field private l:Lorg/apache/tools/zip/i;

.field private m:Ljava/util/Hashtable;

.field private n:Ljava/lang/String;

.field protected o:Ljava/util/zip/Deflater;

.field protected p:[B

.field private q:Ljava/io/RandomAccessFile;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x2

    .line 2
    new-array v0, v0, [B

    .line 4
    fill-array-data v0, :array_0

    .line 7
    sput-object v0, Lorg/apache/tools/zip/j;->r:[B

    .line 9
    const/4 v0, 0x4

    .line 10
    new-array v0, v0, [B

    .line 12
    fill-array-data v0, :array_1

    .line 15
    sput-object v0, Lorg/apache/tools/zip/j;->s:[B

    .line 17
    new-instance v0, Lorg/apache/tools/zip/i;

    .line 19
    const-wide/32 v1, 0x4034b50

    .line 22
    invoke-direct {v0, v1, v2}, Lorg/apache/tools/zip/i;-><init>(J)V

    .line 25
    sput-object v0, Lorg/apache/tools/zip/j;->v:Lorg/apache/tools/zip/i;

    .line 27
    new-instance v0, Lorg/apache/tools/zip/i;

    .line 29
    const-wide/32 v1, 0x8074b50

    .line 32
    invoke-direct {v0, v1, v2}, Lorg/apache/tools/zip/i;-><init>(J)V

    .line 35
    sput-object v0, Lorg/apache/tools/zip/j;->w:Lorg/apache/tools/zip/i;

    .line 37
    new-instance v0, Lorg/apache/tools/zip/i;

    .line 39
    const-wide/32 v1, 0x2014b50    # 1.6619997E-316

    .line 42
    invoke-direct {v0, v1, v2}, Lorg/apache/tools/zip/i;-><init>(J)V

    .line 45
    sput-object v0, Lorg/apache/tools/zip/j;->x:Lorg/apache/tools/zip/i;

    .line 47
    new-instance v0, Lorg/apache/tools/zip/i;

    .line 49
    const-wide/32 v1, 0x6054b50

    .line 52
    invoke-direct {v0, v1, v2}, Lorg/apache/tools/zip/i;-><init>(J)V

    .line 55
    sput-object v0, Lorg/apache/tools/zip/j;->y:Lorg/apache/tools/zip/i;

    .line 57
    new-instance v0, Lorg/apache/tools/zip/i;

    .line 59
    const-wide/16 v1, 0x2100

    .line 61
    invoke-direct {v0, v1, v2}, Lorg/apache/tools/zip/i;-><init>(J)V

    .line 64
    sput-object v0, Lorg/apache/tools/zip/j;->z:Lorg/apache/tools/zip/i;

    .line 66
    return-void

    .line 4
    :array_0
    .array-data 1
        0x0t
        0x0t
    .end array-data

    .line 12
    nop

    :array_1
    .array-data 1
        0x0t
        0x0t
        0x0t
        0x0t
    .end array-data
.end method

.method public constructor <init>(Ljava/io/File;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    const/4 v0, 0x0

    .line 18
    invoke-direct {p0, v0}, Ljava/io/FilterOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 19
    const-string v1, ""

    iput-object v1, p0, Lorg/apache/tools/zip/j;->b:Ljava/lang/String;

    const/4 v1, -0x1

    .line 20
    iput v1, p0, Lorg/apache/tools/zip/j;->c:I

    const/4 v2, 0x0

    .line 21
    iput-boolean v2, p0, Lorg/apache/tools/zip/j;->d:Z

    const/16 v2, 0x8

    .line 22
    iput v2, p0, Lorg/apache/tools/zip/j;->e:I

    .line 23
    new-instance v2, Ljava/util/Vector;

    invoke-direct {v2}, Ljava/util/Vector;-><init>()V

    iput-object v2, p0, Lorg/apache/tools/zip/j;->f:Ljava/util/Vector;

    .line 24
    new-instance v2, Ljava/util/zip/CRC32;

    invoke-direct {v2}, Ljava/util/zip/CRC32;-><init>()V

    iput-object v2, p0, Lorg/apache/tools/zip/j;->g:Ljava/util/zip/CRC32;

    const-wide/16 v2, 0x0

    .line 25
    iput-wide v2, p0, Lorg/apache/tools/zip/j;->h:J

    .line 26
    iput-wide v2, p0, Lorg/apache/tools/zip/j;->i:J

    .line 27
    iput-wide v2, p0, Lorg/apache/tools/zip/j;->j:J

    .line 28
    new-instance v4, Lorg/apache/tools/zip/i;

    invoke-direct {v4, v2, v3}, Lorg/apache/tools/zip/i;-><init>(J)V

    iput-object v4, p0, Lorg/apache/tools/zip/j;->k:Lorg/apache/tools/zip/i;

    .line 29
    new-instance v4, Lorg/apache/tools/zip/i;

    invoke-direct {v4, v2, v3}, Lorg/apache/tools/zip/i;-><init>(J)V

    iput-object v4, p0, Lorg/apache/tools/zip/j;->l:Lorg/apache/tools/zip/i;

    .line 30
    new-instance v4, Ljava/util/Hashtable;

    invoke-direct {v4}, Ljava/util/Hashtable;-><init>()V

    iput-object v4, p0, Lorg/apache/tools/zip/j;->m:Ljava/util/Hashtable;

    .line 31
    iput-object v0, p0, Lorg/apache/tools/zip/j;->n:Ljava/lang/String;

    .line 32
    new-instance v4, Ljava/util/zip/Deflater;

    const/4 v5, 0x1

    invoke-direct {v4, v1, v5}, Ljava/util/zip/Deflater;-><init>(IZ)V

    iput-object v4, p0, Lorg/apache/tools/zip/j;->o:Ljava/util/zip/Deflater;

    const/16 v1, 0x200

    .line 33
    new-array v1, v1, [B

    iput-object v1, p0, Lorg/apache/tools/zip/j;->p:[B

    .line 34
    iput-object v0, p0, Lorg/apache/tools/zip/j;->q:Ljava/io/RandomAccessFile;

    .line 35
    :try_start_0
    new-instance v1, Ljava/io/RandomAccessFile;

    const-string v4, "rw"

    invoke-direct {v1, p1, v4}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V

    iput-object v1, p0, Lorg/apache/tools/zip/j;->q:Ljava/io/RandomAccessFile;

    .line 36
    invoke-virtual {v1, v2, v3}, Ljava/io/RandomAccessFile;->setLength(J)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    .line 37
    :catch_0
    iget-object v1, p0, Lorg/apache/tools/zip/j;->q:Ljava/io/RandomAccessFile;

    if-eqz v1, :cond_0

    .line 38
    :try_start_1
    invoke-virtual {v1}, Ljava/io/RandomAccessFile;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 39
    :catch_1
    iput-object v0, p0, Lorg/apache/tools/zip/j;->q:Ljava/io/RandomAccessFile;

    .line 40
    :cond_0
    new-instance v0, Ljava/io/FileOutputStream;

    invoke-direct {v0, p1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    iput-object v0, p0, Ljava/io/FilterOutputStream;->out:Ljava/io/OutputStream;

    return-void
.end method

.method public constructor <init>(Ljava/io/OutputStream;)V
    .locals 3

    .prologue
    .line 1
    invoke-direct {p0, p1}, Ljava/io/FilterOutputStream;-><init>(Ljava/io/OutputStream;)V

    .line 2
    const-string p1, ""

    iput-object p1, p0, Lorg/apache/tools/zip/j;->b:Ljava/lang/String;

    const/4 p1, -0x1

    .line 3
    iput p1, p0, Lorg/apache/tools/zip/j;->c:I

    const/4 v0, 0x0

    .line 4
    iput-boolean v0, p0, Lorg/apache/tools/zip/j;->d:Z

    const/16 v0, 0x8

    .line 5
    iput v0, p0, Lorg/apache/tools/zip/j;->e:I

    .line 6
    new-instance v0, Ljava/util/Vector;

    invoke-direct {v0}, Ljava/util/Vector;-><init>()V

    iput-object v0, p0, Lorg/apache/tools/zip/j;->f:Ljava/util/Vector;

    .line 7
    new-instance v0, Ljava/util/zip/CRC32;

    invoke-direct {v0}, Ljava/util/zip/CRC32;-><init>()V

    iput-object v0, p0, Lorg/apache/tools/zip/j;->g:Ljava/util/zip/CRC32;

    const-wide/16 v0, 0x0

    .line 8
    iput-wide v0, p0, Lorg/apache/tools/zip/j;->h:J

    .line 9
    iput-wide v0, p0, Lorg/apache/tools/zip/j;->i:J

    .line 10
    iput-wide v0, p0, Lorg/apache/tools/zip/j;->j:J

    .line 11
    new-instance v2, Lorg/apache/tools/zip/i;

    invoke-direct {v2, v0, v1}, Lorg/apache/tools/zip/i;-><init>(J)V

    iput-object v2, p0, Lorg/apache/tools/zip/j;->k:Lorg/apache/tools/zip/i;

    .line 12
    new-instance v2, Lorg/apache/tools/zip/i;

    invoke-direct {v2, v0, v1}, Lorg/apache/tools/zip/i;-><init>(J)V

    iput-object v2, p0, Lorg/apache/tools/zip/j;->l:Lorg/apache/tools/zip/i;

    .line 13
    new-instance v0, Ljava/util/Hashtable;

    invoke-direct {v0}, Ljava/util/Hashtable;-><init>()V

    iput-object v0, p0, Lorg/apache/tools/zip/j;->m:Ljava/util/Hashtable;

    const/4 v0, 0x0

    .line 14
    iput-object v0, p0, Lorg/apache/tools/zip/j;->n:Ljava/lang/String;

    .line 15
    new-instance v1, Ljava/util/zip/Deflater;

    const/4 v2, 0x1

    invoke-direct {v1, p1, v2}, Ljava/util/zip/Deflater;-><init>(IZ)V

    iput-object v1, p0, Lorg/apache/tools/zip/j;->o:Ljava/util/zip/Deflater;

    const/16 p1, 0x200

    .line 16
    new-array p1, p1, [B

    iput-object p1, p0, Lorg/apache/tools/zip/j;->p:[B

    .line 17
    iput-object v0, p0, Lorg/apache/tools/zip/j;->q:Ljava/io/RandomAccessFile;

    return-void
.end method

.method protected static a(I)J
    .locals 4

    .prologue
    .line 1
    if-gez p0, :cond_0

    .line 3
    const-wide v0, 0x100000000L

    .line 8
    int-to-long v2, p0

    .line 9
    add-long/2addr v2, v0

    .line 10
    return-wide v2

    .line 11
    :cond_0
    int-to-long v0, p0

    .line 12
    return-wide v0
.end method

.method protected static r(Ljava/util/Date;)Lorg/apache/tools/zip/i;
    .locals 8

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0}, Ljava/util/Date;->getYear()I

    .line 5
    move-result v1

    .line 6
    add-int/lit16 v2, v1, 0x76c

    .line 8
    invoke-virtual {p0}, Ljava/util/Date;->getMonth()I

    .line 11
    move-result v3

    .line 12
    const/4 v4, 0x1

    .line 13
    add-int/2addr v3, v4

    .line 14
    const/16 v5, 0x7bc

    .line 16
    if-ge v2, v5, :cond_0

    .line 18
    sget-object p0, Lorg/apache/tools/zip/j;->z:Lorg/apache/tools/zip/i;

    .line 20
    return-object p0

    .line 21
    :cond_0
    add-int/lit8 v1, v1, -0x50

    .line 23
    shl-int/lit8 v1, v1, 0x19

    .line 25
    shl-int/lit8 v2, v3, 0x15

    .line 27
    or-int/2addr v1, v2

    .line 28
    invoke-virtual {p0}, Ljava/util/Date;->getDate()I

    .line 31
    move-result v2

    .line 32
    const/16 v3, 0x10

    .line 34
    shl-int/2addr v2, v3

    .line 35
    or-int/2addr v1, v2

    .line 36
    invoke-virtual {p0}, Ljava/util/Date;->getHours()I

    .line 39
    move-result v2

    .line 40
    shl-int/lit8 v2, v2, 0xb

    .line 42
    or-int/2addr v1, v2

    .line 43
    invoke-virtual {p0}, Ljava/util/Date;->getMinutes()I

    .line 46
    move-result v2

    .line 47
    shl-int/lit8 v2, v2, 0x5

    .line 49
    or-int/2addr v1, v2

    .line 50
    invoke-virtual {p0}, Ljava/util/Date;->getSeconds()I

    .line 53
    move-result p0

    .line 54
    shr-int/2addr p0, v4

    .line 55
    or-int/2addr p0, v1

    .line 56
    int-to-long v1, p0

    .line 57
    const-wide/16 v5, 0xff

    .line 59
    and-long/2addr v5, v1

    .line 60
    long-to-int p0, v5

    .line 61
    int-to-byte p0, p0

    .line 62
    const-wide/32 v5, 0xff00

    .line 65
    and-long/2addr v5, v1

    .line 66
    const/16 v7, 0x8

    .line 68
    shr-long/2addr v5, v7

    .line 69
    long-to-int v5, v5

    .line 70
    int-to-byte v5, v5

    .line 71
    const-wide/32 v6, 0xff0000

    .line 74
    and-long/2addr v6, v1

    .line 75
    shr-long/2addr v6, v3

    .line 76
    long-to-int v3, v6

    .line 77
    int-to-byte v3, v3

    .line 78
    const-wide v6, 0xff000000L

    .line 83
    and-long/2addr v1, v6

    .line 84
    const/16 v6, 0x18

    .line 86
    shr-long/2addr v1, v6

    .line 87
    long-to-int v1, v1

    .line 88
    int-to-byte v1, v1

    .line 89
    const/4 v2, 0x4

    .line 90
    new-array v2, v2, [B

    .line 92
    aput-byte p0, v2, v0

    .line 94
    aput-byte v5, v2, v4

    .line 96
    const/4 p0, 0x2

    .line 97
    aput-byte v3, v2, p0

    .line 99
    const/4 p0, 0x3

    .line 100
    aput-byte v1, v2, p0

    .line 102
    new-instance p0, Lorg/apache/tools/zip/i;

    .line 104
    invoke-direct {p0, v2, v0}, Lorg/apache/tools/zip/i;-><init>([BI)V

    .line 107
    return-object p0
.end method


# virtual methods
.method public b()V
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    iget-object v0, p0, Lorg/apache/tools/zip/j;->g:Ljava/util/zip/CRC32;

    .line 8
    invoke-virtual {v0}, Ljava/util/zip/CRC32;->getValue()J

    .line 11
    move-result-wide v0

    .line 12
    iget-object v2, p0, Lorg/apache/tools/zip/j;->g:Ljava/util/zip/CRC32;

    .line 14
    invoke-virtual {v2}, Ljava/util/zip/CRC32;->reset()V

    .line 17
    iget-object v2, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 19
    invoke-virtual {v2}, Ljava/util/zip/ZipEntry;->getMethod()I

    .line 22
    move-result v2

    .line 23
    const/16 v3, 0x8

    .line 25
    if-ne v2, v3, :cond_2

    .line 27
    iget-object v2, p0, Lorg/apache/tools/zip/j;->o:Ljava/util/zip/Deflater;

    .line 29
    invoke-virtual {v2}, Ljava/util/zip/Deflater;->finish()V

    .line 32
    :goto_0
    iget-object v2, p0, Lorg/apache/tools/zip/j;->o:Ljava/util/zip/Deflater;

    .line 34
    invoke-virtual {v2}, Ljava/util/zip/Deflater;->finished()Z

    .line 37
    move-result v2

    .line 38
    if-nez v2, :cond_1

    .line 40
    invoke-virtual {p0}, Lorg/apache/tools/zip/j;->c()V

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    iget-object v2, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 46
    iget-object v3, p0, Lorg/apache/tools/zip/j;->o:Ljava/util/zip/Deflater;

    .line 48
    invoke-virtual {v3}, Ljava/util/zip/Deflater;->getTotalIn()I

    .line 51
    move-result v3

    .line 52
    invoke-static {v3}, Lorg/apache/tools/zip/j;->a(I)J

    .line 55
    move-result-wide v3

    .line 56
    invoke-virtual {v2, v3, v4}, Ljava/util/zip/ZipEntry;->setSize(J)V

    .line 59
    iget-object v2, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 61
    iget-object v3, p0, Lorg/apache/tools/zip/j;->o:Ljava/util/zip/Deflater;

    .line 63
    invoke-virtual {v3}, Ljava/util/zip/Deflater;->getTotalOut()I

    .line 66
    move-result v3

    .line 67
    invoke-static {v3}, Lorg/apache/tools/zip/j;->a(I)J

    .line 70
    move-result-wide v3

    .line 71
    invoke-virtual {v2, v3, v4}, Lorg/apache/tools/zip/f;->m(J)V

    .line 74
    iget-object v2, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 76
    invoke-virtual {v2, v0, v1}, Ljava/util/zip/ZipEntry;->setCrc(J)V

    .line 79
    iget-object v0, p0, Lorg/apache/tools/zip/j;->o:Ljava/util/zip/Deflater;

    .line 81
    invoke-virtual {v0}, Ljava/util/zip/Deflater;->reset()V

    .line 84
    iget-wide v0, p0, Lorg/apache/tools/zip/j;->h:J

    .line 86
    iget-object v2, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 88
    invoke-virtual {v2}, Lorg/apache/tools/zip/f;->getCompressedSize()J

    .line 91
    move-result-wide v2

    .line 92
    add-long/2addr v2, v0

    .line 93
    iput-wide v2, p0, Lorg/apache/tools/zip/j;->h:J

    .line 95
    goto/16 :goto_1

    .line 97
    :cond_2
    iget-object v2, p0, Lorg/apache/tools/zip/j;->q:Ljava/io/RandomAccessFile;

    .line 99
    if-nez v2, :cond_5

    .line 101
    iget-object v2, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 103
    invoke-virtual {v2}, Ljava/util/zip/ZipEntry;->getCrc()J

    .line 106
    move-result-wide v2

    .line 107
    cmp-long v2, v2, v0

    .line 109
    const-string v3, " instead of "

    .line 111
    const-string v4, ": "

    .line 113
    if-nez v2, :cond_4

    .line 115
    iget-object v0, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 117
    invoke-virtual {v0}, Ljava/util/zip/ZipEntry;->getSize()J

    .line 120
    move-result-wide v0

    .line 121
    iget-wide v5, p0, Lorg/apache/tools/zip/j;->h:J

    .line 123
    iget-wide v7, p0, Lorg/apache/tools/zip/j;->i:J

    .line 125
    sub-long/2addr v5, v7

    .line 126
    cmp-long v0, v0, v5

    .line 128
    if-nez v0, :cond_3

    .line 130
    goto :goto_1

    .line 131
    :cond_3
    new-instance v0, Ljava/util/zip/ZipException;

    .line 133
    new-instance v1, Ljava/lang/StringBuilder;

    .line 135
    const-string v2, "bad size for entry "

    .line 137
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 140
    iget-object v2, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 142
    invoke-virtual {v2}, Lorg/apache/tools/zip/f;->getName()Ljava/lang/String;

    .line 145
    move-result-object v2

    .line 146
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 149
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 152
    iget-object v2, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 154
    invoke-virtual {v2}, Ljava/util/zip/ZipEntry;->getSize()J

    .line 157
    move-result-wide v4

    .line 158
    invoke-virtual {v1, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 161
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 164
    iget-wide v2, p0, Lorg/apache/tools/zip/j;->h:J

    .line 166
    iget-wide v4, p0, Lorg/apache/tools/zip/j;->i:J

    .line 168
    sub-long/2addr v2, v4

    .line 169
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 172
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 175
    move-result-object v1

    .line 176
    invoke-direct {v0, v1}, Ljava/util/zip/ZipException;-><init>(Ljava/lang/String;)V

    .line 179
    throw v0

    .line 180
    :cond_4
    new-instance v2, Ljava/util/zip/ZipException;

    .line 182
    new-instance v5, Ljava/lang/StringBuilder;

    .line 184
    const-string v6, "bad CRC checksum for entry "

    .line 186
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 189
    iget-object v6, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 191
    invoke-virtual {v6}, Lorg/apache/tools/zip/f;->getName()Ljava/lang/String;

    .line 194
    move-result-object v6

    .line 195
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 198
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 201
    iget-object v4, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 203
    invoke-virtual {v4}, Ljava/util/zip/ZipEntry;->getCrc()J

    .line 206
    move-result-wide v6

    .line 207
    invoke-static {v6, v7}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    .line 210
    move-result-object v4

    .line 211
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 214
    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 217
    invoke-static {v0, v1}, Ljava/lang/Long;->toHexString(J)Ljava/lang/String;

    .line 220
    move-result-object v0

    .line 221
    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 224
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 227
    move-result-object v0

    .line 228
    invoke-direct {v2, v0}, Ljava/util/zip/ZipException;-><init>(Ljava/lang/String;)V

    .line 231
    throw v2

    .line 232
    :cond_5
    iget-wide v2, p0, Lorg/apache/tools/zip/j;->h:J

    .line 234
    iget-wide v4, p0, Lorg/apache/tools/zip/j;->i:J

    .line 236
    sub-long/2addr v2, v4

    .line 237
    iget-object v4, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 239
    invoke-virtual {v4, v2, v3}, Ljava/util/zip/ZipEntry;->setSize(J)V

    .line 242
    iget-object v4, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 244
    invoke-virtual {v4, v2, v3}, Lorg/apache/tools/zip/f;->m(J)V

    .line 247
    iget-object v2, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 249
    invoke-virtual {v2, v0, v1}, Ljava/util/zip/ZipEntry;->setCrc(J)V

    .line 252
    :goto_1
    iget-object v0, p0, Lorg/apache/tools/zip/j;->q:Ljava/io/RandomAccessFile;

    .line 254
    if-eqz v0, :cond_6

    .line 256
    invoke-virtual {v0}, Ljava/io/RandomAccessFile;->getFilePointer()J

    .line 259
    move-result-wide v0

    .line 260
    iget-object v2, p0, Lorg/apache/tools/zip/j;->q:Ljava/io/RandomAccessFile;

    .line 262
    iget-wide v3, p0, Lorg/apache/tools/zip/j;->j:J

    .line 264
    invoke-virtual {v2, v3, v4}, Ljava/io/RandomAccessFile;->seek(J)V

    .line 267
    new-instance v2, Lorg/apache/tools/zip/i;

    .line 269
    iget-object v3, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 271
    invoke-virtual {v3}, Ljava/util/zip/ZipEntry;->getCrc()J

    .line 274
    move-result-wide v3

    .line 275
    invoke-direct {v2, v3, v4}, Lorg/apache/tools/zip/i;-><init>(J)V

    .line 278
    invoke-virtual {v2}, Lorg/apache/tools/zip/i;->a()[B

    .line 281
    move-result-object v2

    .line 282
    const/4 v3, 0x0

    .line 283
    const/4 v4, 0x4

    .line 284
    invoke-virtual {p0, v2, v3, v4}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 287
    new-instance v2, Lorg/apache/tools/zip/i;

    .line 289
    iget-object v5, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 291
    invoke-virtual {v5}, Lorg/apache/tools/zip/f;->getCompressedSize()J

    .line 294
    move-result-wide v5

    .line 295
    invoke-direct {v2, v5, v6}, Lorg/apache/tools/zip/i;-><init>(J)V

    .line 298
    invoke-virtual {v2}, Lorg/apache/tools/zip/i;->a()[B

    .line 301
    move-result-object v2

    .line 302
    invoke-virtual {p0, v2, v3, v4}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 305
    new-instance v2, Lorg/apache/tools/zip/i;

    .line 307
    iget-object v5, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 309
    invoke-virtual {v5}, Ljava/util/zip/ZipEntry;->getSize()J

    .line 312
    move-result-wide v5

    .line 313
    invoke-direct {v2, v5, v6}, Lorg/apache/tools/zip/i;-><init>(J)V

    .line 316
    invoke-virtual {v2}, Lorg/apache/tools/zip/i;->a()[B

    .line 319
    move-result-object v2

    .line 320
    invoke-virtual {p0, v2, v3, v4}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 323
    iget-object v2, p0, Lorg/apache/tools/zip/j;->q:Ljava/io/RandomAccessFile;

    .line 325
    invoke-virtual {v2, v0, v1}, Ljava/io/RandomAccessFile;->seek(J)V

    .line 328
    :cond_6
    iget-object v0, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 330
    invoke-virtual {p0, v0}, Lorg/apache/tools/zip/j;->v(Lorg/apache/tools/zip/f;)V

    .line 333
    const/4 v0, 0x0

    .line 334
    iput-object v0, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 336
    return-void
.end method

.method protected final c()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lorg/apache/tools/zip/j;->o:Ljava/util/zip/Deflater;

    .line 3
    iget-object v1, p0, Lorg/apache/tools/zip/j;->p:[B

    .line 5
    array-length v2, v1

    .line 6
    const/4 v3, 0x0

    .line 7
    invoke-virtual {v0, v1, v3, v2}, Ljava/util/zip/Deflater;->deflate([BII)I

    .line 10
    move-result v0

    .line 11
    if-lez v0, :cond_0

    .line 13
    iget-object v1, p0, Lorg/apache/tools/zip/j;->p:[B

    .line 15
    invoke-virtual {p0, v1, v3, v0}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 18
    :cond_0
    return-void
.end method

.method public close()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/apache/tools/zip/j;->d()V

    .line 4
    iget-object v0, p0, Lorg/apache/tools/zip/j;->q:Ljava/io/RandomAccessFile;

    .line 6
    if-eqz v0, :cond_0

    .line 8
    invoke-virtual {v0}, Ljava/io/RandomAccessFile;->close()V

    .line 11
    :cond_0
    iget-object v0, p0, Ljava/io/FilterOutputStream;->out:Ljava/io/OutputStream;

    .line 13
    if-eqz v0, :cond_1

    .line 15
    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V

    .line 18
    :cond_1
    return-void
.end method

.method public d()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/apache/tools/zip/j;->b()V

    .line 4
    new-instance v0, Lorg/apache/tools/zip/i;

    .line 6
    iget-wide v1, p0, Lorg/apache/tools/zip/j;->h:J

    .line 8
    invoke-direct {v0, v1, v2}, Lorg/apache/tools/zip/i;-><init>(J)V

    .line 11
    iput-object v0, p0, Lorg/apache/tools/zip/j;->k:Lorg/apache/tools/zip/i;

    .line 13
    const/4 v0, 0x0

    .line 14
    :goto_0
    iget-object v1, p0, Lorg/apache/tools/zip/j;->f:Ljava/util/Vector;

    .line 16
    invoke-virtual {v1}, Ljava/util/Vector;->size()I

    .line 19
    move-result v1

    .line 20
    if-ge v0, v1, :cond_0

    .line 22
    iget-object v1, p0, Lorg/apache/tools/zip/j;->f:Ljava/util/Vector;

    .line 24
    invoke-virtual {v1, v0}, Ljava/util/Vector;->elementAt(I)Ljava/lang/Object;

    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Lorg/apache/tools/zip/f;

    .line 30
    invoke-virtual {p0, v1}, Lorg/apache/tools/zip/j;->u(Lorg/apache/tools/zip/f;)V

    .line 33
    add-int/lit8 v0, v0, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    new-instance v0, Lorg/apache/tools/zip/i;

    .line 38
    iget-wide v1, p0, Lorg/apache/tools/zip/j;->h:J

    .line 40
    iget-object v3, p0, Lorg/apache/tools/zip/j;->k:Lorg/apache/tools/zip/i;

    .line 42
    invoke-virtual {v3}, Lorg/apache/tools/zip/i;->b()J

    .line 45
    move-result-wide v3

    .line 46
    sub-long/2addr v1, v3

    .line 47
    invoke-direct {v0, v1, v2}, Lorg/apache/tools/zip/i;-><init>(J)V

    .line 50
    iput-object v0, p0, Lorg/apache/tools/zip/j;->l:Lorg/apache/tools/zip/i;

    .line 52
    invoke-virtual {p0}, Lorg/apache/tools/zip/j;->t()V

    .line 55
    iget-object v0, p0, Lorg/apache/tools/zip/j;->m:Ljava/util/Hashtable;

    .line 57
    invoke-virtual {v0}, Ljava/util/Hashtable;->clear()V

    .line 60
    iget-object v0, p0, Lorg/apache/tools/zip/j;->f:Ljava/util/Vector;

    .line 62
    invoke-virtual {v0}, Ljava/util/Vector;->removeAllElements()V

    .line 65
    return-void
.end method

.method protected e(Ljava/lang/String;)[B
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/util/zip/ZipException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lorg/apache/tools/zip/j;->n:Ljava/lang/String;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B

    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    :try_start_0
    invoke-virtual {p1, v0}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 13
    move-result-object p1
    :try_end_0
    .catch Ljava/io/UnsupportedEncodingException; {:try_start_0 .. :try_end_0} :catch_0

    .line 14
    return-object p1

    .line 15
    :catch_0
    move-exception p1

    .line 16
    new-instance v0, Ljava/util/zip/ZipException;

    .line 18
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 21
    move-result-object p1

    .line 22
    invoke-direct {v0, p1}, Ljava/util/zip/ZipException;-><init>(Ljava/lang/String;)V

    .line 25
    throw v0
.end method

.method public f()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/apache/tools/zip/j;->n:Ljava/lang/String;

    .line 3
    return-object v0
.end method

.method public flush()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Ljava/io/FilterOutputStream;->out:Ljava/io/OutputStream;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Ljava/io/OutputStream;->flush()V

    .line 8
    :cond_0
    return-void
.end method

.method public g()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/apache/tools/zip/j;->q:Ljava/io/RandomAccessFile;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    return v0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    return v0
.end method

.method public h(Lorg/apache/tools/zip/f;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Lorg/apache/tools/zip/j;->b()V

    .line 4
    iput-object p1, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 6
    iget-object v0, p0, Lorg/apache/tools/zip/j;->f:Ljava/util/Vector;

    .line 8
    invoke-virtual {v0, p1}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    .line 11
    iget-object p1, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 13
    invoke-virtual {p1}, Ljava/util/zip/ZipEntry;->getMethod()I

    .line 16
    move-result p1

    .line 17
    const/4 v0, -0x1

    .line 18
    if-ne p1, v0, :cond_0

    .line 20
    iget-object p1, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 22
    iget v0, p0, Lorg/apache/tools/zip/j;->e:I

    .line 24
    invoke-virtual {p1, v0}, Ljava/util/zip/ZipEntry;->setMethod(I)V

    .line 27
    :cond_0
    iget-object p1, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 29
    invoke-virtual {p1}, Ljava/util/zip/ZipEntry;->getTime()J

    .line 32
    move-result-wide v0

    .line 33
    const-wide/16 v2, -0x1

    .line 35
    cmp-long p1, v0, v2

    .line 37
    if-nez p1, :cond_1

    .line 39
    iget-object p1, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 41
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 44
    move-result-wide v0

    .line 45
    invoke-virtual {p1, v0, v1}, Ljava/util/zip/ZipEntry;->setTime(J)V

    .line 48
    :cond_1
    iget-object p1, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 50
    invoke-virtual {p1}, Ljava/util/zip/ZipEntry;->getMethod()I

    .line 53
    move-result p1

    .line 54
    if-nez p1, :cond_4

    .line 56
    iget-object p1, p0, Lorg/apache/tools/zip/j;->q:Ljava/io/RandomAccessFile;

    .line 58
    if-nez p1, :cond_4

    .line 60
    iget-object p1, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 62
    invoke-virtual {p1}, Ljava/util/zip/ZipEntry;->getSize()J

    .line 65
    move-result-wide v0

    .line 66
    cmp-long p1, v0, v2

    .line 68
    if-eqz p1, :cond_3

    .line 70
    iget-object p1, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 72
    invoke-virtual {p1}, Ljava/util/zip/ZipEntry;->getCrc()J

    .line 75
    move-result-wide v0

    .line 76
    cmp-long p1, v0, v2

    .line 78
    if-eqz p1, :cond_2

    .line 80
    iget-object p1, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 82
    invoke-virtual {p1}, Ljava/util/zip/ZipEntry;->getSize()J

    .line 85
    move-result-wide v0

    .line 86
    invoke-virtual {p1, v0, v1}, Lorg/apache/tools/zip/f;->m(J)V

    .line 89
    goto :goto_0

    .line 90
    :cond_2
    new-instance p1, Ljava/util/zip/ZipException;

    .line 92
    const-string v0, "crc checksum is required for STORED method when not writing to a file"

    .line 94
    invoke-direct {p1, v0}, Ljava/util/zip/ZipException;-><init>(Ljava/lang/String;)V

    .line 97
    throw p1

    .line 98
    :cond_3
    new-instance p1, Ljava/util/zip/ZipException;

    .line 100
    const-string v0, "uncompressed size is required for STORED method when not writing to a file"

    .line 102
    invoke-direct {p1, v0}, Ljava/util/zip/ZipException;-><init>(Ljava/lang/String;)V

    .line 105
    throw p1

    .line 106
    :cond_4
    :goto_0
    iget-object p1, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 108
    invoke-virtual {p1}, Ljava/util/zip/ZipEntry;->getMethod()I

    .line 111
    move-result p1

    .line 112
    const/16 v0, 0x8

    .line 114
    if-ne p1, v0, :cond_5

    .line 116
    iget-boolean p1, p0, Lorg/apache/tools/zip/j;->d:Z

    .line 118
    if-eqz p1, :cond_5

    .line 120
    iget-object p1, p0, Lorg/apache/tools/zip/j;->o:Ljava/util/zip/Deflater;

    .line 122
    iget v0, p0, Lorg/apache/tools/zip/j;->c:I

    .line 124
    invoke-virtual {p1, v0}, Ljava/util/zip/Deflater;->setLevel(I)V

    .line 127
    const/4 p1, 0x0

    .line 128
    iput-boolean p1, p0, Lorg/apache/tools/zip/j;->d:Z

    .line 130
    :cond_5
    iget-object p1, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 132
    invoke-virtual {p0, p1}, Lorg/apache/tools/zip/j;->x(Lorg/apache/tools/zip/f;)V

    .line 135
    return-void
.end method

.method public i(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lorg/apache/tools/zip/j;->b:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public k(Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Lorg/apache/tools/zip/j;->n:Ljava/lang/String;

    .line 3
    return-void
.end method

.method public o(I)V
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lorg/apache/tools/zip/j;->c:I

    .line 3
    if-eq v0, p1, :cond_0

    .line 5
    const/4 v0, 0x1

    .line 6
    goto :goto_0

    .line 7
    :cond_0
    const/4 v0, 0x0

    .line 8
    :goto_0
    iput-boolean v0, p0, Lorg/apache/tools/zip/j;->d:Z

    .line 10
    iput p1, p0, Lorg/apache/tools/zip/j;->c:I

    .line 12
    return-void
.end method

.method public p(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lorg/apache/tools/zip/j;->e:I

    .line 3
    return-void
.end method

.method protected t()V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lorg/apache/tools/zip/j;->y:Lorg/apache/tools/zip/i;

    .line 3
    invoke-virtual {v0}, Lorg/apache/tools/zip/i;->a()[B

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x4

    .line 9
    invoke-virtual {p0, v0, v1, v2}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 12
    sget-object v0, Lorg/apache/tools/zip/j;->r:[B

    .line 14
    invoke-virtual {p0, v0}, Lorg/apache/tools/zip/j;->y([B)V

    .line 17
    array-length v3, v0

    .line 18
    invoke-virtual {p0, v0, v1, v3}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 21
    new-instance v0, Lorg/apache/tools/zip/k;

    .line 23
    iget-object v3, p0, Lorg/apache/tools/zip/j;->f:Ljava/util/Vector;

    .line 25
    invoke-virtual {v3}, Ljava/util/Vector;->size()I

    .line 28
    move-result v3

    .line 29
    invoke-direct {v0, v3}, Lorg/apache/tools/zip/k;-><init>(I)V

    .line 32
    invoke-virtual {v0}, Lorg/apache/tools/zip/k;->a()[B

    .line 35
    move-result-object v0

    .line 36
    const/4 v3, 0x2

    .line 37
    invoke-virtual {p0, v0, v1, v3}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 40
    invoke-virtual {p0, v0, v1, v3}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 43
    iget-object v0, p0, Lorg/apache/tools/zip/j;->l:Lorg/apache/tools/zip/i;

    .line 45
    invoke-virtual {v0}, Lorg/apache/tools/zip/i;->a()[B

    .line 48
    move-result-object v0

    .line 49
    invoke-virtual {p0, v0, v1, v2}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 52
    iget-object v0, p0, Lorg/apache/tools/zip/j;->k:Lorg/apache/tools/zip/i;

    .line 54
    invoke-virtual {v0}, Lorg/apache/tools/zip/i;->a()[B

    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {p0, v0, v1, v2}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 61
    iget-object v0, p0, Lorg/apache/tools/zip/j;->b:Ljava/lang/String;

    .line 63
    invoke-virtual {p0, v0}, Lorg/apache/tools/zip/j;->e(Ljava/lang/String;)[B

    .line 66
    move-result-object v0

    .line 67
    new-instance v2, Lorg/apache/tools/zip/k;

    .line 69
    array-length v4, v0

    .line 70
    invoke-direct {v2, v4}, Lorg/apache/tools/zip/k;-><init>(I)V

    .line 73
    invoke-virtual {v2}, Lorg/apache/tools/zip/k;->a()[B

    .line 76
    move-result-object v2

    .line 77
    invoke-virtual {p0, v2, v1, v3}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 80
    array-length v2, v0

    .line 81
    invoke-virtual {p0, v0, v1, v2}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 84
    return-void
.end method

.method protected u(Lorg/apache/tools/zip/f;)V
    .locals 14
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lorg/apache/tools/zip/j;->x:Lorg/apache/tools/zip/i;

    .line 3
    invoke-virtual {v0}, Lorg/apache/tools/zip/i;->a()[B

    .line 6
    move-result-object v0

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x4

    .line 9
    invoke-virtual {p0, v0, v1, v2}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 12
    iget-wide v3, p0, Lorg/apache/tools/zip/j;->h:J

    .line 14
    const-wide/16 v5, 0x4

    .line 16
    add-long/2addr v3, v5

    .line 17
    iput-wide v3, p0, Lorg/apache/tools/zip/j;->h:J

    .line 19
    new-instance v0, Lorg/apache/tools/zip/k;

    .line 21
    invoke-virtual {p1}, Lorg/apache/tools/zip/f;->h()I

    .line 24
    move-result v3

    .line 25
    const/16 v4, 0x8

    .line 27
    shl-int/2addr v3, v4

    .line 28
    const/16 v7, 0x14

    .line 30
    or-int/2addr v3, v7

    .line 31
    invoke-direct {v0, v3}, Lorg/apache/tools/zip/k;-><init>(I)V

    .line 34
    invoke-virtual {v0}, Lorg/apache/tools/zip/k;->a()[B

    .line 37
    move-result-object v0

    .line 38
    const/4 v3, 0x2

    .line 39
    invoke-virtual {p0, v0, v1, v3}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 42
    iget-wide v8, p0, Lorg/apache/tools/zip/j;->h:J

    .line 44
    const-wide/16 v10, 0x2

    .line 46
    add-long/2addr v8, v10

    .line 47
    iput-wide v8, p0, Lorg/apache/tools/zip/j;->h:J

    .line 49
    invoke-virtual {p1}, Ljava/util/zip/ZipEntry;->getMethod()I

    .line 52
    move-result v0

    .line 53
    if-ne v0, v4, :cond_0

    .line 55
    iget-object v0, p0, Lorg/apache/tools/zip/j;->q:Ljava/io/RandomAccessFile;

    .line 57
    if-nez v0, :cond_0

    .line 59
    new-instance v0, Lorg/apache/tools/zip/k;

    .line 61
    invoke-direct {v0, v7}, Lorg/apache/tools/zip/k;-><init>(I)V

    .line 64
    invoke-virtual {v0}, Lorg/apache/tools/zip/k;->a()[B

    .line 67
    move-result-object v0

    .line 68
    invoke-virtual {p0, v0, v1, v3}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 71
    new-instance v0, Lorg/apache/tools/zip/k;

    .line 73
    invoke-direct {v0, v4}, Lorg/apache/tools/zip/k;-><init>(I)V

    .line 76
    invoke-virtual {v0}, Lorg/apache/tools/zip/k;->a()[B

    .line 79
    move-result-object v0

    .line 80
    invoke-virtual {p0, v0, v1, v3}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 83
    goto :goto_0

    .line 84
    :cond_0
    new-instance v0, Lorg/apache/tools/zip/k;

    .line 86
    const/16 v4, 0xa

    .line 88
    invoke-direct {v0, v4}, Lorg/apache/tools/zip/k;-><init>(I)V

    .line 91
    invoke-virtual {v0}, Lorg/apache/tools/zip/k;->a()[B

    .line 94
    move-result-object v0

    .line 95
    invoke-virtual {p0, v0, v1, v3}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 98
    sget-object v0, Lorg/apache/tools/zip/j;->r:[B

    .line 100
    invoke-virtual {p0, v0}, Lorg/apache/tools/zip/j;->y([B)V

    .line 103
    :goto_0
    iget-wide v7, p0, Lorg/apache/tools/zip/j;->h:J

    .line 105
    add-long/2addr v7, v5

    .line 106
    iput-wide v7, p0, Lorg/apache/tools/zip/j;->h:J

    .line 108
    new-instance v0, Lorg/apache/tools/zip/k;

    .line 110
    invoke-virtual {p1}, Ljava/util/zip/ZipEntry;->getMethod()I

    .line 113
    move-result v4

    .line 114
    invoke-direct {v0, v4}, Lorg/apache/tools/zip/k;-><init>(I)V

    .line 117
    invoke-virtual {v0}, Lorg/apache/tools/zip/k;->a()[B

    .line 120
    move-result-object v0

    .line 121
    invoke-virtual {p0, v0, v1, v3}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 124
    iget-wide v7, p0, Lorg/apache/tools/zip/j;->h:J

    .line 126
    add-long/2addr v7, v10

    .line 127
    iput-wide v7, p0, Lorg/apache/tools/zip/j;->h:J

    .line 129
    new-instance v0, Ljava/util/Date;

    .line 131
    invoke-virtual {p1}, Ljava/util/zip/ZipEntry;->getTime()J

    .line 134
    move-result-wide v7

    .line 135
    invoke-direct {v0, v7, v8}, Ljava/util/Date;-><init>(J)V

    .line 138
    invoke-static {v0}, Lorg/apache/tools/zip/j;->r(Ljava/util/Date;)Lorg/apache/tools/zip/i;

    .line 141
    move-result-object v0

    .line 142
    invoke-virtual {v0}, Lorg/apache/tools/zip/i;->a()[B

    .line 145
    move-result-object v0

    .line 146
    invoke-virtual {p0, v0, v1, v2}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 149
    iget-wide v7, p0, Lorg/apache/tools/zip/j;->h:J

    .line 151
    add-long/2addr v7, v5

    .line 152
    iput-wide v7, p0, Lorg/apache/tools/zip/j;->h:J

    .line 154
    new-instance v0, Lorg/apache/tools/zip/i;

    .line 156
    invoke-virtual {p1}, Ljava/util/zip/ZipEntry;->getCrc()J

    .line 159
    move-result-wide v7

    .line 160
    invoke-direct {v0, v7, v8}, Lorg/apache/tools/zip/i;-><init>(J)V

    .line 163
    invoke-virtual {v0}, Lorg/apache/tools/zip/i;->a()[B

    .line 166
    move-result-object v0

    .line 167
    invoke-virtual {p0, v0, v1, v2}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 170
    new-instance v0, Lorg/apache/tools/zip/i;

    .line 172
    invoke-virtual {p1}, Lorg/apache/tools/zip/f;->getCompressedSize()J

    .line 175
    move-result-wide v7

    .line 176
    invoke-direct {v0, v7, v8}, Lorg/apache/tools/zip/i;-><init>(J)V

    .line 179
    invoke-virtual {v0}, Lorg/apache/tools/zip/i;->a()[B

    .line 182
    move-result-object v0

    .line 183
    invoke-virtual {p0, v0, v1, v2}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 186
    new-instance v0, Lorg/apache/tools/zip/i;

    .line 188
    invoke-virtual {p1}, Ljava/util/zip/ZipEntry;->getSize()J

    .line 191
    move-result-wide v7

    .line 192
    invoke-direct {v0, v7, v8}, Lorg/apache/tools/zip/i;-><init>(J)V

    .line 195
    invoke-virtual {v0}, Lorg/apache/tools/zip/i;->a()[B

    .line 198
    move-result-object v0

    .line 199
    invoke-virtual {p0, v0, v1, v2}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 202
    iget-wide v7, p0, Lorg/apache/tools/zip/j;->h:J

    .line 204
    const-wide/16 v12, 0xc

    .line 206
    add-long/2addr v7, v12

    .line 207
    iput-wide v7, p0, Lorg/apache/tools/zip/j;->h:J

    .line 209
    invoke-virtual {p1}, Lorg/apache/tools/zip/f;->getName()Ljava/lang/String;

    .line 212
    move-result-object v0

    .line 213
    invoke-virtual {p0, v0}, Lorg/apache/tools/zip/j;->e(Ljava/lang/String;)[B

    .line 216
    move-result-object v0

    .line 217
    new-instance v4, Lorg/apache/tools/zip/k;

    .line 219
    array-length v7, v0

    .line 220
    invoke-direct {v4, v7}, Lorg/apache/tools/zip/k;-><init>(I)V

    .line 223
    invoke-virtual {v4}, Lorg/apache/tools/zip/k;->a()[B

    .line 226
    move-result-object v4

    .line 227
    invoke-virtual {p0, v4, v1, v3}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 230
    iget-wide v7, p0, Lorg/apache/tools/zip/j;->h:J

    .line 232
    add-long/2addr v7, v10

    .line 233
    iput-wide v7, p0, Lorg/apache/tools/zip/j;->h:J

    .line 235
    invoke-virtual {p1}, Lorg/apache/tools/zip/f;->c()[B

    .line 238
    move-result-object v4

    .line 239
    new-instance v7, Lorg/apache/tools/zip/k;

    .line 241
    array-length v8, v4

    .line 242
    invoke-direct {v7, v8}, Lorg/apache/tools/zip/k;-><init>(I)V

    .line 245
    invoke-virtual {v7}, Lorg/apache/tools/zip/k;->a()[B

    .line 248
    move-result-object v7

    .line 249
    invoke-virtual {p0, v7, v1, v3}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 252
    iget-wide v7, p0, Lorg/apache/tools/zip/j;->h:J

    .line 254
    add-long/2addr v7, v10

    .line 255
    iput-wide v7, p0, Lorg/apache/tools/zip/j;->h:J

    .line 257
    invoke-virtual {p1}, Ljava/util/zip/ZipEntry;->getComment()Ljava/lang/String;

    .line 260
    move-result-object v7

    .line 261
    if-nez v7, :cond_1

    .line 263
    const-string v7, ""

    .line 265
    :cond_1
    invoke-virtual {p0, v7}, Lorg/apache/tools/zip/j;->e(Ljava/lang/String;)[B

    .line 268
    move-result-object v7

    .line 269
    new-instance v8, Lorg/apache/tools/zip/k;

    .line 271
    array-length v9, v7

    .line 272
    invoke-direct {v8, v9}, Lorg/apache/tools/zip/k;-><init>(I)V

    .line 275
    invoke-virtual {v8}, Lorg/apache/tools/zip/k;->a()[B

    .line 278
    move-result-object v8

    .line 279
    invoke-virtual {p0, v8, v1, v3}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 282
    iget-wide v8, p0, Lorg/apache/tools/zip/j;->h:J

    .line 284
    add-long/2addr v8, v10

    .line 285
    iput-wide v8, p0, Lorg/apache/tools/zip/j;->h:J

    .line 287
    sget-object v8, Lorg/apache/tools/zip/j;->r:[B

    .line 289
    invoke-virtual {p0, v8}, Lorg/apache/tools/zip/j;->y([B)V

    .line 292
    iget-wide v8, p0, Lorg/apache/tools/zip/j;->h:J

    .line 294
    add-long/2addr v8, v10

    .line 295
    iput-wide v8, p0, Lorg/apache/tools/zip/j;->h:J

    .line 297
    new-instance v8, Lorg/apache/tools/zip/k;

    .line 299
    invoke-virtual {p1}, Lorg/apache/tools/zip/f;->f()I

    .line 302
    move-result v9

    .line 303
    invoke-direct {v8, v9}, Lorg/apache/tools/zip/k;-><init>(I)V

    .line 306
    invoke-virtual {v8}, Lorg/apache/tools/zip/k;->a()[B

    .line 309
    move-result-object v8

    .line 310
    invoke-virtual {p0, v8, v1, v3}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 313
    iget-wide v8, p0, Lorg/apache/tools/zip/j;->h:J

    .line 315
    add-long/2addr v8, v10

    .line 316
    iput-wide v8, p0, Lorg/apache/tools/zip/j;->h:J

    .line 318
    new-instance v3, Lorg/apache/tools/zip/i;

    .line 320
    invoke-virtual {p1}, Lorg/apache/tools/zip/f;->d()J

    .line 323
    move-result-wide v8

    .line 324
    invoke-direct {v3, v8, v9}, Lorg/apache/tools/zip/i;-><init>(J)V

    .line 327
    invoke-virtual {v3}, Lorg/apache/tools/zip/i;->a()[B

    .line 330
    move-result-object v3

    .line 331
    invoke-virtual {p0, v3, v1, v2}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 334
    iget-wide v8, p0, Lorg/apache/tools/zip/j;->h:J

    .line 336
    add-long/2addr v8, v5

    .line 337
    iput-wide v8, p0, Lorg/apache/tools/zip/j;->h:J

    .line 339
    iget-object v3, p0, Lorg/apache/tools/zip/j;->m:Ljava/util/Hashtable;

    .line 341
    invoke-virtual {v3, p1}, Ljava/util/Hashtable;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 344
    move-result-object p1

    .line 345
    check-cast p1, Lorg/apache/tools/zip/i;

    .line 347
    invoke-virtual {p1}, Lorg/apache/tools/zip/i;->a()[B

    .line 350
    move-result-object p1

    .line 351
    invoke-virtual {p0, p1, v1, v2}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 354
    iget-wide v2, p0, Lorg/apache/tools/zip/j;->h:J

    .line 356
    add-long/2addr v2, v5

    .line 357
    iput-wide v2, p0, Lorg/apache/tools/zip/j;->h:J

    .line 359
    array-length p1, v0

    .line 360
    invoke-virtual {p0, v0, v1, p1}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 363
    iget-wide v2, p0, Lorg/apache/tools/zip/j;->h:J

    .line 365
    array-length p1, v0

    .line 366
    int-to-long v5, p1

    .line 367
    add-long/2addr v2, v5

    .line 368
    iput-wide v2, p0, Lorg/apache/tools/zip/j;->h:J

    .line 370
    array-length p1, v4

    .line 371
    invoke-virtual {p0, v4, v1, p1}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 374
    iget-wide v2, p0, Lorg/apache/tools/zip/j;->h:J

    .line 376
    array-length p1, v4

    .line 377
    int-to-long v4, p1

    .line 378
    add-long/2addr v2, v4

    .line 379
    iput-wide v2, p0, Lorg/apache/tools/zip/j;->h:J

    .line 381
    array-length p1, v7

    .line 382
    invoke-virtual {p0, v7, v1, p1}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 385
    iget-wide v0, p0, Lorg/apache/tools/zip/j;->h:J

    .line 387
    array-length p1, v7

    .line 388
    int-to-long v2, p1

    .line 389
    add-long/2addr v0, v2

    .line 390
    iput-wide v0, p0, Lorg/apache/tools/zip/j;->h:J

    .line 392
    return-void
.end method

.method protected v(Lorg/apache/tools/zip/f;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p1}, Ljava/util/zip/ZipEntry;->getMethod()I

    .line 4
    move-result p1

    .line 5
    const/16 v0, 0x8

    .line 7
    if-ne p1, v0, :cond_1

    .line 9
    iget-object p1, p0, Lorg/apache/tools/zip/j;->q:Ljava/io/RandomAccessFile;

    .line 11
    if-eqz p1, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    sget-object p1, Lorg/apache/tools/zip/j;->w:Lorg/apache/tools/zip/i;

    .line 16
    invoke-virtual {p1}, Lorg/apache/tools/zip/i;->a()[B

    .line 19
    move-result-object p1

    .line 20
    const/4 v0, 0x0

    .line 21
    const/4 v1, 0x4

    .line 22
    invoke-virtual {p0, p1, v0, v1}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 25
    new-instance p1, Lorg/apache/tools/zip/i;

    .line 27
    iget-object v2, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 29
    invoke-virtual {v2}, Ljava/util/zip/ZipEntry;->getCrc()J

    .line 32
    move-result-wide v2

    .line 33
    invoke-direct {p1, v2, v3}, Lorg/apache/tools/zip/i;-><init>(J)V

    .line 36
    invoke-virtual {p1}, Lorg/apache/tools/zip/i;->a()[B

    .line 39
    move-result-object p1

    .line 40
    invoke-virtual {p0, p1, v0, v1}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 43
    new-instance p1, Lorg/apache/tools/zip/i;

    .line 45
    iget-object v2, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 47
    invoke-virtual {v2}, Lorg/apache/tools/zip/f;->getCompressedSize()J

    .line 50
    move-result-wide v2

    .line 51
    invoke-direct {p1, v2, v3}, Lorg/apache/tools/zip/i;-><init>(J)V

    .line 54
    invoke-virtual {p1}, Lorg/apache/tools/zip/i;->a()[B

    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p0, p1, v0, v1}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 61
    new-instance p1, Lorg/apache/tools/zip/i;

    .line 63
    iget-object v2, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    .line 65
    invoke-virtual {v2}, Ljava/util/zip/ZipEntry;->getSize()J

    .line 68
    move-result-wide v2

    .line 69
    invoke-direct {p1, v2, v3}, Lorg/apache/tools/zip/i;-><init>(J)V

    .line 72
    invoke-virtual {p1}, Lorg/apache/tools/zip/i;->a()[B

    .line 75
    move-result-object p1

    .line 76
    invoke-virtual {p0, p1, v0, v1}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 79
    iget-wide v0, p0, Lorg/apache/tools/zip/j;->h:J

    .line 81
    const-wide/16 v2, 0x10

    .line 83
    add-long/2addr v0, v2

    .line 84
    iput-wide v0, p0, Lorg/apache/tools/zip/j;->h:J

    .line 86
    :cond_1
    :goto_0
    return-void
.end method

.method public write(I)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    and-int/lit16 p1, p1, 0xff

    int-to-byte p1, p1

    const/4 v0, 0x1

    .line 9
    new-array v1, v0, [B

    const/4 v2, 0x0

    aput-byte p1, v1, v2

    .line 10
    invoke-virtual {p0, v1, v2, v0}, Lorg/apache/tools/zip/j;->write([BII)V

    return-void
.end method

.method public write([BII)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lorg/apache/tools/zip/j;->a:Lorg/apache/tools/zip/f;

    invoke-virtual {v0}, Ljava/util/zip/ZipEntry;->getMethod()I

    move-result v0

    const/16 v1, 0x8

    if-ne v0, v1, :cond_0

    if-lez p3, :cond_1

    .line 2
    iget-object v0, p0, Lorg/apache/tools/zip/j;->o:Ljava/util/zip/Deflater;

    invoke-virtual {v0}, Ljava/util/zip/Deflater;->finished()Z

    move-result v0

    if-nez v0, :cond_1

    .line 3
    iget-object v0, p0, Lorg/apache/tools/zip/j;->o:Ljava/util/zip/Deflater;

    invoke-virtual {v0, p1, p2, p3}, Ljava/util/zip/Deflater;->setInput([BII)V

    .line 4
    :goto_0
    iget-object v0, p0, Lorg/apache/tools/zip/j;->o:Ljava/util/zip/Deflater;

    invoke-virtual {v0}, Ljava/util/zip/Deflater;->needsInput()Z

    move-result v0

    if-nez v0, :cond_1

    .line 5
    invoke-virtual {p0}, Lorg/apache/tools/zip/j;->c()V

    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p0, p1, p2, p3}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 7
    iget-wide v0, p0, Lorg/apache/tools/zip/j;->h:J

    int-to-long v2, p3

    add-long/2addr v0, v2

    iput-wide v0, p0, Lorg/apache/tools/zip/j;->h:J

    .line 8
    :cond_1
    iget-object v0, p0, Lorg/apache/tools/zip/j;->g:Ljava/util/zip/CRC32;

    invoke-virtual {v0, p1, p2, p3}, Ljava/util/zip/CRC32;->update([BII)V

    return-void
.end method

.method protected x(Lorg/apache/tools/zip/f;)V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lorg/apache/tools/zip/j;->m:Ljava/util/Hashtable;

    .line 3
    new-instance v1, Lorg/apache/tools/zip/i;

    .line 5
    iget-wide v2, p0, Lorg/apache/tools/zip/j;->h:J

    .line 7
    invoke-direct {v1, v2, v3}, Lorg/apache/tools/zip/i;-><init>(J)V

    .line 10
    invoke-virtual {v0, p1, v1}, Ljava/util/Hashtable;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    sget-object v0, Lorg/apache/tools/zip/j;->v:Lorg/apache/tools/zip/i;

    .line 15
    invoke-virtual {v0}, Lorg/apache/tools/zip/i;->a()[B

    .line 18
    move-result-object v0

    .line 19
    const/4 v1, 0x0

    .line 20
    const/4 v2, 0x4

    .line 21
    invoke-virtual {p0, v0, v1, v2}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 24
    iget-wide v3, p0, Lorg/apache/tools/zip/j;->h:J

    .line 26
    const-wide/16 v5, 0x4

    .line 28
    add-long/2addr v3, v5

    .line 29
    iput-wide v3, p0, Lorg/apache/tools/zip/j;->h:J

    .line 31
    invoke-virtual {p1}, Ljava/util/zip/ZipEntry;->getMethod()I

    .line 34
    move-result v0

    .line 35
    const/16 v3, 0x8

    .line 37
    const/4 v4, 0x2

    .line 38
    if-ne v0, v3, :cond_0

    .line 40
    iget-object v0, p0, Lorg/apache/tools/zip/j;->q:Ljava/io/RandomAccessFile;

    .line 42
    if-nez v0, :cond_0

    .line 44
    new-instance v0, Lorg/apache/tools/zip/k;

    .line 46
    const/16 v7, 0x14

    .line 48
    invoke-direct {v0, v7}, Lorg/apache/tools/zip/k;-><init>(I)V

    .line 51
    invoke-virtual {v0}, Lorg/apache/tools/zip/k;->a()[B

    .line 54
    move-result-object v0

    .line 55
    invoke-virtual {p0, v0, v1, v4}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 58
    new-instance v0, Lorg/apache/tools/zip/k;

    .line 60
    invoke-direct {v0, v3}, Lorg/apache/tools/zip/k;-><init>(I)V

    .line 63
    invoke-virtual {v0}, Lorg/apache/tools/zip/k;->a()[B

    .line 66
    move-result-object v0

    .line 67
    invoke-virtual {p0, v0, v1, v4}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 70
    goto :goto_0

    .line 71
    :cond_0
    new-instance v0, Lorg/apache/tools/zip/k;

    .line 73
    const/16 v7, 0xa

    .line 75
    invoke-direct {v0, v7}, Lorg/apache/tools/zip/k;-><init>(I)V

    .line 78
    invoke-virtual {v0}, Lorg/apache/tools/zip/k;->a()[B

    .line 81
    move-result-object v0

    .line 82
    invoke-virtual {p0, v0, v1, v4}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 85
    sget-object v0, Lorg/apache/tools/zip/j;->r:[B

    .line 87
    invoke-virtual {p0, v0}, Lorg/apache/tools/zip/j;->y([B)V

    .line 90
    :goto_0
    iget-wide v7, p0, Lorg/apache/tools/zip/j;->h:J

    .line 92
    add-long/2addr v7, v5

    .line 93
    iput-wide v7, p0, Lorg/apache/tools/zip/j;->h:J

    .line 95
    new-instance v0, Lorg/apache/tools/zip/k;

    .line 97
    invoke-virtual {p1}, Ljava/util/zip/ZipEntry;->getMethod()I

    .line 100
    move-result v7

    .line 101
    invoke-direct {v0, v7}, Lorg/apache/tools/zip/k;-><init>(I)V

    .line 104
    invoke-virtual {v0}, Lorg/apache/tools/zip/k;->a()[B

    .line 107
    move-result-object v0

    .line 108
    invoke-virtual {p0, v0, v1, v4}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 111
    iget-wide v7, p0, Lorg/apache/tools/zip/j;->h:J

    .line 113
    const-wide/16 v9, 0x2

    .line 115
    add-long/2addr v7, v9

    .line 116
    iput-wide v7, p0, Lorg/apache/tools/zip/j;->h:J

    .line 118
    new-instance v0, Ljava/util/Date;

    .line 120
    invoke-virtual {p1}, Ljava/util/zip/ZipEntry;->getTime()J

    .line 123
    move-result-wide v7

    .line 124
    invoke-direct {v0, v7, v8}, Ljava/util/Date;-><init>(J)V

    .line 127
    invoke-static {v0}, Lorg/apache/tools/zip/j;->r(Ljava/util/Date;)Lorg/apache/tools/zip/i;

    .line 130
    move-result-object v0

    .line 131
    invoke-virtual {v0}, Lorg/apache/tools/zip/i;->a()[B

    .line 134
    move-result-object v0

    .line 135
    invoke-virtual {p0, v0, v1, v2}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 138
    iget-wide v7, p0, Lorg/apache/tools/zip/j;->h:J

    .line 140
    add-long/2addr v7, v5

    .line 141
    iput-wide v7, p0, Lorg/apache/tools/zip/j;->h:J

    .line 143
    iput-wide v7, p0, Lorg/apache/tools/zip/j;->j:J

    .line 145
    invoke-virtual {p1}, Ljava/util/zip/ZipEntry;->getMethod()I

    .line 148
    move-result v0

    .line 149
    if-eq v0, v3, :cond_2

    .line 151
    iget-object v0, p0, Lorg/apache/tools/zip/j;->q:Ljava/io/RandomAccessFile;

    .line 153
    if-eqz v0, :cond_1

    .line 155
    goto :goto_1

    .line 156
    :cond_1
    new-instance v0, Lorg/apache/tools/zip/i;

    .line 158
    invoke-virtual {p1}, Ljava/util/zip/ZipEntry;->getCrc()J

    .line 161
    move-result-wide v5

    .line 162
    invoke-direct {v0, v5, v6}, Lorg/apache/tools/zip/i;-><init>(J)V

    .line 165
    invoke-virtual {v0}, Lorg/apache/tools/zip/i;->a()[B

    .line 168
    move-result-object v0

    .line 169
    invoke-virtual {p0, v0, v1, v2}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 172
    new-instance v0, Lorg/apache/tools/zip/i;

    .line 174
    invoke-virtual {p1}, Ljava/util/zip/ZipEntry;->getSize()J

    .line 177
    move-result-wide v5

    .line 178
    invoke-direct {v0, v5, v6}, Lorg/apache/tools/zip/i;-><init>(J)V

    .line 181
    invoke-virtual {v0}, Lorg/apache/tools/zip/i;->a()[B

    .line 184
    move-result-object v0

    .line 185
    invoke-virtual {p0, v0, v1, v2}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 188
    new-instance v0, Lorg/apache/tools/zip/i;

    .line 190
    invoke-virtual {p1}, Ljava/util/zip/ZipEntry;->getSize()J

    .line 193
    move-result-wide v5

    .line 194
    invoke-direct {v0, v5, v6}, Lorg/apache/tools/zip/i;-><init>(J)V

    .line 197
    invoke-virtual {v0}, Lorg/apache/tools/zip/i;->a()[B

    .line 200
    move-result-object v0

    .line 201
    invoke-virtual {p0, v0, v1, v2}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 204
    goto :goto_2

    .line 205
    :cond_2
    :goto_1
    sget-object v0, Lorg/apache/tools/zip/j;->s:[B

    .line 207
    invoke-virtual {p0, v0}, Lorg/apache/tools/zip/j;->y([B)V

    .line 210
    array-length v2, v0

    .line 211
    invoke-virtual {p0, v0, v1, v2}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 214
    array-length v2, v0

    .line 215
    invoke-virtual {p0, v0, v1, v2}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 218
    :goto_2
    iget-wide v2, p0, Lorg/apache/tools/zip/j;->h:J

    .line 220
    const-wide/16 v5, 0xc

    .line 222
    add-long/2addr v2, v5

    .line 223
    iput-wide v2, p0, Lorg/apache/tools/zip/j;->h:J

    .line 225
    invoke-virtual {p1}, Lorg/apache/tools/zip/f;->getName()Ljava/lang/String;

    .line 228
    move-result-object v0

    .line 229
    invoke-virtual {p0, v0}, Lorg/apache/tools/zip/j;->e(Ljava/lang/String;)[B

    .line 232
    move-result-object v0

    .line 233
    new-instance v2, Lorg/apache/tools/zip/k;

    .line 235
    array-length v3, v0

    .line 236
    invoke-direct {v2, v3}, Lorg/apache/tools/zip/k;-><init>(I)V

    .line 239
    invoke-virtual {v2}, Lorg/apache/tools/zip/k;->a()[B

    .line 242
    move-result-object v2

    .line 243
    invoke-virtual {p0, v2, v1, v4}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 246
    iget-wide v2, p0, Lorg/apache/tools/zip/j;->h:J

    .line 248
    add-long/2addr v2, v9

    .line 249
    iput-wide v2, p0, Lorg/apache/tools/zip/j;->h:J

    .line 251
    invoke-virtual {p1}, Lorg/apache/tools/zip/f;->g()[B

    .line 254
    move-result-object p1

    .line 255
    new-instance v2, Lorg/apache/tools/zip/k;

    .line 257
    array-length v3, p1

    .line 258
    invoke-direct {v2, v3}, Lorg/apache/tools/zip/k;-><init>(I)V

    .line 261
    invoke-virtual {v2}, Lorg/apache/tools/zip/k;->a()[B

    .line 264
    move-result-object v2

    .line 265
    invoke-virtual {p0, v2, v1, v4}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 268
    iget-wide v2, p0, Lorg/apache/tools/zip/j;->h:J

    .line 270
    add-long/2addr v2, v9

    .line 271
    iput-wide v2, p0, Lorg/apache/tools/zip/j;->h:J

    .line 273
    array-length v2, v0

    .line 274
    invoke-virtual {p0, v0, v1, v2}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 277
    iget-wide v2, p0, Lorg/apache/tools/zip/j;->h:J

    .line 279
    array-length v0, v0

    .line 280
    int-to-long v4, v0

    .line 281
    add-long/2addr v2, v4

    .line 282
    iput-wide v2, p0, Lorg/apache/tools/zip/j;->h:J

    .line 284
    array-length v0, p1

    .line 285
    invoke-virtual {p0, p1, v1, v0}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 288
    iget-wide v0, p0, Lorg/apache/tools/zip/j;->h:J

    .line 290
    array-length p1, p1

    .line 291
    int-to-long v2, p1

    .line 292
    add-long/2addr v0, v2

    .line 293
    iput-wide v0, p0, Lorg/apache/tools/zip/j;->h:J

    .line 295
    iput-wide v0, p0, Lorg/apache/tools/zip/j;->i:J

    .line 297
    return-void
.end method

.method protected final y([B)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    array-length v0, p1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, p1, v1, v0}, Lorg/apache/tools/zip/j;->z([BII)V

    .line 6
    return-void
.end method

.method protected final z([BII)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lorg/apache/tools/zip/j;->q:Ljava/io/RandomAccessFile;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0, p1, p2, p3}, Ljava/io/RandomAccessFile;->write([BII)V

    .line 8
    return-void

    .line 9
    :cond_0
    iget-object v0, p0, Ljava/io/FilterOutputStream;->out:Ljava/io/OutputStream;

    .line 11
    invoke-virtual {v0, p1, p2, p3}, Ljava/io/OutputStream;->write([BII)V

    .line 14
    return-void
.end method
