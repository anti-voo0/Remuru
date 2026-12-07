.class public final Landroidx/compose/material3/b0;
.super Ljava/lang/Object;
.source "AppBarDsl.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAppBarDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBarDsl.kt\nandroidx/compose/material3/AppBarDslKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,403:1\n1282#2,6:404\n*S KotlinDebug\n*F\n+ 1 AppBarDsl.kt\nandroidx/compose/material3/AppBarDslKt\n*L\n266#1:404,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001\u00a2\u0006\u0004\u0008\u0001\u0010\u0002\u00a8\u0006\u0003"
    }
    d2 = {
        "Landroidx/compose/material3/r1;",
        "b",
        "(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/r1;",
        "material3"
    }
    k = 0x2
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nAppBarDsl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBarDsl.kt\nandroidx/compose/material3/AppBarDslKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,403:1\n1282#2,6:404\n*S KotlinDebug\n*F\n+ 1 AppBarDsl.kt\nandroidx/compose/material3/AppBarDslKt\n*L\n266#1:404,6\n*E\n"
    }
.end annotation


# direct methods
.method public static a()Landroidx/compose/material3/u1;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/u1;

    .line 3
    invoke-direct {v0}, Landroidx/compose/material3/u1;-><init>()V

    .line 6
    return-object v0
.end method

.method public static final b(Landroidx/compose/runtime/h0;I)Landroidx/compose/material3/r1;
    .locals 3
    .param p0    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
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
    const-string v0, "androidx.compose.material3.rememberAppBarOverflowState (AppBarDsl.kt:264)"

    .line 9
    const v1, 0xc81ddcf    # 2.0009093E-31f

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p1, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    const/4 p1, 0x0

    .line 17
    new-array p1, p1, [Ljava/lang/Object;

    .line 19
    sget-object v0, Landroidx/compose/material3/u1;->c:Landroidx/compose/material3/u1$a;

    .line 21
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 24
    invoke-static {}, Landroidx/compose/material3/u1;->i()Landroidx/compose/runtime/saveable/d0;

    .line 27
    move-result-object v0

    .line 28
    invoke-interface {p0}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 31
    move-result-object v1

    .line 32
    sget-object v2, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 34
    invoke-virtual {v2}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 37
    move-result-object v2

    .line 38
    if-ne v1, v2, :cond_1

    .line 40
    new-instance v1, Landroidx/compose/material3/a0;

    .line 42
    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    .line 45
    invoke-interface {p0, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 48
    :cond_1
    check-cast v1, Lkotlin/jvm/functions/Function0;

    .line 50
    const/16 v2, 0x180

    .line 52
    invoke-static {p1, v0, v1, p0, v2}, Landroidx/compose/runtime/saveable/j;->l([Ljava/lang/Object;Landroidx/compose/runtime/saveable/d0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)Ljava/lang/Object;

    .line 55
    move-result-object p0

    .line 56
    check-cast p0, Landroidx/compose/material3/u1;

    .line 58
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 61
    move-result p1

    .line 62
    if-eqz p1, :cond_2

    .line 64
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 67
    :cond_2
    return-object p0
.end method

.method private static final c()Landroidx/compose/material3/u1;
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/material3/u1;

    .line 3
    invoke-direct {v0}, Landroidx/compose/material3/u1;-><init>()V

    .line 6
    return-object v0
.end method
