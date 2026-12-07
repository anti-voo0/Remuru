.class public final Lra/e;
.super Landroidx/recyclerview/widget/RecyclerView$e0;
.source "KidPermissionSkipViewHolder.kt"


# annotations
.annotation build Landroidx/compose/runtime/internal/y0;
    parameters = 0x0
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lra/e$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0008\u001a\u00020\u0006H\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u0010\u001a\u0004\u0008\u0011\u0010\u0012\u00a8\u0006\u0013"
    }
    d2 = {
        "Lra/e;",
        "Landroidx/recyclerview/widget/RecyclerView$e0;",
        "Lga/a0;",
        "vb",
        "<init>",
        "(Lga/a0;)V",
        "",
        "titleRes",
        "iconRes",
        "",
        "c",
        "(II)V",
        "Lcom/sand/airdroidkids/components/permission/n;",
        "type",
        "a",
        "(Lcom/sand/airdroidkids/components/permission/n;)V",
        "Lga/a0;",
        "b",
        "()Lga/a0;",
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
.field public static final b:I = 0x8


# instance fields
.field private final a:Lga/a0;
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

.method public constructor <init>(Lga/a0;)V
    .locals 1
    .param p1    # Lga/a0;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "vb"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Lga/a0;->b()Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 9
    move-result-object v0

    .line 10
    invoke-direct {p0, v0}, Landroidx/recyclerview/widget/RecyclerView$e0;-><init>(Landroid/view/View;)V

    .line 13
    iput-object p1, p0, Lra/e;->a:Lga/a0;

    .line 15
    return-void
.end method

.method private final c(II)V
    .locals 2

    .prologue
    .line 1
    iget-object v0, p0, Lra/e;->a:Lga/a0;

    .line 3
    iget-object v1, v0, Lga/a0;->c:Landroid/widget/TextView;

    .line 5
    invoke-virtual {v0}, Lga/a0;->b()Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 8
    move-result-object v0

    .line 9
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {v0, p1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    .line 16
    move-result-object p1

    .line 17
    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 20
    iget-object p1, p0, Lra/e;->a:Lga/a0;

    .line 22
    iget-object p1, p1, Lga/a0;->b:Landroid/widget/ImageView;

    .line 24
    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setImageResource(I)V

    .line 27
    return-void
.end method


# virtual methods
.method public final a(Lcom/sand/airdroidkids/components/permission/n;)V
    .locals 1
    .param p1    # Lcom/sand/airdroidkids/components/permission/n;
        .annotation build Lqd/l;
        .end annotation
    .end param

    .prologue
    .line 1
    const-string v0, "type"

    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    sget-object v0, Lra/e$a;->a:[I

    .line 8
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 11
    move-result p1

    .line 12
    aget p1, v0, p1

    .line 14
    packed-switch p1, :pswitch_data_0

    .line 17
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    .line 19
    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    .line 22
    throw p1

    .line 23
    :pswitch_0
    sget p1, Lcom/sand/airdroidkids/e1$r;->C3:I

    .line 25
    sget v0, Lcom/sand/airdroidkids/e1$h;->m2:I

    .line 27
    invoke-direct {p0, p1, v0}, Lra/e;->c(II)V

    .line 30
    return-void

    .line 31
    :pswitch_1
    sget p1, Lcom/sand/airdroidkids/e1$r;->G2:I

    .line 33
    sget v0, Lcom/sand/airdroidkids/e1$h;->pa:I

    .line 35
    invoke-direct {p0, p1, v0}, Lra/e;->c(II)V

    .line 38
    return-void

    .line 39
    :pswitch_2
    sget p1, Lcom/sand/airdroidkids/e1$r;->L1:I

    .line 41
    sget v0, Lcom/sand/airdroidkids/e1$h;->ma:I

    .line 43
    invoke-direct {p0, p1, v0}, Lra/e;->c(II)V

    .line 46
    return-void

    .line 47
    :pswitch_3
    sget p1, Lcom/sand/airdroidkids/e1$r;->v2:I

    .line 49
    sget v0, Lcom/sand/airdroidkids/e1$h;->n3:I

    .line 51
    invoke-direct {p0, p1, v0}, Lra/e;->c(II)V

    .line 54
    return-void

    .line 55
    :pswitch_4
    sget p1, Lcom/sand/airdroidkids/e1$r;->Xf:I

    .line 57
    sget v0, Lcom/sand/airdroidkids/e1$h;->D1:I

    .line 59
    invoke-direct {p0, p1, v0}, Lra/e;->c(II)V

    .line 62
    return-void

    .line 63
    :pswitch_5
    sget p1, Lcom/sand/airdroidkids/e1$r;->Zf:I

    .line 65
    sget v0, Lcom/sand/airdroidkids/e1$h;->jg:I

    .line 67
    invoke-direct {p0, p1, v0}, Lra/e;->c(II)V

    .line 70
    return-void

    .line 71
    :pswitch_6
    sget p1, Lcom/sand/airdroidkids/e1$r;->bg:I

    .line 73
    sget v0, Lcom/sand/airdroidkids/e1$h;->ke:I

    .line 75
    invoke-direct {p0, p1, v0}, Lra/e;->c(II)V

    .line 78
    return-void

    .line 79
    :pswitch_7
    sget p1, Lcom/sand/airdroidkids/e1$r;->hg:I

    .line 81
    sget v0, Lcom/sand/airdroidkids/e1$h;->Eg:I

    .line 83
    invoke-direct {p0, p1, v0}, Lra/e;->c(II)V

    .line 86
    return-void

    .line 87
    :pswitch_8
    sget p1, Lcom/sand/airdroidkids/e1$r;->jf:I

    .line 89
    sget v0, Lcom/sand/airdroidkids/e1$h;->Sg:I

    .line 91
    invoke-direct {p0, p1, v0}, Lra/e;->c(II)V

    .line 94
    return-void

    .line 95
    :pswitch_9
    sget p1, Lcom/sand/airdroidkids/e1$r;->qg:I

    .line 97
    sget v0, Lcom/sand/airdroidkids/e1$h;->Eg:I

    .line 99
    invoke-direct {p0, p1, v0}, Lra/e;->c(II)V

    .line 102
    return-void

    .line 103
    :pswitch_a
    sget p1, Lcom/sand/airdroidkids/e1$r;->cf:I

    .line 105
    sget v0, Lcom/sand/airdroidkids/e1$h;->J2:I

    .line 107
    invoke-direct {p0, p1, v0}, Lra/e;->c(II)V

    .line 110
    return-void

    .line 111
    :pswitch_b
    sget p1, Lcom/sand/airdroidkids/e1$r;->tf:I

    .line 113
    sget v0, Lcom/sand/airdroidkids/e1$h;->Hg:I

    .line 115
    invoke-direct {p0, p1, v0}, Lra/e;->c(II)V

    .line 118
    return-void

    .line 119
    :pswitch_c
    sget p1, Lcom/sand/airdroidkids/e1$r;->hd:I

    .line 121
    sget v0, Lcom/sand/airdroidkids/e1$h;->Be:I

    .line 123
    invoke-direct {p0, p1, v0}, Lra/e;->c(II)V

    .line 126
    return-void

    .line 14
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final b()Lga/a0;
    .locals 1
    .annotation build Lqd/l;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lra/e;->a:Lga/a0;

    .line 3
    return-object v0
.end method
