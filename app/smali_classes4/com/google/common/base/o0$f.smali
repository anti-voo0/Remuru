.class public final Lcom/google/common/base/o0$f;
.super Ljava/lang/Object;
.source "Splitter.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/google/common/base/o0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "f"
.end annotation


# static fields
.field private static final c:Ljava/lang/String;


# instance fields
.field private final a:Lcom/google/common/base/o0;

.field private final b:Lcom/google/common/base/o0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "Chunk [%s] is not a valid entry"

    sput-object v0, Lcom/google/common/base/o0$f;->c:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>(Lcom/google/common/base/o0;Lcom/google/common/base/o0;)V
    .locals 0
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "outerSplitter",
            "entrySplitter"
        }
    .end annotation

    .prologue
    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/google/common/base/o0$f;->a:Lcom/google/common/base/o0;

    .line 4
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 5
    iput-object p2, p0, Lcom/google/common/base/o0$f;->b:Lcom/google/common/base/o0;

    return-void
.end method

.method synthetic constructor <init>(Lcom/google/common/base/o0;Lcom/google/common/base/o0;Lcom/google/common/base/o0$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Lcom/google/common/base/o0$f;-><init>(Lcom/google/common/base/o0;Lcom/google/common/base/o0;)V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/CharSequence;)Ljava/util/Map;
    .locals 7
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "sequence"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/CharSequence;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Ljava/util/LinkedHashMap;

    .line 3
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    .line 6
    iget-object v1, p0, Lcom/google/common/base/o0$f;->a:Lcom/google/common/base/o0;

    .line 8
    invoke-virtual {v1, p1}, Lcom/google/common/base/o0;->n(Ljava/lang/CharSequence;)Ljava/lang/Iterable;

    .line 11
    move-result-object p1

    .line 12
    check-cast p1, Lcom/google/common/base/o0$e;

    .line 14
    invoke-virtual {p1}, Lcom/google/common/base/o0$e;->iterator()Ljava/util/Iterator;

    .line 17
    move-result-object p1

    .line 18
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 24
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 27
    move-result-object v1

    .line 28
    check-cast v1, Ljava/lang/String;

    .line 30
    iget-object v2, p0, Lcom/google/common/base/o0$f;->b:Lcom/google/common/base/o0;

    .line 32
    invoke-static {v2, v1}, Lcom/google/common/base/o0;->a(Lcom/google/common/base/o0;Ljava/lang/CharSequence;)Ljava/util/Iterator;

    .line 35
    move-result-object v2

    .line 36
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 39
    move-result v3

    .line 40
    const-string v4, "Chunk [%s] is not a valid entry"

    .line 42
    invoke-static {v3, v4, v1}, Lcom/google/common/base/j0;->u(ZLjava/lang/String;Ljava/lang/Object;)V

    .line 45
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 48
    move-result-object v3

    .line 49
    check-cast v3, Ljava/lang/String;

    .line 51
    invoke-interface {v0, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    .line 54
    move-result v5

    .line 55
    xor-int/lit8 v5, v5, 0x1

    .line 57
    const-string v6, "Duplicate key [%s] found."

    .line 59
    invoke-static {v5, v6, v3}, Lcom/google/common/base/j0;->u(ZLjava/lang/String;Ljava/lang/Object;)V

    .line 62
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 65
    move-result v5

    .line 66
    invoke-static {v5, v4, v1}, Lcom/google/common/base/j0;->u(ZLjava/lang/String;Ljava/lang/Object;)V

    .line 69
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 72
    move-result-object v5

    .line 73
    check-cast v5, Ljava/lang/String;

    .line 75
    invoke-interface {v0, v3, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 78
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    .line 81
    move-result v2

    .line 82
    xor-int/lit8 v2, v2, 0x1

    .line 84
    invoke-static {v2, v4, v1}, Lcom/google/common/base/j0;->u(ZLjava/lang/String;Ljava/lang/Object;)V

    .line 87
    goto :goto_0

    .line 88
    :cond_0
    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    .line 91
    move-result-object p1

    .line 92
    return-object p1
.end method
