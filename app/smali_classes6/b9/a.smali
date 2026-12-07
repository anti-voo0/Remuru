.class public final Lb9/a;
.super Ljava/lang/Object;
.source "ActivityAboutFeedbackBugItemBottomsheetBinding.java"

# interfaces
.implements La4/b;


# instance fields
.field private final a:Landroidx/constraintlayout/widget/ConstraintLayout;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final b:Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final c:Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final d:Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final e:Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final f:Landroid/widget/RadioGroup;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final g:Landroid/widget/TextView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final h:Landroid/widget/TextView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final i:Landroid/widget/TextView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field


# direct methods
.method private constructor <init>(Landroidx/constraintlayout/widget/ConstraintLayout;Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;Landroid/widget/RadioGroup;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;)V
    .locals 0
    .param p1    # Landroidx/constraintlayout/widget/ConstraintLayout;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p5    # Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p6    # Landroid/widget/RadioGroup;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p7    # Landroid/widget/TextView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p8    # Landroid/widget/TextView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p9    # Landroid/widget/TextView;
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
            0x0
        }
        names = {
            "rootView",
            "btFeedBackItemBinding",
            "btFeedBackItemBugReport",
            "btFeedBackItemOther",
            "btFeedBackItemSuggest",
            "optionGroup",
            "tvCancel",
            "tvFeedBackItemTitle",
            "tvOK"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lb9/a;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 6
    iput-object p2, p0, Lb9/a;->b:Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;

    .line 8
    iput-object p3, p0, Lb9/a;->c:Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;

    .line 10
    iput-object p4, p0, Lb9/a;->d:Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;

    .line 12
    iput-object p5, p0, Lb9/a;->e:Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;

    .line 14
    iput-object p6, p0, Lb9/a;->f:Landroid/widget/RadioGroup;

    .line 16
    iput-object p7, p0, Lb9/a;->g:Landroid/widget/TextView;

    .line 18
    iput-object p8, p0, Lb9/a;->h:Landroid/widget/TextView;

    .line 20
    iput-object p9, p0, Lb9/a;->i:Landroid/widget/TextView;

    .line 22
    return-void
.end method

.method public static a(Landroid/view/View;)Lb9/a;
    .locals 12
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
    sget v0, Lcom/sand/airdroidkid/common/f$j;->l2:I

    .line 3
    invoke-static {p0, v0}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 6
    move-result-object v1

    .line 7
    move-object v4, v1

    .line 8
    check-cast v4, Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;

    .line 10
    if-eqz v4, :cond_0

    .line 12
    sget v0, Lcom/sand/airdroidkid/common/f$j;->m2:I

    .line 14
    invoke-static {p0, v0}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 17
    move-result-object v1

    .line 18
    move-object v5, v1

    .line 19
    check-cast v5, Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;

    .line 21
    if-eqz v5, :cond_0

    .line 23
    sget v0, Lcom/sand/airdroidkid/common/f$j;->p2:I

    .line 25
    invoke-static {p0, v0}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 28
    move-result-object v1

    .line 29
    move-object v6, v1

    .line 30
    check-cast v6, Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;

    .line 32
    if-eqz v6, :cond_0

    .line 34
    sget v0, Lcom/sand/airdroidkid/common/f$j;->q2:I

    .line 36
    invoke-static {p0, v0}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 39
    move-result-object v1

    .line 40
    move-object v7, v1

    .line 41
    check-cast v7, Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;

    .line 43
    if-eqz v7, :cond_0

    .line 45
    sget v0, Lcom/sand/airdroidkid/common/f$j;->Bb:I

    .line 47
    invoke-static {p0, v0}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 50
    move-result-object v1

    .line 51
    move-object v8, v1

    .line 52
    check-cast v8, Landroid/widget/RadioGroup;

    .line 54
    if-eqz v8, :cond_0

    .line 56
    sget v0, Lcom/sand/airdroidkid/common/f$j;->Th:I

    .line 58
    invoke-static {p0, v0}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 61
    move-result-object v1

    .line 62
    move-object v9, v1

    .line 63
    check-cast v9, Landroid/widget/TextView;

    .line 65
    if-eqz v9, :cond_0

    .line 67
    sget v0, Lcom/sand/airdroidkid/common/f$j;->ei:I

    .line 69
    invoke-static {p0, v0}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 72
    move-result-object v1

    .line 73
    move-object v10, v1

    .line 74
    check-cast v10, Landroid/widget/TextView;

    .line 76
    if-eqz v10, :cond_0

    .line 78
    sget v0, Lcom/sand/airdroidkid/common/f$j;->xi:I

    .line 80
    invoke-static {p0, v0}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 83
    move-result-object v1

    .line 84
    move-object v11, v1

    .line 85
    check-cast v11, Landroid/widget/TextView;

    .line 87
    if-eqz v11, :cond_0

    .line 89
    new-instance v2, Lb9/a;

    .line 91
    move-object v3, p0

    .line 92
    check-cast v3, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 94
    invoke-direct/range {v2 .. v11}, Lb9/a;-><init>(Landroidx/constraintlayout/widget/ConstraintLayout;Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;Lcom/sand/airdroidkid/common/ui/custom/BottomSheetDialogOptionRadioButton;Landroid/widget/RadioGroup;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;)V

    .line 97
    return-object v2

    .line 98
    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 101
    move-result-object p0

    .line 102
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 105
    move-result-object p0

    .line 106
    new-instance v0, Ljava/lang/NullPointerException;

    .line 108
    const-string v1, "Missing required view with ID: "

    .line 110
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 113
    move-result-object p0

    .line 114
    invoke-direct {v0, p0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 117
    throw v0
.end method

.method public static c(Landroid/view/LayoutInflater;)Lb9/a;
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
    invoke-static {p0, v0, v1}, Lb9/a;->d(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lb9/a;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static d(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lb9/a;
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
    sget v0, Lcom/sand/airdroidkid/common/f$m;->E:I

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
    invoke-static {p0}, Lb9/a;->a(Landroid/view/View;)Lb9/a;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method


# virtual methods
.method public b()Landroidx/constraintlayout/widget/ConstraintLayout;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lb9/a;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 3
    return-object v0
.end method

.method public getRoot()Landroid/view/View;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lb9/a;->a:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 3
    return-object v0
.end method
