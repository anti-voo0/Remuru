.class public final Landroidx/compose/foundation/text/contextmenu/provider/c;
.super Ljava/lang/Object;
.source "BasicTextContextMenuProvider.kt"

# interfaces
.implements Landroidx/compose/foundation/text/contextmenu/provider/l;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/foundation/text/contextmenu/provider/c$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBasicTextContextMenuProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTextContextMenuProvider.kt\nandroidx/compose/foundation/text/contextmenu/provider/BasicTextContextMenuProvider\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,160:1\n85#2:161\n117#2,2:162\n*S KotlinDebug\n*F\n+ 1 BasicTextContextMenuProvider.kt\nandroidx/compose/foundation/text/contextmenu/provider/BasicTextContextMenuProvider\n*L\n123#1:161\n123#1:162,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0001\u0018\u00002\u00020\u0001:\u0001\u0011B_\u0012V\u0010\u000e\u001aR\u0012\u0013\u0012\u00110\u0003\u00a2\u0006\u000c\u0008\u0004\u0012\u0008\u0008\u0005\u0012\u0004\u0008\u0008(\u0006\u0012\u0013\u0012\u00110\u0007\u00a2\u0006\u000c\u0008\u0004\u0012\u0008\u0008\u0005\u0012\u0004\u0008\u0008(\u0008\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\u000c\u0008\u0004\u0012\u0008\u0008\u0005\u0012\u0004\u0008\u0008(\u000b\u0012\u0004\u0012\u00020\u000c0\u0002\u00a2\u0006\u0002\u0008\r\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\u000c2\u0006\u0010\u0008\u001a\u00020\u0007H\u0096@\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001d\u0010\u0013\u001a\u00020\u000c2\u000c\u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\n0\tH\u0007\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u0015\u0010\u0016Rd\u0010\u000e\u001aR\u0012\u0013\u0012\u00110\u0003\u00a2\u0006\u000c\u0008\u0004\u0012\u0008\u0008\u0005\u0012\u0004\u0008\u0008(\u0006\u0012\u0013\u0012\u00110\u0007\u00a2\u0006\u000c\u0008\u0004\u0012\u0008\u0008\u0005\u0012\u0004\u0008\u0008(\u0008\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\n0\t\u00a2\u0006\u000c\u0008\u0004\u0012\u0008\u0008\u0005\u0012\u0004\u0008\u0008(\u000b\u0012\u0004\u0012\u00020\u000c0\u0002\u00a2\u0006\u0002\u0008\r8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010\u0017R\u0014\u0010\u001b\u001a\u00020\u00188\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR7\u0010\u0006\u001a\u0008\u0018\u00010\u001cR\u00020\u00002\u000c\u0010\u001d\u001a\u0008\u0018\u00010\u001cR\u00020\u00008B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u001e\u0010\u001f\u001a\u0004\u0008 \u0010!\"\u0004\u0008\"\u0010#\u00a8\u0006$"
    }
    d2 = {
        "Landroidx/compose/foundation/text/contextmenu/provider/c;",
        "Landroidx/compose/foundation/text/contextmenu/provider/l;",
        "Lkotlin/Function3;",
        "La0/h;",
        "Lkotlin/ParameterName;",
        "name",
        "session",
        "Landroidx/compose/foundation/text/contextmenu/provider/k;",
        "dataProvider",
        "Lkotlin/Function0;",
        "Landroidx/compose/ui/layout/j0;",
        "anchorLayoutCoordinates",
        "",
        "Landroidx/compose/runtime/q;",
        "contextMenuBlock",
        "<init>",
        "(Lkotlin/jvm/functions/Function5;)V",
        "a",
        "(Landroidx/compose/foundation/text/contextmenu/provider/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "d",
        "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V",
        "h",
        "()V",
        "Lkotlin/jvm/functions/Function5;",
        "Landroidx/compose/foundation/a5;",
        "b",
        "Landroidx/compose/foundation/a5;",
        "mutatorMutex",
        "Landroidx/compose/foundation/text/contextmenu/provider/c$a;",
        "<set-?>",
        "c",
        "Landroidx/compose/runtime/e5;",
        "i",
        "()Landroidx/compose/foundation/text/contextmenu/provider/c$a;",
        "j",
        "(Landroidx/compose/foundation/text/contextmenu/provider/c$a;)V",
        "foundation"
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
        "SMAP\nBasicTextContextMenuProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BasicTextContextMenuProvider.kt\nandroidx/compose/foundation/text/contextmenu/provider/BasicTextContextMenuProvider\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,160:1\n85#2:161\n117#2,2:162\n*S KotlinDebug\n*F\n+ 1 BasicTextContextMenuProvider.kt\nandroidx/compose/foundation/text/contextmenu/provider/BasicTextContextMenuProvider\n*L\n123#1:161\n123#1:162,2\n*E\n"
    }
.end annotation


# static fields
.field public static final d:I


# instance fields
.field private final a:Lkotlin/jvm/functions/Function5;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function5<",
            "La0/h;",
            "Landroidx/compose/foundation/text/contextmenu/provider/k;",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/compose/ui/layout/j0;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/foundation/a5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/runtime/e5;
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

.method public constructor <init>(Lkotlin/jvm/functions/Function5;)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function5;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function5<",
            "-",
            "La0/h;",
            "-",
            "Landroidx/compose/foundation/text/contextmenu/provider/k;",
            "-",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/compose/ui/layout/j0;",
            ">;-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/provider/c;->a:Lkotlin/jvm/functions/Function5;

    .line 6
    new-instance p1, Landroidx/compose/foundation/a5;

    .line 8
    invoke-direct {p1}, Landroidx/compose/foundation/a5;-><init>()V

    .line 11
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/provider/c;->b:Landroidx/compose/foundation/a5;

    .line 13
    const/4 p1, 0x0

    .line 14
    const/4 v0, 0x2

    .line 15
    invoke-static {p1, p1, v0, p1}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 18
    move-result-object p1

    .line 19
    iput-object p1, p0, Landroidx/compose/foundation/text/contextmenu/provider/c;->c:Landroidx/compose/runtime/e5;

    .line 21
    return-void
.end method

.method public static synthetic b(Landroidx/compose/foundation/text/contextmenu/provider/c;Lkotlin/jvm/functions/Function0;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/contextmenu/provider/c;->f(Landroidx/compose/foundation/text/contextmenu/provider/c;Lkotlin/jvm/functions/Function0;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic c(Landroidx/compose/foundation/text/contextmenu/provider/c;Lkotlin/jvm/functions/Function0;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/contextmenu/provider/c;->e(Landroidx/compose/foundation/text/contextmenu/provider/c;Lkotlin/jvm/functions/Function0;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final e(Landroidx/compose/foundation/text/contextmenu/provider/c;Lkotlin/jvm/functions/Function0;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    or-int/lit8 p2, p2, 0x1

    .line 3
    invoke-static {p2}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result p2

    .line 7
    invoke-virtual {p0, p1, p3, p2}, Landroidx/compose/foundation/text/contextmenu/provider/c;->d(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method private static final f(Landroidx/compose/foundation/text/contextmenu/provider/c;Lkotlin/jvm/functions/Function0;ILandroidx/compose/runtime/h0;I)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    or-int/lit8 p2, p2, 0x1

    .line 3
    invoke-static {p2}, Landroidx/compose/runtime/n6;->a(I)I

    .line 6
    move-result p2

    .line 7
    invoke-virtual {p0, p1, p3, p2}, Landroidx/compose/foundation/text/contextmenu/provider/c;->d(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method public static final synthetic g(Landroidx/compose/foundation/text/contextmenu/provider/c;Landroidx/compose/foundation/text/contextmenu/provider/c$a;)V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/foundation/text/contextmenu/provider/c;->j(Landroidx/compose/foundation/text/contextmenu/provider/c$a;)V

    .line 4
    return-void
.end method

.method private final i()Landroidx/compose/foundation/text/contextmenu/provider/c$a;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/provider/c;->c:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/foundation/text/contextmenu/provider/c$a;

    .line 9
    return-object v0
.end method

.method private final j(Landroidx/compose/foundation/text/contextmenu/provider/c$a;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/contextmenu/provider/c;->c:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method


# virtual methods
.method public a(Landroidx/compose/foundation/text/contextmenu/provider/k;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 7
    .param p1    # Landroidx/compose/foundation/text/contextmenu/provider/k;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/foundation/text/contextmenu/provider/k;",
            "Lkotlin/coroutines/Continuation<",
            "-",
            "Lkotlin/Unit;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/foundation/text/contextmenu/provider/c$a;

    .line 3
    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/text/contextmenu/provider/c$a;-><init>(Landroidx/compose/foundation/text/contextmenu/provider/c;Landroidx/compose/foundation/text/contextmenu/provider/k;)V

    .line 6
    iget-object v1, p0, Landroidx/compose/foundation/text/contextmenu/provider/c;->b:Landroidx/compose/foundation/a5;

    .line 8
    new-instance v3, Landroidx/compose/foundation/text/contextmenu/provider/c$b;

    .line 10
    const/4 p1, 0x0

    .line 11
    invoke-direct {v3, p0, v0, p1}, Landroidx/compose/foundation/text/contextmenu/provider/c$b;-><init>(Landroidx/compose/foundation/text/contextmenu/provider/c;Landroidx/compose/foundation/text/contextmenu/provider/c$a;Lkotlin/coroutines/Continuation;)V

    .line 14
    const/4 v5, 0x1

    .line 15
    const/4 v6, 0x0

    .line 16
    const/4 v2, 0x0

    .line 17
    move-object v4, p2

    .line 18
    invoke-static/range {v1 .. v6}, Landroidx/compose/foundation/a5;->e(Landroidx/compose/foundation/a5;Landroidx/compose/foundation/z4;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;ILjava/lang/Object;)Ljava/lang/Object;

    .line 21
    move-result-object p1

    .line 22
    sget-object p2, Lkotlin/coroutines/intrinsics/CoroutineSingletons;->COROUTINE_SUSPENDED:Lkotlin/coroutines/intrinsics/CoroutineSingletons;

    .line 24
    if-ne p1, p2, :cond_0

    .line 26
    return-object p1

    .line 27
    :cond_0
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 29
    return-object p1
.end method

.method public final d(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/h0;I)V
    .locals 7
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/internal/k0;
        endOffset = 0x158e
        key = 0x2b25d11e
        startOffset = 0x14cc
    .end annotation

    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "+",
            "Landroidx/compose/ui/layout/j0;",
            ">;",
            "Landroidx/compose/runtime/h0;",
            "I)V"
        }
    .end annotation

    .prologue
    .line 1
    const v0, 0x2b25d11e

    .line 4
    invoke-interface {p2, v0}, Landroidx/compose/runtime/h0;->a0(I)Landroidx/compose/runtime/h0;

    .line 7
    move-result-object v5

    .line 8
    and-int/lit8 p2, p3, 0x6

    .line 10
    if-nez p2, :cond_1

    .line 12
    invoke-interface {v5, p1}, Landroidx/compose/runtime/h0;->t0(Ljava/lang/Object;)Z

    .line 15
    move-result p2

    .line 16
    if-eqz p2, :cond_0

    .line 18
    const/4 p2, 0x4

    .line 19
    goto :goto_0

    .line 20
    :cond_0
    const/4 p2, 0x2

    .line 21
    :goto_0
    or-int/2addr p2, p3

    .line 22
    goto :goto_1

    .line 23
    :cond_1
    move p2, p3

    .line 24
    :goto_1
    and-int/lit8 v1, p3, 0x30

    .line 26
    if-nez v1, :cond_3

    .line 28
    invoke-interface {v5, p0}, Landroidx/compose/runtime/h0;->M(Ljava/lang/Object;)Z

    .line 31
    move-result v1

    .line 32
    if-eqz v1, :cond_2

    .line 34
    const/16 v1, 0x20

    .line 36
    goto :goto_2

    .line 37
    :cond_2
    const/16 v1, 0x10

    .line 39
    :goto_2
    or-int/2addr p2, v1

    .line 40
    :cond_3
    and-int/lit8 v1, p2, 0x13

    .line 42
    const/16 v2, 0x12

    .line 44
    if-eq v1, v2, :cond_4

    .line 46
    const/4 v1, 0x1

    .line 47
    goto :goto_3

    .line 48
    :cond_4
    const/4 v1, 0x0

    .line 49
    :goto_3
    and-int/lit8 v2, p2, 0x1

    .line 51
    invoke-interface {v5, v1, v2}, Landroidx/compose/runtime/h0;->r(ZI)Z

    .line 54
    move-result v1

    .line 55
    if-eqz v1, :cond_8

    .line 57
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 60
    move-result v1

    .line 61
    if-eqz v1, :cond_5

    .line 63
    const/4 v1, -0x1

    .line 64
    const-string v2, "androidx.compose.foundation.text.contextmenu.provider.BasicTextContextMenuProvider.ContextMenu (BasicTextContextMenuProvider.kt:137)"

    .line 66
    invoke-static {v0, p2, v1, v2}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 69
    :cond_5
    invoke-direct {p0}, Landroidx/compose/foundation/text/contextmenu/provider/c;->i()Landroidx/compose/foundation/text/contextmenu/provider/c$a;

    .line 72
    move-result-object v2

    .line 73
    if-nez v2, :cond_7

    .line 75
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 78
    move-result p2

    .line 79
    if-eqz p2, :cond_6

    .line 81
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 84
    :cond_6
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 87
    move-result-object p2

    .line 88
    if-eqz p2, :cond_a

    .line 90
    new-instance v0, Landroidx/compose/foundation/text/contextmenu/provider/a;

    .line 92
    invoke-direct {v0, p0, p1, p3}, Landroidx/compose/foundation/text/contextmenu/provider/a;-><init>(Landroidx/compose/foundation/text/contextmenu/provider/c;Lkotlin/jvm/functions/Function0;I)V

    .line 95
    check-cast p2, Landroidx/compose/runtime/m6;

    .line 97
    invoke-virtual {p2, v0}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 100
    return-void

    .line 101
    :cond_7
    iget-object v1, p0, Landroidx/compose/foundation/text/contextmenu/provider/c;->a:Lkotlin/jvm/functions/Function5;

    .line 103
    invoke-virtual {v2}, Landroidx/compose/foundation/text/contextmenu/provider/c$a;->b()Landroidx/compose/foundation/text/contextmenu/provider/k;

    .line 106
    move-result-object v3

    .line 107
    shl-int/lit8 p2, p2, 0x6

    .line 109
    and-int/lit16 p2, p2, 0x380

    .line 111
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 114
    move-result-object v6

    .line 115
    move-object v4, p1

    .line 116
    invoke-interface/range {v1 .. v6}, Lkotlin/jvm/functions/Function5;->v(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 119
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 122
    move-result p1

    .line 123
    if-eqz p1, :cond_9

    .line 125
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 128
    goto :goto_4

    .line 129
    :cond_8
    move-object v4, p1

    .line 130
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->E()V

    .line 133
    :cond_9
    :goto_4
    invoke-interface {v5}, Landroidx/compose/runtime/h0;->c0()Landroidx/compose/runtime/o7;

    .line 136
    move-result-object p1

    .line 137
    if-eqz p1, :cond_a

    .line 139
    new-instance p2, Landroidx/compose/foundation/text/contextmenu/provider/b;

    .line 141
    invoke-direct {p2, p0, v4, p3}, Landroidx/compose/foundation/text/contextmenu/provider/b;-><init>(Landroidx/compose/foundation/text/contextmenu/provider/c;Lkotlin/jvm/functions/Function0;I)V

    .line 144
    check-cast p1, Landroidx/compose/runtime/m6;

    .line 146
    invoke-virtual {p1, p2}, Landroidx/compose/runtime/m6;->a(Lkotlin/jvm/functions/Function2;)V

    .line 149
    :cond_a
    return-void
.end method

.method public final h()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/foundation/text/contextmenu/provider/c;->i()Landroidx/compose/foundation/text/contextmenu/provider/c$a;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/foundation/text/contextmenu/provider/c$a;->close()V

    .line 10
    :cond_0
    return-void
.end method
