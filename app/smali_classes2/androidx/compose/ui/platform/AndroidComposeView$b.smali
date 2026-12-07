.class final Landroidx/compose/ui/platform/AndroidComposeView$b;
.super Landroidx/compose/ui/g0$d;
.source "AndroidComposeView.android.kt"

# interfaces
.implements Landroidx/compose/ui/relocation/a;
.implements Landroidx/compose/ui/node/k2;
.implements Landroidx/compose/ui/input/rotary/c;
.implements Landroidx/compose/ui/input/key/h;
.implements Landroidx/compose/ui/node/g0;
.implements Landroidx/compose/ui/node/r2;
.implements Landroidx/compose/ui/layout/w3;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/compose/ui/platform/AndroidComposeView;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidComposeView.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidComposeView.android.kt\nandroidx/compose/ui/platform/AndroidComposeView$RootModifierNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,4174:1\n1#2:4175\n78#3,5:4176\n*S KotlinDebug\n*F\n+ 1 AndroidComposeView.android.kt\nandroidx/compose/ui/platform/AndroidComposeView$RootModifierNode\n*L\n3702#1:4176,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00c8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\u0008B\u0007\u00a2\u0006\u0004\u0008\t\u0010\nJ#\u0010\u0011\u001a\u00020\u0010*\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J(\u0010\u001c\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0019H\u0096@\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008!\u0010\"J\u0017\u0010#\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016\u00a2\u0006\u0004\u0008#\u0010\"J\u0017\u0010%\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008%\u0010&J\u0017\u0010\'\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020$H\u0016\u00a2\u0006\u0004\u0008\'\u0010&R\"\u0010/\u001a\u00020(8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\u0008)\u0010*\u001a\u0004\u0008+\u0010,\"\u0004\u0008-\u0010.R.\u00109\u001a\u0013\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020\u001400\u00a2\u0006\u0002\u000828\u0006\u00a2\u0006\u0012\n\u0004\u00083\u00104\u0012\u0004\u00087\u00108\u001a\u0004\u00085\u00106R \u0010?\u001a\u000e\u0012\u0004\u0012\u00020;\u0012\u0004\u0012\u00020<0:8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008=\u0010>R\u0011\u0010C\u001a\u00020@8F\u00a2\u0006\u0006\u001a\u0004\u0008A\u0010BR \u0010I\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020F0E0D8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008G\u0010HR\u001a\u0010N\u001a\u0008\u0012\u0004\u0012\u00020K0J8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008L\u0010MR\u0014\u0010R\u001a\u00020O8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008P\u0010QR\u0014\u0010U\u001a\u00020;8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008S\u0010T\u00a8\u0006V"
    }
    d2 = {
        "Landroidx/compose/ui/platform/AndroidComposeView$b;",
        "Landroidx/compose/ui/g0$d;",
        "Landroidx/compose/ui/relocation/a;",
        "Landroidx/compose/ui/node/k2;",
        "Landroidx/compose/ui/input/rotary/c;",
        "Landroidx/compose/ui/input/key/h;",
        "Landroidx/compose/ui/node/g0;",
        "Landroidx/compose/ui/node/r2;",
        "Landroidx/compose/ui/layout/w3;",
        "<init>",
        "(Landroidx/compose/ui/platform/AndroidComposeView;)V",
        "Landroidx/compose/ui/layout/h1;",
        "Landroidx/compose/ui/layout/e1;",
        "measurable",
        "Landroidx/compose/ui/unit/c;",
        "constraints",
        "Landroidx/compose/ui/layout/g1;",
        "i",
        "(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;",
        "Landroidx/compose/ui/semantics/k0;",
        "",
        "w0",
        "(Landroidx/compose/ui/semantics/k0;)V",
        "Landroidx/compose/ui/layout/j0;",
        "childCoordinates",
        "Lkotlin/Function0;",
        "Lo0/j;",
        "boundsProvider",
        "n8",
        "(Landroidx/compose/ui/layout/j0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;",
        "Landroidx/compose/ui/input/rotary/e;",
        "event",
        "",
        "J9",
        "(Landroidx/compose/ui/input/rotary/e;)Z",
        "e7",
        "Landroidx/compose/ui/input/key/c;",
        "p3",
        "(Landroid/view/KeyEvent;)Z",
        "G9",
        "",
        "p",
        "I",
        "hc",
        "()I",
        "kc",
        "(I)V",
        "previousGeneration",
        "Lkotlin/Function1;",
        "Landroidx/compose/ui/layout/f3;",
        "Lkotlin/ExtensionFunctionType;",
        "q",
        "Lkotlin/jvm/functions/Function1;",
        "ic",
        "()Lkotlin/jvm/functions/Function1;",
        "jc",
        "()V",
        "rulerLambda",
        "Landroidx/collection/h3;",
        "",
        "Landroidx/compose/ui/layout/b4;",
        "S9",
        "()Landroidx/collection/h3;",
        "insetsValues",
        "Landroidx/compose/runtime/c5;",
        "gc",
        "()Landroidx/compose/runtime/c5;",
        "generation",
        "Landroidx/collection/n2;",
        "Landroidx/compose/runtime/e5;",
        "Landroid/graphics/Rect;",
        "i9",
        "()Landroidx/collection/n2;",
        "cutoutRects",
        "",
        "Landroidx/compose/ui/layout/x2;",
        "C3",
        "()Ljava/util/List;",
        "cutoutRulers",
        "Landroidx/compose/ui/layout/z;",
        "w8",
        "()Landroidx/compose/ui/layout/z;",
        "insetsListener",
        "v6",
        "()Ljava/lang/Object;",
        "traverseKey",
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
        "SMAP\nAndroidComposeView.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidComposeView.android.kt\nandroidx/compose/ui/platform/AndroidComposeView$RootModifierNode\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 InlineClassHelper.kt\nandroidx/compose/ui/internal/InlineClassHelperKt\n*L\n1#1,4174:1\n1#2:4175\n78#3,5:4176\n*S KotlinDebug\n*F\n+ 1 AndroidComposeView.android.kt\nandroidx/compose/ui/platform/AndroidComposeView$RootModifierNode\n*L\n3702#1:4176,5\n*E\n"
    }
.end annotation


# instance fields
.field private p:I

.field private final q:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/layout/f3;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field final synthetic r:Landroidx/compose/ui/platform/AndroidComposeView;


# direct methods
.method public constructor <init>(Landroidx/compose/ui/platform/AndroidComposeView;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->r:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 3
    invoke-direct {p0}, Landroidx/compose/ui/g0$d;-><init>()V

    .line 6
    const/4 p1, -0x1

    .line 7
    iput p1, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->p:I

    .line 9
    new-instance p1, Landroidx/compose/ui/platform/AndroidComposeView$b$e;

    .line 11
    invoke-direct {p1, p0}, Landroidx/compose/ui/platform/AndroidComposeView$b$e;-><init>(Landroidx/compose/ui/platform/AndroidComposeView$b;)V

    .line 14
    iput-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->q:Lkotlin/jvm/functions/Function1;

    .line 16
    return-void
.end method

.method public static synthetic jc()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method


# virtual methods
.method public C3()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Landroidx/compose/ui/layout/x2;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->r:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->U1()Landroidx/compose/ui/layout/z;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/layout/z;->g()Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public G9(Landroid/view/KeyEvent;)Z
    .locals 8
    .param p1    # Landroid/view/KeyEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-static {p1}, Landroidx/compose/ui/focus/p;->e(Landroid/view/KeyEvent;)Landroidx/compose/ui/focus/h;

    .line 4
    move-result-object v0

    .line 5
    const/4 v1, 0x0

    .line 6
    if-eqz v0, :cond_10

    .line 8
    invoke-static {p1}, Landroidx/compose/ui/input/key/e;->b(Landroid/view/KeyEvent;)I

    .line 11
    move-result p1

    .line 12
    sget-object v2, Landroidx/compose/ui/input/key/d;->b:Landroidx/compose/ui/input/key/d$a;

    .line 14
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 17
    invoke-static {}, Landroidx/compose/ui/input/key/d;->a()I

    .line 20
    move-result v2

    .line 21
    if-ne p1, v2, :cond_10

    .line 23
    sget-boolean p1, Landroidx/compose/ui/l;->c:Z

    .line 25
    const-string v2, "null cannot be cast to non-null type android.view.ViewGroup"

    .line 27
    const/4 v3, 0x1

    .line 28
    if-eqz p1, :cond_5

    .line 30
    iget-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->r:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 32
    invoke-virtual {p1}, Landroidx/compose/ui/platform/AndroidComposeView;->Y()Landroidx/compose/ui/focus/y;

    .line 35
    move-result-object p1

    .line 36
    invoke-interface {p1}, Landroidx/compose/ui/focus/y;->m()Landroidx/compose/ui/focus/z0;

    .line 39
    move-result-object p1

    .line 40
    if-eqz p1, :cond_0

    .line 42
    invoke-virtual {p1}, Landroidx/compose/ui/focus/z0;->xc()Z

    .line 45
    move-result p1

    .line 46
    if-ne p1, v3, :cond_0

    .line 48
    iget-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->r:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 50
    invoke-virtual {v0}, Landroidx/compose/ui/focus/h;->o()I

    .line 53
    move-result v4

    .line 54
    invoke-virtual {p1, v4}, Landroidx/compose/ui/platform/AndroidComposeView;->X(I)Z

    .line 57
    move-result p1

    .line 58
    if-eqz p1, :cond_0

    .line 60
    goto/16 :goto_5

    .line 62
    :cond_0
    iget-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->r:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 64
    invoke-virtual {p1}, Landroidx/compose/ui/platform/AndroidComposeView;->u0()Lo0/j;

    .line 67
    move-result-object p1

    .line 68
    iget-object v4, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->r:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 70
    invoke-virtual {v4}, Landroidx/compose/ui/platform/AndroidComposeView;->Y()Landroidx/compose/ui/focus/y;

    .line 73
    move-result-object v4

    .line 74
    invoke-virtual {v0}, Landroidx/compose/ui/focus/h;->o()I

    .line 77
    move-result v5

    .line 78
    new-instance v6, Landroidx/compose/ui/platform/AndroidComposeView$b$c;

    .line 80
    invoke-direct {v6, v0}, Landroidx/compose/ui/platform/AndroidComposeView$b$c;-><init>(Landroidx/compose/ui/focus/h;)V

    .line 83
    invoke-interface {v4, v5, p1, v6}, Landroidx/compose/ui/focus/y;->F(ILo0/j;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;

    .line 86
    move-result-object p1

    .line 87
    if-eqz p1, :cond_1

    .line 89
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 92
    move-result p1

    .line 93
    goto :goto_0

    .line 94
    :cond_1
    move p1, v3

    .line 95
    :goto_0
    if-eqz p1, :cond_2

    .line 97
    goto/16 :goto_5

    .line 99
    :cond_2
    invoke-virtual {v0}, Landroidx/compose/ui/focus/h;->o()I

    .line 102
    move-result p1

    .line 103
    invoke-static {p1}, Landroidx/compose/ui/focus/a0;->a(I)Z

    .line 106
    move-result p1

    .line 107
    if-eqz p1, :cond_10

    .line 109
    invoke-virtual {v0}, Landroidx/compose/ui/focus/h;->o()I

    .line 112
    move-result p1

    .line 113
    invoke-static {p1}, Landroidx/compose/ui/focus/p;->c(I)Ljava/lang/Integer;

    .line 116
    move-result-object p1

    .line 117
    if-eqz p1, :cond_3

    .line 119
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 122
    move-result p1

    .line 123
    goto :goto_1

    .line 124
    :cond_3
    const/4 p1, 0x2

    .line 125
    :goto_1
    invoke-static {}, Landroid/view/FocusFinder;->getInstance()Landroid/view/FocusFinder;

    .line 128
    move-result-object v3

    .line 129
    iget-object v4, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->r:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 131
    invoke-virtual {v4}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 134
    move-result-object v4

    .line 135
    invoke-static {v4, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 138
    check-cast v4, Landroid/view/ViewGroup;

    .line 140
    iget-object v2, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->r:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 142
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 145
    invoke-virtual {v3, v4, v2, p1}, Landroid/view/FocusFinder;->findNextFocus(Landroid/view/ViewGroup;Landroid/view/View;I)Landroid/view/View;

    .line 148
    move-result-object p1

    .line 149
    if-eqz p1, :cond_4

    .line 151
    iget-object v2, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->r:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 153
    invoke-virtual {p1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 156
    move-result p1

    .line 157
    if-eqz p1, :cond_10

    .line 159
    :cond_4
    iget-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->r:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 161
    invoke-virtual {p1}, Landroidx/compose/ui/platform/AndroidComposeView;->Y()Landroidx/compose/ui/focus/y;

    .line 164
    move-result-object p1

    .line 165
    invoke-virtual {v0}, Landroidx/compose/ui/focus/h;->o()I

    .line 168
    move-result v0

    .line 169
    invoke-interface {p1, v0}, Landroidx/compose/ui/focus/y;->u(I)Z

    .line 172
    move-result p1

    .line 173
    return p1

    .line 174
    :cond_5
    invoke-virtual {v0}, Landroidx/compose/ui/focus/h;->o()I

    .line 177
    move-result p1

    .line 178
    invoke-static {p1}, Landroidx/compose/ui/focus/p;->c(I)Ljava/lang/Integer;

    .line 181
    move-result-object p1

    .line 182
    sget-boolean v4, Landroidx/compose/ui/l;->b:Z

    .line 184
    if-eqz v4, :cond_6

    .line 186
    iget-object v4, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->r:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 188
    invoke-virtual {v4}, Landroid/view/View;->hasFocus()Z

    .line 191
    move-result v4

    .line 192
    if-eqz v4, :cond_6

    .line 194
    if-eqz p1, :cond_6

    .line 196
    iget-object v4, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->r:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 198
    invoke-virtual {v0}, Landroidx/compose/ui/focus/h;->o()I

    .line 201
    move-result v5

    .line 202
    invoke-virtual {v4, v5}, Landroidx/compose/ui/platform/AndroidComposeView;->X(I)Z

    .line 205
    move-result v4

    .line 206
    if-eqz v4, :cond_6

    .line 208
    goto/16 :goto_5

    .line 210
    :cond_6
    iget-object v4, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->r:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 212
    invoke-virtual {v4}, Landroidx/compose/ui/platform/AndroidComposeView;->u0()Lo0/j;

    .line 215
    move-result-object v4

    .line 216
    iget-object v5, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->r:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 218
    invoke-virtual {v5}, Landroidx/compose/ui/platform/AndroidComposeView;->Y()Landroidx/compose/ui/focus/y;

    .line 221
    move-result-object v5

    .line 222
    invoke-virtual {v0}, Landroidx/compose/ui/focus/h;->o()I

    .line 225
    move-result v6

    .line 226
    new-instance v7, Landroidx/compose/ui/platform/AndroidComposeView$b$d;

    .line 228
    invoke-direct {v7, v0}, Landroidx/compose/ui/platform/AndroidComposeView$b$d;-><init>(Landroidx/compose/ui/focus/h;)V

    .line 231
    invoke-interface {v5, v6, v4, v7}, Landroidx/compose/ui/focus/y;->F(ILo0/j;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;

    .line 234
    move-result-object v5

    .line 235
    if-eqz v5, :cond_7

    .line 237
    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    .line 240
    move-result v5

    .line 241
    goto :goto_2

    .line 242
    :cond_7
    move v5, v3

    .line 243
    :goto_2
    if-eqz v5, :cond_8

    .line 245
    goto/16 :goto_5

    .line 247
    :cond_8
    invoke-virtual {v0}, Landroidx/compose/ui/focus/h;->o()I

    .line 250
    move-result v5

    .line 251
    invoke-static {v5}, Landroidx/compose/ui/focus/a0;->a(I)Z

    .line 254
    move-result v5

    .line 255
    if-nez v5, :cond_9

    .line 257
    goto/16 :goto_6

    .line 259
    :cond_9
    const/4 v5, 0x0

    .line 260
    if-eqz p1, :cond_d

    .line 262
    iget-object v6, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->r:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 264
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 267
    move-result v7

    .line 268
    invoke-static {v6, v7}, Landroidx/compose/ui/platform/AndroidComposeView;->W0(Landroidx/compose/ui/platform/AndroidComposeView;I)Landroid/view/View;

    .line 271
    move-result-object v6

    .line 272
    iget-object v7, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->r:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 274
    invoke-static {v6, v7}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 277
    move-result v7

    .line 278
    if-nez v7, :cond_a

    .line 280
    goto :goto_3

    .line 281
    :cond_a
    move-object v6, v5

    .line 282
    :goto_3
    if-eqz v6, :cond_d

    .line 284
    if-eqz v4, :cond_b

    .line 286
    invoke-static {v4}, Landroidx/compose/ui/graphics/v4;->b(Lo0/j;)Landroid/graphics/Rect;

    .line 289
    move-result-object v4

    .line 290
    goto :goto_4

    .line 291
    :cond_b
    move-object v4, v5

    .line 292
    :goto_4
    if-eqz v4, :cond_c

    .line 294
    iget-object v7, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->r:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 296
    invoke-virtual {v7}, Landroid/view/View;->getRootView()Landroid/view/View;

    .line 299
    move-result-object v7

    .line 300
    invoke-static {v7, v2}, Lkotlin/jvm/internal/Intrinsics;->n(Ljava/lang/Object;Ljava/lang/String;)V

    .line 303
    check-cast v7, Landroid/view/ViewGroup;

    .line 305
    iget-object v2, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->r:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 307
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 310
    invoke-virtual {v7, v2, v4}, Landroid/view/ViewGroup;->offsetDescendantRectToMyCoords(Landroid/view/View;Landroid/graphics/Rect;)V

    .line 313
    invoke-virtual {v7, v6, v4}, Landroid/view/ViewGroup;->offsetRectIntoDescendantCoords(Landroid/view/View;Landroid/graphics/Rect;)V

    .line 316
    invoke-static {v6, p1, v4}, Landroidx/compose/ui/focus/p;->b(Landroid/view/View;Ljava/lang/Integer;Landroid/graphics/Rect;)Z

    .line 319
    move-result p1

    .line 320
    if-eqz p1, :cond_d

    .line 322
    goto :goto_5

    .line 323
    :cond_c
    const-string p1, "Invalid rect"

    .line 325
    invoke-static {p1}, Landroidx/compose/ui/autofill/a;->a(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    .line 328
    move-result-object p1

    .line 329
    throw p1

    .line 330
    :cond_d
    iget-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->r:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 332
    invoke-virtual {p1}, Landroidx/compose/ui/platform/AndroidComposeView;->Y()Landroidx/compose/ui/focus/y;

    .line 335
    move-result-object p1

    .line 336
    invoke-virtual {v0}, Landroidx/compose/ui/focus/h;->o()I

    .line 339
    move-result v2

    .line 340
    invoke-interface {p1, v1, v3, v1, v2}, Landroidx/compose/ui/focus/y;->s(ZZZI)Z

    .line 343
    move-result p1

    .line 344
    if-nez p1, :cond_e

    .line 346
    goto :goto_5

    .line 347
    :cond_e
    iget-object p1, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->r:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 349
    invoke-virtual {p1}, Landroidx/compose/ui/platform/AndroidComposeView;->Y()Landroidx/compose/ui/focus/y;

    .line 352
    move-result-object p1

    .line 353
    invoke-virtual {v0}, Landroidx/compose/ui/focus/h;->o()I

    .line 356
    move-result v1

    .line 357
    new-instance v2, Landroidx/compose/ui/platform/AndroidComposeView$b$b;

    .line 359
    invoke-direct {v2, v0}, Landroidx/compose/ui/platform/AndroidComposeView$b$b;-><init>(Landroidx/compose/ui/focus/h;)V

    .line 362
    invoke-interface {p1, v1, v5, v2}, Landroidx/compose/ui/focus/y;->F(ILo0/j;Lkotlin/jvm/functions/Function1;)Ljava/lang/Boolean;

    .line 365
    move-result-object p1

    .line 366
    if-eqz p1, :cond_f

    .line 368
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 371
    move-result p1

    .line 372
    return p1

    .line 373
    :cond_f
    :goto_5
    return v3

    .line 374
    :cond_10
    :goto_6
    return v1
.end method

.method public J9(Landroidx/compose/ui/input/rotary/e;)Z
    .locals 0
    .param p1    # Landroidx/compose/ui/input/rotary/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public S9()Landroidx/collection/h3;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/collection/h3<",
            "Ljava/lang/Object;",
            "Landroidx/compose/ui/layout/b4;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->r:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->U1()Landroidx/compose/ui/layout/z;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/layout/z;->j()Landroidx/collection/h3;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public e7(Landroidx/compose/ui/input/rotary/e;)Z
    .locals 0
    .param p1    # Landroidx/compose/ui/input/rotary/e;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public final gc()Landroidx/compose/runtime/c5;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->r:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->U1()Landroidx/compose/ui/layout/z;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/layout/z;->i()Landroidx/compose/runtime/c5;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final hc()I
    .locals 1

    .prologue
    .line 1
    iget v0, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->p:I

    .line 3
    return v0
.end method

.method public i(Landroidx/compose/ui/layout/h1;Landroidx/compose/ui/layout/e1;J)Landroidx/compose/ui/layout/g1;
    .locals 8
    .param p1    # Landroidx/compose/ui/layout/h1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/layout/e1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    invoke-interface {p2, p3, p4}, Landroidx/compose/ui/layout/e1;->Z0(J)Landroidx/compose/ui/layout/t2;

    .line 4
    move-result-object p2

    .line 5
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->w1()I

    .line 8
    move-result v1

    .line 9
    invoke-virtual {p2}, Landroidx/compose/ui/layout/t2;->t1()I

    .line 12
    move-result v2

    .line 13
    iget-object v4, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->q:Lkotlin/jvm/functions/Function1;

    .line 15
    new-instance v5, Landroidx/compose/ui/platform/AndroidComposeView$b$a;

    .line 17
    invoke-direct {v5, p2}, Landroidx/compose/ui/platform/AndroidComposeView$b$a;-><init>(Landroidx/compose/ui/layout/t2;)V

    .line 20
    const/4 v7, 0x0

    .line 21
    const/4 v3, 0x0

    .line 22
    const/4 v6, 0x4

    .line 23
    move-object v0, p1

    .line 24
    invoke-static/range {v0 .. v7}, Landroidx/compose/ui/layout/h1;->m6(Landroidx/compose/ui/layout/h1;IILjava/util/Map;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/compose/ui/layout/g1;

    .line 27
    move-result-object p1

    .line 28
    return-object p1
.end method

.method public i9()Landroidx/collection/n2;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/collection/n2<",
            "Landroidx/compose/runtime/e5<",
            "Landroid/graphics/Rect;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->r:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->U1()Landroidx/compose/ui/layout/z;

    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, Landroidx/compose/ui/layout/z;->h()Landroidx/collection/n2;

    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public final ic()Lkotlin/jvm/functions/Function1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/jvm/functions/Function1<",
            "Landroidx/compose/ui/layout/f3;",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->q:Lkotlin/jvm/functions/Function1;

    .line 3
    return-object v0
.end method

.method public final kc(I)V
    .locals 0

    .prologue
    .line 1
    iput p1, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->p:I

    .line 3
    return-void
.end method

.method public n8(Landroidx/compose/ui/layout/j0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;
    .locals 2
    .param p1    # Landroidx/compose/ui/layout/j0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Lkotlin/coroutines/Continuation;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/layout/j0;",
            "Lkotlin/jvm/functions/Function0<",
            "Lo0/j;",
            ">;",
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
    invoke-static {p1}, Landroidx/compose/ui/layout/k0;->h(Landroidx/compose/ui/layout/j0;)J

    .line 4
    move-result-wide v0

    .line 5
    invoke-interface {p2}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lo0/j;

    .line 11
    if-eqz p1, :cond_0

    .line 13
    invoke-virtual {p1, v0, v1}, Lo0/j;->T(J)Lo0/j;

    .line 16
    move-result-object p1

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    const/4 p1, 0x0

    .line 19
    :goto_0
    if-eqz p1, :cond_1

    .line 21
    iget-object p2, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->r:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 23
    invoke-static {p1}, Landroidx/compose/ui/graphics/v4;->b(Lo0/j;)Landroid/graphics/Rect;

    .line 26
    move-result-object p1

    .line 27
    const/4 p3, 0x0

    .line 28
    invoke-virtual {p2, p1, p3}, Landroid/view/View;->requestRectangleOnScreen(Landroid/graphics/Rect;Z)Z

    .line 31
    :cond_1
    sget-object p1, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 33
    return-object p1
.end method

.method public p3(Landroid/view/KeyEvent;)Z
    .locals 0
    .param p1    # Landroid/view/KeyEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 p1, 0x0

    .line 2
    return p1
.end method

.method public v6()Ljava/lang/Object;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    const-string v0, "androidx.compose.ui.layout.WindowInsetsRulers"

    .line 3
    return-object v0
.end method

.method public w0(Landroidx/compose/ui/semantics/k0;)V
    .locals 0
    .param p1    # Landroidx/compose/ui/semantics/k0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    return-void
.end method

.method public w8()Landroidx/compose/ui/layout/z;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/platform/AndroidComposeView$b;->r:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AndroidComposeView;->U1()Landroidx/compose/ui/layout/z;

    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method
