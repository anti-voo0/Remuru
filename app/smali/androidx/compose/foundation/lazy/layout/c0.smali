.class public final Landroidx/compose/foundation/lazy/layout/c0;
.super Ljava/lang/Object;
.source "LazyLayoutCacheWindow.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nLazyLayoutCacheWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutCacheWindow.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutCacheWindowKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,119:1\n118#2:120\n*S KotlinDebug\n*F\n+ 1 LazyLayoutCacheWindow.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutCacheWindowKt\n*L\n63#1:120\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0007\n\u0002\u0008\u0004\u001a#\u0010\u0004\u001a\u00020\u00032\u0008\u0008\u0002\u0010\u0001\u001a\u00020\u00002\u0008\u0008\u0002\u0010\u0002\u001a\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u001a#\u0010\t\u001a\u00020\u00032\u0008\u0008\u0003\u0010\u0007\u001a\u00020\u00062\u0008\u0008\u0003\u0010\u0008\u001a\u00020\u0006H\u0007\u00a2\u0006\u0004\u0008\t\u0010\u0005\u00a8\u0006\n"
    }
    d2 = {
        "Landroidx/compose/ui/unit/i;",
        "ahead",
        "behind",
        "Landroidx/compose/foundation/lazy/layout/b0;",
        "c",
        "(FF)Landroidx/compose/foundation/lazy/layout/b0;",
        "",
        "aheadFraction",
        "behindFraction",
        "a",
        "foundation"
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
        "SMAP\nLazyLayoutCacheWindow.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LazyLayoutCacheWindow.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutCacheWindowKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,119:1\n118#2:120\n*S KotlinDebug\n*F\n+ 1 LazyLayoutCacheWindow.kt\nandroidx/compose/foundation/lazy/layout/LazyLayoutCacheWindowKt\n*L\n63#1:120\n*E\n"
    }
.end annotation


# direct methods
.method public static final a(FF)Landroidx/compose/foundation/lazy/layout/b0;
    .locals 1
    .param p0    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
        .end annotation
    .end param
    .param p1    # F
        .annotation build Landroidx/annotation/x;
            from = 0.0
        .end annotation
    .end param
    .annotation build Landroidx/compose/foundation/w2;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/lazy/layout/o;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/lazy/layout/o;-><init>(FF)V

    .line 6
    return-object v0
.end method

.method public static b(FFILjava/lang/Object;)Landroidx/compose/foundation/lazy/layout/b0;
    .locals 1

    .prologue
    .line 1
    and-int/lit8 p3, p2, 0x1

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p3, :cond_0

    .line 6
    move p0, v0

    .line 7
    :cond_0
    and-int/lit8 p2, p2, 0x2

    .line 9
    if-eqz p2, :cond_1

    .line 11
    move p1, v0

    .line 12
    :cond_1
    new-instance p2, Landroidx/compose/foundation/lazy/layout/o;

    .line 14
    invoke-direct {p2, p0, p1}, Landroidx/compose/foundation/lazy/layout/o;-><init>(FF)V

    .line 17
    return-object p2
.end method

.method public static final c(FF)Landroidx/compose/foundation/lazy/layout/b0;
    .locals 2
    .annotation build Landroidx/compose/foundation/w2;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/lazy/layout/m;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, p0, p1, v1}, Landroidx/compose/foundation/lazy/layout/m;-><init>(FFLkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 7
    return-object v0
.end method

.method public static d(FFILjava/lang/Object;)Landroidx/compose/foundation/lazy/layout/b0;
    .locals 1

    .prologue
    .line 1
    and-int/lit8 p3, p2, 0x1

    .line 3
    const/4 v0, 0x0

    .line 4
    if-eqz p3, :cond_0

    .line 6
    int-to-float p0, v0

    .line 7
    :cond_0
    and-int/lit8 p2, p2, 0x2

    .line 9
    if-eqz p2, :cond_1

    .line 11
    int-to-float p1, v0

    .line 12
    :cond_1
    invoke-static {p0, p1}, Landroidx/compose/foundation/lazy/layout/c0;->c(FF)Landroidx/compose/foundation/lazy/layout/b0;

    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
