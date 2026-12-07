.class Lcom/qiniu/android/storage/e0;
.super Lcom/qiniu/android/storage/d0;
.source "UploadSourceUri.java"


# annotations
.annotation build Landroid/annotation/TargetApi;
    value = 0x13
.end annotation


# instance fields
.field private h:Ljava/lang/Exception;

.field private final i:Landroid/net/Uri;

.field private j:Landroid/content/ContentResolver;

.field private k:Ljava/lang/String;


# direct methods
.method constructor <init>(Landroid/net/Uri;Landroid/content/ContentResolver;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, v0}, Lcom/qiniu/android/storage/d0;-><init>(Ljava/io/InputStream;)V

    .line 5
    iput-object v0, p0, Lcom/qiniu/android/storage/e0;->h:Ljava/lang/Exception;

    .line 7
    const-string v0, ""

    .line 9
    iput-object v0, p0, Lcom/qiniu/android/storage/e0;->k:Ljava/lang/String;

    .line 11
    iput-object p1, p0, Lcom/qiniu/android/storage/e0;->i:Landroid/net/Uri;

    .line 13
    iput-object p2, p0, Lcom/qiniu/android/storage/e0;->j:Landroid/content/ContentResolver;

    .line 15
    invoke-virtual {p0}, Lcom/qiniu/android/storage/e0;->h()Z

    .line 18
    invoke-direct {p0}, Lcom/qiniu/android/storage/e0;->p()V

    .line 21
    return-void
.end method

.method private n()Ljava/io/InputStream;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/storage/e0;->i:Landroid/net/Uri;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-nez v0, :cond_0

    .line 6
    return-object v1

    .line 7
    :cond_0
    invoke-direct {p0}, Lcom/qiniu/android/storage/e0;->o()Landroid/content/ContentResolver;

    .line 10
    move-result-object v0

    .line 11
    if-nez v0, :cond_1

    .line 13
    return-object v1

    .line 14
    :cond_1
    iget-object v1, p0, Lcom/qiniu/android/storage/e0;->i:Landroid/net/Uri;

    .line 16
    invoke-virtual {v0, v1}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    .line 19
    move-result-object v0

    .line 20
    return-object v0
.end method

.method private o()Landroid/content/ContentResolver;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/storage/e0;->j:Landroid/content/ContentResolver;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    invoke-static {}, Lcom/qiniu/android/utils/g;->a()Landroid/content/Context;

    .line 9
    move-result-object v0

    .line 10
    if-eqz v0, :cond_1

    .line 12
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    .line 15
    move-result-object v0

    .line 16
    iput-object v0, p0, Lcom/qiniu/android/storage/e0;->j:Landroid/content/ContentResolver;

    .line 18
    :cond_1
    iget-object v0, p0, Lcom/qiniu/android/storage/e0;->j:Landroid/content/ContentResolver;

    .line 20
    return-object v0
.end method

.method private p()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/storage/e0;->i:Landroid/net/Uri;

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    const-string v1, "file"

    .line 8
    invoke-virtual {v0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 11
    move-result-object v0

    .line 12
    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 15
    move-result v0

    .line 16
    if-eqz v0, :cond_1

    .line 18
    invoke-direct {p0}, Lcom/qiniu/android/storage/e0;->r()V

    .line 21
    return-void

    .line 22
    :cond_1
    invoke-direct {p0}, Lcom/qiniu/android/storage/e0;->q()V

    .line 25
    return-void
.end method

.method private q()V
    .locals 7

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/qiniu/android/storage/e0;->o()Landroid/content/ContentResolver;

    .line 4
    move-result-object v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    goto/16 :goto_4

    .line 9
    :cond_0
    :try_start_0
    iget-object v1, p0, Lcom/qiniu/android/storage/e0;->i:Landroid/net/Uri;

    .line 11
    const/4 v3, 0x0

    .line 12
    const/4 v4, 0x0

    .line 13
    const/4 v5, 0x0

    .line 14
    const/4 v6, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    invoke-virtual/range {v0 .. v6}, Landroid/content/ContentResolver;->query(Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroid/os/CancellationSignal;)Landroid/database/Cursor;

    .line 19
    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    :goto_0
    move-object v1, v0

    .line 21
    goto :goto_1

    .line 22
    :catch_0
    move-exception v0

    .line 23
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 26
    const/4 v0, 0x0

    .line 27
    goto :goto_0

    .line 28
    :goto_1
    if-nez v1, :cond_1

    .line 30
    goto/16 :goto_4

    .line 32
    :cond_1
    :try_start_1
    invoke-interface {v1}, Landroid/database/Cursor;->moveToFirst()Z

    .line 35
    move-result v0

    .line 36
    if-eqz v0, :cond_5

    .line 38
    const-string v0, "_data"

    .line 40
    invoke-interface {v1, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 43
    move-result v0

    .line 44
    if-lez v0, :cond_2

    .line 46
    invoke-interface {v1, v0}, Landroid/database/Cursor;->isNull(I)Z

    .line 49
    move-result v2

    .line 50
    if-nez v2, :cond_2

    .line 52
    invoke-interface {v1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 55
    move-result-object v0

    .line 56
    if-eqz v0, :cond_2

    .line 58
    new-instance v2, Ljava/io/File;

    .line 60
    invoke-direct {v2, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 63
    invoke-virtual {v2}, Ljava/io/File;->length()J

    .line 66
    move-result-wide v3

    .line 67
    invoke-virtual {p0, v3, v4}, Lcom/qiniu/android/storage/d0;->m(J)V

    .line 70
    invoke-virtual {v2}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 73
    move-result-object v0

    .line 74
    invoke-virtual {p0, v0}, Lcom/qiniu/android/storage/d0;->j(Ljava/lang/String;)V

    .line 77
    new-instance v0, Ljava/lang/StringBuilder;

    .line 79
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 82
    invoke-virtual {v2}, Ljava/io/File;->lastModified()J

    .line 85
    move-result-wide v2

    .line 86
    const-wide/16 v4, 0x3e8

    .line 88
    div-long/2addr v2, v4

    .line 89
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 92
    const-string v2, ""

    .line 94
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 97
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 100
    move-result-object v0

    .line 101
    iput-object v0, p0, Lcom/qiniu/android/storage/e0;->k:Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 103
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 106
    return-void

    .line 107
    :catchall_0
    move-exception v0

    .line 108
    goto :goto_5

    .line 109
    :catch_1
    move-exception v0

    .line 110
    goto :goto_3

    .line 111
    :cond_2
    :try_start_2
    const-string v0, "_size"

    .line 113
    invoke-interface {v1, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 116
    move-result v0

    .line 117
    if-lez v0, :cond_3

    .line 119
    invoke-interface {v1, v0}, Landroid/database/Cursor;->isNull(I)Z

    .line 122
    move-result v2

    .line 123
    if-nez v2, :cond_3

    .line 125
    invoke-interface {v1, v0}, Landroid/database/Cursor;->getLong(I)J

    .line 128
    move-result-wide v2

    .line 129
    invoke-virtual {p0, v2, v3}, Lcom/qiniu/android/storage/d0;->m(J)V

    .line 132
    :cond_3
    const-string v0, "_display_name"

    .line 134
    invoke-interface {v1, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 137
    move-result v0

    .line 138
    if-lez v0, :cond_4

    .line 140
    invoke-interface {v1, v0}, Landroid/database/Cursor;->isNull(I)Z

    .line 143
    move-result v2

    .line 144
    if-nez v2, :cond_4

    .line 146
    invoke-interface {v1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 149
    move-result-object v0

    .line 150
    invoke-virtual {p0, v0}, Lcom/qiniu/android/storage/d0;->j(Ljava/lang/String;)V

    .line 153
    :cond_4
    const-string v0, "date_modified"

    .line 155
    invoke-interface {v1, v0}, Landroid/database/Cursor;->getColumnIndex(Ljava/lang/String;)I

    .line 158
    move-result v0

    .line 159
    if-lez v0, :cond_5

    .line 161
    invoke-interface {v1, v0}, Landroid/database/Cursor;->isNull(I)Z

    .line 164
    move-result v2

    .line 165
    if-nez v2, :cond_5

    .line 167
    invoke-interface {v1, v0}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    .line 170
    move-result-object v0

    .line 171
    iput-object v0, p0, Lcom/qiniu/android/storage/e0;->k:Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 173
    :cond_5
    :goto_2
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 176
    goto :goto_4

    .line 177
    :goto_3
    :try_start_3
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 180
    goto :goto_2

    .line 181
    :goto_4
    return-void

    .line 182
    :goto_5
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    .line 185
    throw v0
.end method

.method private r()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/storage/e0;->i:Landroid/net/Uri;

    .line 3
    invoke-virtual {v0}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    new-instance v0, Ljava/io/File;

    .line 11
    iget-object v1, p0, Lcom/qiniu/android/storage/e0;->i:Landroid/net/Uri;

    .line 13
    invoke-virtual {v1}, Landroid/net/Uri;->getPath()Ljava/lang/String;

    .line 16
    move-result-object v1

    .line 17
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 20
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 23
    move-result v1

    .line 24
    if-eqz v1, :cond_0

    .line 26
    invoke-virtual {v0}, Ljava/io/File;->isFile()Z

    .line 29
    move-result v1

    .line 30
    if-eqz v1, :cond_0

    .line 32
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    .line 35
    move-result-object v1

    .line 36
    invoke-virtual {p0, v1}, Lcom/qiniu/android/storage/d0;->j(Ljava/lang/String;)V

    .line 39
    invoke-virtual {v0}, Ljava/io/File;->length()J

    .line 42
    move-result-wide v1

    .line 43
    invoke-virtual {p0, v1, v2}, Lcom/qiniu/android/storage/d0;->m(J)V

    .line 46
    new-instance v1, Ljava/lang/StringBuilder;

    .line 48
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 51
    invoke-virtual {v0}, Ljava/io/File;->lastModified()J

    .line 54
    move-result-wide v2

    .line 55
    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 58
    const-string v0, ""

    .line 60
    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    move-result-object v0

    .line 67
    iput-object v0, p0, Lcom/qiniu/android/storage/e0;->k:Ljava/lang/String;

    .line 69
    :cond_0
    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .prologue
    .line 1
    invoke-virtual {p0}, Lcom/qiniu/android/storage/d0;->i()Ljava/io/InputStream;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    :try_start_0
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    return-void

    .line 11
    :catch_0
    :try_start_1
    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 14
    :catch_1
    :cond_0
    return-void
.end method

.method public b()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/storage/e0;->i:Landroid/net/Uri;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroid/net/Uri;->getScheme()Ljava/lang/String;

    .line 8
    move-result-object v0

    .line 9
    invoke-static {v0}, Lcom/qiniu/android/utils/w;->d(Ljava/lang/String;)Z

    .line 12
    move-result v0

    .line 13
    if-nez v0, :cond_0

    .line 15
    const/4 v0, 0x1

    .line 16
    return v0

    .line 17
    :cond_0
    const/4 v0, 0x0

    .line 18
    return v0
.end method

.method public d()Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 6
    invoke-virtual {p0}, Lcom/qiniu/android/storage/d0;->c()Ljava/lang/String;

    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, "_"

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-object v1, p0, Lcom/qiniu/android/storage/e0;->k:Ljava/lang/String;

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    move-result-object v0

    .line 27
    return-object v0
.end method

.method f()Ljava/lang/String;
    .locals 1

    .prologue
    .line 1
    const-string v0, "Uri"

    .line 3
    return-object v0
.end method

.method public g(IJ)[B
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/storage/e0;->h:Ljava/lang/Exception;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-super {p0, p1, p2, p3}, Lcom/qiniu/android/storage/d0;->g(IJ)[B

    .line 8
    move-result-object p1

    .line 9
    return-object p1

    .line 10
    :cond_0
    new-instance p1, Ljava/io/IOException;

    .line 12
    new-instance p2, Ljava/lang/StringBuilder;

    .line 14
    const-string p3, "Uri read data exception: "

    .line 16
    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    iget-object p3, p0, Lcom/qiniu/android/storage/e0;->h:Ljava/lang/Exception;

    .line 21
    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 24
    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 27
    move-result-object p2

    .line 28
    iget-object p3, p0, Lcom/qiniu/android/storage/e0;->h:Ljava/lang/Exception;

    .line 30
    invoke-direct {p1, p2, p3}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 33
    throw p1
.end method

.method public h()Z
    .locals 2

    .prologue
    .line 1
    invoke-super {p0}, Lcom/qiniu/android/storage/d0;->h()Z

    .line 4
    invoke-virtual {p0}, Lcom/qiniu/android/storage/e0;->a()V

    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, Lcom/qiniu/android/storage/e0;->h:Ljava/lang/Exception;

    .line 10
    :try_start_0
    invoke-direct {p0}, Lcom/qiniu/android/storage/e0;->n()Ljava/io/InputStream;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p0, v0}, Lcom/qiniu/android/storage/d0;->l(Ljava/io/InputStream;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 17
    goto :goto_0

    .line 18
    :catch_0
    move-exception v1

    .line 19
    iput-object v1, p0, Lcom/qiniu/android/storage/e0;->h:Ljava/lang/Exception;

    .line 21
    :goto_0
    if-eqz v0, :cond_0

    .line 23
    const/4 v0, 0x1

    .line 24
    goto :goto_1

    .line 25
    :cond_0
    const/4 v0, 0x0

    .line 26
    :goto_1
    return v0
.end method
