.class final Lkotlinx/serialization/internal/b1;
.super Ljava/lang/Object;
.source "Caching.kt"

# interfaces
.implements Lkotlin/reflect/KType;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0004\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\u0004\u0008\u0003\u0010\u0004J\u001a\u0010\u0008\u001a\u00020\u00072\u0008\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0096\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u000f\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011R\u001a\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00130\u00128VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0014\u0010\u0015R\u001a\u0010\u0019\u001a\u0008\u0012\u0004\u0012\u00020\u00170\u00128VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u0018\u0010\u0015R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001a8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001b\u0010\u001cR\u0014\u0010 \u001a\u00020\u00078VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001e\u0010\u001f\u00a8\u0006!"
    }
    d2 = {
        "Lkotlinx/serialization/internal/b1;",
        "Lkotlin/reflect/KType;",
        "origin",
        "<init>",
        "(Lkotlin/reflect/KType;)V",
        "",
        "other",
        "",
        "equals",
        "(Ljava/lang/Object;)Z",
        "",
        "hashCode",
        "()I",
        "",
        "toString",
        "()Ljava/lang/String;",
        "a",
        "Lkotlin/reflect/KType;",
        "",
        "",
        "getAnnotations",
        "()Ljava/util/List;",
        "annotations",
        "Lkotlin/reflect/KTypeProjection;",
        "e",
        "arguments",
        "Lkotlin/reflect/KClassifier;",
        "G",
        "()Lkotlin/reflect/KClassifier;",
        "classifier",
        "B",
        "()Z",
        "isMarkedNullable",
        "kotlinx-serialization-core"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final a:Lkotlin/reflect/KType;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/reflect/KType;)V
    .locals 1
    .param p1    # Lkotlin/reflect/KType;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "origin"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Lkotlinx/serialization/internal/b1;->a:Lkotlin/reflect/KType;

    .line 11
    return-void
.end method


# virtual methods
.method public B()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lkotlinx/serialization/internal/b1;->a:Lkotlin/reflect/KType;

    .line 3
    invoke-interface {v0}, Lkotlin/reflect/KType;->B()Z

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method public G()Lkotlin/reflect/KClassifier;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lkotlinx/serialization/internal/b1;->a:Lkotlin/reflect/KType;

    .line 3
    invoke-interface {v0}, Lkotlin/reflect/KType;->G()Lkotlin/reflect/KClassifier;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public e()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lkotlin/reflect/KTypeProjection;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lkotlinx/serialization/internal/b1;->a:Lkotlin/reflect/KType;

    .line 3
    invoke-interface {v0}, Lkotlin/reflect/KType;->e()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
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
    const/4 v0, 0x0

    .line 2
    if-nez p1, :cond_0

    .line 4
    return v0

    .line 5
    :cond_0
    iget-object v1, p0, Lkotlinx/serialization/internal/b1;->a:Lkotlin/reflect/KType;

    .line 7
    instance-of v2, p1, Lkotlinx/serialization/internal/b1;

    .line 9
    const/4 v3, 0x0

    .line 10
    if-eqz v2, :cond_1

    .line 12
    move-object v2, p1

    .line 13
    check-cast v2, Lkotlinx/serialization/internal/b1;

    .line 15
    goto :goto_0

    .line 16
    :cond_1
    move-object v2, v3

    .line 17
    :goto_0
    if-eqz v2, :cond_2

    .line 19
    iget-object v2, v2, Lkotlinx/serialization/internal/b1;->a:Lkotlin/reflect/KType;

    .line 21
    goto :goto_1

    .line 22
    :cond_2
    move-object v2, v3

    .line 23
    :goto_1
    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    move-result v1

    .line 27
    if-nez v1, :cond_3

    .line 29
    return v0

    .line 30
    :cond_3
    iget-object v1, p0, Lkotlinx/serialization/internal/b1;->a:Lkotlin/reflect/KType;

    .line 32
    invoke-interface {v1}, Lkotlin/reflect/KType;->G()Lkotlin/reflect/KClassifier;

    .line 35
    move-result-object v1

    .line 36
    instance-of v2, v1, Lkotlin/reflect/KClass;

    .line 38
    if-eqz v2, :cond_7

    .line 40
    instance-of v2, p1, Lkotlin/reflect/KType;

    .line 42
    if-eqz v2, :cond_4

    .line 44
    check-cast p1, Lkotlin/reflect/KType;

    .line 46
    goto :goto_2

    .line 47
    :cond_4
    move-object p1, v3

    .line 48
    :goto_2
    if-eqz p1, :cond_5

    .line 50
    invoke-interface {p1}, Lkotlin/reflect/KType;->G()Lkotlin/reflect/KClassifier;

    .line 53
    move-result-object v3

    .line 54
    :cond_5
    if-eqz v3, :cond_7

    .line 56
    instance-of p1, v3, Lkotlin/reflect/KClass;

    .line 58
    if-nez p1, :cond_6

    .line 60
    goto :goto_3

    .line 61
    :cond_6
    check-cast v1, Lkotlin/reflect/KClass;

    .line 63
    invoke-static {v1}, Lkotlin/jvm/JvmClassMappingKt;->e(Lkotlin/reflect/KClass;)Ljava/lang/Class;

    .line 66
    move-result-object p1

    .line 67
    check-cast v3, Lkotlin/reflect/KClass;

    .line 69
    invoke-static {v3}, Lkotlin/jvm/JvmClassMappingKt;->e(Lkotlin/reflect/KClass;)Ljava/lang/Class;

    .line 72
    move-result-object v0

    .line 73
    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 76
    move-result p1

    .line 77
    return p1

    .line 78
    :cond_7
    :goto_3
    return v0
.end method

.method public getAnnotations()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/annotation/Annotation;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lkotlinx/serialization/internal/b1;->a:Lkotlin/reflect/KType;

    .line 3
    invoke-interface {v0}, Lkotlin/reflect/KAnnotatedElement;->getAnnotations()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public hashCode()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Lkotlinx/serialization/internal/b1;->a:Lkotlin/reflect/KType;

    .line 3
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    .line 6
    move-result v0

    .line 7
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
    const-string v1, "KTypeWrapper: "

    .line 5
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 8
    iget-object v1, p0, Lkotlinx/serialization/internal/b1;->a:Lkotlin/reflect/KType;

    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 13
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 16
    move-result-object v0

    .line 17
    return-object v0
.end method
