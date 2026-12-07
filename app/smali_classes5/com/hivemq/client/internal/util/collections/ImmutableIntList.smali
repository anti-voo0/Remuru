.class public interface abstract Lcom/hivemq/client/internal/util/collections/ImmutableIntList;
.super Ljava/lang/Object;
.source "ImmutableIntList.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;
    }
.end annotation


# direct methods
.method public static builder()Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;
    .locals 2
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;-><init>(Lcom/hivemq/client/internal/util/collections/ImmutableIntList$1;)V

    return-object v0
.end method

.method public static builder(I)Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;
    .locals 2
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/hivemq/client/internal/util/collections/ImmutableIntList$Builder;-><init>(ILcom/hivemq/client/internal/util/collections/ImmutableIntList$1;)V

    return-object v0
.end method

.method public static copyOf([I)Lcom/hivemq/client/internal/util/collections/ImmutableIntList;
    .locals 2
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    const-string v0, "Int array"

    .line 3
    invoke-static {p0, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    array-length v0, p0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    const/4 v1, 0x1

    .line 10
    if-eq v0, v1, :cond_0

    .line 12
    new-instance v0, Lcom/hivemq/client/internal/util/collections/ImmutableIntArray;

    .line 14
    invoke-static {p0}, Lcom/hivemq/client/internal/util/collections/a;->a(Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    move-result-object p0

    .line 18
    check-cast p0, [I

    .line 20
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/util/collections/ImmutableIntArray;-><init>([I)V

    .line 23
    return-object v0

    .line 24
    :cond_0
    new-instance v0, Lcom/hivemq/client/internal/util/collections/ImmutableIntElement;

    .line 26
    const/4 v1, 0x0

    .line 27
    aget p0, p0, v1

    .line 29
    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/util/collections/ImmutableIntElement;-><init>(I)V

    .line 32
    return-object v0

    .line 33
    :cond_1
    sget-object p0, Lcom/hivemq/client/internal/util/collections/ImmutableEmptyIntList;->INSTANCE:Lcom/hivemq/client/internal/util/collections/ImmutableEmptyIntList;

    .line 35
    return-object p0
.end method

.method public static of()Lcom/hivemq/client/internal/util/collections/ImmutableIntList;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Lcom/hivemq/client/internal/util/collections/ImmutableEmptyIntList;->INSTANCE:Lcom/hivemq/client/internal/util/collections/ImmutableEmptyIntList;

    return-object v0
.end method

.method public static of(I)Lcom/hivemq/client/internal/util/collections/ImmutableIntList;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 2
    new-instance v0, Lcom/hivemq/client/internal/util/collections/ImmutableIntElement;

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/util/collections/ImmutableIntElement;-><init>(I)V

    return-object v0
.end method

.method public static of(II)Lcom/hivemq/client/internal/util/collections/ImmutableIntList;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 3
    new-instance v0, Lcom/hivemq/client/internal/util/collections/ImmutableIntArray;

    filled-new-array {p0, p1}, [I

    move-result-object p0

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/util/collections/ImmutableIntArray;-><init>([I)V

    return-object v0
.end method

.method public static of(III)Lcom/hivemq/client/internal/util/collections/ImmutableIntList;
    .locals 1
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 4
    new-instance v0, Lcom/hivemq/client/internal/util/collections/ImmutableIntArray;

    filled-new-array {p0, p1, p2}, [I

    move-result-object p0

    invoke-direct {v0, p0}, Lcom/hivemq/client/internal/util/collections/ImmutableIntArray;-><init>([I)V

    return-object v0
.end method

.method public static varargs of(III[I)Lcom/hivemq/client/internal/util/collections/ImmutableIntList;
    .locals 3
    .param p3    # [I
        .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lcom/hivemq/client/internal/shaded/org/jetbrains/annotations/NotNull;
    .end annotation

    .prologue
    .line 5
    const-string v0, "Int array"

    invoke-static {p3, v0}, Lcom/hivemq/client/internal/util/Checks;->notNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 6
    array-length v0, p3

    const/4 v1, 0x3

    add-int/2addr v0, v1

    new-array v0, v0, [I

    const/4 v2, 0x0

    .line 7
    aput p0, v0, v2

    .line 8
    aput p1, v0, v2

    .line 9
    aput p2, v0, v2

    .line 10
    array-length p0, p3

    invoke-static {p3, v2, v0, v1, p0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    .line 11
    new-instance p0, Lcom/hivemq/client/internal/util/collections/ImmutableIntArray;

    invoke-direct {p0, v0}, Lcom/hivemq/client/internal/util/collections/ImmutableIntArray;-><init>([I)V

    return-object p0
.end method


# virtual methods
.method public abstract get(I)I
.end method

.method public isEmpty()Z
    .locals 1

    .prologue
    .line 1
    invoke-interface {p0}, Lcom/hivemq/client/internal/util/collections/ImmutableIntList;->size()I

    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public abstract size()I
.end method
