.class public final synthetic Landroidx/savedstate/serialization/serializers/r$a$a;
.super Ljava/lang/Object;
.source "BuiltInSerializer.android.kt"

# interfaces
.implements Lkotlinx/serialization/internal/p0;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/savedstate/serialization/serializers/r$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1001
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lkotlinx/serialization/internal/p0<",
        "Landroidx/savedstate/serialization/serializers/r$a<",
        "TT;>;>;"
    }
.end annotation

.annotation runtime Lkotlin/Deprecated;
    level = .enum Lkotlin/DeprecationLevel;->HIDDEN:Lkotlin/DeprecationLevel;
    message = "This synthesized declaration should not be used directly"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000@\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0011\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0007\u0018\u0000*\u0004\u0008\u0002\u0010\u00012\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00028\u00020\u00030\u0002B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005B\u0017\u0008\u0016\u0012\u000c\u0010\u0007\u001a\u0008\u0012\u0004\u0012\u00028\u00020\u0006\u00a2\u0006\u0004\u0008\u0004\u0010\u0008J#\u0010\r\u001a\u00020\u000c2\u0006\u0010\n\u001a\u00020\t2\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00028\u00020\u0003\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001b\u0010\u0011\u001a\u0008\u0012\u0004\u0012\u00028\u00020\u00032\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00060\u0013\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u000c\u0012\u0008\u0012\u0006\u0012\u0002\u0008\u00030\u00060\u0013\u00a2\u0006\u0004\u0008\u0016\u0010\u0015R\u0017\u0010\u0018\u001a\u00020\u00178\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u001a\u0010\u001b\u00a8\u0006\u001c"
    }
    d2 = {
        "androidx/savedstate/serialization/serializers/SparseArraySerializer.SparseArraySurrogate.$serializer",
        "T",
        "Lkotlinx/serialization/internal/p0;",
        "Landroidx/savedstate/serialization/serializers/r$a;",
        "<init>",
        "()V",
        "Lkotlinx/serialization/j;",
        "typeSerial0",
        "(Lkotlinx/serialization/j;)V",
        "Lkotlinx/serialization/encoding/h;",
        "encoder",
        "value",
        "",
        "h",
        "(Lkotlinx/serialization/encoding/h;Landroidx/savedstate/serialization/serializers/r$a;)V",
        "Lkotlinx/serialization/encoding/f;",
        "decoder",
        "f",
        "(Lkotlinx/serialization/encoding/f;)Landroidx/savedstate/serialization/serializers/r$a;",
        "",
        "e",
        "()[Lkotlinx/serialization/j;",
        "c",
        "Lkotlinx/serialization/descriptors/f;",
        "descriptor",
        "Lkotlinx/serialization/descriptors/f;",
        "a",
        "()Lkotlinx/serialization/descriptors/f;",
        "savedstate_release"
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
.field private final synthetic a:Lkotlinx/serialization/j;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/serialization/j<",
            "*>;"
        }
    .end annotation
.end field

.field private final descriptor:Lkotlinx/serialization/descriptors/f;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method private constructor <init>()V
    .locals 3

    .prologue
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 1
    new-instance v0, Lkotlinx/serialization/internal/l2;

    const-string v1, "androidx.savedstate.serialization.serializers.SparseArraySerializer.SparseArraySurrogate"

    const/4 v2, 0x2

    invoke-direct {v0, v1, p0, v2}, Lkotlinx/serialization/internal/l2;-><init>(Ljava/lang/String;Lkotlinx/serialization/internal/p0;I)V

    const-string v1, "keys"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lkotlinx/serialization/internal/l2;->o(Ljava/lang/String;Z)V

    const-string v1, "values"

    invoke-virtual {v0, v1, v2}, Lkotlinx/serialization/internal/l2;->o(Ljava/lang/String;Z)V

    iput-object v0, p0, Landroidx/savedstate/serialization/serializers/r$a$a;->descriptor:Lkotlinx/serialization/descriptors/f;

    return-void
.end method

.method public constructor <init>(Lkotlinx/serialization/j;)V
    .locals 1
    .param p1    # Lkotlinx/serialization/j;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/j<",
            "TT;>;)V"
        }
    .end annotation

    .prologue
    const-string v0, "typeSerial0"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Landroidx/savedstate/serialization/serializers/r$a$a;-><init>()V

    iput-object p1, p0, Landroidx/savedstate/serialization/serializers/r$a$a;->a:Lkotlinx/serialization/j;

    return-void
.end method

.method private final synthetic g()Lkotlinx/serialization/j;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/serializers/r$a$a;->a:Lkotlinx/serialization/j;

    .line 3
    return-object v0
.end method


# virtual methods
.method public final a()Lkotlinx/serialization/descriptors/f;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/serializers/r$a$a;->descriptor:Lkotlinx/serialization/descriptors/f;

    .line 3
    return-object v0
.end method

.method public bridge synthetic b(Lkotlinx/serialization/encoding/h;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    check-cast p2, Landroidx/savedstate/serialization/serializers/r$a;

    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/savedstate/serialization/serializers/r$a$a;->h(Lkotlinx/serialization/encoding/h;Landroidx/savedstate/serialization/serializers/r$a;)V

    .line 6
    return-void
.end method

.method public final c()[Lkotlinx/serialization/j;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lkotlinx/serialization/j<",
            "*>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/serializers/r$a$a;->a:Lkotlinx/serialization/j;

    .line 3
    const/4 v1, 0x1

    .line 4
    new-array v1, v1, [Lkotlinx/serialization/j;

    .line 6
    const/4 v2, 0x0

    .line 7
    aput-object v0, v1, v2

    .line 9
    return-object v1
.end method

.method public bridge synthetic d(Lkotlinx/serialization/encoding/f;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/savedstate/serialization/serializers/r$a$a;->f(Lkotlinx/serialization/encoding/f;)Landroidx/savedstate/serialization/serializers/r$a;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final e()[Lkotlinx/serialization/j;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()[",
            "Lkotlinx/serialization/j<",
            "*>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/savedstate/serialization/serializers/r$a;->c()[Lkotlin/Lazy;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x2

    .line 6
    new-array v1, v1, [Lkotlinx/serialization/j;

    .line 8
    const/4 v2, 0x0

    .line 9
    aget-object v0, v0, v2

    .line 11
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 14
    move-result-object v0

    .line 15
    aput-object v0, v1, v2

    .line 17
    new-instance v0, Lkotlinx/serialization/internal/f;

    .line 19
    iget-object v2, p0, Landroidx/savedstate/serialization/serializers/r$a$a;->a:Lkotlinx/serialization/j;

    .line 21
    invoke-direct {v0, v2}, Lkotlinx/serialization/internal/f;-><init>(Lkotlinx/serialization/j;)V

    .line 24
    const/4 v2, 0x1

    .line 25
    aput-object v0, v1, v2

    .line 27
    return-object v1
.end method

.method public final f(Lkotlinx/serialization/encoding/f;)Landroidx/savedstate/serialization/serializers/r$a;
    .locals 11
    .param p1    # Lkotlinx/serialization/encoding/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/encoding/f;",
            ")",
            "Landroidx/savedstate/serialization/serializers/r$a<",
            "TT;>;"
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
    iget-object v0, p0, Landroidx/savedstate/serialization/serializers/r$a$a;->descriptor:Lkotlinx/serialization/descriptors/f;

    .line 8
    invoke-interface {p1, v0}, Lkotlinx/serialization/encoding/f;->b(Lkotlinx/serialization/descriptors/f;)Lkotlinx/serialization/encoding/d;

    .line 11
    move-result-object p1

    .line 12
    invoke-static {}, Landroidx/savedstate/serialization/serializers/r$a;->c()[Lkotlin/Lazy;

    .line 15
    move-result-object v1

    .line 16
    const/4 v2, 0x1

    .line 17
    const/4 v3, 0x0

    .line 18
    const/4 v4, 0x0

    .line 19
    move v5, v2

    .line 20
    move v6, v3

    .line 21
    move-object v7, v4

    .line 22
    move-object v8, v7

    .line 23
    :goto_0
    if-eqz v5, :cond_3

    .line 25
    invoke-interface {p1, v0}, Lkotlinx/serialization/encoding/d;->u(Lkotlinx/serialization/descriptors/f;)I

    .line 28
    move-result v9

    .line 29
    const/4 v10, -0x1

    .line 30
    if-eq v9, v10, :cond_2

    .line 32
    if-eqz v9, :cond_1

    .line 34
    if-ne v9, v2, :cond_0

    .line 36
    new-instance v9, Lkotlinx/serialization/internal/f;

    .line 38
    iget-object v10, p0, Landroidx/savedstate/serialization/serializers/r$a$a;->a:Lkotlinx/serialization/j;

    .line 40
    invoke-direct {v9, v10}, Lkotlinx/serialization/internal/f;-><init>(Lkotlinx/serialization/j;)V

    .line 43
    invoke-interface {p1, v0, v2, v9, v8}, Lkotlinx/serialization/encoding/d;->o(Lkotlinx/serialization/descriptors/f;ILkotlinx/serialization/e;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    move-result-object v8

    .line 47
    check-cast v8, Ljava/util/List;

    .line 49
    or-int/lit8 v6, v6, 0x2

    .line 51
    goto :goto_0

    .line 52
    :cond_0
    new-instance p1, Lkotlinx/serialization/UnknownFieldException;

    .line 54
    invoke-direct {p1, v9}, Lkotlinx/serialization/UnknownFieldException;-><init>(I)V

    .line 57
    throw p1

    .line 58
    :cond_1
    aget-object v9, v1, v3

    .line 60
    invoke-interface {v9}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 63
    move-result-object v9

    .line 64
    check-cast v9, Lkotlinx/serialization/e;

    .line 66
    invoke-interface {p1, v0, v3, v9, v7}, Lkotlinx/serialization/encoding/d;->o(Lkotlinx/serialization/descriptors/f;ILkotlinx/serialization/e;Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    move-result-object v7

    .line 70
    check-cast v7, Ljava/util/List;

    .line 72
    or-int/lit8 v6, v6, 0x1

    .line 74
    goto :goto_0

    .line 75
    :cond_2
    move v5, v3

    .line 76
    goto :goto_0

    .line 77
    :cond_3
    invoke-interface {p1, v0}, Lkotlinx/serialization/encoding/d;->c(Lkotlinx/serialization/descriptors/f;)V

    .line 80
    new-instance p1, Landroidx/savedstate/serialization/serializers/r$a;

    .line 82
    invoke-direct {p1, v6, v7, v8, v4}, Landroidx/savedstate/serialization/serializers/r$a;-><init>(ILjava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/w2;)V

    .line 85
    return-object p1
.end method

.method public final h(Lkotlinx/serialization/encoding/h;Landroidx/savedstate/serialization/serializers/r$a;)V
    .locals 2
    .param p1    # Lkotlinx/serialization/encoding/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/savedstate/serialization/serializers/r$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/encoding/h;",
            "Landroidx/savedstate/serialization/serializers/r$a<",
            "TT;>;)V"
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
    iget-object v0, p0, Landroidx/savedstate/serialization/serializers/r$a$a;->descriptor:Lkotlinx/serialization/descriptors/f;

    .line 13
    invoke-interface {p1, v0}, Lkotlinx/serialization/encoding/h;->b(Lkotlinx/serialization/descriptors/f;)Lkotlinx/serialization/encoding/e;

    .line 16
    move-result-object p1

    .line 17
    iget-object v1, p0, Landroidx/savedstate/serialization/serializers/r$a$a;->a:Lkotlinx/serialization/j;

    .line 19
    invoke-static {p2, p1, v0, v1}, Landroidx/savedstate/serialization/serializers/r$a;->f(Landroidx/savedstate/serialization/serializers/r$a;Lkotlinx/serialization/encoding/e;Lkotlinx/serialization/descriptors/f;Lkotlinx/serialization/j;)V

    .line 22
    invoke-interface {p1, v0}, Lkotlinx/serialization/encoding/e;->c(Lkotlinx/serialization/descriptors/f;)V

    .line 25
    return-void
.end method
