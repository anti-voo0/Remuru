.class public final Landroidx/compose/animation/w1;
.super Ljava/lang/Object;
.source "SharedElement.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSharedElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedElement.kt\nandroidx/compose/animation/SharedElement\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,203:1\n85#2:204\n117#2,2:205\n85#2:207\n117#2,2:208\n103#3:210\n35#3,5:211\n104#3:216\n35#3,5:217\n*S KotlinDebug\n*F\n+ 1 SharedElement.kt\nandroidx/compose/animation/SharedElement\n*L\n53#1:204\n53#1:205,2\n54#1:207\n54#1:208,2\n64#1:210\n64#1:211,5\n64#1:216\n73#1:217,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000f\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\r\u0010\u0008\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0000\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0000\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0011\u0010\u000cJ\u000f\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J\r\u0010\u0015\u001a\u00020\n\u00a2\u0006\u0004\u0008\u0015\u0010\u000cJ\u001d\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0018\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0015\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001c\u001a\u00020\u0018\u00a2\u0006\u0004\u0008\u001f\u0010\u001eR\u0017\u0010\u0002\u001a\u00020\u00018\u0006\u00a2\u0006\u000c\n\u0004\u0008 \u0010!\u001a\u0004\u0008\"\u0010#R\u0017\u0010\u0004\u001a\u00020\u00038\u0006\u00a2\u0006\u000c\n\u0004\u0008$\u0010%\u001a\u0004\u0008&\u0010\'R\u0014\u0010+\u001a\u00020(8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008)\u0010*R7\u00103\u001a\u0008\u0012\u0004\u0012\u00020\u00180,2\u000c\u0010-\u001a\u0008\u0012\u0004\u0012\u00020\u00180,8B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u001d\u0010.\u001a\u0004\u0008/\u00100\"\u0004\u00081\u00102R7\u00107\u001a\u0008\u0012\u0004\u0012\u00020\u00180,2\u000c\u0010-\u001a\u0008\u0012\u0004\u0012\u00020\u00180,8B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u00084\u0010.\u001a\u0004\u00085\u00100\"\u0004\u00086\u00102R \u0010=\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020:088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008;\u0010<R\u0016\u0010@\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008>\u0010?R\u001d\u0010F\u001a\u0008\u0012\u0004\u0012\u0002090A8\u0006\u00a2\u0006\u000c\n\u0004\u0008B\u0010C\u001a\u0004\u0008D\u0010ER \u0010H\u001a\u0008\u0012\u0004\u0012\u00020\n0A8\u0000X\u0080\u0004\u00a2\u0006\u000c\n\u0004\u0008\"\u0010C\u001a\u0004\u0008G\u0010ER\u0014\u0010\u0019\u001a\u00020I8@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\u0008J\u0010KR\u0017\u0010L\u001a\u0008\u0012\u0004\u0012\u00020\u00180,8F\u00a2\u0006\u0006\u001a\u0004\u0008>\u00100R\u0017\u0010M\u001a\u0008\u0012\u0004\u0012\u00020\u00180,8F\u00a2\u0006\u0006\u001a\u0004\u00084\u00100R\u0011\u0010N\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u0008B\u0010\tR\u0011\u0010O\u001a\u00020\u00078F\u00a2\u0006\u0006\u001a\u0004\u0008;\u0010\t\u00a8\u0006P"
    }
    d2 = {
        "Landroidx/compose/animation/w1;",
        "",
        "key",
        "Landroidx/compose/animation/c2;",
        "scope",
        "<init>",
        "(Ljava/lang/Object;Landroidx/compose/animation/c2;)V",
        "",
        "q",
        "()Z",
        "",
        "y",
        "()V",
        "Landroidx/compose/ui/unit/d0;",
        "velocity",
        "x",
        "(J)V",
        "p",
        "Lo0/j;",
        "w",
        "()Lo0/j;",
        "s",
        "Landroidx/compose/ui/layout/t2$a;",
        "placementScope",
        "Landroidx/compose/animation/x1;",
        "state",
        "r",
        "(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/animation/x1;)V",
        "sharedElementState",
        "d",
        "(Landroidx/compose/animation/x1;)V",
        "t",
        "a",
        "Ljava/lang/Object;",
        "i",
        "()Ljava/lang/Object;",
        "b",
        "Landroidx/compose/animation/c2;",
        "l",
        "()Landroidx/compose/animation/c2;",
        "Landroidx/compose/animation/g2;",
        "c",
        "Landroidx/compose/animation/g2;",
        "stateMachine",
        "",
        "<set-?>",
        "Landroidx/compose/runtime/e5;",
        "n",
        "()Ljava/util/List;",
        "u",
        "(Ljava/util/List;)V",
        "_allEntries",
        "e",
        "o",
        "v",
        "_enabledEntries",
        "Landroidx/compose/animation/core/c;",
        "Lo0/g;",
        "Landroidx/compose/animation/core/s;",
        "f",
        "Landroidx/compose/animation/core/c;",
        "momentumAnimation",
        "g",
        "Z",
        "animationSpecFinalized",
        "Lkotlin/Function0;",
        "h",
        "Lkotlin/jvm/functions/Function0;",
        "j",
        "()Lkotlin/jvm/functions/Function0;",
        "momentumAnimationOffset",
        "k",
        "observingVisibilityChange",
        "Landroidx/compose/animation/g2$a;",
        "m",
        "()Landroidx/compose/animation/g2$a;",
        "enabledEntries",
        "allEntries",
        "foundMatch",
        "boundsTransformIsActive",
        "animation"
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
        "SMAP\nSharedElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedElement.kt\nandroidx/compose/animation/SharedElement\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,203:1\n85#2:204\n117#2,2:205\n85#2:207\n117#2,2:208\n103#3:210\n35#3,5:211\n104#3:216\n35#3,5:217\n*S KotlinDebug\n*F\n+ 1 SharedElement.kt\nandroidx/compose/animation/SharedElement\n*L\n53#1:204\n53#1:205,2\n54#1:207\n54#1:208,2\n64#1:210\n64#1:211,5\n64#1:216\n73#1:217,5\n*E\n"
    }
.end annotation


# static fields
.field public static final j:I = 0x8


# instance fields
.field private final a:Ljava/lang/Object;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/animation/c2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final c:Landroidx/compose/animation/g2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final d:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final e:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroidx/compose/animation/core/c;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/animation/core/c<",
            "Lo0/g;",
            "Landroidx/compose/animation/core/s;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private g:Z

.field private final h:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lo0/g;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:Lkotlin/jvm/functions/Function0;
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


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Landroidx/compose/animation/c2;)V
    .locals 7
    .param p1    # Ljava/lang/Object;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/c2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/animation/w1;->a:Ljava/lang/Object;

    .line 6
    iput-object p2, p0, Landroidx/compose/animation/w1;->b:Landroidx/compose/animation/c2;

    .line 8
    new-instance p1, Landroidx/compose/animation/g2;

    .line 10
    invoke-direct {p1, p0}, Landroidx/compose/animation/g2;-><init>(Landroidx/compose/animation/w1;)V

    .line 13
    iput-object p1, p0, Landroidx/compose/animation/w1;->c:Landroidx/compose/animation/g2;

    .line 15
    sget-object p1, Lkotlin/collections/EmptyList;->a:Lkotlin/collections/EmptyList;

    .line 17
    const/4 p2, 0x0

    .line 18
    const/4 v0, 0x2

    .line 19
    invoke-static {p1, p2, v0, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 22
    move-result-object v1

    .line 23
    iput-object v1, p0, Landroidx/compose/animation/w1;->d:Landroidx/compose/runtime/e5;

    .line 25
    invoke-static {p1, p2, v0, p2}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 28
    move-result-object p1

    .line 29
    iput-object p1, p0, Landroidx/compose/animation/w1;->e:Landroidx/compose/runtime/e5;

    .line 31
    new-instance v0, Landroidx/compose/animation/core/c;

    .line 33
    sget-object p1, Lo0/g;->b:Lo0/g$a;

    .line 35
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 38
    invoke-static {}, Lo0/g;->c()J

    .line 41
    move-result-wide v1

    .line 42
    invoke-static {v1, v2}, Lo0/g;->d(J)Lo0/g;

    .line 45
    move-result-object v1

    .line 46
    invoke-static {p1}, Landroidx/compose/animation/core/v4;->R(Lo0/g$a;)Landroidx/compose/animation/core/b4;

    .line 49
    move-result-object v2

    .line 50
    const/16 v5, 0xc

    .line 52
    const/4 v6, 0x0

    .line 53
    const/4 v3, 0x0

    .line 54
    const/4 v4, 0x0

    .line 55
    invoke-direct/range {v0 .. v6}, Landroidx/compose/animation/core/c;-><init>(Ljava/lang/Object;Landroidx/compose/animation/core/b4;Ljava/lang/Object;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 58
    iput-object v0, p0, Landroidx/compose/animation/w1;->f:Landroidx/compose/animation/core/c;

    .line 60
    new-instance p1, Landroidx/compose/animation/w1$a;

    .line 62
    invoke-direct {p1, p0}, Landroidx/compose/animation/w1$a;-><init>(Landroidx/compose/animation/w1;)V

    .line 65
    iput-object p1, p0, Landroidx/compose/animation/w1;->h:Lkotlin/jvm/functions/Function0;

    .line 67
    new-instance p1, Landroidx/compose/animation/w1$b;

    .line 69
    invoke-direct {p1, p0}, Landroidx/compose/animation/w1$b;-><init>(Landroidx/compose/animation/w1;)V

    .line 72
    iput-object p1, p0, Landroidx/compose/animation/w1;->i:Lkotlin/jvm/functions/Function0;

    .line 74
    return-void
.end method

.method public static final synthetic a(Landroidx/compose/animation/w1;)Z
    .locals 0

    .prologue
    .line 1
    iget-boolean p0, p0, Landroidx/compose/animation/w1;->g:Z

    .line 3
    return p0
.end method

.method public static final synthetic b(Landroidx/compose/animation/w1;)Landroidx/compose/animation/core/c;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/animation/w1;->f:Landroidx/compose/animation/core/c;

    .line 3
    return-object p0
.end method

.method public static final synthetic c(Landroidx/compose/animation/w1;Z)V
    .locals 0

    .prologue
    .line 1
    iput-boolean p1, p0, Landroidx/compose/animation/w1;->g:Z

    .line 3
    return-void
.end method

.method private final n()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/animation/x1;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/w1;->d:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/List;

    .line 9
    return-object v0
.end method

.method private final o()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/animation/x1;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/w1;->e:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/List;

    .line 9
    return-object v0
.end method

.method private final u(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/compose/animation/x1;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/w1;->d:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method private final v(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Landroidx/compose/animation/x1;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/w1;->e:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/animation/x1;)V
    .locals 1
    .param p1    # Landroidx/compose/animation/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/animation/w1;->n()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/util/Collection;

    .line 7
    invoke-static {v0, p1}, Lkotlin/collections/CollectionsKt;->J4(Ljava/util/Collection;Ljava/lang/Object;)Ljava/util/List;

    .line 10
    move-result-object p1

    .line 11
    invoke-direct {p0, p1}, Landroidx/compose/animation/w1;->u(Ljava/util/List;)V

    .line 14
    invoke-virtual {p0}, Landroidx/compose/animation/w1;->y()V

    .line 17
    return-void
.end method

.method public final e()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/animation/x1;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/animation/w1;->n()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final f()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/w1;->c:Landroidx/compose/animation/g2;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/g2;->i()Landroidx/compose/animation/g2$a;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/animation/g2$a;->d()Z

    .line 10
    move-result v0

    .line 11
    return v0
.end method

.method public final g()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/animation/x1;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/animation/w1;->o()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public final h()Z
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/w1;->c:Landroidx/compose/animation/g2;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/g2;->i()Landroidx/compose/animation/g2$a;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/animation/g2$a;->b()Z

    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_1

    .line 13
    iget-object v0, p0, Landroidx/compose/animation/w1;->c:Landroidx/compose/animation/g2;

    .line 15
    invoke-virtual {v0}, Landroidx/compose/animation/g2;->i()Landroidx/compose/animation/g2$a;

    .line 18
    move-result-object v0

    .line 19
    invoke-virtual {v0}, Landroidx/compose/animation/g2$a;->d()Z

    .line 22
    move-result v0

    .line 23
    if-nez v0, :cond_1

    .line 25
    iget-object v0, p0, Landroidx/compose/animation/w1;->c:Landroidx/compose/animation/g2;

    .line 27
    invoke-virtual {v0}, Landroidx/compose/animation/g2;->d()Z

    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 33
    goto :goto_0

    .line 34
    :cond_0
    const/4 v0, 0x0

    .line 35
    return v0

    .line 36
    :cond_1
    :goto_0
    const/4 v0, 0x1

    .line 37
    return v0
.end method

.method public final i()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/w1;->a:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public final j()Lkotlin/jvm/functions/Function0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function0<",
            "Lo0/g;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/w1;->h:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object v0
.end method

.method public final k()Lkotlin/jvm/functions/Function0;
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
    iget-object v0, p0, Landroidx/compose/animation/w1;->i:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object v0
.end method

.method public final l()Landroidx/compose/animation/c2;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/w1;->b:Landroidx/compose/animation/c2;

    .line 3
    return-object v0
.end method

.method public final m()Landroidx/compose/animation/g2$a;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/w1;->c:Landroidx/compose/animation/g2;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/g2;->i()Landroidx/compose/animation/g2$a;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final p()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/w1;->c:Landroidx/compose/animation/g2;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/g2;->k()V

    .line 6
    return-void
.end method

.method public final q()Z
    .locals 5

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/animation/w1;->o()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    move-object v1, v0

    .line 6
    check-cast v1, Ljava/util/Collection;

    .line 8
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 11
    move-result v1

    .line 12
    const/4 v2, 0x0

    .line 13
    move v3, v2

    .line 14
    :goto_0
    if-ge v3, v1, :cond_1

    .line 16
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 19
    move-result-object v4

    .line 20
    check-cast v4, Landroidx/compose/animation/x1;

    .line 22
    invoke-virtual {v4}, Landroidx/compose/animation/x1;->d()Landroidx/compose/animation/t;

    .line 25
    move-result-object v4

    .line 26
    invoke-virtual {v4}, Landroidx/compose/animation/t;->l()Z

    .line 29
    move-result v4

    .line 30
    if-eqz v4, :cond_0

    .line 32
    const/4 v0, 0x1

    .line 33
    return v0

    .line 34
    :cond_0
    add-int/lit8 v3, v3, 0x1

    .line 36
    goto :goto_0

    .line 37
    :cond_1
    return v2
.end method

.method public final r(Landroidx/compose/ui/layout/t2$a;Landroidx/compose/animation/x1;)V
    .locals 13
    .param p1    # Landroidx/compose/ui/layout/t2$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/animation/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/w1;->c:Landroidx/compose/animation/g2;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/g2;->l()V

    .line 6
    iget-object v0, p0, Landroidx/compose/animation/w1;->c:Landroidx/compose/animation/g2;

    .line 8
    invoke-virtual {v0}, Landroidx/compose/animation/g2;->i()Landroidx/compose/animation/g2$a;

    .line 11
    move-result-object v0

    .line 12
    sget-object v1, Landroidx/compose/animation/j1;->b:Landroidx/compose/animation/j1;

    .line 14
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 17
    move-result v0

    .line 18
    if-nez v0, :cond_1

    .line 20
    invoke-virtual {p2}, Landroidx/compose/animation/x1;->u()Z

    .line 23
    move-result v0

    .line 24
    if-nez v0, :cond_0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    iget-object v0, p0, Landroidx/compose/animation/w1;->c:Landroidx/compose/animation/g2;

    .line 29
    invoke-virtual {v0}, Landroidx/compose/animation/g2;->i()Landroidx/compose/animation/g2$a;

    .line 32
    move-result-object v0

    .line 33
    invoke-virtual {p2}, Landroidx/compose/animation/x1;->d()Landroidx/compose/animation/t;

    .line 36
    move-result-object v1

    .line 37
    invoke-virtual {v1}, Landroidx/compose/animation/t;->h()Z

    .line 40
    move-result v1

    .line 41
    if-eqz v1, :cond_1

    .line 43
    invoke-virtual {v0}, Landroidx/compose/animation/g2$a;->b()Z

    .line 46
    move-result v0

    .line 47
    if-eqz v0, :cond_1

    .line 49
    invoke-virtual {p1}, Landroidx/compose/ui/layout/t2$a;->X()Landroidx/compose/ui/layout/j0;

    .line 52
    move-result-object v2

    .line 53
    if-eqz v2, :cond_1

    .line 55
    invoke-interface {v2}, Landroidx/compose/ui/layout/j0;->b()J

    .line 58
    move-result-wide v0

    .line 59
    invoke-static {v0, v1}, Landroidx/compose/ui/unit/w;->h(J)J

    .line 62
    move-result-wide v9

    .line 63
    invoke-virtual {p2}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 66
    move-result-object p1

    .line 67
    iget-object v1, p1, Landroidx/compose/animation/w1;->b:Landroidx/compose/animation/c2;

    .line 69
    invoke-virtual {p2}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 72
    move-result-object p1

    .line 73
    iget-object p1, p1, Landroidx/compose/animation/w1;->b:Landroidx/compose/animation/c2;

    .line 75
    invoke-virtual {p1}, Landroidx/compose/animation/c2;->k()Landroidx/compose/ui/layout/j0;

    .line 78
    move-result-object p1

    .line 79
    const-wide/16 v4, 0x0

    .line 81
    const/4 v6, 0x0

    .line 82
    const/4 v7, 0x6

    .line 83
    const/4 v8, 0x0

    .line 84
    move-object v3, v2

    .line 85
    move-object v2, p1

    .line 86
    invoke-static/range {v1 .. v8}, Landroidx/compose/ui/layout/b1;->Y(Landroidx/compose/ui/layout/b1;Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;JZILjava/lang/Object;)J

    .line 89
    move-result-wide v11

    .line 90
    move-object v2, v3

    .line 91
    invoke-virtual {p2}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 94
    move-result-object p1

    .line 95
    iget-object p1, p1, Landroidx/compose/animation/w1;->b:Landroidx/compose/animation/c2;

    .line 97
    invoke-virtual {p2}, Landroidx/compose/animation/x1;->m()Landroidx/compose/animation/w1;

    .line 100
    move-result-object p1

    .line 101
    iget-object p1, p1, Landroidx/compose/animation/w1;->b:Landroidx/compose/animation/c2;

    .line 103
    invoke-virtual {p1}, Landroidx/compose/animation/c2;->k()Landroidx/compose/ui/layout/j0;

    .line 106
    move-result-object v1

    .line 107
    const-wide/16 v3, 0x0

    .line 109
    const/4 v5, 0x0

    .line 110
    const/4 v6, 0x2

    .line 111
    const/4 v7, 0x0

    .line 112
    invoke-static/range {v1 .. v7}, Landroidx/compose/ui/layout/j0;->F0(Landroidx/compose/ui/layout/j0;Landroidx/compose/ui/layout/j0;JZILjava/lang/Object;)J

    .line 115
    move-result-wide p1

    .line 116
    iget-object v3, p0, Landroidx/compose/animation/w1;->c:Landroidx/compose/animation/g2;

    .line 118
    move-wide v4, v9

    .line 119
    move-wide v6, v11

    .line 120
    move-wide v8, p1

    .line 121
    invoke-virtual/range {v3 .. v9}, Landroidx/compose/animation/g2;->b(JJJ)V

    .line 124
    :cond_1
    :goto_0
    return-void
.end method

.method public final s()V
    .locals 2

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/animation/w1;->o()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 8
    move-result v0

    .line 9
    const/4 v1, 0x1

    .line 10
    if-le v0, v1, :cond_1

    .line 12
    invoke-direct {p0}, Landroidx/compose/animation/w1;->o()Ljava/util/List;

    .line 15
    move-result-object v0

    .line 16
    invoke-static {v0}, Landroidx/compose/animation/y1;->b(Ljava/util/List;)Z

    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_0

    .line 22
    goto :goto_0

    .line 23
    :cond_0
    return-void

    .line 24
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/compose/animation/w1;->c:Landroidx/compose/animation/g2;

    .line 26
    invoke-virtual {v0}, Landroidx/compose/animation/g2;->m()V

    .line 29
    return-void
.end method

.method public final t(Landroidx/compose/animation/x1;)V
    .locals 1
    .param p1    # Landroidx/compose/animation/x1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/animation/w1;->n()Ljava/util/List;

    .line 4
    move-result-object v0

    .line 5
    check-cast v0, Ljava/lang/Iterable;

    .line 7
    invoke-static {v0, p1}, Lkotlin/collections/CollectionsKt;->v4(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;

    .line 10
    move-result-object v0

    .line 11
    invoke-direct {p0, v0}, Landroidx/compose/animation/w1;->u(Ljava/util/List;)V

    .line 14
    invoke-direct {p0}, Landroidx/compose/animation/w1;->o()Ljava/util/List;

    .line 17
    move-result-object v0

    .line 18
    check-cast v0, Ljava/lang/Iterable;

    .line 20
    invoke-static {v0, p1}, Lkotlin/collections/CollectionsKt;->v4(Ljava/lang/Iterable;Ljava/lang/Object;)Ljava/util/List;

    .line 23
    move-result-object p1

    .line 24
    invoke-direct {p0, p1}, Landroidx/compose/animation/w1;->v(Ljava/util/List;)V

    .line 27
    invoke-virtual {p0}, Landroidx/compose/animation/w1;->y()V

    .line 30
    return-void
.end method

.method public final w()Lo0/j;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/w1;->c:Landroidx/compose/animation/g2;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/g2;->q()Lo0/j;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final x(J)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/w1;->b:Landroidx/compose/animation/c2;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/c2;->g()Lkotlinx/coroutines/r0;

    .line 6
    move-result-object v1

    .line 7
    new-instance v4, Landroidx/compose/animation/w1$c;

    .line 9
    const/4 v0, 0x0

    .line 10
    invoke-direct {v4, p0, p1, p2, v0}, Landroidx/compose/animation/w1$c;-><init>(Landroidx/compose/animation/w1;JLkotlin/coroutines/Continuation;)V

    .line 13
    const/4 v5, 0x3

    .line 14
    const/4 v6, 0x0

    .line 15
    const/4 v2, 0x0

    .line 16
    const/4 v3, 0x0

    .line 17
    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/i;->e(Lkotlinx/coroutines/r0;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/t0;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)Lkotlinx/coroutines/m2;

    .line 20
    return-void
.end method

.method public final y()V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/w1;->b:Landroidx/compose/animation/c2;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/c2;->q()Lkotlin/jvm/functions/Function0;

    .line 6
    move-result-object v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-interface {v0}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 12
    :cond_0
    invoke-direct {p0}, Landroidx/compose/animation/w1;->n()Ljava/util/List;

    .line 15
    move-result-object v0

    .line 16
    new-instance v1, Ljava/util/ArrayList;

    .line 18
    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 21
    move-object v2, v0

    .line 22
    check-cast v2, Ljava/util/Collection;

    .line 24
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 27
    move-result v2

    .line 28
    const/4 v3, 0x0

    .line 29
    move v4, v3

    .line 30
    :goto_0
    if-ge v3, v2, :cond_2

    .line 32
    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 35
    move-result-object v5

    .line 36
    check-cast v5, Landroidx/compose/animation/x1;

    .line 38
    invoke-virtual {v5}, Landroidx/compose/animation/x1;->u()Z

    .line 41
    move-result v6

    .line 42
    if-eqz v6, :cond_1

    .line 44
    invoke-interface {v1, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 47
    invoke-virtual {v5}, Landroidx/compose/animation/x1;->d()Landroidx/compose/animation/t;

    .line 50
    move-result-object v5

    .line 51
    invoke-virtual {v5}, Landroidx/compose/animation/t;->h()Z

    .line 54
    move-result v5

    .line 55
    if-eqz v5, :cond_1

    .line 57
    const/4 v4, 0x1

    .line 58
    :cond_1
    add-int/lit8 v3, v3, 0x1

    .line 60
    goto :goto_0

    .line 61
    :cond_2
    invoke-direct {p0, v1}, Landroidx/compose/animation/w1;->v(Ljava/util/List;)V

    .line 64
    iget-object v0, p0, Landroidx/compose/animation/w1;->c:Landroidx/compose/animation/g2;

    .line 66
    invoke-virtual {v0, v4}, Landroidx/compose/animation/g2;->a(Z)V

    .line 69
    return-void
.end method
