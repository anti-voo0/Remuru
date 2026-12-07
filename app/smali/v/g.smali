.class public final Lv/g;
.super Landroidx/compose/ui/node/m;
.source "ReceiveContent.kt"

# interfaces
.implements Landroidx/compose/ui/modifier/j;
.implements Landroidx/compose/ui/node/h;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\t\u0010\u0007R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\n\u0010\u000b\u001a\u0004\u0008\u000c\u0010\r\"\u0004\u0008\u000e\u0010\u0007R\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011R\u001a\u0010\u0018\u001a\u00020\u00138\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0014\u0010\u0015\u001a\u0004\u0008\u0016\u0010\u0017\u00a8\u0006\u0019"
    }
    d2 = {
        "Lv/g;",
        "Landroidx/compose/ui/node/m;",
        "Landroidx/compose/ui/modifier/j;",
        "Landroidx/compose/ui/node/h;",
        "Lv/e;",
        "receiveContentListener",
        "<init>",
        "(Lv/e;)V",
        "",
        "vc",
        "s",
        "Lv/e;",
        "tc",
        "()Lv/e;",
        "uc",
        "Landroidx/compose/foundation/content/internal/c;",
        "t",
        "Landroidx/compose/foundation/content/internal/c;",
        "receiveContentConfiguration",
        "Landroidx/compose/ui/modifier/i;",
        "u",
        "Landroidx/compose/ui/modifier/i;",
        "V1",
        "()Landroidx/compose/ui/modifier/i;",
        "providedValues",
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


# static fields
.field public static final v:I = 0x8


# instance fields
.field private s:Lv/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final t:Landroidx/compose/foundation/content/internal/c;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final u:Landroidx/compose/ui/modifier/i;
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

.method public constructor <init>(Lv/e;)V
    .locals 2
    .param p1    # Lv/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/m;-><init>()V

    .line 4
    iput-object p1, p0, Lv/g;->s:Lv/e;

    .line 6
    new-instance p1, Landroidx/compose/foundation/content/internal/b;

    .line 8
    invoke-direct {p1, p0}, Landroidx/compose/foundation/content/internal/b;-><init>(Lv/g;)V

    .line 11
    iput-object p1, p0, Lv/g;->t:Landroidx/compose/foundation/content/internal/c;

    .line 13
    invoke-static {}, Landroidx/compose/foundation/content/internal/f;->c()Landroidx/compose/ui/modifier/p;

    .line 16
    move-result-object v0

    .line 17
    new-instance v1, Lkotlin/Pair;

    .line 19
    invoke-direct {v1, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 22
    invoke-static {v1}, Landroidx/compose/ui/modifier/k;->d(Lkotlin/Pair;)Landroidx/compose/ui/modifier/i;

    .line 25
    move-result-object v0

    .line 26
    iput-object v0, p0, Lv/g;->u:Landroidx/compose/ui/modifier/i;

    .line 28
    new-instance v0, Lv/f;

    .line 30
    invoke-direct {v0, p0}, Lv/f;-><init>(Lv/g;)V

    .line 33
    invoke-static {p1, v0}, Landroidx/compose/foundation/content/internal/h;->b(Landroidx/compose/foundation/content/internal/c;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/draganddrop/k;

    .line 36
    move-result-object p1

    .line 37
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    .line 40
    return-void
.end method

.method public static rc(Lv/g;Landroidx/compose/ui/draganddrop/c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/content/internal/a;->b(Landroidx/compose/ui/node/j;Landroidx/compose/ui/draganddrop/c;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method

.method private static final sc(Lv/g;Landroidx/compose/ui/draganddrop/c;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Landroidx/compose/foundation/content/internal/a;->b(Landroidx/compose/ui/node/j;Landroidx/compose/ui/draganddrop/c;)V

    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 6
    return-object p0
.end method


# virtual methods
.method public V1()Landroidx/compose/ui/modifier/i;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lv/g;->u:Landroidx/compose/ui/modifier/i;

    .line 3
    return-object v0
.end method

.method public final tc()Lv/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lv/g;->s:Lv/e;

    .line 3
    return-object v0
.end method

.method public final uc(Lv/e;)V
    .locals 0
    .param p1    # Lv/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lv/g;->s:Lv/e;

    .line 3
    return-void
.end method

.method public final vc(Lv/e;)V
    .locals 0
    .param p1    # Lv/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Lv/g;->s:Lv/e;

    .line 3
    return-void
.end method
