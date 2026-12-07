.class public final Landroidx/compose/runtime/internal/v0;
.super Ljava/lang/Object;
.source "RememberEventDispatcher.kt"

# interfaces
.implements Le0/e;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nRememberEventDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RememberEventDispatcher.kt\nandroidx/compose/runtime/internal/RememberEventDispatcher\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Trace.kt\nandroidx/compose/runtime/internal/TraceKt\n*L\n1#1,308:1\n302#1,4:330\n306#1:335\n302#1,4:348\n306#1:353\n1107#2:309\n1085#2,2:310\n1107#2:312\n1085#2,2:313\n1107#2:315\n1085#2,2:316\n1409#3,4:318\n643#4,2:322\n519#4:325\n472#4:329\n519#4:337\n424#4,5:343\n429#4,3:354\n519#4:357\n424#4,8:361\n424#4,8:375\n1#5:324\n1#5:334\n1#5:352\n45#6,3:326\n49#6:336\n45#6,5:338\n45#6,3:358\n49#6:369\n45#6,5:370\n*S KotlinDebug\n*F\n+ 1 RememberEventDispatcher.kt\nandroidx/compose/runtime/internal/RememberEventDispatcher\n*L\n219#1:330,4\n219#1:335\n268#1:348,4\n268#1:353\n69#1:309\n69#1:310,2\n72#1:312\n72#1:313,2\n73#1:315\n73#1:316,2\n136#1:318,4\n152#1:322,2\n214#1:325\n218#1:329\n239#1:337\n265#1:343,5\n265#1:354,3\n273#1:357\n275#1:361,8\n125#1:375,8\n219#1:334\n268#1:352\n215#1:326,3\n215#1:336\n240#1:338,5\n274#1:358,3\n274#1:369\n284#1:370,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0001\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001d\u0010\u0008\u001a\u00020\u00072\u000c\u0010\u0006\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u0004H\u0002\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\u000c\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\rJ,\u0010\u0011\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u000c\u0010\u0010\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u000fH\u0082\u0008\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J%\u0010\u0018\u001a\u00020\u00072\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u00132\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019JA\u0010\u001c\u001a\u00020\u00072\u000c\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u00132\u0008\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0017\u0010\u0010\u001a\u0013\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u001a\u00a2\u0006\u0002\u0008\u001bH\u0086\u0008\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\r\u0010\u001e\u001a\u00020\u0007\u00a2\u0006\u0004\u0008\u001e\u0010\u0003J\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0005H\u0016\u00a2\u0006\u0004\u0008!\u0010 J\u001d\u0010#\u001a\u00020\u00072\u000c\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020\u00070\u000fH\u0016\u00a2\u0006\u0004\u0008#\u0010$J\u0017\u0010&\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020%H\u0016\u00a2\u0006\u0004\u0008&\u0010\'J\u0017\u0010(\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020%H\u0016\u00a2\u0006\u0004\u0008(\u0010\'J\u0017\u0010+\u001a\u00020\u00072\u0006\u0010*\u001a\u00020)H\u0016\u00a2\u0006\u0004\u0008+\u0010,J\u0017\u0010-\u001a\u00020\u00072\u0006\u0010*\u001a\u00020)H\u0016\u00a2\u0006\u0004\u0008-\u0010,J\u0017\u0010.\u001a\u00020\u00072\u0006\u0010*\u001a\u00020)H\u0016\u00a2\u0006\u0004\u0008.\u0010,J\r\u0010/\u001a\u00020\u0007\u00a2\u0006\u0004\u0008/\u0010\u0003J\u0015\u00100\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020%\u00a2\u0006\u0004\u00080\u0010\'J\u001b\u00103\u001a\u00020\u00072\u000c\u00102\u001a\u0008\u0012\u0004\u0012\u00020\u000501\u00a2\u0006\u0004\u00083\u00104J\u0015\u00105\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u000101\u00a2\u0006\u0004\u00085\u00106J\r\u00107\u001a\u00020\u0007\u00a2\u0006\u0004\u00087\u0010\u0003J\r\u00108\u001a\u00020\u0007\u00a2\u0006\u0004\u00088\u0010\u0003R\u001e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008#\u00109R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008&\u0010:R\u001a\u0010<\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008-\u0010;R\u001c\u0010?\u001a\u0008\u0012\u0004\u0012\u00020\u00050=8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008!\u0010>R\u001c\u0010@\u001a\u0008\u0012\u0004\u0012\u00020\u00050\u00048\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001f\u0010;R\u001a\u0010A\u001a\u0008\u0012\u0004\u0012\u00020\n0\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008(\u0010;R \u0010B\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00070\u000f0\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008+\u0010;R\u001e\u0010C\u001a\n\u0012\u0004\u0012\u00020%\u0018\u00010=8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008.\u0010>R$\u0010G\u001a\u0010\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020E\u0018\u00010D8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010FR$\u0010J\u001a\u0010\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u00010H8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00088\u0010IR\u001e\u0010L\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u0001018\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00080\u0010K\u00a8\u0006M"
    }
    d2 = {
        "Landroidx/compose/runtime/internal/v0;",
        "Le0/e;",
        "<init>",
        "()V",
        "Landroidx/compose/runtime/collection/d;",
        "Landroidx/compose/runtime/g7;",
        "list",
        "",
        "l",
        "(Landroidx/compose/runtime/collection/d;)V",
        "",
        "instance",
        "s",
        "(Ljava/lang/Object;)V",
        "T",
        "Lkotlin/Function0;",
        "block",
        "u",
        "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;",
        "",
        "Landroidx/compose/runtime/f7;",
        "abandoning",
        "Landroidx/compose/runtime/tooling/l;",
        "traceContext",
        "r",
        "(Ljava/util/Set;Landroidx/compose/runtime/tooling/l;)V",
        "Lkotlin/Function1;",
        "Lkotlin/ExtensionFunctionType;",
        "t",
        "(Ljava/util/Set;Landroidx/compose/runtime/tooling/l;Lkotlin/jvm/functions/Function1;)V",
        "i",
        "e",
        "(Landroidx/compose/runtime/g7;)V",
        "d",
        "effect",
        "a",
        "(Lkotlin/jvm/functions/Function0;)V",
        "Landroidx/compose/runtime/c0;",
        "b",
        "(Landroidx/compose/runtime/c0;)V",
        "f",
        "Landroidx/compose/runtime/m6;",
        "scope",
        "g",
        "(Landroidx/compose/runtime/m6;)V",
        "c",
        "h",
        "m",
        "k",
        "Landroidx/collection/j3;",
        "ignoreSet",
        "q",
        "(Landroidx/collection/j3;)V",
        "o",
        "()Landroidx/collection/j3;",
        "n",
        "j",
        "Ljava/util/Set;",
        "Landroidx/compose/runtime/tooling/l;",
        "Landroidx/compose/runtime/collection/d;",
        "remembering",
        "Landroidx/collection/s2;",
        "Landroidx/collection/s2;",
        "rememberSet",
        "currentRememberingList",
        "leaving",
        "sideEffects",
        "releasing",
        "Landroidx/collection/r2;",
        "Landroidx/compose/runtime/internal/r0;",
        "Landroidx/collection/r2;",
        "pausedPlaceholders",
        "Landroidx/compose/runtime/c9;",
        "Ljava/util/ArrayList;",
        "nestedRemembersLists",
        "Landroidx/collection/j3;",
        "ignoreLeavingSet",
        "runtime"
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
        "SMAP\nRememberEventDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RememberEventDispatcher.kt\nandroidx/compose/runtime/internal/RememberEventDispatcher\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Trace.kt\nandroidx/compose/runtime/internal/TraceKt\n*L\n1#1,308:1\n302#1,4:330\n306#1:335\n302#1,4:348\n306#1:353\n1107#2:309\n1085#2,2:310\n1107#2:312\n1085#2,2:313\n1107#2:315\n1085#2,2:316\n1409#3,4:318\n643#4,2:322\n519#4:325\n472#4:329\n519#4:337\n424#4,5:343\n429#4,3:354\n519#4:357\n424#4,8:361\n424#4,8:375\n1#5:324\n1#5:334\n1#5:352\n45#6,3:326\n49#6:336\n45#6,5:338\n45#6,3:358\n49#6:369\n45#6,5:370\n*S KotlinDebug\n*F\n+ 1 RememberEventDispatcher.kt\nandroidx/compose/runtime/internal/RememberEventDispatcher\n*L\n219#1:330,4\n219#1:335\n268#1:348,4\n268#1:353\n69#1:309\n69#1:310,2\n72#1:312\n72#1:313,2\n73#1:315\n73#1:316,2\n136#1:318,4\n152#1:322,2\n214#1:325\n218#1:329\n239#1:337\n265#1:343,5\n265#1:354,3\n273#1:357\n275#1:361,8\n125#1:375,8\n219#1:334\n268#1:352\n215#1:326,3\n215#1:336\n240#1:338,5\n274#1:358,3\n274#1:369\n284#1:370,5\n*E\n"
    }
.end annotation


# static fields
.field public static final l:I = 0x8


# instance fields
.field private a:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroidx/compose/runtime/f7;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private b:Landroidx/compose/runtime/tooling/l;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final c:Landroidx/compose/runtime/collection/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/collection/d<",
            "Landroidx/compose/runtime/g7;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private d:Landroidx/collection/s2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/s2<",
            "Landroidx/compose/runtime/g7;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private e:Landroidx/compose/runtime/collection/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/collection/d<",
            "Landroidx/compose/runtime/g7;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final f:Landroidx/compose/runtime/collection/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/collection/d<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Landroidx/compose/runtime/collection/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/collection/d<",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private h:Landroidx/collection/s2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/s2<",
            "Landroidx/compose/runtime/c0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private i:Landroidx/collection/r2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/r2<",
            "Landroidx/compose/runtime/m6;",
            "Landroidx/compose/runtime/internal/r0;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private j:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroidx/compose/runtime/collection/d<",
            "Landroidx/compose/runtime/g7;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field

.field private k:Landroidx/collection/j3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/j3<",
            "Landroidx/compose/runtime/g7;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 4

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/compose/runtime/collection/d;

    .line 6
    const/16 v1, 0x10

    .line 8
    new-array v2, v1, [Landroidx/compose/runtime/g7;

    .line 10
    const/4 v3, 0x0

    .line 11
    invoke-direct {v0, v2, v3}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 14
    iput-object v0, p0, Landroidx/compose/runtime/internal/v0;->c:Landroidx/compose/runtime/collection/d;

    .line 16
    invoke-static {}, Landroidx/collection/k3;->b()Landroidx/collection/s2;

    .line 19
    move-result-object v2

    .line 20
    iput-object v2, p0, Landroidx/compose/runtime/internal/v0;->d:Landroidx/collection/s2;

    .line 22
    iput-object v0, p0, Landroidx/compose/runtime/internal/v0;->e:Landroidx/compose/runtime/collection/d;

    .line 24
    new-instance v0, Landroidx/compose/runtime/collection/d;

    .line 26
    new-array v2, v1, [Ljava/lang/Object;

    .line 28
    invoke-direct {v0, v2, v3}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 31
    iput-object v0, p0, Landroidx/compose/runtime/internal/v0;->f:Landroidx/compose/runtime/collection/d;

    .line 33
    new-instance v0, Landroidx/compose/runtime/collection/d;

    .line 35
    new-array v1, v1, [Lkotlin/jvm/functions/Function0;

    .line 37
    invoke-direct {v0, v1, v3}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 40
    iput-object v0, p0, Landroidx/compose/runtime/internal/v0;->g:Landroidx/compose/runtime/collection/d;

    .line 42
    return-void
.end method

.method private final l(Landroidx/compose/runtime/collection/d;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/collection/d<",
            "Landroidx/compose/runtime/g7;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/internal/v0;->a:Ljava/util/Set;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_1

    .line 6
    :cond_0
    iget-object v1, p1, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 8
    invoke-virtual {p1}, Landroidx/compose/runtime/collection/d;->J()I

    .line 11
    move-result p1

    .line 12
    const/4 v2, 0x0

    .line 13
    :goto_0
    if-ge v2, p1, :cond_2

    .line 15
    aget-object v3, v1, v2

    .line 17
    check-cast v3, Landroidx/compose/runtime/g7;

    .line 19
    invoke-interface {v3}, Landroidx/compose/runtime/g7;->a()Landroidx/compose/runtime/f7;

    .line 22
    move-result-object v4

    .line 23
    invoke-interface {v0, v4}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 26
    :try_start_0
    invoke-interface {v4}, Landroidx/compose/runtime/f7;->j()V

    .line 29
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 31
    add-int/lit8 v2, v2, 0x1

    .line 33
    goto :goto_0

    .line 34
    :catchall_0
    move-exception p1

    .line 35
    iget-object v0, p0, Landroidx/compose/runtime/internal/v0;->b:Landroidx/compose/runtime/tooling/l;

    .line 37
    if-eqz v0, :cond_1

    .line 39
    invoke-interface {v0, p1, v3}, Landroidx/compose/runtime/tooling/l;->j(Ljava/lang/Throwable;Ljava/lang/Object;)Z

    .line 42
    :cond_1
    throw p1

    .line 43
    :cond_2
    :goto_1
    return-void
.end method

.method private static final p(Landroidx/compose/runtime/g7;Landroidx/compose/runtime/collection/d;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/g7;",
            "Landroidx/compose/runtime/collection/d<",
            "Landroidx/compose/runtime/g7;",
            ">;)Z"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p1, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/runtime/collection/d;->J()I

    .line 6
    move-result p1

    .line 7
    const/4 v1, 0x0

    .line 8
    move v2, v1

    .line 9
    :goto_0
    if-ge v2, p1, :cond_2

    .line 11
    aget-object v3, v0, v2

    .line 13
    check-cast v3, Landroidx/compose/runtime/g7;

    .line 15
    invoke-interface {v3}, Landroidx/compose/runtime/g7;->a()Landroidx/compose/runtime/f7;

    .line 18
    move-result-object v3

    .line 19
    instance-of v4, v3, Landroidx/compose/runtime/internal/r0;

    .line 21
    if-eqz v4, :cond_1

    .line 23
    check-cast v3, Landroidx/compose/runtime/internal/r0;

    .line 25
    invoke-virtual {v3}, Landroidx/compose/runtime/internal/r0;->a()Landroidx/compose/runtime/collection/d;

    .line 28
    move-result-object v3

    .line 29
    invoke-virtual {v3, p0}, Landroidx/compose/runtime/collection/d;->remove(Ljava/lang/Object;)Z

    .line 32
    move-result v4

    .line 33
    if-eqz v4, :cond_0

    .line 35
    goto :goto_1

    .line 36
    :cond_0
    invoke-static {p0, v3}, Landroidx/compose/runtime/internal/v0;->p(Landroidx/compose/runtime/g7;Landroidx/compose/runtime/collection/d;)Z

    .line 39
    move-result v3

    .line 40
    if-eqz v3, :cond_1

    .line 42
    :goto_1
    const/4 p0, 0x1

    .line 43
    return p0

    .line 44
    :cond_1
    add-int/lit8 v2, v2, 0x1

    .line 46
    goto :goto_0

    .line 47
    :cond_2
    return v1
.end method

.method private final s(Ljava/lang/Object;)V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/internal/v0;->f:Landroidx/compose/runtime/collection/d;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 6
    return-void
.end method

.method private final u(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/lang/Object;",
            "Lkotlin/jvm/functions/Function0<",
            "+TT;>;)TT;"
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-interface {p2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 4
    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    return-object p1

    .line 6
    :catchall_0
    move-exception p2

    .line 7
    iget-object v0, p0, Landroidx/compose/runtime/internal/v0;->b:Landroidx/compose/runtime/tooling/l;

    .line 9
    if-eqz v0, :cond_0

    .line 11
    invoke-interface {v0, p2, p1}, Landroidx/compose/runtime/tooling/l;->j(Ljava/lang/Throwable;Ljava/lang/Object;)Z

    .line 14
    :cond_0
    throw p2
.end method


# virtual methods
.method public a(Lkotlin/jvm/functions/Function0;)V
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
    iget-object v0, p0, Landroidx/compose/runtime/internal/v0;->g:Landroidx/compose/runtime/collection/d;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 6
    return-void
.end method

.method public b(Landroidx/compose/runtime/c0;)V
    .locals 0
    .param p1    # Landroidx/compose/runtime/c0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-direct {p0, p1}, Landroidx/compose/runtime/internal/v0;->s(Ljava/lang/Object;)V

    .line 4
    return-void
.end method

.method public c(Landroidx/compose/runtime/m6;)V
    .locals 2
    .param p1    # Landroidx/compose/runtime/m6;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/internal/v0;->i:Landroidx/collection/r2;

    .line 3
    const/4 v1, 0x0

    .line 4
    if-eqz v0, :cond_0

    .line 6
    invoke-virtual {v0, p1}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    move-result-object p1

    .line 10
    check-cast p1, Landroidx/compose/runtime/internal/r0;

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object p1, v1

    .line 14
    :goto_0
    if-eqz p1, :cond_2

    .line 16
    iget-object v0, p0, Landroidx/compose/runtime/internal/v0;->j:Ljava/util/ArrayList;

    .line 18
    if-nez v0, :cond_1

    .line 20
    const/4 v0, 0x1

    .line 21
    invoke-static {v1, v0, v1}, Landroidx/compose/runtime/c9;->d(Ljava/util/ArrayList;ILkotlin/jvm/internal/DefaultConstructorMarker;)Ljava/util/ArrayList;

    .line 24
    move-result-object v0

    .line 25
    iput-object v0, p0, Landroidx/compose/runtime/internal/v0;->j:Ljava/util/ArrayList;

    .line 27
    :cond_1
    iget-object v1, p0, Landroidx/compose/runtime/internal/v0;->e:Landroidx/compose/runtime/collection/d;

    .line 29
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 32
    invoke-virtual {p1}, Landroidx/compose/runtime/internal/r0;->a()Landroidx/compose/runtime/collection/d;

    .line 35
    move-result-object p1

    .line 36
    iput-object p1, p0, Landroidx/compose/runtime/internal/v0;->e:Landroidx/compose/runtime/collection/d;

    .line 38
    :cond_2
    return-void
.end method

.method public d(Landroidx/compose/runtime/g7;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/g7;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/internal/v0;->d:Landroidx/collection/s2;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/collection/j3;->e(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_3

    .line 9
    iget-object v0, p0, Landroidx/compose/runtime/internal/v0;->d:Landroidx/collection/s2;

    .line 11
    invoke-virtual {v0, p1}, Landroidx/collection/s2;->g0(Ljava/lang/Object;)Z

    .line 14
    iget-object v0, p0, Landroidx/compose/runtime/internal/v0;->e:Landroidx/compose/runtime/collection/d;

    .line 16
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/collection/d;->remove(Ljava/lang/Object;)Z

    .line 19
    move-result v0

    .line 20
    if-nez v0, :cond_1

    .line 22
    iget-object v0, p0, Landroidx/compose/runtime/internal/v0;->c:Landroidx/compose/runtime/collection/d;

    .line 24
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/collection/d;->remove(Ljava/lang/Object;)Z

    .line 27
    move-result v0

    .line 28
    if-eqz v0, :cond_0

    .line 30
    goto :goto_0

    .line 31
    :cond_0
    iget-object v0, p0, Landroidx/compose/runtime/internal/v0;->c:Landroidx/compose/runtime/collection/d;

    .line 33
    invoke-static {p1, v0}, Landroidx/compose/runtime/internal/v0;->p(Landroidx/compose/runtime/g7;Landroidx/compose/runtime/collection/d;)Z

    .line 36
    :cond_1
    :goto_0
    iget-object v0, p0, Landroidx/compose/runtime/internal/v0;->a:Ljava/util/Set;

    .line 38
    if-nez v0, :cond_2

    .line 40
    goto :goto_1

    .line 41
    :cond_2
    invoke-interface {p1}, Landroidx/compose/runtime/g7;->a()Landroidx/compose/runtime/f7;

    .line 44
    move-result-object p1

    .line 45
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 48
    return-void

    .line 49
    :cond_3
    iget-object v0, p0, Landroidx/compose/runtime/internal/v0;->k:Landroidx/collection/j3;

    .line 51
    if-eqz v0, :cond_5

    .line 53
    invoke-virtual {v0, p1}, Landroidx/collection/j3;->e(Ljava/lang/Object;)Z

    .line 56
    move-result v0

    .line 57
    if-nez v0, :cond_4

    .line 59
    goto :goto_2

    .line 60
    :cond_4
    :goto_1
    return-void

    .line 61
    :cond_5
    :goto_2
    invoke-direct {p0, p1}, Landroidx/compose/runtime/internal/v0;->s(Ljava/lang/Object;)V

    .line 64
    return-void
.end method

.method public e(Landroidx/compose/runtime/g7;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/g7;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/internal/v0;->e:Landroidx/compose/runtime/collection/d;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 6
    iget-object v0, p0, Landroidx/compose/runtime/internal/v0;->d:Landroidx/collection/s2;

    .line 8
    invoke-virtual {v0, p1}, Landroidx/collection/s2;->C(Ljava/lang/Object;)Z

    .line 11
    return-void
.end method

.method public f(Landroidx/compose/runtime/c0;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/c0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/internal/v0;->h:Landroidx/collection/s2;

    .line 3
    if-nez v0, :cond_0

    .line 5
    invoke-static {}, Landroidx/collection/k3;->b()Landroidx/collection/s2;

    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Landroidx/compose/runtime/internal/v0;->h:Landroidx/collection/s2;

    .line 11
    :cond_0
    invoke-virtual {v0, p1}, Landroidx/collection/s2;->d0(Ljava/lang/Object;)V

    .line 14
    invoke-direct {p0, p1}, Landroidx/compose/runtime/internal/v0;->s(Ljava/lang/Object;)V

    .line 17
    return-void
.end method

.method public g(Landroidx/compose/runtime/m6;)V
    .locals 3
    .param p1    # Landroidx/compose/runtime/m6;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/internal/v0;->a:Ljava/util/Set;

    .line 3
    if-nez v0, :cond_0

    .line 5
    return-void

    .line 6
    :cond_0
    new-instance v1, Landroidx/compose/runtime/internal/r0;

    .line 8
    invoke-direct {v1, v0}, Landroidx/compose/runtime/internal/r0;-><init>(Ljava/util/Set;)V

    .line 11
    iget-object v0, p0, Landroidx/compose/runtime/internal/v0;->i:Landroidx/collection/r2;

    .line 13
    if-nez v0, :cond_1

    .line 15
    invoke-static {}, Landroidx/collection/i3;->u()Landroidx/collection/r2;

    .line 18
    move-result-object v0

    .line 19
    iput-object v0, p0, Landroidx/compose/runtime/internal/v0;->i:Landroidx/collection/r2;

    .line 21
    :cond_1
    invoke-virtual {v0, p1, v1}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 24
    iget-object p1, p0, Landroidx/compose/runtime/internal/v0;->e:Landroidx/compose/runtime/collection/d;

    .line 26
    new-instance v0, Landroidx/compose/runtime/s2;

    .line 28
    const/4 v2, -0x1

    .line 29
    invoke-direct {v0, v1, v2}, Landroidx/compose/runtime/s2;-><init>(Landroidx/compose/runtime/f7;I)V

    .line 32
    invoke-virtual {p1, v0}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 35
    return-void
.end method

.method public h(Landroidx/compose/runtime/m6;)V
    .locals 3
    .param p1    # Landroidx/compose/runtime/m6;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/internal/v0;->i:Landroidx/collection/r2;

    .line 3
    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {v0, p1}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    move-result-object v1

    .line 9
    check-cast v1, Landroidx/compose/runtime/internal/r0;

    .line 11
    if-eqz v1, :cond_1

    .line 13
    iget-object v1, p0, Landroidx/compose/runtime/internal/v0;->j:Ljava/util/ArrayList;

    .line 15
    if-eqz v1, :cond_0

    .line 17
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    .line 20
    move-result v2

    .line 21
    add-int/lit8 v2, v2, -0x1

    .line 23
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Landroidx/compose/runtime/collection/d;

    .line 29
    if-eqz v1, :cond_0

    .line 31
    iput-object v1, p0, Landroidx/compose/runtime/internal/v0;->e:Landroidx/compose/runtime/collection/d;

    .line 33
    :cond_0
    invoke-virtual {v0, p1}, Landroidx/collection/r2;->l0(Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    :cond_1
    return-void
.end method

.method public final i()V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Landroidx/compose/runtime/internal/v0;->a:Ljava/util/Set;

    .line 4
    iput-object v0, p0, Landroidx/compose/runtime/internal/v0;->b:Landroidx/compose/runtime/tooling/l;

    .line 6
    iget-object v1, p0, Landroidx/compose/runtime/internal/v0;->c:Landroidx/compose/runtime/collection/d;

    .line 8
    invoke-virtual {v1}, Landroidx/compose/runtime/collection/d;->clear()V

    .line 11
    iget-object v1, p0, Landroidx/compose/runtime/internal/v0;->d:Landroidx/collection/s2;

    .line 13
    invoke-virtual {v1}, Landroidx/collection/s2;->L()V

    .line 16
    iget-object v1, p0, Landroidx/compose/runtime/internal/v0;->c:Landroidx/compose/runtime/collection/d;

    .line 18
    iput-object v1, p0, Landroidx/compose/runtime/internal/v0;->e:Landroidx/compose/runtime/collection/d;

    .line 20
    iget-object v1, p0, Landroidx/compose/runtime/internal/v0;->f:Landroidx/compose/runtime/collection/d;

    .line 22
    invoke-virtual {v1}, Landroidx/compose/runtime/collection/d;->clear()V

    .line 25
    iget-object v1, p0, Landroidx/compose/runtime/internal/v0;->g:Landroidx/compose/runtime/collection/d;

    .line 27
    invoke-virtual {v1}, Landroidx/compose/runtime/collection/d;->clear()V

    .line 30
    iput-object v0, p0, Landroidx/compose/runtime/internal/v0;->h:Landroidx/collection/s2;

    .line 32
    iput-object v0, p0, Landroidx/compose/runtime/internal/v0;->i:Landroidx/collection/r2;

    .line 34
    iput-object v0, p0, Landroidx/compose/runtime/internal/v0;->j:Ljava/util/ArrayList;

    .line 36
    return-void
.end method

.method public final j()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/internal/v0;->a:Ljava/util/Set;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto :goto_2

    .line 6
    :cond_0
    move-object v1, v0

    .line 7
    check-cast v1, Ljava/util/Collection;

    .line 9
    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    .line 12
    move-result v1

    .line 13
    if-nez v1, :cond_2

    .line 15
    sget-object v1, Landroidx/compose/runtime/internal/d1;->a:Landroidx/compose/runtime/internal/d1;

    .line 17
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    const-string v1, "Compose:abandons"

    .line 22
    invoke-static {v1}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 25
    :try_start_0
    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    .line 28
    move-result-object v0

    .line 29
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    .line 32
    move-result v1

    .line 33
    if-eqz v1, :cond_1

    .line 35
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 38
    move-result-object v1

    .line 39
    check-cast v1, Landroidx/compose/runtime/f7;

    .line 41
    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    .line 44
    invoke-interface {v1}, Landroidx/compose/runtime/f7;->q()V

    .line 47
    goto :goto_0

    .line 48
    :catchall_0
    move-exception v0

    .line 49
    goto :goto_1

    .line 50
    :cond_1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 52
    sget-object v0, Landroidx/compose/runtime/internal/d1;->a:Landroidx/compose/runtime/internal/d1;

    .line 54
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 57
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 60
    return-void

    .line 61
    :goto_1
    sget-object v1, Landroidx/compose/runtime/internal/d1;->a:Landroidx/compose/runtime/internal/d1;

    .line 63
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 66
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 69
    throw v0

    .line 70
    :cond_2
    :goto_2
    return-void
.end method

.method public final k(Landroidx/compose/runtime/c0;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/c0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/internal/v0;->f:Landroidx/compose/runtime/collection/d;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/collection/d;->remove(Ljava/lang/Object;)Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-interface {p1}, Landroidx/compose/runtime/c0;->i()V

    .line 12
    :cond_0
    return-void
.end method

.method public final m()V
    .locals 5

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/internal/v0;->a:Ljava/util/Set;

    .line 3
    if-nez v0, :cond_0

    .line 5
    goto/16 :goto_7

    .line 7
    :cond_0
    const/4 v1, 0x0

    .line 8
    iput-object v1, p0, Landroidx/compose/runtime/internal/v0;->k:Landroidx/collection/j3;

    .line 10
    iget-object v1, p0, Landroidx/compose/runtime/internal/v0;->f:Landroidx/compose/runtime/collection/d;

    .line 12
    invoke-virtual {v1}, Landroidx/compose/runtime/collection/d;->J()I

    .line 15
    move-result v1

    .line 16
    if-eqz v1, :cond_6

    .line 18
    sget-object v1, Landroidx/compose/runtime/internal/d1;->a:Landroidx/compose/runtime/internal/d1;

    .line 20
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 23
    const-string v1, "Compose:onForgotten"

    .line 25
    invoke-static {v1}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 28
    :try_start_0
    iget-object v1, p0, Landroidx/compose/runtime/internal/v0;->h:Landroidx/collection/s2;

    .line 30
    iget-object v2, p0, Landroidx/compose/runtime/internal/v0;->f:Landroidx/compose/runtime/collection/d;

    .line 32
    invoke-virtual {v2}, Landroidx/compose/runtime/collection/d;->J()I

    .line 35
    move-result v2

    .line 36
    add-int/lit8 v2, v2, -0x1

    .line 38
    :goto_0
    const/4 v3, -0x1

    .line 39
    if-ge v3, v2, :cond_5

    .line 41
    iget-object v3, p0, Landroidx/compose/runtime/internal/v0;->f:Landroidx/compose/runtime/collection/d;

    .line 43
    iget-object v3, v3, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 45
    aget-object v3, v3, v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 47
    :try_start_1
    instance-of v4, v3, Landroidx/compose/runtime/g7;

    .line 49
    if-eqz v4, :cond_1

    .line 51
    move-object v4, v3

    .line 52
    check-cast v4, Landroidx/compose/runtime/g7;

    .line 54
    invoke-interface {v4}, Landroidx/compose/runtime/g7;->a()Landroidx/compose/runtime/f7;

    .line 57
    move-result-object v4

    .line 58
    invoke-interface {v0, v4}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    .line 61
    invoke-interface {v4}, Landroidx/compose/runtime/f7;->w()V

    .line 64
    goto :goto_1

    .line 65
    :catchall_0
    move-exception v0

    .line 66
    goto :goto_3

    .line 67
    :cond_1
    :goto_1
    instance-of v4, v3, Landroidx/compose/runtime/c0;

    .line 69
    if-eqz v4, :cond_3

    .line 71
    if-eqz v1, :cond_2

    .line 73
    invoke-virtual {v1, v3}, Landroidx/collection/j3;->e(Ljava/lang/Object;)Z

    .line 76
    move-result v4

    .line 77
    if-eqz v4, :cond_2

    .line 79
    move-object v4, v3

    .line 80
    check-cast v4, Landroidx/compose/runtime/c0;

    .line 82
    invoke-interface {v4}, Landroidx/compose/runtime/c0;->e()V

    .line 85
    goto :goto_2

    .line 86
    :cond_2
    move-object v4, v3

    .line 87
    check-cast v4, Landroidx/compose/runtime/c0;

    .line 89
    invoke-interface {v4}, Landroidx/compose/runtime/c0;->i()V

    .line 92
    :cond_3
    :goto_2
    sget-object v3, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 94
    add-int/lit8 v2, v2, -0x1

    .line 96
    goto :goto_0

    .line 97
    :goto_3
    :try_start_2
    iget-object v1, p0, Landroidx/compose/runtime/internal/v0;->b:Landroidx/compose/runtime/tooling/l;

    .line 99
    if-eqz v1, :cond_4

    .line 101
    invoke-interface {v1, v0, v3}, Landroidx/compose/runtime/tooling/l;->j(Ljava/lang/Throwable;Ljava/lang/Object;)Z

    .line 104
    goto :goto_4

    .line 105
    :catchall_1
    move-exception v0

    .line 106
    goto :goto_5

    .line 107
    :cond_4
    :goto_4
    throw v0

    .line 108
    :cond_5
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 110
    sget-object v0, Landroidx/compose/runtime/internal/d1;->a:Landroidx/compose/runtime/internal/d1;

    .line 112
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 115
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 118
    goto :goto_6

    .line 119
    :goto_5
    sget-object v1, Landroidx/compose/runtime/internal/d1;->a:Landroidx/compose/runtime/internal/d1;

    .line 121
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 124
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 127
    throw v0

    .line 128
    :cond_6
    :goto_6
    iget-object v0, p0, Landroidx/compose/runtime/internal/v0;->c:Landroidx/compose/runtime/collection/d;

    .line 130
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 133
    move-result v0

    .line 134
    if-eqz v0, :cond_7

    .line 136
    sget-object v0, Landroidx/compose/runtime/internal/d1;->a:Landroidx/compose/runtime/internal/d1;

    .line 138
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 141
    const-string v0, "Compose:onRemembered"

    .line 143
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 146
    :try_start_3
    iget-object v0, p0, Landroidx/compose/runtime/internal/v0;->c:Landroidx/compose/runtime/collection/d;

    .line 148
    invoke-direct {p0, v0}, Landroidx/compose/runtime/internal/v0;->l(Landroidx/compose/runtime/collection/d;)V

    .line 151
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 153
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 156
    return-void

    .line 157
    :catchall_2
    move-exception v0

    .line 158
    sget-object v1, Landroidx/compose/runtime/internal/d1;->a:Landroidx/compose/runtime/internal/d1;

    .line 160
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 163
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 166
    throw v0

    .line 167
    :cond_7
    :goto_7
    return-void
.end method

.method public final n()V
    .locals 4

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/internal/v0;->g:Landroidx/compose/runtime/collection/d;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_1

    .line 9
    sget-object v0, Landroidx/compose/runtime/internal/d1;->a:Landroidx/compose/runtime/internal/d1;

    .line 11
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 14
    const-string v0, "Compose:sideeffects"

    .line 16
    invoke-static {v0}, Landroid/os/Trace;->beginSection(Ljava/lang/String;)V

    .line 19
    :try_start_0
    iget-object v0, p0, Landroidx/compose/runtime/internal/v0;->g:Landroidx/compose/runtime/collection/d;

    .line 21
    iget-object v1, v0, Landroidx/compose/runtime/collection/d;->a:[Ljava/lang/Object;

    .line 23
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->J()I

    .line 26
    move-result v0

    .line 27
    const/4 v2, 0x0

    .line 28
    :goto_0
    if-ge v2, v0, :cond_0

    .line 30
    aget-object v3, v1, v2

    .line 32
    check-cast v3, Lkotlin/jvm/functions/Function0;

    .line 34
    invoke-interface {v3}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 37
    add-int/lit8 v2, v2, 0x1

    .line 39
    goto :goto_0

    .line 40
    :catchall_0
    move-exception v0

    .line 41
    goto :goto_1

    .line 42
    :cond_0
    iget-object v0, p0, Landroidx/compose/runtime/internal/v0;->g:Landroidx/compose/runtime/collection/d;

    .line 44
    invoke-virtual {v0}, Landroidx/compose/runtime/collection/d;->clear()V

    .line 47
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 49
    sget-object v0, Landroidx/compose/runtime/internal/d1;->a:Landroidx/compose/runtime/internal/d1;

    .line 51
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 54
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 57
    return-void

    .line 58
    :goto_1
    sget-object v1, Landroidx/compose/runtime/internal/d1;->a:Landroidx/compose/runtime/internal/d1;

    .line 60
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 63
    invoke-static {}, Landroid/os/Trace;->endSection()V

    .line 66
    throw v0

    .line 67
    :cond_1
    return-void
.end method

.method public final o()Landroidx/collection/j3;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/collection/j3<",
            "Landroidx/compose/runtime/g7;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/internal/v0;->d:Landroidx/collection/s2;

    .line 3
    invoke-virtual {v0}, Landroidx/collection/j3;->s()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    iget-object v0, p0, Landroidx/compose/runtime/internal/v0;->d:Landroidx/collection/s2;

    .line 11
    invoke-static {}, Landroidx/collection/k3;->b()Landroidx/collection/s2;

    .line 14
    move-result-object v1

    .line 15
    iput-object v1, p0, Landroidx/compose/runtime/internal/v0;->d:Landroidx/collection/s2;

    .line 17
    iget-object v1, p0, Landroidx/compose/runtime/internal/v0;->c:Landroidx/compose/runtime/collection/d;

    .line 19
    invoke-virtual {v1}, Landroidx/compose/runtime/collection/d;->clear()V

    .line 22
    return-object v0

    .line 23
    :cond_0
    const/4 v0, 0x0

    .line 24
    return-object v0
.end method

.method public final q(Landroidx/collection/j3;)V
    .locals 0
    .param p1    # Landroidx/collection/j3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/collection/j3<",
            "Landroidx/compose/runtime/g7;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/internal/v0;->k:Landroidx/collection/j3;

    .line 3
    return-void
.end method

.method public final r(Ljava/util/Set;Landroidx/compose/runtime/tooling/l;)V
    .locals 0
    .param p1    # Ljava/util/Set;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/tooling/l;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Landroidx/compose/runtime/f7;",
            ">;",
            "Landroidx/compose/runtime/tooling/l;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/runtime/internal/v0;->i()V

    .line 4
    iput-object p1, p0, Landroidx/compose/runtime/internal/v0;->a:Ljava/util/Set;

    .line 6
    iput-object p2, p0, Landroidx/compose/runtime/internal/v0;->b:Landroidx/compose/runtime/tooling/l;

    .line 8
    return-void
.end method

.method public final t(Ljava/util/Set;Landroidx/compose/runtime/tooling/l;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .param p1    # Ljava/util/Set;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/tooling/l;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p3    # Lkotlin/jvm/functions/Function1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Landroidx/compose/runtime/f7;",
            ">;",
            "Landroidx/compose/runtime/tooling/l;",
            "Lkotlin/jvm/functions/Function1<",
            "-",
            "Landroidx/compose/runtime/internal/v0;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    :try_start_0
    invoke-virtual {p0, p1, p2}, Landroidx/compose/runtime/internal/v0;->r(Ljava/util/Set;Landroidx/compose/runtime/tooling/l;)V

    .line 4
    invoke-interface {p3, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    invoke-virtual {p0}, Landroidx/compose/runtime/internal/v0;->i()V

    .line 10
    return-void

    .line 11
    :catchall_0
    move-exception p1

    .line 12
    invoke-virtual {p0}, Landroidx/compose/runtime/internal/v0;->i()V

    .line 15
    throw p1
.end method
