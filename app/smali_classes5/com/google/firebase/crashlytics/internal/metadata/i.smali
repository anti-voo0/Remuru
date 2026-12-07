.class public abstract Lcom/google/firebase/crashlytics/internal/metadata/i;
.super Ljava/lang/Object;
.source "RolloutAssignment.java"


# annotations
.annotation runtime Lm6/a;
.end annotation

.annotation build Lr5/c;
.end annotation


# static fields
.field private static final a:I = 0x100

.field public static final b:Lcom/google/firebase/encoders/a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Lcom/google/firebase/encoders/json/e;

    .line 3
    invoke-direct {v0}, Lcom/google/firebase/encoders/json/e;-><init>()V

    .line 6
    sget-object v1, Lcom/google/firebase/crashlytics/internal/metadata/a;->b:Ln6/a;

    .line 8
    invoke-interface {v1, v0}, Ln6/a;->a(Ln6/b;)V

    .line 11
    invoke-virtual {v0}, Lcom/google/firebase/encoders/json/e;->j()Lcom/google/firebase/encoders/a;

    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/google/firebase/crashlytics/internal/metadata/i;->b:Lcom/google/firebase/encoders/a;

    .line 17
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method static a(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/metadata/i;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lorg/json/JSONObject;

    .line 3
    invoke-direct {v0, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 6
    const-string p0, "rolloutId"

    .line 8
    invoke-virtual {v0, p0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    const-string p0, "parameterKey"

    .line 14
    invoke-virtual {v0, p0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 17
    move-result-object v2

    .line 18
    const-string p0, "parameterValue"

    .line 20
    invoke-virtual {v0, p0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 23
    move-result-object v3

    .line 24
    const-string p0, "variantId"

    .line 26
    invoke-virtual {v0, p0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    move-result-object v4

    .line 30
    const-string p0, "templateVersion"

    .line 32
    invoke-virtual {v0, p0}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 35
    move-result-wide v5

    .line 36
    invoke-static/range {v1 .. v6}, Lcom/google/firebase/crashlytics/internal/metadata/i;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Lcom/google/firebase/crashlytics/internal/metadata/i;

    .line 39
    move-result-object p0

    .line 40
    return-object p0
.end method

.method public static b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)Lcom/google/firebase/crashlytics/internal/metadata/i;
    .locals 7

    .prologue
    .line 1
    invoke-static {p2}, Lcom/google/firebase/crashlytics/internal/metadata/i;->i(Ljava/lang/String;)Ljava/lang/String;

    .line 4
    move-result-object v3

    .line 5
    new-instance v0, Lcom/google/firebase/crashlytics/internal/metadata/b;

    .line 7
    move-object v1, p0

    .line 8
    move-object v2, p1

    .line 9
    move-object v4, p3

    .line 10
    move-wide v5, p4

    .line 11
    invoke-direct/range {v0 .. v6}, Lcom/google/firebase/crashlytics/internal/metadata/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V

    .line 14
    return-object v0
.end method

.method private static i(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x100

    .line 7
    if-le v0, v1, :cond_0

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    .line 13
    move-result-object p0

    .line 14
    :cond_0
    return-object p0
.end method


# virtual methods
.method public abstract c()Ljava/lang/String;
.end method

.method public abstract d()Ljava/lang/String;
.end method

.method public abstract e()Ljava/lang/String;
.end method

.method public abstract f()J
.end method

.method public abstract g()Ljava/lang/String;
.end method

.method public h()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$e;
    .locals 3

    .prologue
    .line 1
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$e;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$e$a;

    .line 4
    move-result-object v0

    .line 5
    invoke-static {}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$e$b;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$e$b$a;

    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {p0}, Lcom/google/firebase/crashlytics/internal/metadata/i;->g()Ljava/lang/String;

    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v1, v2}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$e$b$a;->c(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$e$b$a;

    .line 16
    invoke-virtual {p0}, Lcom/google/firebase/crashlytics/internal/metadata/i;->e()Ljava/lang/String;

    .line 19
    move-result-object v2

    .line 20
    invoke-virtual {v1, v2}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$e$b$a;->b(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$e$b$a;

    .line 23
    invoke-virtual {v1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$e$b$a;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$e$b;

    .line 26
    move-result-object v1

    .line 27
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$e$a;->d(Lcom/google/firebase/crashlytics/internal/model/g0$f$d$e$b;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$e$a;

    .line 30
    invoke-virtual {p0}, Lcom/google/firebase/crashlytics/internal/metadata/i;->c()Ljava/lang/String;

    .line 33
    move-result-object v1

    .line 34
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$e$a;->b(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$e$a;

    .line 37
    invoke-virtual {p0}, Lcom/google/firebase/crashlytics/internal/metadata/i;->d()Ljava/lang/String;

    .line 40
    move-result-object v1

    .line 41
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$e$a;->c(Ljava/lang/String;)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$e$a;

    .line 44
    invoke-virtual {p0}, Lcom/google/firebase/crashlytics/internal/metadata/i;->f()J

    .line 47
    move-result-wide v1

    .line 48
    invoke-virtual {v0, v1, v2}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$e$a;->e(J)Lcom/google/firebase/crashlytics/internal/model/g0$f$d$e$a;

    .line 51
    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/internal/model/g0$f$d$e$a;->a()Lcom/google/firebase/crashlytics/internal/model/g0$f$d$e;

    .line 54
    move-result-object v0

    .line 55
    return-object v0
.end method
