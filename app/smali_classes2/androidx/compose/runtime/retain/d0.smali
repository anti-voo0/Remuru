.class public final Landroidx/compose/runtime/retain/d0;
.super Ljava/lang/Object;
.source "RetainedValuesStoreRegistry.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRetainedValuesStoreRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RetainedValuesStoreRegistry.kt\nandroidx/compose/runtime/retain/RetainedValuesStoreRegistryKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Retain.kt\nandroidx/compose/runtime/retain/RetainKt\n+ 4 ClassHash.jvmAndAndroid.kt\nandroidx/compose/runtime/retain/ClassHash_jvmKt\n*L\n1#1,167:1\n1047#2,6:168\n99#3,2:174\n23#4:176\n*S KotlinDebug\n*F\n+ 1 RetainedValuesStoreRegistry.kt\nandroidx/compose/runtime/retain/RetainedValuesStoreRegistryKt\n*L\n147#1:168,6\n147#1:174,2\n147#1:176\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0001\u0010\u0002\u00a8\u0006\u0003"
    }
    d2 = {
        "Landroidx/compose/runtime/retain/b0;",
        "b",
        "(Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/retain/b0;",
        "runtime-retain"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nRetainedValuesStoreRegistry.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RetainedValuesStoreRegistry.kt\nandroidx/compose/runtime/retain/RetainedValuesStoreRegistryKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Retain.kt\nandroidx/compose/runtime/retain/RetainKt\n+ 4 ClassHash.jvmAndAndroid.kt\nandroidx/compose/runtime/retain/ClassHash_jvmKt\n*L\n1#1,167:1\n1047#2,6:168\n99#3,2:174\n23#4:176\n*S KotlinDebug\n*F\n+ 1 RetainedValuesStoreRegistry.kt\nandroidx/compose/runtime/retain/RetainedValuesStoreRegistryKt\n*L\n147#1:168,6\n147#1:174,2\n147#1:176\n*E\n"
    }
.end annotation


# direct methods
.method public static a()Landroidx/compose/runtime/retain/e0;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/retain/e0;

    .line 3
    invoke-direct {v0}, Landroidx/compose/runtime/retain/e0;-><init>()V

    .line 6
    return-object v0
.end method

.method public static final b(Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/retain/b0;
    .locals 3
    .param p0    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x1d34
        key = -0x6b4a25e1
        startOffset = 0x1c95
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.compose.runtime.retain.retainRetainedValuesStoreRegistry (RetainedValuesStoreRegistry.kt:145)"

    .line 9
    const v1, -0x6b4a25e1

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p1, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    invoke-interface {p0}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 19
    move-result-object p1

    .line 20
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 22
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 25
    move-result-object v0

    .line 26
    if-ne p1, v0, :cond_1

    .line 28
    new-instance p1, Landroidx/compose/runtime/retain/c0;

    .line 30
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 33
    invoke-interface {p0, p1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 36
    :cond_1
    check-cast p1, Lkotlin/jvm/functions/Function0;

    .line 38
    const-class v0, Landroidx/compose/runtime/retain/e0;

    .line 40
    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    .line 43
    move-result-object v0

    .line 44
    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    .line 47
    move-result v0

    .line 48
    const/16 v1, 0x30

    .line 50
    invoke-static {v0, p1, p0, v1}, Landroidx/compose/runtime/retain/n;->b(ILkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;

    .line 53
    move-result-object p0

    .line 54
    check-cast p0, Landroidx/compose/runtime/retain/e0;

    .line 56
    invoke-virtual {p0}, Landroidx/compose/runtime/retain/e0;->f()Landroidx/compose/runtime/retain/b0;

    .line 59
    move-result-object p0

    .line 60
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 63
    move-result p1

    .line 64
    if-eqz p1, :cond_2

    .line 66
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 69
    :cond_2
    return-object p0
.end method

.method private static final c()Landroidx/compose/runtime/retain/e0;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/retain/e0;

    .line 3
    invoke-direct {v0}, Landroidx/compose/runtime/retain/e0;-><init>()V

    .line 6
    return-object v0
.end method
