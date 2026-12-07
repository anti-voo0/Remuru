.class public final Landroidx/compose/animation/g2;
.super Ljava/lang/Object;
.source "SharedTransitionStateMachine.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/animation/g2$a;,
        Landroidx/compose/animation/g2$b;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nSharedTransitionStateMachine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionStateMachine.kt\nandroidx/compose/animation/SharedTransitionStateMachine\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 4 SharedTransitionStateMachine.kt\nandroidx/compose/animation/SharedTransitionStateMachineKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,601:1\n85#2:602\n117#2,2:603\n78#3:605\n111#3,2:606\n78#3:612\n111#3,2:613\n33#4,4:608\n33#4,4:615\n33#4,4:619\n33#4,4:651\n103#5:623\n35#5,5:624\n104#5:629\n118#5:630\n35#5,5:631\n119#5:636\n118#5:637\n35#5,5:638\n119#5:643\n118#5:644\n35#5,5:645\n119#5:650\n*S KotlinDebug\n*F\n+ 1 SharedTransitionStateMachine.kt\nandroidx/compose/animation/SharedTransitionStateMachine\n*L\n105#1:602\n105#1:603,2\n110#1:605\n110#1:606,2\n135#1:612\n135#1:613,2\n116#1:608,4\n149#1:615,4\n166#1:619,4\n266#1:651,4\n174#1:623\n174#1:624,5\n174#1:629\n222#1:630\n222#1:631,5\n222#1:636\n250#1:637\n250#1:638,5\n250#1:643\n252#1:644\n252#1:645,5\n252#1:650\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u0008\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0001\u0018\u00002\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\r\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\r\u0010\r\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\r\u0010\u0008J\u0015\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0012\u0010\u0008J\u000f\u0010\u0013\u001a\u00020\u0006H\u0000\u00a2\u0006\u0004\u0008\u0013\u0010\u0008J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J%\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u0019\u00a2\u0006\u0004\u0008\u001c\u0010\u001dR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010\u001e\u001a\u0004\u0008\u001f\u0010 R+\u0010(\u001a\u00020!2\u0006\u0010\"\u001a\u00020!8F@BX\u0086\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008\u001c\u0010#\u001a\u0004\u0008$\u0010%\"\u0004\u0008&\u0010\'R\u0016\u0010+\u001a\u00020)8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010*R+\u00102\u001a\u00020)2\u0006\u0010\"\u001a\u00020)8B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008,\u0010-\u001a\u0004\u0008.\u0010/\"\u0004\u00080\u00101R\u0016\u00105\u001a\u00020\t8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00083\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00087\u00108R+\u0010<\u001a\u00020)2\u0006\u0010\"\u001a\u00020)8B@BX\u0082\u008e\u0002\u00a2\u0006\u0012\n\u0004\u0008.\u0010-\u001a\u0004\u0008:\u0010/\"\u0004\u0008;\u00101R\u0016\u0010=\u001a\u00020)8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010*R\u001a\u0010A\u001a\u0008\u0012\u0004\u0012\u00020?0>8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u00083\u0010@R\u001a\u0010B\u001a\u0008\u0012\u0004\u0012\u00020?0>8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u00087\u0010@R\u0011\u0010D\u001a\u00020\u000e8F\u00a2\u0006\u0006\u001a\u0004\u0008,\u0010C\u00a8\u0006E"
    }
    d2 = {
        "Landroidx/compose/animation/g2;",
        "",
        "Landroidx/compose/animation/w1;",
        "sharedElement",
        "<init>",
        "(Landroidx/compose/animation/w1;)V",
        "",
        "m",
        "()V",
        "Landroidx/compose/animation/w2;",
        "request",
        "c",
        "(Landroidx/compose/animation/w2;)V",
        "l",
        "",
        "hasVisibleContent",
        "a",
        "(Z)V",
        "k",
        "r",
        "Lo0/j;",
        "q",
        "()Lo0/j;",
        "Lo0/n;",
        "lookaheadSize",
        "Lo0/g;",
        "topLeft",
        "structuralOffset",
        "b",
        "(JJJ)V",
        "Landroidx/compose/animation/w1;",
        "h",
        "()Landroidx/compose/animation/w1;",
        "Landroidx/compose/animation/g2$a;",
        "<set-?>",
        "Landroidx/compose/runtime/e5;",
        "i",
        "()Landroidx/compose/animation/g2$a;",
        "o",
        "(Landroidx/compose/animation/g2$a;)V",
        "state",
        "",
        "I",
        "lastHandledRequestId",
        "d",
        "Landroidx/compose/runtime/c5;",
        "g",
        "()I",
        "n",
        "(I)V",
        "requestId",
        "e",
        "Landroidx/compose/animation/w2;",
        "requestToBeHandled",
        "Landroidx/compose/animation/x;",
        "f",
        "Landroidx/compose/animation/x;",
        "targetBoundsProvider",
        "j",
        "p",
        "targetBoundsProviderUpdateRequestId",
        "lastHandledTargetProviderUpdateRequestId",
        "",
        "Landroidx/compose/animation/x1;",
        "()Ljava/util/List;",
        "allEntries",
        "enabledEntries",
        "()Z",
        "activeMatchDeferred",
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
        "SMAP\nSharedTransitionStateMachine.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionStateMachine.kt\nandroidx/compose/animation/SharedTransitionStateMachine\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 3 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 4 SharedTransitionStateMachine.kt\nandroidx/compose/animation/SharedTransitionStateMachineKt\n+ 5 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n*L\n1#1,601:1\n85#2:602\n117#2,2:603\n78#3:605\n111#3,2:606\n78#3:612\n111#3,2:613\n33#4,4:608\n33#4,4:615\n33#4,4:619\n33#4,4:651\n103#5:623\n35#5,5:624\n104#5:629\n118#5:630\n35#5,5:631\n119#5:636\n118#5:637\n35#5,5:638\n119#5:643\n118#5:644\n35#5,5:645\n119#5:650\n*S KotlinDebug\n*F\n+ 1 SharedTransitionStateMachine.kt\nandroidx/compose/animation/SharedTransitionStateMachine\n*L\n105#1:602\n105#1:603,2\n110#1:605\n110#1:606,2\n135#1:612\n135#1:613,2\n116#1:608,4\n149#1:615,4\n166#1:619,4\n266#1:651,4\n174#1:623\n174#1:624,5\n174#1:629\n222#1:630\n222#1:631,5\n222#1:636\n250#1:637\n250#1:638,5\n250#1:643\n252#1:644\n252#1:645,5\n252#1:650\n*E\n"
    }
.end annotation


# static fields
.field public static final i:I = 0x8


# instance fields
.field private final a:Landroidx/compose/animation/w1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/compose/runtime/e5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:I

.field private final d:Landroidx/compose/runtime/c5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:Landroidx/compose/animation/w2;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private f:Landroidx/compose/animation/x;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final g:Landroidx/compose/runtime/c5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private h:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>(Landroidx/compose/animation/w1;)V
    .locals 2
    .param p1    # Landroidx/compose/animation/w1;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Landroidx/compose/animation/g2;->a:Landroidx/compose/animation/w1;

    .line 6
    sget-object p1, Landroidx/compose/animation/j1;->b:Landroidx/compose/animation/j1;

    .line 8
    const/4 v0, 0x0

    .line 9
    const/4 v1, 0x2

    .line 10
    invoke-static {p1, v0, v1, v0}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 13
    move-result-object p1

    .line 14
    iput-object p1, p0, Landroidx/compose/animation/g2;->b:Landroidx/compose/runtime/e5;

    .line 16
    const/4 p1, 0x0

    .line 17
    invoke-static {p1}, Landroidx/compose/runtime/b8;->b(I)Landroidx/compose/runtime/c5;

    .line 20
    move-result-object v0

    .line 21
    iput-object v0, p0, Landroidx/compose/animation/g2;->d:Landroidx/compose/runtime/c5;

    .line 23
    sget-object v0, Landroidx/compose/animation/w2;->NoRequest:Landroidx/compose/animation/w2;

    .line 25
    iput-object v0, p0, Landroidx/compose/animation/g2;->e:Landroidx/compose/animation/w2;

    .line 27
    invoke-static {p1}, Landroidx/compose/runtime/b8;->b(I)Landroidx/compose/runtime/c5;

    .line 30
    move-result-object p1

    .line 31
    iput-object p1, p0, Landroidx/compose/animation/g2;->g:Landroidx/compose/runtime/c5;

    .line 33
    return-void
.end method

.method private final e()Ljava/util/List;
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
    iget-object v0, p0, Landroidx/compose/animation/g2;->a:Landroidx/compose/animation/w1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->e()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private final f()Ljava/util/List;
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
    iget-object v0, p0, Landroidx/compose/animation/g2;->a:Landroidx/compose/animation/w1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->g()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method private final g()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/g2;->d:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method private final j()I
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/g2;->g:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 6
    move-result v0

    .line 7
    return v0
.end method

.method private final n(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/g2;->d:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/c5;->o(I)V

    .line 6
    return-void
.end method

.method private final o(Landroidx/compose/animation/g2$a;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/g2;->b:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 6
    return-void
.end method

.method private final p(I)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/g2;->g:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0, p1}, Landroidx/compose/runtime/c5;->o(I)V

    .line 6
    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/g2;->a:Landroidx/compose/animation/w1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->g()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    invoke-interface {v0}, Ljava/util/List;->size()I

    .line 10
    move-result v0

    .line 11
    const/4 v1, 0x1

    .line 12
    if-le v0, v1, :cond_0

    .line 14
    if-eqz p1, :cond_0

    .line 16
    sget-object p1, Landroidx/compose/animation/w2;->MatchFound:Landroidx/compose/animation/w2;

    .line 18
    invoke-virtual {p0, p1}, Landroidx/compose/animation/g2;->c(Landroidx/compose/animation/w2;)V

    .line 21
    goto :goto_0

    .line 22
    :cond_0
    iget-object v0, p0, Landroidx/compose/animation/g2;->a:Landroidx/compose/animation/w1;

    .line 24
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->l()Landroidx/compose/animation/c2;

    .line 27
    move-result-object v0

    .line 28
    invoke-virtual {v0}, Landroidx/compose/animation/c2;->o()Z

    .line 31
    move-result v0

    .line 32
    if-eqz v0, :cond_1

    .line 34
    if-nez p1, :cond_2

    .line 36
    sget-object p1, Landroidx/compose/animation/w2;->VisibleContentAbsentDuringTransition:Landroidx/compose/animation/w2;

    .line 38
    invoke-virtual {p0, p1}, Landroidx/compose/animation/g2;->c(Landroidx/compose/animation/w2;)V

    .line 41
    goto :goto_0

    .line 42
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/animation/g2;->m()V

    .line 45
    :cond_2
    :goto_0
    invoke-virtual {p0}, Landroidx/compose/animation/g2;->k()V

    .line 48
    return-void
.end method

.method public final b(JJJ)V
    .locals 9

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/g2;->i()Landroidx/compose/animation/g2$a;

    .line 4
    move-result-object v0

    .line 5
    iget-object v1, p0, Landroidx/compose/animation/g2;->a:Landroidx/compose/animation/w1;

    .line 7
    iget-object v2, p0, Landroidx/compose/animation/g2;->f:Landroidx/compose/animation/x;

    .line 9
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 12
    move-wide v3, p1

    .line 13
    move-wide v5, p3

    .line 14
    move-wide v7, p5

    .line 15
    invoke-virtual/range {v0 .. v8}, Landroidx/compose/animation/g2$a;->a(Landroidx/compose/animation/w1;Landroidx/compose/animation/x;JJJ)Landroidx/compose/animation/g2$a;

    .line 18
    move-result-object p1

    .line 19
    invoke-direct {p0, p1}, Landroidx/compose/animation/g2;->o(Landroidx/compose/animation/g2$a;)V

    .line 22
    return-void
.end method

.method public final c(Landroidx/compose/animation/w2;)V
    .locals 0
    .param p1    # Landroidx/compose/animation/w2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/animation/g2;->e:Landroidx/compose/animation/w2;

    .line 3
    iget p1, p0, Landroidx/compose/animation/g2;->c:I

    .line 5
    add-int/lit8 p1, p1, 0x1

    .line 7
    invoke-direct {p0, p1}, Landroidx/compose/animation/g2;->n(I)V

    .line 10
    return-void
.end method

.method public final d()Z
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/g2;->e:Landroidx/compose/animation/w2;

    .line 3
    sget-object v1, Landroidx/compose/animation/w2;->MatchFound:Landroidx/compose/animation/w2;

    .line 5
    if-ne v0, v1, :cond_0

    .line 7
    const/4 v0, 0x1

    .line 8
    return v0

    .line 9
    :cond_0
    const/4 v0, 0x0

    .line 10
    return v0
.end method

.method public final h()Landroidx/compose/animation/w1;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/g2;->a:Landroidx/compose/animation/w1;

    .line 3
    return-object v0
.end method

.method public final i()Landroidx/compose/animation/g2$a;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/g2;->b:Landroidx/compose/runtime/e5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/d9;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Landroidx/compose/animation/g2$a;

    .line 9
    return-object v0
.end method

.method public final k()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/g2;->a:Landroidx/compose/animation/w1;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->g()Ljava/util/List;

    .line 6
    move-result-object v0

    .line 7
    move-object v1, v0

    .line 8
    check-cast v1, Ljava/util/Collection;

    .line 10
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 13
    move-result v1

    .line 14
    const/4 v2, 0x0

    .line 15
    :goto_0
    const/4 v3, 0x0

    .line 16
    if-ge v2, v1, :cond_1

    .line 18
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 21
    move-result-object v4

    .line 22
    move-object v5, v4

    .line 23
    check-cast v5, Landroidx/compose/animation/x1;

    .line 25
    invoke-virtual {v5}, Landroidx/compose/animation/x1;->r()Z

    .line 28
    move-result v5

    .line 29
    if-eqz v5, :cond_0

    .line 31
    goto :goto_1

    .line 32
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 34
    goto :goto_0

    .line 35
    :cond_1
    move-object v4, v3

    .line 36
    :goto_1
    check-cast v4, Landroidx/compose/animation/x1;

    .line 38
    if-nez v4, :cond_2

    .line 40
    iget-object v0, p0, Landroidx/compose/animation/g2;->f:Landroidx/compose/animation/x;

    .line 42
    if-nez v0, :cond_2

    .line 44
    goto :goto_2

    .line 45
    :cond_2
    if-eqz v4, :cond_3

    .line 47
    invoke-virtual {v4}, Landroidx/compose/animation/x1;->e()Landroidx/compose/animation/x;

    .line 50
    move-result-object v3

    .line 51
    :cond_3
    iget-object v0, p0, Landroidx/compose/animation/g2;->f:Landroidx/compose/animation/x;

    .line 53
    invoke-static {v3, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 56
    move-result v0

    .line 57
    if-eqz v0, :cond_4

    .line 59
    :goto_2
    return-void

    .line 60
    :cond_4
    iget v0, p0, Landroidx/compose/animation/g2;->h:I

    .line 62
    add-int/lit8 v0, v0, 0x1

    .line 64
    invoke-direct {p0, v0}, Landroidx/compose/animation/g2;->p(I)V

    .line 67
    return-void
.end method

.method public final l()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/g2;->d:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 6
    move-result v0

    .line 7
    iget v1, p0, Landroidx/compose/animation/g2;->c:I

    .line 9
    if-eq v0, v1, :cond_6

    .line 11
    iget-object v0, p0, Landroidx/compose/animation/g2;->d:Landroidx/compose/runtime/c5;

    .line 13
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 16
    move-result v0

    .line 17
    iput v0, p0, Landroidx/compose/animation/g2;->c:I

    .line 19
    iget-object v0, p0, Landroidx/compose/animation/g2;->e:Landroidx/compose/animation/w2;

    .line 21
    sget-object v1, Landroidx/compose/animation/g2$b;->a:[I

    .line 23
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    .line 26
    move-result v0

    .line 27
    aget v0, v1, v0

    .line 29
    const/4 v1, 0x1

    .line 30
    if-eq v0, v1, :cond_5

    .line 32
    const/4 v1, 0x2

    .line 33
    if-eq v0, v1, :cond_4

    .line 35
    const/4 v1, 0x3

    .line 36
    if-eq v0, v1, :cond_3

    .line 38
    const/4 v1, 0x4

    .line 39
    if-ne v0, v1, :cond_2

    .line 41
    iget-object v0, p0, Landroidx/compose/animation/g2;->a:Landroidx/compose/animation/w1;

    .line 43
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->g()Ljava/util/List;

    .line 46
    move-result-object v0

    .line 47
    move-object v1, v0

    .line 48
    check-cast v1, Ljava/util/Collection;

    .line 50
    invoke-interface {v1}, Ljava/util/Collection;->size()I

    .line 53
    move-result v1

    .line 54
    const/4 v2, 0x0

    .line 55
    :goto_0
    if-ge v2, v1, :cond_1

    .line 57
    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 60
    move-result-object v3

    .line 61
    check-cast v3, Landroidx/compose/animation/x1;

    .line 63
    invoke-virtual {v3}, Landroidx/compose/animation/x1;->e()Landroidx/compose/animation/x;

    .line 66
    move-result-object v3

    .line 67
    iget-object v4, p0, Landroidx/compose/animation/g2;->f:Landroidx/compose/animation/x;

    .line 69
    invoke-static {v3, v4}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 72
    move-result v3

    .line 73
    if-eqz v3, :cond_0

    .line 75
    sget-object v0, Landroidx/compose/animation/j1;->b:Landroidx/compose/animation/j1;

    .line 77
    goto :goto_1

    .line 78
    :cond_0
    add-int/lit8 v2, v2, 0x1

    .line 80
    goto :goto_0

    .line 81
    :cond_1
    invoke-virtual {p0}, Landroidx/compose/animation/g2;->i()Landroidx/compose/animation/g2$a;

    .line 84
    move-result-object v0

    .line 85
    invoke-virtual {v0}, Landroidx/compose/animation/g2$a;->h()Landroidx/compose/animation/g2$a;

    .line 88
    move-result-object v0

    .line 89
    goto :goto_1

    .line 90
    :cond_2
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    .line 92
    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 95
    throw v0

    .line 96
    :cond_3
    invoke-virtual {p0}, Landroidx/compose/animation/g2;->i()Landroidx/compose/animation/g2$a;

    .line 99
    move-result-object v0

    .line 100
    iget-object v1, p0, Landroidx/compose/animation/g2;->f:Landroidx/compose/animation/x;

    .line 102
    invoke-virtual {v0, v1}, Landroidx/compose/animation/g2$a;->g(Landroidx/compose/animation/x;)Landroidx/compose/animation/g2$a;

    .line 105
    move-result-object v0

    .line 106
    goto :goto_1

    .line 107
    :cond_4
    invoke-virtual {p0}, Landroidx/compose/animation/g2;->i()Landroidx/compose/animation/g2$a;

    .line 110
    move-result-object v0

    .line 111
    goto :goto_1

    .line 112
    :cond_5
    sget-object v0, Landroidx/compose/animation/j1;->b:Landroidx/compose/animation/j1;

    .line 114
    :goto_1
    invoke-direct {p0, v0}, Landroidx/compose/animation/g2;->o(Landroidx/compose/animation/g2$a;)V

    .line 117
    sget-object v0, Landroidx/compose/animation/w2;->NoRequest:Landroidx/compose/animation/w2;

    .line 119
    iput-object v0, p0, Landroidx/compose/animation/g2;->e:Landroidx/compose/animation/w2;

    .line 121
    :cond_6
    invoke-virtual {p0}, Landroidx/compose/animation/g2;->r()V

    .line 124
    return-void
.end method

.method public final m()V
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/compose/animation/w2;->NoRequest:Landroidx/compose/animation/w2;

    .line 3
    iput-object v0, p0, Landroidx/compose/animation/g2;->e:Landroidx/compose/animation/w2;

    .line 5
    iget-object v0, p0, Landroidx/compose/animation/g2;->d:Landroidx/compose/runtime/c5;

    .line 7
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 10
    move-result v0

    .line 11
    iput v0, p0, Landroidx/compose/animation/g2;->c:I

    .line 13
    sget-object v0, Landroidx/compose/animation/j1;->b:Landroidx/compose/animation/j1;

    .line 15
    invoke-direct {p0, v0}, Landroidx/compose/animation/g2;->o(Landroidx/compose/animation/g2$a;)V

    .line 18
    return-void
.end method

.method public final q()Lo0/j;
    .locals 2
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/animation/g2;->l()V

    .line 4
    invoke-virtual {p0}, Landroidx/compose/animation/g2;->i()Landroidx/compose/animation/g2$a;

    .line 7
    move-result-object v0

    .line 8
    iget-object v1, p0, Landroidx/compose/animation/g2;->a:Landroidx/compose/animation/w1;

    .line 10
    invoke-virtual {v0, v1}, Landroidx/compose/animation/g2$a;->f(Landroidx/compose/animation/w1;)Lo0/j;

    .line 13
    move-result-object v0

    .line 14
    return-object v0
.end method

.method public final r()V
    .locals 6

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/animation/g2;->g:Landroidx/compose/runtime/c5;

    .line 3
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 6
    move-result v0

    .line 7
    iget v1, p0, Landroidx/compose/animation/g2;->h:I

    .line 9
    if-eq v0, v1, :cond_7

    .line 11
    iget-object v0, p0, Landroidx/compose/animation/g2;->a:Landroidx/compose/animation/w1;

    .line 13
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->l()Landroidx/compose/animation/c2;

    .line 16
    move-result-object v0

    .line 17
    invoke-virtual {v0}, Landroidx/compose/animation/c2;->o()Z

    .line 20
    move-result v0

    .line 21
    const/4 v1, 0x0

    .line 22
    const/4 v2, 0x0

    .line 23
    if-eqz v0, :cond_2

    .line 25
    iget-object v0, p0, Landroidx/compose/animation/g2;->a:Landroidx/compose/animation/w1;

    .line 27
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->g()Ljava/util/List;

    .line 30
    move-result-object v0

    .line 31
    move-object v3, v0

    .line 32
    check-cast v3, Ljava/util/Collection;

    .line 34
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 37
    move-result v3

    .line 38
    :goto_0
    if-ge v1, v3, :cond_1

    .line 40
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 43
    move-result-object v4

    .line 44
    move-object v5, v4

    .line 45
    check-cast v5, Landroidx/compose/animation/x1;

    .line 47
    invoke-virtual {v5}, Landroidx/compose/animation/x1;->r()Z

    .line 50
    move-result v5

    .line 51
    if-eqz v5, :cond_0

    .line 53
    goto :goto_1

    .line 54
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 56
    goto :goto_0

    .line 57
    :cond_1
    move-object v4, v2

    .line 58
    :goto_1
    check-cast v4, Landroidx/compose/animation/x1;

    .line 60
    if-eqz v4, :cond_5

    .line 62
    invoke-virtual {v4}, Landroidx/compose/animation/x1;->e()Landroidx/compose/animation/x;

    .line 65
    move-result-object v2

    .line 66
    goto :goto_4

    .line 67
    :cond_2
    iget-object v0, p0, Landroidx/compose/animation/g2;->a:Landroidx/compose/animation/w1;

    .line 69
    invoke-virtual {v0}, Landroidx/compose/animation/w1;->e()Ljava/util/List;

    .line 72
    move-result-object v0

    .line 73
    move-object v3, v0

    .line 74
    check-cast v3, Ljava/util/Collection;

    .line 76
    invoke-interface {v3}, Ljava/util/Collection;->size()I

    .line 79
    move-result v3

    .line 80
    :goto_2
    if-ge v1, v3, :cond_4

    .line 82
    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 85
    move-result-object v4

    .line 86
    move-object v5, v4

    .line 87
    check-cast v5, Landroidx/compose/animation/x1;

    .line 89
    invoke-virtual {v5}, Landroidx/compose/animation/x1;->r()Z

    .line 92
    move-result v5

    .line 93
    if-eqz v5, :cond_3

    .line 95
    goto :goto_3

    .line 96
    :cond_3
    add-int/lit8 v1, v1, 0x1

    .line 98
    goto :goto_2

    .line 99
    :cond_4
    move-object v4, v2

    .line 100
    :goto_3
    check-cast v4, Landroidx/compose/animation/x1;

    .line 102
    if-eqz v4, :cond_5

    .line 104
    invoke-virtual {v4}, Landroidx/compose/animation/x1;->e()Landroidx/compose/animation/x;

    .line 107
    move-result-object v2

    .line 108
    :cond_5
    :goto_4
    iget-object v0, p0, Landroidx/compose/animation/g2;->f:Landroidx/compose/animation/x;

    .line 110
    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 113
    move-result v0

    .line 114
    if-nez v0, :cond_6

    .line 116
    iput-object v2, p0, Landroidx/compose/animation/g2;->f:Landroidx/compose/animation/x;

    .line 118
    :cond_6
    iget-object v0, p0, Landroidx/compose/animation/g2;->g:Landroidx/compose/runtime/c5;

    .line 120
    invoke-interface {v0}, Landroidx/compose/runtime/b3;->h()I

    .line 123
    move-result v0

    .line 124
    iput v0, p0, Landroidx/compose/animation/g2;->h:I

    .line 126
    :cond_7
    return-void
.end method
