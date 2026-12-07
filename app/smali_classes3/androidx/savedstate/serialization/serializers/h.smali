.class public abstract Landroidx/savedstate/serialization/serializers/h;
.super Ljava/lang/Object;
.source "BuiltInSerializer.android.kt"

# interfaces
.implements Lkotlinx/serialization/j;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T::",
        "Ljava/io/Serializable;",
        ">",
        "Ljava/lang/Object;",
        "Lkotlinx/serialization/j<",
        "TT;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBuiltInSerializer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuiltInSerializer.android.kt\nandroidx/savedstate/serialization/serializers/JavaSerializableSerializer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 4 SavedStateReader.android.kt\nandroidx/savedstate/SavedStateReader\n*L\n1#1,421:1\n1#2:422\n106#3:423\n90#3:424\n321#4:425\n*S KotlinDebug\n*F\n+ 1 BuiltInSerializer.android.kt\nandroidx/savedstate/serialization/serializers/JavaSerializableSerializer\n*L\n152#1:423\n160#1:424\n160#1:425\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008&\u0018\u0000*\u0008\u0008\u0000\u0010\u0002*\u00020\u00012\u0008\u0012\u0004\u0012\u00028\u00000\u0003B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00028\u0000\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00028\u00002\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0017\u0010\u0014\u001a\u00020\u00108\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0012\u001a\u0004\u0008\u0011\u0010\u0013\u00a8\u0006\u0015"
    }
    d2 = {
        "Landroidx/savedstate/serialization/serializers/h;",
        "Ljava/io/Serializable;",
        "T",
        "Lkotlinx/serialization/j;",
        "<init>",
        "()V",
        "Lkotlinx/serialization/encoding/h;",
        "encoder",
        "value",
        "",
        "g",
        "(Lkotlinx/serialization/encoding/h;Ljava/io/Serializable;)V",
        "Lkotlinx/serialization/encoding/f;",
        "decoder",
        "f",
        "(Lkotlinx/serialization/encoding/f;)Ljava/io/Serializable;",
        "Lkotlinx/serialization/descriptors/f;",
        "a",
        "Lkotlinx/serialization/descriptors/f;",
        "()Lkotlinx/serialization/descriptors/f;",
        "descriptor",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nBuiltInSerializer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuiltInSerializer.android.kt\nandroidx/savedstate/serialization/serializers/JavaSerializableSerializer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 4 SavedStateReader.android.kt\nandroidx/savedstate/SavedStateReader\n*L\n1#1,421:1\n1#2:422\n106#3:423\n90#3:424\n321#4:425\n*S KotlinDebug\n*F\n+ 1 BuiltInSerializer.android.kt\nandroidx/savedstate/serialization/serializers/JavaSerializableSerializer\n*L\n152#1:423\n160#1:424\n160#1:425\n*E\n"
    }
.end annotation


# instance fields
.field private final a:Lkotlinx/serialization/descriptors/f;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    const/4 v0, 0x0

    .line 5
    new-array v0, v0, [Lkotlinx/serialization/descriptors/f;

    .line 7
    const/4 v1, 0x0

    .line 8
    const/4 v2, 0x4

    .line 9
    const-string v3, "java.io.Serializable"

    .line 11
    invoke-static {v3, v0, v1, v2, v1}, Lkotlinx/serialization/descriptors/m;->f(Ljava/lang/String;[Lkotlinx/serialization/descriptors/f;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lkotlinx/serialization/descriptors/f;

    .line 14
    move-result-object v0

    .line 15
    iput-object v0, p0, Landroidx/savedstate/serialization/serializers/h;->a:Lkotlinx/serialization/descriptors/f;

    .line 17
    return-void
.end method


# virtual methods
.method public final a()Lkotlinx/serialization/descriptors/f;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/savedstate/serialization/serializers/h;->a:Lkotlinx/serialization/descriptors/f;

    .line 3
    return-object v0
.end method

.method public bridge synthetic b(Lkotlinx/serialization/encoding/h;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    check-cast p2, Ljava/io/Serializable;

    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/savedstate/serialization/serializers/h;->g(Lkotlinx/serialization/encoding/h;Ljava/io/Serializable;)V

    .line 6
    return-void
.end method

.method public bridge synthetic d(Lkotlinx/serialization/encoding/f;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/savedstate/serialization/serializers/h;->f(Lkotlinx/serialization/encoding/f;)Ljava/io/Serializable;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final f(Lkotlinx/serialization/encoding/f;)Ljava/io/Serializable;
    .locals 2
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
    instance-of v0, p1, Landroidx/savedstate/serialization/j;

    .line 8
    if-eqz v0, :cond_0

    .line 10
    check-cast p1, Landroidx/savedstate/serialization/j;

    .line 12
    invoke-virtual {p1}, Landroidx/savedstate/serialization/j;->X()Landroid/os/Bundle;

    .line 15
    move-result-object v0

    .line 16
    const-string v1, "source"

    .line 18
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    invoke-virtual {p1}, Landroidx/savedstate/serialization/j;->W()Ljava/lang/String;

    .line 24
    move-result-object p1

    .line 25
    const-class v1, Ljava/io/Serializable;

    .line 27
    invoke-static {v1}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 30
    move-result-object v1

    .line 31
    invoke-static {v0, p1, v1}, Landroidx/savedstate/f;->N(Landroid/os/Bundle;Ljava/lang/String;Lkotlin/reflect/KClass;)Ljava/io/Serializable;

    .line 34
    move-result-object p1

    .line 35
    return-object p1

    .line 36
    :cond_0
    iget-object v0, p0, Landroidx/savedstate/serialization/serializers/h;->a:Lkotlinx/serialization/descriptors/f;

    .line 38
    invoke-interface {v0}, Lkotlinx/serialization/descriptors/f;->h()Ljava/lang/String;

    .line 41
    move-result-object v0

    .line 42
    invoke-static {v0, p1}, Landroidx/savedstate/serialization/serializers/a;->a(Ljava/lang/String;Lkotlinx/serialization/encoding/f;)Ljava/lang/String;

    .line 45
    move-result-object p1

    .line 46
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 48
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 51
    move-result-object p1

    .line 52
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 55
    throw v0
.end method

.method public final g(Lkotlinx/serialization/encoding/h;Ljava/io/Serializable;)V
    .locals 2
    .param p1    # Lkotlinx/serialization/encoding/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/io/Serializable;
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
    instance-of v0, p1, Landroidx/savedstate/serialization/m;

    .line 13
    if-eqz v0, :cond_0

    .line 15
    check-cast p1, Landroidx/savedstate/serialization/m;

    .line 17
    invoke-virtual {p1}, Landroidx/savedstate/serialization/m;->U()Landroid/os/Bundle;

    .line 20
    move-result-object v0

    .line 21
    const-string v1, "source"

    .line 23
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 26
    invoke-virtual {p1}, Landroidx/savedstate/serialization/m;->T()Ljava/lang/String;

    .line 29
    move-result-object p1

    .line 30
    invoke-static {v0, p1, p2}, Landroidx/savedstate/n;->w(Landroid/os/Bundle;Ljava/lang/String;Ljava/io/Serializable;)V

    .line 33
    return-void

    .line 34
    :cond_0
    iget-object p2, p0, Landroidx/savedstate/serialization/serializers/h;->a:Lkotlinx/serialization/descriptors/f;

    .line 36
    invoke-interface {p2}, Lkotlinx/serialization/descriptors/f;->h()Ljava/lang/String;

    .line 39
    move-result-object p2

    .line 40
    invoke-static {p2, p1}, Landroidx/savedstate/serialization/serializers/a;->b(Ljava/lang/String;Lkotlinx/serialization/encoding/h;)Ljava/lang/String;

    .line 43
    move-result-object p1

    .line 44
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 46
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 49
    move-result-object p1

    .line 50
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 53
    throw p2
.end method
