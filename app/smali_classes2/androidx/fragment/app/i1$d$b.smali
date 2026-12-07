.class public final enum Landroidx/fragment/app/i1$d$b;
.super Ljava/lang/Enum;
.source "SpecialEffectsController.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/i1$d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/fragment/app/i1$d$b$a;,
        Landroidx/fragment/app/i1$d$b$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Landroidx/fragment/app/i1$d$b;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\t\u0008\u0080\u0001\u0018\u0000 \u000b2\u0008\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000cB\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\u00082\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\t\u0010\nj\u0002\u0008\rj\u0002\u0008\u000ej\u0002\u0008\u000fj\u0002\u0008\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "Landroidx/fragment/app/i1$d$b;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "Landroid/view/View;",
        "view",
        "Landroid/view/ViewGroup;",
        "container",
        "",
        "b",
        "(Landroid/view/View;Landroid/view/ViewGroup;)V",
        "Companion",
        "a",
        "REMOVED",
        "VISIBLE",
        "GONE",
        "INVISIBLE",
        "fragment_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final synthetic $VALUES:[Landroidx/fragment/app/i1$d$b;

.field public static final Companion:Landroidx/fragment/app/i1$d$b$a;
    .annotation build Lqd/l;
    .end annotation
.end field

.field public static final enum GONE:Landroidx/fragment/app/i1$d$b;

.field public static final enum INVISIBLE:Landroidx/fragment/app/i1$d$b;

.field public static final enum REMOVED:Landroidx/fragment/app/i1$d$b;

.field public static final enum VISIBLE:Landroidx/fragment/app/i1$d$b;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .prologue
    .line 1
    new-instance v0, Landroidx/fragment/app/i1$d$b;

    .line 3
    const-string v1, "REMOVED"

    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 9
    sput-object v0, Landroidx/fragment/app/i1$d$b;->REMOVED:Landroidx/fragment/app/i1$d$b;

    .line 11
    new-instance v0, Landroidx/fragment/app/i1$d$b;

    .line 13
    const-string v1, "VISIBLE"

    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 19
    sput-object v0, Landroidx/fragment/app/i1$d$b;->VISIBLE:Landroidx/fragment/app/i1$d$b;

    .line 21
    new-instance v0, Landroidx/fragment/app/i1$d$b;

    .line 23
    const-string v1, "GONE"

    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 29
    sput-object v0, Landroidx/fragment/app/i1$d$b;->GONE:Landroidx/fragment/app/i1$d$b;

    .line 31
    new-instance v0, Landroidx/fragment/app/i1$d$b;

    .line 33
    const-string v1, "INVISIBLE"

    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 39
    sput-object v0, Landroidx/fragment/app/i1$d$b;->INVISIBLE:Landroidx/fragment/app/i1$d$b;

    .line 41
    invoke-static {}, Landroidx/fragment/app/i1$d$b;->a()[Landroidx/fragment/app/i1$d$b;

    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Landroidx/fragment/app/i1$d$b;->$VALUES:[Landroidx/fragment/app/i1$d$b;

    .line 47
    new-instance v0, Landroidx/fragment/app/i1$d$b$a;

    .line 49
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 52
    sput-object v0, Landroidx/fragment/app/i1$d$b;->Companion:Landroidx/fragment/app/i1$d$b$a;

    .line 54
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 4
    return-void
.end method

.method private static final synthetic a()[Landroidx/fragment/app/i1$d$b;
    .locals 4

    .prologue
    .line 1
    sget-object v0, Landroidx/fragment/app/i1$d$b;->REMOVED:Landroidx/fragment/app/i1$d$b;

    .line 3
    sget-object v1, Landroidx/fragment/app/i1$d$b;->VISIBLE:Landroidx/fragment/app/i1$d$b;

    .line 5
    sget-object v2, Landroidx/fragment/app/i1$d$b;->GONE:Landroidx/fragment/app/i1$d$b;

    .line 7
    sget-object v3, Landroidx/fragment/app/i1$d$b;->INVISIBLE:Landroidx/fragment/app/i1$d$b;

    .line 9
    filled-new-array {v0, v1, v2, v3}, [Landroidx/fragment/app/i1$d$b;

    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method public static final c(I)Landroidx/fragment/app/i1$d$b;
    .locals 1
    .annotation runtime Lkotlin/jvm/JvmStatic;
    .end annotation

    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    sget-object v0, Landroidx/fragment/app/i1$d$b;->Companion:Landroidx/fragment/app/i1$d$b$a;

    .line 3
    invoke-virtual {v0, p0}, Landroidx/fragment/app/i1$d$b$a;->b(I)Landroidx/fragment/app/i1$d$b;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)Landroidx/fragment/app/i1$d$b;
    .locals 1

    .prologue
    .line 1
    const-class v0, Landroidx/fragment/app/i1$d$b;

    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 6
    move-result-object p0

    .line 7
    check-cast p0, Landroidx/fragment/app/i1$d$b;

    .line 9
    return-object p0
.end method

.method public static values()[Landroidx/fragment/app/i1$d$b;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Landroidx/fragment/app/i1$d$b;->$VALUES:[Landroidx/fragment/app/i1$d$b;

    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [Landroidx/fragment/app/i1$d$b;

    .line 9
    return-object v0
.end method


# virtual methods
.method public final b(Landroid/view/View;Landroid/view/ViewGroup;)V
    .locals 4
    .param p1    # Landroid/view/View;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Landroid/view/ViewGroup;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "view"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "container"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    const/4 v0, 0x2

    .line 12
    invoke-static {v0}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 15
    sget-object v1, Landroidx/fragment/app/i1$d$b$b;->a:[I

    .line 17
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 20
    move-result v2

    .line 21
    aget v1, v1, v2

    .line 23
    const/4 v2, 0x1

    .line 24
    const/4 v3, 0x0

    .line 25
    if-eq v1, v2, :cond_9

    .line 27
    if-eq v1, v0, :cond_4

    .line 29
    const/4 p2, 0x3

    .line 30
    if-eq v1, p2, :cond_2

    .line 32
    const/4 p2, 0x4

    .line 33
    if-eq v1, p2, :cond_0

    .line 35
    goto :goto_0

    .line 36
    :cond_0
    invoke-static {v0}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 39
    move-result v0

    .line 40
    if-eqz v0, :cond_1

    .line 42
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 45
    :cond_1
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 48
    return-void

    .line 49
    :cond_2
    invoke-static {v0}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 52
    move-result p2

    .line 53
    if-eqz p2, :cond_3

    .line 55
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 58
    :cond_3
    const/16 p2, 0x8

    .line 60
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 63
    return-void

    .line 64
    :cond_4
    invoke-static {v0}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 67
    move-result v1

    .line 68
    if-eqz v1, :cond_5

    .line 70
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 73
    :cond_5
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 76
    move-result-object v1

    .line 77
    instance-of v2, v1, Landroid/view/ViewGroup;

    .line 79
    if-eqz v2, :cond_6

    .line 81
    move-object v3, v1

    .line 82
    check-cast v3, Landroid/view/ViewGroup;

    .line 84
    :cond_6
    if-nez v3, :cond_8

    .line 86
    invoke-static {v0}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 89
    move-result v0

    .line 90
    if-eqz v0, :cond_7

    .line 92
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 95
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 98
    :cond_7
    invoke-virtual {p2, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 101
    :cond_8
    const/4 p2, 0x0

    .line 102
    invoke-virtual {p1, p2}, Landroid/view/View;->setVisibility(I)V

    .line 105
    return-void

    .line 106
    :cond_9
    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    .line 109
    move-result-object p2

    .line 110
    instance-of v1, p2, Landroid/view/ViewGroup;

    .line 112
    if-eqz v1, :cond_a

    .line 114
    move-object v3, p2

    .line 115
    check-cast v3, Landroid/view/ViewGroup;

    .line 117
    :cond_a
    if-eqz v3, :cond_c

    .line 119
    invoke-static {v0}, Landroidx/fragment/app/FragmentManager;->b1(I)Z

    .line 122
    move-result p2

    .line 123
    if-eqz p2, :cond_b

    .line 125
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 128
    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 131
    :cond_b
    invoke-virtual {v3, p1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    .line 134
    :cond_c
    :goto_0
    return-void
.end method
