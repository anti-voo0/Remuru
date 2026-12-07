.class public final Landroidx/compose/foundation/a4;
.super Ljava/lang/Object;
.source "Indication.kt"


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nIndication.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Indication.kt\nandroidx/compose/foundation/IndicationKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,348:1\n110#2:349\n1047#3,6:350\n*S KotlinDebug\n*F\n+ 1 Indication.kt\nandroidx/compose/foundation/IndicationKt\n*L\n182#1:349\n179#1:350,6\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0010\u000e\n\u0002\u0008\u0006\u001a#\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0008\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\"\u001d\u0010\u000c\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00078\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\t\u001a\u0004\u0008\n\u0010\u000b\"\u0014\u0010\u0010\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010\u000f\"\u0014\u0010\u0012\u001a\u00020\r8\u0002X\u0082T\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u000f\u00a8\u0006\u0013"
    }
    d2 = {
        "Landroidx/compose/ui/g0;",
        "Landroidx/compose/foundation/interaction/h;",
        "interactionSource",
        "Landroidx/compose/foundation/w3;",
        "indication",
        "e",
        "(Landroidx/compose/ui/g0;Landroidx/compose/foundation/interaction/h;Landroidx/compose/foundation/w3;)Landroidx/compose/ui/g0;",
        "Landroidx/compose/runtime/g6;",
        "a",
        "Landroidx/compose/runtime/g6;",
        "d",
        "()Landroidx/compose/runtime/g6;",
        "LocalIndication",
        "",
        "b",
        "Ljava/lang/String;",
        "RememberUpdatedInstanceDeprecationMessage",
        "c",
        "IndicationInstanceDeprecationMessage",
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
        "SMAP\nIndication.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Indication.kt\nandroidx/compose/foundation/IndicationKt\n+ 2 InspectableValue.kt\nandroidx/compose/ui/platform/InspectableValueKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,348:1\n110#2:349\n1047#3,6:350\n*S KotlinDebug\n*F\n+ 1 Indication.kt\nandroidx/compose/foundation/IndicationKt\n*L\n182#1:349\n179#1:350,6\n*E\n"
    }
.end annotation


# static fields
.field private static final a:Landroidx/compose/runtime/g6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/foundation/w3;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final c:Ljava/lang/String;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    const-string v0, "rememberUpdatedInstance has been deprecated - implementers should instead implement IndicationNodeFactory#create for improved performance and efficiency. Callers should check if the Indication is an IndicationNodeFactory, and call that API instead. For a migration guide and background information, please visit developer.android.com"

    sput-object v0, Landroidx/compose/foundation/a4;->b:Ljava/lang/String;

    const-string v0, "IndicationInstance has been deprecated along with the rememberUpdatedInstance that returns it. Indication implementations should instead use Modifier.Node APIs, and should be returned from IndicationNodeFactory#create. For a migration guide and background information, please visit developer.android.com"

    sput-object v0, Landroidx/compose/foundation/a4;->c:Ljava/lang/String;

    .line 1
    new-instance v0, Landroidx/compose/foundation/y3;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    const/4 v1, 0x1

    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-static {v2, v0, v1, v2}, Landroidx/compose/runtime/y0;->l(Landroidx/compose/runtime/r8;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Landroidx/compose/runtime/g6;

    .line 11
    move-result-object v0

    .line 12
    sput-object v0, Landroidx/compose/foundation/a4;->a:Landroidx/compose/runtime/g6;

    .line 14
    return-void
.end method

.method public static a()Landroidx/compose/foundation/w3;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/n2;->a:Landroidx/compose/foundation/n2;

    .line 3
    return-object v0
.end method

.method public static synthetic b(Landroidx/compose/foundation/w3;Landroidx/compose/foundation/interaction/h;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/a4;->f(Landroidx/compose/foundation/w3;Landroidx/compose/foundation/interaction/h;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final c()Landroidx/compose/foundation/w3;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/n2;->a:Landroidx/compose/foundation/n2;

    .line 3
    return-object v0
.end method

.method public static final d()Landroidx/compose/runtime/g6;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/g6<",
            "Landroidx/compose/foundation/w3;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/foundation/a4;->a:Landroidx/compose/runtime/g6;

    .line 3
    return-object v0
.end method

.method public static final e(Landroidx/compose/ui/g0;Landroidx/compose/foundation/interaction/h;Landroidx/compose/foundation/w3;)Landroidx/compose/ui/g0;
    .locals 2
    .param p0    # Landroidx/compose/ui/g0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p1    # Landroidx/compose/foundation/interaction/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/foundation/w3;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    if-nez p2, :cond_0

    .line 3
    return-object p0

    .line 4
    :cond_0
    instance-of v0, p2, Landroidx/compose/foundation/e4;

    .line 6
    if-eqz v0, :cond_1

    .line 8
    new-instance v0, Landroidx/compose/foundation/c4;

    .line 10
    check-cast p2, Landroidx/compose/foundation/e4;

    .line 12
    invoke-direct {v0, p1, p2}, Landroidx/compose/foundation/c4;-><init>(Landroidx/compose/foundation/interaction/h;Landroidx/compose/foundation/e4;)V

    .line 15
    invoke-interface {p0, v0}, Landroidx/compose/ui/g0;->w3(Landroidx/compose/ui/g0;)Landroidx/compose/ui/g0;

    .line 18
    move-result-object p0

    .line 19
    return-object p0

    .line 20
    :cond_1
    invoke-static {}, Landroidx/compose/ui/platform/l2;->e()Z

    .line 23
    move-result v0

    .line 24
    if-eqz v0, :cond_2

    .line 26
    new-instance v0, Landroidx/compose/foundation/a4$a;

    .line 28
    invoke-direct {v0, p1, p2}, Landroidx/compose/foundation/a4$a;-><init>(Landroidx/compose/foundation/interaction/h;Landroidx/compose/foundation/w3;)V

    .line 31
    goto :goto_0

    .line 32
    :cond_2
    invoke-static {}, Landroidx/compose/ui/platform/l2;->b()Lkotlin/jvm/functions/Function1;

    .line 35
    move-result-object v0

    .line 36
    :goto_0
    new-instance v1, Landroidx/compose/foundation/z3;

    .line 38
    invoke-direct {v1, p2, p1}, Landroidx/compose/foundation/z3;-><init>(Landroidx/compose/foundation/w3;Landroidx/compose/foundation/interaction/h;)V

    .line 41
    invoke-static {p0, v0, v1}, Landroidx/compose/ui/n;->f(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)Landroidx/compose/ui/g0;

    .line 44
    move-result-object p0

    .line 45
    return-object p0
.end method

.method private static final f(Landroidx/compose/foundation/w3;Landroidx/compose/foundation/interaction/h;Landroidx/compose/ui/g0;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/g0;
    .locals 2
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x236c
        key = -0x15193045
        startOffset = 0x22a5
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .prologue
    .line 1
    const p2, -0x15193045

    .line 4
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 7
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 13
    const/4 v0, -0x1

    .line 14
    const-string v1, "androidx.compose.foundation.indication.<anonymous> (Indication.kt:176)"

    .line 16
    invoke-static {p2, p4, v0, v1}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 19
    :cond_0
    const/4 p2, 0x0

    .line 20
    invoke-interface {p0, p1, p3, p2}, Landroidx/compose/foundation/w3;->b(Landroidx/compose/foundation/interaction/h;Landroidx/compose/runtime/h0;I)Landroidx/compose/foundation/x3;

    .line 23
    move-result-object p0

    .line 24
    invoke-interface {p3, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 27
    move-result p1

    .line 28
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->r0()Ljava/lang/Object;

    .line 31
    move-result-object p2

    .line 32
    if-nez p1, :cond_1

    .line 34
    sget-object p1, Landroidx/compose/runtime/h0;->a:Landroidx/compose/runtime/h0$a;

    .line 36
    invoke-virtual {p1}, Landroidx/compose/runtime/h0$a;->a()Ljava/lang/Object;

    .line 39
    move-result-object p1

    .line 40
    if-ne p2, p1, :cond_2

    .line 42
    :cond_1
    new-instance p2, Landroidx/compose/foundation/b4;

    .line 44
    invoke-direct {p2, p0}, Landroidx/compose/foundation/b4;-><init>(Landroidx/compose/foundation/x3;)V

    .line 47
    invoke-interface {p3, p2}, Landroidx/compose/runtime/h0;->h0(Ljava/lang/Object;)V

    .line 50
    :cond_2
    check-cast p2, Landroidx/compose/foundation/b4;

    .line 52
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 55
    move-result p0

    .line 56
    if-eqz p0, :cond_3

    .line 58
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 61
    :cond_3
    invoke-interface {p3}, Landroidx/compose/runtime/h0;->J()V

    .line 64
    return-object p2
.end method
