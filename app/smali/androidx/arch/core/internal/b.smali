.class public Landroidx/arch/core/internal/b;
.super Ljava/lang/Object;
.source "SafeIterableMap.java"

# interfaces
.implements Ljava/lang/Iterable;


# annotations
.annotation build Landroidx/annotation/c1;
    value = {
        .enum Landroidx/annotation/c1$a;->LIBRARY_GROUP_PREFIX:Landroidx/annotation/c1$a;
    }
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/arch/core/internal/b$c;,
        Landroidx/arch/core/internal/b$f;,
        Landroidx/arch/core/internal/b$a;,
        Landroidx/arch/core/internal/b$b;,
        Landroidx/arch/core/internal/b$d;,
        Landroidx/arch/core/internal/b$e;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<K:",
        "Ljava/lang/Object;",
        "V:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Ljava/lang/Iterable<",
        "Ljava/util/Map$Entry<",
        "TK;TV;>;>;"
    }
.end annotation


# instance fields
.field a:Landroidx/arch/core/internal/b$c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/arch/core/internal/b$c<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field private b:Landroidx/arch/core/internal/b$c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/arch/core/internal/b$c<",
            "TK;TV;>;"
        }
    .end annotation
.end field

.field private final c:Ljava/util/WeakHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/WeakHashMap<",
            "Landroidx/arch/core/internal/b$f<",
            "TK;TV;>;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private d:I


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Ljava/util/WeakHashMap;

    .line 6
    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    .line 9
    iput-object v0, p0, Landroidx/arch/core/internal/b;->c:Ljava/util/WeakHashMap;

    .line 11
    const/4 v0, 0x0

    .line 12
    iput v0, p0, Landroidx/arch/core/internal/b;->d:I

    .line 14
    return-void
.end method


# virtual methods
.method public b()Ljava/util/Map$Entry;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map$Entry<",
            "TK;TV;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/arch/core/internal/b;->a:Landroidx/arch/core/internal/b$c;

    .line 3
    return-object v0
.end method

.method protected c(Ljava/lang/Object;)Landroidx/arch/core/internal/b$c;
    .locals 2
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;)",
            "Landroidx/arch/core/internal/b$c<",
            "TK;TV;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/arch/core/internal/b;->a:Landroidx/arch/core/internal/b$c;

    .line 3
    :goto_0
    if-eqz v0, :cond_1

    .line 5
    iget-object v1, v0, Landroidx/arch/core/internal/b$c;->a:Ljava/lang/Object;

    .line 7
    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    goto :goto_1

    .line 14
    :cond_0
    iget-object v0, v0, Landroidx/arch/core/internal/b$c;->c:Landroidx/arch/core/internal/b$c;

    .line 16
    goto :goto_0

    .line 17
    :cond_1
    :goto_1
    return-object v0
.end method

.method public descendingIterator()Ljava/util/Iterator;
    .locals 3
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Ljava/util/Map$Entry<",
            "TK;TV;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/arch/core/internal/b$b;

    .line 3
    iget-object v1, p0, Landroidx/arch/core/internal/b;->b:Landroidx/arch/core/internal/b$c;

    .line 5
    iget-object v2, p0, Landroidx/arch/core/internal/b;->a:Landroidx/arch/core/internal/b$c;

    .line 7
    invoke-direct {v0, v1, v2}, Landroidx/arch/core/internal/b$e;-><init>(Landroidx/arch/core/internal/b$c;Landroidx/arch/core/internal/b$c;)V

    .line 10
    iget-object v1, p0, Landroidx/arch/core/internal/b;->c:Ljava/util/WeakHashMap;

    .line 12
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 14
    invoke-virtual {v1, v0, v2}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    return-object v0
.end method

.method public e()Landroidx/arch/core/internal/b$d;
    .locals 3
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/arch/core/internal/b<",
            "TK;TV;>.d;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/arch/core/internal/b$d;

    .line 3
    invoke-direct {v0, p0}, Landroidx/arch/core/internal/b$d;-><init>(Landroidx/arch/core/internal/b;)V

    .line 6
    iget-object v1, p0, Landroidx/arch/core/internal/b;->c:Ljava/util/WeakHashMap;

    .line 8
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 10
    invoke-virtual {v1, v0, v2}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    .prologue
    .line 1
    if-ne p1, p0, :cond_0

    .line 3
    goto :goto_0

    .line 4
    :cond_0
    instance-of v0, p1, Landroidx/arch/core/internal/b;

    .line 6
    if-nez v0, :cond_1

    .line 8
    goto :goto_1

    .line 9
    :cond_1
    check-cast p1, Landroidx/arch/core/internal/b;

    .line 11
    invoke-virtual {p0}, Landroidx/arch/core/internal/b;->size()I

    .line 14
    move-result v0

    .line 15
    invoke-virtual {p1}, Landroidx/arch/core/internal/b;->size()I

    .line 18
    move-result v1

    .line 19
    if-eq v0, v1, :cond_2

    .line 21
    goto :goto_1

    .line 22
    :cond_2
    invoke-virtual {p0}, Landroidx/arch/core/internal/b;->iterator()Ljava/util/Iterator;

    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {p1}, Landroidx/arch/core/internal/b;->iterator()Ljava/util/Iterator;

    .line 29
    move-result-object p1

    .line 30
    :cond_3
    move-object v1, v0

    .line 31
    check-cast v1, Landroidx/arch/core/internal/b$e;

    .line 33
    invoke-virtual {v1}, Landroidx/arch/core/internal/b$e;->hasNext()Z

    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_5

    .line 39
    move-object v2, p1

    .line 40
    check-cast v2, Landroidx/arch/core/internal/b$e;

    .line 42
    invoke-virtual {v2}, Landroidx/arch/core/internal/b$e;->hasNext()Z

    .line 45
    move-result v3

    .line 46
    if-eqz v3, :cond_5

    .line 48
    invoke-virtual {v1}, Landroidx/arch/core/internal/b$e;->d()Ljava/util/Map$Entry;

    .line 51
    move-result-object v1

    .line 52
    invoke-virtual {v2}, Landroidx/arch/core/internal/b$e;->d()Ljava/util/Map$Entry;

    .line 55
    move-result-object v2

    .line 56
    if-nez v1, :cond_4

    .line 58
    if-nez v2, :cond_6

    .line 60
    :cond_4
    if-eqz v1, :cond_3

    .line 62
    invoke-interface {v1, v2}, Ljava/util/Map$Entry;->equals(Ljava/lang/Object;)Z

    .line 65
    move-result v1

    .line 66
    if-nez v1, :cond_3

    .line 68
    goto :goto_1

    .line 69
    :cond_5
    invoke-virtual {v1}, Landroidx/arch/core/internal/b$e;->hasNext()Z

    .line 72
    move-result v0

    .line 73
    if-nez v0, :cond_6

    .line 75
    check-cast p1, Landroidx/arch/core/internal/b$e;

    .line 77
    invoke-virtual {p1}, Landroidx/arch/core/internal/b$e;->hasNext()Z

    .line 80
    move-result p1

    .line 81
    if-nez p1, :cond_6

    .line 83
    :goto_0
    const/4 p1, 0x1

    .line 84
    return p1

    .line 85
    :cond_6
    :goto_1
    const/4 p1, 0x0

    .line 86
    return p1
.end method

.method public f()Ljava/util/Map$Entry;
    .locals 1
    .annotation build Landroidx/annotation/q0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map$Entry<",
            "TK;TV;>;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/arch/core/internal/b;->b:Landroidx/arch/core/internal/b$c;

    .line 3
    return-object v0
.end method

.method public hashCode()I
    .locals 4

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/arch/core/internal/b;->iterator()Ljava/util/Iterator;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    :goto_0
    move-object v2, v0

    .line 7
    check-cast v2, Landroidx/arch/core/internal/b$e;

    .line 9
    invoke-virtual {v2}, Landroidx/arch/core/internal/b$e;->hasNext()Z

    .line 12
    move-result v3

    .line 13
    if-eqz v3, :cond_0

    .line 15
    invoke-virtual {v2}, Landroidx/arch/core/internal/b$e;->d()Ljava/util/Map$Entry;

    .line 18
    move-result-object v2

    .line 19
    invoke-interface {v2}, Ljava/util/Map$Entry;->hashCode()I

    .line 22
    move-result v2

    .line 23
    add-int/2addr v1, v2

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    return v1
.end method

.method i(Ljava/lang/Object;Ljava/lang/Object;)Landroidx/arch/core/internal/b$c;
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;)",
            "Landroidx/arch/core/internal/b$c<",
            "TK;TV;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/arch/core/internal/b$c;

    .line 3
    invoke-direct {v0, p1, p2}, Landroidx/arch/core/internal/b$c;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 6
    iget p1, p0, Landroidx/arch/core/internal/b;->d:I

    .line 8
    add-int/lit8 p1, p1, 0x1

    .line 10
    iput p1, p0, Landroidx/arch/core/internal/b;->d:I

    .line 12
    iget-object p1, p0, Landroidx/arch/core/internal/b;->b:Landroidx/arch/core/internal/b$c;

    .line 14
    if-nez p1, :cond_0

    .line 16
    iput-object v0, p0, Landroidx/arch/core/internal/b;->a:Landroidx/arch/core/internal/b$c;

    .line 18
    iput-object v0, p0, Landroidx/arch/core/internal/b;->b:Landroidx/arch/core/internal/b$c;

    .line 20
    return-object v0

    .line 21
    :cond_0
    iput-object v0, p1, Landroidx/arch/core/internal/b$c;->c:Landroidx/arch/core/internal/b$c;

    .line 23
    iput-object p1, v0, Landroidx/arch/core/internal/b$c;->d:Landroidx/arch/core/internal/b$c;

    .line 25
    iput-object v0, p0, Landroidx/arch/core/internal/b;->b:Landroidx/arch/core/internal/b$c;

    .line 27
    return-object v0
.end method

.method public iterator()Ljava/util/Iterator;
    .locals 3
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Iterator<",
            "Ljava/util/Map$Entry<",
            "TK;TV;>;>;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/arch/core/internal/b$a;

    .line 3
    iget-object v1, p0, Landroidx/arch/core/internal/b;->a:Landroidx/arch/core/internal/b$c;

    .line 5
    iget-object v2, p0, Landroidx/arch/core/internal/b;->b:Landroidx/arch/core/internal/b$c;

    .line 7
    invoke-direct {v0, v1, v2}, Landroidx/arch/core/internal/b$e;-><init>(Landroidx/arch/core/internal/b$c;Landroidx/arch/core/internal/b$c;)V

    .line 10
    iget-object v1, p0, Landroidx/arch/core/internal/b;->c:Ljava/util/WeakHashMap;

    .line 12
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 14
    invoke-virtual {v1, v0, v2}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    return-object v0
.end method

.method public j(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;TV;)TV;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/arch/core/internal/b;->c(Ljava/lang/Object;)Landroidx/arch/core/internal/b$c;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    iget-object p1, v0, Landroidx/arch/core/internal/b$c;->b:Ljava/lang/Object;

    .line 9
    return-object p1

    .line 10
    :cond_0
    invoke-virtual {p0, p1, p2}, Landroidx/arch/core/internal/b;->i(Ljava/lang/Object;Ljava/lang/Object;)Landroidx/arch/core/internal/b$c;

    .line 13
    const/4 p1, 0x0

    .line 14
    return-object p1
.end method

.method public l(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3
    .param p1    # Ljava/lang/Object;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TK;)TV;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/arch/core/internal/b;->c(Ljava/lang/Object;)Landroidx/arch/core/internal/b$c;

    .line 4
    move-result-object p1

    .line 5
    const/4 v0, 0x0

    .line 6
    if-nez p1, :cond_0

    .line 8
    return-object v0

    .line 9
    :cond_0
    iget v1, p0, Landroidx/arch/core/internal/b;->d:I

    .line 11
    add-int/lit8 v1, v1, -0x1

    .line 13
    iput v1, p0, Landroidx/arch/core/internal/b;->d:I

    .line 15
    iget-object v1, p0, Landroidx/arch/core/internal/b;->c:Ljava/util/WeakHashMap;

    .line 17
    invoke-virtual {v1}, Ljava/util/WeakHashMap;->isEmpty()Z

    .line 20
    move-result v1

    .line 21
    if-nez v1, :cond_1

    .line 23
    iget-object v1, p0, Landroidx/arch/core/internal/b;->c:Ljava/util/WeakHashMap;

    .line 25
    invoke-virtual {v1}, Ljava/util/WeakHashMap;->keySet()Ljava/util/Set;

    .line 28
    move-result-object v1

    .line 29
    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 32
    move-result-object v1

    .line 33
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    .line 36
    move-result v2

    .line 37
    if-eqz v2, :cond_1

    .line 39
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 42
    move-result-object v2

    .line 43
    check-cast v2, Landroidx/arch/core/internal/b$f;

    .line 45
    invoke-virtual {v2, p1}, Landroidx/arch/core/internal/b$f;->a(Landroidx/arch/core/internal/b$c;)V

    .line 48
    goto :goto_0

    .line 49
    :cond_1
    iget-object v1, p1, Landroidx/arch/core/internal/b$c;->d:Landroidx/arch/core/internal/b$c;

    .line 51
    if-eqz v1, :cond_2

    .line 53
    iget-object v2, p1, Landroidx/arch/core/internal/b$c;->c:Landroidx/arch/core/internal/b$c;

    .line 55
    iput-object v2, v1, Landroidx/arch/core/internal/b$c;->c:Landroidx/arch/core/internal/b$c;

    .line 57
    goto :goto_1

    .line 58
    :cond_2
    iget-object v2, p1, Landroidx/arch/core/internal/b$c;->c:Landroidx/arch/core/internal/b$c;

    .line 60
    iput-object v2, p0, Landroidx/arch/core/internal/b;->a:Landroidx/arch/core/internal/b$c;

    .line 62
    :goto_1
    iget-object v2, p1, Landroidx/arch/core/internal/b$c;->c:Landroidx/arch/core/internal/b$c;

    .line 64
    if-eqz v2, :cond_3

    .line 66
    iput-object v1, v2, Landroidx/arch/core/internal/b$c;->d:Landroidx/arch/core/internal/b$c;

    .line 68
    goto :goto_2

    .line 69
    :cond_3
    iput-object v1, p0, Landroidx/arch/core/internal/b;->b:Landroidx/arch/core/internal/b$c;

    .line 71
    :goto_2
    iput-object v0, p1, Landroidx/arch/core/internal/b$c;->c:Landroidx/arch/core/internal/b$c;

    .line 73
    iput-object v0, p1, Landroidx/arch/core/internal/b$c;->d:Landroidx/arch/core/internal/b$c;

    .line 75
    iget-object p1, p1, Landroidx/arch/core/internal/b$c;->b:Ljava/lang/Object;

    .line 77
    return-object p1
.end method

.method public size()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/arch/core/internal/b;->d:I

    .line 3
    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .prologue
    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 3
    const-string v1, "["

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-virtual {p0}, Landroidx/arch/core/internal/b;->iterator()Ljava/util/Iterator;

    .line 11
    move-result-object v1

    .line 12
    :cond_0
    :goto_0
    move-object v2, v1

    .line 13
    check-cast v2, Landroidx/arch/core/internal/b$e;

    .line 15
    invoke-virtual {v2}, Landroidx/arch/core/internal/b$e;->hasNext()Z

    .line 18
    move-result v3

    .line 19
    if-eqz v3, :cond_1

    .line 21
    invoke-virtual {v2}, Landroidx/arch/core/internal/b$e;->d()Ljava/util/Map$Entry;

    .line 24
    move-result-object v3

    .line 25
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 32
    invoke-virtual {v2}, Landroidx/arch/core/internal/b$e;->hasNext()Z

    .line 35
    move-result v2

    .line 36
    if-eqz v2, :cond_0

    .line 38
    const-string v2, ", "

    .line 40
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 43
    goto :goto_0

    .line 44
    :cond_1
    const-string v1, "]"

    .line 46
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 52
    move-result-object v0

    .line 53
    return-object v0
.end method
