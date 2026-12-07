.class public final Lga/c;
.super Ljava/lang/Object;
.source "AdBasePermissionPerferenceBinding.java"

# interfaces
.implements La4/b;


# instance fields
.field private final a:Landroid/view/View;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final b:Landroid/widget/ToggleButton;
    .annotation build Landroidx/annotation/q0;
    .end annotation
.end field

.field public final c:Landroid/widget/ToggleButton;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final d:Landroid/widget/ImageView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final e:Landroid/widget/ImageView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final f:Landroid/widget/ImageView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final g:Landroid/widget/ImageView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final h:Landroid/widget/LinearLayout;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final i:Landroid/widget/RelativeLayout;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final j:Landroid/widget/RelativeLayout;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final k:Landroid/widget/TextView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final l:Landroid/widget/TextView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final m:Landroid/widget/TextView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field


# direct methods
.method private constructor <init>(Landroid/view/View;Landroid/widget/ToggleButton;Landroid/widget/ToggleButton;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/LinearLayout;Landroid/widget/RelativeLayout;Landroid/widget/RelativeLayout;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;)V
    .locals 0
    .param p1    # Landroid/view/View;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/widget/ToggleButton;
        .annotation build Landroidx/annotation/q0;
        .end annotation
    .end param
    .param p3    # Landroid/widget/ToggleButton;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Landroid/widget/ImageView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p5    # Landroid/widget/ImageView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p6    # Landroid/widget/ImageView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p7    # Landroid/widget/ImageView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p8    # Landroid/widget/LinearLayout;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p9    # Landroid/widget/RelativeLayout;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p10    # Landroid/widget/RelativeLayout;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p11    # Landroid/widget/TextView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p12    # Landroid/widget/TextView;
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
            "btShowGuide",
            "btSwitch",
            "ivArrow",
            "ivDivider",
            "ivIcon",
            "ivWarning",
            "llContainer",
            "rlButton",
            "rlContain",
            "tvDescription",
            "tvMore",
            "tvTitle"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lga/c;->a:Landroid/view/View;

    .line 6
    iput-object p2, p0, Lga/c;->b:Landroid/widget/ToggleButton;

    .line 8
    iput-object p3, p0, Lga/c;->c:Landroid/widget/ToggleButton;

    .line 10
    iput-object p4, p0, Lga/c;->d:Landroid/widget/ImageView;

    .line 12
    iput-object p5, p0, Lga/c;->e:Landroid/widget/ImageView;

    .line 14
    iput-object p6, p0, Lga/c;->f:Landroid/widget/ImageView;

    .line 16
    iput-object p7, p0, Lga/c;->g:Landroid/widget/ImageView;

    .line 18
    iput-object p8, p0, Lga/c;->h:Landroid/widget/LinearLayout;

    .line 20
    iput-object p9, p0, Lga/c;->i:Landroid/widget/RelativeLayout;

    .line 22
    iput-object p10, p0, Lga/c;->j:Landroid/widget/RelativeLayout;

    .line 24
    iput-object p11, p0, Lga/c;->k:Landroid/widget/TextView;

    .line 26
    iput-object p12, p0, Lga/c;->l:Landroid/widget/TextView;

    .line 28
    iput-object p13, p0, Lga/c;->m:Landroid/widget/TextView;

    .line 30
    return-void
.end method

.method public static a(Landroid/view/View;)Lga/c;
    .locals 15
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
    sget v0, Lcom/sand/airdroidkids/e1$k;->A2:I

    .line 3
    invoke-static {p0, v0}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 6
    move-result-object v0

    .line 7
    move-object v3, v0

    .line 8
    check-cast v3, Landroid/widget/ToggleButton;

    .line 10
    sget v0, Lcom/sand/airdroidkids/e1$k;->C2:I

    .line 12
    invoke-static {p0, v0}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 15
    move-result-object v1

    .line 16
    move-object v4, v1

    .line 17
    check-cast v4, Landroid/widget/ToggleButton;

    .line 19
    if-eqz v4, :cond_0

    .line 21
    sget v0, Lcom/sand/airdroidkids/e1$k;->h9:I

    .line 23
    invoke-static {p0, v0}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 26
    move-result-object v1

    .line 27
    move-object v5, v1

    .line 28
    check-cast v5, Landroid/widget/ImageView;

    .line 30
    if-eqz v5, :cond_0

    .line 32
    sget v0, Lcom/sand/airdroidkids/e1$k;->m9:I

    .line 34
    invoke-static {p0, v0}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 37
    move-result-object v1

    .line 38
    move-object v6, v1

    .line 39
    check-cast v6, Landroid/widget/ImageView;

    .line 41
    if-eqz v6, :cond_0

    .line 43
    sget v0, Lcom/sand/airdroidkids/e1$k;->t9:I

    .line 45
    invoke-static {p0, v0}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 48
    move-result-object v1

    .line 49
    move-object v7, v1

    .line 50
    check-cast v7, Landroid/widget/ImageView;

    .line 52
    if-eqz v7, :cond_0

    .line 54
    sget v0, Lcom/sand/airdroidkids/e1$k;->L9:I

    .line 56
    invoke-static {p0, v0}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 59
    move-result-object v1

    .line 60
    move-object v8, v1

    .line 61
    check-cast v8, Landroid/widget/ImageView;

    .line 63
    if-eqz v8, :cond_0

    .line 65
    sget v0, Lcom/sand/airdroidkids/e1$k;->za:I

    .line 67
    invoke-static {p0, v0}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 70
    move-result-object v1

    .line 71
    move-object v9, v1

    .line 72
    check-cast v9, Landroid/widget/LinearLayout;

    .line 74
    if-eqz v9, :cond_0

    .line 76
    sget v0, Lcom/sand/airdroidkids/e1$k;->Xg:I

    .line 78
    invoke-static {p0, v0}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 81
    move-result-object v1

    .line 82
    move-object v10, v1

    .line 83
    check-cast v10, Landroid/widget/RelativeLayout;

    .line 85
    if-eqz v10, :cond_0

    .line 87
    sget v0, Lcom/sand/airdroidkids/e1$k;->Zg:I

    .line 89
    invoke-static {p0, v0}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 92
    move-result-object v1

    .line 93
    move-object v11, v1

    .line 94
    check-cast v11, Landroid/widget/RelativeLayout;

    .line 96
    if-eqz v11, :cond_0

    .line 98
    sget v0, Lcom/sand/airdroidkids/e1$k;->Cl:I

    .line 100
    invoke-static {p0, v0}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 103
    move-result-object v1

    .line 104
    move-object v12, v1

    .line 105
    check-cast v12, Landroid/widget/TextView;

    .line 107
    if-eqz v12, :cond_0

    .line 109
    sget v0, Lcom/sand/airdroidkids/e1$k;->qm:I

    .line 111
    invoke-static {p0, v0}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 114
    move-result-object v1

    .line 115
    move-object v13, v1

    .line 116
    check-cast v13, Landroid/widget/TextView;

    .line 118
    if-eqz v13, :cond_0

    .line 120
    sget v0, Lcom/sand/airdroidkids/e1$k;->Hm:I

    .line 122
    invoke-static {p0, v0}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 125
    move-result-object v1

    .line 126
    move-object v14, v1

    .line 127
    check-cast v14, Landroid/widget/TextView;

    .line 129
    if-eqz v14, :cond_0

    .line 131
    new-instance v1, Lga/c;

    .line 133
    move-object v2, p0

    .line 134
    invoke-direct/range {v1 .. v14}, Lga/c;-><init>(Landroid/view/View;Landroid/widget/ToggleButton;Landroid/widget/ToggleButton;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/LinearLayout;Landroid/widget/RelativeLayout;Landroid/widget/RelativeLayout;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;)V

    .line 137
    return-object v1

    .line 138
    :cond_0
    move-object v2, p0

    .line 139
    invoke-virtual {v2}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 142
    move-result-object p0

    .line 143
    invoke-virtual {p0, v0}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 146
    move-result-object p0

    .line 147
    new-instance v0, Ljava/lang/NullPointerException;

    .line 149
    const-string v1, "Missing required view with ID: "

    .line 151
    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 154
    move-result-object p0

    .line 155
    invoke-direct {v0, p0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 158
    throw v0
.end method

.method public static b(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;)Lga/c;
    .locals 1
    .param p0    # Landroid/view/LayoutInflater;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p1    # Landroid/view/ViewGroup;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .annotation system Ldalvik/annotation/MethodParameters;
        accessFlags = {
            0x0,
            0x0
        }
        names = {
            "inflater",
            "parent"
        }
    .end annotation

    .prologue
    .line 1
    if-eqz p1, :cond_0

    .line 3
    sget v0, Lcom/sand/airdroidkids/e1$n;->N:I

    .line 5
    invoke-virtual {p0, v0, p1}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    .line 8
    invoke-static {p1}, Lga/c;->a(Landroid/view/View;)Lga/c;

    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 15
    const-string p1, "parent"

    .line 17
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 20
    throw p0
.end method


# virtual methods
.method public getRoot()Landroid/view/View;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lga/c;->a:Landroid/view/View;

    .line 3
    return-object v0
.end method
