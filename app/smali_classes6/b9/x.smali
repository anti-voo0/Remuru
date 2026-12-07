.class public final Lb9/x;
.super Ljava/lang/Object;
.source "AdUpdateBinding.java"

# interfaces
.implements La4/b;


# instance fields
.field private final a:Landroidx/cardview/widget/CardView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final b:Landroid/widget/Button;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final c:Landroid/widget/Button;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final d:Landroid/widget/ImageView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final e:Landroidx/constraintlayout/widget/ConstraintLayout;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final f:Landroid/widget/ScrollView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final g:Landroid/widget/ProgressBar;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final h:Landroidx/cardview/widget/CardView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final i:Landroid/widget/TextView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final j:Landroid/widget/TextView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final k:Landroid/view/View;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final l:Landroid/view/View;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final m:Lcom/sand/airdroidkid/common/base/SandWebView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field


# direct methods
.method private constructor <init>(Landroidx/cardview/widget/CardView;Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/ImageView;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/ScrollView;Landroid/widget/ProgressBar;Landroidx/cardview/widget/CardView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/view/View;Landroid/view/View;Lcom/sand/airdroidkid/common/base/SandWebView;)V
    .locals 0
    .param p1    # Landroidx/cardview/widget/CardView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/widget/Button;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroid/widget/Button;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Landroid/widget/ImageView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p5    # Landroidx/constraintlayout/widget/ConstraintLayout;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p6    # Landroid/widget/ScrollView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p7    # Landroid/widget/ProgressBar;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p8    # Landroidx/cardview/widget/CardView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p9    # Landroid/widget/TextView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p10    # Landroid/widget/TextView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p11    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p12    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p13    # Lcom/sand/airdroidkid/common/base/SandWebView;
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
            "btNegative",
            "btPositive",
            "ivHeader",
            "llBtnPane",
            "nestedScrollView",
            "pbProgress",
            "rootCardView",
            "topSubTitleBar",
            "topTitleBar",
            "vHeaderBottomPadding",
            "vHeaderTopPadding",
            "webView"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lb9/x;->a:Landroidx/cardview/widget/CardView;

    .line 6
    iput-object p2, p0, Lb9/x;->b:Landroid/widget/Button;

    .line 8
    iput-object p3, p0, Lb9/x;->c:Landroid/widget/Button;

    .line 10
    iput-object p4, p0, Lb9/x;->d:Landroid/widget/ImageView;

    .line 12
    iput-object p5, p0, Lb9/x;->e:Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 14
    iput-object p6, p0, Lb9/x;->f:Landroid/widget/ScrollView;

    .line 16
    iput-object p7, p0, Lb9/x;->g:Landroid/widget/ProgressBar;

    .line 18
    iput-object p8, p0, Lb9/x;->h:Landroidx/cardview/widget/CardView;

    .line 20
    iput-object p9, p0, Lb9/x;->i:Landroid/widget/TextView;

    .line 22
    iput-object p10, p0, Lb9/x;->j:Landroid/widget/TextView;

    .line 24
    iput-object p11, p0, Lb9/x;->k:Landroid/view/View;

    .line 26
    iput-object p12, p0, Lb9/x;->l:Landroid/view/View;

    .line 28
    iput-object p13, p0, Lb9/x;->m:Lcom/sand/airdroidkid/common/base/SandWebView;

    .line 30
    return-void
.end method

.method public static a(Landroid/view/View;)Lb9/x;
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
    sget v1, Lcom/sand/airdroidkid/common/f$j;->s2:I

    .line 5
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 8
    move-result-object v2

    .line 9
    move-object v5, v2

    .line 10
    check-cast v5, Landroid/widget/Button;

    .line 12
    if-eqz v5, :cond_0

    .line 14
    sget v1, Lcom/sand/airdroidkid/common/f$j;->t2:I

    .line 16
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 19
    move-result-object v2

    .line 20
    move-object v6, v2

    .line 21
    check-cast v6, Landroid/widget/Button;

    .line 23
    if-eqz v6, :cond_0

    .line 25
    sget v1, Lcom/sand/airdroidkid/common/f$j;->d8:I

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
    sget v1, Lcom/sand/airdroidkid/common/f$j;->R8:I

    .line 38
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 41
    move-result-object v2

    .line 42
    move-object v8, v2

    .line 43
    check-cast v8, Landroidx/constraintlayout/widget/ConstraintLayout;

    .line 45
    if-eqz v8, :cond_0

    .line 47
    sget v1, Lcom/sand/airdroidkid/common/f$j;->Ja:I

    .line 49
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 52
    move-result-object v2

    .line 53
    move-object v9, v2

    .line 54
    check-cast v9, Landroid/widget/ScrollView;

    .line 56
    if-eqz v9, :cond_0

    .line 58
    sget v1, Lcom/sand/airdroidkid/common/f$j;->Tb:I

    .line 60
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 63
    move-result-object v2

    .line 64
    move-object v10, v2

    .line 65
    check-cast v10, Landroid/widget/ProgressBar;

    .line 67
    if-eqz v10, :cond_0

    .line 69
    move-object v4, v0

    .line 70
    check-cast v4, Landroidx/cardview/widget/CardView;

    .line 72
    sget v1, Lcom/sand/airdroidkid/common/f$j;->wh:I

    .line 74
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 77
    move-result-object v2

    .line 78
    move-object v12, v2

    .line 79
    check-cast v12, Landroid/widget/TextView;

    .line 81
    if-eqz v12, :cond_0

    .line 83
    sget v1, Lcom/sand/airdroidkid/common/f$j;->xh:I

    .line 85
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 88
    move-result-object v2

    .line 89
    move-object v13, v2

    .line 90
    check-cast v13, Landroid/widget/TextView;

    .line 92
    if-eqz v13, :cond_0

    .line 94
    sget v1, Lcom/sand/airdroidkid/common/f$j;->Ti:I

    .line 96
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 99
    move-result-object v14

    .line 100
    if-eqz v14, :cond_0

    .line 102
    sget v1, Lcom/sand/airdroidkid/common/f$j;->Ui:I

    .line 104
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 107
    move-result-object v15

    .line 108
    if-eqz v15, :cond_0

    .line 110
    sget v1, Lcom/sand/airdroidkid/common/f$j;->Dj:I

    .line 112
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 115
    move-result-object v2

    .line 116
    move-object/from16 v16, v2

    .line 118
    check-cast v16, Lcom/sand/airdroidkid/common/base/SandWebView;

    .line 120
    if-eqz v16, :cond_0

    .line 122
    new-instance v3, Lb9/x;

    .line 124
    move-object v11, v4

    .line 125
    invoke-direct/range {v3 .. v16}, Lb9/x;-><init>(Landroidx/cardview/widget/CardView;Landroid/widget/Button;Landroid/widget/Button;Landroid/widget/ImageView;Landroidx/constraintlayout/widget/ConstraintLayout;Landroid/widget/ScrollView;Landroid/widget/ProgressBar;Landroidx/cardview/widget/CardView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/view/View;Landroid/view/View;Lcom/sand/airdroidkid/common/base/SandWebView;)V

    .line 128
    return-object v3

    .line 129
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 132
    move-result-object v0

    .line 133
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 136
    move-result-object v0

    .line 137
    new-instance v1, Ljava/lang/NullPointerException;

    .line 139
    const-string v2, "Missing required view with ID: "

    .line 141
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 144
    move-result-object v0

    .line 145
    invoke-direct {v1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 148
    throw v1
.end method

.method public static c(Landroid/view/LayoutInflater;)Lb9/x;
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
    invoke-static {p0, v0, v1}, Lb9/x;->d(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lb9/x;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static d(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lb9/x;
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
    sget v0, Lcom/sand/airdroidkid/common/f$m;->b0:I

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
    invoke-static {p0}, Lb9/x;->a(Landroid/view/View;)Lb9/x;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method


# virtual methods
.method public b()Landroidx/cardview/widget/CardView;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lb9/x;->a:Landroidx/cardview/widget/CardView;

    .line 3
    return-object v0
.end method

.method public getRoot()Landroid/view/View;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lb9/x;->a:Landroidx/cardview/widget/CardView;

    .line 3
    return-object v0
.end method
