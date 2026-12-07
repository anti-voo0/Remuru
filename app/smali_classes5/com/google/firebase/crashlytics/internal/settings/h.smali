.class public Lcom/google/firebase/crashlytics/internal/settings/h;
.super Ljava/lang/Object;
.source "SettingsJsonParser.java"


# instance fields
.field private final a:Lcom/google/firebase/crashlytics/internal/common/z;


# direct methods
.method constructor <init>(Lcom/google/firebase/crashlytics/internal/common/z;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/firebase/crashlytics/internal/settings/h;->a:Lcom/google/firebase/crashlytics/internal/common/z;

    .line 6
    return-void
.end method

.method private static a(I)Lcom/google/firebase/crashlytics/internal/settings/i;
    .locals 3

    .prologue
    .line 1
    const/4 v0, 0x3

    .line 2
    if-eq p0, v0, :cond_0

    .line 4
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/g;->f()Lcom/google/firebase/crashlytics/internal/g;

    .line 7
    move-result-object v0

    .line 8
    new-instance v1, Ljava/lang/StringBuilder;

    .line 10
    const-string v2, "Could not determine SettingsJsonTransform for settings version "

    .line 12
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 15
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 18
    const-string p0, ". Using default settings values."

    .line 20
    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 23
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 26
    move-result-object p0

    .line 27
    invoke-virtual {v0, p0}, Lcom/google/firebase/crashlytics/internal/g;->d(Ljava/lang/String;)V

    .line 30
    new-instance p0, Lcom/google/firebase/crashlytics/internal/settings/b;

    .line 32
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 35
    return-object p0

    .line 36
    :cond_0
    new-instance p0, Lcom/google/firebase/crashlytics/internal/settings/m;

    .line 38
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 41
    return-object p0
.end method


# virtual methods
.method public b(Lorg/json/JSONObject;)Lcom/google/firebase/crashlytics/internal/settings/d;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "settings_version"

    .line 3
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    .line 6
    move-result v0

    .line 7
    invoke-static {v0}, Lcom/google/firebase/crashlytics/internal/settings/h;->a(I)Lcom/google/firebase/crashlytics/internal/settings/i;

    .line 10
    move-result-object v0

    .line 11
    iget-object v1, p0, Lcom/google/firebase/crashlytics/internal/settings/h;->a:Lcom/google/firebase/crashlytics/internal/common/z;

    .line 13
    invoke-interface {v0, v1, p1}, Lcom/google/firebase/crashlytics/internal/settings/i;->a(Lcom/google/firebase/crashlytics/internal/common/z;Lorg/json/JSONObject;)Lcom/google/firebase/crashlytics/internal/settings/d;

    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
