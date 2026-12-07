.class public final Lcom/google/firebase/sessions/f;
.super Ljava/lang/Object;
.source "SessionEvent.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0006\n\u0002\u0008\n\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0008\u0008\u0080\u0008\u0018\u00002\u00020\u0001B%\u0012\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0010\u0010\t\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\u000b\u0010\nJ\u0010\u0010\u000c\u001a\u00020\u0005H\u00c6\u0003\u00a2\u0006\u0004\u0008\u000c\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0004\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\u0008\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\u001a\u001a\u0004\u0008\u001b\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000b\u0010\u001a\u001a\u0004\u0008\u001c\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\u001d\u001a\u0004\u0008\u001e\u0010\r\u00a8\u0006\u001f"
    }
    d2 = {
        "Lcom/google/firebase/sessions/f;",
        "",
        "Lcom/google/firebase/sessions/e;",
        "performance",
        "crashlytics",
        "",
        "sessionSamplingRate",
        "<init>",
        "(Lcom/google/firebase/sessions/e;Lcom/google/firebase/sessions/e;D)V",
        "a",
        "()Lcom/google/firebase/sessions/e;",
        "b",
        "c",
        "()D",
        "d",
        "(Lcom/google/firebase/sessions/e;Lcom/google/firebase/sessions/e;D)Lcom/google/firebase/sessions/f;",
        "",
        "toString",
        "()Ljava/lang/String;",
        "",
        "hashCode",
        "()I",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "Lcom/google/firebase/sessions/e;",
        "g",
        "f",
        "D",
        "h",
        "com.google.firebase-firebase-sessions"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final a:Lcom/google/firebase/sessions/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lcom/google/firebase/sessions/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:D


# direct methods
.method public constructor <init>()V
    .locals 7

    .prologue
    .line 1
    const/4 v5, 0x7

    const/4 v6, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const-wide/16 v3, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v6}, Lcom/google/firebase/sessions/f;-><init>(Lcom/google/firebase/sessions/e;Lcom/google/firebase/sessions/e;DILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Lcom/google/firebase/sessions/e;Lcom/google/firebase/sessions/e;D)V
    .locals 1
    .param p1    # Lcom/google/firebase/sessions/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lcom/google/firebase/sessions/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    const-string v0, "performance"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "crashlytics"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/google/firebase/sessions/f;->a:Lcom/google/firebase/sessions/e;

    .line 4
    iput-object p2, p0, Lcom/google/firebase/sessions/f;->b:Lcom/google/firebase/sessions/e;

    .line 5
    iput-wide p3, p0, Lcom/google/firebase/sessions/f;->c:D

    return-void
.end method

.method public synthetic constructor <init>(Lcom/google/firebase/sessions/e;Lcom/google/firebase/sessions/e;DILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .prologue
    and-int/lit8 p6, p5, 0x1

    if-eqz p6, :cond_0

    .line 6
    sget-object p1, Lcom/google/firebase/sessions/e;->COLLECTION_SDK_NOT_INSTALLED:Lcom/google/firebase/sessions/e;

    :cond_0
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_1

    .line 7
    sget-object p2, Lcom/google/firebase/sessions/e;->COLLECTION_SDK_NOT_INSTALLED:Lcom/google/firebase/sessions/e;

    :cond_1
    and-int/lit8 p5, p5, 0x4

    if-eqz p5, :cond_2

    const-wide/high16 p3, 0x3ff0000000000000L    # 1.0

    .line 8
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/google/firebase/sessions/f;-><init>(Lcom/google/firebase/sessions/e;Lcom/google/firebase/sessions/e;D)V

    return-void
.end method

.method public static synthetic e(Lcom/google/firebase/sessions/f;Lcom/google/firebase/sessions/e;Lcom/google/firebase/sessions/e;DILjava/lang/Object;)Lcom/google/firebase/sessions/f;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p6, p5, 0x1

    .line 3
    if-eqz p6, :cond_0

    .line 5
    iget-object p1, p0, Lcom/google/firebase/sessions/f;->a:Lcom/google/firebase/sessions/e;

    .line 7
    :cond_0
    and-int/lit8 p6, p5, 0x2

    .line 9
    if-eqz p6, :cond_1

    .line 11
    iget-object p2, p0, Lcom/google/firebase/sessions/f;->b:Lcom/google/firebase/sessions/e;

    .line 13
    :cond_1
    and-int/lit8 p5, p5, 0x4

    .line 15
    if-eqz p5, :cond_2

    .line 17
    iget-wide p3, p0, Lcom/google/firebase/sessions/f;->c:D

    .line 19
    :cond_2
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/google/firebase/sessions/f;->d(Lcom/google/firebase/sessions/e;Lcom/google/firebase/sessions/e;D)Lcom/google/firebase/sessions/f;

    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method


# virtual methods
.method public final a()Lcom/google/firebase/sessions/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/sessions/f;->a:Lcom/google/firebase/sessions/e;

    .line 3
    return-object v0
.end method

.method public final b()Lcom/google/firebase/sessions/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/sessions/f;->b:Lcom/google/firebase/sessions/e;

    .line 3
    return-object v0
.end method

.method public final c()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/firebase/sessions/f;->c:D

    .line 3
    return-wide v0
.end method

.method public final d(Lcom/google/firebase/sessions/e;Lcom/google/firebase/sessions/e;D)Lcom/google/firebase/sessions/f;
    .locals 1
    .param p1    # Lcom/google/firebase/sessions/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lcom/google/firebase/sessions/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "performance"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "crashlytics"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    new-instance v0, Lcom/google/firebase/sessions/f;

    .line 13
    invoke-direct {v0, p1, p2, p3, p4}, Lcom/google/firebase/sessions/f;-><init>(Lcom/google/firebase/sessions/e;Lcom/google/firebase/sessions/e;D)V

    .line 16
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    if-ne p0, p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    instance-of v1, p1, Lcom/google/firebase/sessions/f;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/google/firebase/sessions/f;

    .line 13
    iget-object v1, p0, Lcom/google/firebase/sessions/f;->a:Lcom/google/firebase/sessions/e;

    .line 15
    iget-object v3, p1, Lcom/google/firebase/sessions/f;->a:Lcom/google/firebase/sessions/e;

    .line 17
    if-eq v1, v3, :cond_2

    .line 19
    return v2

    .line 20
    :cond_2
    iget-object v1, p0, Lcom/google/firebase/sessions/f;->b:Lcom/google/firebase/sessions/e;

    .line 22
    iget-object v3, p1, Lcom/google/firebase/sessions/f;->b:Lcom/google/firebase/sessions/e;

    .line 24
    if-eq v1, v3, :cond_3

    .line 26
    return v2

    .line 27
    :cond_3
    iget-wide v3, p0, Lcom/google/firebase/sessions/f;->c:D

    .line 29
    iget-wide v5, p1, Lcom/google/firebase/sessions/f;->c:D

    .line 31
    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    .line 34
    move-result p1

    .line 35
    if-eqz p1, :cond_4

    .line 37
    return v2

    .line 38
    :cond_4
    return v0
.end method

.method public final f()Lcom/google/firebase/sessions/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/sessions/f;->b:Lcom/google/firebase/sessions/e;

    .line 3
    return-object v0
.end method

.method public final g()Lcom/google/firebase/sessions/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/sessions/f;->a:Lcom/google/firebase/sessions/e;

    .line 3
    return-object v0
.end method

.method public final h()D
    .locals 2

    .prologue
    .line 1
    iget-wide v0, p0, Lcom/google/firebase/sessions/f;->c:D

    .line 3
    return-wide v0
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/sessions/f;->a:Lcom/google/firebase/sessions/e;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 9
    iget-object v1, p0, Lcom/google/firebase/sessions/f;->b:Lcom/google/firebase/sessions/e;

    .line 11
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    .line 14
    move-result v1

    .line 15
    add-int/2addr v1, v0

    .line 16
    mul-int/lit8 v1, v1, 0x1f

    .line 18
    iget-wide v2, p0, Lcom/google/firebase/sessions/f;->c:D

    .line 20
    invoke-static {v2, v3}, Ljava/lang/Double;->hashCode(D)I

    .line 23
    move-result v0

    .line 24
    add-int/2addr v0, v1

    .line 25
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "DataCollectionStatus(performance="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Lcom/google/firebase/sessions/f;->a:Lcom/google/firebase/sessions/e;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", crashlytics="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-object v1, p0, Lcom/google/firebase/sessions/f;->b:Lcom/google/firebase/sessions/e;

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    const-string v1, ", sessionSamplingRate="

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    iget-wide v1, p0, Lcom/google/firebase/sessions/f;->c:D

    .line 30
    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    .line 33
    const/16 v1, 0x29

    .line 35
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 38
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 41
    move-result-object v0

    .line 42
    return-object v0
.end method
