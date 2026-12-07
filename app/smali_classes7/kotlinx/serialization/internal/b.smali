.class public abstract Lkotlinx/serialization/internal/b;
.super Ljava/lang/Object;
.source "AbstractPolymorphicSerializer.kt"

# interfaces
.implements Lkotlinx/serialization/j;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lkotlinx/serialization/j<",
        "TT;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAbstractPolymorphicSerializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractPolymorphicSerializer.kt\nkotlinx/serialization/internal/AbstractPolymorphicSerializer\n+ 2 Encoding.kt\nkotlinx/serialization/encoding/EncodingKt\n+ 3 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n+ 4 Decoding.kt\nkotlinx/serialization/encoding/DecodingKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,115:1\n475#2,2:116\n477#2,2:119\n82#3:118\n570#4,2:121\n572#4,2:124\n1#5:123\n*S KotlinDebug\n*F\n+ 1 AbstractPolymorphicSerializer.kt\nkotlinx/serialization/internal/AbstractPolymorphicSerializer\n*L\n33#1:116,2\n33#1:119,2\n35#1:118\n39#1:121,2\n39#1:124,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\'\u0018\u0000*\u0008\u0008\u0000\u0010\u0002*\u00020\u00012\u0008\u0012\u0004\u0012\u00028\u00000\u0003B\t\u0008\u0000\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\u0008\u001a\u00028\u00002\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u001d\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000c\u001a\u00028\u0000\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00028\u00002\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J)\u0010\u0017\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00162\u0006\u0010\u0011\u001a\u00020\u00062\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0017\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\'\u0010\u001a\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00192\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000c\u001a\u00028\u0000H\u0017\u00a2\u0006\u0004\u0008\u001a\u0010\u001bR\u001a\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u001c8&X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\u001d\u0010\u001e\u00a8\u0006 "
    }
    d2 = {
        "Lkotlinx/serialization/internal/b;",
        "",
        "T",
        "Lkotlinx/serialization/j;",
        "<init>",
        "()V",
        "Lkotlinx/serialization/encoding/d;",
        "compositeDecoder",
        "g",
        "(Lkotlinx/serialization/encoding/d;)Ljava/lang/Object;",
        "Lkotlinx/serialization/encoding/h;",
        "encoder",
        "value",
        "",
        "b",
        "(Lkotlinx/serialization/encoding/h;Ljava/lang/Object;)V",
        "Lkotlinx/serialization/encoding/f;",
        "decoder",
        "d",
        "(Lkotlinx/serialization/encoding/f;)Ljava/lang/Object;",
        "",
        "klassName",
        "Lkotlinx/serialization/e;",
        "h",
        "(Lkotlinx/serialization/encoding/d;Ljava/lang/String;)Lkotlinx/serialization/e;",
        "Lkotlinx/serialization/b0;",
        "i",
        "(Lkotlinx/serialization/encoding/h;Ljava/lang/Object;)Lkotlinx/serialization/b0;",
        "Lkotlin/reflect/KClass;",
        "j",
        "()Lkotlin/reflect/KClass;",
        "baseClass",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAbstractPolymorphicSerializer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AbstractPolymorphicSerializer.kt\nkotlinx/serialization/internal/AbstractPolymorphicSerializer\n+ 2 Encoding.kt\nkotlinx/serialization/encoding/EncodingKt\n+ 3 Platform.common.kt\nkotlinx/serialization/internal/Platform_commonKt\n+ 4 Decoding.kt\nkotlinx/serialization/encoding/DecodingKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,115:1\n475#2,2:116\n477#2,2:119\n82#3:118\n570#4,2:121\n572#4,2:124\n1#5:123\n*S KotlinDebug\n*F\n+ 1 AbstractPolymorphicSerializer.kt\nkotlinx/serialization/internal/AbstractPolymorphicSerializer\n*L\n33#1:116,2\n33#1:119,2\n35#1:118\n39#1:121,2\n39#1:124,2\n*E\n"
    }
.end annotation

.annotation runtime Lkotlinx/serialization/i;
.end annotation


# direct methods
.method public constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static final synthetic f(Lkotlinx/serialization/internal/b;Lkotlinx/serialization/encoding/d;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Lkotlinx/serialization/internal/b;->g(Lkotlinx/serialization/encoding/d;)Ljava/lang/Object;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final g(Lkotlinx/serialization/encoding/d;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/encoding/d;",
            ")TT;"
        }
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0}, Lkotlinx/serialization/j;->a()Lkotlinx/serialization/descriptors/f;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-interface {p1, v0, v1}, Lkotlinx/serialization/encoding/d;->h(Lkotlinx/serialization/descriptors/f;I)Ljava/lang/String;

    .line 9
    move-result-object v0

    .line 10
    invoke-static {p0, p1, v0}, Lkotlinx/serialization/q;->a(Lkotlinx/serialization/internal/b;Lkotlinx/serialization/encoding/d;Ljava/lang/String;)Lkotlinx/serialization/e;

    .line 13
    move-result-object v4

    .line 14
    invoke-interface {p0}, Lkotlinx/serialization/j;->a()Lkotlinx/serialization/descriptors/f;

    .line 17
    move-result-object v2

    .line 18
    const/4 v3, 0x1

    .line 19
    const/4 v5, 0x0

    .line 20
    const/16 v6, 0x8

    .line 22
    const/4 v7, 0x0

    .line 23
    move-object v1, p1

    .line 24
    invoke-static/range {v1 .. v7}, Lkotlinx/serialization/encoding/d$b;->d(Lkotlinx/serialization/encoding/d;Lkotlinx/serialization/descriptors/f;ILkotlinx/serialization/e;Ljava/lang/Object;ILjava/lang/Object;)Ljava/lang/Object;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method


# virtual methods
.method public final b(Lkotlinx/serialization/encoding/h;Ljava/lang/Object;)V
    .locals 5
    .param p1    # Lkotlinx/serialization/encoding/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/encoding/h;",
            "TT;)V"
        }
    .end annotation

    .prologue
    .line 1
    const-string v0, "encoder"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "value"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-static {p0, p1, p2}, Lkotlinx/serialization/q;->b(Lkotlinx/serialization/internal/b;Lkotlinx/serialization/encoding/h;Ljava/lang/Object;)Lkotlinx/serialization/b0;

    .line 14
    move-result-object v0

    .line 15
    invoke-interface {p0}, Lkotlinx/serialization/j;->a()Lkotlinx/serialization/descriptors/f;

    .line 18
    move-result-object v1

    .line 19
    invoke-interface {p1, v1}, Lkotlinx/serialization/encoding/h;->b(Lkotlinx/serialization/descriptors/f;)Lkotlinx/serialization/encoding/e;

    .line 22
    move-result-object p1

    .line 23
    invoke-interface {p0}, Lkotlinx/serialization/j;->a()Lkotlinx/serialization/descriptors/f;

    .line 26
    move-result-object v2

    .line 27
    invoke-interface {v0}, Lkotlinx/serialization/b0;->a()Lkotlinx/serialization/descriptors/f;

    .line 30
    move-result-object v3

    .line 31
    invoke-interface {v3}, Lkotlinx/serialization/descriptors/f;->h()Ljava/lang/String;

    .line 34
    move-result-object v3

    .line 35
    const/4 v4, 0x0

    .line 36
    invoke-interface {p1, v2, v4, v3}, Lkotlinx/serialization/encoding/e;->o(Lkotlinx/serialization/descriptors/f;ILjava/lang/String;)V

    .line 39
    invoke-interface {p0}, Lkotlinx/serialization/j;->a()Lkotlinx/serialization/descriptors/f;

    .line 42
    move-result-object v2

    .line 43
    const/4 v3, 0x1

    .line 44
    invoke-interface {p1, v2, v3, v0, p2}, Lkotlinx/serialization/encoding/e;->E(Lkotlinx/serialization/descriptors/f;ILkotlinx/serialization/b0;Ljava/lang/Object;)V

    .line 47
    invoke-interface {p1, v1}, Lkotlinx/serialization/encoding/e;->c(Lkotlinx/serialization/descriptors/f;)V

    .line 50
    return-void
.end method

.method public final d(Lkotlinx/serialization/encoding/f;)Ljava/lang/Object;
    .locals 8
    .param p1    # Lkotlinx/serialization/encoding/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/encoding/f;",
            ")TT;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "decoder"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-interface {p0}, Lkotlinx/serialization/j;->a()Lkotlinx/serialization/descriptors/f;

    .line 9
    move-result-object v0

    .line 10
    invoke-interface {p1, v0}, Lkotlinx/serialization/encoding/f;->b(Lkotlinx/serialization/descriptors/f;)Lkotlinx/serialization/encoding/d;

    .line 13
    move-result-object v1

    .line 14
    new-instance p1, Lkotlin/jvm/internal/Ref$ObjectRef;

    .line 16
    invoke-direct {p1}, Lkotlin/jvm/internal/Ref$ObjectRef;-><init>()V

    .line 19
    const/4 v2, 0x0

    .line 20
    :goto_0
    invoke-interface {p0}, Lkotlinx/serialization/j;->a()Lkotlinx/serialization/descriptors/f;

    .line 23
    move-result-object v3

    .line 24
    invoke-interface {v1, v3}, Lkotlinx/serialization/encoding/d;->u(Lkotlinx/serialization/descriptors/f;)I

    .line 27
    move-result v3

    .line 28
    const/4 v4, -0x1

    .line 29
    if-eq v3, v4, :cond_4

    .line 31
    if-eqz v3, :cond_3

    .line 33
    const/4 v2, 0x1

    .line 34
    if-eq v3, v2, :cond_1

    .line 36
    new-instance v0, Lkotlinx/serialization/SerializationException;

    .line 38
    new-instance v1, Ljava/lang/StringBuilder;

    .line 40
    const-string v2, "Invalid index in polymorphic deserialization of "

    .line 42
    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 45
    iget-object p1, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 47
    check-cast p1, Ljava/lang/String;

    .line 49
    if-nez p1, :cond_0

    .line 51
    const-string p1, "unknown class"

    .line 53
    :cond_0
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 56
    const-string p1, "\n Expected 0, 1 or DECODE_DONE(-1), but found "

    .line 58
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 61
    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 64
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 67
    move-result-object p1

    .line 68
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 71
    throw v0

    .line 72
    :cond_1
    iget-object v2, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 74
    if-eqz v2, :cond_2

    .line 76
    iput-object v2, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 78
    check-cast v2, Ljava/lang/String;

    .line 80
    invoke-static {p0, v1, v2}, Lkotlinx/serialization/q;->a(Lkotlinx/serialization/internal/b;Lkotlinx/serialization/encoding/d;Ljava/lang/String;)Lkotlinx/serialization/e;

    .line 83
    move-result-object v4

    .line 84
    invoke-interface {p0}, Lkotlinx/serialization/j;->a()Lkotlinx/serialization/descriptors/f;

    .line 87
    move-result-object v2

    .line 88
    const/4 v7, 0x0

    .line 89
    const/4 v5, 0x0

    .line 90
    const/16 v6, 0x8

    .line 92
    invoke-static/range {v1 .. v7}, Lkotlinx/serialization/encoding/d$b;->d(Lkotlinx/serialization/encoding/d;Lkotlinx/serialization/descriptors/f;ILkotlinx/serialization/e;Ljava/lang/Object;ILjava/lang/Object;)Ljava/lang/Object;

    .line 95
    move-result-object v2

    .line 96
    goto :goto_0

    .line 97
    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    .line 99
    const-string v0, "Cannot read polymorphic value before its type token"

    .line 101
    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 104
    throw p1

    .line 105
    :cond_3
    invoke-interface {p0}, Lkotlinx/serialization/j;->a()Lkotlinx/serialization/descriptors/f;

    .line 108
    move-result-object v4

    .line 109
    invoke-interface {v1, v4, v3}, Lkotlinx/serialization/encoding/d;->h(Lkotlinx/serialization/descriptors/f;I)Ljava/lang/String;

    .line 112
    move-result-object v3

    .line 113
    iput-object v3, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 115
    goto :goto_0

    .line 116
    :cond_4
    if-eqz v2, :cond_5

    .line 118
    invoke-interface {v1, v0}, Lkotlinx/serialization/encoding/d;->c(Lkotlinx/serialization/descriptors/f;)V

    .line 121
    return-object v2

    .line 122
    :cond_5
    new-instance v0, Ljava/lang/StringBuilder;

    .line 124
    const-string v1, "Polymorphic value has not been read for class "

    .line 126
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 129
    iget-object p1, p1, Lkotlin/jvm/internal/Ref$ObjectRef;->a:Ljava/lang/Object;

    .line 131
    check-cast p1, Ljava/lang/String;

    .line 133
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 136
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 139
    move-result-object p1

    .line 140
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 142
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 145
    move-result-object p1

    .line 146
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 149
    throw v0
.end method

.method public h(Lkotlinx/serialization/encoding/d;Ljava/lang/String;)Lkotlinx/serialization/e;
    .locals 1
    .param p1    # Lkotlinx/serialization/encoding/d;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/String;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/encoding/d;",
            "Ljava/lang/String;",
            ")",
            "Lkotlinx/serialization/e<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lkotlinx/serialization/i;
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "decoder"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-interface {p1}, Lkotlinx/serialization/encoding/d;->a()Lkotlinx/serialization/modules/f;

    .line 9
    move-result-object p1

    .line 10
    invoke-virtual {p0}, Lkotlinx/serialization/internal/b;->j()Lkotlin/reflect/KClass;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {p1, v0, p2}, Lkotlinx/serialization/modules/f;->g(Lkotlin/reflect/KClass;Ljava/lang/String;)Lkotlinx/serialization/e;

    .line 17
    move-result-object p1

    .line 18
    return-object p1
.end method

.method public i(Lkotlinx/serialization/encoding/h;Ljava/lang/Object;)Lkotlinx/serialization/b0;
    .locals 1
    .param p1    # Lkotlinx/serialization/encoding/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/encoding/h;",
            "TT;)",
            "Lkotlinx/serialization/b0<",
            "TT;>;"
        }
    .end annotation

    .annotation runtime Lkotlinx/serialization/i;
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "encoder"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "value"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-interface {p1}, Lkotlinx/serialization/encoding/h;->a()Lkotlinx/serialization/modules/f;

    .line 14
    move-result-object p1

    .line 15
    invoke-virtual {p0}, Lkotlinx/serialization/internal/b;->j()Lkotlin/reflect/KClass;

    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {p1, v0, p2}, Lkotlinx/serialization/modules/f;->h(Lkotlin/reflect/KClass;Ljava/lang/Object;)Lkotlinx/serialization/b0;

    .line 22
    move-result-object p1

    .line 23
    return-object p1
.end method

.method public abstract j()Lkotlin/reflect/KClass;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/reflect/KClass<",
            "TT;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end method
