.class public Lcom/google/firebase/crashlytics/internal/l;
.super Ljava/lang/Object;
.source "RemoteConfigDeferredProxy.java"


# instance fields
.field private final a:Lr6/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lr6/a<",
            "Lb7/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lr6/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lr6/a<",
            "Lb7/a;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/google/firebase/crashlytics/internal/l;->a:Lr6/a;

    .line 6
    return-void
.end method

.method public static a(Lcom/google/firebase/crashlytics/internal/e;Lr6/b;)V
    .locals 1

    .prologue
    .line 1
    invoke-interface {p1}, Lr6/b;->get()Ljava/lang/Object;

    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Lb7/a;

    .line 7
    const-string v0, "firebase"

    .line 9
    invoke-interface {p1, v0, p0}, Lb7/a;->a(Ljava/lang/String;Lcom/google/firebase/remoteconfig/interop/rollouts/f;)V

    .line 12
    sget-object p0, Lcom/google/firebase/crashlytics/internal/g;->d:Lcom/google/firebase/crashlytics/internal/g;

    .line 14
    const-string p1, "Registering RemoteConfig Rollouts subscriber"

    .line 16
    invoke-virtual {p0, p1}, Lcom/google/firebase/crashlytics/internal/g;->b(Ljava/lang/String;)V

    .line 19
    return-void
.end method


# virtual methods
.method public b(Lcom/google/firebase/crashlytics/internal/metadata/n;)V
    .locals 2

    .prologue
    .line 1
    if-nez p1, :cond_0

    .line 3
    sget-object p1, Lcom/google/firebase/crashlytics/internal/g;->d:Lcom/google/firebase/crashlytics/internal/g;

    .line 5
    const-string v0, "Didn\'t successfully register with UserMetadata for rollouts listener"

    .line 7
    invoke-virtual {p1, v0}, Lcom/google/firebase/crashlytics/internal/g;->m(Ljava/lang/String;)V

    .line 10
    return-void

    .line 11
    :cond_0
    new-instance v0, Lcom/google/firebase/crashlytics/internal/e;

    .line 13
    invoke-direct {v0, p1}, Lcom/google/firebase/crashlytics/internal/e;-><init>(Lcom/google/firebase/crashlytics/internal/metadata/n;)V

    .line 16
    iget-object p1, p0, Lcom/google/firebase/crashlytics/internal/l;->a:Lr6/a;

    .line 18
    new-instance v1, Lcom/google/firebase/crashlytics/internal/k;

    .line 20
    invoke-direct {v1, v0}, Lcom/google/firebase/crashlytics/internal/k;-><init>(Lcom/google/firebase/crashlytics/internal/e;)V

    .line 23
    invoke-interface {p1, v1}, Lr6/a;->a(Lr6/a$a;)V

    .line 26
    return-void
.end method
