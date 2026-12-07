.class public abstract Lcom/google/firebase/remoteconfig/interop/rollouts/d;
.super Ljava/lang/Object;
.source "RolloutAssignment.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/firebase/remoteconfig/interop/rollouts/d$a;
    }
.end annotation

.annotation runtime Lm6/a;
.end annotation

.annotation build Lr5/c;
.end annotation


# static fields
.field private static final a:Ljava/lang/String;

.field private static final b:Ljava/lang/String;

.field private static final c:Ljava/lang/String;

.field private static final d:Ljava/lang/String;

.field private static final e:Ljava/lang/String;

.field public static final f:Lcom/google/firebase/encoders/a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const-string v0, "rolloutId"

    sput-object v0, Lcom/google/firebase/remoteconfig/interop/rollouts/d;->a:Ljava/lang/String;

    const-string v0, "variantId"

    sput-object v0, Lcom/google/firebase/remoteconfig/interop/rollouts/d;->b:Ljava/lang/String;

    const-string v0, "parameterKey"

    sput-object v0, Lcom/google/firebase/remoteconfig/interop/rollouts/d;->c:Ljava/lang/String;

    const-string v0, "parameterValue"

    sput-object v0, Lcom/google/firebase/remoteconfig/interop/rollouts/d;->d:Ljava/lang/String;

    const-string v0, "templateVersion"

    sput-object v0, Lcom/google/firebase/remoteconfig/interop/rollouts/d;->e:Ljava/lang/String;

    .line 1
    new-instance v0, Lcom/google/firebase/encoders/json/e;

    .line 3
    invoke-direct {v0}, Lcom/google/firebase/encoders/json/e;-><init>()V

    .line 6
    sget-object v1, Lcom/google/firebase/remoteconfig/interop/rollouts/a;->b:Ln6/a;

    .line 8
    invoke-interface {v1, v0}, Ln6/a;->a(Ln6/b;)V

    .line 11
    invoke-virtual {v0}, Lcom/google/firebase/encoders/json/e;->j()Lcom/google/firebase/encoders/a;

    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lcom/google/firebase/remoteconfig/interop/rollouts/d;->f:Lcom/google/firebase/encoders/a;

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

.method public static a()Lcom/google/firebase/remoteconfig/interop/rollouts/d$a;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    return-object v0
.end method

.method public static b(Ljava/lang/String;)Lcom/google/firebase/remoteconfig/interop/rollouts/d;
    .locals 1
    .param p0    # Ljava/lang/String;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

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
    invoke-static {v0}, Lcom/google/firebase/remoteconfig/interop/rollouts/d;->c(Lorg/json/JSONObject;)Lcom/google/firebase/remoteconfig/interop/rollouts/d;

    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method

.method public static c(Lorg/json/JSONObject;)Lcom/google/firebase/remoteconfig/interop/rollouts/d;
    .locals 3
    .param p0    # Lorg/json/JSONObject;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lorg/json/JSONException;
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const-string v1, "rolloutId"

    .line 8
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 11
    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;->d(Ljava/lang/String;)Lcom/google/firebase/remoteconfig/interop/rollouts/d$a;

    .line 15
    const-string v1, "variantId"

    .line 17
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0, v1}, Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;->f(Ljava/lang/String;)Lcom/google/firebase/remoteconfig/interop/rollouts/d$a;

    .line 24
    const-string v1, "parameterKey"

    .line 26
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 29
    move-result-object v1

    .line 30
    invoke-virtual {v0, v1}, Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;->b(Ljava/lang/String;)Lcom/google/firebase/remoteconfig/interop/rollouts/d$a;

    .line 33
    const-string v1, "parameterValue"

    .line 35
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    .line 38
    move-result-object v1

    .line 39
    invoke-virtual {v0, v1}, Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;->c(Ljava/lang/String;)Lcom/google/firebase/remoteconfig/interop/rollouts/d$a;

    .line 42
    const-string v1, "templateVersion"

    .line 44
    invoke-virtual {p0, v1}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    .line 47
    move-result-wide v1

    .line 48
    invoke-virtual {v0, v1, v2}, Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;->e(J)Lcom/google/firebase/remoteconfig/interop/rollouts/d$a;

    .line 51
    invoke-virtual {v0}, Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;->a()Lcom/google/firebase/remoteconfig/interop/rollouts/d;

    .line 54
    move-result-object p0

    .line 55
    return-object p0
.end method


# virtual methods
.method public abstract d()Ljava/lang/String;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end method

.method public abstract e()Ljava/lang/String;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end method

.method public abstract f()Ljava/lang/String;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end method

.method public abstract g()J
.end method

.method public abstract h()Ljava/lang/String;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end method
