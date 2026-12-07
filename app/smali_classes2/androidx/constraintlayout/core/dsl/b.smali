.class public abstract Landroidx/constraintlayout/core/dsl/b;
.super Landroidx/constraintlayout/core/dsl/h;
.source "Chain.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/constraintlayout/core/dsl/b$b;,
        Landroidx/constraintlayout/core/dsl/b$a;
    }
.end annotation


# static fields
.field protected static final i:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroidx/constraintlayout/core/dsl/b$b;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private g:Landroidx/constraintlayout/core/dsl/b$b;

.field protected h:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/constraintlayout/core/dsl/t;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Ljava/util/HashMap;

    .line 3
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 6
    sput-object v0, Landroidx/constraintlayout/core/dsl/b;->i:Ljava/util/Map;

    .line 8
    sget-object v1, Landroidx/constraintlayout/core/dsl/b$b;->SPREAD:Landroidx/constraintlayout/core/dsl/b$b;

    .line 10
    const-string v2, "\'spread\'"

    .line 12
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    sget-object v1, Landroidx/constraintlayout/core/dsl/b$b;->SPREAD_INSIDE:Landroidx/constraintlayout/core/dsl/b$b;

    .line 17
    const-string v2, "\'spread_inside\'"

    .line 19
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    sget-object v1, Landroidx/constraintlayout/core/dsl/b$b;->PACKED:Landroidx/constraintlayout/core/dsl/b$b;

    .line 24
    const-string v2, "\'packed\'"

    .line 26
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    return-void
.end method

.method public constructor <init>(Ljava/lang/String;)V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/constraintlayout/core/dsl/h$a;

    .line 3
    const-string v1, ""

    .line 5
    invoke-direct {v0, v1}, Landroidx/constraintlayout/core/dsl/h$a;-><init>(Ljava/lang/String;)V

    .line 8
    invoke-direct {p0, p1, v0}, Landroidx/constraintlayout/core/dsl/h;-><init>(Ljava/lang/String;Landroidx/constraintlayout/core/dsl/h$a;)V

    .line 11
    const/4 p1, 0x0

    .line 12
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/b;->g:Landroidx/constraintlayout/core/dsl/b$b;

    .line 14
    new-instance p1, Ljava/util/ArrayList;

    .line 16
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 19
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/b;->h:Ljava/util/ArrayList;

    .line 21
    return-void
.end method


# virtual methods
.method public g(Landroidx/constraintlayout/core/dsl/t;)Landroidx/constraintlayout/core/dsl/b;
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/b;->h:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    iget-object p1, p0, Landroidx/constraintlayout/core/dsl/h;->d:Ljava/util/Map;

    .line 8
    const-string v0, "contains"

    .line 10
    invoke-virtual {p0}, Landroidx/constraintlayout/core/dsl/b;->j()Ljava/lang/String;

    .line 13
    move-result-object v1

    .line 14
    invoke-interface {p1, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    return-object p0
.end method

.method public h(Ljava/lang/String;)Landroidx/constraintlayout/core/dsl/b;
    .locals 0

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/constraintlayout/core/dsl/t;->g(Ljava/lang/String;)Landroidx/constraintlayout/core/dsl/t;

    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, Landroidx/constraintlayout/core/dsl/b;->g(Landroidx/constraintlayout/core/dsl/t;)Landroidx/constraintlayout/core/dsl/b;

    .line 8
    move-result-object p1

    .line 9
    return-object p1
.end method

.method public i()Landroidx/constraintlayout/core/dsl/b$b;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/b;->g:Landroidx/constraintlayout/core/dsl/b$b;

    .line 3
    return-object v0
.end method

.method public j()Ljava/lang/String;
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/b;->h:Ljava/util/ArrayList;

    .line 3
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    const-string v0, ""

    .line 11
    return-object v0

    .line 12
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    .line 14
    const-string v1, "["

    .line 16
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 19
    iget-object v1, p0, Landroidx/constraintlayout/core/dsl/b;->h:Ljava/util/ArrayList;

    .line 21
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 24
    move-result v2

    .line 25
    const/4 v3, 0x0

    .line 26
    :goto_0
    if-ge v3, v2, :cond_1

    .line 28
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    .line 31
    move-result-object v4

    .line 32
    add-int/lit8 v3, v3, 0x1

    .line 34
    check-cast v4, Landroidx/constraintlayout/core/dsl/t;

    .line 36
    invoke-virtual {v4}, Landroidx/constraintlayout/core/dsl/t;->toString()Ljava/lang/String;

    .line 39
    move-result-object v4

    .line 40
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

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

.method public k(Landroidx/constraintlayout/core/dsl/b$b;)V
    .locals 2

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/constraintlayout/core/dsl/b;->g:Landroidx/constraintlayout/core/dsl/b$b;

    .line 3
    iget-object v0, p0, Landroidx/constraintlayout/core/dsl/h;->d:Ljava/util/Map;

    .line 5
    sget-object v1, Landroidx/constraintlayout/core/dsl/b;->i:Ljava/util/Map;

    .line 7
    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 10
    move-result-object p1

    .line 11
    check-cast p1, Ljava/lang/String;

    .line 13
    const-string v1, "style"

    .line 15
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    return-void
.end method
