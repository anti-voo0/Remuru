.class final Landroidx/compose/ui/adaptive/MediaQuery_androidKt$b;
.super Lkotlin/jvm/internal/Lambda;
.source "MediaQuery.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/adaptive/MediaQuery_androidKt;->t(Landroid/content/Context;Landroid/view/View;Landroidx/compose/ui/platform/s5;Landroidx/compose/runtime/h0;I)Landroidx/compose/ui/o0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroidx/compose/runtime/s1;",
        "Landroidx/compose/runtime/r1;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nMediaQuery.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaQuery.android.kt\nandroidx/compose/ui/adaptive/MediaQuery_androidKt$obtainUiMediaScope$2$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,297:1\n68#2,5:298\n*S KotlinDebug\n*F\n+ 1 MediaQuery.android.kt\nandroidx/compose/ui/adaptive/MediaQuery_androidKt$obtainUiMediaScope$2$1\n*L\n157#1:298,5\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "Landroidx/compose/runtime/s1;",
        "Landroidx/compose/runtime/r1;",
        "d",
        "(Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nMediaQuery.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaQuery.android.kt\nandroidx/compose/ui/adaptive/MediaQuery_androidKt$obtainUiMediaScope$2$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,297:1\n68#2,5:298\n*S KotlinDebug\n*F\n+ 1 MediaQuery.android.kt\nandroidx/compose/ui/adaptive/MediaQuery_androidKt$obtainUiMediaScope$2$1\n*L\n157#1:298,5\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:Landroid/hardware/input/InputManager;

.field final synthetic c:Landroidx/compose/ui/adaptive/b;


# direct methods
.method constructor <init>(Landroid/hardware/input/InputManager;Landroidx/compose/ui/adaptive/b;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/adaptive/MediaQuery_androidKt$b;->b:Landroid/hardware/input/InputManager;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/adaptive/MediaQuery_androidKt$b;->c:Landroidx/compose/ui/adaptive/b;

    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 3

    .prologue
    .line 1
    new-instance p1, Landroidx/compose/ui/adaptive/MediaQuery_androidKt$b$b;

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/adaptive/MediaQuery_androidKt$b;->c:Landroidx/compose/ui/adaptive/b;

    .line 5
    iget-object v1, p0, Landroidx/compose/ui/adaptive/MediaQuery_androidKt$b;->b:Landroid/hardware/input/InputManager;

    .line 7
    invoke-direct {p1, v0, v1}, Landroidx/compose/ui/adaptive/MediaQuery_androidKt$b$b;-><init>(Landroidx/compose/ui/adaptive/b;Landroid/hardware/input/InputManager;)V

    .line 10
    new-instance v0, Landroid/os/Handler;

    .line 12
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    .line 15
    move-result-object v2

    .line 16
    invoke-direct {v0, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 19
    invoke-virtual {v1, p1, v0}, Landroid/hardware/input/InputManager;->registerInputDeviceListener(Landroid/hardware/input/InputManager$InputDeviceListener;Landroid/os/Handler;)V

    .line 22
    invoke-virtual {p1}, Landroidx/compose/ui/adaptive/MediaQuery_androidKt$b$b;->a()V

    .line 25
    iget-object v0, p0, Landroidx/compose/ui/adaptive/MediaQuery_androidKt$b;->b:Landroid/hardware/input/InputManager;

    .line 27
    new-instance v1, Landroidx/compose/ui/adaptive/MediaQuery_androidKt$b$a;

    .line 29
    invoke-direct {v1, v0, p1}, Landroidx/compose/ui/adaptive/MediaQuery_androidKt$b$a;-><init>(Landroid/hardware/input/InputManager;Landroidx/compose/ui/adaptive/MediaQuery_androidKt$b$b;)V

    .line 32
    return-object v1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/runtime/s1;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/ui/adaptive/MediaQuery_androidKt$b;->d(Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
