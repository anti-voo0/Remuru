.class public final Lra/d;
.super Landroidx/recyclerview/widget/RecyclerView$e0;
.source "KeepAlivePermissionViewHolder.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lra/d$a;
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nKeepAlivePermissionViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeepAlivePermissionViewHolder.kt\ncom/sand/airdroidkids/ui/viewholder/KeepAlivePermissionViewHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,36:1\n257#2,2:37\n257#2,2:39\n257#2,2:41\n257#2,2:43\n*S KotlinDebug\n*F\n+ 1 KeepAlivePermissionViewHolder.kt\ncom/sand/airdroidkids/ui/viewholder/KeepAlivePermissionViewHolder\n*L\n16#1:37,2\n18#1:39,2\n19#1:41,2\n20#1:43,2\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\n\u0008\u0007\u0018\u00002\u00020\u0001:\u0001\u000eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\r\u0010\u000cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0012\u0010\u0013\u00a8\u0006\u0014"
    }
    d2 = {
        "Lra/d;",
        "Landroidx/recyclerview/widget/RecyclerView$e0;",
        "Lb9/w;",
        "vb",
        "Lra/d$a;",
        "onClickPermissionListener",
        "<init>",
        "(Lb9/w;Lra/d$a;)V",
        "Lcom/sand/airdroidkids/components/permission/d;",
        "permissionData",
        "",
        "f",
        "(Lcom/sand/airdroidkids/components/permission/d;)V",
        "d",
        "a",
        "Lb9/w;",
        "e",
        "()Lb9/w;",
        "b",
        "Lra/d$a;",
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

.annotation build Lkotlin/jvm/internal/SourceDebugExtension;
    value = {
        "SMAP\nKeepAlivePermissionViewHolder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 KeepAlivePermissionViewHolder.kt\ncom/sand/airdroidkids/ui/viewholder/KeepAlivePermissionViewHolder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,36:1\n257#2,2:37\n257#2,2:39\n257#2,2:41\n257#2,2:43\n*S KotlinDebug\n*F\n+ 1 KeepAlivePermissionViewHolder.kt\ncom/sand/airdroidkids/ui/viewholder/KeepAlivePermissionViewHolder\n*L\n16#1:37,2\n18#1:39,2\n19#1:41,2\n20#1:43,2\n*E\n"
    }
.end annotation


# static fields
.field public static final c:I = 0x8


# instance fields
.field private final a:Lb9/w;
    .annotation build Lqd/l;
    .end annotation
.end field

.field private final b:Lra/d$a;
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

.method public constructor <init>(Lb9/w;Lra/d$a;)V
    .locals 1
    .param p1    # Lb9/w;
        .annotation build Lqd/l;
        .end annotation
    .end param
    .param p2    # Lra/d$a;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "vb"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    const-string v0, "onClickPermissionListener"

    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p1}, Lb9/w;->b()Landroid/widget/LinearLayout;

    .line 14
    move-result-object v0

    .line 15
    invoke-direct {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$e0;-><init>(Landroid/view/View;)V

    .line 18
    iput-object p1, p0, Lra/d;->a:Lb9/w;

    .line 20
    iput-object p2, p0, Lra/d;->b:Lra/d$a;

    .line 22
    return-void
.end method

.method public static synthetic a(Lra/d;Lcom/sand/airdroidkids/components/permission/d;Landroid/view/View;)V
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1, p2}, Lra/d;->g(Lra/d;Lcom/sand/airdroidkids/components/permission/d;Landroid/view/View;)V

    .line 4
    return-void
.end method

.method public static synthetic b(Lra/d;Lcom/sand/airdroidkids/components/permission/d;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    invoke-static {p0, p1}, Lra/d;->h(Lra/d;Lcom/sand/airdroidkids/components/permission/d;)Lkotlin/Unit;

    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public static c()Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object v0
.end method

.method private final f(Lcom/sand/airdroidkids/components/permission/d;)V
    .locals 7

    .prologue
    .line 1
    iget-object v0, p0, Lra/d;->a:Lb9/w;

    .line 3
    iget-object v0, v0, Lb9/w;->n:Landroid/widget/TextView;

    .line 5
    new-instance v1, Lra/a;

    .line 7
    invoke-direct {v1, p0, p1}, Lra/a;-><init>(Lra/d;Lcom/sand/airdroidkids/components/permission/d;)V

    .line 10
    invoke-virtual {v0, v1}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    .line 13
    iget-object v0, p0, Lra/d;->a:Lb9/w;

    .line 15
    iget-object v1, v0, Lb9/w;->m:Landroid/widget/ToggleButton;

    .line 17
    const-string v0, "toggle"

    .line 19
    invoke-static {v1, v0}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    new-instance v2, Lra/b;

    .line 24
    invoke-direct {v2, p0, p1}, Lra/b;-><init>(Lra/d;Lcom/sand/airdroidkids/components/permission/d;)V

    .line 27
    new-instance v3, Lra/c;

    .line 29
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    .line 32
    const/4 v5, 0x4

    .line 33
    const/4 v6, 0x0

    .line 34
    const/4 v4, 0x0

    .line 35
    invoke-static/range {v1 .. v6}, Lcom/sand/airdroidkid/common/ui/q;->b(Landroid/widget/ToggleButton;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;IILjava/lang/Object;)V

    .line 38
    return-void
.end method

.method private static final g(Lra/d;Lcom/sand/airdroidkids/components/permission/d;Landroid/view/View;)V
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lra/d;->b:Lra/d$a;

    .line 3
    invoke-virtual {p1}, Lcom/sand/airdroidkids/components/permission/d;->f()I

    .line 6
    move-result p1

    .line 7
    invoke-interface {p0, p1}, Lra/d$a;->a(I)V

    .line 10
    return-void
.end method

.method private static final h(Lra/d;Lcom/sand/airdroidkids/components/permission/d;)Lkotlin/Unit;
    .locals 0

    .prologue
    .line 1
    iget-object p0, p0, Lra/d;->b:Lra/d$a;

    .line 3
    invoke-virtual {p1}, Lcom/sand/airdroidkids/components/permission/d;->f()I

    .line 6
    move-result p1

    .line 7
    invoke-interface {p0, p1}, Lra/d$a;->a(I)V

    .line 10
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 12
    return-object p0
.end method

.method private static final i()Lkotlin/Unit;
    .locals 1

    .prologue
    .line 1
    sget-object v0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 3
    return-object v0
.end method


# virtual methods
.method public final d(Lcom/sand/airdroidkids/components/permission/d;)V
    .locals 5
    .param p1    # Lcom/sand/airdroidkids/components/permission/d;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "permissionData"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lra/d;->a:Lb9/w;

    .line 8
    iget-object v1, v0, Lb9/w;->l:Landroid/widget/TextView;

    .line 10
    invoke-virtual {v0}, Lb9/w;->b()Landroid/widget/LinearLayout;

    .line 13
    move-result-object v0

    .line 14
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 17
    move-result-object v0

    .line 18
    invoke-virtual {p1}, Lcom/sand/airdroidkids/components/permission/d;->f()I

    .line 21
    move-result v2

    .line 22
    invoke-virtual {v0, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 25
    move-result-object v0

    .line 26
    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 29
    iget-object v0, p0, Lra/d;->a:Lb9/w;

    .line 31
    iget-object v0, v0, Lb9/w;->m:Landroid/widget/ToggleButton;

    .line 33
    const-string v1, "toggle"

    .line 35
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 38
    invoke-virtual {p1}, Lcom/sand/airdroidkids/components/permission/d;->h()Z

    .line 41
    move-result v1

    .line 42
    const/4 v2, 0x1

    .line 43
    const/4 v3, 0x0

    .line 44
    if-eqz v1, :cond_0

    .line 46
    invoke-virtual {p1}, Lcom/sand/airdroidkids/components/permission/d;->g()Z

    .line 49
    move-result v1

    .line 50
    if-nez v1, :cond_0

    .line 52
    move v1, v2

    .line 53
    goto :goto_0

    .line 54
    :cond_0
    move v1, v3

    .line 55
    :goto_0
    const/16 v4, 0x8

    .line 57
    if-eqz v1, :cond_1

    .line 59
    move v1, v3

    .line 60
    goto :goto_1

    .line 61
    :cond_1
    move v1, v4

    .line 62
    :goto_1
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 65
    iget-object v0, p0, Lra/d;->a:Lb9/w;

    .line 67
    iget-object v0, v0, Lb9/w;->f:Landroid/widget/ImageView;

    .line 69
    const-string v1, "ivPass"

    .line 71
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 74
    invoke-virtual {p1}, Lcom/sand/airdroidkids/components/permission/d;->h()Z

    .line 77
    move-result v1

    .line 78
    if-eqz v1, :cond_2

    .line 80
    invoke-virtual {p1}, Lcom/sand/airdroidkids/components/permission/d;->g()Z

    .line 83
    move-result v1

    .line 84
    if-eqz v1, :cond_2

    .line 86
    goto :goto_2

    .line 87
    :cond_2
    move v2, v3

    .line 88
    :goto_2
    if-eqz v2, :cond_3

    .line 90
    move v1, v3

    .line 91
    goto :goto_3

    .line 92
    :cond_3
    move v1, v4

    .line 93
    :goto_3
    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    .line 96
    iget-object v0, p0, Lra/d;->a:Lb9/w;

    .line 98
    iget-object v0, v0, Lb9/w;->n:Landroid/widget/TextView;

    .line 100
    const-string v1, "tvGoSetting"

    .line 102
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 105
    invoke-virtual {p1}, Lcom/sand/airdroidkids/components/permission/d;->h()Z

    .line 108
    move-result v1

    .line 109
    if-nez v1, :cond_4

    .line 111
    goto :goto_4

    .line 112
    :cond_4
    move v3, v4

    .line 113
    :goto_4
    invoke-virtual {v0, v3}, Landroid/view/View;->setVisibility(I)V

    .line 116
    iget-object v0, p0, Lra/d;->a:Lb9/w;

    .line 118
    iget-object v0, v0, Lb9/w;->k:Landroid/widget/TextView;

    .line 120
    const-string v1, "summary"

    .line 122
    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->o(Ljava/lang/Object;Ljava/lang/String;)V

    .line 125
    invoke-virtual {v0, v4}, Landroid/view/View;->setVisibility(I)V

    .line 128
    invoke-direct {p0, p1}, Lra/d;->f(Lcom/sand/airdroidkids/components/permission/d;)V

    .line 131
    return-void
.end method

.method public final e()Lb9/w;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lra/d;->a:Lb9/w;

    .line 3
    return-object v0
.end method
