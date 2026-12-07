.class public final Landroidx/compose/runtime/d7;
.super Ljava/lang/Object;
.source "PausableComposition.kt"

# interfaces
.implements Landroidx/compose/runtime/h;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/runtime/d7$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<N:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Landroidx/compose/runtime/h<",
        "TN;>;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nPausableComposition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PausableComposition.kt\nandroidx/compose/runtime/RecordingApplier\n+ 2 IntList.kt\nandroidx/collection/IntListKt\n+ 3 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 4 IntList.kt\nandroidx/collection/IntList\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,592:1\n905#2:593\n1516#3:594\n1516#3:596\n65#4:595\n1395#5,4:597\n*S KotlinDebug\n*F\n+ 1 PausableComposition.kt\nandroidx/compose/runtime/RecordingApplier\n*L\n358#1:593\n359#1:594\n417#1:596\n415#1:595\n472#1:597,4\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0001\u0018\u0000 3*\u0004\u0008\u0000\u0010\u00012\u0008\u0012\u0004\u0012\u00028\u00000\u0002:\u0001(B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0000\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\u0008\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008\u0008\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\'\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\nJ\u001f\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00028\u0000H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0017J:\u0010\u001e\u001a\u00020\u00072\u001f\u0010\u001c\u001a\u001b\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u001a\u0012\u0004\u0012\u00020\u00070\u0019\u00a2\u0006\u0002\u0008\u001b2\u0008\u0010\u001d\u001a\u0004\u0018\u00010\u001aH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008 \u0010\nJ#\u0010$\u001a\u00020\u00072\u000c\u0010!\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010#\u001a\u00020\"\u00a2\u0006\u0004\u0008$\u0010%J\r\u0010&\u001a\u00020\u0007\u00a2\u0006\u0004\u0008&\u0010\nR\u0014\u0010*\u001a\u00020\'8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008(\u0010)R\u001c\u0010-\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0+8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000e\u0010,R\"\u00102\u001a\u00028\u00008\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\u0008.\u0010/\u001a\u0004\u0008(\u00100\"\u0004\u00081\u0010\u0005\u00a8\u00064"
    }
    d2 = {
        "Landroidx/compose/runtime/d7;",
        "N",
        "Landroidx/compose/runtime/h;",
        "root",
        "<init>",
        "(Ljava/lang/Object;)V",
        "node",
        "",
        "n",
        "o",
        "()V",
        "",
        "index",
        "count",
        "b",
        "(II)V",
        "from",
        "to",
        "i",
        "(III)V",
        "clear",
        "instance",
        "m",
        "(ILjava/lang/Object;)V",
        "l",
        "Lkotlin/Function2;",
        "",
        "Lkotlin/ExtensionFunctionType;",
        "block",
        "value",
        "k",
        "(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;)V",
        "e",
        "applier",
        "Landroidx/compose/runtime/internal/v0;",
        "rememberManager",
        "q",
        "(Landroidx/compose/runtime/h;Landroidx/compose/runtime/internal/v0;)V",
        "p",
        "Landroidx/collection/y1;",
        "a",
        "Landroidx/collection/y1;",
        "operations",
        "Landroidx/collection/n2;",
        "Landroidx/collection/n2;",
        "instances",
        "c",
        "Ljava/lang/Object;",
        "()Ljava/lang/Object;",
        "r",
        "current",
        "d",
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
        "SMAP\nPausableComposition.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PausableComposition.kt\nandroidx/compose/runtime/RecordingApplier\n+ 2 IntList.kt\nandroidx/collection/IntListKt\n+ 3 ObjectList.kt\nandroidx/collection/ObjectListKt\n+ 4 IntList.kt\nandroidx/collection/IntList\n+ 5 Composer.kt\nandroidx/compose/runtime/ComposerKt\n*L\n1#1,592:1\n905#2:593\n1516#3:594\n1516#3:596\n65#4:595\n1395#5,4:597\n*S KotlinDebug\n*F\n+ 1 PausableComposition.kt\nandroidx/compose/runtime/RecordingApplier\n*L\n358#1:593\n359#1:594\n417#1:596\n415#1:595\n472#1:597,4\n*E\n"
    }
.end annotation


# static fields
.field public static final d:Landroidx/compose/runtime/d7$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final e:I = 0x8

.field public static final f:I = 0x0

.field public static final g:I = 0x1

.field public static final h:I = 0x2

.field public static final i:I = 0x3

.field public static final j:I = 0x4

.field public static final k:I = 0x5

.field public static final l:I = 0x6

.field public static final m:I = 0x7

.field public static final n:I = 0x8

.field public static final o:I = 0x9


# instance fields
.field private final a:Landroidx/collection/y1;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Landroidx/collection/n2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/n2<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private c:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TN;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .prologue
    .line 1
    new-instance v0, Landroidx/compose/runtime/d7$a;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/compose/runtime/d7;->d:Landroidx/compose/runtime/d7$a;

    .line 8
    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TN;)V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    new-instance v0, Landroidx/collection/y1;

    .line 6
    const/4 v1, 0x0

    .line 7
    const/4 v2, 0x1

    .line 8
    const/4 v3, 0x0

    .line 9
    invoke-direct {v0, v1, v2, v3}, Landroidx/collection/y1;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 12
    iput-object v0, p0, Landroidx/compose/runtime/d7;->a:Landroidx/collection/y1;

    .line 14
    new-instance v0, Landroidx/collection/n2;

    .line 16
    invoke-direct {v0, v1, v2, v3}, Landroidx/collection/n2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 19
    iput-object v0, p0, Landroidx/compose/runtime/d7;->b:Landroidx/collection/n2;

    .line 21
    iput-object p1, p0, Landroidx/compose/runtime/d7;->c:Ljava/lang/Object;

    .line 23
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TN;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/d7;->c:Ljava/lang/Object;

    .line 3
    return-object v0
.end method

.method public b(II)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/d7;->a:Landroidx/collection/y1;

    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-virtual {v0, v1}, Landroidx/collection/y1;->b0(I)Z

    .line 7
    iget-object v0, p0, Landroidx/compose/runtime/d7;->a:Landroidx/collection/y1;

    .line 9
    invoke-virtual {v0, p1}, Landroidx/collection/y1;->b0(I)Z

    .line 12
    iget-object p1, p0, Landroidx/compose/runtime/d7;->a:Landroidx/collection/y1;

    .line 14
    invoke-virtual {p1, p2}, Landroidx/collection/y1;->b0(I)Z

    .line 17
    return-void
.end method

.method public clear()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/d7;->a:Landroidx/collection/y1;

    .line 3
    const/4 v1, 0x4

    .line 4
    invoke-virtual {v0, v1}, Landroidx/collection/y1;->b0(I)Z

    .line 7
    return-void
.end method

.method public e()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/d7;->a:Landroidx/collection/y1;

    .line 3
    const/16 v1, 0x8

    .line 5
    invoke-virtual {v0, v1}, Landroidx/collection/y1;->b0(I)Z

    .line 8
    return-void
.end method

.method public i(III)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/d7;->a:Landroidx/collection/y1;

    .line 3
    const/4 v1, 0x3

    .line 4
    invoke-virtual {v0, v1}, Landroidx/collection/y1;->b0(I)Z

    .line 7
    iget-object v0, p0, Landroidx/compose/runtime/d7;->a:Landroidx/collection/y1;

    .line 9
    invoke-virtual {v0, p1}, Landroidx/collection/y1;->b0(I)Z

    .line 12
    iget-object p1, p0, Landroidx/compose/runtime/d7;->a:Landroidx/collection/y1;

    .line 14
    invoke-virtual {p1, p2}, Landroidx/collection/y1;->b0(I)Z

    .line 17
    iget-object p1, p0, Landroidx/compose/runtime/d7;->a:Landroidx/collection/y1;

    .line 19
    invoke-virtual {p1, p3}, Landroidx/collection/y1;->b0(I)Z

    .line 22
    return-void
.end method

.method public k(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;)V
    .locals 2
    .param p1    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/lang/Object;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function2<",
            "-TN;",
            "Ljava/lang/Object;",
            "Lkotlin/Unit;",
            ">;",
            "Ljava/lang/Object;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/d7;->a:Landroidx/collection/y1;

    .line 3
    const/4 v1, 0x7

    .line 4
    invoke-virtual {v0, v1}, Landroidx/collection/y1;->b0(I)Z

    .line 7
    iget-object v0, p0, Landroidx/compose/runtime/d7;->b:Landroidx/collection/n2;

    .line 9
    invoke-virtual {v0, p1}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 12
    iget-object p1, p0, Landroidx/compose/runtime/d7;->b:Landroidx/collection/n2;

    .line 14
    invoke-virtual {p1, p2}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 17
    return-void
.end method

.method public l(ILjava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITN;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/d7;->a:Landroidx/collection/y1;

    .line 3
    const/4 v1, 0x6

    .line 4
    invoke-virtual {v0, v1}, Landroidx/collection/y1;->b0(I)Z

    .line 7
    iget-object v0, p0, Landroidx/compose/runtime/d7;->a:Landroidx/collection/y1;

    .line 9
    invoke-virtual {v0, p1}, Landroidx/collection/y1;->b0(I)Z

    .line 12
    iget-object p1, p0, Landroidx/compose/runtime/d7;->b:Landroidx/collection/n2;

    .line 14
    invoke-virtual {p1, p2}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 17
    return-void
.end method

.method public m(ILjava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ITN;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/d7;->a:Landroidx/collection/y1;

    .line 3
    const/4 v1, 0x5

    .line 4
    invoke-virtual {v0, v1}, Landroidx/collection/y1;->b0(I)Z

    .line 7
    iget-object v0, p0, Landroidx/compose/runtime/d7;->a:Landroidx/collection/y1;

    .line 9
    invoke-virtual {v0, p1}, Landroidx/collection/y1;->b0(I)Z

    .line 12
    iget-object p1, p0, Landroidx/compose/runtime/d7;->b:Landroidx/collection/n2;

    .line 14
    invoke-virtual {p1, p2}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 17
    return-void
.end method

.method public n(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TN;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/d7;->a:Landroidx/collection/y1;

    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-virtual {v0, v1}, Landroidx/collection/y1;->b0(I)Z

    .line 7
    iget-object v0, p0, Landroidx/compose/runtime/d7;->b:Landroidx/collection/n2;

    .line 9
    invoke-virtual {v0, p1}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 12
    return-void
.end method

.method public o()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/d7;->a:Landroidx/collection/y1;

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {v0, v1}, Landroidx/collection/y1;->b0(I)Z

    .line 7
    return-void
.end method

.method public final p()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/runtime/d7;->a:Landroidx/collection/y1;

    .line 3
    const/16 v1, 0x9

    .line 5
    invoke-virtual {v0, v1}, Landroidx/collection/y1;->b0(I)Z

    .line 8
    return-void
.end method

.method public final q(Landroidx/compose/runtime/h;Landroidx/compose/runtime/internal/v0;)V
    .locals 11
    .param p1    # Landroidx/compose/runtime/h;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/runtime/internal/v0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/h<",
            "TN;>;",
            "Landroidx/compose/runtime/internal/v0;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v3, p0, Landroidx/compose/runtime/d7;->a:Landroidx/collection/y1;

    .line 3
    iget v0, v3, Landroidx/collection/m0;->b:I

    .line 5
    iget-object v1, p0, Landroidx/compose/runtime/d7;->b:Landroidx/collection/n2;

    .line 7
    new-instance v2, Landroidx/collection/n2;

    .line 9
    const/4 v4, 0x0

    .line 10
    const/4 v5, 0x1

    .line 11
    const/4 v6, 0x0

    .line 12
    invoke-direct {v2, v4, v5, v6}, Landroidx/collection/n2;-><init>(IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 15
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 18
    move v6, v4

    .line 19
    move v7, v6

    .line 20
    :goto_0
    if-ge v6, v0, :cond_1

    .line 22
    add-int/lit8 v8, v6, 0x1

    .line 24
    :try_start_0
    invoke-virtual {v3, v6}, Landroidx/collection/m0;->w(I)I

    .line 27
    move-result v9

    .line 28
    packed-switch v9, :pswitch_data_0

    .line 31
    goto :goto_2

    .line 32
    :pswitch_0
    invoke-interface {p1}, Landroidx/compose/runtime/h;->a()Ljava/lang/Object;

    .line 35
    move-result-object v6

    .line 36
    instance-of v9, v6, Landroidx/compose/runtime/c0;

    .line 38
    if-eqz v9, :cond_0

    .line 40
    move-object v9, v6

    .line 41
    check-cast v9, Landroidx/compose/runtime/c0;

    .line 43
    invoke-virtual {p2, v9}, Landroidx/compose/runtime/internal/v0;->k(Landroidx/compose/runtime/c0;)V

    .line 46
    goto :goto_1

    .line 47
    :catchall_0
    move-exception v0

    .line 48
    move-object p2, v0

    .line 49
    goto/16 :goto_6

    .line 51
    :catch_0
    move-exception v0

    .line 52
    move-object p2, v0

    .line 53
    move v6, v8

    .line 54
    goto/16 :goto_5

    .line 56
    :cond_0
    :goto_1
    invoke-virtual {v2, v6}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 59
    invoke-interface {p1}, Landroidx/compose/runtime/h;->e()V

    .line 62
    goto :goto_2

    .line 63
    :pswitch_1
    add-int/lit8 v6, v7, 0x1

    .line 65
    invoke-virtual {v1, v7}, Landroidx/collection/z2;->y(I)Ljava/lang/Object;

    .line 68
    move-result-object v9

    .line 69
    const-string v10, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>"

    .line 71
    invoke-static {v9, v10}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    const/4 v10, 0x2

    .line 75
    invoke-static {v9, v10}, Lkotlin/jvm/internal/TypeIntrinsics;->q(Ljava/lang/Object;I)Ljava/lang/Object;

    .line 78
    check-cast v9, Lkotlin/jvm/functions/Function2;

    .line 80
    add-int/lit8 v7, v7, 0x2

    .line 82
    invoke-virtual {v1, v6}, Landroidx/collection/z2;->y(I)Ljava/lang/Object;

    .line 85
    move-result-object v6

    .line 86
    invoke-interface {p1, v9, v6}, Landroidx/compose/runtime/h;->k(Lkotlin/jvm/functions/Function2;Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 89
    :goto_2
    move v6, v8

    .line 90
    goto :goto_0

    .line 91
    :pswitch_2
    add-int/lit8 v6, v6, 0x2

    .line 93
    :try_start_1
    invoke-virtual {v3, v8}, Landroidx/collection/m0;->w(I)I

    .line 96
    move-result v8

    .line 97
    add-int/lit8 v9, v7, 0x1

    .line 99
    invoke-virtual {v1, v7}, Landroidx/collection/z2;->y(I)Ljava/lang/Object;

    .line 102
    move-result-object v7

    .line 103
    invoke-interface {p1, v8, v7}, Landroidx/compose/runtime/h;->l(ILjava/lang/Object;)V

    .line 106
    :goto_3
    move v7, v9

    .line 107
    goto :goto_0

    .line 108
    :catch_1
    move-exception v0

    .line 109
    move-object p2, v0

    .line 110
    goto/16 :goto_5

    .line 112
    :pswitch_3
    add-int/lit8 v6, v6, 0x2

    .line 114
    invoke-virtual {v3, v8}, Landroidx/collection/m0;->w(I)I

    .line 117
    move-result v8

    .line 118
    add-int/lit8 v9, v7, 0x1

    .line 120
    invoke-virtual {v1, v7}, Landroidx/collection/z2;->y(I)Ljava/lang/Object;

    .line 123
    move-result-object v7

    .line 124
    invoke-interface {p1, v8, v7}, Landroidx/compose/runtime/h;->m(ILjava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 127
    goto :goto_3

    .line 128
    :pswitch_4
    :try_start_2
    invoke-interface {p1}, Landroidx/compose/runtime/h;->clear()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 131
    goto :goto_2

    .line 132
    :pswitch_5
    add-int/lit8 v9, v6, 0x2

    .line 134
    :try_start_3
    invoke-virtual {v3, v8}, Landroidx/collection/m0;->w(I)I

    .line 137
    move-result v8
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 138
    add-int/lit8 v10, v6, 0x3

    .line 140
    :try_start_4
    invoke-virtual {v3, v9}, Landroidx/collection/m0;->w(I)I

    .line 143
    move-result v9
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 144
    add-int/lit8 v6, v6, 0x4

    .line 146
    :try_start_5
    invoke-virtual {v3, v10}, Landroidx/collection/m0;->w(I)I

    .line 149
    move-result v10

    .line 150
    invoke-interface {p1, v8, v9, v10}, Landroidx/compose/runtime/h;->i(III)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    .line 153
    goto/16 :goto_0

    .line 155
    :catch_2
    move-exception v0

    .line 156
    move-object p2, v0

    .line 157
    move v6, v10

    .line 158
    goto :goto_5

    .line 159
    :catch_3
    move-exception v0

    .line 160
    move-object p2, v0

    .line 161
    move v6, v9

    .line 162
    goto :goto_5

    .line 163
    :pswitch_6
    add-int/lit8 v9, v6, 0x2

    .line 165
    :try_start_6
    invoke-virtual {v3, v8}, Landroidx/collection/m0;->w(I)I

    .line 168
    move-result v8
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_3
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    .line 169
    add-int/lit8 v6, v6, 0x3

    .line 171
    :try_start_7
    invoke-virtual {v3, v9}, Landroidx/collection/m0;->w(I)I

    .line 174
    move-result v9

    .line 175
    invoke-interface {p1, v8, v9}, Landroidx/compose/runtime/h;->b(II)V
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_1
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    .line 178
    goto/16 :goto_0

    .line 180
    :pswitch_7
    add-int/lit8 v6, v7, 0x1

    .line 182
    :try_start_8
    invoke-virtual {v1, v7}, Landroidx/collection/z2;->y(I)Ljava/lang/Object;

    .line 185
    move-result-object v7

    .line 186
    invoke-interface {p1, v7}, Landroidx/compose/runtime/h;->n(Ljava/lang/Object;)V

    .line 189
    move v7, v6

    .line 190
    goto :goto_2

    .line 191
    :pswitch_8
    invoke-interface {p1}, Landroidx/compose/runtime/h;->o()V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_0
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    .line 194
    goto :goto_2

    .line 195
    :cond_1
    :try_start_9
    iget p2, v1, Landroidx/collection/z2;->b:I

    .line 197
    if-ne v7, p2, :cond_2

    .line 199
    goto :goto_4

    .line 200
    :cond_2
    const-string p2, "Applier operation size mismatch"

    .line 202
    invoke-static {p2}, Landroidx/compose/runtime/j0;->d(Ljava/lang/String;)V

    .line 205
    :goto_4
    invoke-virtual {v1}, Landroidx/collection/n2;->l0()V

    .line 208
    iput v4, v3, Landroidx/collection/m0;->b:I
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_1
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    .line 210
    invoke-interface {p1}, Landroidx/compose/runtime/h;->c()V

    .line 213
    return-void

    .line 214
    :goto_5
    :try_start_a
    new-instance v0, Landroidx/compose/runtime/e0;

    .line 216
    add-int/lit8 v4, v6, -0x1

    .line 218
    move-object v5, p2

    .line 219
    invoke-direct/range {v0 .. v5}, Landroidx/compose/runtime/e0;-><init>(Landroidx/collection/z2;Landroidx/collection/z2;Landroidx/collection/m0;ILjava/lang/Throwable;)V

    .line 222
    throw v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    .line 223
    :goto_6
    invoke-interface {p1}, Landroidx/compose/runtime/h;->c()V

    .line 226
    throw p2

    .line 28
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public r(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TN;)V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/runtime/d7;->c:Ljava/lang/Object;

    .line 3
    return-void
.end method
