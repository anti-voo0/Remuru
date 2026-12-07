.class final Landroidx/compose/ui/window/n;
.super Landroidx/activity/i0;
.source "AndroidDialog.android.kt"

# interfaces
.implements Landroidx/compose/ui/platform/o5;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/compose/ui/window/n$c;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nAndroidDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/DialogWrapper\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,831:1\n118#2:832\n1#3:833\n*S KotlinDebug\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/DialogWrapper\n*L\n540#1:832\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0002\u0018\u00002\u00020\u00012\u00020\u0002B=\u0012\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0002\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J(\u0010%\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\u0011\u0010$\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0008#\u00a2\u0006\u0004\u0008%\u0010&J+\u0010\'\u001a\u00020\u00042\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\'\u0010(J\r\u0010)\u001a\u00020\u0004\u00a2\u0006\u0004\u0008)\u0010*J\u0017\u0010,\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020+H\u0016\u00a2\u0006\u0004\u0008,\u0010-J\u000f\u0010.\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008.\u0010*R\u001c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00038\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008/\u00100R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00081\u00102R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00083\u00104R\u0014\u00108\u001a\u0002058\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u00086\u00107R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008:\u0010;R\u0016\u0010?\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008=\u0010>R\u0014\u0010C\u001a\u00020@8VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\u0008A\u0010B\u00a8\u0006D"
    }
    d2 = {
        "Landroidx/compose/ui/window/n;",
        "Landroidx/activity/i0;",
        "Landroidx/compose/ui/platform/o5;",
        "Lkotlin/Function0;",
        "",
        "onDismissRequest",
        "Landroidx/compose/ui/window/l;",
        "properties",
        "Landroid/view/View;",
        "composeView",
        "Landroidx/compose/ui/unit/x;",
        "layoutDirection",
        "Landroidx/compose/ui/unit/e;",
        "density",
        "Ljava/util/UUID;",
        "dialogId",
        "<init>",
        "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/l;Landroid/view/View;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;Ljava/util/UUID;)V",
        "r",
        "(Landroidx/compose/ui/window/l;)V",
        "u",
        "(Landroidx/compose/ui/unit/x;)V",
        "Landroidx/compose/ui/window/x;",
        "securePolicy",
        "v",
        "(Landroidx/compose/ui/window/x;)V",
        "",
        "keyCode",
        "Landroid/view/KeyEvent;",
        "event",
        "",
        "onKeyUp",
        "(ILandroid/view/KeyEvent;)Z",
        "Landroidx/compose/runtime/m0;",
        "parentComposition",
        "Landroidx/compose/runtime/q;",
        "children",
        "t",
        "(Landroidx/compose/runtime/m0;Lkotlin/jvm/functions/Function2;)V",
        "w",
        "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/l;Landroidx/compose/ui/unit/x;)V",
        "s",
        "()V",
        "Landroid/view/MotionEvent;",
        "onTouchEvent",
        "(Landroid/view/MotionEvent;)Z",
        "cancel",
        "e",
        "Lkotlin/jvm/functions/Function0;",
        "f",
        "Landroidx/compose/ui/window/l;",
        "g",
        "Landroid/view/View;",
        "Landroidx/compose/ui/window/k;",
        "h",
        "Landroidx/compose/ui/window/k;",
        "dialogLayout",
        "Landroidx/compose/ui/unit/i;",
        "i",
        "F",
        "maxSupportedElevation",
        "j",
        "Z",
        "isPressOutside",
        "Landroidx/compose/ui/platform/AbstractComposeView;",
        "c",
        "()Landroidx/compose/ui/platform/AbstractComposeView;",
        "subCompositionView",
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
        "SMAP\nAndroidDialog.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/DialogWrapper\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,831:1\n118#2:832\n1#3:833\n*S KotlinDebug\n*F\n+ 1 AndroidDialog.android.kt\nandroidx/compose/ui/window/DialogWrapper\n*L\n540#1:832\n*E\n"
    }
.end annotation


# instance fields
.field private e:Lkotlin/jvm/functions/Function0;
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

.field private f:Landroidx/compose/ui/window/l;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final g:Landroid/view/View;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final h:Landroidx/compose/ui/window/k;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final i:F

.field private j:Z


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/l;Landroid/view/View;Landroidx/compose/ui/unit/x;Landroidx/compose/ui/unit/e;Ljava/util/UUID;)V
    .locals 6
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/window/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p4    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p5    # Landroidx/compose/ui/unit/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p6    # Ljava/util/UUID;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/window/l;",
            "Landroid/view/View;",
            "Landroidx/compose/ui/unit/x;",
            "Landroidx/compose/ui/unit/e;",
            "Ljava/util/UUID;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    new-instance v0, Landroid/view/ContextThemeWrapper;

    .line 3
    invoke-virtual {p3}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 6
    move-result-object v1

    .line 7
    invoke-virtual {p2}, Landroidx/compose/ui/window/l;->a()Z

    .line 10
    move-result v2

    .line 11
    if-eqz v2, :cond_0

    .line 13
    sget v2, Landroidx/compose/ui/i0$d;->a:I

    .line 15
    goto :goto_0

    .line 16
    :cond_0
    sget v2, Landroidx/compose/ui/i0$d;->b:I

    .line 18
    :goto_0
    invoke-direct {v0, v1, v2}, Landroid/view/ContextThemeWrapper;-><init>(Landroid/content/Context;I)V

    .line 21
    const/4 v1, 0x2

    .line 22
    const/4 v2, 0x0

    .line 23
    const/4 v3, 0x0

    .line 24
    invoke-direct {p0, v0, v2, v1, v3}, Landroidx/activity/i0;-><init>(Landroid/content/Context;IILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 27
    iput-object p1, p0, Landroidx/compose/ui/window/n;->e:Lkotlin/jvm/functions/Function0;

    .line 29
    iput-object p2, p0, Landroidx/compose/ui/window/n;->f:Landroidx/compose/ui/window/l;

    .line 31
    iput-object p3, p0, Landroidx/compose/ui/window/n;->g:Landroid/view/View;

    .line 33
    const/16 p1, 0x8

    .line 35
    int-to-float p1, p1

    .line 36
    iput p1, p0, Landroidx/compose/ui/window/n;->i:F

    .line 38
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 41
    move-result-object p2

    .line 42
    if-eqz p2, :cond_6

    .line 44
    iget-object v0, p0, Landroidx/compose/ui/window/n;->f:Landroidx/compose/ui/window/l;

    .line 46
    invoke-direct {p0, v0}, Landroidx/compose/ui/window/n;->r(Landroidx/compose/ui/window/l;)V

    .line 49
    const/4 v0, 0x1

    .line 50
    invoke-virtual {p2, v0}, Landroid/view/Window;->requestFeature(I)Z

    .line 53
    const v0, 0x106000d

    .line 56
    invoke-virtual {p2, v0}, Landroid/view/Window;->setBackgroundDrawableResource(I)V

    .line 59
    iget-object v0, p0, Landroidx/compose/ui/window/n;->f:Landroidx/compose/ui/window/l;

    .line 61
    invoke-virtual {v0}, Landroidx/compose/ui/window/l;->a()Z

    .line 64
    move-result v0

    .line 65
    invoke-static {p2, v0}, Landroidx/core/view/q2;->c(Landroid/view/Window;Z)V

    .line 68
    const/16 v0, 0x11

    .line 70
    invoke-virtual {p2, v0}, Landroid/view/Window;->setGravity(I)V

    .line 73
    iget-object v0, p0, Landroidx/compose/ui/window/n;->f:Landroidx/compose/ui/window/l;

    .line 75
    invoke-virtual {v0}, Landroidx/compose/ui/window/l;->a()Z

    .line 78
    move-result v0

    .line 79
    if-nez v0, :cond_3

    .line 81
    const v0, 0x10100

    .line 84
    invoke-virtual {p2, v0}, Landroid/view/Window;->addFlags(I)V

    .line 87
    invoke-virtual {p2}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 90
    move-result-object v0

    .line 91
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 93
    const/16 v4, 0x1c

    .line 95
    if-lt v1, v4, :cond_1

    .line 97
    sget-object v4, Landroidx/compose/ui/window/e;->a:Landroidx/compose/ui/window/e;

    .line 99
    invoke-virtual {v4, v0}, Landroidx/compose/ui/window/e;->a(Landroid/view/WindowManager$LayoutParams;)V

    .line 102
    :cond_1
    const/16 v4, 0x1e

    .line 104
    if-lt v1, v4, :cond_2

    .line 106
    sget-object v1, Landroidx/compose/ui/window/f;->a:Landroidx/compose/ui/window/f;

    .line 108
    invoke-virtual {v1, v0, v2}, Landroidx/compose/ui/window/f;->b(Landroid/view/WindowManager$LayoutParams;I)V

    .line 111
    invoke-virtual {v1, v0, v2}, Landroidx/compose/ui/window/f;->c(Landroid/view/WindowManager$LayoutParams;I)V

    .line 114
    :cond_2
    invoke-virtual {p2, v0}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 117
    :cond_3
    new-instance v0, Landroidx/compose/ui/window/k;

    .line 119
    invoke-virtual {p0}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    .line 122
    move-result-object v1

    .line 123
    invoke-direct {v0, v1, p2}, Landroidx/compose/ui/window/k;-><init>(Landroid/content/Context;Landroid/view/Window;)V

    .line 126
    iget-object v1, p0, Landroidx/compose/ui/window/n;->f:Landroidx/compose/ui/window/l;

    .line 128
    invoke-virtual {v1}, Landroidx/compose/ui/window/l;->f()Ljava/lang/String;

    .line 131
    move-result-object v1

    .line 132
    invoke-virtual {p0, v1}, Landroid/app/Dialog;->setTitle(Ljava/lang/CharSequence;)V

    .line 135
    sget v1, Landroidx/compose/ui/i0$b;->J:I

    .line 137
    new-instance v4, Ljava/lang/StringBuilder;

    .line 139
    const-string v5, "Dialog:"

    .line 141
    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 144
    invoke-virtual {v4, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 147
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 150
    move-result-object p6

    .line 151
    invoke-virtual {v0, v1, p6}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    .line 154
    invoke-virtual {v0, v2}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 157
    invoke-interface {p5, p1}, Landroidx/compose/ui/unit/e;->va(F)F

    .line 160
    move-result p1

    .line 161
    invoke-virtual {v0, p1}, Landroid/view/View;->setElevation(F)V

    .line 164
    new-instance p1, Landroidx/compose/ui/window/n$a;

    .line 166
    invoke-direct {p1}, Landroid/view/ViewOutlineProvider;-><init>()V

    .line 169
    invoke-virtual {v0, p1}, Landroid/view/View;->setOutlineProvider(Landroid/view/ViewOutlineProvider;)V

    .line 172
    iput-object v0, p0, Landroidx/compose/ui/window/n;->h:Landroidx/compose/ui/window/k;

    .line 174
    invoke-virtual {p2}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    .line 177
    move-result-object p1

    .line 178
    instance-of p2, p1, Landroid/view/ViewGroup;

    .line 180
    if-eqz p2, :cond_4

    .line 182
    move-object v3, p1

    .line 183
    check-cast v3, Landroid/view/ViewGroup;

    .line 185
    :cond_4
    if-eqz v3, :cond_5

    .line 187
    invoke-static {v3}, Landroidx/compose/ui/window/n;->o(Landroid/view/ViewGroup;)V

    .line 190
    :cond_5
    invoke-virtual {p0, v0}, Landroidx/activity/i0;->setContentView(Landroid/view/View;)V

    .line 193
    invoke-static {p3}, Landroidx/lifecycle/q2;->a(Landroid/view/View;)Landroidx/lifecycle/o0;

    .line 196
    move-result-object p1

    .line 197
    invoke-static {v0, p1}, Landroidx/lifecycle/q2;->b(Landroid/view/View;Landroidx/lifecycle/o0;)V

    .line 200
    invoke-static {p3}, Landroidx/lifecycle/s2;->a(Landroid/view/View;)Landroidx/lifecycle/o2;

    .line 203
    move-result-object p1

    .line 204
    invoke-static {v0, p1}, Landroidx/lifecycle/s2;->b(Landroid/view/View;Landroidx/lifecycle/o2;)V

    .line 207
    invoke-static {p3}, Landroidx/savedstate/r;->a(Landroid/view/View;)Landroidx/savedstate/m;

    .line 210
    move-result-object p1

    .line 211
    invoke-static {v0, p1}, Landroidx/savedstate/r;->b(Landroid/view/View;Landroidx/savedstate/m;)V

    .line 214
    iget-object p1, p0, Landroidx/compose/ui/window/n;->e:Lkotlin/jvm/functions/Function0;

    .line 216
    iget-object p2, p0, Landroidx/compose/ui/window/n;->f:Landroidx/compose/ui/window/l;

    .line 218
    invoke-virtual {p0, p1, p2, p4}, Landroidx/compose/ui/window/n;->w(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/l;Landroidx/compose/ui/unit/x;)V

    .line 221
    invoke-virtual {p0}, Landroidx/activity/i0;->getOnBackPressedDispatcher()Landroidx/activity/j1;

    .line 224
    move-result-object v0

    .line 225
    new-instance v3, Landroidx/compose/ui/window/n$b;

    .line 227
    invoke-direct {v3, p0}, Landroidx/compose/ui/window/n$b;-><init>(Landroidx/compose/ui/window/n;)V

    .line 230
    const/4 v4, 0x2

    .line 231
    const/4 v5, 0x0

    .line 232
    const/4 v2, 0x0

    .line 233
    move-object v1, p0

    .line 234
    invoke-static/range {v0 .. v5}, Landroidx/activity/k1;->b(Landroidx/activity/j1;Landroidx/lifecycle/o0;ZLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Landroidx/activity/f1;

    .line 237
    return-void

    .line 238
    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 240
    const-string p2, "Dialog has no window"

    .line 242
    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 245
    throw p1
.end method

.method private static final o(Landroid/view/ViewGroup;)V
    .locals 4

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->setClipChildren(Z)V

    .line 5
    instance-of v1, p0, Landroidx/compose/ui/window/k;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    return-void

    .line 10
    :cond_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    .line 13
    move-result v1

    .line 14
    :goto_0
    if-ge v0, v1, :cond_3

    .line 16
    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    .line 19
    move-result-object v2

    .line 20
    instance-of v3, v2, Landroid/view/ViewGroup;

    .line 22
    if-eqz v3, :cond_1

    .line 24
    check-cast v2, Landroid/view/ViewGroup;

    .line 26
    goto :goto_1

    .line 27
    :cond_1
    const/4 v2, 0x0

    .line 28
    :goto_1
    if-eqz v2, :cond_2

    .line 30
    invoke-static {v2}, Landroidx/compose/ui/window/n;->o(Landroid/view/ViewGroup;)V

    .line 33
    :cond_2
    add-int/lit8 v0, v0, 0x1

    .line 35
    goto :goto_0

    .line 36
    :cond_3
    return-void
.end method

.method public static final synthetic p(Landroidx/compose/ui/window/n;)Lkotlin/jvm/functions/Function0;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/window/n;->e:Lkotlin/jvm/functions/Function0;

    .line 3
    return-object p0
.end method

.method public static final synthetic q(Landroidx/compose/ui/window/n;)Landroidx/compose/ui/window/l;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Landroidx/compose/ui/window/n;->f:Landroidx/compose/ui/window/l;

    .line 3
    return-object p0
.end method

.method private final r(Landroidx/compose/ui/window/l;)V
    .locals 3

    .prologue
    .line 1
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 4
    move-result-object v0

    .line 5
    if-eqz v0, :cond_1

    .line 7
    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    .line 10
    move-result-object v1

    .line 11
    invoke-virtual {p1}, Landroidx/compose/ui/window/l;->h()I

    .line 14
    move-result v2

    .line 15
    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->type:I

    .line 17
    invoke-virtual {p1}, Landroidx/compose/ui/window/l;->g()Landroid/os/IBinder;

    .line 20
    move-result-object p1

    .line 21
    if-eqz p1, :cond_0

    .line 23
    iput-object p1, v1, Landroid/view/WindowManager$LayoutParams;->token:Landroid/os/IBinder;

    .line 25
    :cond_0
    invoke-virtual {v0, v1}, Landroid/view/Window;->setAttributes(Landroid/view/WindowManager$LayoutParams;)V

    .line 28
    :cond_1
    return-void
.end method

.method private final u(Landroidx/compose/ui/unit/x;)V
    .locals 3

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/window/n;->h:Landroidx/compose/ui/window/k;

    .line 3
    sget-object v1, Landroidx/compose/ui/window/n$c;->a:[I

    .line 5
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 8
    move-result p1

    .line 9
    aget p1, v1, p1

    .line 11
    const/4 v1, 0x1

    .line 12
    if-eq p1, v1, :cond_1

    .line 14
    const/4 v2, 0x2

    .line 15
    if-ne p1, v2, :cond_0

    .line 17
    goto :goto_0

    .line 18
    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 20
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 23
    throw p1

    .line 24
    :cond_1
    const/4 v1, 0x0

    .line 25
    :goto_0
    invoke-virtual {v0, v1}, Landroid/view/View;->setLayoutDirection(I)V

    .line 28
    return-void
.end method

.method private final v(Landroidx/compose/ui/window/x;)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/window/n;->g:Landroid/view/View;

    .line 3
    invoke-static {v0}, Landroidx/compose/ui/window/c;->n(Landroid/view/View;)Z

    .line 6
    move-result v0

    .line 7
    invoke-static {p1, v0}, Landroidx/compose/ui/window/y;->a(Landroidx/compose/ui/window/x;Z)Z

    .line 10
    move-result p1

    .line 11
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 14
    move-result-object v0

    .line 15
    invoke-static {v0}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 18
    const/16 v1, 0x2000

    .line 20
    if-eqz p1, :cond_0

    .line 22
    move p1, v1

    .line 23
    goto :goto_0

    .line 24
    :cond_0
    const/16 p1, -0x2001

    .line 26
    :goto_0
    invoke-virtual {v0, p1, v1}, Landroid/view/Window;->setFlags(II)V

    .line 29
    return-void
.end method


# virtual methods
.method public c()Landroidx/compose/ui/platform/AbstractComposeView;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/window/n;->h:Landroidx/compose/ui/window/k;

    .line 3
    return-object v0
.end method

.method public cancel()V
    .locals 0

    .prologue
    .line 1
    return-void
.end method

.method public onKeyUp(ILandroid/view/KeyEvent;)Z
    .locals 1
    .param p2    # Landroid/view/KeyEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/window/n;->f:Landroidx/compose/ui/window/l;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/window/l;->b()Z

    .line 6
    move-result v0

    .line 7
    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {p2}, Landroid/view/KeyEvent;->isTracking()Z

    .line 12
    move-result v0

    .line 13
    if-eqz v0, :cond_0

    .line 15
    invoke-virtual {p2}, Landroid/view/KeyEvent;->isCanceled()Z

    .line 18
    move-result v0

    .line 19
    if-nez v0, :cond_0

    .line 21
    const/16 v0, 0x6f

    .line 23
    if-ne p1, v0, :cond_0

    .line 25
    iget-object p1, p0, Landroidx/compose/ui/window/n;->e:Lkotlin/jvm/functions/Function0;

    .line 27
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 30
    const/4 p1, 0x1

    .line 31
    return p1

    .line 32
    :cond_0
    invoke-super {p0, p1, p2}, Landroid/app/Dialog;->onKeyUp(ILandroid/view/KeyEvent;)Z

    .line 35
    move-result p1

    .line 36
    return p1
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 5
    .param p1    # Landroid/view/MotionEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-super {p0, p1}, Landroid/app/Dialog;->onTouchEvent(Landroid/view/MotionEvent;)Z

    .line 4
    move-result v0

    .line 5
    iget-object v1, p0, Landroidx/compose/ui/window/n;->f:Landroidx/compose/ui/window/l;

    .line 7
    invoke-virtual {v1}, Landroidx/compose/ui/window/l;->c()Z

    .line 10
    move-result v1

    .line 11
    const/4 v2, 0x3

    .line 12
    const/4 v3, 0x0

    .line 13
    const/4 v4, 0x1

    .line 14
    if-eqz v1, :cond_3

    .line 16
    iget-object v1, p0, Landroidx/compose/ui/window/n;->h:Landroidx/compose/ui/window/k;

    .line 18
    invoke-virtual {v1, p1}, Landroidx/compose/ui/window/k;->N(Landroid/view/MotionEvent;)Z

    .line 21
    move-result v1

    .line 22
    if-nez v1, :cond_3

    .line 24
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 27
    move-result p1

    .line 28
    if-eqz p1, :cond_2

    .line 30
    if-eq p1, v4, :cond_1

    .line 32
    if-eq p1, v2, :cond_0

    .line 34
    goto :goto_0

    .line 35
    :cond_0
    iput-boolean v3, p0, Landroidx/compose/ui/window/n;->j:Z

    .line 37
    return v0

    .line 38
    :cond_1
    iget-boolean p1, p0, Landroidx/compose/ui/window/n;->j:Z

    .line 40
    if-eqz p1, :cond_4

    .line 42
    iget-object p1, p0, Landroidx/compose/ui/window/n;->e:Lkotlin/jvm/functions/Function0;

    .line 44
    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    .line 47
    iput-boolean v3, p0, Landroidx/compose/ui/window/n;->j:Z

    .line 49
    return v4

    .line 50
    :cond_2
    iput-boolean v4, p0, Landroidx/compose/ui/window/n;->j:Z

    .line 52
    return v4

    .line 53
    :cond_3
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    .line 56
    move-result p1

    .line 57
    if-eqz p1, :cond_5

    .line 59
    if-eq p1, v4, :cond_5

    .line 61
    if-eq p1, v2, :cond_5

    .line 63
    :cond_4
    :goto_0
    return v0

    .line 64
    :cond_5
    iput-boolean v3, p0, Landroidx/compose/ui/window/n;->j:Z

    .line 66
    return v0
.end method

.method public final s()V
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/window/n;->h:Landroidx/compose/ui/window/k;

    .line 3
    invoke-virtual {v0}, Landroidx/compose/ui/platform/AbstractComposeView;->l()V

    .line 6
    return-void
.end method

.method public final t(Landroidx/compose/runtime/m0;Lkotlin/jvm/functions/Function2;)V
    .locals 1
    .param p1    # Landroidx/compose/runtime/m0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lkotlin/jvm/functions/Function2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/runtime/m0;",
            "Lkotlin/jvm/functions/Function2<",
            "-",
            "Landroidx/compose/runtime/h0;",
            "-",
            "Ljava/lang/Integer;",
            "Lkotlin/Unit;",
            ">;)V"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/window/n;->h:Landroidx/compose/ui/window/k;

    .line 3
    invoke-virtual {v0, p1, p2}, Landroidx/compose/ui/window/k;->O(Landroidx/compose/runtime/m0;Lkotlin/jvm/functions/Function2;)V

    .line 6
    return-void
.end method

.method public final w(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/l;Landroidx/compose/ui/unit/x;)V
    .locals 1
    .param p1    # Lkotlin/jvm/functions/Function0;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/compose/ui/window/l;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p3    # Landroidx/compose/ui/unit/x;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/window/l;",
            "Landroidx/compose/ui/unit/x;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/window/n;->e:Lkotlin/jvm/functions/Function0;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/window/n;->f:Landroidx/compose/ui/window/l;

    .line 5
    invoke-virtual {p2}, Landroidx/compose/ui/window/l;->d()Landroidx/compose/ui/window/x;

    .line 8
    move-result-object p1

    .line 9
    invoke-direct {p0, p1}, Landroidx/compose/ui/window/n;->v(Landroidx/compose/ui/window/x;)V

    .line 12
    invoke-direct {p0, p3}, Landroidx/compose/ui/window/n;->u(Landroidx/compose/ui/unit/x;)V

    .line 15
    invoke-virtual {p2}, Landroidx/compose/ui/window/l;->a()Z

    .line 18
    move-result p1

    .line 19
    iget-object p3, p0, Landroidx/compose/ui/window/n;->h:Landroidx/compose/ui/window/k;

    .line 21
    invoke-virtual {p2}, Landroidx/compose/ui/window/l;->e()Z

    .line 24
    move-result v0

    .line 25
    invoke-virtual {p3, v0, p1}, Landroidx/compose/ui/window/k;->Q(ZZ)V

    .line 28
    invoke-virtual {p2}, Landroidx/compose/ui/window/l;->c()Z

    .line 31
    move-result p2

    .line 32
    invoke-virtual {p0, p2}, Landroid/app/Dialog;->setCanceledOnTouchOutside(Z)V

    .line 35
    invoke-virtual {p0}, Landroid/app/Dialog;->getWindow()Landroid/view/Window;

    .line 38
    move-result-object p2

    .line 39
    if-eqz p2, :cond_2

    .line 41
    if-eqz p1, :cond_0

    .line 43
    const/4 p1, 0x0

    .line 44
    goto :goto_0

    .line 45
    :cond_0
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 47
    const/16 p3, 0x1f

    .line 49
    if-ge p1, p3, :cond_1

    .line 51
    const/16 p1, 0x10

    .line 53
    goto :goto_0

    .line 54
    :cond_1
    const/16 p1, 0x30

    .line 56
    :goto_0
    invoke-virtual {p2, p1}, Landroid/view/Window;->setSoftInputMode(I)V

    .line 59
    :cond_2
    return-void
.end method
