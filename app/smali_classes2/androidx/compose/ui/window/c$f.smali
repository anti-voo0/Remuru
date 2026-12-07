.class final Landroidx/compose/ui/window/c$f;
.super Lkotlin/jvm/internal/Lambda;
.source "AndroidPopup.android.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/compose/ui/window/c;->a(Landroidx/compose/ui/window/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/w;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/h0;II)V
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
    value = "SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$4$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,1140:1\n68#2,5:1141\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$4$1\n*L\n485#1:1141,5\n*E\n"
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
        "SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$4$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,1140:1\n68#2,5:1141\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$4$1\n*L\n485#1:1141,5\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/window/PopupLayout;

.field final synthetic c:Landroidx/compose/ui/window/v;


# direct methods
.method constructor <init>(Landroidx/compose/ui/window/PopupLayout;Landroidx/compose/ui/window/v;)V
    .locals 0

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/window/c$f;->b:Landroidx/compose/ui/window/PopupLayout;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/window/c$f;->c:Landroidx/compose/ui/window/v;

    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 9
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 1

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/ui/window/c$f;->b:Landroidx/compose/ui/window/PopupLayout;

    .line 3
    iget-object v0, p0, Landroidx/compose/ui/window/c$f;->c:Landroidx/compose/ui/window/v;

    .line 5
    invoke-virtual {p1, v0}, Landroidx/compose/ui/window/PopupLayout;->e0(Landroidx/compose/ui/window/v;)V

    .line 8
    iget-object p1, p0, Landroidx/compose/ui/window/c$f;->b:Landroidx/compose/ui/window/PopupLayout;

    .line 10
    invoke-virtual {p1}, Landroidx/compose/ui/window/PopupLayout;->m0()V

    .line 13
    new-instance p1, Landroidx/compose/ui/window/c$f$a;

    .line 15
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 18
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/runtime/s1;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/ui/window/c$f;->d(Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
