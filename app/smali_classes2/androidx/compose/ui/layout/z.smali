.class public final Landroidx/compose/ui/layout/z;
.super Landroidx/core/view/r2$b;
.source "WindowInsetsRulers.android.kt"

# interfaces
.implements Ljava/lang/Runnable;
.implements Landroidx/core/view/d1;
.implements Landroid/view/View$OnAttachStateChangeListener;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nWindowInsetsRulers.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsRulers.android.kt\nandroidx/compose/ui/layout/InsetsListener\n+ 2 ValueInsets.android.kt\nandroidx/compose/ui/layout/ValueInsets_androidKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 6 ObjectList.kt\nandroidx/collection/MutableObjectList\n*L\n1#1,477:1\n47#2,4:478\n46#2,6:482\n47#2,4:510\n46#2,6:514\n47#2,4:520\n46#2,6:524\n47#2,4:537\n46#2,6:541\n35#3,5:488\n71#3,5:549\n382#4,4:493\n354#4,6:497\n364#4,3:504\n367#4,2:508\n370#4,6:530\n386#4:536\n1399#5:503\n1270#5:507\n919#6,2:547\n*S KotlinDebug\n*F\n+ 1 WindowInsetsRulers.android.kt\nandroidx/compose/ui/layout/InsetsListener\n*L\n241#1:478,4\n241#1:482,6\n338#1:510,4\n338#1:514,6\n348#1:520,4\n348#1:524,6\n364#1:537,4\n364#1:541,6\n271#1:488,5\n396#1:549,5\n337#1:493,4\n337#1:497,6\n337#1:504,3\n337#1:508,2\n337#1:530,6\n337#1:536\n337#1:503\n337#1:507\n390#1:547,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010!\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u000b\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ%\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u000b0\u001cH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\r2\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008 \u0010\u0017J\u001f\u0010#\u001a\u00020\u00122\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016\u00a2\u0006\u0004\u0008#\u0010$J\u000f\u0010%\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008%\u0010&J\u0017\u0010\'\u001a\u00020\r2\u0006\u0010\"\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008\'\u0010(J\u0017\u0010)\u001a\u00020\r2\u0006\u0010\"\u001a\u00020!H\u0016\u00a2\u0006\u0004\u0008)\u0010(R\u0017\u0010\u0006\u001a\u00020\u00058\u0006\u00a2\u0006\u000c\n\u0004\u0008\u001a\u0010*\u001a\u0004\u0008+\u0010,R\u0016\u0010/\u001a\u00020-8\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008+\u0010.R\u0016\u00103\u001a\u0002008\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00081\u00102R\u0018\u00106\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u00084\u00105R#\u0010=\u001a\u000e\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\t078\u0006\u00a2\u0006\u000c\n\u0004\u00089\u0010:\u001a\u0004\u0008;\u0010<R\u0017\u0010A\u001a\u00020>8\u0006\u00a2\u0006\u000c\n\u0004\u0008;\u0010?\u001a\u0004\u00089\u0010@R#\u0010G\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020D0C0B8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u0010\u0010E\u001a\u0004\u00084\u0010FR\u001d\u0010L\u001a\u0008\u0012\u0004\u0012\u00020I0H8\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010J\u001a\u0004\u00081\u0010K\u00a8\u0006M"
    }
    d2 = {
        "Landroidx/compose/ui/layout/z;",
        "Landroidx/core/view/r2$b;",
        "Ljava/lang/Runnable;",
        "Landroidx/core/view/d1;",
        "Landroid/view/View$OnAttachStateChangeListener;",
        "Landroidx/compose/ui/platform/AndroidComposeView;",
        "composeView",
        "<init>",
        "(Landroidx/compose/ui/platform/AndroidComposeView;)V",
        "Landroidx/compose/ui/layout/b4;",
        "insetsValue",
        "Landroidx/core/view/r2;",
        "animation",
        "",
        "l",
        "(Landroidx/compose/ui/layout/b4;Landroidx/core/view/r2;)V",
        "k",
        "(Landroidx/compose/ui/layout/b4;)V",
        "Landroidx/core/view/o3;",
        "insets",
        "m",
        "(Landroidx/core/view/o3;)V",
        "c",
        "(Landroidx/core/view/r2;)V",
        "Landroidx/core/view/r2$a;",
        "bounds",
        "e",
        "(Landroidx/core/view/r2;Landroidx/core/view/r2$a;)Landroidx/core/view/r2$a;",
        "",
        "runningAnimations",
        "d",
        "(Landroidx/core/view/o3;Ljava/util/List;)Landroidx/core/view/o3;",
        "b",
        "Landroid/view/View;",
        "view",
        "onApplyWindowInsets",
        "(Landroid/view/View;Landroidx/core/view/o3;)Landroidx/core/view/o3;",
        "run",
        "()V",
        "onViewAttachedToWindow",
        "(Landroid/view/View;)V",
        "onViewDetachedFromWindow",
        "Landroidx/compose/ui/platform/AndroidComposeView;",
        "f",
        "()Landroidx/compose/ui/platform/AndroidComposeView;",
        "",
        "Z",
        "prepared",
        "",
        "g",
        "I",
        "runningAnimationMask",
        "h",
        "Landroidx/core/view/o3;",
        "savedInsets",
        "Landroidx/collection/h3;",
        "",
        "i",
        "Landroidx/collection/h3;",
        "j",
        "()Landroidx/collection/h3;",
        "insetsValues",
        "Landroidx/compose/runtime/c5;",
        "Landroidx/compose/runtime/c5;",
        "()Landroidx/compose/runtime/c5;",
        "generation",
        "Landroidx/collection/n2;",
        "Landroidx/compose/runtime/e5;",
        "Landroid/graphics/Rect;",
        "Landroidx/collection/n2;",
        "()Landroidx/collection/n2;",
        "displayCutouts",
        "Landroidx/compose/runtime/snapshots/SnapshotStateList;",
        "Landroidx/compose/ui/layout/x2;",
        "Landroidx/compose/runtime/snapshots/SnapshotStateList;",
        "()Landroidx/compose/runtime/snapshots/SnapshotStateList;",
        "displayCutoutRulers",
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
        "SMAP\nWindowInsetsRulers.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowInsetsRulers.android.kt\nandroidx/compose/ui/layout/InsetsListener\n+ 2 ValueInsets.android.kt\nandroidx/compose/ui/layout/ValueInsets_androidKt\n+ 3 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 4 IntObjectMap.kt\nandroidx/collection/IntObjectMap\n+ 5 ScatterMap.kt\nandroidx/collection/ScatterMapKt\n+ 6 ObjectList.kt\nandroidx/collection/MutableObjectList\n*L\n1#1,477:1\n47#2,4:478\n46#2,6:482\n47#2,4:510\n46#2,6:514\n47#2,4:520\n46#2,6:524\n47#2,4:537\n46#2,6:541\n35#3,5:488\n71#3,5:549\n382#4,4:493\n354#4,6:497\n364#4,3:504\n367#4,2:508\n370#4,6:530\n386#4:536\n1399#5:503\n1270#5:507\n919#6,2:547\n*S KotlinDebug\n*F\n+ 1 WindowInsetsRulers.android.kt\nandroidx/compose/ui/layout/InsetsListener\n*L\n241#1:478,4\n241#1:482,6\n338#1:510,4\n338#1:514,6\n348#1:520,4\n348#1:524,6\n364#1:537,4\n364#1:541,6\n271#1:488,5\n396#1:549,5\n337#1:493,4\n337#1:497,6\n337#1:504,3\n337#1:508,2\n337#1:530,6\n337#1:536\n337#1:503\n337#1:507\n390#1:547,2\n*E\n"
    }
.end annotation


# static fields
.field public static final m:I = 0x8


# instance fields
.field private final e:Landroidx/compose/ui/platform/AndroidComposeView;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private f:Z

.field private g:I

.field private h:Landroidx/core/view/o3;
    .annotation build Lqd/m;
    .end annotation
.end field

.field private final i:Landroidx/collection/h3;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/h3<",
            "Ljava/lang/Object;",
            "Landroidx/compose/ui/layout/b4;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final j:Landroidx/compose/runtime/c5;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final k:Landroidx/collection/n2;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/collection/n2<",
            "Landroidx/compose/runtime/e5<",
            "Landroid/graphics/Rect;",
            ">;>;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field private final l:Landroidx/compose/runtime/snapshots/SnapshotStateList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/snapshots/SnapshotStateList<",
            "Landroidx/compose/ui/layout/x2;",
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

.method public constructor <init>(Landroidx/compose/ui/platform/AndroidComposeView;)V
    .locals 4
    .param p1    # Landroidx/compose/ui/platform/AndroidComposeView;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Landroidx/core/view/r2$b;-><init>(I)V

    .line 5
    iput-object p1, p0, Landroidx/compose/ui/layout/z;->e:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 7
    new-instance p1, Landroidx/collection/r2;

    .line 9
    const/16 v0, 0x9

    .line 11
    invoke-direct {p1, v0}, Landroidx/collection/r2;-><init>(I)V

    .line 14
    sget-object v0, Landroidx/compose/ui/layout/x3;->a:Landroidx/compose/ui/layout/x3$a;

    .line 16
    invoke-virtual {v0}, Landroidx/compose/ui/layout/x3$a;->a()Landroidx/compose/ui/layout/x3;

    .line 19
    move-result-object v1

    .line 20
    new-instance v2, Landroidx/compose/ui/layout/b4;

    .line 22
    const-string v3, "caption bar"

    .line 24
    invoke-direct {v2, v3}, Landroidx/compose/ui/layout/b4;-><init>(Ljava/lang/String;)V

    .line 27
    invoke-virtual {p1, v1, v2}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 30
    invoke-virtual {v0}, Landroidx/compose/ui/layout/x3$a;->b()Landroidx/compose/ui/layout/x3;

    .line 33
    move-result-object v1

    .line 34
    new-instance v2, Landroidx/compose/ui/layout/b4;

    .line 36
    const-string v3, "display cutout"

    .line 38
    invoke-direct {v2, v3}, Landroidx/compose/ui/layout/b4;-><init>(Ljava/lang/String;)V

    .line 41
    invoke-virtual {p1, v1, v2}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 44
    invoke-virtual {v0}, Landroidx/compose/ui/layout/x3$a;->c()Landroidx/compose/ui/layout/x3;

    .line 47
    move-result-object v1

    .line 48
    new-instance v2, Landroidx/compose/ui/layout/b4;

    .line 50
    const-string v3, "ime"

    .line 52
    invoke-direct {v2, v3}, Landroidx/compose/ui/layout/b4;-><init>(Ljava/lang/String;)V

    .line 55
    invoke-virtual {p1, v1, v2}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 58
    invoke-virtual {v0}, Landroidx/compose/ui/layout/x3$a;->d()Landroidx/compose/ui/layout/x3;

    .line 61
    move-result-object v1

    .line 62
    new-instance v2, Landroidx/compose/ui/layout/b4;

    .line 64
    const-string v3, "mandatory system gestures"

    .line 66
    invoke-direct {v2, v3}, Landroidx/compose/ui/layout/b4;-><init>(Ljava/lang/String;)V

    .line 69
    invoke-virtual {p1, v1, v2}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 72
    invoke-virtual {v0}, Landroidx/compose/ui/layout/x3$a;->e()Landroidx/compose/ui/layout/x3;

    .line 75
    move-result-object v1

    .line 76
    new-instance v2, Landroidx/compose/ui/layout/b4;

    .line 78
    const-string v3, "navigation bars"

    .line 80
    invoke-direct {v2, v3}, Landroidx/compose/ui/layout/b4;-><init>(Ljava/lang/String;)V

    .line 83
    invoke-virtual {p1, v1, v2}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 86
    invoke-virtual {v0}, Landroidx/compose/ui/layout/x3$a;->i()Landroidx/compose/ui/layout/x3;

    .line 89
    move-result-object v1

    .line 90
    new-instance v2, Landroidx/compose/ui/layout/b4;

    .line 92
    const-string v3, "status bars"

    .line 94
    invoke-direct {v2, v3}, Landroidx/compose/ui/layout/b4;-><init>(Ljava/lang/String;)V

    .line 97
    invoke-virtual {p1, v1, v2}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 100
    invoke-virtual {v0}, Landroidx/compose/ui/layout/x3$a;->k()Landroidx/compose/ui/layout/x3;

    .line 103
    move-result-object v1

    .line 104
    new-instance v2, Landroidx/compose/ui/layout/b4;

    .line 106
    const-string v3, "system gestures"

    .line 108
    invoke-direct {v2, v3}, Landroidx/compose/ui/layout/b4;-><init>(Ljava/lang/String;)V

    .line 111
    invoke-virtual {p1, v1, v2}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 114
    invoke-virtual {v0}, Landroidx/compose/ui/layout/x3$a;->l()Landroidx/compose/ui/layout/x3;

    .line 117
    move-result-object v1

    .line 118
    new-instance v2, Landroidx/compose/ui/layout/b4;

    .line 120
    const-string v3, "tappable element"

    .line 122
    invoke-direct {v2, v3}, Landroidx/compose/ui/layout/b4;-><init>(Ljava/lang/String;)V

    .line 125
    invoke-virtual {p1, v1, v2}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 128
    invoke-virtual {v0}, Landroidx/compose/ui/layout/x3$a;->m()Landroidx/compose/ui/layout/x3;

    .line 131
    move-result-object v0

    .line 132
    new-instance v1, Landroidx/compose/ui/layout/b4;

    .line 134
    const-string v2, "waterfall"

    .line 136
    invoke-direct {v1, v2}, Landroidx/compose/ui/layout/b4;-><init>(Ljava/lang/String;)V

    .line 139
    invoke-virtual {p1, v0, v1}, Landroidx/collection/r2;->q0(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 142
    iput-object p1, p0, Landroidx/compose/ui/layout/z;->i:Landroidx/collection/h3;

    .line 144
    const/4 p1, 0x0

    .line 145
    invoke-static {p1}, Landroidx/compose/runtime/b8;->b(I)Landroidx/compose/runtime/c5;

    .line 148
    move-result-object p1

    .line 149
    iput-object p1, p0, Landroidx/compose/ui/layout/z;->j:Landroidx/compose/runtime/c5;

    .line 151
    new-instance p1, Landroidx/collection/n2;

    .line 153
    const/4 v0, 0x0

    .line 154
    const/4 v1, 0x4

    .line 155
    invoke-direct {p1, v1, v0}, Landroidx/collection/z2;-><init>(ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 158
    iput-object p1, p0, Landroidx/compose/ui/layout/z;->k:Landroidx/collection/n2;

    .line 160
    new-instance p1, Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 162
    invoke-direct {p1}, Landroidx/compose/runtime/snapshots/SnapshotStateList;-><init>()V

    .line 165
    iput-object p1, p0, Landroidx/compose/ui/layout/z;->l:Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 167
    return-void
.end method

.method private final k(Landroidx/compose/ui/layout/b4;)V
    .locals 2

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p1, v0}, Landroidx/compose/ui/layout/b4;->j(Z)V

    .line 5
    invoke-static {}, Landroidx/compose/ui/layout/s3;->c()J

    .line 8
    move-result-wide v0

    .line 9
    invoke-virtual {p1, v0, v1}, Landroidx/compose/ui/layout/b4;->o(J)V

    .line 12
    invoke-static {}, Landroidx/compose/ui/layout/s3;->c()J

    .line 15
    move-result-wide v0

    .line 16
    invoke-virtual {p1, v0, v1}, Landroidx/compose/ui/layout/b4;->p(J)V

    .line 19
    return-void
.end method

.method private final l(Landroidx/compose/ui/layout/b4;Landroidx/core/view/r2;)V
    .locals 2

    .prologue
    .line 1
    invoke-virtual {p2}, Landroidx/core/view/r2;->d()F

    .line 4
    move-result v0

    .line 5
    invoke-virtual {p1, v0}, Landroidx/compose/ui/layout/b4;->m(F)V

    .line 8
    invoke-virtual {p2}, Landroidx/core/view/r2;->a()F

    .line 11
    move-result v0

    .line 12
    invoke-virtual {p1, v0}, Landroidx/compose/ui/layout/b4;->i(F)V

    .line 15
    invoke-virtual {p2}, Landroidx/core/view/r2;->b()J

    .line 18
    move-result-wide v0

    .line 19
    invoke-virtual {p1, v0, v1}, Landroidx/compose/ui/layout/b4;->l(J)V

    .line 22
    return-void
.end method

.method private final m(Landroidx/core/view/o3;)V
    .locals 27

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    move-object/from16 v1, p1

    .line 5
    invoke-static {}, Landroidx/compose/ui/layout/a4;->a()Landroidx/collection/q0;

    .line 8
    move-result-object v2

    .line 9
    iget-object v3, v2, Landroidx/collection/q0;->b:[I

    .line 11
    iget-object v4, v2, Landroidx/collection/q0;->c:[Ljava/lang/Object;

    .line 13
    iget-object v2, v2, Landroidx/collection/q0;->a:[J

    .line 15
    array-length v5, v2

    .line 16
    const/4 v6, 0x2

    .line 17
    sub-int/2addr v5, v6

    .line 18
    if-ltz v5, :cond_6

    .line 20
    const/4 v12, 0x0

    .line 21
    const/4 v13, 0x0

    .line 22
    const/4 v14, 0x0

    .line 23
    const/16 v15, 0x10

    .line 25
    const/16 v16, 0x20

    .line 27
    :goto_0
    aget-wide v7, v2, v12

    .line 29
    const/16 v17, 0x30

    .line 31
    const/16 v18, 0x1

    .line 33
    not-long v9, v7

    .line 34
    const/16 v19, 0x7

    .line 36
    shl-long v9, v9, v19

    .line 38
    and-long/2addr v9, v7

    .line 39
    const-wide v19, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    .line 44
    and-long v9, v9, v19

    .line 46
    cmp-long v9, v9, v19

    .line 48
    if-eqz v9, :cond_5

    .line 50
    sub-int v9, v12, v5

    .line 52
    not-int v9, v9

    .line 53
    ushr-int/lit8 v9, v9, 0x1f

    .line 55
    const/16 v10, 0x8

    .line 57
    rsub-int/lit8 v9, v9, 0x8

    .line 59
    const/4 v11, 0x0

    .line 60
    :goto_1
    if-ge v11, v9, :cond_4

    .line 62
    const-wide/16 v20, 0xff

    .line 64
    and-long v20, v7, v20

    .line 66
    const-wide/16 v22, 0x80

    .line 68
    cmp-long v20, v20, v22

    .line 70
    if-gez v20, :cond_3

    .line 72
    shl-int/lit8 v20, v12, 0x3

    .line 74
    add-int v20, v20, v11

    .line 76
    move/from16 v21, v15

    .line 78
    aget v15, v3, v20

    .line 80
    aget-object v20, v4, v20

    .line 82
    move-object/from16 v6, v20

    .line 84
    check-cast v6, Landroidx/compose/ui/layout/x3;

    .line 86
    invoke-virtual {v1, v15}, Landroidx/core/view/o3;->f(I)Landroidx/core/graphics/m;

    .line 89
    move-result-object v10

    .line 90
    move-object/from16 v23, v2

    .line 92
    iget v2, v10, Landroidx/core/graphics/m;->a:I

    .line 94
    move-object/from16 v24, v3

    .line 96
    int-to-long v2, v2

    .line 97
    shl-long v2, v2, v17

    .line 99
    move-wide/from16 v25, v2

    .line 101
    iget v2, v10, Landroidx/core/graphics/m;->b:I

    .line 103
    int-to-long v2, v2

    .line 104
    shl-long v2, v2, v16

    .line 106
    or-long v2, v25, v2

    .line 108
    move-wide/from16 v25, v2

    .line 110
    iget v2, v10, Landroidx/core/graphics/m;->c:I

    .line 112
    int-to-long v2, v2

    .line 113
    shl-long v2, v2, v21

    .line 115
    or-long v2, v25, v2

    .line 117
    iget v10, v10, Landroidx/core/graphics/m;->d:I

    .line 119
    move-wide/from16 v25, v2

    .line 121
    int-to-long v2, v10

    .line 122
    or-long v2, v25, v2

    .line 124
    iget-object v10, v0, Landroidx/compose/ui/layout/z;->i:Landroidx/collection/h3;

    .line 126
    invoke-virtual {v10, v6}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 129
    move-result-object v6

    .line 130
    invoke-static {v6}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 133
    check-cast v6, Landroidx/compose/ui/layout/b4;

    .line 135
    move-wide/from16 v25, v7

    .line 137
    invoke-virtual {v6}, Landroidx/compose/ui/layout/b4;->e()J

    .line 140
    move-result-wide v7

    .line 141
    invoke-static {v2, v3, v7, v8}, Landroidx/compose/ui/layout/r3;->d(JJ)Z

    .line 144
    move-result v7

    .line 145
    if-nez v7, :cond_0

    .line 147
    invoke-virtual {v6, v2, v3}, Landroidx/compose/ui/layout/b4;->k(J)V

    .line 150
    invoke-static {}, Landroidx/compose/ui/layout/s3;->d()J

    .line 153
    move-result-wide v7

    .line 154
    invoke-static {v2, v3, v7, v8}, Landroidx/compose/ui/layout/r3;->d(JJ)Z

    .line 157
    move-result v2

    .line 158
    move/from16 v13, v18

    .line 160
    if-nez v2, :cond_0

    .line 162
    move v14, v13

    .line 163
    :cond_0
    const/16 v2, 0x8

    .line 165
    if-eq v15, v2, :cond_1

    .line 167
    invoke-virtual {v1, v15}, Landroidx/core/view/o3;->g(I)Landroidx/core/graphics/m;

    .line 170
    move-result-object v2

    .line 171
    iget v3, v2, Landroidx/core/graphics/m;->a:I

    .line 173
    int-to-long v7, v3

    .line 174
    shl-long v7, v7, v17

    .line 176
    iget v3, v2, Landroidx/core/graphics/m;->b:I

    .line 178
    move-object v10, v4

    .line 179
    int-to-long v3, v3

    .line 180
    shl-long v3, v3, v16

    .line 182
    or-long/2addr v3, v7

    .line 183
    iget v7, v2, Landroidx/core/graphics/m;->c:I

    .line 185
    int-to-long v7, v7

    .line 186
    shl-long v7, v7, v21

    .line 188
    or-long/2addr v3, v7

    .line 189
    iget v2, v2, Landroidx/core/graphics/m;->d:I

    .line 191
    int-to-long v7, v2

    .line 192
    or-long v2, v3, v7

    .line 194
    invoke-virtual {v6}, Landroidx/compose/ui/layout/b4;->f()J

    .line 197
    move-result-wide v7

    .line 198
    invoke-static {v7, v8, v2, v3}, Landroidx/compose/ui/layout/r3;->d(JJ)Z

    .line 201
    move-result v4

    .line 202
    if-nez v4, :cond_2

    .line 204
    invoke-virtual {v6, v2, v3}, Landroidx/compose/ui/layout/b4;->n(J)V

    .line 207
    invoke-static {}, Landroidx/compose/ui/layout/s3;->d()J

    .line 210
    move-result-wide v7

    .line 211
    invoke-static {v2, v3, v7, v8}, Landroidx/compose/ui/layout/r3;->d(JJ)Z

    .line 214
    move-result v2

    .line 215
    move/from16 v13, v18

    .line 217
    if-nez v2, :cond_2

    .line 219
    move v14, v13

    .line 220
    goto :goto_2

    .line 221
    :cond_1
    move-object v10, v4

    .line 222
    :cond_2
    :goto_2
    invoke-virtual {v1, v15}, Landroidx/core/view/o3;->C(I)Z

    .line 225
    move-result v2

    .line 226
    invoke-virtual {v6, v2}, Landroidx/compose/ui/layout/b4;->q(Z)V

    .line 229
    :goto_3
    const/16 v2, 0x8

    .line 231
    goto :goto_4

    .line 232
    :cond_3
    move-object/from16 v23, v2

    .line 234
    move-object/from16 v24, v3

    .line 236
    move-object v10, v4

    .line 237
    move-wide/from16 v25, v7

    .line 239
    move/from16 v21, v15

    .line 241
    goto :goto_3

    .line 242
    :goto_4
    shr-long v7, v25, v2

    .line 244
    add-int/lit8 v11, v11, 0x1

    .line 246
    move-object v4, v10

    .line 247
    move/from16 v15, v21

    .line 249
    move-object/from16 v3, v24

    .line 251
    const/4 v6, 0x2

    .line 252
    move v10, v2

    .line 253
    move-object/from16 v2, v23

    .line 255
    goto/16 :goto_1

    .line 257
    :cond_4
    move-object/from16 v23, v2

    .line 259
    move-object/from16 v24, v3

    .line 261
    move v2, v10

    .line 262
    move/from16 v21, v15

    .line 264
    move-object v10, v4

    .line 265
    if-ne v9, v2, :cond_7

    .line 267
    goto :goto_5

    .line 268
    :cond_5
    move-object/from16 v23, v2

    .line 270
    move-object/from16 v24, v3

    .line 272
    move-object v10, v4

    .line 273
    move/from16 v21, v15

    .line 275
    :goto_5
    if-eq v12, v5, :cond_7

    .line 277
    add-int/lit8 v12, v12, 0x1

    .line 279
    move-object v4, v10

    .line 280
    move/from16 v15, v21

    .line 282
    move-object/from16 v2, v23

    .line 284
    move-object/from16 v3, v24

    .line 286
    const/4 v6, 0x2

    .line 287
    goto/16 :goto_0

    .line 289
    :cond_6
    const/16 v16, 0x20

    .line 291
    const/16 v17, 0x30

    .line 293
    const/16 v18, 0x1

    .line 295
    const/16 v21, 0x10

    .line 297
    const/4 v13, 0x0

    .line 298
    const/4 v14, 0x0

    .line 299
    :cond_7
    invoke-virtual {v1}, Landroidx/core/view/o3;->e()Landroidx/core/view/z;

    .line 302
    move-result-object v1

    .line 303
    if-nez v1, :cond_8

    .line 305
    invoke-static {}, Landroidx/compose/ui/layout/s3;->d()J

    .line 308
    move-result-wide v2

    .line 309
    goto :goto_6

    .line 310
    :cond_8
    invoke-virtual {v1}, Landroidx/core/view/z;->h()Landroidx/core/graphics/m;

    .line 313
    move-result-object v2

    .line 314
    iget v3, v2, Landroidx/core/graphics/m;->a:I

    .line 316
    int-to-long v3, v3

    .line 317
    shl-long v3, v3, v17

    .line 319
    iget v5, v2, Landroidx/core/graphics/m;->b:I

    .line 321
    int-to-long v5, v5

    .line 322
    shl-long v5, v5, v16

    .line 324
    or-long/2addr v3, v5

    .line 325
    iget v5, v2, Landroidx/core/graphics/m;->c:I

    .line 327
    int-to-long v5, v5

    .line 328
    shl-long v5, v5, v21

    .line 330
    or-long/2addr v3, v5

    .line 331
    iget v2, v2, Landroidx/core/graphics/m;->d:I

    .line 333
    int-to-long v5, v2

    .line 334
    or-long v2, v3, v5

    .line 336
    :goto_6
    iget-object v4, v0, Landroidx/compose/ui/layout/z;->i:Landroidx/collection/h3;

    .line 338
    sget-object v5, Landroidx/compose/ui/layout/x3;->a:Landroidx/compose/ui/layout/x3$a;

    .line 340
    invoke-virtual {v5}, Landroidx/compose/ui/layout/x3$a;->m()Landroidx/compose/ui/layout/x3;

    .line 343
    move-result-object v5

    .line 344
    invoke-virtual {v4, v5}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 347
    move-result-object v4

    .line 348
    invoke-static {v4}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 351
    check-cast v4, Landroidx/compose/ui/layout/b4;

    .line 353
    invoke-static {}, Landroidx/compose/ui/layout/s3;->d()J

    .line 356
    move-result-wide v5

    .line 357
    invoke-static {v2, v3, v5, v6}, Landroidx/compose/ui/layout/r3;->d(JJ)Z

    .line 360
    move-result v5

    .line 361
    xor-int/lit8 v5, v5, 0x1

    .line 363
    invoke-virtual {v4, v5}, Landroidx/compose/ui/layout/b4;->q(Z)V

    .line 366
    invoke-virtual {v4}, Landroidx/compose/ui/layout/b4;->e()J

    .line 369
    move-result-wide v5

    .line 370
    invoke-static {v5, v6, v2, v3}, Landroidx/compose/ui/layout/r3;->d(JJ)Z

    .line 373
    move-result v5

    .line 374
    if-nez v5, :cond_9

    .line 376
    invoke-virtual {v4, v2, v3}, Landroidx/compose/ui/layout/b4;->k(J)V

    .line 379
    invoke-virtual {v4, v2, v3}, Landroidx/compose/ui/layout/b4;->n(J)V

    .line 382
    invoke-static {}, Landroidx/compose/ui/layout/s3;->d()J

    .line 385
    move-result-wide v4

    .line 386
    invoke-static {v2, v3, v4, v5}, Landroidx/compose/ui/layout/r3;->d(JJ)Z

    .line 389
    move-result v2

    .line 390
    move/from16 v13, v18

    .line 392
    if-nez v2, :cond_9

    .line 394
    move v14, v13

    .line 395
    :cond_9
    if-nez v1, :cond_a

    .line 397
    iget-object v1, v0, Landroidx/compose/ui/layout/z;->k:Landroidx/collection/n2;

    .line 399
    iget v2, v1, Landroidx/collection/z2;->b:I

    .line 401
    if-lez v2, :cond_f

    .line 403
    invoke-virtual {v1}, Landroidx/collection/n2;->l0()V

    .line 406
    iget-object v1, v0, Landroidx/compose/ui/layout/z;->l:Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 408
    invoke-virtual {v1}, Landroidx/compose/runtime/snapshots/SnapshotStateList;->clear()V

    .line 411
    move/from16 v13, v18

    .line 413
    goto/16 :goto_a

    .line 415
    :cond_a
    invoke-virtual {v1}, Landroidx/core/view/z;->b()Ljava/util/List;

    .line 418
    move-result-object v1

    .line 419
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 422
    move-result v2

    .line 423
    iget-object v3, v0, Landroidx/compose/ui/layout/z;->k:Landroidx/collection/n2;

    .line 425
    iget v4, v3, Landroidx/collection/z2;->b:I

    .line 427
    if-ge v2, v4, :cond_b

    .line 429
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 432
    move-result v2

    .line 433
    iget-object v4, v0, Landroidx/compose/ui/layout/z;->k:Landroidx/collection/n2;

    .line 435
    iget v4, v4, Landroidx/collection/z2;->b:I

    .line 437
    invoke-virtual {v3, v2, v4}, Landroidx/collection/n2;->L0(II)V

    .line 440
    iget-object v2, v0, Landroidx/compose/ui/layout/z;->l:Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 442
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 445
    move-result v3

    .line 446
    iget-object v4, v0, Landroidx/compose/ui/layout/z;->l:Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 448
    invoke-virtual {v4}, Landroidx/compose/runtime/snapshots/SnapshotStateList;->m()I

    .line 451
    move-result v4

    .line 452
    invoke-virtual {v2, v3, v4}, Landroidx/compose/runtime/snapshots/SnapshotStateList;->o(II)V

    .line 455
    move/from16 v13, v18

    .line 457
    goto :goto_8

    .line 458
    :cond_b
    invoke-interface {v1}, Ljava/util/List;->size()I

    .line 461
    move-result v2

    .line 462
    iget-object v3, v0, Landroidx/compose/ui/layout/z;->k:Landroidx/collection/n2;

    .line 464
    iget v3, v3, Landroidx/collection/z2;->b:I

    .line 466
    sub-int/2addr v2, v3

    .line 467
    const/4 v3, 0x0

    .line 468
    :goto_7
    if-ge v3, v2, :cond_c

    .line 470
    iget-object v4, v0, Landroidx/compose/ui/layout/z;->k:Landroidx/collection/n2;

    .line 472
    iget v5, v4, Landroidx/collection/z2;->b:I

    .line 474
    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 477
    move-result-object v5

    .line 478
    const/4 v6, 0x0

    .line 479
    const/4 v7, 0x2

    .line 480
    invoke-static {v5, v6, v7, v6}, Landroidx/compose/runtime/t8;->l(Ljava/lang/Object;Landroidx/compose/runtime/r8;ILjava/lang/Object;)Landroidx/compose/runtime/e5;

    .line 483
    move-result-object v5

    .line 484
    invoke-virtual {v4, v5}, Landroidx/collection/n2;->a0(Ljava/lang/Object;)Z

    .line 487
    iget-object v4, v0, Landroidx/compose/ui/layout/z;->l:Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 489
    new-instance v5, Ljava/lang/StringBuilder;

    .line 491
    const-string v6, "display cutout rect "

    .line 493
    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 496
    iget-object v6, v0, Landroidx/compose/ui/layout/z;->k:Landroidx/collection/n2;

    .line 498
    iget v6, v6, Landroidx/collection/z2;->b:I

    .line 500
    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 503
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 506
    move-result-object v5

    .line 507
    new-instance v6, Landroidx/compose/ui/layout/y2;

    .line 509
    invoke-direct {v6, v5}, Landroidx/compose/ui/layout/y2;-><init>(Ljava/lang/String;)V

    .line 512
    invoke-virtual {v4, v6}, Landroidx/compose/runtime/snapshots/SnapshotStateList;->add(Ljava/lang/Object;)Z

    .line 515
    add-int/lit8 v3, v3, 0x1

    .line 517
    move/from16 v13, v18

    .line 519
    goto :goto_7

    .line 520
    :cond_c
    :goto_8
    move-object v2, v1

    .line 521
    check-cast v2, Ljava/util/Collection;

    .line 523
    invoke-interface {v2}, Ljava/util/Collection;->size()I

    .line 526
    move-result v3

    .line 527
    const/4 v11, 0x0

    .line 528
    :goto_9
    if-ge v11, v3, :cond_e

    .line 530
    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 533
    move-result-object v4

    .line 534
    check-cast v4, Landroid/graphics/Rect;

    .line 536
    iget-object v5, v0, Landroidx/compose/ui/layout/z;->k:Landroidx/collection/n2;

    .line 538
    invoke-virtual {v5, v11}, Landroidx/collection/z2;->y(I)Ljava/lang/Object;

    .line 541
    move-result-object v5

    .line 542
    check-cast v5, Landroidx/compose/runtime/e5;

    .line 544
    invoke-interface {v5}, Landroidx/compose/runtime/e5;->getValue()Ljava/lang/Object;

    .line 547
    move-result-object v6

    .line 548
    invoke-static {v6, v4}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 551
    move-result v6

    .line 552
    if-nez v6, :cond_d

    .line 554
    invoke-interface {v5, v4}, Landroidx/compose/runtime/e5;->setValue(Ljava/lang/Object;)V

    .line 557
    move/from16 v13, v18

    .line 559
    :cond_d
    add-int/lit8 v11, v11, 0x1

    .line 561
    goto :goto_9

    .line 562
    :cond_e
    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    .line 565
    move-result v1

    .line 566
    if-nez v1, :cond_f

    .line 568
    move/from16 v14, v18

    .line 570
    :cond_f
    :goto_a
    if-nez v14, :cond_10

    .line 572
    iget-object v1, v0, Landroidx/compose/ui/layout/z;->j:Landroidx/compose/runtime/c5;

    .line 574
    invoke-interface {v1}, Landroidx/compose/runtime/c5;->h()I

    .line 577
    move-result v1

    .line 578
    if-eqz v1, :cond_11

    .line 580
    :cond_10
    if-eqz v13, :cond_11

    .line 582
    iget-object v1, v0, Landroidx/compose/ui/layout/z;->j:Landroidx/compose/runtime/c5;

    .line 584
    invoke-interface {v1}, Landroidx/compose/runtime/c5;->h()I

    .line 587
    move-result v2

    .line 588
    add-int/lit8 v2, v2, 0x1

    .line 590
    invoke-interface {v1, v2}, Landroidx/compose/runtime/c5;->o(I)V

    .line 593
    sget-object v1, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 595
    invoke-virtual {v1}, Landroidx/compose/runtime/snapshots/m$a;->A()V

    .line 598
    :cond_11
    return-void
.end method


# virtual methods
.method public b(Landroidx/core/view/r2;)V
    .locals 3
    .param p1    # Landroidx/core/view/r2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    iput-boolean v0, p0, Landroidx/compose/ui/layout/z;->f:Z

    .line 4
    invoke-virtual {p1}, Landroidx/core/view/r2;->f()I

    .line 7
    move-result p1

    .line 8
    iget v0, p0, Landroidx/compose/ui/layout/z;->g:I

    .line 10
    not-int v1, p1

    .line 11
    and-int/2addr v0, v1

    .line 12
    iput v0, p0, Landroidx/compose/ui/layout/z;->g:I

    .line 14
    const/4 v0, 0x0

    .line 15
    iput-object v0, p0, Landroidx/compose/ui/layout/z;->h:Landroidx/core/view/o3;

    .line 17
    invoke-static {}, Landroidx/compose/ui/layout/a4;->a()Landroidx/collection/q0;

    .line 20
    move-result-object v0

    .line 21
    invoke-virtual {v0, p1}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 24
    move-result-object p1

    .line 25
    check-cast p1, Landroidx/compose/ui/layout/x3;

    .line 27
    if-eqz p1, :cond_0

    .line 29
    iget-object v0, p0, Landroidx/compose/ui/layout/z;->i:Landroidx/collection/h3;

    .line 31
    invoke-virtual {v0, p1}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    move-result-object p1

    .line 35
    invoke-static {p1}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 38
    check-cast p1, Landroidx/compose/ui/layout/b4;

    .line 40
    const/4 v0, 0x0

    .line 41
    invoke-virtual {p1, v0}, Landroidx/compose/ui/layout/b4;->m(F)V

    .line 44
    const/high16 v1, 0x3f800000    # 1.0f

    .line 46
    invoke-virtual {p1, v1}, Landroidx/compose/ui/layout/b4;->i(F)V

    .line 49
    const-wide/16 v1, 0x0

    .line 51
    invoke-virtual {p1, v1, v2}, Landroidx/compose/ui/layout/b4;->l(J)V

    .line 54
    invoke-virtual {p1, v0}, Landroidx/compose/ui/layout/b4;->m(F)V

    .line 57
    invoke-direct {p0, p1}, Landroidx/compose/ui/layout/z;->k(Landroidx/compose/ui/layout/b4;)V

    .line 60
    iget-object p1, p0, Landroidx/compose/ui/layout/z;->j:Landroidx/compose/runtime/c5;

    .line 62
    invoke-interface {p1}, Landroidx/compose/runtime/c5;->h()I

    .line 65
    move-result v0

    .line 66
    add-int/lit8 v0, v0, 0x1

    .line 68
    invoke-interface {p1, v0}, Landroidx/compose/runtime/c5;->o(I)V

    .line 71
    sget-object p1, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 73
    invoke-virtual {p1}, Landroidx/compose/runtime/snapshots/m$a;->A()V

    .line 76
    :cond_0
    return-void
.end method

.method public c(Landroidx/core/view/r2;)V
    .locals 0
    .param p1    # Landroidx/core/view/r2;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const/4 p1, 0x1

    .line 2
    iput-boolean p1, p0, Landroidx/compose/ui/layout/z;->f:Z

    .line 4
    return-void
.end method

.method public d(Landroidx/core/view/o3;Ljava/util/List;)Landroidx/core/view/o3;
    .locals 5
    .param p1    # Landroidx/core/view/o3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Ljava/util/List;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/core/view/o3;",
            "Ljava/util/List<",
            "Landroidx/core/view/r2;",
            ">;)",
            "Landroidx/core/view/o3;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    move-object v0, p2

    .line 2
    check-cast v0, Ljava/util/Collection;

    .line 4
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    .line 7
    move-result v0

    .line 8
    const/4 v1, 0x0

    .line 9
    :goto_0
    if-ge v1, v0, :cond_1

    .line 11
    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    .line 14
    move-result-object v2

    .line 15
    check-cast v2, Landroidx/core/view/r2;

    .line 17
    invoke-virtual {v2}, Landroidx/core/view/r2;->f()I

    .line 20
    move-result v3

    .line 21
    invoke-static {}, Landroidx/compose/ui/layout/a4;->a()Landroidx/collection/q0;

    .line 24
    move-result-object v4

    .line 25
    invoke-virtual {v4, v3}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 28
    move-result-object v3

    .line 29
    check-cast v3, Landroidx/compose/ui/layout/x3;

    .line 31
    if-eqz v3, :cond_0

    .line 33
    iget-object v4, p0, Landroidx/compose/ui/layout/z;->i:Landroidx/collection/h3;

    .line 35
    invoke-virtual {v4, v3}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    move-result-object v3

    .line 39
    invoke-static {v3}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 42
    check-cast v3, Landroidx/compose/ui/layout/b4;

    .line 44
    invoke-virtual {v3}, Landroidx/compose/ui/layout/b4;->b()Z

    .line 47
    move-result v4

    .line 48
    if-eqz v4, :cond_0

    .line 50
    invoke-direct {p0, v3, v2}, Landroidx/compose/ui/layout/z;->l(Landroidx/compose/ui/layout/b4;Landroidx/core/view/r2;)V

    .line 53
    :cond_0
    add-int/lit8 v1, v1, 0x1

    .line 55
    goto :goto_0

    .line 56
    :cond_1
    invoke-direct {p0, p1}, Landroidx/compose/ui/layout/z;->m(Landroidx/core/view/o3;)V

    .line 59
    return-object p1
.end method

.method public e(Landroidx/core/view/r2;Landroidx/core/view/r2$a;)Landroidx/core/view/r2$a;
    .locals 7
    .param p1    # Landroidx/core/view/r2;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/core/view/r2$a;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/z;->h:Landroidx/core/view/o3;

    .line 3
    const/4 v1, 0x0

    .line 4
    iput-boolean v1, p0, Landroidx/compose/ui/layout/z;->f:Z

    .line 6
    const/4 v1, 0x0

    .line 7
    iput-object v1, p0, Landroidx/compose/ui/layout/z;->h:Landroidx/core/view/o3;

    .line 9
    invoke-virtual {p1}, Landroidx/core/view/r2;->b()J

    .line 12
    move-result-wide v1

    .line 13
    const-wide/16 v3, 0x0

    .line 15
    cmp-long v1, v1, v3

    .line 17
    if-lez v1, :cond_0

    .line 19
    if-eqz v0, :cond_0

    .line 21
    invoke-virtual {p1}, Landroidx/core/view/r2;->f()I

    .line 24
    move-result v1

    .line 25
    iget v2, p0, Landroidx/compose/ui/layout/z;->g:I

    .line 27
    or-int/2addr v2, v1

    .line 28
    iput v2, p0, Landroidx/compose/ui/layout/z;->g:I

    .line 30
    invoke-static {}, Landroidx/compose/ui/layout/a4;->a()Landroidx/collection/q0;

    .line 33
    move-result-object v2

    .line 34
    invoke-virtual {v2, v1}, Landroidx/collection/q0;->n(I)Ljava/lang/Object;

    .line 37
    move-result-object v2

    .line 38
    check-cast v2, Landroidx/compose/ui/layout/x3;

    .line 40
    if-eqz v2, :cond_0

    .line 42
    iget-object v3, p0, Landroidx/compose/ui/layout/z;->i:Landroidx/collection/h3;

    .line 44
    invoke-virtual {v3, v2}, Landroidx/collection/h3;->p(Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    move-result-object v2

    .line 48
    invoke-static {v2}, Lkotlin/jvm/internal/Intrinsics;->m(Ljava/lang/Object;)V

    .line 51
    check-cast v2, Landroidx/compose/ui/layout/b4;

    .line 53
    invoke-virtual {v0, v1}, Landroidx/core/view/o3;->f(I)Landroidx/core/graphics/m;

    .line 56
    move-result-object v0

    .line 57
    iget v1, v0, Landroidx/core/graphics/m;->a:I

    .line 59
    int-to-long v3, v1

    .line 60
    const/16 v1, 0x30

    .line 62
    shl-long/2addr v3, v1

    .line 63
    iget v1, v0, Landroidx/core/graphics/m;->b:I

    .line 65
    int-to-long v5, v1

    .line 66
    const/16 v1, 0x20

    .line 68
    shl-long/2addr v5, v1

    .line 69
    or-long/2addr v3, v5

    .line 70
    iget v1, v0, Landroidx/core/graphics/m;->c:I

    .line 72
    int-to-long v5, v1

    .line 73
    const/16 v1, 0x10

    .line 75
    shl-long/2addr v5, v1

    .line 76
    or-long/2addr v3, v5

    .line 77
    iget v0, v0, Landroidx/core/graphics/m;->d:I

    .line 79
    int-to-long v0, v0

    .line 80
    or-long/2addr v0, v3

    .line 81
    invoke-virtual {v2}, Landroidx/compose/ui/layout/b4;->e()J

    .line 84
    move-result-wide v3

    .line 85
    invoke-static {v0, v1, v3, v4}, Landroidx/compose/ui/layout/r3;->d(JJ)Z

    .line 88
    move-result v5

    .line 89
    if-nez v5, :cond_0

    .line 91
    invoke-virtual {v2, v3, v4}, Landroidx/compose/ui/layout/b4;->o(J)V

    .line 94
    invoke-virtual {v2, v0, v1}, Landroidx/compose/ui/layout/b4;->p(J)V

    .line 97
    const/4 v0, 0x1

    .line 98
    invoke-virtual {v2, v0}, Landroidx/compose/ui/layout/b4;->j(Z)V

    .line 101
    invoke-direct {p0, v2, p1}, Landroidx/compose/ui/layout/z;->l(Landroidx/compose/ui/layout/b4;Landroidx/core/view/r2;)V

    .line 104
    iget-object p1, p0, Landroidx/compose/ui/layout/z;->j:Landroidx/compose/runtime/c5;

    .line 106
    invoke-interface {p1}, Landroidx/compose/runtime/c5;->h()I

    .line 109
    move-result v1

    .line 110
    add-int/2addr v1, v0

    .line 111
    invoke-interface {p1, v1}, Landroidx/compose/runtime/c5;->o(I)V

    .line 114
    sget-object p1, Landroidx/compose/runtime/snapshots/m;->e:Landroidx/compose/runtime/snapshots/m$a;

    .line 116
    invoke-virtual {p1}, Landroidx/compose/runtime/snapshots/m$a;->A()V

    .line 119
    :cond_0
    return-object p2
.end method

.method public final f()Landroidx/compose/ui/platform/AndroidComposeView;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/z;->e:Landroidx/compose/ui/platform/AndroidComposeView;

    .line 3
    return-object v0
.end method

.method public final g()Landroidx/compose/runtime/snapshots/SnapshotStateList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Landroidx/compose/runtime/snapshots/SnapshotStateList<",
            "Landroidx/compose/ui/layout/x2;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/z;->l:Landroidx/compose/runtime/snapshots/SnapshotStateList;

    .line 3
    return-object v0
.end method

.method public final h()Landroidx/collection/n2;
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
    iget-object v0, p0, Landroidx/compose/ui/layout/z;->k:Landroidx/collection/n2;

    .line 3
    return-object v0
.end method

.method public final i()Landroidx/compose/runtime/c5;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Landroidx/compose/ui/layout/z;->j:Landroidx/compose/runtime/c5;

    .line 3
    return-object v0
.end method

.method public final j()Landroidx/collection/h3;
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
    iget-object v0, p0, Landroidx/compose/ui/layout/z;->i:Landroidx/collection/h3;

    .line 3
    return-object v0
.end method

.method public onApplyWindowInsets(Landroid/view/View;Landroidx/core/view/o3;)Landroidx/core/view/o3;
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroidx/core/view/o3;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/layout/z;->f:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    iput-object p2, p0, Landroidx/compose/ui/layout/z;->h:Landroidx/core/view/o3;

    .line 7
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    .line 9
    const/16 v1, 0x1e

    .line 11
    if-ne v0, v1, :cond_1

    .line 13
    invoke-virtual {p1, p0}, Landroid/view/View;->post(Ljava/lang/Runnable;)Z

    .line 16
    return-object p2

    .line 17
    :cond_0
    iget p1, p0, Landroidx/compose/ui/layout/z;->g:I

    .line 19
    if-nez p1, :cond_1

    .line 21
    invoke-direct {p0, p2}, Landroidx/compose/ui/layout/z;->m(Landroidx/core/view/o3;)V

    .line 24
    :cond_1
    return-object p2
.end method

.method public onViewAttachedToWindow(Landroid/view/View;)V
    .locals 2
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Landroid/view/View;

    .line 7
    if-eqz v1, :cond_0

    .line 9
    check-cast v0, Landroid/view/View;

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    const/4 v0, 0x0

    .line 13
    :goto_0
    if-nez v0, :cond_1

    .line 15
    goto :goto_1

    .line 16
    :cond_1
    move-object p1, v0

    .line 17
    :goto_1
    invoke-static {p1, p0}, Landroidx/core/view/y1;->l2(Landroid/view/View;Landroidx/core/view/d1;)V

    .line 20
    invoke-static {p1, p0}, Landroidx/core/view/y1;->I2(Landroid/view/View;Landroidx/core/view/r2$b;)V

    .line 23
    return-void
.end method

.method public onViewDetachedFromWindow(Landroid/view/View;)V
    .locals 3
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 4
    move-result-object v0

    .line 5
    instance-of v1, v0, Landroid/view/View;

    .line 7
    const/4 v2, 0x0

    .line 8
    if-eqz v1, :cond_0

    .line 10
    check-cast v0, Landroid/view/View;

    .line 12
    goto :goto_0

    .line 13
    :cond_0
    move-object v0, v2

    .line 14
    :goto_0
    if-nez v0, :cond_1

    .line 16
    goto :goto_1

    .line 17
    :cond_1
    move-object p1, v0

    .line 18
    :goto_1
    invoke-static {p1, v2}, Landroidx/core/view/y1;->l2(Landroid/view/View;Landroidx/core/view/d1;)V

    .line 21
    invoke-static {p1, v2}, Landroidx/core/view/y1;->I2(Landroid/view/View;Landroidx/core/view/r2$b;)V

    .line 24
    return-void
.end method

.method public run()V
    .locals 1

    .prologue
    .line 1
    iget-boolean v0, p0, Landroidx/compose/ui/layout/z;->f:Z

    .line 3
    if-eqz v0, :cond_0

    .line 5
    const/4 v0, 0x0

    .line 6
    iput v0, p0, Landroidx/compose/ui/layout/z;->g:I

    .line 8
    iput-boolean v0, p0, Landroidx/compose/ui/layout/z;->f:Z

    .line 10
    iget-object v0, p0, Landroidx/compose/ui/layout/z;->h:Landroidx/core/view/o3;

    .line 12
    if-eqz v0, :cond_0

    .line 14
    invoke-direct {p0, v0}, Landroidx/compose/ui/layout/z;->m(Landroidx/core/view/o3;)V

    .line 17
    const/4 v0, 0x0

    .line 18
    iput-object v0, p0, Landroidx/compose/ui/layout/z;->h:Landroidx/core/view/o3;

    .line 20
    :cond_0
    return-void
.end method
