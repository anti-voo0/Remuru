.class Lcom/qiniu/android/storage/x;
.super Lcom/qiniu/android/storage/w;
.source "UploadInfoV1.java"


# static fields
.field private static final i:Ljava/lang/String;

.field private static final j:Ljava/lang/String;

.field private static final k:I = 0x400000

.field private static final l:I = 0x2


# instance fields
.field private final e:I

.field private f:Lcom/qiniu/android/utils/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/qiniu/android/utils/p<",
            "Lcom/qiniu/android/storage/u;",
            ">;"
        }
    .end annotation
.end field

.field private g:Z

.field private h:Ljava/io/IOException;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "infoType"

    sput-object v0, Lcom/qiniu/android/storage/x;->i:Ljava/lang/String;

    const-string v0, "UploadInfoV1"

    sput-object v0, Lcom/qiniu/android/storage/x;->j:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>(Lcom/qiniu/android/storage/b0;ILcom/qiniu/android/utils/p;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/qiniu/android/storage/b0;",
            "I",
            "Lcom/qiniu/android/utils/p<",
            "Lcom/qiniu/android/storage/u;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/qiniu/android/storage/w;-><init>(Lcom/qiniu/android/storage/b0;)V

    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lcom/qiniu/android/storage/x;->g:Z

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, Lcom/qiniu/android/storage/x;->h:Ljava/io/IOException;

    .line 4
    iput p2, p0, Lcom/qiniu/android/storage/x;->e:I

    .line 5
    iput-object p3, p0, Lcom/qiniu/android/storage/x;->f:Lcom/qiniu/android/utils/p;

    return-void
.end method

.method constructor <init>(Lcom/qiniu/android/storage/b0;Lcom/qiniu/android/storage/c;)V
    .locals 1

    .prologue
    .line 6
    invoke-direct {p0, p1}, Lcom/qiniu/android/storage/w;-><init>(Lcom/qiniu/android/storage/b0;)V

    const/4 p1, 0x0

    .line 7
    iput-boolean p1, p0, Lcom/qiniu/android/storage/x;->g:Z

    const/4 p1, 0x0

    .line 8
    iput-object p1, p0, Lcom/qiniu/android/storage/x;->h:Ljava/io/IOException;

    .line 9
    iget-boolean p1, p2, Lcom/qiniu/android/storage/c;->j:Z

    const/high16 v0, 0x400000

    if-nez p1, :cond_1

    iget p1, p2, Lcom/qiniu/android/storage/c;->b:I

    if-le p1, v0, :cond_0

    goto :goto_0

    .line 10
    :cond_0
    iput p1, p0, Lcom/qiniu/android/storage/x;->e:I

    goto :goto_1

    .line 11
    :cond_1
    :goto_0
    iput v0, p0, Lcom/qiniu/android/storage/x;->e:I

    .line 12
    :goto_1
    new-instance p1, Lcom/qiniu/android/utils/p;

    const/4 p2, 0x2

    .line 13
    invoke-direct {p1, p2, p2}, Ljava/util/Vector;-><init>(II)V

    .line 14
    iput-object p1, p0, Lcom/qiniu/android/storage/x;->f:Lcom/qiniu/android/utils/p;

    return-void
.end method

.method static q(Lcom/qiniu/android/storage/b0;Lorg/json/JSONObject;)Lcom/qiniu/android/storage/x;
    .locals 6

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    goto :goto_1

    .line 4
    :cond_0
    :try_start_0
    const-string v0, "infoType"

    .line 6
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    .line 9
    move-result-object v0

    .line 10
    const-string v1, "dataSize"

    .line 12
    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 15
    move-result v1

    .line 16
    const-string v2, "blockList"

    .line 18
    invoke-virtual {p1, v2}, Lorg/json/JSONObject;->getJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;

    .line 21
    move-result-object v2

    .line 22
    new-instance v3, Lcom/qiniu/android/utils/p;

    .line 24
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    .line 27
    move-result v4

    .line 28
    const/4 v5, 0x2

    .line 29
    invoke-direct {v3, v4, v5}, Ljava/util/Vector;-><init>(II)V

    .line 32
    const/4 v4, 0x0

    .line 33
    :goto_0
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    .line 36
    move-result v5

    .line 37
    if-ge v4, v5, :cond_2

    .line 39
    invoke-virtual {v2, v4}, Lorg/json/JSONArray;->getJSONObject(I)Lorg/json/JSONObject;

    .line 42
    move-result-object v5
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_1

    .line 43
    :try_start_1
    invoke-static {v5}, Lcom/qiniu/android/storage/u;->a(Lorg/json/JSONObject;)Lcom/qiniu/android/storage/u;

    .line 46
    move-result-object v5

    .line 47
    if-eqz v5, :cond_1

    .line 49
    invoke-virtual {v3, v5}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 52
    :cond_1
    add-int/lit8 v4, v4, 0x1

    .line 54
    goto :goto_0

    .line 55
    :catch_0
    :cond_2
    new-instance v2, Lcom/qiniu/android/storage/x;

    .line 57
    invoke-direct {v2, p0, v1, v3}, Lcom/qiniu/android/storage/x;-><init>(Lcom/qiniu/android/storage/b0;ILcom/qiniu/android/utils/p;)V

    .line 60
    invoke-virtual {v2, p1}, Lcom/qiniu/android/storage/w;->m(Lorg/json/JSONObject;)V

    .line 63
    const-string p1, "UploadInfoV1"

    .line 65
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 68
    move-result p1

    .line 69
    if-eqz p1, :cond_4

    .line 71
    invoke-virtual {p0}, Lcom/qiniu/android/storage/b0;->d()Ljava/lang/String;

    .line 74
    move-result-object p0

    .line 75
    invoke-virtual {v2}, Lcom/qiniu/android/storage/w;->e()Ljava/lang/String;

    .line 78
    move-result-object p1

    .line 79
    invoke-virtual {p0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 82
    move-result p0

    .line 83
    if-nez p0, :cond_3

    .line 85
    goto :goto_1

    .line 86
    :cond_3
    return-object v2

    .line 87
    :catch_1
    :cond_4
    :goto_1
    const/4 p0, 0x0

    .line 88
    return-object p0
.end method

.method private s(Lcom/qiniu/android/storage/u;)Lcom/qiniu/android/storage/u;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    goto/16 :goto_1

    .line 5
    :cond_0
    invoke-virtual {p1}, Lcom/qiniu/android/storage/u;->g()Lcom/qiniu/android/storage/v;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Lcom/qiniu/android/storage/v;->d()Lcom/qiniu/android/storage/v$b;

    .line 12
    move-result-object v1

    .line 13
    sget-object v2, Lcom/qiniu/android/storage/v$b;->WaitToUpload:Lcom/qiniu/android/storage/v$b;

    .line 15
    if-ne v1, v2, :cond_1

    .line 17
    iget-object v0, v0, Lcom/qiniu/android/storage/v;->h:[B

    .line 19
    if-eqz v0, :cond_1

    .line 21
    return-object p1

    .line 22
    :cond_1
    iget v0, p1, Lcom/qiniu/android/storage/u;->b:I

    .line 24
    iget-wide v1, p1, Lcom/qiniu/android/storage/u;->a:J

    .line 26
    invoke-virtual {p0, v0, v1, v2}, Lcom/qiniu/android/storage/w;->k(IJ)[B

    .line 29
    move-result-object v0

    .line 30
    if-eqz v0, :cond_7

    .line 32
    array-length v1, v0

    .line 33
    if-nez v1, :cond_2

    .line 35
    goto :goto_1

    .line 36
    :cond_2
    invoke-static {v0}, Lcom/qiniu/android/utils/r;->a([B)Ljava/lang/String;

    .line 39
    move-result-object v1

    .line 40
    array-length v2, v0

    .line 41
    iget v3, p1, Lcom/qiniu/android/storage/u;->b:I

    .line 43
    if-ne v2, v3, :cond_3

    .line 45
    iget-object v2, p1, Lcom/qiniu/android/storage/u;->f:Ljava/lang/String;

    .line 47
    if-eqz v2, :cond_3

    .line 49
    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 52
    move-result v2

    .line 53
    if-nez v2, :cond_4

    .line 55
    :cond_3
    new-instance v3, Lcom/qiniu/android/storage/u;

    .line 57
    iget-wide v4, p1, Lcom/qiniu/android/storage/u;->a:J

    .line 59
    array-length v6, v0

    .line 60
    iget v7, p0, Lcom/qiniu/android/storage/x;->e:I

    .line 62
    iget v8, p1, Lcom/qiniu/android/storage/u;->c:I

    .line 64
    invoke-direct/range {v3 .. v8}, Lcom/qiniu/android/storage/u;-><init>(JIII)V

    .line 67
    iput-object v1, v3, Lcom/qiniu/android/storage/u;->f:Ljava/lang/String;

    .line 69
    move-object p1, v3

    .line 70
    :cond_4
    iget-object v1, p1, Lcom/qiniu/android/storage/u;->d:Ljava/util/List;

    .line 72
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    .line 75
    move-result-object v1

    .line 76
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 79
    move-result v2

    .line 80
    if-eqz v2, :cond_6

    .line 82
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 85
    move-result-object v2

    .line 86
    check-cast v2, Lcom/qiniu/android/storage/v;

    .line 88
    invoke-virtual {v2}, Lcom/qiniu/android/storage/v;->d()Lcom/qiniu/android/storage/v$b;

    .line 91
    move-result-object v3

    .line 92
    sget-object v4, Lcom/qiniu/android/storage/v$b;->Complete:Lcom/qiniu/android/storage/v$b;

    .line 94
    if-eq v3, v4, :cond_5

    .line 96
    iget-wide v3, v2, Lcom/qiniu/android/storage/v;->a:J

    .line 98
    long-to-int v3, v3

    .line 99
    iget v4, v2, Lcom/qiniu/android/storage/v;->b:I

    .line 101
    invoke-static {v0, v3, v4}, Lcom/qiniu/android/utils/c;->a([BII)[B

    .line 104
    move-result-object v3

    .line 105
    iput-object v3, v2, Lcom/qiniu/android/storage/v;->h:[B

    .line 107
    sget-object v3, Lcom/qiniu/android/storage/v$b;->WaitToUpload:Lcom/qiniu/android/storage/v$b;

    .line 109
    invoke-virtual {v2, v3}, Lcom/qiniu/android/storage/v;->i(Lcom/qiniu/android/storage/v$b;)V

    .line 112
    goto :goto_0

    .line 113
    :cond_5
    invoke-virtual {v2, v4}, Lcom/qiniu/android/storage/v;->i(Lcom/qiniu/android/storage/v$b;)V

    .line 116
    goto :goto_0

    .line 117
    :cond_6
    return-object p1

    .line 118
    :cond_7
    :goto_1
    const/4 p1, 0x0

    .line 119
    return-object p1
.end method

.method private u()Lcom/qiniu/android/storage/u;
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/storage/x;->f:Lcom/qiniu/android/utils/p;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_1

    .line 6
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_0

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    filled-new-array {v1}, [Lcom/qiniu/android/storage/u;

    .line 16
    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/qiniu/android/storage/x;->f:Lcom/qiniu/android/utils/p;

    .line 19
    new-instance v2, Lcom/qiniu/android/storage/x$g;

    .line 21
    invoke-direct {v2, p0, v0}, Lcom/qiniu/android/storage/x$g;-><init>(Lcom/qiniu/android/storage/x;[Lcom/qiniu/android/storage/u;)V

    .line 24
    invoke-virtual {v1, v2}, Lcom/qiniu/android/utils/p;->b(Lcom/qiniu/android/utils/p$a;)V

    .line 27
    const/4 v1, 0x0

    .line 28
    aget-object v0, v0, v1

    .line 30
    return-object v0

    .line 31
    :cond_1
    :goto_0
    return-object v1
.end method


# virtual methods
.method a()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/storage/x;->f:Lcom/qiniu/android/utils/p;

    .line 3
    new-instance v1, Lcom/qiniu/android/storage/x$e;

    .line 5
    invoke-direct {v1, p0}, Lcom/qiniu/android/storage/x$e;-><init>(Lcom/qiniu/android/storage/x;)V

    .line 8
    invoke-virtual {v0, v1}, Lcom/qiniu/android/utils/p;->b(Lcom/qiniu/android/utils/p$a;)V

    .line 11
    return-void
.end method

.method b()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/storage/x;->f:Lcom/qiniu/android/utils/p;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object v0, p0, Lcom/qiniu/android/storage/x;->f:Lcom/qiniu/android/utils/p;

    .line 14
    new-instance v1, Lcom/qiniu/android/storage/x$b;

    .line 16
    invoke-direct {v1, p0}, Lcom/qiniu/android/storage/x$b;-><init>(Lcom/qiniu/android/storage/x;)V

    .line 19
    invoke-virtual {v0, v1}, Lcom/qiniu/android/utils/p;->b(Lcom/qiniu/android/utils/p$a;)V

    .line 22
    :cond_1
    :goto_0
    return-void
.end method

.method h()Z
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    iget-boolean v1, p0, Lcom/qiniu/android/storage/x;->g:Z

    .line 4
    const/4 v2, 0x0

    .line 5
    if-nez v1, :cond_0

    .line 7
    return v2

    .line 8
    :cond_0
    iget-object v1, p0, Lcom/qiniu/android/storage/x;->f:Lcom/qiniu/android/utils/p;

    .line 10
    if-eqz v1, :cond_2

    .line 12
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->size()I

    .line 15
    move-result v1

    .line 16
    if-nez v1, :cond_1

    .line 18
    goto :goto_0

    .line 19
    :cond_1
    new-array v1, v0, [Z

    .line 21
    aput-boolean v0, v1, v2

    .line 23
    iget-object v0, p0, Lcom/qiniu/android/storage/x;->f:Lcom/qiniu/android/utils/p;

    .line 25
    new-instance v3, Lcom/qiniu/android/storage/x$d;

    .line 27
    invoke-direct {v3, p0, v1}, Lcom/qiniu/android/storage/x$d;-><init>(Lcom/qiniu/android/storage/x;[Z)V

    .line 30
    invoke-virtual {v0, v3}, Lcom/qiniu/android/utils/p;->b(Lcom/qiniu/android/utils/p$a;)V

    .line 33
    aget-boolean v0, v1, v2

    .line 35
    :cond_2
    :goto_0
    return v0
.end method

.method i(Lcom/qiniu/android/storage/w;)Z
    .locals 2

    .prologue
    .line 1
    invoke-super {p0, p1}, Lcom/qiniu/android/storage/w;->i(Lcom/qiniu/android/storage/w;)Z

    .line 4
    move-result v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-nez v0, :cond_0

    .line 8
    return v1

    .line 9
    :cond_0
    instance-of v0, p1, Lcom/qiniu/android/storage/x;

    .line 11
    if-nez v0, :cond_1

    .line 13
    return v1

    .line 14
    :cond_1
    check-cast p1, Lcom/qiniu/android/storage/x;

    .line 16
    iget v0, p0, Lcom/qiniu/android/storage/x;->e:I

    .line 18
    iget p1, p1, Lcom/qiniu/android/storage/x;->e:I

    .line 20
    if-ne v0, p1, :cond_2

    .line 22
    const/4 p1, 0x1

    .line 23
    return p1

    .line 24
    :cond_2
    return v1
.end method

.method j()Z
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0}, Lcom/qiniu/android/storage/w;->g()Z

    .line 6
    move-result v2

    .line 7
    if-nez v2, :cond_0

    .line 9
    return v1

    .line 10
    :cond_0
    new-array v2, v0, [Z

    .line 12
    aput-boolean v0, v2, v1

    .line 14
    iget-object v0, p0, Lcom/qiniu/android/storage/x;->f:Lcom/qiniu/android/utils/p;

    .line 16
    new-instance v3, Lcom/qiniu/android/storage/x$a;

    .line 18
    invoke-direct {v3, p0, v2}, Lcom/qiniu/android/storage/x$a;-><init>(Lcom/qiniu/android/storage/x;[Z)V

    .line 21
    invoke-virtual {v0, v3}, Lcom/qiniu/android/utils/p;->b(Lcom/qiniu/android/utils/p$a;)V

    .line 24
    aget-boolean v0, v2, v1

    .line 26
    return v0
.end method

.method l()Z
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Lcom/qiniu/android/storage/x;->g:Z

    .line 4
    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/qiniu/android/storage/x;->h:Ljava/io/IOException;

    .line 7
    invoke-super {p0}, Lcom/qiniu/android/storage/w;->l()Z

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method n()Lorg/json/JSONObject;
    .locals 4

    .prologue
    .line 1
    invoke-super {p0}, Lcom/qiniu/android/storage/w;->n()Lorg/json/JSONObject;

    .line 4
    move-result-object v0

    .line 5
    :try_start_0
    const-string v1, "infoType"

    .line 7
    const-string v2, "UploadInfoV1"

    .line 9
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 12
    const-string v1, "dataSize"

    .line 14
    iget v2, p0, Lcom/qiniu/android/storage/x;->e:I

    .line 16
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 19
    iget-object v1, p0, Lcom/qiniu/android/storage/x;->f:Lcom/qiniu/android/utils/p;

    .line 21
    if-eqz v1, :cond_1

    .line 23
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->size()I

    .line 26
    move-result v1

    .line 27
    if-lez v1, :cond_1

    .line 29
    new-instance v1, Lorg/json/JSONArray;

    .line 31
    invoke-direct {v1}, Lorg/json/JSONArray;-><init>()V

    .line 34
    iget-object v2, p0, Lcom/qiniu/android/storage/x;->f:Lcom/qiniu/android/utils/p;

    .line 36
    new-instance v3, Lcom/qiniu/android/storage/x$f;

    .line 38
    invoke-direct {v3, p0, v1}, Lcom/qiniu/android/storage/x$f;-><init>(Lcom/qiniu/android/storage/x;Lorg/json/JSONArray;)V

    .line 41
    invoke-virtual {v2, v3}, Lcom/qiniu/android/utils/p;->b(Lcom/qiniu/android/utils/p$a;)V

    .line 44
    invoke-virtual {v1}, Lorg/json/JSONArray;->length()I

    .line 47
    move-result v2

    .line 48
    iget-object v3, p0, Lcom/qiniu/android/storage/x;->f:Lcom/qiniu/android/utils/p;

    .line 50
    invoke-virtual {v3}, Ljava/util/AbstractCollection;->size()I

    .line 53
    move-result v3

    .line 54
    if-eq v2, v3, :cond_0

    .line 56
    goto :goto_0

    .line 57
    :cond_0
    const-string v2, "blockList"

    .line 59
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    :cond_1
    return-object v0

    .line 63
    :catch_0
    :goto_0
    const/4 v0, 0x0

    .line 64
    return-object v0
.end method

.method o()J
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iget-object v1, p0, Lcom/qiniu/android/storage/x;->f:Lcom/qiniu/android/utils/p;

    .line 4
    const-wide/16 v2, 0x0

    .line 6
    if-eqz v1, :cond_1

    .line 8
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->size()I

    .line 11
    move-result v1

    .line 12
    if-nez v1, :cond_0

    .line 14
    goto :goto_0

    .line 15
    :cond_0
    const/4 v1, 0x1

    .line 16
    new-array v1, v1, [J

    .line 18
    aput-wide v2, v1, v0

    .line 20
    iget-object v2, p0, Lcom/qiniu/android/storage/x;->f:Lcom/qiniu/android/utils/p;

    .line 22
    new-instance v3, Lcom/qiniu/android/storage/x$c;

    .line 24
    invoke-direct {v3, p0, v1}, Lcom/qiniu/android/storage/x$c;-><init>(Lcom/qiniu/android/storage/x;[J)V

    .line 27
    invoke-virtual {v2, v3}, Lcom/qiniu/android/utils/p;->b(Lcom/qiniu/android/utils/p$a;)V

    .line 30
    aget-wide v0, v1, v0

    .line 32
    return-wide v0

    .line 33
    :cond_1
    :goto_0
    return-wide v2
.end method

.method p()Ljava/util/ArrayList;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/storage/x;->f:Lcom/qiniu/android/utils/p;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    .line 14
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 17
    iget-object v1, p0, Lcom/qiniu/android/storage/x;->f:Lcom/qiniu/android/utils/p;

    .line 19
    new-instance v2, Lcom/qiniu/android/storage/x$h;

    .line 21
    invoke-direct {v2, p0, v0}, Lcom/qiniu/android/storage/x$h;-><init>(Lcom/qiniu/android/storage/x;Ljava/util/ArrayList;)V

    .line 24
    invoke-virtual {v1, v2}, Lcom/qiniu/android/utils/p;->b(Lcom/qiniu/android/utils/p$a;)V

    .line 27
    return-object v0

    .line 28
    :cond_1
    :goto_0
    const/4 v0, 0x0

    .line 29
    return-object v0
.end method

.method r(Lcom/qiniu/android/storage/v;)Z
    .locals 0

    .prologue
    .line 1
    iget p1, p1, Lcom/qiniu/android/storage/v;->c:I

    .line 3
    if-nez p1, :cond_0

    .line 5
    const/4 p1, 0x1

    .line 6
    return p1

    .line 7
    :cond_0
    const/4 p1, 0x0

    .line 8
    return p1
.end method

.method t()Lcom/qiniu/android/storage/u;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/qiniu/android/storage/x;->u()Lcom/qiniu/android/storage/u;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x1

    .line 6
    if-nez v0, :cond_3

    .line 8
    iget-boolean v0, p0, Lcom/qiniu/android/storage/x;->g:Z

    .line 10
    if-eqz v0, :cond_0

    .line 12
    const/4 v0, 0x0

    .line 13
    return-object v0

    .line 14
    :cond_0
    iget-object v0, p0, Lcom/qiniu/android/storage/x;->h:Ljava/io/IOException;

    .line 16
    if-nez v0, :cond_2

    .line 18
    iget-object v0, p0, Lcom/qiniu/android/storage/x;->f:Lcom/qiniu/android/utils/p;

    .line 20
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 23
    move-result v0

    .line 24
    if-lez v0, :cond_1

    .line 26
    iget-object v0, p0, Lcom/qiniu/android/storage/x;->f:Lcom/qiniu/android/utils/p;

    .line 28
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 31
    move-result v2

    .line 32
    sub-int/2addr v2, v1

    .line 33
    invoke-virtual {v0, v2}, Ljava/util/AbstractList;->get(I)Ljava/lang/Object;

    .line 36
    move-result-object v0

    .line 37
    check-cast v0, Lcom/qiniu/android/storage/u;

    .line 39
    iget-wide v2, v0, Lcom/qiniu/android/storage/u;->a:J

    .line 41
    iget v0, v0, Lcom/qiniu/android/storage/u;->b:I

    .line 43
    int-to-long v4, v0

    .line 44
    add-long/2addr v2, v4

    .line 45
    :goto_0
    move-wide v5, v2

    .line 46
    goto :goto_1

    .line 47
    :cond_1
    const-wide/16 v2, 0x0

    .line 49
    goto :goto_0

    .line 50
    :goto_1
    new-instance v4, Lcom/qiniu/android/storage/u;

    .line 52
    iget v8, p0, Lcom/qiniu/android/storage/x;->e:I

    .line 54
    iget-object v0, p0, Lcom/qiniu/android/storage/x;->f:Lcom/qiniu/android/utils/p;

    .line 56
    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    .line 59
    move-result v9

    .line 60
    const/high16 v7, 0x400000

    .line 62
    invoke-direct/range {v4 .. v9}, Lcom/qiniu/android/storage/u;-><init>(JIII)V

    .line 65
    move-object v0, v4

    .line 66
    goto :goto_2

    .line 67
    :cond_2
    throw v0

    .line 68
    :cond_3
    :goto_2
    :try_start_0
    invoke-direct {p0, v0}, Lcom/qiniu/android/storage/x;->s(Lcom/qiniu/android/storage/u;)Lcom/qiniu/android/storage/u;

    .line 71
    move-result-object v2
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 72
    const/4 v3, 0x0

    .line 73
    if-nez v2, :cond_4

    .line 75
    iput-boolean v1, p0, Lcom/qiniu/android/storage/x;->g:Z

    .line 77
    iget-object v1, p0, Lcom/qiniu/android/storage/x;->f:Lcom/qiniu/android/utils/p;

    .line 79
    invoke-virtual {v1}, Ljava/util/AbstractCollection;->size()I

    .line 82
    move-result v1

    .line 83
    iget v0, v0, Lcom/qiniu/android/storage/u;->c:I

    .line 85
    if-le v1, v0, :cond_7

    .line 87
    iget-object v1, p0, Lcom/qiniu/android/storage/x;->f:Lcom/qiniu/android/utils/p;

    .line 89
    invoke-virtual {v1, v3, v0}, Lcom/qiniu/android/utils/p;->c(II)Lcom/qiniu/android/utils/p;

    .line 92
    move-result-object v0

    .line 93
    iput-object v0, p0, Lcom/qiniu/android/storage/x;->f:Lcom/qiniu/android/utils/p;

    .line 95
    return-object v2

    .line 96
    :cond_4
    iget v4, v2, Lcom/qiniu/android/storage/u;->c:I

    .line 98
    iget-object v5, p0, Lcom/qiniu/android/storage/x;->f:Lcom/qiniu/android/utils/p;

    .line 100
    invoke-virtual {v5}, Ljava/util/AbstractCollection;->size()I

    .line 103
    move-result v5

    .line 104
    if-ne v4, v5, :cond_5

    .line 106
    iget-object v4, p0, Lcom/qiniu/android/storage/x;->f:Lcom/qiniu/android/utils/p;

    .line 108
    invoke-virtual {v4, v2}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 111
    goto :goto_3

    .line 112
    :cond_5
    if-eq v2, v0, :cond_6

    .line 114
    iget-object v4, p0, Lcom/qiniu/android/storage/x;->f:Lcom/qiniu/android/utils/p;

    .line 116
    iget v5, v2, Lcom/qiniu/android/storage/u;->c:I

    .line 118
    invoke-virtual {v4, v5, v2}, Ljava/util/AbstractList;->set(ILjava/lang/Object;)Ljava/lang/Object;

    .line 121
    :cond_6
    :goto_3
    iget v4, v2, Lcom/qiniu/android/storage/u;->b:I

    .line 123
    const/high16 v5, 0x400000

    .line 125
    if-ge v4, v5, :cond_7

    .line 127
    iput-boolean v1, p0, Lcom/qiniu/android/storage/x;->g:Z

    .line 129
    iget-object v4, p0, Lcom/qiniu/android/storage/x;->f:Lcom/qiniu/android/utils/p;

    .line 131
    invoke-virtual {v4}, Ljava/util/AbstractCollection;->size()I

    .line 134
    move-result v4

    .line 135
    iget v0, v0, Lcom/qiniu/android/storage/u;->c:I

    .line 137
    add-int/2addr v0, v1

    .line 138
    if-le v4, v0, :cond_7

    .line 140
    iget-object v1, p0, Lcom/qiniu/android/storage/x;->f:Lcom/qiniu/android/utils/p;

    .line 142
    invoke-virtual {v1, v3, v0}, Lcom/qiniu/android/utils/p;->c(II)Lcom/qiniu/android/utils/p;

    .line 145
    move-result-object v0

    .line 146
    iput-object v0, p0, Lcom/qiniu/android/storage/x;->f:Lcom/qiniu/android/utils/p;

    .line 148
    :cond_7
    return-object v2

    .line 149
    :catch_0
    move-exception v0

    .line 150
    iput-object v0, p0, Lcom/qiniu/android/storage/x;->h:Ljava/io/IOException;

    .line 152
    throw v0
.end method

.method v(Lcom/qiniu/android/storage/u;)Lcom/qiniu/android/storage/v;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const/4 p1, 0x0

    .line 4
    return-object p1

    .line 5
    :cond_0
    invoke-virtual {p1}, Lcom/qiniu/android/storage/u;->g()Lcom/qiniu/android/storage/v;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method
