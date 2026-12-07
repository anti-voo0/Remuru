.class public final Landroidx/compose/ui/platform/s4;
.super Ljava/lang/Object;
.source "SemanticsUtils.android.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSemanticsUtils.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsUtils.android.kt\nandroidx/compose/ui/platform/SemanticsNodeCopy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n*L\n1#1,125:1\n35#2,3:126\n39#2:130\n425#3:129\n*S KotlinDebug\n*F\n+ 1 SemanticsUtils.android.kt\nandroidx/compose/ui/platform/SemanticsNodeCopy\n*L\n48#1:126,3\n48#1:130\n49#1:129\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u0017\u0010\u000e\u001a\u00020\t8\u0006\u00a2\u0006\u000c\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u000c\u0010\rR\u0017\u0010\u0012\u001a\u00020\u000f8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\u0010\u001a\u0004\u0008\n\u0010\u0011\u00a8\u0006\u0013"
    }
    d2 = {
        "Landroidx/compose/ui/platform/s4;",
        "",
        "Landroidx/compose/ui/semantics/z;",
        "semanticsNode",
        "Landroidx/collection/q0;",
        "Landroidx/compose/ui/semantics/b0;",
        "currentSemanticsNodes",
        "<init>",
        "(Landroidx/compose/ui/semantics/z;Landroidx/collection/q0;)V",
        "Landroidx/compose/ui/semantics/s;",
        "a",
        "Landroidx/compose/ui/semantics/s;",
        "b",
        "()Landroidx/compose/ui/semantics/s;",
        "unmergedConfig",
        "Landroidx/collection/b2;",
        "Landroidx/collection/b2;",
        "()Landroidx/collection/b2;",
        "children",
        "ui"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nSemanticsUtils.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticsUtils.android.kt\nandroidx/compose/ui/platform/SemanticsNodeCopy\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n*L\n1#1,125:1\n35#2,3:126\n39#2:130\n425#3:129\n*S KotlinDebug\n*F\n+ 1 SemanticsUtils.android.kt\nandroidx/compose/ui/platform/SemanticsNodeCopy\n*L\n48#1:126,3\n48#1:130\n49#1:129\n*E\n"
    }
.end annotation


# static fields
.field public static final c:I = 0x8


# instance fields
.field private final a:Landroidx/compose/ui/semantics/s;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/collection/b2;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/ui/semantics/z;Landroidx/collection/q0;)V
    .locals 4
    .param p1    # Landroidx/compose/ui/semantics/z;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/collection/q0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/semantics/z;",
            "Landroidx/collection/q0<",
            "Landroidx/compose/ui/semantics/b0;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->G()Landroidx/compose/ui/semantics/s;

    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Landroidx/compose/ui/platform/s4;->a:Landroidx/compose/ui/semantics/s;

    .line 10
    invoke-virtual {p1}, Landroidx/compose/ui/semantics/z;->B()Ljava/util/List;

    .line 13
    move-result-object p1

    .line 14
    new-instance v0, Landroidx/collection/b2;

    .line 16
    invoke-interface {p1}, Ljava/util/List;->size()I

    .line 19
    move-result v1

    .line 20
    invoke-direct {v0, v1}, Landroidx/collection/b2;-><init>(I)V

    .line 23
    iput-object v0, p0, Landroidx/compose/ui/platform/s4;->b:Landroidx/collection/b2;

    .line 25
    move-object v0, p1

    .line 26
    check-cast v0, Ljava/util/Collection;

    .line 28
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 31
    move-result v0

    .line 32
    const/4 v1, 0x0

    .line 33
    :goto_0
    if-ge v1, v0, :cond_1

    .line 35
    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Landroidx/compose/ui/semantics/z;

    .line 41
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/z;->s()I

    .line 44
    move-result v3

    .line 45
    invoke-virtual {p2, v3}, Landroidx/collection/q0;->e(I)Z

    .line 48
    move-result v3

    .line 49
    if-eqz v3, :cond_0

    .line 51
    iget-object v3, p0, Landroidx/compose/ui/platform/s4;->b:Landroidx/collection/b2;

    .line 53
    invoke-virtual {v2}, Landroidx/compose/ui/semantics/z;->s()I

    .line 56
    move-result v2

    .line 57
    invoke-virtual {v3, v2}, Landroidx/collection/b2;->G(I)Z

    .line 60
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 62
    goto :goto_0

    .line 63
    :cond_1
    return-void
.end method


# virtual methods
.method public final a()Landroidx/collection/b2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/s4;->b:Landroidx/collection/b2;

    .line 3
    return-object v0
.end method

.method public final b()Landroidx/compose/ui/semantics/s;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/s4;->a:Landroidx/compose/ui/semantics/s;

    .line 3
    return-object v0
.end method
