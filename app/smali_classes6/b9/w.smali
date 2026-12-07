.class public final Lb9/w;
.super Ljava/lang/Object;
.source "AdSettingsToggleV3Binding.java"

# interfaces
.implements La4/b;


# instance fields
.field private final a:Landroid/widget/LinearLayout;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final b:Landroid/widget/ImageView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final c:Landroid/widget/ImageView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final d:Landroid/widget/ImageView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final e:Landroid/widget/TextView;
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

.field public final h:Landroid/widget/RelativeLayout;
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

.field public final m:Landroid/widget/ToggleButton;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field

.field public final n:Landroid/widget/TextView;
    .annotation build Landroidx/annotation/o0;
    .end annotation
.end field


# direct methods
.method private constructor <init>(Landroid/widget/LinearLayout;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/TextView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;Landroid/widget/RelativeLayout;Landroid/widget/RelativeLayout;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/ToggleButton;Landroid/widget/TextView;)V
    .locals 0
    .param p1    # Landroid/widget/LinearLayout;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p2    # Landroid/widget/ImageView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p3    # Landroid/widget/ImageView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p4    # Landroid/widget/ImageView;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p5    # Landroid/widget/TextView;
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
    .param p8    # Landroid/widget/RelativeLayout;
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
    .param p13    # Landroid/widget/ToggleButton;
        .annotation build Landroidx/annotation/o0;
        .end annotation
    .end param
    .param p14    # Landroid/widget/TextView;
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
            0x0,
            0x0
        }
        names = {
            "rootView",
            "imageMore",
            "ivDot",
            "ivIcon",
            "ivMore",
            "ivPass",
            "ivWarning",
            "rlDot",
            "rlTitle",
            "rlToggle",
            "summary",
            "title",
            "toggle",
            "tvGoSetting"
        }
    .end annotation

    .prologue
    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lb9/w;->a:Landroid/widget/LinearLayout;

    .line 6
    iput-object p2, p0, Lb9/w;->b:Landroid/widget/ImageView;

    .line 8
    iput-object p3, p0, Lb9/w;->c:Landroid/widget/ImageView;

    .line 10
    iput-object p4, p0, Lb9/w;->d:Landroid/widget/ImageView;

    .line 12
    iput-object p5, p0, Lb9/w;->e:Landroid/widget/TextView;

    .line 14
    iput-object p6, p0, Lb9/w;->f:Landroid/widget/ImageView;

    .line 16
    iput-object p7, p0, Lb9/w;->g:Landroid/widget/ImageView;

    .line 18
    iput-object p8, p0, Lb9/w;->h:Landroid/widget/RelativeLayout;

    .line 20
    iput-object p9, p0, Lb9/w;->i:Landroid/widget/RelativeLayout;

    .line 22
    iput-object p10, p0, Lb9/w;->j:Landroid/widget/RelativeLayout;

    .line 24
    iput-object p11, p0, Lb9/w;->k:Landroid/widget/TextView;

    .line 26
    iput-object p12, p0, Lb9/w;->l:Landroid/widget/TextView;

    .line 28
    iput-object p13, p0, Lb9/w;->m:Landroid/widget/ToggleButton;

    .line 30
    iput-object p14, p0, Lb9/w;->n:Landroid/widget/TextView;

    .line 32
    return-void
.end method

.method public static a(Landroid/view/View;)Lb9/w;
    .locals 18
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
    sget v1, Lcom/sand/airdroidkid/common/f$j;->K7:I

    .line 5
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 8
    move-result-object v2

    .line 9
    move-object v5, v2

    .line 10
    check-cast v5, Landroid/widget/ImageView;

    .line 12
    if-eqz v5, :cond_0

    .line 14
    sget v1, Lcom/sand/airdroidkid/common/f$j;->l8:I

    .line 16
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 19
    move-result-object v2

    .line 20
    move-object v6, v2

    .line 21
    check-cast v6, Landroid/widget/ImageView;

    .line 23
    if-eqz v6, :cond_0

    .line 25
    sget v1, Lcom/sand/airdroidkid/common/f$j;->m8:I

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
    sget v1, Lcom/sand/airdroidkid/common/f$j;->n8:I

    .line 38
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 41
    move-result-object v2

    .line 42
    move-object v8, v2

    .line 43
    check-cast v8, Landroid/widget/TextView;

    .line 45
    if-eqz v8, :cond_0

    .line 47
    sget v1, Lcom/sand/airdroidkid/common/f$j;->o8:I

    .line 49
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 52
    move-result-object v2

    .line 53
    move-object v9, v2

    .line 54
    check-cast v9, Landroid/widget/ImageView;

    .line 56
    if-eqz v9, :cond_0

    .line 58
    sget v1, Lcom/sand/airdroidkid/common/f$j;->q8:I

    .line 60
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 63
    move-result-object v2

    .line 64
    move-object v10, v2

    .line 65
    check-cast v10, Landroid/widget/ImageView;

    .line 67
    if-eqz v10, :cond_0

    .line 69
    sget v1, Lcom/sand/airdroidkid/common/f$j;->Ge:I

    .line 71
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 74
    move-result-object v2

    .line 75
    move-object v11, v2

    .line 76
    check-cast v11, Landroid/widget/RelativeLayout;

    .line 78
    if-eqz v11, :cond_0

    .line 80
    sget v1, Lcom/sand/airdroidkid/common/f$j;->He:I

    .line 82
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 85
    move-result-object v2

    .line 86
    move-object v12, v2

    .line 87
    check-cast v12, Landroid/widget/RelativeLayout;

    .line 89
    if-eqz v12, :cond_0

    .line 91
    sget v1, Lcom/sand/airdroidkid/common/f$j;->Ie:I

    .line 93
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 96
    move-result-object v2

    .line 97
    move-object v13, v2

    .line 98
    check-cast v13, Landroid/widget/RelativeLayout;

    .line 100
    if-eqz v13, :cond_0

    .line 102
    sget v1, Lcom/sand/airdroidkid/common/f$j;->qg:I

    .line 104
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 107
    move-result-object v2

    .line 108
    move-object v14, v2

    .line 109
    check-cast v14, Landroid/widget/TextView;

    .line 111
    if-eqz v14, :cond_0

    .line 113
    sget v1, Lcom/sand/airdroidkid/common/f$j;->nh:I

    .line 115
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 118
    move-result-object v2

    .line 119
    move-object v15, v2

    .line 120
    check-cast v15, Landroid/widget/TextView;

    .line 122
    if-eqz v15, :cond_0

    .line 124
    sget v1, Lcom/sand/airdroidkid/common/f$j;->rh:I

    .line 126
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 129
    move-result-object v2

    .line 130
    move-object/from16 v16, v2

    .line 132
    check-cast v16, Landroid/widget/ToggleButton;

    .line 134
    if-eqz v16, :cond_0

    .line 136
    sget v1, Lcom/sand/airdroidkid/common/f$j;->hi:I

    .line 138
    invoke-static {v0, v1}, La4/c;->a(Landroid/view/View;I)Landroid/view/View;

    .line 141
    move-result-object v2

    .line 142
    move-object/from16 v17, v2

    .line 144
    check-cast v17, Landroid/widget/TextView;

    .line 146
    if-eqz v17, :cond_0

    .line 148
    new-instance v3, Lb9/w;

    .line 150
    move-object v4, v0

    .line 151
    check-cast v4, Landroid/widget/LinearLayout;

    .line 153
    invoke-direct/range {v3 .. v17}, Lb9/w;-><init>(Landroid/widget/LinearLayout;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/TextView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;Landroid/widget/RelativeLayout;Landroid/widget/RelativeLayout;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/ToggleButton;Landroid/widget/TextView;)V

    .line 156
    return-object v3

    .line 157
    :cond_0
    invoke-virtual {v0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    .line 160
    move-result-object v0

    .line 161
    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getResourceName(I)Ljava/lang/String;

    .line 164
    move-result-object v0

    .line 165
    new-instance v1, Ljava/lang/NullPointerException;

    .line 167
    const-string v2, "Missing required view with ID: "

    .line 169
    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 172
    move-result-object v0

    .line 173
    invoke-direct {v1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 176
    throw v1
.end method

.method public static c(Landroid/view/LayoutInflater;)Lb9/w;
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
    invoke-static {p0, v0, v1}, Lb9/w;->d(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lb9/w;

    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public static d(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lb9/w;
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
    sget v0, Lcom/sand/airdroidkid/common/f$m;->a0:I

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
    invoke-static {p0}, Lb9/w;->a(Landroid/view/View;)Lb9/w;

    .line 16
    move-result-object p0

    .line 17
    return-object p0
.end method


# virtual methods
.method public b()Landroid/widget/LinearLayout;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lb9/w;->a:Landroid/widget/LinearLayout;

    .line 3
    return-object v0
.end method

.method public getRoot()Landroid/view/View;
    .locals 1
    .annotation build Landroidx/annotation/o0;
    .end annotation

    .prologue
    .line 1
    iget-object v0, p0, Lb9/w;->a:Landroid/widget/LinearLayout;

    .line 3
    return-object v0
.end method
