.class public final Lga/e0;
.super Ljava/lang/Object;
.source "KidSelectAllowUseBottomSheetDialogBinding.java"

# interfaces
.implements La4/b;


# instance fields
.field private final a:Landroidx/core/widget/NestedScrollView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final b:Landroid/widget/TextView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final c:Landroid/widget/TextView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final d:Landroid/widget/ImageView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final e:Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final f:Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final g:Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final h:Landroid/widget/RadioGroup;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final i:Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final j:Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final k:Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final l:Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final m:Landroid/widget/TextView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field


# direct methods
.method private constructor <init>(Landroidx/core/widget/NestedScrollView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/ImageView;Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;Landroid/widget/RadioGroup;Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;Landroid/widget/TextView;)V
    .locals 0
    .param p1    # Landroidx/core/widget/NestedScrollView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/widget/TextView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroid/widget/TextView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Landroid/widget/ImageView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p5    # Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p6    # Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p7    # Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p8    # Landroid/widget/RadioGroup;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p9    # Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p10    # Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p11    # Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p12    # Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p13    # Landroid/widget/TextView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0,
            0x0
        }
        names = {
            "rootView",
            "btnCancel",
            "btnOk",
            "ivMark",
            "optionAlways",
            "optionFifteenMin",
            "optionFiveMin",
            "optionGroup",
            "optionOneHour",
            "optionTenMin",
            "optionThirtyMin",
            "optionToday",
            "tvCountdownHint"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lga/e0;->a:Landroidx/core/widget/NestedScrollView;

    .line 6
    iput-object p2, p0, Lga/e0;->b:Landroid/widget/TextView;

    .line 8
    iput-object p3, p0, Lga/e0;->c:Landroid/widget/TextView;

    .line 10
    iput-object p4, p0, Lga/e0;->d:Landroid/widget/ImageView;

    .line 12
    iput-object p5, p0, Lga/e0;->e:Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;

    .line 14
    iput-object p6, p0, Lga/e0;->f:Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;

    .line 16
    iput-object p7, p0, Lga/e0;->g:Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;

    .line 18
    iput-object p8, p0, Lga/e0;->h:Landroid/widget/RadioGroup;

    .line 20
    iput-object p9, p0, Lga/e0;->i:Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;

    .line 22
    iput-object p10, p0, Lga/e0;->j:Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;

    .line 24
    iput-object p11, p0, Lga/e0;->k:Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;

    .line 26
    iput-object p12, p0, Lga/e0;->l:Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;

    .line 28
    iput-object p13, p0, Lga/e0;->m:Landroid/widget/TextView;

    .line 30
    return-void
.end method

.method public static a(Landroid/view/View;)Lga/e0;
    .locals 17
    .param p0    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "rootView"
        }
    .end annotation

    .prologue
    .line 1
    move-object/from16 v0, p0

    .line 3
    sget v1, Lcom/sand/airdroidkids/e1$k;->F2:I

    .line 5
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 8
    move-result-object v2

    .line 9
    move-object v5, v2

    .line 10
    check-cast v5, Landroid/widget/TextView;

    .line 12
    if-eqz v5, :cond_0

    .line 14
    sget v1, Lcom/sand/airdroidkids/e1$k;->G2:I

    .line 16
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 19
    move-result-object v2

    .line 20
    move-object v6, v2

    .line 21
    check-cast v6, Landroid/widget/TextView;

    .line 23
    if-eqz v6, :cond_0

    .line 25
    sget v1, Lcom/sand/airdroidkids/e1$k;->z9:I

    .line 27
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 30
    move-result-object v2

    .line 31
    move-object v7, v2

    .line 32
    check-cast v7, Landroid/widget/ImageView;

    .line 34
    if-eqz v7, :cond_0

    .line 36
    sget v1, Lcom/sand/airdroidkids/e1$k;->td:I

    .line 38
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 41
    move-result-object v2

    .line 42
    move-object v8, v2

    .line 43
    check-cast v8, Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;

    .line 45
    if-eqz v8, :cond_0

    .line 47
    sget v1, Lcom/sand/airdroidkids/e1$k;->vd:I

    .line 49
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 52
    move-result-object v2

    .line 53
    move-object v9, v2

    .line 54
    check-cast v9, Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;

    .line 56
    if-eqz v9, :cond_0

    .line 58
    sget v1, Lcom/sand/airdroidkids/e1$k;->xd:I

    .line 60
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 63
    move-result-object v2

    .line 64
    move-object v10, v2

    .line 65
    check-cast v10, Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;

    .line 67
    if-eqz v10, :cond_0

    .line 69
    sget v1, Lcom/sand/airdroidkids/e1$k;->yd:I

    .line 71
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 74
    move-result-object v2

    .line 75
    move-object v11, v2

    .line 76
    check-cast v11, Landroid/widget/RadioGroup;

    .line 78
    if-eqz v11, :cond_0

    .line 80
    sget v1, Lcom/sand/airdroidkids/e1$k;->zd:I

    .line 82
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 85
    move-result-object v2

    .line 86
    move-object v12, v2

    .line 87
    check-cast v12, Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;

    .line 89
    if-eqz v12, :cond_0

    .line 91
    sget v1, Lcom/sand/airdroidkids/e1$k;->Bd:I

    .line 93
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 96
    move-result-object v2

    .line 97
    move-object v13, v2

    .line 98
    check-cast v13, Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;

    .line 100
    if-eqz v13, :cond_0

    .line 102
    sget v1, Lcom/sand/airdroidkids/e1$k;->Cd:I

    .line 104
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 107
    move-result-object v2

    .line 108
    move-object v14, v2

    .line 109
    check-cast v14, Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;

    .line 111
    if-eqz v14, :cond_0

    .line 113
    sget v1, Lcom/sand/airdroidkids/e1$k;->Ed:I

    .line 115
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 118
    move-result-object v2

    .line 119
    move-object v15, v2

    .line 120
    check-cast v15, Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;

    .line 122
    if-eqz v15, :cond_0

    .line 124
    sget v1, Lcom/sand/airdroidkids/e1$k;->xl:I

    .line 126
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 129
    move-result-object v2

    .line 130
    move-object/from16 v16, v2

    .line 132
    check-cast v16, Landroid/widget/TextView;

    .line 134
    if-eqz v16, :cond_0

    .line 136
    new-instance v3, Lga/e0;

    .line 138
    move-object v4, v0

    .line 139
    check-cast v4, Landroidx/core/widget/NestedScrollView;

    .line 141
    invoke-direct/range {v3 .. v16}, Lga/e0;-><init>(Landroidx/core/widget/NestedScrollView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/ImageView;Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;Landroid/widget/RadioGroup;Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;Landroid/widget/TextView;)V

    .line 144
    return-object v3

    .line 145
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 148
    move-result-object v0

    .line 149
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 152
    move-result-object v0

    .line 153
    new-instance v1, Ljava/lang/NullPointerException;

    .line 155
    const-string v2, "Missing required view with ID: "

    .line 157
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 160
    move-result-object v0

    .line 161
    invoke-direct {v1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 164
    throw v1
.end method

.method public static c(Landroid/view/LayoutInflater;)Lga/e0;
    .locals 2
    .param p0    # Landroid/view/LayoutInflater;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0
        }
        names = {
            "inflater"
        }
    .end annotation

    .prologue
    .line 1
    const/4 v0, 0x0

    .line 2
    const/4 v1, 0x0

    .line 3
    invoke-static {p0, v0, v1}, Lga/e0;->d(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lga/e0;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static d(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lga/e0;
    .locals 2
    .param p0    # Landroid/view/LayoutInflater;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0,
            0x0
        }
        names = {
            "inflater",
            "parent",
            "attachToParent"
        }
    .end annotation

    .prologue
    .line 1
    sget v0, Lcom/sand/airdroidkids/e1$n;->R1:I

    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, p1, v1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;Z)Landroid/view/View;

    .line 7
    move-result-object p0

    .line 8
    if-eqz p2, :cond_0

    .line 10
    invoke-virtual {p1, p0}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    .line 13
    :cond_0
    invoke-static {p0}, Lga/e0;->a(Landroid/view/View;)Lga/e0;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method


# virtual methods
.method public b()Landroidx/core/widget/NestedScrollView;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lga/e0;->a:Landroidx/core/widget/NestedScrollView;

    .line 3
    return-object v0
.end method

.method public getRoot()Landroid/view/View;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lga/e0;->a:Landroidx/core/widget/NestedScrollView;

    .line 3
    return-object v0
.end method
