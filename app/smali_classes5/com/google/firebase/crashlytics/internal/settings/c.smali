.class Lcom/google/firebase/crashlytics/internal/settings/c;
.super Ljava/lang/Object;
.source "DefaultSettingsSpiCall.java"

# interfaces
.implements Lcom/google/firebase/crashlytics/internal/settings/l;


# static fields
.field static final d:Ljava/lang/String;

.field static final e:Ljava/lang/String;

.field static final f:Ljava/lang/String;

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

.field static final r:Ljava/lang/String;

.field static final s:Ljava/lang/String;


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Lg6/b;

.field private final c:Lcom/google/firebase/crashlytics/internal/g;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "X-CRASHLYTICS-GOOGLE-APP-ID"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/c;->d:Ljava/lang/String;

    const-string v0, "X-CRASHLYTICS-API-CLIENT-TYPE"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/c;->e:Ljava/lang/String;

    const-string v0, "X-CRASHLYTICS-API-CLIENT-VERSION"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/c;->f:Ljava/lang/String;

    const-string v0, "User-Agent"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/c;->g:Ljava/lang/String;

    const-string v0, "Accept"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/c;->h:Ljava/lang/String;

    const-string v0, "Crashlytics Android SDK/"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/c;->i:Ljava/lang/String;

    const-string v0, "application/json"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/c;->j:Ljava/lang/String;

    const-string v0, "android"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/c;->k:Ljava/lang/String;

    const-string v0, "build_version"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/c;->l:Ljava/lang/String;

    const-string v0, "display_version"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/c;->m:Ljava/lang/String;

    const-string v0, "instance"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/c;->n:Ljava/lang/String;

    const-string v0, "source"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/c;->o:Ljava/lang/String;

    const-string v0, "X-CRASHLYTICS-DEVICE-MODEL"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/c;->p:Ljava/lang/String;

    const-string v0, "X-CRASHLYTICS-OS-BUILD-VERSION"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/c;->q:Ljava/lang/String;

    const-string v0, "X-CRASHLYTICS-OS-DISPLAY-VERSION"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/c;->r:Ljava/lang/String;

    const-string v0, "X-CRASHLYTICS-INSTALLATION-ID"

    sput-object v0, Lcom/google/firebase/crashlytics/internal/settings/c;->s:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lg6/b;)V
    .locals 1

    .prologue
    .line 1
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/g;->f()Lcom/google/firebase/crashlytics/internal/g;

    move-result-object v0

    invoke-direct {p0, p1, p2, v0}, Lcom/google/firebase/crashlytics/internal/settings/c;-><init>(Ljava/lang/String;Lg6/b;Lcom/google/firebase/crashlytics/internal/g;)V

    return-void
.end method

.method constructor <init>(Ljava/lang/String;Lg6/b;Lcom/google/firebase/crashlytics/internal/g;)V
    .locals 0

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_0

    .line 3
    iput-object p3, p0, Lcom/google/firebase/crashlytics/internal/settings/c;->c:Lcom/google/firebase/crashlytics/internal/g;

    .line 4
    iput-object p2, p0, Lcom/google/firebase/crashlytics/internal/settings/c;->b:Lg6/b;

    .line 5
    iput-object p1, p0, Lcom/google/firebase/crashlytics/internal/settings/c;->a:Ljava/lang/String;

    return-void

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "url must not be null."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private b(Lg6/a;Lcom/google/firebase/crashlytics/internal/settings/k;)Lg6/a;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p2, Lcom/google/firebase/crashlytics/internal/settings/k;->a:Ljava/lang/String;

    .line 3
    const-string v1, "X-CRASHLYTICS-GOOGLE-APP-ID"

    .line 5
    invoke-direct {p0, p1, v1, v0}, Lcom/google/firebase/crashlytics/internal/settings/c;->c(Lg6/a;Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    const-string v0, "X-CRASHLYTICS-API-CLIENT-TYPE"

    .line 10
    const-string v1, "android"

    .line 12
    invoke-virtual {p1, v0, v1}, Lg6/a;->d(Ljava/lang/String;Ljava/lang/String;)Lg6/a;

    .line 15
    const-string v0, "X-CRASHLYTICS-API-CLIENT-VERSION"

    .line 17
    const-string v1, "19.0.3"

    .line 19
    invoke-virtual {p1, v0, v1}, Lg6/a;->d(Ljava/lang/String;Ljava/lang/String;)Lg6/a;

    .line 22
    const-string v0, "Accept"

    .line 24
    const-string v1, "application/json"

    .line 26
    invoke-virtual {p1, v0, v1}, Lg6/a;->d(Ljava/lang/String;Ljava/lang/String;)Lg6/a;

    .line 29
    const-string v0, "X-CRASHLYTICS-DEVICE-MODEL"

    .line 31
    iget-object v1, p2, Lcom/google/firebase/crashlytics/internal/settings/k;->b:Ljava/lang/String;

    .line 33
    invoke-direct {p0, p1, v0, v1}, Lcom/google/firebase/crashlytics/internal/settings/c;->c(Lg6/a;Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    const-string v0, "X-CRASHLYTICS-OS-BUILD-VERSION"

    .line 38
    iget-object v1, p2, Lcom/google/firebase/crashlytics/internal/settings/k;->c:Ljava/lang/String;

    .line 40
    invoke-direct {p0, p1, v0, v1}, Lcom/google/firebase/crashlytics/internal/settings/c;->c(Lg6/a;Ljava/lang/String;Ljava/lang/String;)V

    .line 43
    const-string v0, "X-CRASHLYTICS-OS-DISPLAY-VERSION"

    .line 45
    iget-object v1, p2, Lcom/google/firebase/crashlytics/internal/settings/k;->d:Ljava/lang/String;

    .line 47
    invoke-direct {p0, p1, v0, v1}, Lcom/google/firebase/crashlytics/internal/settings/c;->c(Lg6/a;Ljava/lang/String;Ljava/lang/String;)V

    .line 50
    iget-object p2, p2, Lcom/google/firebase/crashlytics/internal/settings/k;->e:Lcom/google/firebase/crashlytics/internal/common/g0;

    .line 52
    invoke-interface {p2}, Lcom/google/firebase/crashlytics/internal/common/g0;->a()Lcom/google/firebase/crashlytics/internal/common/g0$a;

    .line 55
    move-result-object p2

    .line 56
    invoke-virtual {p2}, Lcom/google/firebase/crashlytics/internal/common/g0$a;->c()Ljava/lang/String;

    .line 59
    move-result-object p2

    .line 60
    const-string v0, "X-CRASHLYTICS-INSTALLATION-ID"

    .line 62
    invoke-direct {p0, p1, v0, p2}, Lcom/google/firebase/crashlytics/internal/settings/c;->c(Lg6/a;Ljava/lang/String;Ljava/lang/String;)V

    .line 65
    return-object p1
.end method

.method private c(Lg6/a;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .prologue
    .line 1
    if-eqz p3, :cond_0

    .line 3
    invoke-virtual {p1, p2, p3}, Lg6/a;->d(Ljava/lang/String;Ljava/lang/String;)Lg6/a;

    .line 6
    :cond_0
    return-void
.end method

.method private e(Ljava/lang/String;)Lorg/json/JSONObject;
    .locals 4

    .prologue
    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    .line 3
    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 6
    return-object v0

    .line 7
    :catch_0
    move-exception v0

    .line 8
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/settings/c;->c:Lcom/google/firebase/crashlytics/internal/g;

    .line 10
    new-instance v2, Ljava/lang/StringBuilder;

    .line 12
    const-string v3, "Failed to parse settings JSON from "

    .line 14
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 17
    iget-object v3, p0, Lcom/google/firebase/crashlytics/internal/settings/c;->a:Ljava/lang/String;

    .line 19
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    move-result-object v2

    .line 26
    invoke-virtual {v1, v2, v0}, Lcom/google/firebase/crashlytics/internal/g;->n(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 29
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/settings/c;->c:Lcom/google/firebase/crashlytics/internal/g;

    .line 31
    new-instance v1, Ljava/lang/StringBuilder;

    .line 33
    const-string v2, "Settings response "

    .line 35
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 38
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 44
    move-result-object p1

    .line 45
    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/internal/g;->m(Ljava/lang/String;)V

    .line 48
    const/4 p1, 0x0

    .line 49
    return-object p1
.end method

.method private f(Lcom/google/firebase/crashlytics/internal/settings/k;)Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/firebase/crashlytics/internal/settings/k;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 6
    iget-object v1, p1, Lcom/google/firebase/crashlytics/internal/settings/k;->h:Ljava/lang/String;

    .line 8
    const-string v2, "build_version"

    .line 10
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    const-string v1, "display_version"

    .line 15
    iget-object v2, p1, Lcom/google/firebase/crashlytics/internal/settings/k;->g:Ljava/lang/String;

    .line 17
    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    iget v1, p1, Lcom/google/firebase/crashlytics/internal/settings/k;->i:I

    .line 22
    invoke-static {v1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    .line 25
    move-result-object v1

    .line 26
    const-string v2, "source"

    .line 28
    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    iget-object p1, p1, Lcom/google/firebase/crashlytics/internal/settings/k;->f:Ljava/lang/String;

    .line 33
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    .line 36
    move-result v1

    .line 37
    if-nez v1, :cond_0

    .line 39
    const-string v1, "instance"

    .line 41
    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    :cond_0
    return-object v0
.end method


# virtual methods
.method public a(Lcom/google/firebase/crashlytics/internal/settings/k;Z)Lorg/json/JSONObject;
    .locals 4

    .prologue
    .line 1
    const-string v0, "Settings query params were: "

    .line 3
    const-string v1, "Requesting settings from "

    .line 5
    if-eqz p2, :cond_0

    .line 7
    :try_start_0
    invoke-direct {p0, p1}, Lcom/google/firebase/crashlytics/internal/settings/c;->f(Lcom/google/firebase/crashlytics/internal/settings/k;)Ljava/util/Map;

    .line 10
    move-result-object p2

    .line 11
    invoke-virtual {p0, p2}, Lcom/google/firebase/crashlytics/internal/settings/c;->d(Ljava/util/Map;)Lg6/a;

    .line 14
    move-result-object v2

    .line 15
    invoke-direct {p0, v2, p1}, Lcom/google/firebase/crashlytics/internal/settings/c;->b(Lg6/a;Lcom/google/firebase/crashlytics/internal/settings/k;)Lg6/a;

    .line 18
    iget-object p1, p0, Lcom/google/firebase/crashlytics/internal/settings/c;->c:Lcom/google/firebase/crashlytics/internal/g;

    .line 20
    new-instance v3, Ljava/lang/StringBuilder;

    .line 22
    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 25
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/settings/c;->a:Ljava/lang/String;

    .line 27
    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 30
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {p1, v1}, Lcom/google/firebase/crashlytics/internal/g;->b(Ljava/lang/String;)V

    .line 37
    iget-object p1, p0, Lcom/google/firebase/crashlytics/internal/settings/c;->c:Lcom/google/firebase/crashlytics/internal/g;

    .line 39
    new-instance v1, Ljava/lang/StringBuilder;

    .line 41
    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 44
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 47
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 50
    move-result-object p2

    .line 51
    invoke-virtual {p1, p2}, Lcom/google/firebase/crashlytics/internal/g;->k(Ljava/lang/String;)V

    .line 54
    invoke-virtual {v2}, Lg6/a;->c()Lg6/c;

    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p0, p1}, Lcom/google/firebase/crashlytics/internal/settings/c;->g(Lg6/c;)Lorg/json/JSONObject;

    .line 61
    move-result-object p1
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 62
    return-object p1

    .line 63
    :catch_0
    move-exception p1

    .line 64
    iget-object p2, p0, Lcom/google/firebase/crashlytics/internal/settings/c;->c:Lcom/google/firebase/crashlytics/internal/g;

    .line 66
    const-string v0, "Settings request failed."

    .line 68
    invoke-virtual {p2, v0, p1}, Lcom/google/firebase/crashlytics/internal/g;->e(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 71
    const/4 p1, 0x0

    .line 72
    return-object p1

    .line 73
    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    .line 75
    const-string p2, "An invalid data collection token was used."

    .line 77
    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    .line 80
    throw p1
.end method

.method protected d(Ljava/util/Map;)Lg6/a;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Lg6/a;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/internal/settings/c;->b:Lg6/b;

    .line 3
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/settings/c;->a:Ljava/lang/String;

    .line 5
    invoke-virtual {v0, v1, p1}, Lg6/b;->b(Ljava/lang/String;Ljava/util/Map;)Lg6/a;

    .line 8
    move-result-object p1

    .line 9
    const-string v0, "User-Agent"

    .line 11
    const-string v1, "Crashlytics Android SDK/19.0.3"

    .line 13
    invoke-virtual {p1, v0, v1}, Lg6/a;->d(Ljava/lang/String;Ljava/lang/String;)Lg6/a;

    .line 16
    const-string v0, "X-CRASHLYTICS-DEVELOPER-TOKEN"

    .line 18
    const-string v1, "470fa2b4ae81cd56ecbcda9735803434cec591fa"

    .line 20
    invoke-virtual {p1, v0, v1}, Lg6/a;->d(Ljava/lang/String;Ljava/lang/String;)Lg6/a;

    .line 23
    return-object p1
.end method

.method g(Lg6/c;)Lorg/json/JSONObject;
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p1}, Lg6/c;->b()I

    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/settings/c;->c:Lcom/google/firebase/crashlytics/internal/g;

    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    .line 9
    const-string v3, "Settings response code was: "

    .line 11
    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 14
    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 17
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 20
    move-result-object v2

    .line 21
    invoke-virtual {v1, v2}, Lcom/google/firebase/crashlytics/internal/g;->k(Ljava/lang/String;)V

    .line 24
    invoke-virtual {p0, v0}, Lcom/google/firebase/crashlytics/internal/settings/c;->h(I)Z

    .line 27
    move-result v1

    .line 28
    if-eqz v1, :cond_0

    .line 30
    invoke-virtual {p1}, Lg6/c;->a()Ljava/lang/String;

    .line 33
    move-result-object p1

    .line 34
    invoke-direct {p0, p1}, Lcom/google/firebase/crashlytics/internal/settings/c;->e(Ljava/lang/String;)Lorg/json/JSONObject;

    .line 37
    move-result-object p1

    .line 38
    return-object p1

    .line 39
    :cond_0
    iget-object p1, p0, Lcom/google/firebase/crashlytics/internal/settings/c;->c:Lcom/google/firebase/crashlytics/internal/g;

    .line 41
    const-string v1, "Settings request failed; (status: "

    .line 43
    const-string v2, ") from "

    .line 45
    invoke-static {v1, v0, v2}, Landroidx/camera/camera2/internal/o3;->a(Ljava/lang/String;ILjava/lang/String;)Ljava/lang/StringBuilder;

    .line 48
    move-result-object v0

    .line 49
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/settings/c;->a:Ljava/lang/String;

    .line 51
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 57
    move-result-object v0

    .line 58
    invoke-virtual {p1, v0}, Lcom/google/firebase/crashlytics/internal/g;->d(Ljava/lang/String;)V

    .line 61
    const/4 p1, 0x0

    .line 62
    return-object p1
.end method

.method h(I)Z
    .locals 1

    .prologue
    .line 1
    const/16 v0, 0xc8

    .line 3
    if-eq p1, v0, :cond_1

    .line 5
    const/16 v0, 0xc9

    .line 7
    if-eq p1, v0, :cond_1

    .line 9
    const/16 v0, 0xca

    .line 11
    if-eq p1, v0, :cond_1

    .line 13
    const/16 v0, 0xcb

    .line 15
    if-ne p1, v0, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    return p1

    .line 20
    :cond_1
    :goto_0
    const/4 p1, 0x1

    .line 21
    return p1
.end method
