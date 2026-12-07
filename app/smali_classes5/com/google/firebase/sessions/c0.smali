.class public final Lcom/google/firebase/sessions/c0;
.super Ljava/lang/Object;
.source "SessionEvent.kt"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\t\u0008\u0081\u0008\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002H\u00c6\u0003\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0010\u0010\u000c\u001a\u00020\u0004H\u00c6\u0003\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006H\u00c6\u0003\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ.\u0010\u0010\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0008\u0008\u0002\u0010\u0005\u001a\u00020\u00042\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006H\u00c6\u0001\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015H\u00d6\u0001\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\u0008\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\u0008\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u001c\u001a\u0004\u0008\u001d\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\u001e\u001a\u0004\u0008\u001f\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010 \u001a\u0004\u0008!\u0010\u000f\u00a8\u0006\""
    }
    d2 = {
        "Lcom/google/firebase/sessions/c0;",
        "",
        "Lcom/google/firebase/sessions/j;",
        "eventType",
        "Lcom/google/firebase/sessions/h0;",
        "sessionData",
        "Lcom/google/firebase/sessions/b;",
        "applicationInfo",
        "<init>",
        "(Lcom/google/firebase/sessions/j;Lcom/google/firebase/sessions/h0;Lcom/google/firebase/sessions/b;)V",
        "a",
        "()Lcom/google/firebase/sessions/j;",
        "b",
        "()Lcom/google/firebase/sessions/h0;",
        "c",
        "()Lcom/google/firebase/sessions/b;",
        "d",
        "(Lcom/google/firebase/sessions/j;Lcom/google/firebase/sessions/h0;Lcom/google/firebase/sessions/b;)Lcom/google/firebase/sessions/c0;",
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
        "Lcom/google/firebase/sessions/j;",
        "g",
        "Lcom/google/firebase/sessions/h0;",
        "h",
        "Lcom/google/firebase/sessions/b;",
        "f",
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

.annotation runtime Lm6/a;
.end annotation


# instance fields
.field private final a:Lcom/google/firebase/sessions/j;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lcom/google/firebase/sessions/h0;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Lcom/google/firebase/sessions/b;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/google/firebase/sessions/j;Lcom/google/firebase/sessions/h0;Lcom/google/firebase/sessions/b;)V
    .locals 1
    .param p1    # Lcom/google/firebase/sessions/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lcom/google/firebase/sessions/h0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lcom/google/firebase/sessions/b;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "eventType"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "sessionData"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "applicationInfo"

    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 19
    iput-object p1, p0, Lcom/google/firebase/sessions/c0;->a:Lcom/google/firebase/sessions/j;

    .line 21
    iput-object p2, p0, Lcom/google/firebase/sessions/c0;->b:Lcom/google/firebase/sessions/h0;

    .line 23
    iput-object p3, p0, Lcom/google/firebase/sessions/c0;->c:Lcom/google/firebase/sessions/b;

    .line 25
    return-void
.end method

.method public static synthetic e(Lcom/google/firebase/sessions/c0;Lcom/google/firebase/sessions/j;Lcom/google/firebase/sessions/h0;Lcom/google/firebase/sessions/b;ILjava/lang/Object;)Lcom/google/firebase/sessions/c0;
    .locals 0

    .prologue
    .line 1
    and-int/lit8 p5, p4, 0x1

    .line 3
    if-eqz p5, :cond_0

    .line 5
    iget-object p1, p0, Lcom/google/firebase/sessions/c0;->a:Lcom/google/firebase/sessions/j;

    .line 7
    :cond_0
    and-int/lit8 p5, p4, 0x2

    .line 9
    if-eqz p5, :cond_1

    .line 11
    iget-object p2, p0, Lcom/google/firebase/sessions/c0;->b:Lcom/google/firebase/sessions/h0;

    .line 13
    :cond_1
    and-int/lit8 p4, p4, 0x4

    .line 15
    if-eqz p4, :cond_2

    .line 17
    iget-object p3, p0, Lcom/google/firebase/sessions/c0;->c:Lcom/google/firebase/sessions/b;

    .line 19
    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Lcom/google/firebase/sessions/c0;->d(Lcom/google/firebase/sessions/j;Lcom/google/firebase/sessions/h0;Lcom/google/firebase/sessions/b;)Lcom/google/firebase/sessions/c0;

    .line 22
    move-result-object p0

    .line 23
    return-object p0
.end method


# virtual methods
.method public final a()Lcom/google/firebase/sessions/j;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/sessions/c0;->a:Lcom/google/firebase/sessions/j;

    .line 3
    return-object v0
.end method

.method public final b()Lcom/google/firebase/sessions/h0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/sessions/c0;->b:Lcom/google/firebase/sessions/h0;

    .line 3
    return-object v0
.end method

.method public final c()Lcom/google/firebase/sessions/b;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/sessions/c0;->c:Lcom/google/firebase/sessions/b;

    .line 3
    return-object v0
.end method

.method public final d(Lcom/google/firebase/sessions/j;Lcom/google/firebase/sessions/h0;Lcom/google/firebase/sessions/b;)Lcom/google/firebase/sessions/c0;
    .locals 1
    .param p1    # Lcom/google/firebase/sessions/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lcom/google/firebase/sessions/h0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lcom/google/firebase/sessions/b;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "eventType"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "sessionData"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const-string v0, "applicationInfo"

    .line 13
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    new-instance v0, Lcom/google/firebase/sessions/c0;

    .line 18
    invoke-direct {v0, p1, p2, p3}, Lcom/google/firebase/sessions/c0;-><init>(Lcom/google/firebase/sessions/j;Lcom/google/firebase/sessions/h0;Lcom/google/firebase/sessions/b;)V

    .line 21
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4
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
    instance-of v1, p1, Lcom/google/firebase/sessions/c0;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-nez v1, :cond_1

    .line 10
    return v2

    .line 11
    :cond_1
    check-cast p1, Lcom/google/firebase/sessions/c0;

    .line 13
    iget-object v1, p0, Lcom/google/firebase/sessions/c0;->a:Lcom/google/firebase/sessions/j;

    .line 15
    iget-object v3, p1, Lcom/google/firebase/sessions/c0;->a:Lcom/google/firebase/sessions/j;

    .line 17
    if-eq v1, v3, :cond_2

    .line 19
    return v2

    .line 20
    :cond_2
    iget-object v1, p0, Lcom/google/firebase/sessions/c0;->b:Lcom/google/firebase/sessions/h0;

    .line 22
    iget-object v3, p1, Lcom/google/firebase/sessions/c0;->b:Lcom/google/firebase/sessions/h0;

    .line 24
    invoke-static {v1, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 27
    move-result v1

    .line 28
    if-nez v1, :cond_3

    .line 30
    return v2

    .line 31
    :cond_3
    iget-object v1, p0, Lcom/google/firebase/sessions/c0;->c:Lcom/google/firebase/sessions/b;

    .line 33
    iget-object p1, p1, Lcom/google/firebase/sessions/c0;->c:Lcom/google/firebase/sessions/b;

    .line 35
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 38
    move-result p1

    .line 39
    if-nez p1, :cond_4

    .line 41
    return v2

    .line 42
    :cond_4
    return v0
.end method

.method public final f()Lcom/google/firebase/sessions/b;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/sessions/c0;->c:Lcom/google/firebase/sessions/b;

    .line 3
    return-object v0
.end method

.method public final g()Lcom/google/firebase/sessions/j;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/sessions/c0;->a:Lcom/google/firebase/sessions/j;

    .line 3
    return-object v0
.end method

.method public final h()Lcom/google/firebase/sessions/h0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/sessions/c0;->b:Lcom/google/firebase/sessions/h0;

    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lcom/google/firebase/sessions/c0;->a:Lcom/google/firebase/sessions/j;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
    mul-int/lit8 v0, v0, 0x1f

    .line 9
    iget-object v1, p0, Lcom/google/firebase/sessions/c0;->b:Lcom/google/firebase/sessions/h0;

    .line 11
    invoke-virtual {v1}, Lcom/google/firebase/sessions/h0;->hashCode()I

    .line 14
    move-result v1

    .line 15
    add-int/2addr v1, v0

    .line 16
    mul-int/lit8 v1, v1, 0x1f

    .line 18
    iget-object v0, p0, Lcom/google/firebase/sessions/c0;->c:Lcom/google/firebase/sessions/b;

    .line 20
    invoke-virtual {v0}, Lcom/google/firebase/sessions/b;->hashCode()I

    .line 23
    move-result v0

    .line 24
    add-int/2addr v0, v1

    .line 25
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "SessionEvent(eventType="

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Lcom/google/firebase/sessions/c0;->a:Lcom/google/firebase/sessions/j;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    const-string v1, ", sessionData="

    .line 15
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 18
    iget-object v1, p0, Lcom/google/firebase/sessions/c0;->b:Lcom/google/firebase/sessions/h0;

    .line 20
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 23
    const-string v1, ", applicationInfo="

    .line 25
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 28
    iget-object v1, p0, Lcom/google/firebase/sessions/c0;->c:Lcom/google/firebase/sessions/b;

    .line 30
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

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
