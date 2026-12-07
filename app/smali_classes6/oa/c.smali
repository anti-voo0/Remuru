.class public final Loa/c;
.super Ljava/lang/Object;
.source "AccessibilityEventFilterProvider.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010$\n\u0002\u0008\u0006\u0008\u0007\u0018\u00002\u00020\u0001B\u0011\u0008\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u0017\u0010\t\u001a\u0004\u0018\u00010\u00082\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u000cR\'\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00080\r8BX\u0082\u0084\u0002\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0013"
    }
    d2 = {
        "Loa/c;",
        "",
        "Loa/f;",
        "characterAIAccessibilityEventFilter",
        "<init>",
        "(Loa/f;)V",
        "",
        "packageName",
        "Loa/a;",
        "d",
        "(Ljava/lang/String;)Loa/a;",
        "a",
        "Loa/f;",
        "",
        "b",
        "Lkotlin/Lazy;",
        "c",
        "()Ljava/util/Map;",
        "filtersMap",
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

.annotation runtime Lwb/f;
.end annotation


# static fields
.field public static final c:I = 0x8


# instance fields
.field private final a:Loa/f;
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

.method public constructor <init>(Loa/f;)V
    .locals 1
    .param p1    # Loa/f;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation runtime Lwb/a;
    .end annotation

    .prologue
    .line 1
    const-string v0, "characterAIAccessibilityEventFilter"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    iput-object p1, p0, Loa/c;->a:Loa/f;

    .line 11
    new-instance p1, Loa/b;

    .line 13
    invoke-direct {p1, p0}, Loa/b;-><init>(Loa/c;)V

    .line 16
    invoke-static {p1}, Lkotlin/LazyKt;->c(Lkotlin/jvm/functions/Function0;)Lkotlin/Lazy;

    .line 19
    move-result-object p1

    .line 20
    iput-object p1, p0, Loa/c;->b:Lkotlin/Lazy;

    .line 22
    return-void
.end method

.method public static synthetic a(Loa/c;)Ljava/util/Map;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0}, Loa/c;->b(Loa/c;)Ljava/util/Map;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final b(Loa/c;)Ljava/util/Map;
    .locals 2

    .prologue
    .line 1
    sget-object v0, Lcom/sand/airdroidkids/detect/model/g;->CHARACTER_AI:Lcom/sand/airdroidkids/detect/model/g;

    .line 3
    invoke-virtual {v0}, Lcom/sand/airdroidkids/detect/model/g;->d()Ljava/lang/String;

    .line 6
    move-result-object v0

    .line 7
    iget-object p0, p0, Loa/c;->a:Loa/f;

    .line 9
    new-instance v1, Lkotlin/Pair;

    .line 11
    invoke-direct {v1, v0, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    .line 14
    invoke-static {v1}, Lkotlin/collections/MapsKt;->k(Lkotlin/Pair;)Ljava/util/Map;

    .line 17
    move-result-object p0

    .line 18
    return-object p0
.end method

.method private final c()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Loa/a;",
            ">;"
        }
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Loa/c;->b:Lkotlin/Lazy;

    .line 3
    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Ljava/util/Map;

    .line 9
    return-object v0
.end method


# virtual methods
.method public final d(Ljava/lang/String;)Loa/a;
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .annotation build Lqd/m;
    .end annotation

    .prologue
    .line 1
    const-string v0, "packageName"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0}, Loa/c;->c()Ljava/util/Map;

    .line 9
    move-result-object v0

    .line 10
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    move-result-object p1

    .line 14
    check-cast p1, Loa/a;

    .line 16
    return-object p1
.end method
