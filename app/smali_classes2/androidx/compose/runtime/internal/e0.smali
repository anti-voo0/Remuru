.class public final Landroidx/compose/runtime/internal/e0;
.super Ljava/lang/Object;
.source "ComposableLambdaN.jvmAndAndroid.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nComposableLambdaN.jvmAndAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposableLambdaN.jvmAndAndroid.kt\nandroidx/compose/runtime/internal/ComposableLambdaN_jvmKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n1047#2,6:183\n1#3:189\n*S KotlinDebug\n*F\n+ 1 ComposableLambdaN.jvmAndAndroid.kt\nandroidx/compose/runtime/internal/ComposableLambdaN_jvmKt\n*L\n172#1:183,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u001a7\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0008\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008\n\u0010\u000b\u001a/\u0010\u000c\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0008\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008\u000c\u0010\r\u001a/\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0008\u001a\u00020\u0007H\u0007\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Landroidx/compose/runtime/h0;",
        "composer",
        "",
        "key",
        "",
        "tracked",
        "arity",
        "",
        "block",
        "Landroidx/compose/runtime/internal/b0;",
        "a",
        "(Landroidx/compose/runtime/h0;IZILjava/lang/Object;)Landroidx/compose/runtime/internal/b0;",
        "c",
        "(IZILjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/b0;",
        "b",
        "(IZILjava/lang/Object;)Landroidx/compose/runtime/internal/b0;",
        "runtime"
    }
    k = 0x2
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/JvmName;
    name = "ComposableLambdaN_jvmKt"
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nComposableLambdaN.jvmAndAndroid.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ComposableLambdaN.jvmAndAndroid.kt\nandroidx/compose/runtime/internal/ComposableLambdaN_jvmKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,182:1\n1047#2,6:183\n1#3:189\n*S KotlinDebug\n*F\n+ 1 ComposableLambdaN.jvmAndAndroid.kt\nandroidx/compose/runtime/internal/ComposableLambdaN_jvmKt\n*L\n172#1:183,6\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(Landroidx/compose/runtime/h0;IZILjava/lang/Object;)Landroidx/compose/runtime/internal/b0;
    .locals 2
    .param p0    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Landroidx/compose/runtime/b0;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p0, p1}, Landroidx/compose/runtime/h0;->q0(I)V

    .line 4
    invoke-interface {p0}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 7
    move-result-object v0

    .line 8
    sget-object v1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 10
    invoke-virtual {v1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 13
    move-result-object v1

    .line 14
    if-ne v0, v1, :cond_0

    .line 16
    new-instance v0, Landroidx/compose/runtime/internal/d0;

    .line 18
    invoke-direct {v0, p1, p2, p3}, Landroidx/compose/runtime/internal/d0;-><init>(IZI)V

    .line 21
    invoke-interface {p0, v0}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 24
    goto :goto_0

    .line 25
    :cond_0
    const-string p1, "null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaNImpl"

    .line 27
    invoke-static {v0, p1}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    check-cast v0, Landroidx/compose/runtime/internal/d0;

    .line 32
    :goto_0
    invoke-virtual {v0, p4}, Landroidx/compose/runtime/internal/d0;->n(Ljava/lang/Object;)V

    .line 35
    invoke-interface {p0}, Landroidx/compose/runtime/h0;->F0()V

    .line 38
    return-object v0
.end method

.method public static final b(IZILjava/lang/Object;)Landroidx/compose/runtime/internal/b0;
    .locals 1
    .param p3    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Landroidx/compose/runtime/b0;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/internal/d0;

    .line 3
    invoke-direct {v0, p0, p1, p2}, Landroidx/compose/runtime/internal/d0;-><init>(IZI)V

    .line 6
    invoke-virtual {v0, p3}, Landroidx/compose/runtime/internal/d0;->n(Ljava/lang/Object;)V

    .line 9
    return-object v0
.end method

.method public static final c(IZILjava/lang/Object;Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/internal/b0;
    .locals 3
    .param p3    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation runtime Landroidx/compose/runtime/b0;
    .end annotation

    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x16a6
        key = -0x55ea6c52
        startOffset = 0x15d7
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
    const-string v0, "androidx.compose.runtime.internal.rememberComposableLambdaN (ComposableLambdaN.jvmAndAndroid.kt:171)"

    .line 9
    const v1, -0x55ea6c52

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p5, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    invoke-interface {p4}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 19
    move-result-object p5

    .line 20
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 22
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 25
    move-result-object v0

    .line 26
    if-ne p5, v0, :cond_1

    .line 28
    new-instance p5, Landroidx/compose/runtime/internal/d0;

    .line 30
    invoke-direct {p5, p0, p1, p2}, Landroidx/compose/runtime/internal/d0;-><init>(IZI)V

    .line 33
    invoke-interface {p4, p5}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 36
    :cond_1
    check-cast p5, Landroidx/compose/runtime/internal/d0;

    .line 38
    invoke-virtual {p5, p3}, Landroidx/compose/runtime/internal/d0;->n(Ljava/lang/Object;)V

    .line 41
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 44
    move-result p0

    .line 45
    if-eqz p0, :cond_2

    .line 47
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 50
    :cond_2
    return-object p5
.end method
