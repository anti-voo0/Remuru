.class public final Lcom/loc/ab;
.super Lcom/loc/ag;
.source "AAIDCreateRequest.java"


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:Ljava/lang/String;

.field public f:Ljava/lang/String;

.field public g:Ljava/lang/String;

.field public h:Ljava/lang/String;

.field public i:Ljava/lang/String;

.field protected j:[B


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lcom/loc/ag;-><init>(Landroid/content/Context;)V

    .line 4
    return-void
.end method


# virtual methods
.method public final d()[B
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Lcom/loc/ab;->j:[B

    .line 3
    if-eqz v0, :cond_0

    .line 5
    return-object v0

    .line 6
    :cond_0
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 8
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 11
    const-string v1, "method"

    .line 13
    const-string v2, "create"

    .line 15
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 18
    const-string v1, "package_name"

    .line 20
    iget-object v2, p0, Lcom/loc/ag;->k:Landroid/content/Context;

    .line 22
    invoke-static {v2}, Lcom/loc/m;->c(Landroid/content/Context;)Ljava/lang/String;

    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 29
    const-string v1, "model"

    .line 31
    sget-object v2, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 33
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 36
    const-string v1, "os_version"

    .line 38
    sget-object v2, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    .line 40
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 43
    const-string v1, "os_type"

    .line 45
    const-string v2, "Android"

    .line 47
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 50
    const-string v1, "sdk_version"

    .line 52
    const-string v2, "4.3.13"

    .line 54
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 57
    invoke-static {}, Lcom/loc/ac;->a()Ljava/lang/String;

    .line 60
    move-result-object v1

    .line 61
    iput-object v1, p0, Lcom/loc/ab;->a:Ljava/lang/String;

    .line 63
    const-string v2, "t1"

    .line 65
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 68
    invoke-static {}, Lcom/loc/ac;->b()Ljava/lang/String;

    .line 71
    move-result-object v1

    .line 72
    iput-object v1, p0, Lcom/loc/ab;->b:Ljava/lang/String;

    .line 74
    const-string v2, "t2"

    .line 76
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 79
    invoke-static {}, Lcom/loc/ac;->c()Ljava/lang/String;

    .line 82
    move-result-object v1

    .line 83
    iput-object v1, p0, Lcom/loc/ab;->c:Ljava/lang/String;

    .line 85
    const-string v2, "t3"

    .line 87
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 90
    invoke-static {}, Lcom/loc/ac;->d()Ljava/lang/String;

    .line 93
    move-result-object v1

    .line 94
    iput-object v1, p0, Lcom/loc/ab;->d:Ljava/lang/String;

    .line 96
    const-string v2, "s1"

    .line 98
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 101
    invoke-static {}, Lcom/loc/ac;->e()Ljava/lang/String;

    .line 104
    move-result-object v1

    .line 105
    iput-object v1, p0, Lcom/loc/ab;->e:Ljava/lang/String;

    .line 107
    const-string v2, "s2"

    .line 109
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 112
    invoke-static {}, Lcom/loc/ac;->f()Ljava/lang/String;

    .line 115
    move-result-object v1

    .line 116
    iput-object v1, p0, Lcom/loc/ab;->f:Ljava/lang/String;

    .line 118
    const-string v2, "s3"

    .line 120
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 123
    invoke-static {}, Lcom/loc/ac;->g()Ljava/lang/String;

    .line 126
    move-result-object v1

    .line 127
    iput-object v1, p0, Lcom/loc/ab;->g:Ljava/lang/String;

    .line 129
    const-string v2, "s4"

    .line 131
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 134
    const-string v1, "uuid"

    .line 136
    iget-object v2, p0, Lcom/loc/ag;->k:Landroid/content/Context;

    .line 138
    invoke-static {v2}, Lcom/loc/ac;->a(Landroid/content/Context;)Ljava/lang/String;

    .line 141
    move-result-object v2

    .line 142
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 145
    const-string v1, "android_id"

    .line 147
    invoke-static {}, Lcom/loc/p;->g()Ljava/lang/String;

    .line 150
    move-result-object v2

    .line 151
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 154
    const-string v1, "hostname"

    .line 156
    invoke-static {}, Lcom/loc/ac;->h()Ljava/lang/String;

    .line 159
    move-result-object v2

    .line 160
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 163
    iget-object v1, p0, Lcom/loc/ag;->k:Landroid/content/Context;

    .line 165
    invoke-static {v1}, Lcom/loc/p;->t(Landroid/content/Context;)Ljava/lang/String;

    .line 168
    move-result-object v1

    .line 169
    iput-object v1, p0, Lcom/loc/ab;->h:Ljava/lang/String;

    .line 171
    const-string v2, "gaid"

    .line 173
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 176
    iget-object v1, p0, Lcom/loc/ag;->k:Landroid/content/Context;

    .line 178
    invoke-static {v1}, Lcom/loc/p;->e(Landroid/content/Context;)Ljava/lang/String;

    .line 181
    move-result-object v1

    .line 182
    iput-object v1, p0, Lcom/loc/ab;->i:Ljava/lang/String;

    .line 184
    const-string v2, "oaid"

    .line 186
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 189
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 192
    move-result-object v0

    .line 193
    const-string v1, "utf-8"

    .line 195
    invoke-virtual {v0, v1}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    .line 198
    move-result-object v0

    .line 199
    invoke-static {v0}, Lcom/loc/y;->d([B)[B

    .line 202
    move-result-object v0

    .line 203
    const-string v1, "YWDR1a2R2WEd0M3RXdHRocg=="

    .line 205
    invoke-static {v1}, Lcom/loc/y;->c(Ljava/lang/String;)Ljava/lang/String;

    .line 208
    move-result-object v1

    .line 209
    invoke-virtual {v1}, Ljava/lang/String;->getBytes()[B

    .line 212
    move-result-object v1

    .line 213
    invoke-static {v0, v1}, Lcom/loc/ac;->a([B[B)[B

    .line 216
    move-result-object v0

    .line 217
    iput-object v0, p0, Lcom/loc/ab;->j:[B
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 219
    :catchall_0
    iget-object v0, p0, Lcom/loc/ab;->j:[B

    .line 221
    return-object v0
.end method
