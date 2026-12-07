.class public final Loa/f;
.super Ljava/lang/Object;
.source "CharacterAIAccessibilityEventFilter.kt"

# interfaces
.implements Loa/a;


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0007\u0018\u00002\u00020\u0001B\u0011\u0008\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\t\u0010\u000b\u001a\u0004\u0008\u000c\u0010\rR\u001b\u0010\u0013\u001a\u00020\u000e8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u000f\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0014"
    }
    d2 = {
        "Loa/f;",
        "Loa/a;",
        "Lcom/sand/airdroidkid/common/configs/log/e;",
        "log4jUtils",
        "<init>",
        "(Lcom/sand/airdroidkid/common/configs/log/e;)V",
        "Landroid/view/accessibility/AccessibilityEvent;",
        "event",
        "",
        "a",
        "(Landroid/view/accessibility/AccessibilityEvent;)Z",
        "Lcom/sand/airdroidkid/common/configs/log/e;",
        "c",
        "()Lcom/sand/airdroidkid/common/configs/log/e;",
        "Lorg/apache/log4j/Logger;",
        "b",
        "Lkotlin/Lazy;",
        "d",
        "()Lorg/apache/log4j/Logger;",
        "logger",
        "AirDroid_Kids_1.8.7.0_intlRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final c:I = 0x8


# instance fields
.field private final a:Lcom/sand/airdroidkid/common/configs/log/e;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lkotlin/Lazy;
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

.method public constructor <init>(Lcom/sand/airdroidkid/common/configs/log/e;)V
    .locals 1
    .param p1    # Lcom/sand/airdroidkid/common/configs/log/e;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lwb/a;
    .end annotation

    .prologue
    .line 1
    const-string v0, "log4jUtils"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Loa/f;->a:Lcom/sand/airdroidkid/common/configs/log/e;

    .line 11
    new-instance p1, Loa/e;

    .line 13
    invoke-direct {p1, p0}, Loa/e;-><init>(Loa/f;)V

    .line 16
    invoke-static {p1}, Lkotlin/LazyKt;->c(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Loa/f;->b:Lkotlin/Lazy;

    .line 22
    return-void
.end method

.method public static synthetic b(Loa/f;)Lorg/apache/log4j/Logger;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Loa/f;->e(Loa/f;)Lorg/apache/log4j/Logger;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private final d()Lorg/apache/log4j/Logger;
    .locals 1

    .prologue
    .line 1
    iget-object v0, p0, Loa/f;->b:Lkotlin/Lazy;

    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lorg/apache/log4j/Logger;

    .line 9
    return-object v0
.end method

.method private static final e(Loa/f;)Lorg/apache/log4j/Logger;
    .locals 1

    .prologue
    .line 1
    iget-object p0, p0, Loa/f;->a:Lcom/sand/airdroidkid/common/configs/log/e;

    .line 3
    const-string v0, "CharacterAIAccessibilityEventFilter"

    .line 5
    invoke-virtual {p0, v0}, Lcom/sand/airdroidkid/common/configs/log/e;->c(Ljava/lang/String;)Lorg/apache/log4j/Logger;

    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method


# virtual methods
.method public a(Landroid/view/accessibility/AccessibilityEvent;)Z
    .locals 4
    .param p1    # Landroid/view/accessibility/AccessibilityEvent;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "event"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityEvent;->getEventType()I

    .line 9
    move-result v0

    .line 10
    const/16 v1, 0x800

    .line 12
    const/4 v2, 0x0

    .line 13
    if-ne v0, v1, :cond_3

    .line 15
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityRecord;->getClassName()Ljava/lang/CharSequence;

    .line 18
    move-result-object v0

    .line 19
    const/4 v1, 0x0

    .line 20
    if-eqz v0, :cond_0

    .line 22
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 25
    move-result-object v0

    .line 26
    goto :goto_0

    .line 27
    :cond_0
    move-object v0, v1

    .line 28
    :goto_0
    const-string v3, "android.view.ViewGroup"

    .line 30
    invoke-static {v0, v3}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    move-result v0

    .line 34
    if-eqz v0, :cond_3

    .line 36
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityEvent;->getContentChangeTypes()I

    .line 39
    move-result v0

    .line 40
    const/4 v3, 0x1

    .line 41
    if-eq v0, v3, :cond_1

    .line 43
    goto :goto_3

    .line 44
    :cond_1
    :try_start_0
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityRecord;->getSource()Landroid/view/accessibility/AccessibilityNodeInfo;

    .line 47
    move-result-object p1

    .line 48
    if-eqz p1, :cond_2

    .line 50
    invoke-virtual {p1}, Landroid/view/accessibility/AccessibilityNodeInfo;->getViewIdResourceName()Ljava/lang/String;

    .line 53
    move-result-object v1

    .line 54
    goto :goto_1

    .line 55
    :catch_0
    move-exception p1

    .line 56
    goto :goto_2

    .line 57
    :cond_2
    :goto_1
    const-string p1, "__CAROUSEL_ITEM_1__"

    .line 59
    invoke-static {v1, p1}, Lkotlin/jvm/internal/Intrinsics;->g(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 62
    move-result p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 63
    return p1

    .line 64
    :goto_2
    invoke-direct {p0}, Loa/f;->d()Lorg/apache/log4j/Logger;

    .line 67
    move-result-object v0

    .line 68
    invoke-static {p1}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 71
    move-result-object p1

    .line 72
    const-string v1, "shouldFilter error : "

    .line 74
    invoke-static {v1, p1, v0}, Lcom/sand/airdroid/d;->a(Ljava/lang/String;Ljava/lang/String;Lorg/apache/log4j/Logger;)V

    .line 77
    :cond_3
    :goto_3
    return v2
.end method

.method public final c()Lcom/sand/airdroidkid/common/configs/log/e;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Loa/f;->a:Lcom/sand/airdroidkid/common/configs/log/e;

    .line 3
    return-object v0
.end method
