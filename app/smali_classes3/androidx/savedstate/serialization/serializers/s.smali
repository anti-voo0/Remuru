.class public final Landroidx/savedstate/serialization/serializers/s;
.super Ljava/lang/Object;
.source "BuiltInSerializer.android.kt"

# interfaces
.implements Lkotlinx/serialization/j;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlinx/serialization/j<",
        "Landroid/util/SparseArray<",
        "Landroid/os/Parcelable;",
        ">;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBuiltInSerializer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuiltInSerializer.android.kt\nandroidx/savedstate/serialization/serializers/SparseParcelableArraySerializer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 4 SavedStateReader.android.kt\nandroidx/savedstate/SavedStateReader\n*L\n1#1,421:1\n1#2:422\n106#3:423\n90#3:424\n732#4:425\n*S KotlinDebug\n*F\n+ 1 BuiltInSerializer.android.kt\nandroidx/savedstate/serialization/serializers/SparseParcelableArraySerializer\n*L\n368#1:423\n375#1:424\n375#1:425\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u00c0\u0002\u0018\u00002\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u000c\u0010\u0008\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u0002H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u001a\u0010\u0015\u001a\u00020\u00108\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0011\u0010\u0012\u001a\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0016"
    }
    d2 = {
        "Landroidx/savedstate/serialization/serializers/s;",
        "Lkotlinx/serialization/j;",
        "Landroid/util/SparseArray;",
        "Landroid/os/Parcelable;",
        "<init>",
        "()V",
        "Lkotlinx/serialization/encoding/h;",
        "encoder",
        "value",
        "",
        "g",
        "(Lkotlinx/serialization/encoding/h;Landroid/util/SparseArray;)V",
        "Lkotlinx/serialization/encoding/f;",
        "decoder",
        "f",
        "(Lkotlinx/serialization/encoding/f;)Landroid/util/SparseArray;",
        "Lkotlinx/serialization/descriptors/f;",
        "b",
        "Lkotlinx/serialization/descriptors/f;",
        "a",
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
        "SMAP\nBuiltInSerializer.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BuiltInSerializer.android.kt\nandroidx/savedstate/serialization/serializers/SparseParcelableArraySerializer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 SavedState.kt\nandroidx/savedstate/SavedStateKt__SavedStateKt\n+ 4 SavedStateReader.android.kt\nandroidx/savedstate/SavedStateReader\n*L\n1#1,421:1\n1#2:422\n106#3:423\n90#3:424\n732#4:425\n*S KotlinDebug\n*F\n+ 1 BuiltInSerializer.android.kt\nandroidx/savedstate/serialization/serializers/SparseParcelableArraySerializer\n*L\n368#1:423\n375#1:424\n375#1:425\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/savedstate/serialization/serializers/s;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Lkotlinx/serialization/descriptors/f;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .prologue
    .line 1
    new-instance v0, Landroidx/savedstate/serialization/serializers/s;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/savedstate/serialization/serializers/s;->a:Landroidx/savedstate/serialization/serializers/s;

    .line 8
    const/4 v0, 0x0

    .line 9
    new-array v0, v0, [Lkotlinx/serialization/descriptors/f;

    .line 11
    const/4 v1, 0x4

    .line 12
    const-string v2, "android.util.SparseArray<android.os.Parcelable>"

    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-static {v2, v0, v3, v1, v3}, Lkotlinx/serialization/descriptors/m;->f(Ljava/lang/String;[Lkotlinx/serialization/descriptors/f;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Lkotlinx/serialization/descriptors/f;

    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Landroidx/savedstate/serialization/serializers/s;->b:Lkotlinx/serialization/descriptors/f;

    .line 21
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method


# virtual methods
.method public a()Lkotlinx/serialization/descriptors/f;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/savedstate/serialization/serializers/s;->b:Lkotlinx/serialization/descriptors/f;

    .line 3
    return-object v0
.end method

.method public bridge synthetic b(Lkotlinx/serialization/encoding/h;Ljava/lang/Object;)V
    .locals 0

    .prologue
    .line 1
    check-cast p2, Landroid/util/SparseArray;

    .line 3
    invoke-virtual {p0, p1, p2}, Landroidx/savedstate/serialization/serializers/s;->g(Lkotlinx/serialization/encoding/h;Landroid/util/SparseArray;)V

    .line 6
    return-void
.end method

.method public bridge synthetic d(Lkotlinx/serialization/encoding/f;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    invoke-virtual {p0, p1}, Landroidx/savedstate/serialization/serializers/s;->f(Lkotlinx/serialization/encoding/f;)Landroid/util/SparseArray;

    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public f(Lkotlinx/serialization/encoding/f;)Landroid/util/SparseArray;
    .locals 2
    .param p1    # Lkotlinx/serialization/encoding/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/encoding/f;",
            ")",
            "Landroid/util/SparseArray<",
            "Landroid/os/Parcelable;",
            ">;"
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
    const-class v1, Landroid/os/Parcelable;

    .line 27
    invoke-static {v1}, Lkotlin/jvm/internal/Reflection;->d(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 30
    move-result-object v1

    .line 31
    invoke-static {v0, p1, v1}, Landroidx/savedstate/f;->r0(Landroid/os/Bundle;Ljava/lang/String;Lkotlin/reflect/KClass;)Landroid/util/SparseArray;

    .line 34
    move-result-object p1

    .line 35
    return-object p1

    .line 36
    :cond_0
    sget-object v0, Landroidx/savedstate/serialization/serializers/s;->a:Landroidx/savedstate/serialization/serializers/s;

    .line 38
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 41
    sget-object v0, Landroidx/savedstate/serialization/serializers/s;->b:Lkotlinx/serialization/descriptors/f;

    .line 43
    invoke-interface {v0}, Lkotlinx/serialization/descriptors/f;->h()Ljava/lang/String;

    .line 46
    move-result-object v0

    .line 47
    invoke-static {v0, p1}, Landroidx/savedstate/serialization/serializers/a;->a(Ljava/lang/String;Lkotlinx/serialization/encoding/f;)Ljava/lang/String;

    .line 50
    move-result-object p1

    .line 51
    new-instance v0, Ljava/lang/IllegalArgumentException;

    .line 53
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 56
    move-result-object p1

    .line 57
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 60
    throw v0
.end method

.method public g(Lkotlinx/serialization/encoding/h;Landroid/util/SparseArray;)V
    .locals 2
    .param p1    # Lkotlinx/serialization/encoding/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/util/SparseArray;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/serialization/encoding/h;",
            "Landroid/util/SparseArray<",
            "Landroid/os/Parcelable;",
            ">;)V"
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
    invoke-static {v0, p1, p2}, Landroidx/savedstate/n;->I(Landroid/os/Bundle;Ljava/lang/String;Landroid/util/SparseArray;)V

    .line 33
    return-void

    .line 34
    :cond_0
    sget-object p2, Landroidx/savedstate/serialization/serializers/s;->a:Landroidx/savedstate/serialization/serializers/s;

    .line 36
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 39
    sget-object p2, Landroidx/savedstate/serialization/serializers/s;->b:Lkotlinx/serialization/descriptors/f;

    .line 41
    invoke-interface {p2}, Lkotlinx/serialization/descriptors/f;->h()Ljava/lang/String;

    .line 44
    move-result-object p2

    .line 45
    invoke-static {p2, p1}, Landroidx/savedstate/serialization/serializers/a;->b(Ljava/lang/String;Lkotlinx/serialization/encoding/h;)Ljava/lang/String;

    .line 48
    move-result-object p1

    .line 49
    new-instance p2, Ljava/lang/IllegalArgumentException;

    .line 51
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 54
    move-result-object p1

    .line 55
    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 58
    throw p2
.end method
