.class Lcom/qiniu/android/storage/x$f;
.super Ljava/lang/Object;
.source "UploadInfoV1.java"

# interfaces
.implements Lcom/qiniu/android/utils/p$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/qiniu/android/storage/x;->n()Lorg/json/JSONObject;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/qiniu/android/utils/p$a<",
        "Lcom/qiniu/android/storage/u;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Lorg/json/JSONArray;

.field final synthetic b:Lcom/qiniu/android/storage/x;


# direct methods
.method constructor <init>(Lcom/qiniu/android/storage/x;Lorg/json/JSONArray;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Lcom/qiniu/android/storage/x$f;->b:Lcom/qiniu/android/storage/x;

    .line 3
    iput-object p2, p0, Lcom/qiniu/android/storage/x$f;->a:Lorg/json/JSONArray;

    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Ljava/lang/Object;)Z
    .locals 0

    .prologue
    .line 1
    check-cast p1, Lcom/qiniu/android/storage/u;

    .line 3
    invoke-virtual {p0, p1}, Lcom/qiniu/android/storage/x$f;->b(Lcom/qiniu/android/storage/u;)Z

    .line 6
    move-result p1

    .line 7
    return p1
.end method

.method public b(Lcom/qiniu/android/storage/u;)Z
    .locals 1

    .prologue
    .line 1
    :try_start_0
    invoke-virtual {p1}, Lcom/qiniu/android/storage/u;->h()Lorg/json/JSONObject;

    .line 4
    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/qiniu/android/storage/x$f;->a:Lorg/json/JSONArray;

    .line 7
    invoke-virtual {v0, p1}, Lorg/json/JSONArray;->put(Ljava/lang/Object;)Lorg/json/JSONArray;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    const/4 p1, 0x0

    .line 11
    return p1

    .line 12
    :catch_0
    const/4 p1, 0x1

    .line 13
    return p1
.end method
