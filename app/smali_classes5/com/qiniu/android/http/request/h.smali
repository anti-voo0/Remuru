.class Lcom/qiniu/android/http/request/h;
.super Ljava/lang/Object;
.source "UploadRequestInfo.java"


# static fields
.field static final g:Ljava/lang/String;

.field static final h:Ljava/lang/String;

.field static final i:Ljava/lang/String;

.field static final j:Ljava/lang/String;

.field static final k:Ljava/lang/String;

.field static final l:Ljava/lang/String;

.field static final m:Ljava/lang/String;

.field static final n:Ljava/lang/String;

.field static final o:Ljava/lang/String;

.field static final p:Ljava/lang/String;

.field static final q:Ljava/lang/String;


# instance fields
.field a:Ljava/lang/String;

.field b:Ljava/lang/String;

.field c:Ljava/lang/String;

.field d:Ljava/lang/Long;

.field e:Ljava/lang/String;

.field f:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "server_config"

    sput-object v0, Lcom/qiniu/android/http/request/h;->p:Ljava/lang/String;

    const-string v0, "server_user_config"

    sput-object v0, Lcom/qiniu/android/http/request/h;->q:Ljava/lang/String;

    const-string v0, "uc_query"

    sput-object v0, Lcom/qiniu/android/http/request/h;->g:Ljava/lang/String;

    const-string v0, "form"

    sput-object v0, Lcom/qiniu/android/http/request/h;->h:Ljava/lang/String;

    const-string v0, "mkblk"

    sput-object v0, Lcom/qiniu/android/http/request/h;->i:Ljava/lang/String;

    const-string v0, "bput"

    sput-object v0, Lcom/qiniu/android/http/request/h;->j:Ljava/lang/String;

    const-string v0, "mkfile"

    sput-object v0, Lcom/qiniu/android/http/request/h;->k:Ljava/lang/String;

    const-string v0, "init_parts"

    sput-object v0, Lcom/qiniu/android/http/request/h;->l:Ljava/lang/String;

    const-string v0, "upload_part"

    sput-object v0, Lcom/qiniu/android/http/request/h;->m:Ljava/lang/String;

    const-string v0, "complete_part"

    sput-object v0, Lcom/qiniu/android/http/request/h;->n:Ljava/lang/String;

    const-string v0, "uplog"

    sput-object v0, Lcom/qiniu/android/http/request/h;->o:Ljava/lang/String;

    return-void
.end method

.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method a()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/qiniu/android/http/request/h;->a:Ljava/lang/String;

    .line 3
    const-string v1, "uplog"

    .line 5
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    .line 8
    move-result v0

    .line 9
    xor-int/lit8 v0, v0, 0x1

    .line 11
    return v0
.end method
