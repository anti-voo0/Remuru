.class public final Landroidx/activity/compose/z;
.super Ljava/lang/Object;
.source "BackHandler.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x1
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nBackHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackHandler.kt\nandroidx/activity/compose/LocalOnBackPressedDispatcherOwner\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 ActivityComposeUtils.kt\nandroidx/activity/compose/ActivityComposeUtilsKt\n*L\n1#1,176:1\n75#2:177\n75#2:178\n75#2:179\n23#3,8:180\n*S KotlinDebug\n*F\n+ 1 BackHandler.kt\nandroidx/activity/compose/LocalOnBackPressedDispatcherOwner\n*L\n60#1:177\n61#1:178\n62#1:179\n62#1:180,8\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u00c7\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J \u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0004\u00a2\u0006\u0004\u0008\u0007\u0010\u0008R\u001c\u0010\u000c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\t8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u000bR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00048G\u00a2\u0006\u0006\u001a\u0004\u0008\r\u0010\u000e\u00a8\u0006\u0010"
    }
    d2 = {
        "Landroidx/activity/compose/z;",
        "",
        "<init>",
        "()V",
        "Landroidx/activity/l1;",
        "dispatcherOwner",
        "Landroidx/compose/runtime/h6;",
        "d",
        "(Landroidx/activity/l1;)Landroidx/compose/runtime/h6;",
        "Landroidx/compose/runtime/g6;",
        "b",
        "Landroidx/compose/runtime/g6;",
        "LocalOnBackPressedDispatcherOwner",
        "c",
        "(Landroidx/compose/runtime/h0;I)Landroidx/activity/l1;",
        "current",
        "activity-compose"
    }
    k = 0x1
    mv = {
        0x2,
        0x0,
        0x0
    }
    xi = 0x30
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nBackHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BackHandler.kt\nandroidx/activity/compose/LocalOnBackPressedDispatcherOwner\n+ 2 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 3 ActivityComposeUtils.kt\nandroidx/activity/compose/ActivityComposeUtilsKt\n*L\n1#1,176:1\n75#2:177\n75#2:178\n75#2:179\n23#3,8:180\n*S KotlinDebug\n*F\n+ 1 BackHandler.kt\nandroidx/activity/compose/LocalOnBackPressedDispatcherOwner\n*L\n60#1:177\n61#1:178\n62#1:179\n62#1:180,8\n*E\n"
    }
.end annotation


# static fields
.field public static final a:Landroidx/activity/compose/z;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private static final b:Landroidx/compose/runtime/g6;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroidx/compose/runtime/g6<",
            "Landroidx/activity/l1;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final c:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/activity/compose/z;

    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 6
    sput-object v0, Landroidx/activity/compose/z;->a:Landroidx/activity/compose/z;

    .line 8
    new-instance v0, Landroidx/activity/compose/y;

    .line 10
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 13
    const/4 v1, 0x1

    .line 14
    const/4 v2, 0x0

    .line 15
    invoke-static {v2, v0, v1, v2}, Landroidx/compose/runtime/y0;->l(Landroidx/compose/runtime/r8;Lkotlin/jvm/functions/Function0;ILjava/lang/Object;)Landroidx/compose/runtime/g6;

    .line 18
    move-result-object v0

    .line 19
    sput-object v0, Landroidx/activity/compose/z;->b:Landroidx/compose/runtime/g6;

    .line 21
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    return-void
.end method

.method public static synthetic a()Landroidx/activity/l1;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method private static final b()Landroidx/activity/l1;
    .locals 1

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method


# virtual methods
.method public final c(Landroidx/compose/runtime/h0;I)Landroidx/activity/l1;
    .locals 3
    .param p1    # Landroidx/compose/runtime/h0;
        .annotation build Lqd/m;
        .end annotation
    .end param
    .annotation build Landroidx/compose/runtime/q;
    .end annotation

    .annotation build Lkotlin/jvm/JvmName;
        name = "getCurrent"
    .end annotation

    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 7
    const-string v0, "androidx.activity.compose.LocalOnBackPressedDispatcherOwner.<get-current> (BackHandler.kt:59)"

    .line 9
    const v1, -0x7b43639d

    .line 12
    const/4 v2, -0x1

    .line 13
    invoke-static {v1, p2, v2, v0}, Landroidx/compose/runtime/j0;->Q(IIILjava/lang/String;)V

    .line 16
    :cond_0
    sget-object p2, Landroidx/activity/compose/z;->b:Landroidx/compose/runtime/g6;

    .line 18
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 21
    move-result-object p2

    .line 22
    check-cast p2, Landroidx/activity/l1;

    .line 24
    if-nez p2, :cond_1

    .line 26
    const p2, 0x48071ead

    .line 29
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 32
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->i()Landroidx/compose/runtime/g6;

    .line 35
    move-result-object p2

    .line 36
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 39
    move-result-object p2

    .line 40
    check-cast p2, Landroid/view/View;

    .line 42
    invoke-static {p2}, Landroidx/activity/w1;->a(Landroid/view/View;)Landroidx/activity/l1;

    .line 45
    move-result-object p2

    .line 46
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->J()V

    .line 49
    goto :goto_0

    .line 50
    :cond_1
    const v0, 0x4807151c

    .line 53
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 56
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->J()V

    .line 59
    :goto_0
    if-nez p2, :cond_4

    .line 61
    const p2, 0x48072680    # 138394.0f

    .line 64
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->N(I)V

    .line 67
    invoke-static {}, Landroidx/compose/ui/platform/AndroidCompositionLocals_androidKt;->c()Landroidx/compose/runtime/g6;

    .line 70
    move-result-object p2

    .line 71
    invoke-interface {p1, p2}, Landroidx/compose/runtime/h0;->f0(Landroidx/compose/runtime/r0;)Ljava/lang/Object;

    .line 74
    move-result-object p2

    .line 75
    check-cast p2, Landroid/content/Context;

    .line 77
    :goto_1
    instance-of v0, p2, Landroid/content/ContextWrapper;

    .line 79
    if-eqz v0, :cond_3

    .line 81
    instance-of v0, p2, Landroidx/activity/l1;

    .line 83
    if-eqz v0, :cond_2

    .line 85
    goto :goto_2

    .line 86
    :cond_2
    check-cast p2, Landroid/content/ContextWrapper;

    .line 88
    invoke-virtual {p2}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    .line 91
    move-result-object p2

    .line 92
    goto :goto_1

    .line 93
    :cond_3
    const/4 p2, 0x0

    .line 94
    :goto_2
    check-cast p2, Landroidx/activity/l1;

    .line 96
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->J()V

    .line 99
    goto :goto_3

    .line 100
    :cond_4
    const v0, 0x4807156d

    .line 103
    invoke-interface {p1, v0}, Landroidx/compose/runtime/h0;->N(I)V

    .line 106
    invoke-interface {p1}, Landroidx/compose/runtime/h0;->J()V

    .line 109
    :goto_3
    invoke-static {}, Landroidx/compose/runtime/j0;->G()Z

    .line 112
    move-result p1

    .line 113
    if-eqz p1, :cond_5

    .line 115
    invoke-static {}, Landroidx/compose/runtime/j0;->P()V

    .line 118
    :cond_5
    return-object p2
.end method

.method public final d(Landroidx/activity/l1;)Landroidx/compose/runtime/h6;
    .locals 1
    .param p1    # Landroidx/activity/l1;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/activity/l1;",
            ")",
            "Landroidx/compose/runtime/h6<",
            "Landroidx/activity/l1;",
            ">;"
        }
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/activity/compose/z;->b:Landroidx/compose/runtime/g6;

    .line 3
    invoke-virtual {v0, p1}, Landroidx/compose/runtime/g6;->e(Ljava/lang/Object;)Landroidx/compose/runtime/h6;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
