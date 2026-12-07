.class final Landroidx/compose/foundation/text/handwriting/d;
.super Landroidx/compose/ui/node/m;
.source "HandwritingDetector.android.kt"

# interfaces
.implements Landroidx/compose/ui/node/f2;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0015\u0012\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\'\u0010\u000e\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u000cH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R(\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0012\u0010\u0013\u001a\u0004\u0008\u0014\u0010\u0015\"\u0004\u0008\u0016\u0010\u0007R\u001b\u0010\u001c\u001a\u00020\u00178BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u0018\u0010\u0019\u001a\u0004\u0008\u001a\u0010\u001bR\u0017\u0010\"\u001a\u00020\u001d8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001e\u0010\u001f\u001a\u0004\u0008 \u0010!R\u0014\u0010&\u001a\u00020#8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008$\u0010%\u00a8\u0006\'"
    }
    d2 = {
        "Landroidx/compose/foundation/text/handwriting/d;",
        "Landroidx/compose/ui/node/m;",
        "Landroidx/compose/ui/node/f2;",
        "Lkotlin/Function0;",
        "",
        "callback",
        "<init>",
        "(Lkotlin/jvm/functions/Function0;)V",
        "Landroidx/compose/ui/input/pointer/s;",
        "pointerEvent",
        "Landroidx/compose/ui/input/pointer/u;",
        "pass",
        "Landroidx/compose/ui/unit/v;",
        "bounds",
        "f7",
        "(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V",
        "s4",
        "()V",
        "s",
        "Lkotlin/jvm/functions/Function0;",
        "uc",
        "()Lkotlin/jvm/functions/Function0;",
        "yc",
        "Landroidx/compose/foundation/text/input/internal/u;",
        "t",
        "Lkotlin/Lazy;",
        "vc",
        "()Landroidx/compose/foundation/text/input/internal/u;",
        "composeImm",
        "Landroidx/compose/foundation/text/handwriting/l;",
        "u",
        "Landroidx/compose/foundation/text/handwriting/l;",
        "wc",
        "()Landroidx/compose/foundation/text/handwriting/l;",
        "pointerInputNode",
        "Landroidx/compose/ui/node/p2;",
        "u3",
        "()J",
        "touchBoundsExpansion",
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


# instance fields
.field private s:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final t:Lkotlin/Lazy;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final u:Landroidx/compose/foundation/text/handwriting/l;
    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function0;)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/node/m;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/foundation/text/handwriting/d;->s:Lkotlin/jvm/functions/Function0;

    .line 6
    sget-object p1, Lkotlin/LazyThreadSafetyMode;->NONE:Lkotlin/LazyThreadSafetyMode;

    .line 8
    new-instance v0, Landroidx/compose/foundation/text/handwriting/b;

    .line 10
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/handwriting/b;-><init>(Landroidx/compose/foundation/text/handwriting/d;)V

    .line 13
    invoke-static {p1, v0}, Lkotlin/LazyKt;->b(Lkotlin/LazyThreadSafetyMode;Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 16
    move-result-object p1

    .line 17
    iput-object p1, p0, Landroidx/compose/foundation/text/handwriting/d;->t:Lkotlin/Lazy;

    .line 19
    new-instance p1, Landroidx/compose/foundation/text/handwriting/l;

    .line 21
    new-instance v0, Landroidx/compose/foundation/text/handwriting/c;

    .line 23
    invoke-direct {v0, p0}, Landroidx/compose/foundation/text/handwriting/c;-><init>(Landroidx/compose/foundation/text/handwriting/d;)V

    .line 26
    invoke-direct {p1, v0}, Landroidx/compose/foundation/text/handwriting/l;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 29
    invoke-virtual {p0, p1}, Landroidx/compose/ui/node/m;->gc(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/j;

    .line 32
    iput-object p1, p0, Landroidx/compose/foundation/text/handwriting/d;->u:Landroidx/compose/foundation/text/handwriting/l;

    .line 34
    return-void
.end method

.method public static synthetic rc(Landroidx/compose/foundation/text/handwriting/d;)Landroidx/compose/foundation/text/input/internal/u;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/handwriting/d;->tc(Landroidx/compose/foundation/text/handwriting/d;)Landroidx/compose/foundation/text/input/internal/u;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static synthetic sc(Landroidx/compose/foundation/text/handwriting/d;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/foundation/text/handwriting/d;->xc(Landroidx/compose/foundation/text/handwriting/d;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final tc(Landroidx/compose/foundation/text/handwriting/d;)Landroidx/compose/foundation/text/input/internal/u;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/l;->a(Landroidx/compose/ui/node/j;)Landroid/view/View;

    .line 4
    move-result-object p0

    .line 5
    invoke-static {p0}, Landroidx/compose/foundation/text/input/internal/c0;->b(Landroid/view/View;)Landroidx/compose/foundation/text/input/internal/u;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method private final vc()Landroidx/compose/foundation/text/input/internal/u;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/handwriting/d;->t:Lkotlin/Lazy;

    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/foundation/text/input/internal/u;

    .line 9
    return-object v0
.end method

.method private static final xc(Landroidx/compose/foundation/text/handwriting/d;)Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/handwriting/d;->s:Lkotlin/jvm/functions/Function0;

    .line 3
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 6
    invoke-direct {p0}, Landroidx/compose/foundation/text/handwriting/d;->vc()Landroidx/compose/foundation/text/input/internal/u;

    .line 9
    move-result-object p0

    .line 10
    invoke-interface {p0}, Landroidx/compose/foundation/text/input/internal/u;->i()V

    .line 13
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 15
    return-object p0
.end method


# virtual methods
.method public f7(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V
    .locals 1
    .param p1    # Landroidx/compose/ui/input/pointer/s;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/input/pointer/u;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/handwriting/d;->u:Landroidx/compose/foundation/text/handwriting/l;

    .line 3
    invoke-virtual {v0, p1, p2, p3, p4}, Landroidx/compose/foundation/text/handwriting/l;->f7(Landroidx/compose/ui/input/pointer/s;Landroidx/compose/ui/input/pointer/u;J)V

    .line 6
    return-void
.end method

.method public s4()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/handwriting/d;->u:Landroidx/compose/foundation/text/handwriting/l;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/handwriting/l;->s4()V

    .line 6
    return-void
.end method

.method public u3()J
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/handwriting/d;->u:Landroidx/compose/foundation/text/handwriting/l;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/foundation/text/handwriting/l;->u3()J

    .line 6
    move-result-wide v0

    .line 7
    return-wide v0
.end method

.method public final uc()Lkotlin/jvm/functions/Function0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/handwriting/d;->s:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object v0
.end method

.method public final wc()Landroidx/compose/foundation/text/handwriting/l;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/foundation/text/handwriting/d;->u:Landroidx/compose/foundation/text/handwriting/l;

    .line 3
    return-object v0
.end method

.method public final yc(Lkotlin/jvm/functions/Function0;)V
    .locals 0
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/foundation/text/handwriting/d;->s:Lkotlin/jvm/functions/Function0;

    .line 3
    return-void
.end method
