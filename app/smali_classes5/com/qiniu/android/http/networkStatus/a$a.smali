.class public Lcom/qiniu/android/http/networkStatus/a$a;
.super Ljava/lang/Object;
.source "NetworkStatusManager.java"

# interfaces
.implements Lcom/qiniu/android/utils/d$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/qiniu/android/http/networkStatus/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field private a:I


# direct methods
.method private constructor <init>()V
    .locals 1

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x258

    .line 3
    iput v0, p0, Lcom/qiniu/android/http/networkStatus/a$a;->a:I

    return-void
.end method

.method synthetic constructor <init>(Lcom/qiniu/android/http/networkStatus/b;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Lcom/qiniu/android/http/networkStatus/a$a;-><init>()V

    return-void
.end method

.method public constructor <init>(Lorg/json/JSONObject;)V
    .locals 1

    .prologue
    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x258

    .line 5
    iput v0, p0, Lcom/qiniu/android/http/networkStatus/a$a;->a:I

    if-nez p1, :cond_0

    goto :goto_0

    .line 6
    :cond_0
    :try_start_0
    const-string v0, "speed"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result p1

    iput p1, p0, Lcom/qiniu/android/http/networkStatus/a$a;->a:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :goto_0
    return-void
.end method

.method static bridge synthetic b(Lcom/qiniu/android/http/networkStatus/a$a;I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/qiniu/android/http/networkStatus/a$a;->a:I

    .line 3
    return-void
.end method


# virtual methods
.method public a()Lorg/json/JSONObject;
    .locals 3

    .prologue
    .line 1
    new-instance v0, Lorg/json/JSONObject;

    .line 3
    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 6
    :try_start_0
    const-string v1, "speed"

    .line 8
    iget v2, p0, Lcom/qiniu/android/http/networkStatus/a$a;->a:I

    .line 10
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 13
    :catch_0
    return-object v0
.end method

.method public c()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Lcom/qiniu/android/http/networkStatus/a$a;->a:I

    .line 3
    return v0
.end method

.method public d(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Lcom/qiniu/android/http/networkStatus/a$a;->a:I

    .line 3
    return-void
.end method
