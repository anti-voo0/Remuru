.class final Landroidx/compose/ui/window/c$d;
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
    value = "SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$2$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,1140:1\n68#2,5:1141\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$2$1\n*L\n466#1:1141,5\n*E\n"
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
        "SMAP\nAndroidPopup.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$2$1\n+ 2 Effects.kt\nandroidx/compose/runtime/DisposableEffectScope\n*L\n1#1,1140:1\n68#2,5:1141\n*S KotlinDebug\n*F\n+ 1 AndroidPopup.android.kt\nandroidx/compose/ui/window/AndroidPopup_androidKt$Popup$2$1\n*L\n466#1:1141,5\n*E\n"
    }
.end annotation


# instance fields
.field final synthetic b:Landroidx/compose/ui/window/PopupLayout;

.field final synthetic c:Lkotlin/jvm/functions/Function0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic d:Landroidx/compose/ui/window/w;

.field final synthetic e:Ljava/lang/String;

.field final synthetic f:Landroidx/compose/ui/unit/x;


# direct methods
.method constructor <init>(Landroidx/compose/ui/window/PopupLayout;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/w;Ljava/lang/String;Landroidx/compose/ui/unit/x;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroidx/compose/ui/window/PopupLayout;",
            "Lkotlin/jvm/functions/Function0<",
            "Lkotlin/Unit;",
            ">;",
            "Landroidx/compose/ui/window/w;",
            "Ljava/lang/String;",
            "Landroidx/compose/ui/unit/x;",
            ")V"
        }
    .end annotation

    .prologue
    .line 1
    iput-object p1, p0, Landroidx/compose/ui/window/c$d;->b:Landroidx/compose/ui/window/PopupLayout;

    .line 3
    iput-object p2, p0, Landroidx/compose/ui/window/c$d;->c:Lkotlin/jvm/functions/Function0;

    .line 5
    iput-object p3, p0, Landroidx/compose/ui/window/c$d;->d:Landroidx/compose/ui/window/w;

    .line 7
    iput-object p4, p0, Landroidx/compose/ui/window/c$d;->e:Ljava/lang/String;

    .line 9
    iput-object p5, p0, Landroidx/compose/ui/window/c$d;->f:Landroidx/compose/ui/unit/x;

    .line 11
    const/4 p1, 0x1

    .line 12
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    .line 15
    return-void
.end method


# virtual methods
.method public final d(Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;
    .locals 4

    .prologue
    .line 1
    iget-object p1, p0, Landroidx/compose/ui/window/c$d;->b:Landroidx/compose/ui/window/PopupLayout;

    .line 3
    invoke-virtual {p1}, Landroidx/compose/ui/window/PopupLayout;->g0()V

    .line 6
    iget-object p1, p0, Landroidx/compose/ui/window/c$d;->b:Landroidx/compose/ui/window/PopupLayout;

    .line 8
    iget-object v0, p0, Landroidx/compose/ui/window/c$d;->c:Lkotlin/jvm/functions/Function0;

    .line 10
    iget-object v1, p0, Landroidx/compose/ui/window/c$d;->d:Landroidx/compose/ui/window/w;

    .line 12
    iget-object v2, p0, Landroidx/compose/ui/window/c$d;->e:Ljava/lang/String;

    .line 14
    iget-object v3, p0, Landroidx/compose/ui/window/c$d;->f:Landroidx/compose/ui/unit/x;

    .line 16
    invoke-virtual {p1, v0, v1, v2, v3}, Landroidx/compose/ui/window/PopupLayout;->i0(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/window/w;Ljava/lang/String;Landroidx/compose/ui/unit/x;)V

    .line 19
    iget-object p1, p0, Landroidx/compose/ui/window/c$d;->b:Landroidx/compose/ui/window/PopupLayout;

    .line 21
    new-instance v0, Landroidx/compose/ui/window/c$d$a;

    .line 23
    invoke-direct {v0, p1}, Landroidx/compose/ui/window/c$d$a;-><init>(Landroidx/compose/ui/window/PopupLayout;)V

    .line 26
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .prologue
    .line 1
    check-cast p1, Landroidx/compose/runtime/s1;

    .line 3
    invoke-virtual {p0, p1}, Landroidx/compose/ui/window/c$d;->d(Landroidx/compose/runtime/s1;)Landroidx/compose/runtime/r1;

    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
