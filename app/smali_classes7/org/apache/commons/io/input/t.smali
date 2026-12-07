.class public Lorg/apache/commons/io/input/t;
.super Ljava/lang/Object;
.source "Tailer.java"

# interfaces
.implements Ljava/lang/Runnable;


# static fields
.field private static final h:I = 0x3e8

.field private static final i:Ljava/lang/String;

.field private static final j:I = 0x1000


# instance fields
.field private final a:[B

.field private final b:Ljava/io/File;

.field private final c:J

.field private final d:Z

.field private final e:Lorg/apache/commons/io/input/u;

.field private final f:Z

.field private volatile g:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "r"

    sput-object v0, Lorg/apache/commons/io/input/t;->i:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/io/File;Lorg/apache/commons/io/input/u;)V
    .locals 6

    .prologue
    const/4 v5, 0x0

    const-wide/16 v3, 0x3e8

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    .line 1
    invoke-direct/range {v0 .. v5}, Lorg/apache/commons/io/input/t;-><init>(Ljava/io/File;Lorg/apache/commons/io/input/u;JZ)V

    return-void
.end method

.method public constructor <init>(Ljava/io/File;Lorg/apache/commons/io/input/u;J)V
    .locals 6

    .prologue
    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-wide v3, p3

    .line 2
    invoke-direct/range {v0 .. v5}, Lorg/apache/commons/io/input/t;-><init>(Ljava/io/File;Lorg/apache/commons/io/input/u;JZ)V

    return-void
.end method

.method public constructor <init>(Ljava/io/File;Lorg/apache/commons/io/input/u;JZ)V
    .locals 8

    .prologue
    const/4 v6, 0x0

    const/16 v7, 0x1000

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-wide v3, p3

    move v5, p5

    .line 4
    invoke-direct/range {v0 .. v7}, Lorg/apache/commons/io/input/t;-><init>(Ljava/io/File;Lorg/apache/commons/io/input/u;JZZI)V

    return-void
.end method

.method public constructor <init>(Ljava/io/File;Lorg/apache/commons/io/input/u;JZI)V
    .locals 8

    .prologue
    const/4 v6, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-wide v3, p3

    move v5, p5

    move v7, p6

    .line 5
    invoke-direct/range {v0 .. v7}, Lorg/apache/commons/io/input/t;-><init>(Ljava/io/File;Lorg/apache/commons/io/input/u;JZZI)V

    return-void
.end method

.method public constructor <init>(Ljava/io/File;Lorg/apache/commons/io/input/u;JZZ)V
    .locals 8

    .prologue
    const/16 v7, 0x1000

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-wide v3, p3

    move v5, p5

    move v6, p6

    .line 3
    invoke-direct/range {v0 .. v7}, Lorg/apache/commons/io/input/t;-><init>(Ljava/io/File;Lorg/apache/commons/io/input/u;JZZI)V

    return-void
.end method

.method public constructor <init>(Ljava/io/File;Lorg/apache/commons/io/input/u;JZZI)V
    .locals 1

    .prologue
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p0, Lorg/apache/commons/io/input/t;->g:Z

    .line 8
    iput-object p1, p0, Lorg/apache/commons/io/input/t;->b:Ljava/io/File;

    .line 9
    iput-wide p3, p0, Lorg/apache/commons/io/input/t;->c:J

    .line 10
    iput-boolean p5, p0, Lorg/apache/commons/io/input/t;->d:Z

    .line 11
    new-array p1, p7, [B

    iput-object p1, p0, Lorg/apache/commons/io/input/t;->a:[B

    .line 12
    iput-object p2, p0, Lorg/apache/commons/io/input/t;->e:Lorg/apache/commons/io/input/u;

    .line 13
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    iput-boolean p6, p0, Lorg/apache/commons/io/input/t;->f:Z

    return-void
.end method

.method public static a(Ljava/io/File;Lorg/apache/commons/io/input/u;)Lorg/apache/commons/io/input/t;
    .locals 6

    .prologue
    .line 1
    const/16 v5, 0x1000

    .line 3
    const-wide/16 v2, 0x3e8

    .line 5
    const/4 v4, 0x0

    .line 6
    move-object v0, p0

    .line 7
    move-object v1, p1

    .line 8
    invoke-static/range {v0 .. v5}, Lorg/apache/commons/io/input/t;->d(Ljava/io/File;Lorg/apache/commons/io/input/u;JZI)Lorg/apache/commons/io/input/t;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static b(Ljava/io/File;Lorg/apache/commons/io/input/u;J)Lorg/apache/commons/io/input/t;
    .locals 6

    .prologue
    .line 1
    const/16 v5, 0x1000

    .line 3
    const/4 v4, 0x0

    .line 4
    move-object v0, p0

    .line 5
    move-object v1, p1

    .line 6
    move-wide v2, p2

    .line 7
    invoke-static/range {v0 .. v5}, Lorg/apache/commons/io/input/t;->d(Ljava/io/File;Lorg/apache/commons/io/input/u;JZI)Lorg/apache/commons/io/input/t;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static c(Ljava/io/File;Lorg/apache/commons/io/input/u;JZ)Lorg/apache/commons/io/input/t;
    .locals 6

    .prologue
    .line 1
    const/16 v5, 0x1000

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-wide v2, p2

    .line 6
    move v4, p4

    .line 7
    invoke-static/range {v0 .. v5}, Lorg/apache/commons/io/input/t;->d(Ljava/io/File;Lorg/apache/commons/io/input/u;JZI)Lorg/apache/commons/io/input/t;

    .line 10
    move-result-object p0

    .line 11
    return-object p0
.end method

.method public static d(Ljava/io/File;Lorg/apache/commons/io/input/u;JZI)Lorg/apache/commons/io/input/t;
    .locals 8

    .prologue
    .line 1
    new-instance v0, Lorg/apache/commons/io/input/t;

    .line 3
    const/4 v6, 0x0

    .line 4
    move-object v1, p0

    .line 5
    move-object v2, p1

    .line 6
    move-wide v3, p2

    .line 7
    move v5, p4

    .line 8
    move v7, p5

    .line 9
    invoke-direct/range {v0 .. v7}, Lorg/apache/commons/io/input/t;-><init>(Ljava/io/File;Lorg/apache/commons/io/input/u;JZZI)V

    .line 12
    new-instance p0, Ljava/lang/Thread;

    .line 14
    invoke-direct {p0, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 17
    const/4 p1, 0x1

    .line 18
    invoke-virtual {p0, p1}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 21
    invoke-virtual {p0}, Ljava/lang/Thread;->start()V

    .line 24
    return-object v0
.end method

.method public static e(Ljava/io/File;Lorg/apache/commons/io/input/u;JZZ)Lorg/apache/commons/io/input/t;
    .locals 7

    .prologue
    .line 1
    const/16 v6, 0x1000

    .line 3
    move-object v0, p0

    .line 4
    move-object v1, p1

    .line 5
    move-wide v2, p2

    .line 6
    move v4, p4

    .line 7
    move v5, p5

    .line 8
    invoke-static/range {v0 .. v6}, Lorg/apache/commons/io/input/t;->f(Ljava/io/File;Lorg/apache/commons/io/input/u;JZZI)Lorg/apache/commons/io/input/t;

    .line 11
    move-result-object p0

    .line 12
    return-object p0
.end method

.method public static f(Ljava/io/File;Lorg/apache/commons/io/input/u;JZZI)Lorg/apache/commons/io/input/t;
    .locals 8

    .prologue
    .line 1
    new-instance v0, Lorg/apache/commons/io/input/t;

    .line 3
    move-object v1, p0

    .line 4
    move-object v2, p1

    .line 5
    move-wide v3, p2

    .line 6
    move v5, p4

    .line 7
    move v6, p5

    .line 8
    move v7, p6

    .line 9
    invoke-direct/range {v0 .. v7}, Lorg/apache/commons/io/input/t;-><init>(Ljava/io/File;Lorg/apache/commons/io/input/u;JZZI)V

    .line 12
    new-instance p0, Ljava/lang/Thread;

    .line 14
    invoke-direct {p0, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 17
    const/4 p1, 0x1

    .line 18
    invoke-virtual {p0, p1}, Ljava/lang/Thread;->setDaemon(Z)V

    .line 21
    invoke-virtual {p0}, Ljava/lang/Thread;->start()V

    .line 24
    return-object v0
.end method

.method private i(Ljava/io/RandomAccessFile;)J
    .locals 13
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    invoke-virtual {p1}, Ljava/io/RandomAccessFile;->getFilePointer()J

    .line 9
    move-result-wide v1

    .line 10
    const/4 v3, 0x0

    .line 11
    move-wide v4, v1

    .line 12
    move v6, v3

    .line 13
    :goto_0
    iget-boolean v7, p0, Lorg/apache/commons/io/input/t;->g:Z

    .line 15
    if-eqz v7, :cond_5

    .line 17
    iget-object v7, p0, Lorg/apache/commons/io/input/t;->a:[B

    .line 19
    invoke-virtual {p1, v7}, Ljava/io/RandomAccessFile;->read([B)I

    .line 22
    move-result v7

    .line 23
    const/4 v8, -0x1

    .line 24
    if-eq v7, v8, :cond_5

    .line 26
    move v8, v3

    .line 27
    :goto_1
    if-ge v8, v7, :cond_4

    .line 29
    iget-object v9, p0, Lorg/apache/commons/io/input/t;->a:[B

    .line 31
    aget-byte v9, v9, v8

    .line 33
    const/16 v10, 0xa

    .line 35
    const-wide/16 v11, 0x1

    .line 37
    if-eq v9, v10, :cond_3

    .line 39
    const/16 v10, 0xd

    .line 41
    if-eq v9, v10, :cond_1

    .line 43
    if-eqz v6, :cond_0

    .line 45
    iget-object v1, p0, Lorg/apache/commons/io/input/t;->e:Lorg/apache/commons/io/input/u;

    .line 47
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 50
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 53
    int-to-long v1, v8

    .line 54
    add-long/2addr v1, v4

    .line 55
    add-long/2addr v1, v11

    .line 56
    move v6, v3

    .line 57
    :cond_0
    int-to-char v9, v9

    .line 58
    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 61
    goto :goto_2

    .line 62
    :cond_1
    if-eqz v6, :cond_2

    .line 64
    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 67
    :cond_2
    const/4 v6, 0x1

    .line 68
    goto :goto_2

    .line 69
    :cond_3
    iget-object v1, p0, Lorg/apache/commons/io/input/t;->e:Lorg/apache/commons/io/input/u;

    .line 71
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 74
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->setLength(I)V

    .line 77
    int-to-long v1, v8

    .line 78
    add-long/2addr v1, v4

    .line 79
    add-long/2addr v1, v11

    .line 80
    move v6, v3

    .line 81
    :goto_2
    add-int/lit8 v8, v8, 0x1

    .line 83
    goto :goto_1

    .line 84
    :cond_4
    invoke-virtual {p1}, Ljava/io/RandomAccessFile;->getFilePointer()J

    .line 87
    move-result-wide v4

    .line 88
    goto :goto_0

    .line 89
    :cond_5
    invoke-virtual {p1, v1, v2}, Ljava/io/RandomAccessFile;->seek(J)V

    .line 92
    return-wide v1
.end method


# virtual methods
.method public g()J
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lorg/apache/commons/io/input/t;->c:J

    .line 3
    return-wide v0
.end method

.method public h()Ljava/io/File;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lorg/apache/commons/io/input/t;->b:Ljava/io/File;

    .line 3
    return-object v0
.end method

.method public j()V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lorg/apache/commons/io/input/t;->g:Z

    .line 4
    return-void
.end method

.method public run()V
    .locals 13

    .prologue
    .line 1
    const-wide/16 v0, 0x0

    .line 3
    const/4 v2, 0x0

    .line 4
    move-wide v3, v0

    .line 5
    move-wide v5, v3

    .line 6
    :catch_0
    :goto_0
    :try_start_0
    iget-boolean v7, p0, Lorg/apache/commons/io/input/t;->g:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_6
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    const-string v8, "r"

    .line 10
    if-eqz v7, :cond_2

    .line 12
    if-nez v2, :cond_2

    .line 14
    :try_start_1
    new-instance v7, Ljava/io/RandomAccessFile;

    .line 16
    iget-object v9, p0, Lorg/apache/commons/io/input/t;->b:Ljava/io/File;

    .line 18
    invoke-direct {v7, v9, v8}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_6
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 21
    move-object v2, v7

    .line 22
    goto :goto_1

    .line 23
    :catchall_0
    move-exception v0

    .line 24
    goto/16 :goto_a

    .line 26
    :catch_1
    :try_start_2
    iget-object v7, p0, Lorg/apache/commons/io/input/t;->e:Lorg/apache/commons/io/input/u;

    .line 28
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_6
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 31
    :goto_1
    if-nez v2, :cond_0

    .line 33
    :try_start_3
    iget-wide v7, p0, Lorg/apache/commons/io/input/t;->c:J

    .line 35
    invoke-static {v7, v8}, Ljava/lang/Thread;->sleep(J)V
    :try_end_3
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_0
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_6
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 38
    goto :goto_0

    .line 39
    :cond_0
    :try_start_4
    iget-boolean v3, p0, Lorg/apache/commons/io/input/t;->d:Z

    .line 41
    if-eqz v3, :cond_1

    .line 43
    iget-object v3, p0, Lorg/apache/commons/io/input/t;->b:Ljava/io/File;

    .line 45
    invoke-virtual {v3}, Ljava/io/File;->length()J

    .line 48
    move-result-wide v3

    .line 49
    move-wide v5, v3

    .line 50
    goto :goto_2

    .line 51
    :cond_1
    move-wide v5, v0

    .line 52
    :goto_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 55
    move-result-wide v3

    .line 56
    invoke-virtual {v2, v5, v6}, Ljava/io/RandomAccessFile;->seek(J)V

    .line 59
    goto :goto_0

    .line 60
    :cond_2
    :goto_3
    iget-boolean v7, p0, Lorg/apache/commons/io/input/t;->g:Z

    .line 62
    if-eqz v7, :cond_7

    .line 64
    iget-object v7, p0, Lorg/apache/commons/io/input/t;->b:Ljava/io/File;

    .line 66
    invoke-static {v7, v3, v4}, Lorg/apache/commons/io/i;->O(Ljava/io/File;J)Z

    .line 69
    move-result v7

    .line 70
    iget-object v9, p0, Lorg/apache/commons/io/input/t;->b:Ljava/io/File;

    .line 72
    invoke-virtual {v9}, Ljava/io/File;->length()J

    .line 75
    move-result-wide v9

    .line 76
    cmp-long v9, v9, v5

    .line 78
    if-gez v9, :cond_3

    .line 80
    iget-object v7, p0, Lorg/apache/commons/io/input/t;->e:Lorg/apache/commons/io/input/u;

    .line 82
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_6
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 85
    :try_start_5
    new-instance v7, Ljava/io/RandomAccessFile;

    .line 87
    iget-object v9, p0, Lorg/apache/commons/io/input/t;->b:Ljava/io/File;

    .line 89
    invoke-direct {v7, v9, v8}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_5
    .catch Ljava/io/FileNotFoundException; {:try_start_5 .. :try_end_5} :catch_4
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_6
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 92
    :try_start_6
    invoke-static {v2}, Lorg/apache/commons/io/m;->b(Ljava/io/Closeable;)V
    :try_end_6
    .catch Ljava/io/FileNotFoundException; {:try_start_6 .. :try_end_6} :catch_3
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_2
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 95
    move-wide v5, v0

    .line 96
    :goto_4
    move-object v2, v7

    .line 97
    goto :goto_3

    .line 98
    :catchall_1
    move-exception v0

    .line 99
    move-object v2, v7

    .line 100
    goto :goto_a

    .line 101
    :catch_2
    move-object v2, v7

    .line 102
    goto :goto_8

    .line 103
    :catch_3
    move-wide v5, v0

    .line 104
    move-object v2, v7

    .line 105
    :catch_4
    :try_start_7
    iget-object v7, p0, Lorg/apache/commons/io/input/t;->e:Lorg/apache/commons/io/input/u;

    .line 107
    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 110
    goto :goto_3

    .line 111
    :cond_3
    if-lez v9, :cond_4

    .line 113
    invoke-direct {p0, v2}, Lorg/apache/commons/io/input/t;->i(Ljava/io/RandomAccessFile;)J

    .line 116
    move-result-wide v3

    .line 117
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 120
    move-result-wide v5

    .line 121
    :goto_5
    move-wide v11, v5

    .line 122
    move-wide v5, v3

    .line 123
    move-wide v3, v11

    .line 124
    goto :goto_6

    .line 125
    :cond_4
    if-eqz v7, :cond_5

    .line 127
    invoke-virtual {v2, v0, v1}, Ljava/io/RandomAccessFile;->seek(J)V

    .line 130
    invoke-direct {p0, v2}, Lorg/apache/commons/io/input/t;->i(Ljava/io/RandomAccessFile;)J

    .line 133
    move-result-wide v3

    .line 134
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 137
    move-result-wide v5

    .line 138
    goto :goto_5

    .line 139
    :cond_5
    :goto_6
    iget-boolean v7, p0, Lorg/apache/commons/io/input/t;->f:Z

    .line 141
    if-eqz v7, :cond_6

    .line 143
    invoke-static {v2}, Lorg/apache/commons/io/m;->b(Ljava/io/Closeable;)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_6
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 146
    :cond_6
    :try_start_8
    iget-wide v9, p0, Lorg/apache/commons/io/input/t;->c:J

    .line 148
    invoke-static {v9, v10}, Ljava/lang/Thread;->sleep(J)V
    :try_end_8
    .catch Ljava/lang/InterruptedException; {:try_start_8 .. :try_end_8} :catch_5
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_6
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 151
    :catch_5
    :try_start_9
    iget-boolean v7, p0, Lorg/apache/commons/io/input/t;->g:Z

    .line 153
    if-eqz v7, :cond_2

    .line 155
    iget-boolean v7, p0, Lorg/apache/commons/io/input/t;->f:Z

    .line 157
    if-eqz v7, :cond_2

    .line 159
    new-instance v7, Ljava/io/RandomAccessFile;

    .line 161
    iget-object v9, p0, Lorg/apache/commons/io/input/t;->b:Ljava/io/File;

    .line 163
    invoke-direct {v7, v9, v8}, Ljava/io/RandomAccessFile;-><init>(Ljava/io/File;Ljava/lang/String;)V
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_6
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 166
    :try_start_a
    invoke-virtual {v7, v5, v6}, Ljava/io/RandomAccessFile;->seek(J)V
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_2
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    .line 169
    goto :goto_4

    .line 170
    :cond_7
    :goto_7
    invoke-static {v2}, Lorg/apache/commons/io/m;->b(Ljava/io/Closeable;)V

    .line 173
    goto :goto_9

    .line 174
    :catch_6
    :goto_8
    :try_start_b
    iget-object v0, p0, Lorg/apache/commons/io/input/t;->e:Lorg/apache/commons/io/input/u;

    .line 176
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    .line 179
    goto :goto_7

    .line 180
    :goto_9
    return-void

    .line 181
    :goto_a
    invoke-static {v2}, Lorg/apache/commons/io/m;->b(Ljava/io/Closeable;)V

    .line 184
    throw v0
.end method
