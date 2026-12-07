.class final Landroidx/compose/ui/viewinterop/t;
.super Landroidx/compose/ui/g0$d;
.source "FocusGroupNode.android.kt"

# interfaces
.implements Landroidx/compose/ui/focus/g0;
.implements Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener;


# annotations
.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nFocusGroupNode.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusGroupNode.android.kt\nandroidx/compose/ui/viewinterop/FocusGroupPropertiesNode\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,346:1\n119#2:347\n251#3:348\n213#3,8:349\n221#3,6:361\n573#3:367\n586#3,12:368\n602#3,2:381\n604#3,8:386\n612#3,9:397\n621#3,8:409\n228#3,3:417\n57#4,4:357\n247#5:380\n240#6,3:383\n243#6,3:406\n1107#7:394\n1085#7,2:395\n*S KotlinDebug\n*F\n+ 1 FocusGroupNode.android.kt\nandroidx/compose/ui/viewinterop/FocusGroupPropertiesNode\n*L\n220#1:347\n220#1:348\n220#1:349,8\n220#1:361,6\n220#1:367\n220#1:368,12\n220#1:381,2\n220#1:386,8\n220#1:397,9\n220#1:409,8\n220#1:417,3\n220#1:357,4\n220#1:380\n220#1:383,3\n220#1:406,3\n220#1:394\n220#1:395,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\r\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\t\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ#\u0010\u0011\u001a\u00020\u000b2\u0008\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000eH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0005J\u000f\u0010\u0014\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0005R$\u0010\u001b\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u0015\u0010\u0016\u001a\u0004\u0008\u0017\u0010\u0018\"\u0004\u0008\u0019\u0010\u001aR$\u0010#\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008\u001d\u0010\u001e\u001a\u0004\u0008\u001f\u0010 \"\u0004\u0008!\u0010\"R(\u0010+\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u000b0$\u00a2\u0006\u0002\u0008&8\u0006\u00a2\u0006\u000c\n\u0004\u0008\'\u0010(\u001a\u0004\u0008)\u0010*R(\u0010.\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u000b0$\u00a2\u0006\u0002\u0008&8\u0006\u00a2\u0006\u000c\n\u0004\u0008,\u0010(\u001a\u0004\u0008-\u0010*\u00a8\u0006/"
    }
    d2 = {
        "Landroidx/compose/ui/viewinterop/t;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/focus/g0;",
        "Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener;",
        "<init>",
        "()V",
        "Landroidx/compose/ui/focus/z0;",
        "hc",
        "()Landroidx/compose/ui/focus/z0;",
        "Landroidx/compose/ui/focus/c0;",
        "focusProperties",
        "",
        "u9",
        "(Landroidx/compose/ui/focus/c0;)V",
        "Landroid/view/View;",
        "oldFocus",
        "newFocus",
        "onGlobalFocusChanged",
        "(Landroid/view/View;Landroid/view/View;)V",
        "Pb",
        "Qb",
        "p",
        "Landroid/view/View;",
        "ic",
        "()Landroid/view/View;",
        "mc",
        "(Landroid/view/View;)V",
        "focusedChild",
        "Landroid/view/ViewTreeObserver;",
        "q",
        "Landroid/view/ViewTreeObserver;",
        "gc",
        "()Landroid/view/ViewTreeObserver;",
        "lc",
        "(Landroid/view/ViewTreeObserver;)V",
        "attachedViewTreeObserver",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/focus/i;",
        "Lkotlin/ExtensionFunctionType;",
        "r",
        "Lkotlin/jvm/functions/Function1;",
        "jc",
        "()Lkotlin/jvm/functions/Function1;",
        "onEnter",
        "s",
        "kc",
        "onExit",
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
        "SMAP\nFocusGroupNode.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FocusGroupNode.android.kt\nandroidx/compose/ui/viewinterop/FocusGroupPropertiesNode\n+ 2 NodeKind.kt\nandroidx/compose/ui/node/Nodes\n+ 3 DelegatableNode.kt\nandroidx/compose/ui/node/DelegatableNodeKt\n+ 4 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n+ 5 Modifier.kt\nandroidx/compose/ui/Modifier$Node\n+ 6 DelegatingNode.kt\nandroidx/compose/ui/node/DelegatingNode\n+ 7 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n*L\n1#1,346:1\n119#2:347\n251#3:348\n213#3,8:349\n221#3,6:361\n573#3:367\n586#3,12:368\n602#3,2:381\n604#3,8:386\n612#3,9:397\n621#3,8:409\n228#3,3:417\n57#4,4:357\n247#5:380\n240#6,3:383\n243#6,3:406\n1107#7:394\n1085#7,2:395\n*S KotlinDebug\n*F\n+ 1 FocusGroupNode.android.kt\nandroidx/compose/ui/viewinterop/FocusGroupPropertiesNode\n*L\n220#1:347\n220#1:348\n220#1:349,8\n220#1:361,6\n220#1:367\n220#1:368,12\n220#1:381,2\n220#1:386,8\n220#1:397,9\n220#1:409,8\n220#1:417,3\n220#1:357,4\n220#1:380\n220#1:383,3\n220#1:406,3\n220#1:394\n220#1:395,2\n*E\n"
    }
.end annotation


# instance fields
.field private p:Landroid/view/View;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private q:Landroid/view/ViewTreeObserver;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final r:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/focus/i;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final s:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/focus/i;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    .prologue
    .line 1
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 4
    new-instance v0, Landroidx/compose/ui/viewinterop/t$a;

    .line 6
    invoke-direct {v0, p0}, Landroidx/compose/ui/viewinterop/t$a;-><init>(Landroidx/compose/ui/viewinterop/t;)V

    .line 9
    iput-object v0, p0, Landroidx/compose/ui/viewinterop/t;->r:Lkotlin/jvm/functions/Function1;

    .line 11
    new-instance v0, Landroidx/compose/ui/viewinterop/t$b;

    .line 13
    invoke-direct {v0, p0}, Landroidx/compose/ui/viewinterop/t$b;-><init>(Landroidx/compose/ui/viewinterop/t;)V

    .line 16
    iput-object v0, p0, Landroidx/compose/ui/viewinterop/t;->s:Lkotlin/jvm/functions/Function1;

    .line 18
    return-void
.end method

.method private final hc()Landroidx/compose/ui/focus/z0;
    .locals 10

    .prologue
    .line 1
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Lb()Z

    .line 8
    move-result v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    const-string v0, "visitLocalDescendants called on an unattached node"

    .line 13
    invoke-static {v0}, Lu0/a;->i(Ljava/lang/String;)V

    .line 16
    :cond_0
    invoke-virtual {p0}, Landroidx/compose/ui/g0$d;->z()Landroidx/compose/ui/g0$d;

    .line 19
    move-result-object v0

    .line 20
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->yb()I

    .line 23
    move-result v1

    .line 24
    and-int/lit16 v1, v1, 0x400

    .line 26
    if-eqz v1, :cond_a

    .line 28
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 31
    move-result-object v0

    .line 32
    const/4 v1, 0x0

    .line 33
    move v2, v1

    .line 34
    :goto_0
    if-eqz v0, :cond_a

    .line 36
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 39
    move-result v3

    .line 40
    and-int/lit16 v3, v3, 0x400

    .line 42
    if-eqz v3, :cond_9

    .line 44
    const/4 v3, 0x0

    .line 45
    move-object v4, v0

    .line 46
    move-object v5, v3

    .line 47
    :goto_1
    if-eqz v4, :cond_9

    .line 49
    instance-of v6, v4, Landroidx/compose/ui/focus/z0;

    .line 51
    const/4 v7, 0x1

    .line 52
    if-eqz v6, :cond_2

    .line 54
    move-object v6, v4

    .line 55
    check-cast v6, Landroidx/compose/ui/focus/z0;

    .line 57
    if-eqz v2, :cond_1

    .line 59
    return-object v6

    .line 60
    :cond_1
    move v6, v1

    .line 61
    move v2, v7

    .line 62
    goto :goto_2

    .line 63
    :cond_2
    move v6, v7

    .line 64
    :goto_2
    if-eqz v6, :cond_8

    .line 66
    invoke-virtual {v4}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 69
    move-result v6

    .line 70
    and-int/lit16 v6, v6, 0x400

    .line 72
    if-eqz v6, :cond_8

    .line 74
    instance-of v6, v4, Landroidx/compose/ui/node/m;

    .line 76
    if-eqz v6, :cond_8

    .line 78
    move-object v6, v4

    .line 79
    check-cast v6, Landroidx/compose/ui/node/m;

    .line 81
    invoke-virtual {v6}, Landroidx/compose/ui/node/m;->jc()Landroidx/compose/ui/g0$d;

    .line 84
    move-result-object v6

    .line 85
    move v8, v1

    .line 86
    :goto_3
    if-eqz v6, :cond_7

    .line 88
    invoke-virtual {v6}, Landroidx/compose/ui/g0$d;->Eb()I

    .line 91
    move-result v9

    .line 92
    and-int/lit16 v9, v9, 0x400

    .line 94
    if-eqz v9, :cond_6

    .line 96
    add-int/lit8 v8, v8, 0x1

    .line 98
    if-ne v8, v7, :cond_3

    .line 100
    move-object v4, v6

    .line 101
    goto :goto_4

    .line 102
    :cond_3
    if-nez v5, :cond_4

    .line 104
    new-instance v5, Landroidx/compose/runtime/collection/d;

    .line 106
    const/16 v9, 0x10

    .line 108
    new-array v9, v9, [Landroidx/compose/ui/g0$d;

    .line 110
    invoke-direct {v5, v9, v1}, Landroidx/compose/runtime/collection/d;-><init>([Ljava/lang/Object;I)V

    .line 113
    :cond_4
    if-eqz v4, :cond_5

    .line 115
    invoke-virtual {v5, v4}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 118
    move-object v4, v3

    .line 119
    :cond_5
    invoke-virtual {v5, v6}, Landroidx/compose/runtime/collection/d;->add(Ljava/lang/Object;)Z

    .line 122
    :cond_6
    :goto_4
    invoke-virtual {v6}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 125
    move-result-object v6

    .line 126
    goto :goto_3

    .line 127
    :cond_7
    if-ne v8, v7, :cond_8

    .line 129
    goto :goto_1

    .line 130
    :cond_8
    invoke-static {v5}, Landroidx/compose/ui/node/k;->b(Landroidx/compose/runtime/collection/d;)Landroidx/compose/ui/g0$d;

    .line 133
    move-result-object v4

    .line 134
    goto :goto_1

    .line 135
    :cond_9
    invoke-virtual {v0}, Landroidx/compose/ui/g0$d;->zb()Landroidx/compose/ui/g0$d;

    .line 138
    move-result-object v0

    .line 139
    goto :goto_0

    .line 140
    :cond_a
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 142
    const-string v1, "Could not find focus target of embedded view wrapper"

    .line 144
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 147
    throw v0
.end method


# virtual methods
.method public Pb()V
    .locals 1

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/l;->a(Landroidx/compose/ui/node/j;)Landroid/view/View;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 8
    move-result-object v0

    .line 9
    iput-object v0, p0, Landroidx/compose/ui/viewinterop/t;->q:Landroid/view/ViewTreeObserver;

    .line 11
    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->addOnGlobalFocusChangeListener(Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener;)V

    .line 14
    return-void
.end method

.method public Qb()V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/viewinterop/t;->q:Landroid/view/ViewTreeObserver;

    .line 3
    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {v0}, Landroid/view/ViewTreeObserver;->isAlive()Z

    .line 8
    move-result v1

    .line 9
    if-eqz v1, :cond_0

    .line 11
    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnGlobalFocusChangeListener(Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener;)V

    .line 14
    :cond_0
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, Landroidx/compose/ui/viewinterop/t;->q:Landroid/view/ViewTreeObserver;

    .line 17
    invoke-static {p0}, Landroidx/compose/ui/node/l;->a(Landroidx/compose/ui/node/j;)Landroid/view/View;

    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v1}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    .line 24
    move-result-object v1

    .line 25
    invoke-virtual {v1, p0}, Landroid/view/ViewTreeObserver;->removeOnGlobalFocusChangeListener(Landroid/view/ViewTreeObserver$OnGlobalFocusChangeListener;)V

    .line 28
    iput-object v0, p0, Landroidx/compose/ui/viewinterop/t;->p:Landroid/view/View;

    .line 30
    return-void
.end method

.method public final gc()Landroid/view/ViewTreeObserver;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/viewinterop/t;->q:Landroid/view/ViewTreeObserver;

    .line 3
    return-object v0
.end method

.method public final ic()Landroid/view/View;
    .locals 1
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/viewinterop/t;->p:Landroid/view/View;

    .line 3
    return-object v0
.end method

.method public final jc()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/focus/i;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/viewinterop/t;->r:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final kc()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/focus/i;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/viewinterop/t;->s:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final lc(Landroid/view/ViewTreeObserver;)V
    .locals 0
    .param p1    # Landroid/view/ViewTreeObserver;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/viewinterop/t;->q:Landroid/view/ViewTreeObserver;

    .line 3
    return-void
.end method

.method public final mc(Landroid/view/View;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/viewinterop/t;->p:Landroid/view/View;

    .line 3
    return-void
.end method

.method public onGlobalFocusChanged(Landroid/view/View;Landroid/view/View;)V
    .locals 6
    .param p1    # Landroid/view/View;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .param p2    # Landroid/view/View;
        .annotation build Lqd/m;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p0}, Landroidx/compose/ui/node/k;->z(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/l0;

    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Landroidx/compose/ui/node/l0;->K0()Landroidx/compose/ui/node/z1;

    .line 8
    move-result-object v0

    .line 9
    if-nez v0, :cond_0

    .line 11
    goto/16 :goto_2

    .line 13
    :cond_0
    invoke-static {p0}, Landroidx/compose/ui/viewinterop/r;->c(Landroidx/compose/ui/g0$d;)Landroid/view/View;

    .line 16
    move-result-object v0

    .line 17
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 20
    move-result-object v1

    .line 21
    invoke-interface {v1}, Landroidx/compose/ui/node/z1;->Y()Landroidx/compose/ui/focus/y;

    .line 24
    move-result-object v1

    .line 25
    invoke-static {p0}, Landroidx/compose/ui/node/k;->A(Landroidx/compose/ui/node/j;)Landroidx/compose/ui/node/z1;

    .line 28
    move-result-object v2

    .line 29
    const/4 v3, 0x1

    .line 30
    const/4 v4, 0x0

    .line 31
    if-eqz p1, :cond_1

    .line 33
    invoke-virtual {p1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 36
    move-result v5

    .line 37
    if-nez v5, :cond_1

    .line 39
    invoke-static {v0, p1}, Landroidx/compose/ui/viewinterop/r;->a(Landroid/view/View;Landroid/view/View;)Z

    .line 42
    move-result p1

    .line 43
    if-eqz p1, :cond_1

    .line 45
    move p1, v3

    .line 46
    goto :goto_0

    .line 47
    :cond_1
    move p1, v4

    .line 48
    :goto_0
    if-eqz p2, :cond_2

    .line 50
    invoke-virtual {p2, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 53
    move-result v2

    .line 54
    if-nez v2, :cond_2

    .line 56
    invoke-static {v0, p2}, Landroidx/compose/ui/viewinterop/r;->a(Landroid/view/View;Landroid/view/View;)Z

    .line 59
    move-result v0

    .line 60
    if-eqz v0, :cond_2

    .line 62
    move v0, v3

    .line 63
    goto :goto_1

    .line 64
    :cond_2
    move v0, v4

    .line 65
    :goto_1
    if-eqz p1, :cond_3

    .line 67
    if-eqz v0, :cond_3

    .line 69
    iput-object p2, p0, Landroidx/compose/ui/viewinterop/t;->p:Landroid/view/View;

    .line 71
    return-void

    .line 72
    :cond_3
    if-eqz v0, :cond_4

    .line 74
    iput-object p2, p0, Landroidx/compose/ui/viewinterop/t;->p:Landroid/view/View;

    .line 76
    invoke-direct {p0}, Landroidx/compose/ui/viewinterop/t;->hc()Landroidx/compose/ui/focus/z0;

    .line 79
    move-result-object p1

    .line 80
    invoke-virtual {p1}, Landroidx/compose/ui/focus/z0;->uc()Landroidx/compose/ui/focus/w0;

    .line 83
    move-result-object p2

    .line 84
    invoke-virtual {p2}, Landroidx/compose/ui/focus/w0;->c()Z

    .line 87
    move-result p2

    .line 88
    if-nez p2, :cond_5

    .line 90
    invoke-static {p1}, Landroidx/compose/ui/focus/b1;->l(Landroidx/compose/ui/focus/z0;)Z

    .line 93
    return-void

    .line 94
    :cond_4
    const/4 p2, 0x0

    .line 95
    if-eqz p1, :cond_6

    .line 97
    iput-object p2, p0, Landroidx/compose/ui/viewinterop/t;->p:Landroid/view/View;

    .line 99
    invoke-direct {p0}, Landroidx/compose/ui/viewinterop/t;->hc()Landroidx/compose/ui/focus/z0;

    .line 102
    move-result-object p1

    .line 103
    invoke-virtual {p1}, Landroidx/compose/ui/focus/z0;->uc()Landroidx/compose/ui/focus/w0;

    .line 106
    move-result-object p1

    .line 107
    invoke-virtual {p1}, Landroidx/compose/ui/focus/w0;->a()Z

    .line 110
    move-result p1

    .line 111
    if-eqz p1, :cond_5

    .line 113
    sget-object p1, Landroidx/compose/ui/focus/h;->b:Landroidx/compose/ui/focus/h$a;

    .line 115
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 118
    invoke-static {}, Landroidx/compose/ui/focus/h;->c()I

    .line 121
    move-result p1

    .line 122
    invoke-interface {v1, v4, v3, v4, p1}, Landroidx/compose/ui/focus/y;->s(ZZZI)Z

    .line 125
    :cond_5
    :goto_2
    return-void

    .line 126
    :cond_6
    iput-object p2, p0, Landroidx/compose/ui/viewinterop/t;->p:Landroid/view/View;

    .line 128
    return-void
.end method

.method public u9(Landroidx/compose/ui/focus/c0;)V
    .locals 1
    .param p1    # Landroidx/compose/ui/focus/c0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-interface {p1, v0}, Landroidx/compose/ui/focus/c0;->M(Z)V

    .line 5
    iget-object v0, p0, Landroidx/compose/ui/viewinterop/t;->r:Lkotlin/jvm/functions/Function1;

    .line 7
    invoke-interface {p1, v0}, Landroidx/compose/ui/focus/c0;->X(Lkotlin/jvm/functions/Function1;)V

    .line 10
    iget-object v0, p0, Landroidx/compose/ui/viewinterop/t;->s:Lkotlin/jvm/functions/Function1;

    .line 12
    invoke-interface {p1, v0}, Landroidx/compose/ui/focus/c0;->c0(Lkotlin/jvm/functions/Function1;)V

    .line 15
    return-void
.end method
