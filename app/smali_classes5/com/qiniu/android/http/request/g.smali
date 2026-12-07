.class public Lcom/qiniu/android/http/request/g;
.super Ljava/lang/Object;
.source "RequestTransaction.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/qiniu/android/http/request/g$w;
    }
.end annotation


# instance fields
.field private final a:Lcom/qiniu/android/storage/c;

.field private final b:Lcom/qiniu/android/storage/a0;

.field private final c:Ljava/lang/String;

.field private final d:Lcom/qiniu/android/storage/t;

.field private final e:Ljava/lang/String;

.field private f:Lcom/qiniu/android/http/request/h;

.field private g:Lcom/qiniu/android/http/request/i;

.field private h:Lcom/qiniu/android/http/request/a;


# direct methods
.method public constructor <init>(Lcom/qiniu/android/storage/c;Lcom/qiniu/android/storage/a0;Lcom/qiniu/android/http/request/d;Lcom/qiniu/android/http/request/d;Ljava/lang/String;Lcom/qiniu/android/storage/t;)V
    .locals 0

    .prologue
    .line 8
    invoke-direct {p0, p1, p2, p5, p6}, Lcom/qiniu/android/http/request/g;-><init>(Lcom/qiniu/android/storage/c;Lcom/qiniu/android/storage/a0;Ljava/lang/String;Lcom/qiniu/android/storage/t;)V

    .line 9
    invoke-direct {p0, p3, p4}, Lcom/qiniu/android/http/request/g;->d(Lcom/qiniu/android/http/request/d;Lcom/qiniu/android/http/request/d;)V

    return-void
.end method

.method private constructor <init>(Lcom/qiniu/android/storage/c;Lcom/qiniu/android/storage/a0;Ljava/lang/String;Lcom/qiniu/android/storage/t;)V
    .locals 0

    .prologue
    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    iput-object p1, p0, Lcom/qiniu/android/http/request/g;->a:Lcom/qiniu/android/storage/c;

    .line 12
    iput-object p2, p0, Lcom/qiniu/android/http/request/g;->b:Lcom/qiniu/android/storage/a0;

    .line 13
    iput-object p3, p0, Lcom/qiniu/android/http/request/g;->c:Ljava/lang/String;

    .line 14
    iput-object p4, p0, Lcom/qiniu/android/http/request/g;->d:Lcom/qiniu/android/storage/t;

    if-eqz p4, :cond_0

    .line 15
    iget-object p1, p4, Lcom/qiniu/android/storage/t;->b:Ljava/lang/String;

    if-eqz p1, :cond_0

    goto :goto_0

    .line 16
    :cond_0
    const-string p1, ""

    :goto_0
    invoke-static {}, Lcom/qiniu/android/http/g;->d()Lcom/qiniu/android/http/g;

    move-result-object p2

    invoke-virtual {p2, p1}, Lcom/qiniu/android/http/g;->b(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/qiniu/android/http/request/g;->e:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lcom/qiniu/android/storage/c;Lcom/qiniu/android/storage/a0;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/qiniu/android/storage/t;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/qiniu/android/storage/c;",
            "Lcom/qiniu/android/storage/a0;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/qiniu/android/storage/t;",
            ")V"
        }
    .end annotation

    .prologue
    .line 3
    invoke-direct {p0, p1, p2, p5, p6}, Lcom/qiniu/android/http/request/g;-><init>(Lcom/qiniu/android/storage/c;Lcom/qiniu/android/storage/a0;Ljava/lang/String;Lcom/qiniu/android/storage/t;)V

    .line 4
    new-instance p2, Lcom/qiniu/android/http/serverRegion/b;

    invoke-direct {p2, p1}, Lcom/qiniu/android/http/serverRegion/b;-><init>(Lcom/qiniu/android/storage/c;)V

    const/4 p1, 0x0

    .line 5
    invoke-static {p1, p3, p1, p4}, Lcom/qiniu/android/common/g;->d(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)Lcom/qiniu/android/common/g;

    move-result-object p1

    .line 6
    invoke-virtual {p2, p1}, Lcom/qiniu/android/http/serverRegion/b;->b(Lcom/qiniu/android/common/g;)V

    .line 7
    invoke-direct {p0, p2, p2}, Lcom/qiniu/android/http/request/g;->d(Lcom/qiniu/android/http/request/d;Lcom/qiniu/android/http/request/d;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/List;Lcom/qiniu/android/storage/t;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/qiniu/android/storage/t;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/qiniu/android/storage/c$b;

    invoke-direct {v0}, Lcom/qiniu/android/storage/c$b;-><init>()V

    invoke-virtual {v0}, Lcom/qiniu/android/storage/c$b;->w()Lcom/qiniu/android/storage/c;

    move-result-object v2

    invoke-static {}, Lcom/qiniu/android/storage/a0;->a()Lcom/qiniu/android/storage/a0;

    move-result-object v3

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v1, p0

    move-object v4, p1

    move-object v7, p2

    invoke-direct/range {v1 .. v7}, Lcom/qiniu/android/http/request/g;-><init>(Lcom/qiniu/android/storage/c;Lcom/qiniu/android/storage/a0;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/qiniu/android/storage/t;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/List;Ljava/lang/String;Lcom/qiniu/android/storage/t;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Lcom/qiniu/android/storage/t;",
            ")V"
        }
    .end annotation

    .prologue
    .line 2
    new-instance v0, Lcom/qiniu/android/storage/c$b;

    invoke-direct {v0}, Lcom/qiniu/android/storage/c$b;-><init>()V

    invoke-virtual {v0}, Lcom/qiniu/android/storage/c$b;->w()Lcom/qiniu/android/storage/c;

    move-result-object v2

    invoke-static {}, Lcom/qiniu/android/storage/a0;->a()Lcom/qiniu/android/storage/a0;

    move-result-object v3

    const/4 v6, 0x0

    move-object v1, p0

    move-object v4, p1

    move-object v5, p2

    move-object v7, p3

    invoke-direct/range {v1 .. v7}, Lcom/qiniu/android/http/request/g;-><init>(Lcom/qiniu/android/storage/c;Lcom/qiniu/android/storage/a0;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lcom/qiniu/android/storage/t;)V

    return-void
.end method

.method static bridge synthetic a(Lcom/qiniu/android/http/request/g;Lcom/qiniu/android/http/e;Lcom/qiniu/android/http/metrics/b;Lorg/json/JSONObject;Lcom/qiniu/android/http/request/g$w;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/qiniu/android/http/request/g;->b(Lcom/qiniu/android/http/e;Lcom/qiniu/android/http/metrics/b;Lorg/json/JSONObject;Lcom/qiniu/android/http/request/g$w;)V

    .line 4
    return-void
.end method

.method private b(Lcom/qiniu/android/http/e;Lcom/qiniu/android/http/metrics/b;Lorg/json/JSONObject;Lcom/qiniu/android/http/request/g$w;)V
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/qiniu/android/http/request/g;->f:Lcom/qiniu/android/http/request/h;

    .line 4
    iput-object v0, p0, Lcom/qiniu/android/http/request/g;->h:Lcom/qiniu/android/http/request/a;

    .line 6
    if-eqz p4, :cond_0

    .line 8
    invoke-interface {p4, p1, p2, p3}, Lcom/qiniu/android/http/request/g$w;->a(Lcom/qiniu/android/http/e;Lcom/qiniu/android/http/metrics/b;Lorg/json/JSONObject;)V

    .line 11
    :cond_0
    return-void
.end method

.method private d(Lcom/qiniu/android/http/request/d;Lcom/qiniu/android/http/request/d;)V
    .locals 8

    .prologue
    .line 1
    new-instance v0, Lcom/qiniu/android/http/request/i;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    iput-object v0, p0, Lcom/qiniu/android/http/request/g;->g:Lcom/qiniu/android/http/request/i;

    .line 8
    iget-object v1, p0, Lcom/qiniu/android/http/request/g;->a:Lcom/qiniu/android/storage/c;

    .line 10
    if-eqz v1, :cond_0

    .line 12
    iget-object v1, v1, Lcom/qiniu/android/storage/c;->s:Lcom/qiniu/android/http/request/c;

    .line 14
    if-eqz v1, :cond_0

    .line 16
    const/4 v1, 0x1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 v1, 0x0

    .line 19
    :goto_0
    invoke-virtual {v0, v1}, Lcom/qiniu/android/http/request/i;->e(Z)V

    .line 22
    new-instance v0, Lcom/qiniu/android/http/request/h;

    .line 24
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 27
    iput-object v0, p0, Lcom/qiniu/android/http/request/g;->f:Lcom/qiniu/android/http/request/h;

    .line 29
    invoke-interface {p1}, Lcom/qiniu/android/http/request/d;->a()Lcom/qiniu/android/common/g;

    .line 32
    move-result-object p1

    .line 33
    invoke-virtual {p1}, Lcom/qiniu/android/common/g;->e()Ljava/lang/String;

    .line 36
    move-result-object p1

    .line 37
    iput-object p1, v0, Lcom/qiniu/android/http/request/h;->e:Ljava/lang/String;

    .line 39
    iget-object p1, p0, Lcom/qiniu/android/http/request/g;->f:Lcom/qiniu/android/http/request/h;

    .line 41
    invoke-interface {p2}, Lcom/qiniu/android/http/request/d;->a()Lcom/qiniu/android/common/g;

    .line 44
    move-result-object v0

    .line 45
    invoke-virtual {v0}, Lcom/qiniu/android/common/g;->e()Ljava/lang/String;

    .line 48
    move-result-object v0

    .line 49
    iput-object v0, p1, Lcom/qiniu/android/http/request/h;->f:Ljava/lang/String;

    .line 51
    iget-object v6, p0, Lcom/qiniu/android/http/request/g;->f:Lcom/qiniu/android/http/request/h;

    .line 53
    iget-object v4, p0, Lcom/qiniu/android/http/request/g;->d:Lcom/qiniu/android/storage/t;

    .line 55
    if-eqz v4, :cond_1

    .line 57
    iget-object p1, v4, Lcom/qiniu/android/storage/t;->c:Ljava/lang/String;

    .line 59
    goto :goto_1

    .line 60
    :cond_1
    const-string p1, ""

    .line 62
    :goto_1
    iput-object p1, v6, Lcom/qiniu/android/http/request/h;->b:Ljava/lang/String;

    .line 64
    iget-object p1, p0, Lcom/qiniu/android/http/request/g;->c:Ljava/lang/String;

    .line 66
    iput-object p1, v6, Lcom/qiniu/android/http/request/h;->c:Ljava/lang/String;

    .line 68
    new-instance v1, Lcom/qiniu/android/http/request/a;

    .line 70
    iget-object v2, p0, Lcom/qiniu/android/http/request/g;->a:Lcom/qiniu/android/storage/c;

    .line 72
    iget-object v3, p0, Lcom/qiniu/android/http/request/g;->b:Lcom/qiniu/android/storage/a0;

    .line 74
    iget-object v7, p0, Lcom/qiniu/android/http/request/g;->g:Lcom/qiniu/android/http/request/i;

    .line 76
    move-object v5, p2

    .line 77
    invoke-direct/range {v1 .. v7}, Lcom/qiniu/android/http/request/a;-><init>(Lcom/qiniu/android/storage/c;Lcom/qiniu/android/storage/a0;Lcom/qiniu/android/storage/t;Lcom/qiniu/android/http/request/d;Lcom/qiniu/android/http/request/h;Lcom/qiniu/android/http/request/i;)V

    .line 80
    iput-object v1, p0, Lcom/qiniu/android/http/request/g;->h:Lcom/qiniu/android/http/request/a;

    .line 82
    return-void
.end method

.method private j(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    const-string p1, "~"

    .line 5
    return-object p1

    .line 6
    :cond_0
    const-string v0, ""

    .line 8
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 11
    move-result v1

    .line 12
    if-eqz v1, :cond_1

    .line 14
    return-object v0

    .line 15
    :cond_1
    invoke-static {p1}, Lcom/qiniu/android/utils/x;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 18
    move-result-object p1

    .line 19
    return-object p1
.end method


# virtual methods
.method public c(ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/qiniu/android/http/request/g$w;)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;>;",
            "Lcom/qiniu/android/http/request/g$w;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p2

    .line 5
    move-object/from16 v2, p4

    .line 7
    move-object/from16 v3, p5

    .line 9
    iget-object v4, v0, Lcom/qiniu/android/http/request/g;->f:Lcom/qiniu/android/http/request/h;

    .line 11
    const-string v5, "complete_part"

    .line 13
    iput-object v5, v4, Lcom/qiniu/android/http/request/h;->a:Ljava/lang/String;

    .line 15
    if-eqz v2, :cond_7

    .line 17
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 20
    move-result v4

    .line 21
    if-nez v4, :cond_0

    .line 23
    goto/16 :goto_2

    .line 25
    :cond_0
    iget-object v4, v0, Lcom/qiniu/android/http/request/g;->d:Lcom/qiniu/android/storage/t;

    .line 27
    iget-object v4, v4, Lcom/qiniu/android/storage/t;->a:Ljava/lang/String;

    .line 29
    if-eqz v4, :cond_1

    .line 31
    goto :goto_0

    .line 32
    :cond_1
    const-string v4, ""

    .line 34
    :goto_0
    filled-new-array {v4}, [Ljava/lang/Object;

    .line 37
    move-result-object v4

    .line 38
    const-string v5, "UpToken %s"

    .line 40
    invoke-static {v5, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 43
    move-result-object v4

    .line 44
    const-string v5, "Authorization"

    .line 46
    const-string v6, "Content-Type"

    .line 48
    const-string v7, "application/octet-stream"

    .line 50
    invoke-static {v5, v4, v6, v7}, Lcom/amap/api/col/s/b0;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 53
    move-result-object v12

    .line 54
    const-string v4, "User-Agent"

    .line 56
    iget-object v5, v0, Lcom/qiniu/android/http/request/g;->e:Ljava/lang/String;

    .line 58
    invoke-virtual {v12, v4, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    new-instance v4, Ljava/lang/StringBuilder;

    .line 63
    const-string v5, "/buckets/"

    .line 65
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 68
    iget-object v5, v0, Lcom/qiniu/android/http/request/g;->d:Lcom/qiniu/android/storage/t;

    .line 70
    iget-object v5, v5, Lcom/qiniu/android/storage/t;->c:Ljava/lang/String;

    .line 72
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 75
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 78
    move-result-object v4

    .line 79
    new-instance v5, Ljava/lang/StringBuilder;

    .line 81
    const-string v6, "/objects/"

    .line 83
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 86
    iget-object v6, v0, Lcom/qiniu/android/http/request/g;->c:Ljava/lang/String;

    .line 88
    invoke-direct {v0, v6}, Lcom/qiniu/android/http/request/g;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 91
    move-result-object v6

    .line 92
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    move-result-object v5

    .line 99
    const-string v6, "/uploads/"

    .line 101
    move-object/from16 v7, p3

    .line 103
    invoke-static {v6, v7}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 106
    move-result-object v6

    .line 107
    invoke-static {v4, v5, v6}, Landroidx/camera/core/impl/utils/i;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 110
    move-result-object v9

    .line 111
    new-instance v4, Ljava/util/HashMap;

    .line 113
    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 116
    new-instance v5, Lorg/json/JSONArray;

    .line 118
    invoke-direct {v5}, Lorg/json/JSONArray;-><init>()V

    .line 121
    const/4 v6, 0x0

    .line 122
    :goto_1
    invoke-interface {v2}, Ljava/util/List;->size()I

    .line 125
    move-result v7

    .line 126
    if-ge v6, v7, :cond_2

    .line 128
    new-instance v7, Lorg/json/JSONObject;

    .line 130
    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 133
    move-result-object v8

    .line 134
    check-cast v8, Ljava/util/Map;

    .line 136
    invoke-direct {v7, v8}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 139
    invoke-virtual {v5, v7}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;

    .line 142
    add-int/lit8 v6, v6, 0x1

    .line 144
    goto :goto_1

    .line 145
    :cond_2
    const-string v2, "parts"

    .line 147
    invoke-virtual {v4, v2, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 150
    if-eqz v1, :cond_3

    .line 152
    const-string v2, "fname"

    .line 154
    invoke-virtual {v4, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 157
    :cond_3
    iget-object v1, v0, Lcom/qiniu/android/http/request/g;->b:Lcom/qiniu/android/storage/a0;

    .line 159
    iget-object v1, v1, Lcom/qiniu/android/storage/a0;->c:Ljava/lang/String;

    .line 161
    if-eqz v1, :cond_4

    .line 163
    const-string v2, "mimeType"

    .line 165
    invoke-virtual {v4, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 168
    :cond_4
    iget-object v1, v0, Lcom/qiniu/android/http/request/g;->b:Lcom/qiniu/android/storage/a0;

    .line 170
    iget-object v1, v1, Lcom/qiniu/android/storage/a0;->a:Ljava/util/Map;

    .line 172
    if-eqz v1, :cond_5

    .line 174
    new-instance v1, Lorg/json/JSONObject;

    .line 176
    iget-object v2, v0, Lcom/qiniu/android/http/request/g;->b:Lcom/qiniu/android/storage/a0;

    .line 178
    iget-object v2, v2, Lcom/qiniu/android/storage/a0;->a:Ljava/util/Map;

    .line 180
    invoke-direct {v1, v2}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 183
    const-string v2, "customVars"

    .line 185
    invoke-virtual {v4, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 188
    :cond_5
    iget-object v1, v0, Lcom/qiniu/android/http/request/g;->b:Lcom/qiniu/android/storage/a0;

    .line 190
    iget-object v1, v1, Lcom/qiniu/android/storage/a0;->b:Ljava/util/Map;

    .line 192
    if-eqz v1, :cond_6

    .line 194
    new-instance v1, Lorg/json/JSONObject;

    .line 196
    iget-object v2, v0, Lcom/qiniu/android/http/request/g;->b:Lcom/qiniu/android/storage/a0;

    .line 198
    iget-object v2, v2, Lcom/qiniu/android/storage/a0;->b:Ljava/util/Map;

    .line 200
    invoke-direct {v1, v2}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 203
    const-string v2, "metaData"

    .line 205
    invoke-virtual {v4, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 208
    :cond_6
    new-instance v1, Lorg/json/JSONObject;

    .line 210
    invoke-direct {v1, v4}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 213
    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 216
    move-result-object v1

    .line 217
    invoke-virtual {v1}, Ljava/lang/String;->getBytes()[B

    .line 220
    move-result-object v11

    .line 221
    new-instance v13, Lcom/qiniu/android/http/request/g$f;

    .line 223
    invoke-direct {v13, v0}, Lcom/qiniu/android/http/request/g$f;-><init>(Lcom/qiniu/android/http/request/g;)V

    .line 226
    iget-object v8, v0, Lcom/qiniu/android/http/request/g;->h:Lcom/qiniu/android/http/request/a;

    .line 228
    new-instance v15, Lcom/qiniu/android/http/request/g$g;

    .line 230
    invoke-direct {v15, v0, v3}, Lcom/qiniu/android/http/request/g$g;-><init>(Lcom/qiniu/android/http/request/g;Lcom/qiniu/android/http/request/g$w;)V

    .line 233
    const/4 v14, 0x0

    .line 234
    move/from16 v10, p1

    .line 236
    invoke-virtual/range {v8 .. v15}, Lcom/qiniu/android/http/request/a;->k(Ljava/lang/String;Z[BLjava/util/Map;Li8/c;Li8/b;Lcom/qiniu/android/http/request/a$b;)V

    .line 239
    return-void

    .line 240
    :cond_7
    :goto_2
    const/4 v1, -0x4

    .line 241
    const-string v2, "partInfoArray"

    .line 243
    invoke-static {v1, v2}, Lcom/qiniu/android/http/e;->i(ILjava/lang/String;)Lcom/qiniu/android/http/e;

    .line 246
    move-result-object v1

    .line 247
    if-eqz v3, :cond_8

    .line 249
    const/4 v2, 0x0

    .line 250
    iget-object v4, v1, Lcom/qiniu/android/http/e;->l:Lorg/json/JSONObject;

    .line 252
    invoke-interface {v3, v1, v2, v4}, Lcom/qiniu/android/http/request/g$w;->a(Lcom/qiniu/android/http/e;Lcom/qiniu/android/http/metrics/b;Lorg/json/JSONObject;)V

    .line 255
    :cond_8
    return-void
.end method

.method public e(ZLcom/qiniu/android/http/request/g$w;)V
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/http/request/g;->f:Lcom/qiniu/android/http/request/h;

    .line 3
    const-string v1, "init_parts"

    .line 5
    iput-object v1, v0, Lcom/qiniu/android/http/request/h;->a:Ljava/lang/String;

    .line 7
    iget-object v0, p0, Lcom/qiniu/android/http/request/g;->d:Lcom/qiniu/android/storage/t;

    .line 9
    iget-object v0, v0, Lcom/qiniu/android/storage/t;->a:Ljava/lang/String;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-string v0, ""

    .line 16
    :goto_0
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 19
    move-result-object v0

    .line 20
    const-string v1, "UpToken %s"

    .line 22
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 25
    move-result-object v0

    .line 26
    const-string v1, "Authorization"

    .line 28
    const-string v2, "Content-Type"

    .line 30
    const-string v3, "application/octet-stream"

    .line 32
    invoke-static {v1, v0, v2, v3}, Lcom/amap/api/col/s/b0;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 35
    move-result-object v8

    .line 36
    const-string v0, "User-Agent"

    .line 38
    iget-object v1, p0, Lcom/qiniu/android/http/request/g;->e:Ljava/lang/String;

    .line 40
    invoke-virtual {v8, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    new-instance v0, Ljava/lang/StringBuilder;

    .line 45
    const-string v1, "/buckets/"

    .line 47
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 50
    iget-object v1, p0, Lcom/qiniu/android/http/request/g;->d:Lcom/qiniu/android/storage/t;

    .line 52
    iget-object v1, v1, Lcom/qiniu/android/storage/t;->c:Ljava/lang/String;

    .line 54
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 57
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 60
    move-result-object v0

    .line 61
    new-instance v1, Ljava/lang/StringBuilder;

    .line 63
    const-string v2, "/objects/"

    .line 65
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 68
    iget-object v2, p0, Lcom/qiniu/android/http/request/g;->c:Ljava/lang/String;

    .line 70
    invoke-direct {p0, v2}, Lcom/qiniu/android/http/request/g;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 73
    move-result-object v2

    .line 74
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    move-result-object v1

    .line 81
    const-string v2, "/uploads"

    .line 83
    invoke-static {v0, v1, v2}, Landroidx/camera/core/impl/utils/i;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 86
    move-result-object v5

    .line 87
    new-instance v9, Lcom/qiniu/android/http/request/g$b;

    .line 89
    invoke-direct {v9, p0}, Lcom/qiniu/android/http/request/g$b;-><init>(Lcom/qiniu/android/http/request/g;)V

    .line 92
    iget-object v4, p0, Lcom/qiniu/android/http/request/g;->h:Lcom/qiniu/android/http/request/a;

    .line 94
    new-instance v11, Lcom/qiniu/android/http/request/g$c;

    .line 96
    invoke-direct {v11, p0, p2}, Lcom/qiniu/android/http/request/g$c;-><init>(Lcom/qiniu/android/http/request/g;Lcom/qiniu/android/http/request/g$w;)V

    .line 99
    const/4 v7, 0x0

    .line 100
    const/4 v10, 0x0

    .line 101
    move v6, p1

    .line 102
    invoke-virtual/range {v4 .. v11}, Lcom/qiniu/android/http/request/a;->k(Ljava/lang/String;Z[BLjava/util/Map;Li8/c;Li8/b;Lcom/qiniu/android/http/request/a$b;)V

    .line 105
    return-void
.end method

.method public f(JJ[BZLi8/b;Lcom/qiniu/android/http/request/g$w;)V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/http/request/g;->f:Lcom/qiniu/android/http/request/h;

    .line 3
    const-string v1, "mkblk"

    .line 5
    iput-object v1, v0, Lcom/qiniu/android/http/request/h;->a:Ljava/lang/String;

    .line 7
    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 10
    move-result-object v1

    .line 11
    iput-object v1, v0, Lcom/qiniu/android/http/request/h;->d:Ljava/lang/Long;

    .line 13
    iget-object v0, p0, Lcom/qiniu/android/http/request/g;->d:Lcom/qiniu/android/storage/t;

    .line 15
    iget-object v0, v0, Lcom/qiniu/android/storage/t;->a:Ljava/lang/String;

    .line 17
    const-string v1, ""

    .line 19
    if-eqz v0, :cond_0

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    move-object v0, v1

    .line 23
    :goto_0
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 26
    move-result-object v0

    .line 27
    const-string v2, "UpToken %s"

    .line 29
    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 32
    move-result-object v0

    .line 33
    const-string v2, "Authorization"

    .line 35
    const-string v4, "Content-Type"

    .line 37
    const-string v5, "application/octet-stream"

    .line 39
    invoke-static {v2, v0, v4, v5}, Lcom/amap/api/col/s/b0;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 42
    move-result-object v4

    .line 43
    const-string v0, "User-Agent"

    .line 45
    iget-object v2, p0, Lcom/qiniu/android/http/request/g;->e:Ljava/lang/String;

    .line 47
    invoke-virtual {v4, v0, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    new-instance v0, Ljava/lang/StringBuilder;

    .line 52
    const-string v2, "/mkblk/"

    .line 54
    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 57
    invoke-virtual {v0, p3, p4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 60
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    move-result-object v0

    .line 64
    new-instance v2, Ljava/lang/StringBuilder;

    .line 66
    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 69
    array-length v1, p5

    .line 70
    const/4 v5, 0x0

    .line 71
    invoke-static {p5, v5, v1}, Lcom/qiniu/android/utils/h;->b([BII)J

    .line 74
    move-result-wide v5

    .line 75
    invoke-virtual {v2, v5, v6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 78
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 81
    move-result-object v1

    .line 82
    new-instance v5, Lcom/qiniu/android/http/request/g$r;

    .line 84
    invoke-direct {v5, p0, v1}, Lcom/qiniu/android/http/request/g$r;-><init>(Lcom/qiniu/android/http/request/g;Ljava/lang/String;)V

    .line 87
    move-object v1, v0

    .line 88
    iget-object v0, p0, Lcom/qiniu/android/http/request/g;->h:Lcom/qiniu/android/http/request/a;

    .line 90
    new-instance v7, Lcom/qiniu/android/http/request/g$s;

    .line 92
    move-object/from16 v2, p8

    .line 94
    invoke-direct {v7, p0, v2}, Lcom/qiniu/android/http/request/g$s;-><init>(Lcom/qiniu/android/http/request/g;Lcom/qiniu/android/http/request/g$w;)V

    .line 97
    move-object v3, p5

    .line 98
    move v2, p6

    .line 99
    move-object v6, p7

    .line 100
    invoke-virtual/range {v0 .. v7}, Lcom/qiniu/android/http/request/a;->k(Ljava/lang/String;Z[BLjava/util/Map;Li8/c;Li8/b;Lcom/qiniu/android/http/request/a$b;)V

    .line 103
    return-void
.end method

.method public g(JLjava/lang/String;[Ljava/lang/String;ZLcom/qiniu/android/http/request/g$w;)V
    .locals 14

    .prologue
    .line 1
    move-object/from16 v0, p4

    .line 3
    move-object/from16 v1, p6

    .line 5
    iget-object v2, p0, Lcom/qiniu/android/http/request/g;->f:Lcom/qiniu/android/http/request/h;

    .line 7
    const-string v3, "mkfile"

    .line 9
    iput-object v3, v2, Lcom/qiniu/android/http/request/h;->a:Ljava/lang/String;

    .line 11
    if-nez v0, :cond_0

    .line 13
    const/4 v0, -0x4

    .line 14
    const-string v2, "invalid blockContexts"

    .line 16
    invoke-static {v0, v2}, Lcom/qiniu/android/http/e;->i(ILjava/lang/String;)Lcom/qiniu/android/http/e;

    .line 19
    move-result-object v0

    .line 20
    const/4 v2, 0x0

    .line 21
    iget-object v3, v0, Lcom/qiniu/android/http/e;->l:Lorg/json/JSONObject;

    .line 23
    invoke-direct {p0, v0, v2, v3, v1}, Lcom/qiniu/android/http/request/g;->b(Lcom/qiniu/android/http/e;Lcom/qiniu/android/http/metrics/b;Lorg/json/JSONObject;Lcom/qiniu/android/http/request/g$w;)V

    .line 26
    return-void

    .line 27
    :cond_0
    iget-object v2, p0, Lcom/qiniu/android/http/request/g;->d:Lcom/qiniu/android/storage/t;

    .line 29
    iget-object v2, v2, Lcom/qiniu/android/storage/t;->a:Ljava/lang/String;

    .line 31
    if-eqz v2, :cond_1

    .line 33
    goto :goto_0

    .line 34
    :cond_1
    const-string v2, ""

    .line 36
    :goto_0
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 39
    move-result-object v2

    .line 40
    const-string v3, "UpToken %s"

    .line 42
    invoke-static {v3, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 45
    move-result-object v2

    .line 46
    const-string v3, "Authorization"

    .line 48
    const-string v4, "Content-Type"

    .line 50
    const-string v5, "application/octet-stream"

    .line 52
    invoke-static {v3, v2, v4, v5}, Lcom/amap/api/col/s/b0;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 55
    move-result-object v10

    .line 56
    const-string v2, "User-Agent"

    .line 58
    iget-object v3, p0, Lcom/qiniu/android/http/request/g;->e:Ljava/lang/String;

    .line 60
    invoke-virtual {v10, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    iget-object v2, p0, Lcom/qiniu/android/http/request/g;->b:Lcom/qiniu/android/storage/a0;

    .line 65
    iget-object v2, v2, Lcom/qiniu/android/storage/a0;->c:Ljava/lang/String;

    .line 67
    invoke-static {v2}, Lcom/qiniu/android/utils/x;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 70
    move-result-object v2

    .line 71
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 74
    move-result-object v2

    .line 75
    const-string v3, "/mimeType/%s"

    .line 77
    invoke-static {v3, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 80
    move-result-object v2

    .line 81
    const-string v3, "/mkfile/"

    .line 83
    move-wide v4, p1

    .line 84
    invoke-static {v3, v4, v5, v2}, Landroidx/compose/ui/input/pointer/v;->a(Ljava/lang/String;JLjava/lang/String;)Ljava/lang/String;

    .line 87
    move-result-object v2

    .line 88
    iget-object v3, p0, Lcom/qiniu/android/http/request/g;->c:Ljava/lang/String;

    .line 90
    if-eqz v3, :cond_2

    .line 92
    invoke-static {v3}, Lcom/qiniu/android/utils/x;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 95
    move-result-object v3

    .line 96
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 99
    move-result-object v3

    .line 100
    const-string v4, "/key/%s"

    .line 102
    invoke-static {v4, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 105
    move-result-object v3

    .line 106
    invoke-static {v2, v3}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 109
    move-result-object v2

    .line 110
    :cond_2
    iget-object v3, p0, Lcom/qiniu/android/http/request/g;->b:Lcom/qiniu/android/storage/a0;

    .line 112
    iget-object v3, v3, Lcom/qiniu/android/storage/a0;->a:Ljava/util/Map;

    .line 114
    const-string v4, "/"

    .line 116
    if-eqz v3, :cond_4

    .line 118
    invoke-interface {v3}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 121
    move-result-object v3

    .line 122
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 125
    move-result-object v3

    .line 126
    :cond_3
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 129
    move-result v5

    .line 130
    if-eqz v5, :cond_4

    .line 132
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 135
    move-result-object v5

    .line 136
    check-cast v5, Ljava/lang/String;

    .line 138
    iget-object v6, p0, Lcom/qiniu/android/http/request/g;->b:Lcom/qiniu/android/storage/a0;

    .line 140
    iget-object v6, v6, Lcom/qiniu/android/storage/a0;->a:Ljava/util/Map;

    .line 142
    invoke-interface {v6, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 145
    move-result-object v6

    .line 146
    check-cast v6, Ljava/lang/String;

    .line 148
    if-eqz v6, :cond_3

    .line 150
    invoke-static {v4, v5, v4}, Landroidx/appcompat/view/g;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 153
    move-result-object v5

    .line 154
    invoke-static {v6}, Lcom/qiniu/android/utils/x;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 157
    move-result-object v6

    .line 158
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    move-result-object v5

    .line 165
    invoke-static {v2, v5}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 168
    move-result-object v2

    .line 169
    goto :goto_1

    .line 170
    :cond_4
    iget-object v3, p0, Lcom/qiniu/android/http/request/g;->b:Lcom/qiniu/android/storage/a0;

    .line 172
    iget-object v3, v3, Lcom/qiniu/android/storage/a0;->b:Ljava/util/Map;

    .line 174
    if-eqz v3, :cond_6

    .line 176
    invoke-interface {v3}, Ljava/util/Map;->keySet()Ljava/util/Set;

    .line 179
    move-result-object v3

    .line 180
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 183
    move-result-object v3

    .line 184
    :cond_5
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 187
    move-result v5

    .line 188
    if-eqz v5, :cond_6

    .line 190
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 193
    move-result-object v5

    .line 194
    check-cast v5, Ljava/lang/String;

    .line 196
    iget-object v6, p0, Lcom/qiniu/android/http/request/g;->b:Lcom/qiniu/android/storage/a0;

    .line 198
    iget-object v6, v6, Lcom/qiniu/android/storage/a0;->b:Ljava/util/Map;

    .line 200
    invoke-interface {v6, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 203
    move-result-object v6

    .line 204
    check-cast v6, Ljava/lang/String;

    .line 206
    if-eqz v6, :cond_5

    .line 208
    invoke-static {v4, v5, v4}, Landroidx/appcompat/view/g;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 211
    move-result-object v5

    .line 212
    invoke-static {v6}, Lcom/qiniu/android/utils/x;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 215
    move-result-object v6

    .line 216
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 219
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 222
    move-result-object v5

    .line 223
    invoke-static {v2, v5}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 226
    move-result-object v2

    .line 227
    goto :goto_2

    .line 228
    :cond_6
    invoke-static/range {p3 .. p3}, Lcom/qiniu/android/utils/x;->b(Ljava/lang/String;)Ljava/lang/String;

    .line 231
    move-result-object v3

    .line 232
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 235
    move-result-object v3

    .line 236
    const-string v4, "/fname/%s"

    .line 238
    invoke-static {v4, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 241
    move-result-object v3

    .line 242
    invoke-static {v2, v3}, Landroidx/camera/core/k;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 245
    move-result-object v7

    .line 246
    const-string v2, ","

    .line 248
    invoke-static {v0, v2}, Lcom/qiniu/android/utils/w;->e([Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 251
    move-result-object v0

    .line 252
    invoke-virtual {v0}, Ljava/lang/String;->getBytes()[B

    .line 255
    move-result-object v9

    .line 256
    new-instance v11, Lcom/qiniu/android/http/request/g$v;

    .line 258
    invoke-direct {v11, p0}, Lcom/qiniu/android/http/request/g$v;-><init>(Lcom/qiniu/android/http/request/g;)V

    .line 261
    iget-object v6, p0, Lcom/qiniu/android/http/request/g;->h:Lcom/qiniu/android/http/request/a;

    .line 263
    new-instance v13, Lcom/qiniu/android/http/request/g$a;

    .line 265
    invoke-direct {v13, p0, v1}, Lcom/qiniu/android/http/request/g$a;-><init>(Lcom/qiniu/android/http/request/g;Lcom/qiniu/android/http/request/g$w;)V

    .line 268
    const/4 v12, 0x0

    .line 269
    move/from16 v8, p5

    .line 271
    invoke-virtual/range {v6 .. v13}, Lcom/qiniu/android/http/request/a;->k(Ljava/lang/String;Z[BLjava/util/Map;Li8/c;Li8/b;Lcom/qiniu/android/http/request/a$b;)V

    .line 274
    return-void
.end method

.method public h(ZLcom/qiniu/android/http/request/g$w;)V
    .locals 8

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/http/request/g;->f:Lcom/qiniu/android/http/request/h;

    .line 3
    const-string v1, "uc_query"

    .line 5
    iput-object v1, v0, Lcom/qiniu/android/http/request/h;->a:Ljava/lang/String;

    .line 7
    new-instance v6, Lcom/qiniu/android/http/request/g$k;

    .line 9
    invoke-direct {v6, p0}, Lcom/qiniu/android/http/request/g$k;-><init>(Lcom/qiniu/android/http/request/g;)V

    .line 12
    new-instance v5, Ljava/util/HashMap;

    .line 14
    invoke-direct {v5}, Ljava/util/HashMap;-><init>()V

    .line 17
    const-string v0, "User-Agent"

    .line 19
    iget-object v1, p0, Lcom/qiniu/android/http/request/g;->e:Ljava/lang/String;

    .line 21
    invoke-virtual {v5, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 24
    iget-object v0, p0, Lcom/qiniu/android/http/request/g;->d:Lcom/qiniu/android/storage/t;

    .line 26
    iget-object v1, v0, Lcom/qiniu/android/storage/t;->b:Ljava/lang/String;

    .line 28
    iget-object v0, v0, Lcom/qiniu/android/storage/t;->c:Ljava/lang/String;

    .line 30
    const-string v2, "8.8.0"

    .line 32
    const-string v3, "Android"

    .line 34
    filled-new-array {v1, v0, v2, v3}, [Ljava/lang/Object;

    .line 37
    move-result-object v0

    .line 38
    const-string v1, "/v4/query?ak=%s&bucket=%s&sdk_version=%s&sdk_name=%s"

    .line 40
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 43
    move-result-object v3

    .line 44
    iget-object v2, p0, Lcom/qiniu/android/http/request/g;->h:Lcom/qiniu/android/http/request/a;

    .line 46
    new-instance v7, Lcom/qiniu/android/http/request/g$o;

    .line 48
    invoke-direct {v7, p0, p2}, Lcom/qiniu/android/http/request/g$o;-><init>(Lcom/qiniu/android/http/request/g;Lcom/qiniu/android/http/request/g$w;)V

    .line 51
    move v4, p1

    .line 52
    invoke-virtual/range {v2 .. v7}, Lcom/qiniu/android/http/request/a;->h(Ljava/lang/String;ZLjava/util/Map;Li8/c;Lcom/qiniu/android/http/request/a$b;)V

    .line 55
    return-void
.end method

.method public i([BLjava/lang/String;ZLcom/qiniu/android/http/request/g$w;)V
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/http/request/g;->f:Lcom/qiniu/android/http/request/h;

    .line 3
    const-string v1, "uplog"

    .line 5
    iput-object v1, v0, Lcom/qiniu/android/http/request/h;->a:Ljava/lang/String;

    .line 7
    iget-object v0, p0, Lcom/qiniu/android/http/request/g;->d:Lcom/qiniu/android/storage/t;

    .line 9
    iget-object v0, v0, Lcom/qiniu/android/storage/t;->a:Ljava/lang/String;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-string v0, ""

    .line 16
    :goto_0
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 19
    move-result-object v0

    .line 20
    const-string v1, "UpToken %s"

    .line 22
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 25
    move-result-object v0

    .line 26
    const-string v1, "Authorization"

    .line 28
    const-string v2, "Content-Type"

    .line 30
    const-string v3, "text/plain"

    .line 32
    invoke-static {v1, v0, v2, v3}, Lcom/amap/api/col/s/b0;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 35
    move-result-object v8

    .line 36
    const-string v0, "User-Agent"

    .line 38
    iget-object v1, p0, Lcom/qiniu/android/http/request/g;->e:Ljava/lang/String;

    .line 40
    invoke-virtual {v8, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    if-eqz p2, :cond_1

    .line 45
    const-string v0, "X-Log-Client-Id"

    .line 47
    invoke-virtual {v8, v0, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 50
    :cond_1
    new-instance v9, Lcom/qiniu/android/http/request/g$h;

    .line 52
    invoke-direct {v9, p0}, Lcom/qiniu/android/http/request/g$h;-><init>(Lcom/qiniu/android/http/request/g;)V

    .line 55
    iget-object v4, p0, Lcom/qiniu/android/http/request/g;->h:Lcom/qiniu/android/http/request/a;

    .line 57
    invoke-static {p1}, Lcom/qiniu/android/utils/k;->c([B)[B

    .line 60
    move-result-object v7

    .line 61
    new-instance v11, Lcom/qiniu/android/http/request/g$i;

    .line 63
    move-object/from16 p1, p4

    .line 65
    invoke-direct {v11, p0, p1}, Lcom/qiniu/android/http/request/g$i;-><init>(Lcom/qiniu/android/http/request/g;Lcom/qiniu/android/http/request/g$w;)V

    .line 68
    const-string v5, "/log/4?compressed=gzip"

    .line 70
    const/4 v10, 0x0

    .line 71
    move v6, p3

    .line 72
    invoke-virtual/range {v4 .. v11}, Lcom/qiniu/android/http/request/a;->k(Ljava/lang/String;Z[BLjava/util/Map;Li8/c;Li8/b;Lcom/qiniu/android/http/request/a$b;)V

    .line 75
    return-void
.end method

.method public k(ZLcom/qiniu/android/http/request/g$w;)V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/http/request/g;->f:Lcom/qiniu/android/http/request/h;

    .line 3
    const-string v1, "server_config"

    .line 5
    iput-object v1, v0, Lcom/qiniu/android/http/request/h;->a:Ljava/lang/String;

    .line 7
    new-instance v6, Ljava/util/HashMap;

    .line 9
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 12
    const-string v0, "User-Agent"

    .line 14
    iget-object v1, p0, Lcom/qiniu/android/http/request/g;->e:Ljava/lang/String;

    .line 16
    invoke-virtual {v6, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    new-instance v7, Lcom/qiniu/android/http/request/g$j;

    .line 21
    invoke-direct {v7, p0}, Lcom/qiniu/android/http/request/g$j;-><init>(Lcom/qiniu/android/http/request/g;)V

    .line 24
    const-string v0, "Android"

    .line 26
    const-string v1, "8.8.0"

    .line 28
    filled-new-array {v0, v1}, [Ljava/lang/Object;

    .line 31
    move-result-object v0

    .line 32
    const-string v1, "/v1/sdk/config?sdk_name=%s&sdk_version=%s"

    .line 34
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 37
    move-result-object v3

    .line 38
    iget-object v2, p0, Lcom/qiniu/android/http/request/g;->h:Lcom/qiniu/android/http/request/a;

    .line 40
    new-instance v9, Lcom/qiniu/android/http/request/g$l;

    .line 42
    invoke-direct {v9, p0, p2}, Lcom/qiniu/android/http/request/g$l;-><init>(Lcom/qiniu/android/http/request/g;Lcom/qiniu/android/http/request/g$w;)V

    .line 45
    const/4 v5, 0x0

    .line 46
    const/4 v8, 0x0

    .line 47
    move v4, p1

    .line 48
    invoke-virtual/range {v2 .. v9}, Lcom/qiniu/android/http/request/a;->k(Ljava/lang/String;Z[BLjava/util/Map;Li8/c;Li8/b;Lcom/qiniu/android/http/request/a$b;)V

    .line 51
    return-void
.end method

.method public l(ZLcom/qiniu/android/http/request/g$w;)V
    .locals 10

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/http/request/g;->f:Lcom/qiniu/android/http/request/h;

    .line 3
    const-string v1, "server_user_config"

    .line 5
    iput-object v1, v0, Lcom/qiniu/android/http/request/h;->a:Ljava/lang/String;

    .line 7
    new-instance v6, Ljava/util/HashMap;

    .line 9
    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    .line 12
    const-string v0, "User-Agent"

    .line 14
    iget-object v1, p0, Lcom/qiniu/android/http/request/g;->e:Ljava/lang/String;

    .line 16
    invoke-virtual {v6, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    new-instance v7, Lcom/qiniu/android/http/request/g$m;

    .line 21
    invoke-direct {v7, p0}, Lcom/qiniu/android/http/request/g$m;-><init>(Lcom/qiniu/android/http/request/g;)V

    .line 24
    iget-object v0, p0, Lcom/qiniu/android/http/request/g;->d:Lcom/qiniu/android/storage/t;

    .line 26
    iget-object v0, v0, Lcom/qiniu/android/storage/t;->b:Ljava/lang/String;

    .line 28
    const-string v1, "Android"

    .line 30
    const-string v2, "8.8.0"

    .line 32
    filled-new-array {v0, v1, v2}, [Ljava/lang/Object;

    .line 35
    move-result-object v0

    .line 36
    const-string v1, "/v1/sdk/config/user?ak=%s&sdk_name=%s&sdk_version=%s"

    .line 38
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 41
    move-result-object v3

    .line 42
    iget-object v2, p0, Lcom/qiniu/android/http/request/g;->h:Lcom/qiniu/android/http/request/a;

    .line 44
    new-instance v9, Lcom/qiniu/android/http/request/g$n;

    .line 46
    invoke-direct {v9, p0, p2}, Lcom/qiniu/android/http/request/g$n;-><init>(Lcom/qiniu/android/http/request/g;Lcom/qiniu/android/http/request/g$w;)V

    .line 49
    const/4 v5, 0x0

    .line 50
    const/4 v8, 0x0

    .line 51
    move v4, p1

    .line 52
    invoke-virtual/range {v2 .. v9}, Lcom/qiniu/android/http/request/a;->k(Ljava/lang/String;Z[BLjava/util/Map;Li8/c;Li8/b;Lcom/qiniu/android/http/request/a$b;)V

    .line 55
    return-void
.end method

.method public m(Ljava/lang/String;J[BJZLi8/b;Lcom/qiniu/android/http/request/g$w;)V
    .locals 8

    .prologue
    .line 1
    iget-object v2, p0, Lcom/qiniu/android/http/request/g;->f:Lcom/qiniu/android/http/request/h;

    .line 3
    const-string v4, "bput"

    .line 5
    iput-object v4, v2, Lcom/qiniu/android/http/request/h;->a:Ljava/lang/String;

    .line 7
    add-long v4, p2, p5

    .line 9
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 12
    move-result-object v4

    .line 13
    iput-object v4, v2, Lcom/qiniu/android/http/request/h;->d:Ljava/lang/Long;

    .line 15
    iget-object v2, p0, Lcom/qiniu/android/http/request/g;->d:Lcom/qiniu/android/storage/t;

    .line 17
    iget-object v2, v2, Lcom/qiniu/android/storage/t;->a:Ljava/lang/String;

    .line 19
    const-string v4, ""

    .line 21
    if-eqz v2, :cond_0

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    move-object v2, v4

    .line 25
    :goto_0
    filled-new-array {v2}, [Ljava/lang/Object;

    .line 28
    move-result-object v2

    .line 29
    const-string v5, "UpToken %s"

    .line 31
    invoke-static {v5, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 34
    move-result-object v2

    .line 35
    const-string v5, "Authorization"

    .line 37
    const-string v6, "Content-Type"

    .line 39
    const-string v7, "application/octet-stream"

    .line 41
    invoke-static {v5, v2, v6, v7}, Lcom/amap/api/col/s/b0;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 44
    move-result-object v2

    .line 45
    const-string v5, "User-Agent"

    .line 47
    iget-object v6, p0, Lcom/qiniu/android/http/request/g;->e:Ljava/lang/String;

    .line 49
    invoke-virtual {v2, v5, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    new-instance v5, Ljava/lang/StringBuilder;

    .line 54
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 57
    invoke-virtual {v5, p5, p6}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 60
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 66
    move-result-object v0

    .line 67
    filled-new-array {p1, v0}, [Ljava/lang/Object;

    .line 70
    move-result-object v0

    .line 71
    const-string v1, "/bput/%s/%s"

    .line 73
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 76
    move-result-object v1

    .line 77
    new-instance v0, Ljava/lang/StringBuilder;

    .line 79
    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 82
    array-length v4, p4

    .line 83
    const/4 v5, 0x0

    .line 84
    invoke-static {p4, v5, v4}, Lcom/qiniu/android/utils/h;->b([BII)J

    .line 87
    move-result-wide v4

    .line 88
    invoke-virtual {v0, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 91
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 94
    move-result-object v0

    .line 95
    new-instance v5, Lcom/qiniu/android/http/request/g$t;

    .line 97
    invoke-direct {v5, p0, v0}, Lcom/qiniu/android/http/request/g$t;-><init>(Lcom/qiniu/android/http/request/g;Ljava/lang/String;)V

    .line 100
    iget-object v0, p0, Lcom/qiniu/android/http/request/g;->h:Lcom/qiniu/android/http/request/a;

    .line 102
    new-instance v7, Lcom/qiniu/android/http/request/g$u;

    .line 104
    move-object/from16 v4, p9

    .line 106
    invoke-direct {v7, p0, v4}, Lcom/qiniu/android/http/request/g$u;-><init>(Lcom/qiniu/android/http/request/g;Lcom/qiniu/android/http/request/g$w;)V

    .line 109
    move-object v3, p4

    .line 110
    move-object/from16 v6, p8

    .line 112
    move-object v4, v2

    .line 113
    move v2, p7

    .line 114
    invoke-virtual/range {v0 .. v7}, Lcom/qiniu/android/http/request/a;->k(Ljava/lang/String;Z[BLjava/util/Map;Li8/c;Li8/b;Lcom/qiniu/android/http/request/a$b;)V

    .line 117
    return-void
.end method

.method public n([BLjava/lang/String;ZLi8/b;Lcom/qiniu/android/http/request/g$w;)V
    .locals 13

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/http/request/g;->f:Lcom/qiniu/android/http/request/h;

    .line 3
    const-string v1, "form"

    .line 5
    iput-object v1, v0, Lcom/qiniu/android/http/request/h;->a:Ljava/lang/String;

    .line 7
    new-instance v0, Ljava/util/HashMap;

    .line 9
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 12
    iget-object v1, p0, Lcom/qiniu/android/http/request/g;->b:Lcom/qiniu/android/storage/a0;

    .line 14
    iget-object v1, v1, Lcom/qiniu/android/storage/a0;->a:Ljava/util/Map;

    .line 16
    if-eqz v1, :cond_0

    .line 18
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 21
    :cond_0
    iget-object v1, p0, Lcom/qiniu/android/http/request/g;->b:Lcom/qiniu/android/storage/a0;

    .line 23
    iget-object v1, v1, Lcom/qiniu/android/storage/a0;->b:Ljava/util/Map;

    .line 25
    if-eqz v1, :cond_1

    .line 27
    invoke-virtual {v0, v1}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 30
    :cond_1
    iget-object v1, p0, Lcom/qiniu/android/http/request/g;->c:Ljava/lang/String;

    .line 32
    if-eqz v1, :cond_2

    .line 34
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    .line 37
    move-result v1

    .line 38
    if-lez v1, :cond_2

    .line 40
    const-string v1, "key"

    .line 42
    iget-object v2, p0, Lcom/qiniu/android/http/request/g;->c:Ljava/lang/String;

    .line 44
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    :cond_2
    iget-object v1, p0, Lcom/qiniu/android/http/request/g;->d:Lcom/qiniu/android/storage/t;

    .line 49
    iget-object v1, v1, Lcom/qiniu/android/storage/t;->a:Ljava/lang/String;

    .line 51
    if-eqz v1, :cond_3

    .line 53
    goto :goto_0

    .line 54
    :cond_3
    const-string v1, ""

    .line 56
    :goto_0
    const-string v2, "token"

    .line 58
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 61
    iget-object v1, p0, Lcom/qiniu/android/http/request/g;->b:Lcom/qiniu/android/storage/a0;

    .line 63
    iget-boolean v1, v1, Lcom/qiniu/android/storage/a0;->d:Z

    .line 65
    const/4 v2, 0x0

    .line 66
    if-eqz v1, :cond_4

    .line 68
    array-length v1, p1

    .line 69
    invoke-static {p1, v2, v1}, Lcom/qiniu/android/utils/h;->b([BII)J

    .line 72
    move-result-wide v3

    .line 73
    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    .line 76
    move-result-object v1

    .line 77
    const-string v3, "crc32"

    .line 79
    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 82
    :cond_4
    new-instance v1, Ljava/lang/StringBuilder;

    .line 84
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 87
    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    .line 90
    move-result-object v3

    .line 91
    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 94
    move-result-object v3

    .line 95
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    .line 98
    move-result v4

    .line 99
    const-string v5, "werghnvt54wef654rjuhgb56trtg34tweuyrgf"

    .line 101
    const-string v6, "Content-Disposition: form-data"

    .line 103
    if-eqz v4, :cond_5

    .line 105
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 108
    move-result-object v4

    .line 109
    check-cast v4, Ljava/lang/String;

    .line 111
    invoke-virtual {v0, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 114
    move-result-object v7

    .line 115
    check-cast v7, Ljava/lang/String;

    .line 117
    const-string v8, "--%s\r\n%s; name=\"%s\"\r\n\r\n"

    .line 119
    filled-new-array {v5, v6, v4}, [Ljava/lang/Object;

    .line 122
    move-result-object v4

    .line 123
    invoke-static {v8, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 126
    move-result-object v4

    .line 127
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 130
    const-string v4, "%s\r\n"

    .line 132
    filled-new-array {v7}, [Ljava/lang/Object;

    .line 135
    move-result-object v5

    .line 136
    invoke-static {v4, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 139
    move-result-object v4

    .line 140
    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 143
    goto :goto_1

    .line 144
    :cond_5
    invoke-static {p2}, Lcom/qiniu/android/utils/z;->f(Ljava/lang/String;)Ljava/lang/String;

    .line 147
    move-result-object v0

    .line 148
    iget-object v3, p0, Lcom/qiniu/android/http/request/g;->b:Lcom/qiniu/android/storage/a0;

    .line 150
    iget-object v3, v3, Lcom/qiniu/android/storage/a0;->c:Ljava/lang/String;

    .line 152
    const-string v4, "file"

    .line 154
    filled-new-array {v5, v6, v4, v0, v3}, [Ljava/lang/Object;

    .line 157
    move-result-object v0

    .line 158
    const-string v3, "--%s\r\n%s; name=\"%s\"; filename=\"%s\"\nContent-Type:%s\r\n\r\n"

    .line 160
    invoke-static {v3, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 163
    move-result-object v0

    .line 164
    const-string v3, "\r\n--%s--\r\n"

    .line 166
    filled-new-array {v5}, [Ljava/lang/Object;

    .line 169
    move-result-object v4

    .line 170
    invoke-static {v3, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 173
    move-result-object v3

    .line 174
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 177
    move-result-object v1

    .line 178
    invoke-virtual {v1}, Ljava/lang/String;->getBytes()[B

    .line 181
    move-result-object v1

    .line 182
    invoke-virtual {v0}, Ljava/lang/String;->getBytes()[B

    .line 185
    move-result-object v0

    .line 186
    invoke-virtual {v3}, Ljava/lang/String;->getBytes()[B

    .line 189
    move-result-object v3

    .line 190
    array-length v4, v1

    .line 191
    array-length v5, v0

    .line 192
    add-int/2addr v4, v5

    .line 193
    array-length v5, p1

    .line 194
    add-int/2addr v4, v5

    .line 195
    array-length v5, v3

    .line 196
    add-int/2addr v4, v5

    .line 197
    new-array v8, v4, [B

    .line 199
    array-length v5, v1

    .line 200
    invoke-static {v1, v2, v8, v2, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 203
    array-length v5, v1

    .line 204
    array-length v6, v0

    .line 205
    invoke-static {v0, v2, v8, v5, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 208
    array-length v5, v1

    .line 209
    array-length v6, v0

    .line 210
    add-int/2addr v5, v6

    .line 211
    array-length v6, p1

    .line 212
    invoke-static {p1, v2, v8, v5, v6}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 215
    array-length v1, v1

    .line 216
    array-length v0, v0

    .line 217
    add-int/2addr v1, v0

    .line 218
    array-length p1, p1

    .line 219
    add-int/2addr v1, p1

    .line 220
    array-length p1, v3

    .line 221
    invoke-static {v3, v2, v8, v1, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 224
    new-instance v9, Ljava/util/HashMap;

    .line 226
    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    .line 229
    const-string p1, "Content-Type"

    .line 231
    const-string v0, "multipart/form-data; boundary=werghnvt54wef654rjuhgb56trtg34tweuyrgf"

    .line 233
    invoke-virtual {v9, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 236
    const-string p1, "Content-Length"

    .line 238
    invoke-static {v4}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    .line 241
    move-result-object v0

    .line 242
    invoke-virtual {v9, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 245
    const-string p1, "User-Agent"

    .line 247
    iget-object v0, p0, Lcom/qiniu/android/http/request/g;->e:Ljava/lang/String;

    .line 249
    invoke-virtual {v9, p1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 252
    new-instance v10, Lcom/qiniu/android/http/request/g$p;

    .line 254
    invoke-direct {v10, p0}, Lcom/qiniu/android/http/request/g$p;-><init>(Lcom/qiniu/android/http/request/g;)V

    .line 257
    iget-object v5, p0, Lcom/qiniu/android/http/request/g;->h:Lcom/qiniu/android/http/request/a;

    .line 259
    new-instance v12, Lcom/qiniu/android/http/request/g$q;

    .line 261
    move-object/from16 p1, p5

    .line 263
    invoke-direct {v12, p0, p1}, Lcom/qiniu/android/http/request/g$q;-><init>(Lcom/qiniu/android/http/request/g;Lcom/qiniu/android/http/request/g$w;)V

    .line 266
    const/4 v6, 0x0

    .line 267
    move/from16 v7, p3

    .line 269
    move-object/from16 v11, p4

    .line 271
    invoke-virtual/range {v5 .. v12}, Lcom/qiniu/android/http/request/a;->k(Ljava/lang/String;Z[BLjava/util/Map;Li8/c;Li8/b;Lcom/qiniu/android/http/request/a$b;)V

    .line 274
    return-void
.end method

.method public o(ZLjava/lang/String;I[BLi8/b;Lcom/qiniu/android/http/request/g$w;)V
    .locals 12

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/http/request/g;->f:Lcom/qiniu/android/http/request/h;

    .line 3
    const-string v1, "upload_part"

    .line 5
    iput-object v1, v0, Lcom/qiniu/android/http/request/h;->a:Ljava/lang/String;

    .line 7
    iget-object v0, p0, Lcom/qiniu/android/http/request/g;->d:Lcom/qiniu/android/storage/t;

    .line 9
    iget-object v0, v0, Lcom/qiniu/android/storage/t;->a:Ljava/lang/String;

    .line 11
    if-eqz v0, :cond_0

    .line 13
    goto :goto_0

    .line 14
    :cond_0
    const-string v0, ""

    .line 16
    :goto_0
    filled-new-array {v0}, [Ljava/lang/Object;

    .line 19
    move-result-object v0

    .line 20
    const-string v1, "UpToken %s"

    .line 22
    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 25
    move-result-object v0

    .line 26
    const-string v1, "Authorization"

    .line 28
    const-string v2, "Content-Type"

    .line 30
    const-string v3, "application/octet-stream"

    .line 32
    invoke-static {v1, v0, v2, v3}, Lcom/amap/api/col/s/b0;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/util/HashMap;

    .line 35
    move-result-object v8

    .line 36
    const-string v0, "User-Agent"

    .line 38
    iget-object v1, p0, Lcom/qiniu/android/http/request/g;->e:Ljava/lang/String;

    .line 40
    invoke-virtual {v8, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    iget-object v0, p0, Lcom/qiniu/android/http/request/g;->b:Lcom/qiniu/android/storage/a0;

    .line 45
    iget-boolean v0, v0, Lcom/qiniu/android/storage/a0;->d:Z

    .line 47
    if-eqz v0, :cond_1

    .line 49
    invoke-static/range {p4 .. p4}, Lcom/qiniu/android/utils/r;->a([B)Ljava/lang/String;

    .line 52
    move-result-object v0

    .line 53
    if-eqz v0, :cond_1

    .line 55
    const-string v1, "Content-MD5"

    .line 57
    invoke-virtual {v8, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 60
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 62
    const-string v1, "/buckets/"

    .line 64
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 67
    iget-object v1, p0, Lcom/qiniu/android/http/request/g;->d:Lcom/qiniu/android/storage/t;

    .line 69
    iget-object v1, v1, Lcom/qiniu/android/storage/t;->c:Ljava/lang/String;

    .line 71
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 77
    move-result-object v0

    .line 78
    new-instance v1, Ljava/lang/StringBuilder;

    .line 80
    const-string v2, "/objects/"

    .line 82
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 85
    iget-object v2, p0, Lcom/qiniu/android/http/request/g;->c:Ljava/lang/String;

    .line 87
    invoke-direct {p0, v2}, Lcom/qiniu/android/http/request/g;->j(Ljava/lang/String;)Ljava/lang/String;

    .line 90
    move-result-object v2

    .line 91
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 94
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 97
    move-result-object v1

    .line 98
    const-string v2, "/uploads/"

    .line 100
    invoke-static {v2, p2}, Landroidx/camera/camera2/internal/q2;->a(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 103
    move-result-object p2

    .line 104
    const-string v2, "/"

    .line 106
    invoke-static {v2, p3}, Landroid/support/v4/media/a;->a(Ljava/lang/String;I)Ljava/lang/String;

    .line 109
    move-result-object p3

    .line 110
    new-instance v2, Ljava/lang/StringBuilder;

    .line 112
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 115
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 118
    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 121
    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 124
    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 127
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 130
    move-result-object v5

    .line 131
    new-instance v9, Lcom/qiniu/android/http/request/g$d;

    .line 133
    invoke-direct {v9, p0}, Lcom/qiniu/android/http/request/g$d;-><init>(Lcom/qiniu/android/http/request/g;)V

    .line 136
    iget-object v4, p0, Lcom/qiniu/android/http/request/g;->h:Lcom/qiniu/android/http/request/a;

    .line 138
    new-instance v11, Lcom/qiniu/android/http/request/g$e;

    .line 140
    move-object/from16 p2, p6

    .line 142
    invoke-direct {v11, p0, p2}, Lcom/qiniu/android/http/request/g$e;-><init>(Lcom/qiniu/android/http/request/g;Lcom/qiniu/android/http/request/g$w;)V

    .line 145
    move v6, p1

    .line 146
    move-object/from16 v7, p4

    .line 148
    move-object/from16 v10, p5

    .line 150
    invoke-virtual/range {v4 .. v11}, Lcom/qiniu/android/http/request/a;->l(Ljava/lang/String;Z[BLjava/util/Map;Li8/c;Li8/b;Lcom/qiniu/android/http/request/a$b;)V

    .line 153
    return-void
.end method
