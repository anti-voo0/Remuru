.class final Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;
.super Lcom/google/firebase/remoteconfig/interop/rollouts/d$a;
.source "AutoValue_RolloutAssignment.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/firebase/remoteconfig/interop/rollouts/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = "b"
.end annotation


# instance fields
.field private a:Ljava/lang/String;

.field private b:Ljava/lang/String;

.field private c:Ljava/lang/String;

.field private d:Ljava/lang/String;

.field private e:J

.field private f:B


# direct methods
.method constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public a()Lcom/google/firebase/remoteconfig/interop/rollouts/d;
    .locals 10

    .prologue
    .line 1
    iget-byte v0, p0, Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;->f:B

    .line 3
    const/4 v1, 0x1

    .line 4
    if-ne v0, v1, :cond_1

    .line 6
    iget-object v0, p0, Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;->a:Ljava/lang/String;

    .line 8
    if-eqz v0, :cond_1

    .line 10
    iget-object v0, p0, Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;->b:Ljava/lang/String;

    .line 12
    if-eqz v0, :cond_1

    .line 14
    iget-object v0, p0, Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;->c:Ljava/lang/String;

    .line 16
    if-eqz v0, :cond_1

    .line 18
    iget-object v0, p0, Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;->d:Ljava/lang/String;

    .line 20
    if-nez v0, :cond_0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    new-instance v2, Lcom/google/firebase/remoteconfig/interop/rollouts/b;

    .line 25
    iget-object v3, p0, Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;->a:Ljava/lang/String;

    .line 27
    iget-object v4, p0, Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;->b:Ljava/lang/String;

    .line 29
    iget-object v5, p0, Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;->c:Ljava/lang/String;

    .line 31
    iget-object v6, p0, Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;->d:Ljava/lang/String;

    .line 33
    iget-wide v7, p0, Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;->e:J

    .line 35
    const/4 v9, 0x0

    .line 36
    invoke-direct/range {v2 .. v9}, Lcom/google/firebase/remoteconfig/interop/rollouts/b;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLcom/google/firebase/remoteconfig/interop/rollouts/b$a;)V

    .line 39
    return-object v2

    .line 40
    :cond_1
    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 42
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 45
    iget-object v2, p0, Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;->a:Ljava/lang/String;

    .line 47
    if-nez v2, :cond_2

    .line 49
    const-string v2, " rolloutId"

    .line 51
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 54
    :cond_2
    iget-object v2, p0, Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;->b:Ljava/lang/String;

    .line 56
    if-nez v2, :cond_3

    .line 58
    const-string v2, " variantId"

    .line 60
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 63
    :cond_3
    iget-object v2, p0, Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;->c:Ljava/lang/String;

    .line 65
    if-nez v2, :cond_4

    .line 67
    const-string v2, " parameterKey"

    .line 69
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    :cond_4
    iget-object v2, p0, Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;->d:Ljava/lang/String;

    .line 74
    if-nez v2, :cond_5

    .line 76
    const-string v2, " parameterValue"

    .line 78
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 81
    :cond_5
    iget-byte v2, p0, Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;->f:B

    .line 83
    and-int/2addr v1, v2

    .line 84
    if-nez v1, :cond_6

    .line 86
    const-string v1, " templateVersion"

    .line 88
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 91
    :cond_6
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 93
    const-string v2, "Missing required properties:"

    .line 95
    invoke-static {v2, v0}, Lcom/google/firebase/crashlytics/internal/model/c;->a(Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    .line 98
    move-result-object v0

    .line 99
    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 102
    throw v1
.end method

.method public b(Ljava/lang/String;)Lcom/google/firebase/remoteconfig/interop/rollouts/d$a;
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iput-object p1, p0, Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;->c:Ljava/lang/String;

    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    .line 8
    const-string v0, "Null parameterKey"

    .line 10
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 13
    throw p1
.end method

.method public c(Ljava/lang/String;)Lcom/google/firebase/remoteconfig/interop/rollouts/d$a;
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iput-object p1, p0, Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;->d:Ljava/lang/String;

    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    .line 8
    const-string v0, "Null parameterValue"

    .line 10
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 13
    throw p1
.end method

.method public d(Ljava/lang/String;)Lcom/google/firebase/remoteconfig/interop/rollouts/d$a;
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iput-object p1, p0, Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;->a:Ljava/lang/String;

    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    .line 8
    const-string v0, "Null rolloutId"

    .line 10
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 13
    throw p1
.end method

.method public e(J)Lcom/google/firebase/remoteconfig/interop/rollouts/d$a;
    .locals 0

    .prologue
    .line 1
    iput-wide p1, p0, Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;->e:J

    .line 3
    iget-byte p1, p0, Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;->f:B

    .line 5
    or-int/lit8 p1, p1, 0x1

    .line 7
    int-to-byte p1, p1

    .line 8
    iput-byte p1, p0, Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;->f:B

    .line 10
    return-object p0
.end method

.method public f(Ljava/lang/String;)Lcom/google/firebase/remoteconfig/interop/rollouts/d$a;
    .locals 1

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    iput-object p1, p0, Lcom/google/firebase/remoteconfig/interop/rollouts/b$b;->b:Ljava/lang/String;

    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    .line 8
    const-string v0, "Null variantId"

    .line 10
    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 13
    throw p1
.end method
