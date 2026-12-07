.class public final Landroidx/compose/foundation/i5;
.super Ljava/lang/Object;
.source "Overscroll.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nOverscroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Overscroll.kt\nandroidx/compose/foundation/OverscrollKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,396:1\n75#2:397\n1047#3,6:398\n*S KotlinDebug\n*F\n+ 1 Overscroll.kt\nandroidx/compose/foundation/OverscrollKt\n*L\n345#1:397\n346#1:398,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u001a\u0013\u0010\u0001\u001a\u00020\u0000*\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0001\u0010\u0002\u001a\u0013\u0010\u0003\u001a\u00020\u0000*\u00020\u0000H\u0007\u00a2\u0006\u0004\u0008\u0003\u0010\u0002\u001a\u001b\u0010\u0006\u001a\u00020\u0004*\u00020\u00042\u0008\u0010\u0005\u001a\u0004\u0018\u00010\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001a\u0011\u0010\u0008\u001a\u0004\u0018\u00010\u0000H\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\t\"\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\n8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0011"
    }
    d2 = {
        "Landroidx/compose/foundation/f5;",
        "g",
        "(Landroidx/compose/foundation/f5;)Landroidx/compose/foundation/f5;",
        "f",
        "Landroidx/compose/ui/g0;",
        "overscrollEffect",
        "d",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/f5;)Landroidx/compose/ui/g0;",
        "e",
        "(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/f5;",
        "Landroidx/compose/runtime/g6;",
        "Landroidx/compose/foundation/g5;",
        "a",
        "Landroidx/compose/runtime/g6;",
        "c",
        "()Landroidx/compose/runtime/g6;",
        "LocalOverscrollFactory",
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
        "SMAP\nOverscroll.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Overscroll.kt\nandroidx/compose/foundation/OverscrollKt\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,396:1\n75#2:397\n1047#3,6:398\n*S KotlinDebug\n*F\n+ 1 Overscroll.kt\nandroidx/compose/foundation/OverscrollKt\n*L\n345#1:397\n346#1:398,6\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Landroidx/compose/runtime/g6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/foundation/g5;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/h5;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    new-instance v1, Landroidx/compose/runtime/h1;

    .line 8
    invoke-direct {v1, v0}, Landroidx/compose/runtime/h1;-><init>(Lkotlin/jvm/functions/Function1;)V

    .line 11
    sput-object v1, Landroidx/compose/foundation/i5;->a:Landroidx/compose/runtime/g6;

    .line 13
    return-void
.end method

.method public static a(Landroidx/compose/runtime/s0;)Landroidx/compose/foundation/g5;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/v;->d(Landroidx/compose/runtime/s0;)Landroidx/compose/foundation/g5;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final b(Landroidx/compose/runtime/s0;)Landroidx/compose/foundation/g5;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/v;->d(Landroidx/compose/runtime/s0;)Landroidx/compose/foundation/g5;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static final c()Landroidx/compose/runtime/g6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/foundation/g5;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/i5;->a:Landroidx/compose/runtime/g6;

    .line 3
    return-object v0
.end method

.method public static final d(Landroidx/compose/ui/g0;Landroidx/compose/foundation/f5;)Landroidx/compose/ui/g0;
    .locals 2
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/f5;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    invoke-interface {p1}, Landroidx/compose/foundation/f5;->B()Landroidx/compose/ui/g0;

    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_1

    .line 9
    :cond_0
    sget-object v0, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 11
    :cond_1
    sget-object v1, Landroidx/compose/ui/g0;->O:Landroidx/compose/ui/g0$a;

    .line 13
    if-eq v0, v1, :cond_2

    .line 15
    goto :goto_0

    .line 16
    :cond_2
    new-instance v0, Landroidx/compose/foundation/j5;

    .line 18
    invoke-direct {v0, p1}, Landroidx/compose/foundation/j5;-><init>(Landroidx/compose/foundation/f5;)V

    .line 21
    :goto_0
    invoke-interface {p0, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 24
    move-result-object p0

    .line 25
    return-object p0
.end method

.method public static final e(Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/f5;
    .locals 3
    .param p0    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x3c42
        key = 0x10dd5ab0
        startOffset = 0x3b6d
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const v0, 0x10dd5ab0

    .line 4
    invoke-interface {p0, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v1

    .line 11
    if-eqz v1, :cond_0

    .line 13
    const/4 v1, -0x1

    .line 14
    const-string v2, "androidx.compose.foundation.rememberOverscrollEffect (Overscroll.kt:343)"

    .line 16
    invoke-static {v0, p1, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 19
    :cond_0
    sget-object p1, Landroidx/compose/foundation/i5;->a:Landroidx/compose/runtime/g6;

    .line 21
    invoke-interface {p0, p1}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Landroidx/compose/foundation/g5;

    .line 27
    if-nez p1, :cond_2

    .line 29
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 32
    move-result p1

    .line 33
    if-eqz p1, :cond_1

    .line 35
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 38
    :cond_1
    invoke-interface {p0}, Landroidx/compose/runtime/h0;->J()V

    .line 41
    const/4 p0, 0x0

    .line 42
    return-object p0

    .line 43
    :cond_2
    invoke-interface {p0, p1}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 46
    move-result v0

    .line 47
    invoke-interface {p0}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 50
    move-result-object v1

    .line 51
    if-nez v0, :cond_3

    .line 53
    sget-object v0, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 55
    invoke-virtual {v0}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 58
    move-result-object v0

    .line 59
    if-ne v1, v0, :cond_4

    .line 61
    :cond_3
    invoke-interface {p1}, Landroidx/compose/foundation/g5;->a()Landroidx/compose/foundation/f5;

    .line 64
    move-result-object v1

    .line 65
    invoke-interface {p0, v1}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 68
    :cond_4
    check-cast v1, Landroidx/compose/foundation/f5;

    .line 70
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 73
    move-result p1

    .line 74
    if-eqz p1, :cond_5

    .line 76
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 79
    :cond_5
    invoke-interface {p0}, Landroidx/compose/runtime/h0;->J()V

    .line 82
    return-object v1
.end method

.method public static final f(Landroidx/compose/foundation/f5;)Landroidx/compose/foundation/f5;
    .locals 3
    .param p0    # Landroidx/compose/foundation/f5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/c7;

    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    invoke-direct {v0, v1, v2, p0}, Landroidx/compose/foundation/c7;-><init>(ZZLandroidx/compose/foundation/f5;)V

    .line 8
    return-object v0
.end method

.method public static final g(Landroidx/compose/foundation/f5;)Landroidx/compose/foundation/f5;
    .locals 3
    .param p0    # Landroidx/compose/foundation/f5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/a9;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/c7;

    .line 3
    const/4 v1, 0x0

    .line 4
    const/4 v2, 0x1

    .line 5
    invoke-direct {v0, v1, v2, p0}, Landroidx/compose/foundation/c7;-><init>(ZZLandroidx/compose/foundation/f5;)V

    .line 8
    return-object v0
.end method
